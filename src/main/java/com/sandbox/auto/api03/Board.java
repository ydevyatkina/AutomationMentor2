package com.sandbox.auto.api03;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.gson.internal.bind.util.ISO8601Utils;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Board {

    @JsonAlias("id")
    private String boardId;
    @JsonAlias("name")
    private String boardName;
    private Prefs prefs;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Prefs {
        ISO8601Utils iso8601Utils1;
        ISO8601Utils iso8601Utils;
        private String background;
    }
}
