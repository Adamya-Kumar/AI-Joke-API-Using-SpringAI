package com.codingshttle.springAI.dto;


import com.fasterxml.jackson.annotation.JsonTypeId;

public record Movies(

            String id
            , String title, String description, String genre, int year) {}
