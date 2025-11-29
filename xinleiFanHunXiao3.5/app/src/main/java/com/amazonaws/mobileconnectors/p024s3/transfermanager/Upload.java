package com.amazonaws.mobileconnectors.p024s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.mobileconnectors.p024s3.transfermanager.exception.PauseException;
import com.amazonaws.mobileconnectors.p024s3.transfermanager.model.UploadResult;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.Upload */
/* loaded from: classes.dex */
public interface Upload extends Transfer {
    void abort();

    PersistableUpload pause() throws PauseException;

    PauseResult<PersistableUpload> tryPause(boolean z);

    UploadResult waitForUploadResult() throws AmazonClientException, AmazonServiceException, InterruptedException;
}
