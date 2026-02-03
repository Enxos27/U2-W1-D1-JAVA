package vincenzocalvaruso.U2_W1_D1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U2W1D1Application {

    public static void main(String[] args) {

        SpringApplication.run(U2W1D1Application.class, args);
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(U2W1D1Application.class);
        Menu menu = ctx.getBean(Menu.class);

        System.out.println();
        System.out.println("******* MENU *******");
        System.out.println();
        System.out.println("-------- Pizzas --------");
        menu.getPizzas().forEach(p -> {
            System.out.println(p.getNome() + " - Cal: " + p.getTotaleCalorie() + " - Price: " + p.getPrezzo());
        });
        System.out.println();
        System.out.println("-------- Toppings --------");
        menu.getToppings().forEach(p -> {
            System.out.println(p.getNome() + " - Cal: " + p.getCalorie() + " - Price: " + p.getPrezzo());
        });
        System.out.println();
        System.out.println("-------- Drinks --------");
        menu.getDrinks().forEach(p -> {
            System.out.println(p.getNome() + " - Cal: " + p.getCalorie() + " - Price: " + p.getPrezzo());
        });


        ctx.close();
    }


}
