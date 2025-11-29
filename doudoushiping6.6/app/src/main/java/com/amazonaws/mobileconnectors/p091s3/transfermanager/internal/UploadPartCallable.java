package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.PartETag;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import java.util.concurrent.Callable;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadPartCallable */
/* loaded from: classes2.dex */
public class UploadPartCallable implements Callable<PartETag> {

    /* renamed from: a */
    private final AmazonS3 f7496a;

    /* renamed from: b */
    private final UploadPartRequest f7497b;

    public UploadPartCallable(AmazonS3 amazonS3, UploadPartRequest uploadPartRequest) {
        this.f7496a = amazonS3;
        this.f7497b = uploadPartRequest;
    }

    /* renamed from: a */
    public PartETag call() throws Exception {
        return this.f7496a.mo63275a(this.f7497b).m62403c();
    }
}
