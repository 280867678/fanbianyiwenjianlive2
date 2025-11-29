package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.a */
/* loaded from: classes2.dex */
public class C2258a extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final double[] f4197a;

    /* renamed from: b */
    private int f4198b = 0;

    public C2258a(double[] dArr) {
        this.f4197a = dArr;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        double[] dArr = this.f4197a;
        int i = this.f4198b;
        this.f4198b = i + 1;
        return dArr[i];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4198b < this.f4197a.length;
    }
}
