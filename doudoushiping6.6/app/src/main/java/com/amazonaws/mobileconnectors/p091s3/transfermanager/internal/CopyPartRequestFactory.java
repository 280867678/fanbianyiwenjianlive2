package com.amazonaws.mobileconnectors.p091s3.transfermanager.internal;

import com.amazonaws.services.p092s3.model.CopyObjectRequest;
import com.amazonaws.services.p092s3.model.CopyPartRequest;

/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.internal.CopyPartRequestFactory */
/* loaded from: classes2.dex */
public class CopyPartRequestFactory {

    /* renamed from: a */
    private final String f7444a;

    /* renamed from: b */
    private final long f7445b;

    /* renamed from: c */
    private final CopyObjectRequest f7446c;

    /* renamed from: d */
    private int f7447d = 1;

    /* renamed from: e */
    private long f7448e = 0;

    /* renamed from: f */
    private long f7449f;

    public CopyPartRequestFactory(CopyObjectRequest copyObjectRequest, String str, long j, long j2) {
        this.f7446c = copyObjectRequest;
        this.f7444a = str;
        this.f7445b = j;
        this.f7449f = j2;
    }

    /* renamed from: a */
    public synchronized boolean m64870a() {
        return this.f7449f > 0;
    }

    /* renamed from: b */
    public synchronized CopyPartRequest m64868b() {
        CopyPartRequest withDestinationSSECustomerKey;
        long min = Math.min(this.f7445b, this.f7449f);
        CopyPartRequest withUploadId = new CopyPartRequest().withSourceBucketName(this.f7446c.getSourceBucketName()).withSourceKey(this.f7446c.getSourceKey()).withUploadId(this.f7444a);
        int i = this.f7447d;
        this.f7447d = i + 1;
        withDestinationSSECustomerKey = withUploadId.withPartNumber(i).withDestinationBucketName(this.f7446c.getDestinationBucketName()).withDestinationKey(this.f7446c.getDestinationKey()).withSourceVersionId(this.f7446c.getSourceVersionId()).withFirstByte(new Long(this.f7448e)).withLastByte(new Long((this.f7448e + min) - 1)).withSourceSSECustomerKey(this.f7446c.getSourceSSECustomerKey()).withDestinationSSECustomerKey(this.f7446c.getDestinationSSECustomerKey());
        m64869a(withDestinationSSECustomerKey);
        this.f7448e += min;
        this.f7449f -= min;
        return withDestinationSSECustomerKey;
    }

    /* renamed from: a */
    private void m64869a(CopyPartRequest copyPartRequest) {
        if (this.f7446c.getMatchingETagConstraints() != null) {
            copyPartRequest.setMatchingETagConstraints(this.f7446c.getMatchingETagConstraints());
        }
        if (this.f7446c.getModifiedSinceConstraint() != null) {
            copyPartRequest.setModifiedSinceConstraint(this.f7446c.getModifiedSinceConstraint());
        }
        if (this.f7446c.getNonmatchingETagConstraints() != null) {
            copyPartRequest.setNonmatchingETagConstraints(this.f7446c.getNonmatchingETagConstraints());
        }
        if (this.f7446c.getSourceVersionId() != null) {
            copyPartRequest.setSourceVersionId(this.f7446c.getSourceVersionId());
        }
        if (this.f7446c.getUnmodifiedSinceConstraint() != null) {
            copyPartRequest.setUnmodifiedSinceConstraint(this.f7446c.getUnmodifiedSinceConstraint());
        }
    }
}
