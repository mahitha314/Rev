package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SessionController {
private final SessionBean sessionBean;
public SessionController(SessionBean sessionBean) {
	this.sessionBean=sessionBean;
	
}
@GetMapping("/session")
public String sessionTest() {
	return "session id :"+sessionBean.getSessionId()
	+"session Hashcode"+sessionBean.hashCode()
;
	}
}
