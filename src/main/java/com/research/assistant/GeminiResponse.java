
package com.research.assistant;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GeminiResponse {

    private String id;
    private String status;
    private String model;
    private List<Step> steps;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Step {
        private String type;
        private List<Content> content;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Content {
        private String type;
        private String text;
    }
}
