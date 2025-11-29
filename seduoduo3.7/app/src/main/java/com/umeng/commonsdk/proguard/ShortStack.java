package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.g */
/* loaded from: classes2.dex */
public class ShortStack {

    /* renamed from: a */
    public short[] f34597a;

    /* renamed from: b */
    public int f34598b = -1;

    public ShortStack(int i) {
        this.f34597a = new short[i];
    }

    /* renamed from: a */
    public short m6828a() {
        short[] sArr = this.f34597a;
        int i = this.f34598b;
        this.f34598b = i - 1;
        return sArr[i];
    }

    /* renamed from: b */
    public void m6826b() {
        this.f34598b = -1;
    }

    /* renamed from: c */
    public final void m6825c() {
        short[] sArr = this.f34597a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f34597a = sArr2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f34597a.length; i++) {
            if (i != 0) {
                sb.append(" ");
            }
            if (i == this.f34598b) {
                sb.append(">>");
            }
            sb.append((int) this.f34597a[i]);
            if (i == this.f34598b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }

    /* renamed from: a */
    public void m6827a(short s) {
        if (this.f34597a.length == this.f34598b + 1) {
            m6825c();
        }
        short[] sArr = this.f34597a;
        int i = this.f34598b + 1;
        this.f34598b = i;
        sArr[i] = s;
    }
}
