package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.services.p092s3.AmazonS3;
import com.amazonaws.services.p092s3.model.CopyPartRequest;
import com.amazonaws.services.p092s3.model.PartETag;
import java.util.concurrent.Callable;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyPartCallable */
/* loaded from: classes2.dex */
public class CopyPartCallable implements Callable<PartETag> {

    /* renamed from: a */
    private final AmazonS3 f7442a;

    /* renamed from: b */
    private final CopyPartRequest f7443b;

    public CopyPartCallable(AmazonS3 amazonS3, CopyPartRequest copyPartRequest) {
        this.f7442a = amazonS3;
        this.f7443b = copyPartRequest;
    }

    /* renamed from: a */
    public PartETag call() throws Exception {
        return this.f7442a.mo63280a(this.f7443b).getPartETag();
    }
}
