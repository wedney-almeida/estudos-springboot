package com.wedneyalmeida.springboot.integrationtests.dto.wrappers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.wedneyalmeida.springboot.data.dto.v1.PersonDTO;

import java.io.Serializable;
import java.util.List;

public class WrapperPersonDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @JsonProperty("content")
    private List<PersonDTO> content;

    public WrapperPersonDTO(){}

    public List<PersonDTO> getContent() {
        return content;
    }

    public void setContent(List<PersonDTO> content) {
        this.content = content;
    }
}
