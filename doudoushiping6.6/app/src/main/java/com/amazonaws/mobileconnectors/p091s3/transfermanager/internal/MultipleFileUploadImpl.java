package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.MultipleFileUpload;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.TransferProgress;
import com.amazonaws.mobileconnectors.p091s3.transfermanager.Upload;
import java.util.Collection;
import java.util.Collections;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileUploadImpl */
/* loaded from: classes2.dex */
public class MultipleFileUploadImpl extends MultipleFileTransfer<Upload> implements MultipleFileUpload {

    /* renamed from: f */
    private final String f7463f;

    /* renamed from: g */
    private final String f7464g;

    public MultipleFileUploadImpl(String str, TransferProgress transferProgress, ProgressListenerChain progressListenerChain, String str2, String str3, Collection<? extends Upload> collection) {
        super(str, transferProgress, progressListenerChain, collection);
        this.f7463f = str2;
        this.f7464g = str3;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.MultipleFileUpload
    /* renamed from: a */
    public String mo64852a() {
        return this.f7463f;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.MultipleFileUpload
    /* renamed from: b */
    public String mo64851b() {
        return this.f7464g;
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.internal.AbstractTransfer, com.amazonaws.mobileconnectors.p091s3.transfermanager.Transfer
    /* renamed from: g */
    public void mo64849g() throws AmazonClientException, AmazonServiceException, InterruptedException {
        if (!this.f7456e.isEmpty()) {
            super.mo64849g();
        }
    }

    @Override // com.amazonaws.mobileconnectors.p091s3.transfermanager.MultipleFileUpload
    /* renamed from: c */
    public Collection<? extends Upload> mo64850c() {
        return Collections.unmodifiableCollection(this.f7456e);
    }
}
