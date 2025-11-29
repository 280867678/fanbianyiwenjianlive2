package com.limit.cache.p339f;

import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p188a0.C2753c;
import p448h.AbstractC7286d0;
import p448h.C7533y;
import p462i.C7557f;
import p472k.AbstractC7669h;

/* renamed from: com.limit.cache.f.g */
/* loaded from: classes.dex */
class C5453g<T> implements AbstractC7669h<T, AbstractC7286d0> {

    /* renamed from: a */
    private static final C7533y f20958a = C7533y.m31966g("application/json; charset=UTF-8");

    /* renamed from: b */
    private static final Charset f20959b = Charset.forName("UTF-8");

    /* renamed from: c */
    private final C2765f f20960c;

    /* renamed from: d */
    private final AbstractC2789v<T> f20961d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5453g(C2765f c2765f, AbstractC2789v<T> abstractC2789v) {
        this.f20960c = c2765f;
        this.f20961d = abstractC2789v;
    }

    @Override // p472k.AbstractC7669h
    /* renamed from: b */
    public AbstractC7286d0 mo21084a(T t) {
        C7557f c7557f = new C7557f();
        C2753c mo9874p = this.f20960c.mo9874p(new OutputStreamWriter(c7557f.mo25978J(), f20959b));
        this.f20961d.mo9817f(mo9874p, t);
        mo9874p.close();
        return AbstractC7286d0.m30860d(f20958a, c7557f.mo26021r());
    }
}
