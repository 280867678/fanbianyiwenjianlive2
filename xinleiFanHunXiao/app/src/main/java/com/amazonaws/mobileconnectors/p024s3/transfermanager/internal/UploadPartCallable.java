package com.amazonaws.mobileconnectors.p024s3.transfermanager.internal;

import com.amazonaws.services.p025s3.AmazonS3;
import com.amazonaws.services.p025s3.model.PartETag;
import com.amazonaws.services.p025s3.model.UploadPartRequest;
import java.util.concurrent.Callable;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadPartCallable */
/* loaded from: classes.dex */
public class UploadPartCallable implements Callable<PartETag> {
    private final UploadPartRequest request;

    /* renamed from: s3 */
    private final AmazonS3 f832s3;

    public UploadPartCallable(AmazonS3 amazonS3, UploadPartRequest uploadPartRequest) {
        this.f832s3 = amazonS3;
        this.request = uploadPartRequest;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public PartETag call() throws Exception {
        return this.f832s3.uploadPart(this.request).getPartETag();
    }
}
