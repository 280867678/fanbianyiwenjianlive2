package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2116f;
import com.p042a.p043a.p044a.AbstractC2120g;
import com.p042a.p043a.p044a.AbstractC2123h;
import com.p042a.p043a.p044a.AbstractC2130i;
import com.p042a.p043a.p044a.AbstractC2133j;
import com.p042a.p043a.p044a.AbstractC2134k;
import com.p042a.p043a.p044a.AbstractC2135l;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.k */
/* loaded from: classes2.dex */
public final class C2365k {

    /* renamed from: a */
    private static final C2365k f4444a = new C2365k();

    /* renamed from: b */
    private final boolean f4445b;

    /* renamed from: c */
    private final double f4446c;

    /* renamed from: a */
    public static C2365k m67971a() {
        return f4444a;
    }

    /* renamed from: a */
    public static C2365k m67970a(double d) {
        return new C2365k(d);
    }

    private C2365k() {
        this.f4445b = false;
        this.f4446c = 0.0d;
    }

    private C2365k(double d) {
        this.f4445b = true;
        this.f4446c = d;
    }

    /* renamed from: b */
    public double m67959b() {
        if (this.f4445b) {
            return this.f4446c;
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: c */
    public boolean m67955c() {
        return this.f4445b;
    }

    /* renamed from: a */
    public void m67968a(AbstractC2116f fVar) {
        if (this.f4445b) {
            fVar.mo68247a(this.f4446c);
        }
    }

    /* renamed from: a */
    public void m67967a(AbstractC2116f fVar, Runnable runnable) {
        if (this.f4445b) {
            fVar.mo68247a(this.f4446c);
        } else {
            runnable.run();
        }
    }

    /* renamed from: b */
    public C2365k m67956b(AbstractC2116f fVar) {
        m67968a(fVar);
        return this;
    }

    /* renamed from: a */
    public C2365k m67960a(Runnable runnable) {
        if (!m67955c()) {
            runnable.run();
        }
        return this;
    }

    /* renamed from: a */
    public C2365k m67965a(AbstractC2123h hVar) {
        if (m67955c() && !hVar.mo68361a(this.f4446c)) {
            return m67971a();
        }
        return this;
    }

    /* renamed from: a */
    public C2365k m67961a(AbstractC2135l lVar) {
        if (!m67955c()) {
            return m67971a();
        }
        C2363i.m67994b(lVar);
        return m67970a(lVar.mo68355a(this.f4446c));
    }

    /* renamed from: a */
    public <U> C2364j<U> m67966a(AbstractC2120g<U> gVar) {
        if (!m67955c()) {
            return C2364j.m67992a();
        }
        C2363i.m67994b(gVar);
        return C2364j.m67976b(gVar.mo68368a(this.f4446c));
    }

    /* renamed from: a */
    public C2366l m67963a(AbstractC2133j jVar) {
        if (!m67955c()) {
            return C2366l.m67953a();
        }
        C2363i.m67994b(jVar);
        return C2366l.m67952a(jVar.m68358a(this.f4446c));
    }

    /* renamed from: a */
    public C2367m m67962a(AbstractC2134k kVar) {
        if (!m67955c()) {
            return C2367m.m67935a();
        }
        C2363i.m67994b(kVar);
        return C2367m.m67934a(kVar.m68357a(this.f4446c));
    }

    /* renamed from: d */
    public C2253d m67954d() {
        if (!m67955c()) {
            return C2253d.m68185a();
        }
        return C2253d.m68184a(this.f4446c);
    }

    /* renamed from: a */
    public C2365k m67969a(AbstractC2078am<C2365k> amVar) {
        if (m67955c()) {
            return this;
        }
        C2363i.m67994b(amVar);
        return (C2365k) C2363i.m67994b(amVar.mo68267b());
    }

    /* renamed from: b */
    public double m67958b(double d) {
        return this.f4445b ? this.f4446c : d;
    }

    /* renamed from: a */
    public double m67964a(AbstractC2130i iVar) {
        return this.f4445b ? this.f4446c : iVar.mo67902a();
    }

    /* renamed from: b */
    public <X extends Throwable> double m67957b(AbstractC2078am<X> amVar) throws Throwable {
        if (this.f4445b) {
            return this.f4446c;
        }
        throw amVar.mo68267b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2365k)) {
            return false;
        }
        C2365k kVar = (C2365k) obj;
        if (!this.f4445b || !kVar.f4445b) {
            if (this.f4445b == kVar.f4445b) {
                return true;
            }
        } else if (Double.compare(this.f4446c, kVar.f4446c) == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (this.f4445b) {
            return C2363i.m67999a(Double.valueOf(this.f4446c));
        }
        return 0;
    }

    public String toString() {
        return this.f4445b ? String.format("OptionalDouble[%s]", Double.valueOf(this.f4446c)) : "OptionalDouble.empty";
    }
}
