package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.SetBucketAclRequest */
/* loaded from: classes2.dex */
public class SetBucketAclRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8821a;

    /* renamed from: b */
    private AccessControlList f8822b;

    /* renamed from: c */
    private CannedAccessControlList f8823c;

    public SetBucketAclRequest(String str, AccessControlList accessControlList) {
        this.f8821a = str;
        this.f8822b = accessControlList;
        this.f8823c = null;
    }

    public SetBucketAclRequest(String str, CannedAccessControlList cannedAccessControlList) {
        this.f8821a = str;
        this.f8822b = null;
        this.f8823c = cannedAccessControlList;
    }

    /* renamed from: a */
    public String m62481a() {
        return this.f8821a;
    }

    /* renamed from: b */
    public AccessControlList m62480b() {
        return this.f8822b;
    }

    /* renamed from: c */
    public CannedAccessControlList m62479c() {
        return this.f8823c;
    }
}
