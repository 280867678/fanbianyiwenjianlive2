package com.amazonaws.mobileconnectors.p009s3.transfermanager.exception;

import com.amazonaws.AmazonClientException;
import com.amazonaws.mobileconnectors.p009s3.transfermanager.PauseStatus;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.exception.PauseException */
/* loaded from: classes.dex */
public class PauseException extends AmazonClientException {
    public static final long serialVersionUID = 1;
    public final PauseStatus status;

    public PauseException(PauseStatus pauseStatus) {
        super("Failed to pause operation; status=" + pauseStatus);
        if (pauseStatus == null || pauseStatus == PauseStatus.SUCCESS) {
            throw new IllegalArgumentException();
        }
        this.status = pauseStatus;
    }

    public PauseStatus getPauseStatus() {
        return this.status;
    }

    @Override // com.amazonaws.AmazonClientException
    public boolean isRetryable() {
        return false;
    }
}
