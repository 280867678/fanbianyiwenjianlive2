package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.at */
/* loaded from: classes2.dex */
public class C6830at {

    /* renamed from: a */
    private short[] f27052a;

    /* renamed from: b */
    private int f27053b = -1;

    public C6830at(int i) {
        this.f27052a = new short[i];
    }

    /* renamed from: d */
    private void m4010d() {
        short[] sArr = this.f27052a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f27052a = sArr2;
    }

    /* renamed from: a */
    public short m4014a() {
        short[] sArr = this.f27052a;
        int i = this.f27053b;
        this.f27053b = i - 1;
        return sArr[i];
    }

    /* renamed from: a */
    public void m4013a(short s) {
        if (this.f27052a.length == this.f27053b + 1) {
            m4010d();
        }
        short[] sArr = this.f27052a;
        int i = this.f27053b + 1;
        this.f27053b = i;
        sArr[i] = s;
    }

    /* renamed from: b */
    public short m4012b() {
        return this.f27052a[this.f27053b];
    }

    /* renamed from: c */
    public void m4011c() {
        this.f27053b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f27052a.length; i++) {
            if (i != 0) {
                sb.append(" ");
            }
            if (i == this.f27053b) {
                sb.append(">>");
            }
            sb.append((int) this.f27052a[i]);
            if (i == this.f27053b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }
}
