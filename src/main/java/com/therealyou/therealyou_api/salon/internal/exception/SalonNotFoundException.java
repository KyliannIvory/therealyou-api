package com.therealyou.therealyou_api.salon.internal.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

public class SalonNotFoundException
        extends ErrorResponseException {

    public SalonNotFoundException(String slug) {
        super(
                HttpStatus.NOT_FOUND,
                ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                      "No salon found for slug '" + slug + "'"),
                null
        );
    }
}
