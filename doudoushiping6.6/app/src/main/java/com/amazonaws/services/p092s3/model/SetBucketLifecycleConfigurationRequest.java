package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketLifecycleConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketLifecycleConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8826a;

    /* renamed from: b */
    private BucketLifecycleConfiguration f8827b;

    public SetBucketLifecycleConfigurationRequest(String str, BucketLifecycleConfiguration bucketLifecycleConfiguration) {
        this.f8826a = str;
        this.f8827b = bucketLifecycleConfiguration;
    }

    /* renamed from: a */
    public String m62472a() {
        return this.f8826a;
    }

    /* renamed from: a */
    public void m62470a(String str) {
        this.f8826a = str;
    }

    /* renamed from: b */
    public SetBucketLifecycleConfigurationRequest m62467b(String str) {
        m62470a(str);
        return this;
    }

    /* renamed from: b */
    public BucketLifecycleConfiguration m62469b() {
        return this.f8827b;
    }

    /* renamed from: a */
    public void m62471a(BucketLifecycleConfiguration bucketLifecycleConfiguration) {
        this.f8827b = bucketLifecycleConfiguration;
    }

    /* renamed from: b */
    public SetBucketLifecycleConfigurationRequest m62468b(BucketLifecycleConfiguration bucketLifecycleConfiguration) {
        m62471a(bucketLifecycleConfiguration);
        return this;
    }
}
