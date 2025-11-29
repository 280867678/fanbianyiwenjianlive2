package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;

/* renamed from: com.amazonaws.services.s3.model.RestoreObjectRequest */
/* loaded from: classes2.dex */
public class RestoreObjectRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private int f8783a;

    /* renamed from: b */
    private String f8784b;

    /* renamed from: c */
    private String f8785c;

    /* renamed from: d */
    private String f8786d;

    /* renamed from: e */
    private boolean f8787e;

    public RestoreObjectRequest(String str, String str2) {
        this(str, str2, -1);
    }

    public RestoreObjectRequest(String str, String str2, int i) {
        this.f8784b = str;
        this.f8785c = str2;
        this.f8783a = i;
    }

    /* renamed from: a */
    public String m62560a() {
        return this.f8784b;
    }

    /* renamed from: a */
    public RestoreObjectRequest m62558a(String str) {
        this.f8784b = str;
        return this;
    }

    /* renamed from: b */
    public void m62554b(String str) {
        this.f8784b = str;
    }

    /* renamed from: b */
    public String m62556b() {
        return this.f8785c;
    }

    /* renamed from: c */
    public void m62551c(String str) {
        this.f8785c = str;
    }

    /* renamed from: d */
    public RestoreObjectRequest m62549d(String str) {
        this.f8785c = str;
        return this;
    }

    /* renamed from: c */
    public String m62552c() {
        return this.f8786d;
    }

    /* renamed from: e */
    public void m62547e(String str) {
        this.f8786d = str;
    }

    /* renamed from: f */
    public RestoreObjectRequest m62546f(String str) {
        this.f8786d = str;
        return this;
    }

    /* renamed from: a */
    public void m62559a(int i) {
        this.f8783a = i;
    }

    /* renamed from: d */
    public int m62550d() {
        return this.f8783a;
    }

    /* renamed from: b */
    public RestoreObjectRequest m62555b(int i) {
        this.f8783a = i;
        return this;
    }

    /* renamed from: e */
    public boolean m62548e() {
        return this.f8787e;
    }

    /* renamed from: a */
    public void m62557a(boolean z) {
        this.f8787e = z;
    }

    /* renamed from: b */
    public RestoreObjectRequest m62553b(boolean z) {
        m62557a(z);
        return this;
    }
}
