import java.util.*;
// import java.util.Map;

abstract interface ICommand{
    void execute();
    void undo();
}

// Model Layer/Class
class UserModel{
    int userId;
    String name;
    String email;

    // Constructor of User class
    UserModel(int userId, String name, String email){
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    int getUserId(){
        return userId;
    }
    String getEmail(){
        return email;
    }
    void setEMail(String email){
        this.email = email;
    }
    public String toString() {
        return userId + " - " + name + " - " + email;
    }

}

// Repository Layer/class
class UserRepo{
    
    private Map<Integer, UserModel> db = new HashMap<>();

    // insert user
    void insert(UserModel user){
        db.put(user.getUserId(), user);
        System.out.println("User added "+user);
    }
    // update email
    void updateEmail(int id, String newEmail){
        UserModel user = db.get(id);
        if(user != null){
            user.setEMail(newEmail);
            System.out.println("User email updated to "+newEmail);
        }
    }
    // delete user
    void delete(int id){
        UserModel removeUser = db.get(id);
        db.remove(removeUser.getUserId());
        System.out.println("User deleted "+removeUser);
    }

    public UserModel getUserById(int id){
        return db.get(id);
    }

}

// Concrete CommandInsert class
class InsertUserCommand implements ICommand{
     private UserRepo repo;
     private UserModel user;

     public InsertUserCommand(UserRepo repo, UserModel user){
        this.repo = repo;
        this.user = user;
     }

     public void execute(){
        repo.insert(user);
     }

     public void undo(){
        repo.delete(user.getUserId());
        System.out.println("User Removed");
     }
}

// Concrete CommandUpdate class
class UpdateUserCommand implements ICommand{
     private UserRepo repo;
     private int id;
     private String newEmail;
     private String oldEmail;

     public UpdateUserCommand(UserRepo repo, int id, String newEmail){
        this.repo = repo;
        this.id = id;
        this.newEmail = newEmail;
     }

     public void execute(){
        UserModel user = repo.getUserById(id);
        if(user != null){
            oldEmail = user.getEmail();
            repo.updateEmail(id, newEmail);
        }
     }

     public void undo(){
        repo.updateEmail(id, oldEmail);
        System.out.println("User email reverted to "+oldEmail);
     }

}

//  Concrete DeleteCommand class
class DeleteUserCommand implements ICommand{
    private UserRepo repo;
    private UserModel user;
    private int id;

    public DeleteUserCommand(int id, UserRepo repo){
        this.id = id;
        this.repo = repo;
    }

    public void execute(){
        user = repo.getUserById(id);
        repo.delete(id);
    }
    public void undo(){
            if(user != null){
                repo.insert(user);
                System.out.println("User restored "+user);
            }
        }
}

class DbInvoker{
     private Stack<ICommand> history = new Stack<>();

     public void executeCommand(ICommand command){
        command.execute();
        history.push(command);
     }

     public void undoLast(){
        if(!history.isEmpty()){
            ICommand lastCommand = history.pop();
            lastCommand.undo();
        }
     }
}

class Main{
    public static void main(String args[]){
        UserRepo repo = new UserRepo();
        DbInvoker invoker = new DbInvoker();

        UserModel user1 = new UserModel(1,"Siddharth","sid@gmail.com");

        invoker.executeCommand(new InsertUserCommand(repo, user1));

        invoker.executeCommand(new UpdateUserCommand(repo, 1,"sid@xyz.com"));

        invoker.executeCommand(new DeleteUserCommand(1, repo));

        invoker.undoLast();
    }
}

