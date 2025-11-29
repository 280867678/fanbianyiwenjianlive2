package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2104bg;
import com.p042a.p043a.p046c.AbstractC2244d;

/* renamed from: com.a.a.d.bx */
/* loaded from: classes2.dex */
public class C2309bx<T> extends AbstractC2244d<T> {

    /* renamed from: a */
    private final AbstractC2104bg<T> f4326a;

    /* renamed from: b */
    private T f4327b;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }

    public C2309bx(T t, AbstractC2104bg<T> bgVar) {
        this.f4326a = bgVar;
        this.f4327b = t;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public T mo68126a() {
        T t = this.f4327b;
        this.f4327b = this.f4326a.mo61126a(t);
        return t;
    }
}
