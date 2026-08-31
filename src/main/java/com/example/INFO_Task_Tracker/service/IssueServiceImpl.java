package com.example.INFO_Task_Tracker.service;

import com.example.INFO_Task_Tracker.dto.CreateIssueRequest;
import com.example.INFO_Task_Tracker.dto.IssueResponse;
import com.example.INFO_Task_Tracker.dto.UpdateIssueRequest;
import com.example.INFO_Task_Tracker.entity.Issue;
import com.example.INFO_Task_Tracker.Repository.IssueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;

    public IssueServiceImpl(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    @Override
    public IssueResponse createIssue(CreateIssueRequest request) {

        Issue issue = new Issue();

        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        issue.setStatus(request.getStatus());
        issue.setPriority(request.getPriority());

        Issue savedIssue = issueRepository.save(issue);

        return IssueResponse.from(savedIssue);
    }

    @Override
    public List<IssueResponse> getAllIssues() {

        return issueRepository.findAll()
                .stream()
                .map(IssueResponse::from)
                .toList();
    }

    @Override
    public IssueResponse getIssueById(Long id) {

        Issue issue = issueRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Issue not found: " + id)
                );

        return IssueResponse.from(issue);
    }

    @Override
    public IssueResponse updateIssue(
            Long id,
            UpdateIssueRequest request
    ) {

        Issue issue = issueRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Issue not found: " + id)
                );

        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        issue.setStatus(request.getStatus());
        issue.setPriority(request.getPriority());

        Issue updatedIssue = issueRepository.save(issue);

        return IssueResponse.from(updatedIssue);
    }

    @Override
    public void deleteIssue(Long id) {

        Issue issue = issueRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Issue not found: " + id)
                );

        issueRepository.delete(issue);
    }
}