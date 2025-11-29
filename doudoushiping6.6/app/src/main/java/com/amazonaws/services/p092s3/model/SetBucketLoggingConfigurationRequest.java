package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketLoggingConfigurationRequest */
/* loaded from: classes2.dex */
public class SetBucketLoggingConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8828a;

    /* renamed from: b */
    private BucketLoggingConfiguration f8829b;

    public SetBucketLoggingConfigurationRequest(String str, BucketLoggingConfiguration bucketLoggingConfiguration) {
        this.f8828a = str;
        this.f8829b = bucketLoggingConfiguration;
    }

    /* renamed from: a */
    public String m62466a() {
        return this.f8828a;
    }

    /* renamed from: a */
    public void m62464a(String str) {
        this.f8828a = str;
    }

    /* renamed from: b */
    public SetBucketLoggingConfigurationRequest m62461b(String str) {
        m62464a(str);
        return this;
    }

    /* renamed from: b */
    public BucketLoggingConfiguration m62463b() {
        return this.f8829b;
    }

    /* renamed from: a */
    public void m62465a(BucketLoggingConfiguration bucketLoggingConfiguration) {
        this.f8829b = bucketLoggingConfiguration;
    }

    /* renamed from: b */
    public SetBucketLoggingConfigurationRequest m62462b(BucketLoggingConfiguration bucketLoggingConfiguration) {
        m62465a(bucketLoggingConfiguration);
        return this;
    }
}
