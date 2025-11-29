package com.amazonaws.mobileconnectors.s3.transfermanager.exception;

import com.amazonaws.AmazonClientException;
import com.amazonaws.mobileconnectors.s3.transfermanager.PauseStatus;

@Deprecated
public class PauseException extends AmazonClientException {
    private static final long serialVersionUID = 1;
    private final PauseStatus status;

    public boolean isRetryable() {
        return false;
    }

    public PauseException(PauseStatus pauseStatus) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to pause operation; status=");
        stringBuilder.append(pauseStatus);
        super(stringBuilder.toString());
        if (pauseStatus == null || pauseStatus == PauseStatus.SUCCESS) {
            throw new IllegalArgumentException();
        }
        this.status = pauseStatus;
    }

    public PauseStatus getPauseStatus() {
        return this.status;
    }
}
