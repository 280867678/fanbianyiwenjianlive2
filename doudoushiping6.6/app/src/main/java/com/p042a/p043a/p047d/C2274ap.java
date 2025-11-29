package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.ap */
/* loaded from: classes2.dex */
public class C2274ap extends C2249f.AbstractC2252c {

    /* renamed from: a */
    private final long[] f4234a;

    /* renamed from: b */
    private int f4235b = 0;

    public C2274ap(long[] jArr) {
        this.f4234a = jArr;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
    /* renamed from: a */
    public long mo68005a() {
        long[] jArr = this.f4234a;
        int i = this.f4235b;
        this.f4235b = i + 1;
        return jArr[i];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4235b < this.f4234a.length;
    }
}
