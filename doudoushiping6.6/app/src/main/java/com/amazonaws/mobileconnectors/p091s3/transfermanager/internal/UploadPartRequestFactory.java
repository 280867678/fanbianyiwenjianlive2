package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.services.p092s3.internal.InputSubstream;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.SSECustomerKey;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import java.io.File;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadPartRequestFactory */
/* loaded from: classes2.dex */
public class UploadPartRequestFactory {

    /* renamed from: a */
    private final String f7498a;

    /* renamed from: b */
    private final String f7499b;

    /* renamed from: c */
    private final String f7500c;

    /* renamed from: d */
    private final long f7501d;

    /* renamed from: e */
    private final File f7502e;

    /* renamed from: f */
    private final PutObjectRequest f7503f;

    /* renamed from: g */
    private int f7504g = 1;

    /* renamed from: h */
    private long f7505h = 0;

    /* renamed from: i */
    private long f7506i;

    /* renamed from: j */
    private SSECustomerKey f7507j;

    public UploadPartRequestFactory(PutObjectRequest putObjectRequest, String str, long j) {
        this.f7503f = putObjectRequest;
        this.f7500c = str;
        this.f7501d = j;
        this.f7498a = putObjectRequest.getBucketName();
        this.f7499b = putObjectRequest.getKey();
        this.f7502e = TransferManagerUtils.m64840b(putObjectRequest);
        this.f7506i = TransferManagerUtils.m64843a(putObjectRequest);
        this.f7507j = putObjectRequest.getSSECustomerKey();
    }

    /* renamed from: a */
    public synchronized boolean m64795a() {
        return this.f7506i > 0;
    }

    /* renamed from: b */
    public synchronized UploadPartRequest m64794b() {
        UploadPartRequest uploadPartRequest;
        long min = Math.min(this.f7501d, this.f7506i);
        boolean z = this.f7506i - min <= 0;
        if (this.f7503f.getInputStream() != null) {
            UploadPartRequest withInputStream = new UploadPartRequest().withBucketName(this.f7498a).withKey(this.f7499b).withUploadId(this.f7500c).withInputStream(new InputSubstream(this.f7503f.getInputStream(), 0L, min, z));
            int i = this.f7504g;
            this.f7504g = i + 1;
            uploadPartRequest = withInputStream.withPartNumber(i).withPartSize(min);
        } else {
            UploadPartRequest withFileOffset = new UploadPartRequest().withBucketName(this.f7498a).withKey(this.f7499b).withUploadId(this.f7500c).withFile(this.f7502e).withFileOffset(this.f7505h);
            int i2 = this.f7504g;
            this.f7504g = i2 + 1;
            uploadPartRequest = withFileOffset.withPartNumber(i2).withPartSize(min);
        }
        if (this.f7507j != null) {
            uploadPartRequest.setSSECustomerKey(this.f7507j);
        }
        this.f7505h += min;
        this.f7506i -= min;
        uploadPartRequest.setLastPart(z);
        uploadPartRequest.setGeneralProgressListener(this.f7503f.getGeneralProgressListener());
        return uploadPartRequest;
    }
}
