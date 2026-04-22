//package com.ayush.journalApp.service;

//import com.ayush.journalApp.entity.User;
//import com.ayush.journalApp.repository.UserRepository;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.ArgumentMatchers;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;

//import static org.mockito.Mockito.when;

//public class UserDetailsServiceImplTests {

//    @InjectMocks
//    private UserDetailsServiceImpl userDetailsService;

//    @Mock
//    private UserRepository userRepository;

//    @BeforeEach
//    void setUp(){
//        MockitoAnnotations.initMocks(this);
//    }

//    @Test
//    void loadUserByUsernameTest(){
//        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().userName("Ram"));
//        UserDetails user = userDetailsService.loadUserByUsername("Ram");
//    }
//}
