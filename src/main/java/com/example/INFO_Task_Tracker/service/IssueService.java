package com.example.INFO_Task_Tracker.service;

import com.example.INFO_Task_Tracker.dto.CreateIssueRequest;
import com.example.INFO_Task_Tracker.dto.IssueResponse;
import com.example.INFO_Task_Tracker.dto.UpdateIssueRequest;

import java.util.List;

public interface IssueService {

    IssueResponse createIssue(CreateIssueRequest request);

    List<IssueResponse> getAllIssues();

    IssueResponse getIssueById(Long id);

    IssueResponse updateIssue(Long id, UpdateIssueRequest request);

    void deleteIssue(Long id);
}