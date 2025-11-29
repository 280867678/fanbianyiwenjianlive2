package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2157t;
import com.p042a.p043a.p044a.AbstractC2161u;
import com.p042a.p043a.p044a.AbstractC2164v;
import com.p042a.p043a.p044a.AbstractC2171w;
import com.p042a.p043a.p044a.AbstractC2174x;
import com.p042a.p043a.p044a.AbstractC2175y;
import com.p042a.p043a.p044a.AbstractC2176z;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.l */
/* loaded from: classes2.dex */
public final class C2366l {

    /* renamed from: a */
    private static final C2366l f4447a = new C2366l();

    /* renamed from: b */
    private final boolean f4448b;

    /* renamed from: c */
    private final int f4449c;

    private C2366l() {
        this.f4448b = false;
        this.f4449c = 0;
    }

    /* renamed from: a */
    public static C2366l m67953a() {
        return f4447a;
    }

    private C2366l(int i) {
        this.f4448b = true;
        this.f4449c = i;
    }

    /* renamed from: a */
    public static C2366l m67952a(int i) {
        return new C2366l(i);
    }

    /* renamed from: b */
    public int m67941b() {
        if (this.f4448b) {
            return this.f4449c;
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: c */
    public boolean m67937c() {
        return this.f4448b;
    }

    /* renamed from: a */
    public void m67950a(AbstractC2157t tVar) {
        if (this.f4448b) {
            tVar.mo68241a(this.f4449c);
        }
    }

    /* renamed from: a */
    public void m67949a(AbstractC2157t tVar, Runnable runnable) {
        if (this.f4448b) {
            tVar.mo68241a(this.f4449c);
        } else {
            runnable.run();
        }
    }

    /* renamed from: b */
    public C2366l m67938b(AbstractC2157t tVar) {
        m67950a(tVar);
        return this;
    }

    /* renamed from: a */
    public C2366l m67942a(Runnable runnable) {
        if (!m67937c()) {
            runnable.run();
        }
        return this;
    }

    /* renamed from: a */
    public C2366l m67947a(AbstractC2164v vVar) {
        if (m67937c() && !vVar.mo68331a(this.f4449c)) {
            return m67953a();
        }
        return this;
    }

    /* renamed from: a */
    public C2366l m67943a(AbstractC2176z zVar) {
        return !m67937c() ? m67953a() : m67952a(zVar.mo68325a(this.f4449c));
    }

    /* renamed from: a */
    public <U> C2364j<U> m67948a(AbstractC2161u<U> uVar) {
        return !m67937c() ? C2364j.m67992a() : C2364j.m67976b(uVar.mo67813b(this.f4449c));
    }

    /* renamed from: a */
    public C2367m m67944a(AbstractC2175y yVar) {
        return !m67937c() ? C2367m.m67935a() : C2367m.m67934a(yVar.m68327a(this.f4449c));
    }

    /* renamed from: a */
    public C2365k m67945a(AbstractC2174x xVar) {
        return !m67937c() ? C2365k.m67971a() : C2365k.m67970a(xVar.m68328a(this.f4449c));
    }

    /* renamed from: d */
    public C2353g m67936d() {
        return !m67937c() ? C2353g.m68103a() : C2353g.m68102a(this.f4449c);
    }

    /* renamed from: a */
    public C2366l m67951a(AbstractC2078am<C2366l> amVar) {
        if (m67937c()) {
            return this;
        }
        C2363i.m67994b(amVar);
        return (C2366l) C2363i.m67994b(amVar.mo68267b());
    }

    /* renamed from: b */
    public int m67940b(int i) {
        return this.f4448b ? this.f4449c : i;
    }

    /* renamed from: a */
    public int m67946a(AbstractC2171w wVar) {
        return this.f4448b ? this.f4449c : wVar.mo67904a();
    }

    /* renamed from: b */
    public <X extends Throwable> int m67939b(AbstractC2078am<X> amVar) throws Throwable {
        if (this.f4448b) {
            return this.f4449c;
        }
        throw amVar.mo68267b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2366l)) {
            return false;
        }
        C2366l lVar = (C2366l) obj;
        if (!this.f4448b || !lVar.f4448b) {
            if (this.f4448b == lVar.f4448b) {
                return true;
            }
        } else if (this.f4449c == lVar.f4449c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (this.f4448b) {
            return this.f4449c;
        }
        return 0;
    }

    public String toString() {
        return this.f4448b ? String.format("OptionalInt[%s]", Integer.valueOf(this.f4449c)) : "OptionalInt.empty";
    }
}
