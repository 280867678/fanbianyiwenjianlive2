package com.tencent.beacon.base.net;

/* compiled from: NetFailure.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public String f6073a;

    /* renamed from: b  reason: collision with root package name */
    public String f6074b;

    /* renamed from: c  reason: collision with root package name */
    public int f6075c;

    /* renamed from: d  reason: collision with root package name */
    public String f6076d;

    /* renamed from: e  reason: collision with root package name */
    public Throwable f6077e;

    public e(String str, String str2, int i2, String str3) {
        this.f6073a = str;
        this.f6074b = str2;
        this.f6075c = i2;
        this.f6076d = str3;
    }

    public String toString() {
        return "NetFailure{requestType='" + this.f6073a + "', attaCode='" + this.f6074b + "', responseCode=" + this.f6075c + ", msg='" + this.f6076d + "', exception=" + this.f6077e + '}';
    }

    public e(String str, String str2, int i2, String str3, Throwable th) {
        this.f6073a = str;
        this.f6074b = str2;
        this.f6075c = i2;
        this.f6076d = str3;
        this.f6077e = th;
    }
}
