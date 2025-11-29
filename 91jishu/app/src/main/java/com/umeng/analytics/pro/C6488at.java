package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.at */
/* loaded from: classes.dex */
public class C6488at {

    /* renamed from: a */
    private short[] f26294a;

    /* renamed from: b */
    private int f26295b = -1;

    public C6488at(int i) {
        this.f26294a = new short[i];
    }

    /* renamed from: d */
    private void m3881d() {
        short[] sArr = this.f26294a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f26294a = sArr2;
    }

    /* renamed from: a */
    public short m3885a() {
        short[] sArr = this.f26294a;
        int i = this.f26295b;
        this.f26295b = i - 1;
        return sArr[i];
    }

    /* renamed from: a */
    public void m3884a(short s) {
        if (this.f26294a.length == this.f26295b + 1) {
            m3881d();
        }
        short[] sArr = this.f26294a;
        int i = this.f26295b + 1;
        this.f26295b = i;
        sArr[i] = s;
    }

    /* renamed from: b */
    public short m3883b() {
        return this.f26294a[this.f26295b];
    }

    /* renamed from: c */
    public void m3882c() {
        this.f26295b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f26294a.length; i++) {
            if (i != 0) {
                sb.append(" ");
            }
            if (i == this.f26295b) {
                sb.append(">>");
            }
            sb.append((int) this.f26294a[i]);
            if (i == this.f26295b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }
}
