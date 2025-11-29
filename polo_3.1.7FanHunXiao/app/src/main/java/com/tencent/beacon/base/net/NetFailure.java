package com.tencent.beacon.base.net;

/* renamed from: com.tencent.beacon.base.net.e */
/* loaded from: classes2.dex */
public final class NetFailure {

    /* renamed from: a */
    public String f9984a;

    /* renamed from: b */
    public String f9985b;

    /* renamed from: c */
    public int f9986c;

    /* renamed from: d */
    public String f9987d;

    /* renamed from: e */
    public Throwable f9988e;

    public NetFailure(String str, String str2, int i, String str3) {
        this.f9984a = str;
        this.f9985b = str2;
        this.f9986c = i;
        this.f9987d = str3;
    }

    public String toString() {
        return "NetFailure{requestType='" + this.f9984a + "', attaCode='" + this.f9985b + "', responseCode=" + this.f9986c + ", msg='" + this.f9987d + "', exception=" + this.f9988e + '}';
    }

    public NetFailure(String str, String str2, int i, String str3, Throwable th) {
        this.f9984a = str;
        this.f9985b = str2;
        this.f9986c = i;
        this.f9987d = str3;
        this.f9988e = th;
    }
}
