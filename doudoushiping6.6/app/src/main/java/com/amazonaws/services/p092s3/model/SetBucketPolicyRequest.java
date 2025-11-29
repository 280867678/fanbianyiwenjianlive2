package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketPolicyRequest */
/* loaded from: classes2.dex */
public class SetBucketPolicyRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8832a;

    /* renamed from: b */
    private String f8833b;

    public SetBucketPolicyRequest(String str, String str2) {
        this.f8832a = str;
        this.f8833b = str2;
    }

    /* renamed from: a */
    public String m62450a() {
        return this.f8832a;
    }

    /* renamed from: a */
    public void m62449a(String str) {
        this.f8832a = str;
    }

    /* renamed from: b */
    public SetBucketPolicyRequest m62447b(String str) {
        m62449a(str);
        return this;
    }

    /* renamed from: b */
    public String m62448b() {
        return this.f8833b;
    }

    /* renamed from: c */
    public void m62446c(String str) {
        this.f8833b = str;
    }

    /* renamed from: d */
    public SetBucketPolicyRequest m62445d(String str) {
        m62446c(str);
        return this;
    }
}
