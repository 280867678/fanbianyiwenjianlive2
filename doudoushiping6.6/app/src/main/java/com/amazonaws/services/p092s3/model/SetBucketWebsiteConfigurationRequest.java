package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketWebsiteConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketWebsiteConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8841a;

    /* renamed from: b */
    private BucketWebsiteConfiguration f8842b;

    public SetBucketWebsiteConfigurationRequest(String str, BucketWebsiteConfiguration bucketWebsiteConfiguration) {
        this.f8841a = str;
        this.f8842b = bucketWebsiteConfiguration;
    }

    /* renamed from: a */
    public void m62421a(String str) {
        this.f8841a = str;
    }

    /* renamed from: a */
    public String m62423a() {
        return this.f8841a;
    }

    /* renamed from: b */
    public SetBucketWebsiteConfigurationRequest m62418b(String str) {
        m62421a(str);
        return this;
    }

    /* renamed from: a */
    public void m62422a(BucketWebsiteConfiguration bucketWebsiteConfiguration) {
        this.f8842b = bucketWebsiteConfiguration;
    }

    /* renamed from: b */
    public BucketWebsiteConfiguration m62420b() {
        return this.f8842b;
    }

    /* renamed from: b */
    public SetBucketWebsiteConfigurationRequest m62419b(BucketWebsiteConfiguration bucketWebsiteConfiguration) {
        m62422a(bucketWebsiteConfiguration);
        return this;
    }
}
