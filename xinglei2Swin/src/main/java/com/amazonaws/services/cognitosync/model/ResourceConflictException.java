package com.amazonaws.services.cognitosync.model;

import com.amazonaws.AmazonServiceException;

public class ResourceConflictException extends AmazonServiceException {
    private static final long serialVersionUID = 1;

    public ResourceConflictException(String str) {
        super(str);
    }
}
