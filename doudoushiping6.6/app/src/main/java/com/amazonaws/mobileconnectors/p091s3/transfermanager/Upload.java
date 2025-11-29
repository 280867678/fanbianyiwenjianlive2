package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.exception.PauseException;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.model.UploadResult;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.Upload */
/* loaded from: classes2.dex */
public interface Upload extends Transfer {
    /* renamed from: a */
    PauseResult<PersistableUpload> mo64819a(boolean z);

    /* renamed from: a */
    UploadResult mo64820a() throws AmazonClientException, AmazonServiceException, InterruptedException;

    /* renamed from: b */
    PersistableUpload mo64818b() throws PauseException;

    /* renamed from: c */
    void mo64816c();
}
