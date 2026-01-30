class Logger{
    
    private static volatile Logger logger;

    private Logger(){
        System.out.println("Logger Intialized");
    }

    private static class LoggerHelper{
        private static final Logger logger = new Logger();        
    }

    public static Logger getInstancLogger(){
        return LoggerHelper.logger;
    }

    public static Logger getLoggerInstance(){
        if(logger == null){
            synchronized(Logger.class){
                if(logger == null){
                    logger = new Logger();
                }
            }
        }
        return logger;
    }

    public void log(String message){
        System.out.println("Log message "+ message);
    }

    public static class ServiceA{
        public void process(){
            Logger l1 = Logger.getInstancLogger();
            Logger l = Logger.getLoggerInstance();
            l.log("ServiceA started");
        }
        
    }

    public static class ServiceB{
        public void process(){
            Logger l1 = Logger.getInstancLogger();
            Logger l = Logger.getLoggerInstance();
            l.log("ServiceB initialized");
        }
    }

    class Main{
        public static void main(String args[]){
            ServiceA a = new ServiceA();
            a.process();
            ServiceB b = new ServiceB();
            b.process();

            Logger loogger1 = Logger.getInstancLogger();
            Logger loogger2 = Logger.getInstancLogger();

            Logger logger1 = Logger.getLoggerInstance();
            Logger logger2 = Logger.getLoggerInstance();

            System.out.println(loogger1 == loogger2); // should print true
            System.out.println(logger1 == logger2); // should print true
            
        }
    }

    
}