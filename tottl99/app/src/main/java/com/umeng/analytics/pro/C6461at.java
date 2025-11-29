package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.at */
/* loaded from: classes.dex */
public class C6461at {

    /* renamed from: a */
    private short[] f24133a;

    /* renamed from: b */
    private int f24134b = -1;

    public C6461at(int i) {
        this.f24133a = new short[i];
    }

    /* renamed from: d */
    private void m28255d() {
        short[] sArr = this.f24133a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f24133a = sArr2;
    }

    /* renamed from: a */
    public short mo23616a() {
        short[] sArr = this.f24133a;
        int i = this.f24134b;
        this.f24134b = i - 1;
        return sArr[i];
    }

    /* renamed from: a */
    public void mo23617a(short s) {
        if (this.f24133a.length == this.f24134b + 1) {
            m28255d();
        }
        short[] sArr = this.f24133a;
        int i = this.f24134b + 1;
        this.f24134b = i;
        sArr[i] = s;
    }

    /* renamed from: b */
    public short mo23618b() {
        return this.f24133a[this.f24134b];
    }

    /* renamed from: c */
    public void mo23619c() {
        this.f24134b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f24133a.length; i++) {
            if (i != 0) {
                sb.append(" ");
            }
            if (i == this.f24134b) {
                sb.append(">>");
            }
            sb.append((int) this.f24133a[i]);
            if (i == this.f24134b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }
}
