package com.amazonaws.services.p092s3.model;

import com.amazonaws.services.p092s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.p092s3.internal.SSEResultBase;

/* renamed from: com.amazonaws.services.s3.model.UploadPartResult */
/* loaded from: classes2.dex */
public class UploadPartResult extends SSEResultBase implements S3RequesterChargedResult {

    /* renamed from: a */
    private int f8853a;

    /* renamed from: b */
    private String f8854b;

    /* renamed from: c */
    private boolean f8855c;

    /* renamed from: a */
    public int m62407a() {
        return this.f8853a;
    }

    /* renamed from: a */
    public void m62406a(int i) {
        this.f8853a = i;
    }

    /* renamed from: b */
    public String m62404b() {
        return this.f8854b;
    }

    /* renamed from: a */
    public void m62405a(String str) {
        this.f8854b = str;
    }

    /* renamed from: c */
    public PartETag m62403c() {
        return new PartETag(this.f8853a, this.f8854b);
    }

    @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
        return this.f8855c;
    }

    @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
        this.f8855c = z;
    }
}
