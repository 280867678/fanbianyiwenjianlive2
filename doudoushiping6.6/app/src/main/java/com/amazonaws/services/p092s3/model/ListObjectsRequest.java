package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.ListObjectsRequest */
/* loaded from: classes2.dex */
public class ListObjectsRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8652a;

    /* renamed from: b */
    private String f8653b;

    /* renamed from: c */
    private String f8654c;

    /* renamed from: d */
    private String f8655d;

    /* renamed from: e */
    private Integer f8656e;

    /* renamed from: f */
    private String f8657f;

    /* renamed from: g */
    private boolean f8658g;

    public ListObjectsRequest() {
    }

    public ListObjectsRequest(String str, String str2, String str3, String str4, Integer num) {
        m62846a(str);
        m62839c(str2);
        m62835e(str3);
        m62831g(str4);
        m62847a(num);
    }

    /* renamed from: a */
    public String m62848a() {
        return this.f8652a;
    }

    /* renamed from: a */
    public void m62846a(String str) {
        this.f8652a = str;
    }

    /* renamed from: b */
    public ListObjectsRequest m62842b(String str) {
        m62846a(str);
        return this;
    }

    /* renamed from: b */
    public String m62844b() {
        return this.f8653b;
    }

    /* renamed from: c */
    public void m62839c(String str) {
        this.f8653b = str;
    }

    /* renamed from: d */
    public ListObjectsRequest m62837d(String str) {
        m62839c(str);
        return this;
    }

    /* renamed from: c */
    public String m62840c() {
        return this.f8654c;
    }

    /* renamed from: e */
    public void m62835e(String str) {
        this.f8654c = str;
    }

    /* renamed from: f */
    public ListObjectsRequest m62833f(String str) {
        m62835e(str);
        return this;
    }

    /* renamed from: d */
    public String m62838d() {
        return this.f8655d;
    }

    /* renamed from: g */
    public void m62831g(String str) {
        this.f8655d = str;
    }

    /* renamed from: h */
    public ListObjectsRequest m62830h(String str) {
        m62831g(str);
        return this;
    }

    /* renamed from: e */
    public Integer m62836e() {
        return this.f8656e;
    }

    /* renamed from: a */
    public void m62847a(Integer num) {
        this.f8656e = num;
    }

    /* renamed from: b */
    public ListObjectsRequest m62843b(Integer num) {
        m62847a(num);
        return this;
    }

    /* renamed from: f */
    public String m62834f() {
        return this.f8657f;
    }

    /* renamed from: i */
    public void m62829i(String str) {
        this.f8657f = str;
    }

    /* renamed from: j */
    public ListObjectsRequest m62828j(String str) {
        m62829i(str);
        return this;
    }

    /* renamed from: g */
    public boolean m62832g() {
        return this.f8658g;
    }

    /* renamed from: a */
    public void m62845a(boolean z) {
        this.f8658g = z;
    }

    /* renamed from: b */
    public ListObjectsRequest m62841b(boolean z) {
        m62845a(z);
        return this;
    }
}
