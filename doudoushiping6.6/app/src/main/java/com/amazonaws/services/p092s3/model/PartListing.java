package com.amazonaws.services.p092s3.model;

import com.amazonaws.services.p092s3.internal.S3RequesterChargedResult;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.PartListing */
/* loaded from: classes2.dex */
public class PartListing implements S3RequesterChargedResult {

    /* renamed from: a */
    private String f8721a;

    /* renamed from: b */
    private String f8722b;

    /* renamed from: c */
    private String f8723c;

    /* renamed from: d */
    private Integer f8724d;

    /* renamed from: e */
    private Integer f8725e;

    /* renamed from: f */
    private String f8726f;

    /* renamed from: g */
    private Owner f8727g;

    /* renamed from: h */
    private Owner f8728h;

    /* renamed from: i */
    private String f8729i;

    /* renamed from: j */
    private boolean f8730j;

    /* renamed from: k */
    private Integer f8731k;

    /* renamed from: l */
    private List<PartSummary> f8732l;

    /* renamed from: m */
    private Date f8733m;

    /* renamed from: n */
    private String f8734n;

    /* renamed from: o */
    private boolean f8735o;

    /* renamed from: a */
    public String m62678a() {
        return this.f8721a;
    }

    /* renamed from: a */
    public void m62675a(String str) {
        this.f8721a = str;
    }

    /* renamed from: b */
    public String m62671b() {
        return this.f8722b;
    }

    /* renamed from: b */
    public void m62668b(String str) {
        this.f8722b = str;
    }

    /* renamed from: c */
    public String m62667c() {
        return this.f8723c;
    }

    /* renamed from: c */
    public void m62665c(String str) {
        this.f8723c = str;
    }

    /* renamed from: d */
    public Owner m62664d() {
        return this.f8727g;
    }

    /* renamed from: a */
    public void m62676a(Owner owner) {
        this.f8727g = owner;
    }

    /* renamed from: e */
    public Owner m62662e() {
        return this.f8728h;
    }

    /* renamed from: b */
    public void m62669b(Owner owner) {
        this.f8728h = owner;
    }

    /* renamed from: f */
    public String m62660f() {
        return this.f8729i;
    }

    /* renamed from: d */
    public void m62663d(String str) {
        this.f8729i = str;
    }

    /* renamed from: g */
    public Integer m62658g() {
        return this.f8725e;
    }

    /* renamed from: a */
    public void m62677a(int i) {
        this.f8725e = Integer.valueOf(i);
    }

    /* renamed from: h */
    public Integer m62657h() {
        return this.f8731k;
    }

    /* renamed from: b */
    public void m62670b(int i) {
        this.f8731k = Integer.valueOf(i);
    }

    /* renamed from: i */
    public Integer m62656i() {
        return this.f8724d;
    }

    /* renamed from: c */
    public void m62666c(int i) {
        this.f8724d = Integer.valueOf(i);
    }

    /* renamed from: j */
    public String m62655j() {
        return this.f8726f;
    }

    /* renamed from: e */
    public void m62661e(String str) {
        this.f8726f = str;
    }

    /* renamed from: k */
    public boolean m62654k() {
        return this.f8730j;
    }

    /* renamed from: a */
    public void m62672a(boolean z) {
        this.f8730j = z;
    }

    /* renamed from: l */
    public List<PartSummary> m62653l() {
        if (this.f8732l == null) {
            this.f8732l = new ArrayList();
        }
        return this.f8732l;
    }

    /* renamed from: a */
    public void m62673a(List<PartSummary> list) {
        this.f8732l = list;
    }

    /* renamed from: m */
    public Date m62652m() {
        return this.f8733m;
    }

    /* renamed from: a */
    public void m62674a(Date date) {
        this.f8733m = date;
    }

    /* renamed from: n */
    public String m62651n() {
        return this.f8734n;
    }

    /* renamed from: f */
    public void m62659f(String str) {
        this.f8734n = str;
    }

    @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
        return this.f8735o;
    }

    @Override // com.amazonaws.services.p092s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
        this.f8735o = z;
    }
}
