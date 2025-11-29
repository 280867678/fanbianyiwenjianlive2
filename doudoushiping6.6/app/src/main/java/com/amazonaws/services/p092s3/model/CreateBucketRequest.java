package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.CreateBucketRequest */
/* loaded from: classes2.dex */
public class CreateBucketRequest extends AmazonWebServiceRequest implements S3AccelerateUnsupported {

    /* renamed from: a */
    private String f8606a;

    /* renamed from: b */
    private String f8607b;

    /* renamed from: c */
    private CannedAccessControlList f8608c;

    /* renamed from: d */
    private AccessControlList f8609d;

    public CreateBucketRequest(String str) {
        this(str, Region.US_Standard);
    }

    public CreateBucketRequest(String str, Region region) {
        this(str, region.toString());
    }

    public CreateBucketRequest(String str, String str2) {
        m62931a(str);
        m62927b(str2);
    }

    /* renamed from: a */
    public void m62931a(String str) {
        this.f8606a = str;
    }

    /* renamed from: a */
    public String m62934a() {
        return this.f8606a;
    }

    /* renamed from: b */
    public void m62927b(String str) {
        this.f8607b = str;
    }

    /* renamed from: b */
    public String m62930b() {
        return this.f8607b;
    }

    /* renamed from: c */
    public CannedAccessControlList m62926c() {
        return this.f8608c;
    }

    /* renamed from: a */
    public void m62932a(CannedAccessControlList cannedAccessControlList) {
        this.f8608c = cannedAccessControlList;
    }

    /* renamed from: b */
    public CreateBucketRequest m62928b(CannedAccessControlList cannedAccessControlList) {
        m62932a(cannedAccessControlList);
        return this;
    }

    /* renamed from: d */
    public AccessControlList m62925d() {
        return this.f8609d;
    }

    /* renamed from: a */
    public void m62933a(AccessControlList accessControlList) {
        this.f8609d = accessControlList;
    }

    /* renamed from: b */
    public CreateBucketRequest m62929b(AccessControlList accessControlList) {
        m62933a(accessControlList);
        return this;
    }
}
