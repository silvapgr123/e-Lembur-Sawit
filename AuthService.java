
package com.elembur.service;
import org.springframework.stereotype.Service;
import com.elembur.repository.UserRepository;
@Service
public class AuthService {
 private final UserRepository repo;
 public AuthService(UserRepository r){this.repo=r;}
 public boolean login(String u,String p){
  var user=repo.findByUsername(u);
  return user!=null && user.getPassword().equals(p);
 }
}
