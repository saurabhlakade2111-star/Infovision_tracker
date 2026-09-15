package com.example.INFO_Task_Tracker.Controller;

import com.example.INFO_Task_Tracker.dto.CreateIssueRequest;
import com.example.INFO_Task_Tracker.dto.IssueResponse;
import com.example.INFO_Task_Tracker.dto.UpdateIssueRequest;
import com.example.INFO_Task_Tracker.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(
        origins = "http://localhost:5173",
        methods = {
                RequestMethod.GET,
                RequestMethod.POST,
                RequestMethod.PUT,
                RequestMethod.DELETE,
                RequestMethod.OPTIONS
        }
)
@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IssueResponse createIssue(
            @Valid @RequestBody CreateIssueRequest request
    ) {
        return issueService.createIssue(request);
    }

    @GetMapping
    public List<IssueResponse> getAllIssues() {
        return issueService.getAllIssues();
    }

    @GetMapping("/{id}")
    public IssueResponse getIssueById(
            @PathVariable Long id
    ) {
        return issueService.getIssueById(id);
    }

    @PutMapping("/{id}")
    public IssueResponse updateIssue(
            @PathVariable Long id,
            @Valid @RequestBody UpdateIssueRequest request
    ) {
        return issueService.updateIssue(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIssue(
            @PathVariable Long id
    ) {
        issueService.deleteIssue(id);
    }
}