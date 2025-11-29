package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketReplicationConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketReplicationConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8834a;

    /* renamed from: b */
    private BucketReplicationConfiguration f8835b;

    public SetBucketReplicationConfigurationRequest() {
    }

    public SetBucketReplicationConfigurationRequest(String str, BucketReplicationConfiguration bucketReplicationConfiguration) {
        this.f8834a = str;
        this.f8835b = bucketReplicationConfiguration;
    }

    /* renamed from: a */
    public String m62444a() {
        return this.f8834a;
    }

    /* renamed from: a */
    public void m62442a(String str) {
        this.f8834a = str;
    }

    /* renamed from: b */
    public SetBucketReplicationConfigurationRequest m62439b(String str) {
        m62442a(str);
        return this;
    }

    /* renamed from: b */
    public BucketReplicationConfiguration m62441b() {
        return this.f8835b;
    }

    /* renamed from: a */
    public void m62443a(BucketReplicationConfiguration bucketReplicationConfiguration) {
        this.f8835b = bucketReplicationConfiguration;
    }

    /* renamed from: b */
    public SetBucketReplicationConfigurationRequest m62440b(BucketReplicationConfiguration bucketReplicationConfiguration) {
        m62443a(bucketReplicationConfiguration);
        return this;
    }
}
