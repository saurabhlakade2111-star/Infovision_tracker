package com.example.INFO_Task_Tracker.Repository;


import com.example.INFO_Task_Tracker.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<Issue, Long> {
}