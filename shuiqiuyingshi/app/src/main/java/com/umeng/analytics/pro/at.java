package com.umeng.analytics.pro;

/* compiled from: ShortStack.java */
/* loaded from: classes6.dex */
public class at {

    /* renamed from: a  reason: collision with root package name */
    private short[] f4978a;

    /* renamed from: b  reason: collision with root package name */
    private int f4979b = -1;

    public at(int i) {
        this.f4978a = new short[i];
    }

    public short a() {
        short[] sArr = this.f4978a;
        int i = this.f4979b;
        this.f4979b = i - 1;
        return sArr[i];
    }

    public void a(short s) {
        if (this.f4978a.length == this.f4979b + 1) {
            d();
        }
        short[] sArr = this.f4978a;
        int i = this.f4979b + 1;
        this.f4979b = i;
        sArr[i] = s;
    }

    private void d() {
        short[] sArr = this.f4978a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f4978a = sArr2;
    }

    public short b() {
        return this.f4978a[this.f4979b];
    }

    public void c() {
        this.f4979b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f4978a.length; i++) {
            if (i != 0) {
                sb.append(" ");
            }
            if (i == this.f4979b) {
                sb.append(">>");
            }
            sb.append((int) this.f4978a[i]);
            if (i == this.f4979b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }
}
