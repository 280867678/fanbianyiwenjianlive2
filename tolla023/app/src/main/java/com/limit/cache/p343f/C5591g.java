package com.limit.cache.p343f;

import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p190a0.C2795c;
import p451h.AbstractC7656d0;
import p451h.C7924y;
import p466i.C7949f;
import p475k.AbstractC8062h;

/* renamed from: com.limit.cache.f.g */
/* loaded from: classes.dex */
class C5591g<T> implements AbstractC8062h<T, AbstractC7656d0> {

    /* renamed from: a */
    private static final C7924y f23414a = C7924y.m753g("application/json; charset=UTF-8");

    /* renamed from: b */
    private static final Charset f23415b = Charset.forName("UTF-8");

    /* renamed from: c */
    private final C2807f f23416c;

    /* renamed from: d */
    private final AbstractC2831v<T> f23417d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5591g(C2807f c2807f, AbstractC2831v<T> abstractC2831v) {
        this.f23416c = c2807f;
        this.f23417d = abstractC2831v;
    }

    @Override // p475k.AbstractC8062h
    /* renamed from: b */
    public AbstractC7656d0 mo350a(T t) {
        C7949f c7949f = new C7949f();
        C2795c m17043p = this.f23416c.m17043p(new OutputStreamWriter(c7949f.m680M(), f23415b));
        this.f23417d.mo16793f(m17043p, t);
        m17043p.close();
        return AbstractC7656d0.m1748e(f23414a, c7949f.mo544t());
    }
}
