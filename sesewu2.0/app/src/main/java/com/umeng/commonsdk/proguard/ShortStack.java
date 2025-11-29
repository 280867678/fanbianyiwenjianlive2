package com.umeng.commonsdk.proguard;

import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.g */
/* loaded from: classes.dex */
public class ShortStack {

    /* renamed from: a */
    private short[] f4433a;

    /* renamed from: b */
    private int f4434b = -1;

    public ShortStack(int i) {
        this.f4433a = new short[i];
    }

    /* renamed from: d */
    private void m10575d() {
        short[] sArr = this.f4433a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f4433a = sArr2;
    }

    /* renamed from: a */
    public short m10579a() {
        short[] sArr = this.f4433a;
        int i = this.f4434b;
        this.f4434b = i - 1;
        return sArr[i];
    }

    /* renamed from: b */
    public short m10577b() {
        return this.f4433a[this.f4434b];
    }

    /* renamed from: c */
    public void m10576c() {
        this.f4434b = -1;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("<ShortStack vector:[");
        for (int i = 0; i < this.f4433a.length; i++) {
            if (i != 0) {
                T.append(" ");
            }
            if (i == this.f4434b) {
                T.append(">>");
            }
            T.append((int) this.f4433a[i]);
            if (i == this.f4434b) {
                T.append("<<");
            }
        }
        T.append("]>");
        return T.toString();
    }

    /* renamed from: a */
    public void m10578a(short s) {
        if (this.f4433a.length == this.f4434b + 1) {
            m10575d();
        }
        short[] sArr = this.f4433a;
        int i = this.f4434b + 1;
        this.f4434b = i;
        sArr[i] = s;
    }
}
