package com.example.loan;

import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/loan-applications")
public class LoanApplicationController {
  private final LoanApplicationRepository repository;
  private final RestTemplate restTemplate;

  public LoanApplicationController(LoanApplicationRepository repository, RestTemplate restTemplate) {
    this.repository = repository;
    this.restTemplate = restTemplate;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public LoanApplication create(@RequestBody LoanApplicationRequest request) {
    Integer score = restTemplate.getForObject(
        "http://cibil-score-service/cibil/score/{pan}",
        Integer.class,
        request.getPanCardNumber());

    ApplicationStatus status = (score != null && score > 600) ? ApplicationStatus.ACCEPTED : ApplicationStatus.PENDING;

    LoanApplication application = new LoanApplication();
    application.setApplicationNumber(request.getApplicationNumber());
    application.setApplicantName(request.getApplicantName());
    application.setLoanAmount(request.getLoanAmount());
    application.setPanCardNumber(request.getPanCardNumber());
    application.setStatus(status);

    return repository.save(application);
  }

  @GetMapping
  public List<LoanApplication> getAll() {
    return repository.findAll();
  }

  @GetMapping("/{id}")
  public LoanApplication getById(@PathVariable Long id) {
    return repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan application not found"));
  }

  @PutMapping("/{id}")
  public LoanApplication update(@PathVariable Long id, @RequestBody LoanApplicationRequest request) {
    Optional<LoanApplication> existing = repository.findById(id);
    if (existing.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan application not found");
    }

    LoanApplication application = existing.get();
    application.setApplicationNumber(request.getApplicationNumber());
    application.setApplicantName(request.getApplicantName());
    application.setLoanAmount(request.getLoanAmount());
    application.setPanCardNumber(request.getPanCardNumber());

    return repository.save(application);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    if (!repository.existsById(id)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan application not found");
    }
    repository.deleteById(id);
  }
}
