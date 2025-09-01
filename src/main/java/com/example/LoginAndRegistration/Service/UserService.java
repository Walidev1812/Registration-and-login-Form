package com.example.LoginAndRegistration.Service;

import com.example.LoginAndRegistration.Entity.User;
import com.example.LoginAndRegistration.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
@Autowired
    private UserRepo repo;

public boolean registerUser(User user)
{
    try {
        repo.save(user);

        return true;
    } catch (Exception e) {
        e.printStackTrace();

        return false;
    }
}


public User loginUser(String email,String password)
{
    User validUser=repo.findByEmail(email);
    if( validUser!= null && validUser.getPassword().equals(password) )
    {
        return validUser;
    }
    return null;
}
}
