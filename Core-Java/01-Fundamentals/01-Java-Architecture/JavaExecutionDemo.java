

public class JavaExecutionDemo {
    public static void main(String[] args){
        System.out.println("Understanding Java Architecture");

        System.out.println("Java Version :"
            + System.getProperty("java.version"));
        System.out.println("JVM Name :"
            + System.getProperty("java.vm.name"));
        System.out.println("Operating System: "
                + System.getProperty("os.name"));

        System.out.println("Architecture: "
                + System.getProperty("os.arch"));

        System.out.println("Java Installation Path: "
                + System.getProperty("java.home"));
        
        
    }
}
