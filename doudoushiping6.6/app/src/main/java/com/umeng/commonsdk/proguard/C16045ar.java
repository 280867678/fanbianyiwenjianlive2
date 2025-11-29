package com.umeng.commonsdk.proguard;

import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.umeng.commonsdk.proguard.ar */
/* loaded from: classes3.dex */
public class C16045ar {

    /* renamed from: a */
    private short[] f49899a;

    /* renamed from: b */
    private int f49900b = -1;

    public C16045ar(int i) {
        this.f49899a = new short[i];
    }

    /* renamed from: a */
    public short m24388a() {
        short[] sArr = this.f49899a;
        int i = this.f49900b;
        this.f49900b = i - 1;
        return sArr[i];
    }

    /* renamed from: a */
    public void m24387a(short s) {
        if (this.f49899a.length == this.f49900b + 1) {
            m24384d();
        }
        short[] sArr = this.f49899a;
        int i = this.f49900b + 1;
        this.f49900b = i;
        sArr[i] = s;
    }

    /* renamed from: d */
    private void m24384d() {
        short[] sArr = this.f49899a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f49899a = sArr2;
    }

    /* renamed from: b */
    public short m24386b() {
        return this.f49899a[this.f49900b];
    }

    /* renamed from: c */
    public void m24385c() {
        this.f49900b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f49899a.length; i++) {
            if (i != 0) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            }
            if (i == this.f49900b) {
                sb.append(">>");
            }
            sb.append((int) this.f49899a[i]);
            if (i == this.f49900b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }
}
