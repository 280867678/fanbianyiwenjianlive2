package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.BucketAccelerateConfiguration */
/* loaded from: classes2.dex */
public class BucketAccelerateConfiguration {

    /* renamed from: a */
    private String f8594a;

    public BucketAccelerateConfiguration(String str) {
        m62960a(str);
    }

    public BucketAccelerateConfiguration(BucketAccelerateStatus bucketAccelerateStatus) {
        m62961a(bucketAccelerateStatus);
    }

    /* renamed from: a */
    public String m62962a() {
        return this.f8594a;
    }

    /* renamed from: a */
    public void m62960a(String str) {
        this.f8594a = str;
    }

    /* renamed from: a */
    public void m62961a(BucketAccelerateStatus bucketAccelerateStatus) {
        m62960a(bucketAccelerateStatus.toString());
    }

    /* renamed from: b */
    public BucketAccelerateConfiguration m62957b(String str) {
        m62960a(str);
        return this;
    }

    /* renamed from: b */
    public BucketAccelerateConfiguration m62958b(BucketAccelerateStatus bucketAccelerateStatus) {
        m62961a(bucketAccelerateStatus);
        return this;
    }

    /* renamed from: b */
    public boolean m62959b() {
        return BucketAccelerateStatus.Enabled.toString().equals(m62962a());
    }
}
