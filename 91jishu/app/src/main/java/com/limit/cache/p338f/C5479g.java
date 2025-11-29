package com.limit.cache.p338f;

import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p188a0.C2771c;
import p446h.AbstractC7313d0;
import p446h.C7560y;
import p460i.C7584f;
import p469k.AbstractC7696h;

/* renamed from: com.limit.cache.f.g */
/* loaded from: classes.dex */
class C5479g<T> implements AbstractC7696h<T, AbstractC7313d0> {

    /* renamed from: a */
    private static final C7560y f23110a = C7560y.m705g("application/json; charset=UTF-8");

    /* renamed from: b */
    private static final Charset f23111b = Charset.forName("UTF-8");

    /* renamed from: c */
    private final C2783f f23112c;

    /* renamed from: d */
    private final AbstractC2807v<T> f23113d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5479g(C2783f c2783f, AbstractC2807v<T> abstractC2807v) {
        this.f23112c = c2783f;
        this.f23113d = abstractC2807v;
    }

    @Override // p469k.AbstractC7696h
    /* renamed from: b */
    public AbstractC7313d0 mo318a(T t) {
        C7584f c7584f = new C7584f();
        C2771c m16036p = this.f23112c.m16036p(new OutputStreamWriter(c7584f.m635J(), f23111b));
        this.f23113d.mo15786f(m16036p, t);
        m16036p.close();
        return AbstractC7313d0.m1635d(f23110a, c7584f.mo515r());
    }
}
