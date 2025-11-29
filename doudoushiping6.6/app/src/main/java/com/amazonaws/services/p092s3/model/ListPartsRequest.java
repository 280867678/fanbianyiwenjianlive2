package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.ListPartsRequest */
/* loaded from: classes2.dex */
public class ListPartsRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8680a;

    /* renamed from: b */
    private String f8681b;

    /* renamed from: c */
    private String f8682c;

    /* renamed from: d */
    private Integer f8683d;

    /* renamed from: e */
    private Integer f8684e;

    /* renamed from: f */
    private String f8685f;

    /* renamed from: g */
    private boolean f8686g;

    public ListPartsRequest(String str, String str2, String str3) {
        this.f8680a = str;
        this.f8681b = str2;
        this.f8682c = str3;
    }

    /* renamed from: a */
    public String m62777a() {
        return this.f8680a;
    }

    /* renamed from: a */
    public void m62774a(String str) {
        this.f8680a = str;
    }

    /* renamed from: b */
    public ListPartsRequest m62769b(String str) {
        this.f8680a = str;
        return this;
    }

    /* renamed from: b */
    public String m62772b() {
        return this.f8681b;
    }

    /* renamed from: c */
    public void m62766c(String str) {
        this.f8681b = str;
    }

    /* renamed from: d */
    public ListPartsRequest m62764d(String str) {
        this.f8681b = str;
        return this;
    }

    /* renamed from: c */
    public String m62767c() {
        return this.f8682c;
    }

    /* renamed from: e */
    public void m62762e(String str) {
        this.f8682c = str;
    }

    /* renamed from: f */
    public ListPartsRequest m62760f(String str) {
        this.f8682c = str;
        return this;
    }

    /* renamed from: d */
    public Integer m62765d() {
        return this.f8683d;
    }

    /* renamed from: a */
    public void m62776a(int i) {
        this.f8683d = Integer.valueOf(i);
    }

    /* renamed from: b */
    public ListPartsRequest m62771b(int i) {
        this.f8683d = Integer.valueOf(i);
        return this;
    }

    /* renamed from: e */
    public Integer m62763e() {
        return this.f8684e;
    }

    /* renamed from: a */
    public void m62775a(Integer num) {
        this.f8684e = num;
    }

    /* renamed from: b */
    public ListPartsRequest m62770b(Integer num) {
        this.f8684e = num;
        return this;
    }

    /* renamed from: f */
    public String m62761f() {
        return this.f8685f;
    }

    /* renamed from: g */
    public void m62758g(String str) {
        this.f8685f = str;
    }

    /* renamed from: h */
    public ListPartsRequest m62757h(String str) {
        m62758g(str);
        return this;
    }

    /* renamed from: g */
    public boolean m62759g() {
        return this.f8686g;
    }

    /* renamed from: a */
    public void m62773a(boolean z) {
        this.f8686g = z;
    }

    /* renamed from: b */
    public ListPartsRequest m62768b(boolean z) {
        m62773a(z);
        return this;
    }
}
