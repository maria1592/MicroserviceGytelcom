/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/SpringFramework/Repository.java to edit this template
 */
package com.gytelcom.installations.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gytelcom.installations.entities.Task;
/**
 *
 * @author hp
 */
public interface TaskRepository extends JpaRepository<Task, Long> {
    
}
