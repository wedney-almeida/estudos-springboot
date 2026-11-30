package com.wedneyalmeida.springboot.integrationtests.dto.wrappers;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.wedneyalmeida.springboot.integrationtests.dto.PersonDTO;

import java.io.Serializable;
import java.util.List;

public class PersonEmbededDTO  implements Serializable {

    private static final long serialVersionUID = 1L;

    @JsonProperty("people")
    private List<PersonDTO> people;

    public PersonEmbededDTO(){}

    public List<PersonDTO> getPeople() {
        return people;
    }

    public void setPeople(List<PersonDTO> people) {
        this.people = people;
    }
}
