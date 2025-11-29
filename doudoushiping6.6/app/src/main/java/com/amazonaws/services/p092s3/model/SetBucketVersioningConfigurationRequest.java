package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketVersioningConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketVersioningConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8838a;

    /* renamed from: b */
    private BucketVersioningConfiguration f8839b;

    /* renamed from: c */
    private MultiFactorAuthentication f8840c;

    public SetBucketVersioningConfigurationRequest(String str, BucketVersioningConfiguration bucketVersioningConfiguration) {
        this.f8838a = str;
        this.f8839b = bucketVersioningConfiguration;
    }

    public SetBucketVersioningConfigurationRequest(String str, BucketVersioningConfiguration bucketVersioningConfiguration, MultiFactorAuthentication multiFactorAuthentication) {
        this(str, bucketVersioningConfiguration);
        this.f8840c = multiFactorAuthentication;
    }

    /* renamed from: a */
    public String m62432a() {
        return this.f8838a;
    }

    /* renamed from: a */
    public void m62429a(String str) {
        this.f8838a = str;
    }

    /* renamed from: b */
    public SetBucketVersioningConfigurationRequest m62425b(String str) {
        m62429a(str);
        return this;
    }

    /* renamed from: b */
    public BucketVersioningConfiguration m62428b() {
        return this.f8839b;
    }

    /* renamed from: a */
    public void m62431a(BucketVersioningConfiguration bucketVersioningConfiguration) {
        this.f8839b = bucketVersioningConfiguration;
    }

    /* renamed from: b */
    public SetBucketVersioningConfigurationRequest m62427b(BucketVersioningConfiguration bucketVersioningConfiguration) {
        m62431a(bucketVersioningConfiguration);
        return this;
    }

    /* renamed from: c */
    public MultiFactorAuthentication m62424c() {
        return this.f8840c;
    }

    /* renamed from: a */
    public void m62430a(MultiFactorAuthentication multiFactorAuthentication) {
        this.f8840c = multiFactorAuthentication;
    }

    /* renamed from: b */
    public SetBucketVersioningConfigurationRequest m62426b(MultiFactorAuthentication multiFactorAuthentication) {
        m62430a(multiFactorAuthentication);
        return this;
    }
}
