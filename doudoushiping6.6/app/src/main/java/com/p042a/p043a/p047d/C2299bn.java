package com.p042a.p043a.p047d;

import com.p042a.p043a.p046c.AbstractC2243c;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.a.a.d.bn */
/* loaded from: classes2.dex */
public class C2299bn<T> extends AbstractC2243c<T> {

    /* renamed from: d */
    private final Iterator<? extends T> f4297d;

    /* renamed from: e */
    private final Set<T> f4298e = new HashSet();

    public C2299bn(Iterator<? extends T> it2) {
        this.f4297d = it2;
    }

    @Override // com.p042a.p043a.p046c.AbstractC2243c
    /* renamed from: a */
    protected void mo68128a() {
        do {
            boolean hasNext = this.f4297d.hasNext();
            this.f4181b = hasNext;
            if (hasNext) {
                this.f4180a = this.f4297d.next();
            } else {
                return;
            }
        } while (this.f4298e.contains(this.f4180a));
        this.f4298e.add(this.f4180a);
    }
}
