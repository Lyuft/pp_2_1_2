import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean1 =
                applicationContext.getBean("helloworld", HelloWorld.class);

        HelloWorld bean2 =
                applicationContext.getBean("helloworld", HelloWorld.class);

        Cat cat1 = applicationContext.getBean("catBean" , Cat.class);

        Cat cat2 = applicationContext.getBean("catBean" , Cat.class);

        System.out.println("Одинаковые ли бины? " + (bean1 == bean2));

        System.out.println("Одинаковые ли бины? " + (cat1 == cat2));
    }
}