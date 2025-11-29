package com.p042a.p043a.p047d;

import com.p042a.p043a.p044a.AbstractC2135l;
import com.p042a.p043a.p046c.C2249f;

/* renamed from: com.a.a.d.g */
/* loaded from: classes2.dex */
public class C2331g extends C2249f.AbstractC2250a {

    /* renamed from: a */
    private final AbstractC2135l f4380a;

    /* renamed from: b */
    private double f4381b;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return true;
    }

    public C2331g(double d, AbstractC2135l lVar) {
        this.f4380a = lVar;
        this.f4381b = d;
    }

    @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
    /* renamed from: a */
    public double mo68125a() {
        double d = this.f4381b;
        this.f4381b = this.f4380a.mo68355a(d);
        return d;
    }
}
