package com.briefready.dto;

public class RequirementItem {

    private String title;
    private String evidence;
    private String detail;

    public RequirementItem() {
    }

    public RequirementItem(String title, String evidence, String detail) {
        this.title = title;
        this.evidence = evidence;
        this.detail = detail;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEvidence() {
        return evidence;
    }

    public void setEvidence(String evidence) {
        this.evidence = evidence;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}