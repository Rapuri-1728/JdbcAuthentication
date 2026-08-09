package com.dh.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.dh.entity.Customer;
import com.dh.repository.CustomerRepository;

@Service
public class CustomerService implements UserDetailsService {

    @Autowired
    private CustomerRepository cr;

    @Autowired
    private BCryptPasswordEncoder pwdEncoder;

    // Register customer
    public boolean saveCustomer(Customer c) {

        String encodedPwd = pwdEncoder.encode(c.getPwd());

        c.setPwd(encodedPwd);

        Customer savedCustomer = cr.save(c);

        return savedCustomer != null;
    }

    // Login authentication
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Customer c = cr.findByEmail(username);

        if (c == null) {
            throw new UsernameNotFoundException(
                    "Customer not found with email: " + username);
        }

        return new org.springframework.security.core.userdetails.User(
                c.getEmail(),
                c.getPwd(),
                new ArrayList<>()
        );
    }
}