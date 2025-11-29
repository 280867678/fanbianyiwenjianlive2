package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.u */
/* loaded from: classes2.dex */
public class C2345u extends C2249f.AbstractC2251b {

    /* renamed from: a */
    private final int[] f4412a;

    /* renamed from: b */
    private int f4413b = 0;

    public C2345u(int[] iArr) {
        this.f4412a = iArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4413b < this.f4412a.length;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
    /* renamed from: a */
    public int mo68056a() {
        int[] iArr = this.f4412a;
        int i = this.f4413b;
        this.f4413b = i + 1;
        return iArr[i];
    }
}
