package com.tencent.qmsp.sdk.p040a;

/* renamed from: com.tencent.qmsp.sdk.a.g */
/* loaded from: classes2.dex */
public class C3487g {

    /* renamed from: a */
    public StringBuilder f10385a;

    /* renamed from: b */
    public boolean f10386b;

    public C3487g() {
        m12373a();
    }

    /* renamed from: b */
    private void m12370b() {
        m12369b(",");
    }

    /* renamed from: b */
    private void m12369b(String str) {
        if (this.f10386b) {
            this.f10385a.append(str);
        }
        this.f10386b = true;
    }

    /* renamed from: a */
    public C3487g m12373a() {
        this.f10385a = new StringBuilder();
        this.f10386b = false;
        return this;
    }

    /* renamed from: a */
    public C3487g m12372a(int i) {
        return m12371a(String.format("%d", Integer.valueOf(i)));
    }

    /* renamed from: a */
    public C3487g m12371a(String str) {
        m12370b();
        this.f10385a.append(str.replace(',', ';'));
        return this;
    }

    public String toString() {
        return this.f10385a.toString();
    }
}
