package rev.co;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SingleTonDemoApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SingleTonDemoApplication.class, args);

	MessageService obj1=context.getBean(MessageService.class);
	MessageService obj2=context.getBean(MessageService.class);
	System.out.println(obj1.getMessage());
	System.out.println(obj1.hashCode());
	System.out.println(obj2.hashCode());
	if(obj1==obj2) {
		System.out.println("same singleton scope");
		
	}else {
		System.out.println("different objects => not singleton scope");
	}

	}

}
