package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketAccelerateConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketAccelerateConfigurationRequest extends AmazonWebServiceRequest implements S3AccelerateUnsupported {

    /* renamed from: a */
    private String f8819a;

    /* renamed from: b */
    private BucketAccelerateConfiguration f8820b;

    public SetBucketAccelerateConfigurationRequest(String str, BucketAccelerateConfiguration bucketAccelerateConfiguration) {
        this.f8819a = str;
        this.f8820b = bucketAccelerateConfiguration;
    }

    /* renamed from: a */
    public String m62487a() {
        return this.f8819a;
    }

    /* renamed from: a */
    public void m62485a(String str) {
        this.f8819a = str;
    }

    /* renamed from: b */
    public SetBucketAccelerateConfigurationRequest m62482b(String str) {
        m62485a(str);
        return this;
    }

    /* renamed from: b */
    public BucketAccelerateConfiguration m62484b() {
        return this.f8820b;
    }

    /* renamed from: a */
    public void m62486a(BucketAccelerateConfiguration bucketAccelerateConfiguration) {
        this.f8820b = bucketAccelerateConfiguration;
    }

    /* renamed from: b */
    public SetBucketAccelerateConfigurationRequest m62483b(BucketAccelerateConfiguration bucketAccelerateConfiguration) {
        m62486a(bucketAccelerateConfiguration);
        return this;
    }
}
