/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/SpringFramework/Repository.java to edit this template
 */
package com.gytelcom.users.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gytelcom.users.entities.User;
/**
 *
 * @author hp
 */
public interface UserRepository extends JpaRepository<User, Long> {
    
}
