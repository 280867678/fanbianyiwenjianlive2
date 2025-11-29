package com.amazonaws.services.p092s3.model;

/* renamed from: com.amazonaws.services.s3.model.PartETag */
/* loaded from: classes2.dex */
public class PartETag {

    /* renamed from: a */
    private int f8719a;

    /* renamed from: b */
    private String f8720b;

    public PartETag(int i, String str) {
        this.f8719a = i;
        this.f8720b = str;
    }

    /* renamed from: a */
    public int m62684a() {
        return this.f8719a;
    }

    /* renamed from: a */
    public void m62683a(int i) {
        this.f8719a = i;
    }

    /* renamed from: b */
    public PartETag m62680b(int i) {
        this.f8719a = i;
        return this;
    }

    /* renamed from: b */
    public String m62681b() {
        return this.f8720b;
    }

    /* renamed from: a */
    public void m62682a(String str) {
        this.f8720b = str;
    }

    /* renamed from: b */
    public PartETag m62679b(String str) {
        this.f8720b = str;
        return this;
    }
}
