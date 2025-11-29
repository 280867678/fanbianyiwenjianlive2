package com.amazonaws.mobileconnectors.p091s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressListener;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.Transfer */
/* loaded from: classes2.dex */
public interface Transfer {

    /* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.Transfer$TransferState */
    /* loaded from: classes2.dex */
    public enum TransferState {
        Waiting,
        InProgress,
        Completed,
        Canceled,
        Failed
    }

    /* renamed from: a */
    void mo64913a(ProgressListener progressListener);

    @Deprecated
    /* renamed from: a */
    void mo64910a(com.amazonaws.services.p092s3.model.ProgressListener progressListener);

    /* renamed from: b */
    void mo64908b(ProgressListener progressListener);

    @Deprecated
    /* renamed from: b */
    void mo64905b(com.amazonaws.services.p092s3.model.ProgressListener progressListener);

    /* renamed from: f */
    boolean mo64903f();

    /* renamed from: g */
    void mo64849g() throws AmazonClientException, AmazonServiceException, InterruptedException;

    /* renamed from: h */
    AmazonClientException mo64902h() throws InterruptedException;

    /* renamed from: i */
    String mo64901i();

    /* renamed from: j */
    TransferState mo64900j();

    /* renamed from: k */
    TransferProgress mo64899k();
}
