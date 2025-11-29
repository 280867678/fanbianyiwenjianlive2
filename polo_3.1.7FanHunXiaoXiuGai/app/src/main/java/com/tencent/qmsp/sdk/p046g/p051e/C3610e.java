package com.tencent.qmsp.sdk.p046g.p051e;

/* renamed from: com.tencent.qmsp.sdk.g.e.e */
/* loaded from: classes2.dex */
public class C3610e {

    /* renamed from: a */
    public int f10695a;

    /* renamed from: b */
    public long f10696b = System.currentTimeMillis() + 86400000;

    /* renamed from: c */
    public String f10697c;

    public C3610e(String str, int i) {
        this.f10697c = str;
        this.f10695a = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f10697c + "', code=" + this.f10695a + ", expired=" + this.f10696b + '}';
    }
}
