package com.tencent.qmsp.sdk.g.e;

/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public int f6678a;

    /* renamed from: b  reason: collision with root package name */
    public long f6679b = System.currentTimeMillis() + 86400000;

    /* renamed from: c  reason: collision with root package name */
    public String f6680c;

    public e(String str, int i2) {
        this.f6680c = str;
        this.f6678a = i2;
    }

    public String toString() {
        return "ValueData{value='" + this.f6680c + "', code=" + this.f6678a + ", expired=" + this.f6679b + '}';
    }
}
