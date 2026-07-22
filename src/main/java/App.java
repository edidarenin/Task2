import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean.getMessage());

        HelloWorld bean2 =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean2.getMessage());

        System.out.println("Один объект? " + (bean == bean2));

        Cat bean3 =
                (Cat) applicationContext.getBean("cat");
        System.out.println(bean3.getName() + ", " + bean3.getAge() + " года");

        Cat bean4 =
                (Cat) applicationContext.getBean("cat");
        System.out.println(bean4.getName() + ", " + bean4.getAge() + " года");

        System.out.println("Один объект? " + (bean3 == bean4));
    }
}