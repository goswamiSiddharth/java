abstract interface IDatabase{
    abstract void create();
}



class SQL implements IDatabase{
    @Override
    public void create(){
        System.out.println("SQL connection established....");
    }
}

class MongoDB implements IDatabase{
    @Override
    public void create(){
        System.out.println("MongoDb connection started....");
    }
}
// Simple Factory Pattern
// class FactoryDatabase{
//     public static IDatabase establishDatabase(String type){
//         if(type.equalsIgnoreCase("sql")){
//             return new SQL();
//         }else if(type.equalsIgnoreCase("mongodb")){
//             return new MongoDB();
//         }
//         return null;
//     }
// }


// Factory Method Pattern
abstract class DatabaseFactory{
    abstract IDatabase createFactoryDatabase();

    public void connection(){
        IDatabase i = createFactoryDatabase();
        i.create();
    }

}

class SQLFactory extends DatabaseFactory{
    IDatabase createFactoryDatabase(){
        return new SQL();
    }
}

class MongoDBFactory extends DatabaseFactory{
    IDatabase createFactoryDatabase(){
        return new MongoDB();
    }
}


class Main{
    public static void main(String args[]){
        DatabaseFactory db = new SQLFactory();
        db.connection();
    }
}