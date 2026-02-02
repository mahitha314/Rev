package rev.co;

import org.springframework.stereotype.Service;

@Service
public class MessageService {
public MessageService() {
	System.out.println("MessageService constructor called :Bea created");
	
}
public String getMessage() {
	return "Hello from MessageService";
}
}
