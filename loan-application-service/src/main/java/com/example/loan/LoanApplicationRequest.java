package com.example.loan;

public class LoanApplicationRequest {
  private String applicationNumber;
  private String applicantName;
  private Double loanAmount;
  private String panCardNumber;

  public String getApplicationNumber() {
    return applicationNumber;
  }

  public void setApplicationNumber(String applicationNumber) {
    this.applicationNumber = applicationNumber;
  }

  public String getApplicantName() {
    return applicantName;
  }

  public void setApplicantName(String applicantName) {
    this.applicantName = applicantName;
  }

  public Double getLoanAmount() {
    return loanAmount;
  }

  public void setLoanAmount(Double loanAmount) {
    this.loanAmount = loanAmount;
  }

  public String getPanCardNumber() {
    return panCardNumber;
  }

  public void setPanCardNumber(String panCardNumber) {
    this.panCardNumber = panCardNumber;
  }
}
