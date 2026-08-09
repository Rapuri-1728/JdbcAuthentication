package com.dh.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.dh.entity.Customer;
import com.dh.service.CustomerService;

@RestController
public class CustomerRestController {
	
	@Autowired
	private CustomerService cs;

	@Autowired
	private AuthenticationManager am;

	@PostMapping("/register")
	public ResponseEntity<String> registerCustomer(@RequestBody Customer c)
	{
	    boolean status = cs.saveCustomer(c);

	    if(status)
	    {
	        return new ResponseEntity<>("success", HttpStatus.CREATED);
	    }
	    else
	    {
	        return new ResponseEntity<>("Failed", HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody Customer c)
	{
		UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(c.getEmail(),c.getPwd());
	    Authentication a=am.authenticate(token);
	    
		boolean status = a.isAuthenticated();

	    if(status)
	    {
	        return new ResponseEntity<>("welcome credentials are coreect", HttpStatus.OK);
	    }
	    else
	    {
	        return new ResponseEntity<>("credentials are incorrect", HttpStatus.BAD_REQUEST);
	    }
	}
}
