package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketTaggingConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketTaggingConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8836a;

    /* renamed from: b */
    private BucketTaggingConfiguration f8837b;

    public SetBucketTaggingConfigurationRequest(String str, BucketTaggingConfiguration bucketTaggingConfiguration) {
        this.f8836a = str;
        this.f8837b = bucketTaggingConfiguration;
    }

    /* renamed from: a */
    public String m62438a() {
        return this.f8836a;
    }

    /* renamed from: a */
    public void m62436a(String str) {
        this.f8836a = str;
    }

    /* renamed from: b */
    public SetBucketTaggingConfigurationRequest m62433b(String str) {
        m62436a(str);
        return this;
    }

    /* renamed from: b */
    public BucketTaggingConfiguration m62435b() {
        return this.f8837b;
    }

    /* renamed from: a */
    public void m62437a(BucketTaggingConfiguration bucketTaggingConfiguration) {
        this.f8837b = bucketTaggingConfiguration;
    }

    /* renamed from: b */
    public SetBucketTaggingConfigurationRequest m62434b(BucketTaggingConfiguration bucketTaggingConfiguration) {
        m62437a(bucketTaggingConfiguration);
        return this;
    }
}
