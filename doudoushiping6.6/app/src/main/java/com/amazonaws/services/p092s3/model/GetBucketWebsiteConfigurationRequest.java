package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.GetBucketWebsiteConfigurationRequest */
/* loaded from: classes2.dex */
public class GetBucketWebsiteConfigurationRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8630a;

    public GetBucketWebsiteConfigurationRequest(String str) {
        this.f8630a = str;
    }

    /* renamed from: a */
    public void m62898a(String str) {
        this.f8630a = str;
    }

    /* renamed from: a */
    public String m62899a() {
        return this.f8630a;
    }

    /* renamed from: b */
    public GetBucketWebsiteConfigurationRequest m62897b(String str) {
        m62898a(str);
        return this;
    }
}
