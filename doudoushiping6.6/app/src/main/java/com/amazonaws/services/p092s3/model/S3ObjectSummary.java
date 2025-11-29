package com.amazonaws.services.p092s3.model;

import java.util.Date;

/* renamed from: com.amazonaws.services.s3.model.S3ObjectSummary */
/* loaded from: classes2.dex */
public class S3ObjectSummary {

    /* renamed from: a */
    protected String f8798a;

    /* renamed from: b */
    protected String f8799b;

    /* renamed from: c */
    protected String f8800c;

    /* renamed from: d */
    protected long f8801d;

    /* renamed from: e */
    protected Date f8802e;

    /* renamed from: f */
    protected String f8803f;

    /* renamed from: g */
    protected Owner f8804g;

    /* renamed from: a */
    public String m62529a() {
        return this.f8798a;
    }

    /* renamed from: a */
    public void m62526a(String str) {
        this.f8798a = str;
    }

    /* renamed from: b */
    public String m62524b() {
        return this.f8799b;
    }

    /* renamed from: b */
    public void m62523b(String str) {
        this.f8799b = str;
    }

    /* renamed from: c */
    public String m62522c() {
        return this.f8800c;
    }

    /* renamed from: c */
    public void m62521c(String str) {
        this.f8800c = str;
    }

    /* renamed from: d */
    public long m62520d() {
        return this.f8801d;
    }

    /* renamed from: a */
    public void m62528a(long j) {
        this.f8801d = j;
    }

    /* renamed from: e */
    public Date m62518e() {
        return this.f8802e;
    }

    /* renamed from: a */
    public void m62525a(Date date) {
        this.f8802e = date;
    }

    /* renamed from: f */
    public Owner m62517f() {
        return this.f8804g;
    }

    /* renamed from: a */
    public void m62527a(Owner owner) {
        this.f8804g = owner;
    }

    /* renamed from: g */
    public String m62516g() {
        return this.f8803f;
    }

    /* renamed from: d */
    public void m62519d(String str) {
        this.f8803f = str;
    }

    public String toString() {
        return "S3ObjectSummary{bucketName='" + this.f8798a + "', key='" + this.f8799b + "', eTag='" + this.f8800c + "', size=" + this.f8801d + ", lastModified=" + this.f8802e + ", storageClass='" + this.f8803f + "', owner=" + this.f8804g + '}';
    }
}
