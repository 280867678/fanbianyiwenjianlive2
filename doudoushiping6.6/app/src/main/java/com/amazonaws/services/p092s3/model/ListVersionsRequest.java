package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.ListVersionsRequest */
/* loaded from: classes2.dex */
public class ListVersionsRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8687a;

    /* renamed from: b */
    private String f8688b;

    /* renamed from: c */
    private String f8689c;

    /* renamed from: d */
    private String f8690d;

    /* renamed from: e */
    private String f8691e;

    /* renamed from: f */
    private Integer f8692f;

    /* renamed from: g */
    private String f8693g;

    public ListVersionsRequest() {
    }

    public ListVersionsRequest(String str, String str2, String str3, String str4, String str5, Integer num) {
        m62754a(str);
        m62749c(str2);
        m62745e(str3);
        m62741g(str4);
        m62739i(str5);
        m62755a(num);
    }

    /* renamed from: a */
    public String m62756a() {
        return this.f8687a;
    }

    /* renamed from: a */
    public void m62754a(String str) {
        this.f8687a = str;
    }

    /* renamed from: b */
    public ListVersionsRequest m62751b(String str) {
        m62754a(str);
        return this;
    }

    /* renamed from: b */
    public String m62753b() {
        return this.f8688b;
    }

    /* renamed from: c */
    public void m62749c(String str) {
        this.f8688b = str;
    }

    /* renamed from: d */
    public ListVersionsRequest m62747d(String str) {
        m62749c(str);
        return this;
    }

    /* renamed from: c */
    public String m62750c() {
        return this.f8689c;
    }

    /* renamed from: e */
    public void m62745e(String str) {
        this.f8689c = str;
    }

    /* renamed from: f */
    public ListVersionsRequest m62743f(String str) {
        m62745e(str);
        return this;
    }

    /* renamed from: d */
    public String m62748d() {
        return this.f8690d;
    }

    /* renamed from: g */
    public void m62741g(String str) {
        this.f8690d = str;
    }

    /* renamed from: h */
    public ListVersionsRequest m62740h(String str) {
        m62741g(str);
        return this;
    }

    /* renamed from: e */
    public String m62746e() {
        return this.f8691e;
    }

    /* renamed from: i */
    public void m62739i(String str) {
        this.f8691e = str;
    }

    /* renamed from: j */
    public ListVersionsRequest m62738j(String str) {
        m62739i(str);
        return this;
    }

    /* renamed from: f */
    public Integer m62744f() {
        return this.f8692f;
    }

    /* renamed from: a */
    public void m62755a(Integer num) {
        this.f8692f = num;
    }

    /* renamed from: b */
    public ListVersionsRequest m62752b(Integer num) {
        m62755a(num);
        return this;
    }

    /* renamed from: g */
    public String m62742g() {
        return this.f8693g;
    }

    /* renamed from: k */
    public void m62737k(String str) {
        this.f8693g = str;
    }

    /* renamed from: l */
    public ListVersionsRequest m62736l(String str) {
        m62737k(str);
        return this;
    }
}
