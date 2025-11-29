package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.ListMultipartUploadsRequest */
/* loaded from: classes2.dex */
public class ListMultipartUploadsRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8645a;

    /* renamed from: b */
    private String f8646b;

    /* renamed from: c */
    private String f8647c;

    /* renamed from: d */
    private Integer f8648d;

    /* renamed from: e */
    private String f8649e;

    /* renamed from: f */
    private String f8650f;

    /* renamed from: g */
    private String f8651g;

    public ListMultipartUploadsRequest(String str) {
        this.f8645a = str;
    }

    /* renamed from: a */
    public String m62869a() {
        return this.f8645a;
    }

    /* renamed from: a */
    public void m62866a(String str) {
        this.f8645a = str;
    }

    /* renamed from: b */
    public ListMultipartUploadsRequest m62864b(String str) {
        this.f8645a = str;
        return this;
    }

    /* renamed from: b */
    public Integer m62865b() {
        return this.f8648d;
    }

    /* renamed from: a */
    public void m62867a(Integer num) {
        this.f8648d = num;
    }

    /* renamed from: a */
    public ListMultipartUploadsRequest m62868a(int i) {
        this.f8648d = Integer.valueOf(i);
        return this;
    }

    /* renamed from: c */
    public String m62863c() {
        return this.f8649e;
    }

    /* renamed from: c */
    public void m62862c(String str) {
        this.f8649e = str;
    }

    /* renamed from: d */
    public ListMultipartUploadsRequest m62860d(String str) {
        this.f8649e = str;
        return this;
    }

    /* renamed from: d */
    public String m62861d() {
        return this.f8650f;
    }

    /* renamed from: e */
    public void m62858e(String str) {
        this.f8650f = str;
    }

    /* renamed from: f */
    public ListMultipartUploadsRequest m62856f(String str) {
        this.f8650f = str;
        return this;
    }

    /* renamed from: e */
    public String m62859e() {
        return this.f8646b;
    }

    /* renamed from: g */
    public void m62854g(String str) {
        this.f8646b = str;
    }

    /* renamed from: h */
    public ListMultipartUploadsRequest m62853h(String str) {
        m62854g(str);
        return this;
    }

    /* renamed from: f */
    public String m62857f() {
        return this.f8647c;
    }

    /* renamed from: i */
    public void m62852i(String str) {
        this.f8647c = str;
    }

    /* renamed from: j */
    public ListMultipartUploadsRequest m62851j(String str) {
        m62852i(str);
        return this;
    }

    /* renamed from: g */
    public String m62855g() {
        return this.f8651g;
    }

    /* renamed from: k */
    public void m62850k(String str) {
        this.f8651g = str;
    }

    /* renamed from: l */
    public ListMultipartUploadsRequest m62849l(String str) {
        m62850k(str);
        return this;
    }
}
