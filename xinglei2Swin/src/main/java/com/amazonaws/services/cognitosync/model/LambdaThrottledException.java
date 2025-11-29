package com.amazonaws.services.cognitosync.model;

import com.amazonaws.AmazonServiceException;

public class LambdaThrottledException extends AmazonServiceException {
    private static final long serialVersionUID = 1;

    public LambdaThrottledException(String str) {
        super(str);
    }
}
