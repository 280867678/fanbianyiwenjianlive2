package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.ResponseHeaderOverrides */
/* loaded from: classes2.dex */
public class ResponseHeaderOverrides extends AmazonWebServiceRequest {

    /* renamed from: g */
    private String f8777g;

    /* renamed from: h */
    private String f8778h;

    /* renamed from: i */
    private String f8779i;

    /* renamed from: j */
    private String f8780j;

    /* renamed from: k */
    private String f8781k;

    /* renamed from: l */
    private String f8782l;

    /* renamed from: d */
    public static final String f8773d = "response-cache-control";

    /* renamed from: e */
    public static final String f8774e = "response-content-disposition";

    /* renamed from: f */
    public static final String f8775f = "response-content-encoding";

    /* renamed from: b */
    public static final String f8771b = "response-content-language";

    /* renamed from: a */
    public static final String f8770a = "response-content-type";

    /* renamed from: c */
    public static final String f8772c = "response-expires";

    /* renamed from: m */
    private static final String[] f8776m = {f8773d, f8774e, f8775f, f8771b, f8770a, f8772c};

    /* renamed from: a */
    public String m62578a() {
        return this.f8777g;
    }

    /* renamed from: a */
    public void m62577a(String str) {
        this.f8777g = str;
    }

    /* renamed from: b */
    public ResponseHeaderOverrides m62575b(String str) {
        m62577a(str);
        return this;
    }

    /* renamed from: b */
    public String m62576b() {
        return this.f8778h;
    }

    /* renamed from: c */
    public void m62573c(String str) {
        this.f8778h = str;
    }

    /* renamed from: d */
    public ResponseHeaderOverrides m62571d(String str) {
        m62573c(str);
        return this;
    }

    /* renamed from: c */
    public String m62574c() {
        return this.f8779i;
    }

    /* renamed from: e */
    public void m62569e(String str) {
        this.f8779i = str;
    }

    /* renamed from: f */
    public ResponseHeaderOverrides m62567f(String str) {
        m62569e(str);
        return this;
    }

    /* renamed from: d */
    public String m62572d() {
        return this.f8780j;
    }

    /* renamed from: g */
    public void m62566g(String str) {
        this.f8780j = str;
    }

    /* renamed from: h */
    public ResponseHeaderOverrides m62565h(String str) {
        m62566g(str);
        return this;
    }

    /* renamed from: e */
    public String m62570e() {
        return this.f8781k;
    }

    /* renamed from: i */
    public void m62564i(String str) {
        this.f8781k = str;
    }

    /* renamed from: j */
    public ResponseHeaderOverrides m62563j(String str) {
        m62564i(str);
        return this;
    }

    /* renamed from: f */
    public String m62568f() {
        return this.f8782l;
    }

    /* renamed from: k */
    public void m62562k(String str) {
        this.f8782l = str;
    }

    /* renamed from: l */
    public ResponseHeaderOverrides m62561l(String str) {
        m62562k(str);
        return this;
    }
}
