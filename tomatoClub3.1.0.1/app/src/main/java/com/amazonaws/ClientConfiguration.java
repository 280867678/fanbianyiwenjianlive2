package com.amazonaws;

import com.amazonaws.retry.PredefinedRetryPolicies;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.util.VersionInfoUtils;
import javax.net.ssl.TrustManager;

/* loaded from: classes.dex */
public class ClientConfiguration {
    public static final String k = VersionInfoUtils.b();
    public static final RetryPolicy l = PredefinedRetryPolicies.b;
    private String g;
    private String a = k;
    private int b = -1;
    private RetryPolicy c = l;
    private Protocol d = Protocol.HTTPS;
    private int e = 15000;
    private int f = 15000;
    private TrustManager h = null;
    private boolean i = false;
    private boolean j = false;

    public int a() {
        return this.f;
    }

    public int b() {
        return this.b;
    }

    public Protocol c() {
        return this.d;
    }

    public RetryPolicy d() {
        return this.c;
    }

    public String e() {
        return this.g;
    }

    public int f() {
        return this.e;
    }

    public TrustManager g() {
        return this.h;
    }

    public String h() {
        return this.a;
    }

    public boolean i() {
        return this.i;
    }

    public boolean j() {
        return this.j;
    }

    public void a(String str) {
        this.g = str;
    }
}
