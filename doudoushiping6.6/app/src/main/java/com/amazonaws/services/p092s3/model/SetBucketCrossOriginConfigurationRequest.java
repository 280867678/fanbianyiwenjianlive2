package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketCrossOriginConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketCrossOriginConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8824a;

    /* renamed from: b */
    private BucketCrossOriginConfiguration f8825b;

    public SetBucketCrossOriginConfigurationRequest(String str, BucketCrossOriginConfiguration bucketCrossOriginConfiguration) {
        this.f8824a = str;
        this.f8825b = bucketCrossOriginConfiguration;
    }

    /* renamed from: a */
    public String m62478a() {
        return this.f8824a;
    }

    /* renamed from: a */
    public void m62476a(String str) {
        this.f8824a = str;
    }

    /* renamed from: b */
    public SetBucketCrossOriginConfigurationRequest m62473b(String str) {
        m62476a(str);
        return this;
    }

    /* renamed from: b */
    public BucketCrossOriginConfiguration m62475b() {
        return this.f8825b;
    }

    /* renamed from: a */
    public void m62477a(BucketCrossOriginConfiguration bucketCrossOriginConfiguration) {
        this.f8825b = bucketCrossOriginConfiguration;
    }

    /* renamed from: b */
    public SetBucketCrossOriginConfigurationRequest m62474b(BucketCrossOriginConfiguration bucketCrossOriginConfiguration) {
        m62477a(bucketCrossOriginConfiguration);
        return this;
    }
}
