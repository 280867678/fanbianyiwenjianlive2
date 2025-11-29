package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.AbstractC2244d;
import java.util.Iterator;

/* renamed from: com.a.a.d.ch */
/* loaded from: classes2.dex */
public class C2320ch<T> extends AbstractC2244d<T> {

    /* renamed from: a */
    private final Iterator<? extends T> f4350a;

    /* renamed from: b */
    private final long f4351b;

    /* renamed from: c */
    private long f4352c = 0;

    public C2320ch(Iterator<? extends T> it2, long j) {
        this.f4350a = it2;
        this.f4351b = j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (this.f4352c < this.f4351b) {
            if (!this.f4350a.hasNext()) {
                return false;
            }
            this.f4350a.next();
            this.f4352c++;
        }
        return this.f4350a.hasNext();
    }

    @Override // com.p042a.p043a.p046c.AbstractC2244d
    /* renamed from: a */
    public T mo68126a() {
        return this.f4350a.next();
    }
}
