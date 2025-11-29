package com.tencent.qmsp.sdk.a;

/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public StringBuilder f6409a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6410b;

    public g() {
        a();
    }

    private void b() {
        b(",");
    }

    private void b(String str) {
        if (this.f6410b) {
            this.f6409a.append(str);
        }
        this.f6410b = true;
    }

    public g a() {
        this.f6409a = new StringBuilder();
        this.f6410b = false;
        return this;
    }

    public g a(int i2) {
        return a(String.format("%d", Integer.valueOf(i2)));
    }

    public g a(String str) {
        b();
        this.f6409a.append(str.replace(',', ';'));
        return this;
    }

    public String toString() {
        return this.f6409a.toString();
    }
}
