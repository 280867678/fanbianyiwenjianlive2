package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.AbstractC2244d;

/* renamed from: com.a.a.d.bk */
/* loaded from: classes2.dex */
public class C2296bk<T> extends AbstractC2244d<T> {

    /* renamed from: a */
    private final T[] f4288a;

    /* renamed from: b */
    private int f4289b = 0;

    public C2296bk(T[] tArr) {
        this.f4288a = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4289b < this.f4288a.length;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public T mo68126a() {
        T[] tArr = this.f4288a;
        int i = this.f4289b;
        this.f4289b = i + 1;
        return tArr[i];
    }
}
