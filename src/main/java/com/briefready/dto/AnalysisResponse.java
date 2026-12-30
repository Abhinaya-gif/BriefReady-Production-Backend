package com.briefready.dto;

import java.util.ArrayList;
import java.util.List;

public class AnalysisResponse {

    private String title;
    private List<RequirementItem> confirmed = new ArrayList<>();
    private List<RequirementItem> unclear = new ArrayList<>();
    private List<String> missing = new ArrayList<>();
    private List<String> questions = new ArrayList<>();

    public AnalysisResponse() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<RequirementItem> getConfirmed() {
        return confirmed;
    }

    public void setConfirmed(List<RequirementItem> confirmed) {
        this.confirmed = confirmed;
    }

    public List<RequirementItem> getUnclear() {
        return unclear;
    }

    public void setUnclear(List<RequirementItem> unclear) {
        this.unclear = unclear;
    }

    public List<String> getMissing() {
        return missing;
    }

    public void setMissing(List<String> missing) {
        this.missing = missing;
    }

    public List<String> getQuestions() {
        return questions;
    }

    public void setQuestions(List<String> questions) {
        this.questions = questions;
    }
}