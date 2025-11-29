package com.amazonaws.handlers;

import com.amazonaws.auth.AWSCredentials;

public abstract class CredentialsRequestHandler extends RequestHandler2 {
    public void setCredentials(AWSCredentials aWSCredentials) {
    }
}
