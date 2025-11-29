package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.AbstractC2244d;
import java.util.Iterator;

/* renamed from: com.a.a.d.by */
/* loaded from: classes2.dex */
public class C2310by<T> extends AbstractC2244d<T> {

    /* renamed from: a */
    private final Iterator<? extends T> f4328a;

    /* renamed from: b */
    private final long f4329b;

    /* renamed from: c */
    private long f4330c = 0;

    public C2310by(Iterator<? extends T> it2, long j) {
        this.f4328a = it2;
        this.f4329b = j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4330c < this.f4329b && this.f4328a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public T mo68126a() {
        this.f4330c++;
        return this.f4328a.next();
    }
}
