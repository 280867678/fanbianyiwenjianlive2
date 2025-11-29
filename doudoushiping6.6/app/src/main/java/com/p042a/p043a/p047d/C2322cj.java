package com.p042a.p043a.p047d;

import com.p042a.p043a.p045b.C2222b;
import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.a.a.d.cj */
/* loaded from: classes2.dex */
public class C2322cj<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final Iterator<? extends T> f4357d;

    /* renamed from: e */
    private final Comparator<? super T> f4358e;

    /* renamed from: f */
    private Iterator<T> f4359f;

    public C2322cj(Iterator<? extends T> it2, Comparator<? super T> comparator) {
        this.f4357d = it2;
        this.f4358e = comparator;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        if (!this.f4182c) {
            List a = C2222b.m68250a(this.f4357d);
            Collections.sort(a, this.f4358e);
            this.f4359f = a.iterator();
        }
        this.f4181b = this.f4359f.hasNext();
        if (this.f4181b) {
            this.f4180a = this.f4359f.next();
        }
    }
}
