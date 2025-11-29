package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.model.CopyResult;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.Copy */
/* loaded from: classes2.dex */
public interface Copy extends Transfer {
    /* renamed from: a */
    CopyResult mo64886a() throws AmazonClientException, AmazonServiceException, InterruptedException;
}
