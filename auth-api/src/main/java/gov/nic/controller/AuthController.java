package gov.nic.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import gov.nic.model.Message;

@RestController
@RequestMapping("/api")
public class AuthController {	
	

    @GetMapping("/messages")
    public List<Message> getMessages() {
       Message msg=new Message();
       msg.setId(1);
       msg.setText("hii");
       List<Message> list=new ArrayList<>();
       list.add(msg);
       return list;
       
    }

//    @PostMapping("/messages")
//    public Message addMessage(@RequestBody Message message) {
//        return repository.save(message);
//    }
}
