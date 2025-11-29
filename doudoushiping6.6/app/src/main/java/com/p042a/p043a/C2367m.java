package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2045ab;
import com.p042a.p043a.p044a.AbstractC2049ac;
import com.p042a.p043a.p044a.AbstractC2052ad;
import com.p042a.p043a.p044a.AbstractC2059ae;
import com.p042a.p043a.p044a.AbstractC2063ag;
import com.p042a.p043a.p044a.AbstractC2064ah;
import com.p042a.p043a.p044a.AbstractC2078am;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.m */
/* loaded from: classes2.dex */
public final class C2367m {

    /* renamed from: a */
    private static final C2367m f4450a = new C2367m();

    /* renamed from: b */
    private final boolean f4451b;

    /* renamed from: c */
    private final long f4452c;

    /* renamed from: a */
    public static C2367m m67935a() {
        return f4450a;
    }

    /* renamed from: a */
    public static C2367m m67934a(long j) {
        return new C2367m(j);
    }

    private C2367m() {
        this.f4451b = false;
        this.f4452c = 0L;
    }

    private C2367m(long j) {
        this.f4451b = true;
        this.f4452c = j;
    }

    /* renamed from: b */
    public long m67924b() {
        if (this.f4451b) {
            return this.f4452c;
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: c */
    public boolean m67920c() {
        return this.f4451b;
    }

    /* renamed from: a */
    public void m67933a(AbstractC2045ab abVar) {
        if (this.f4451b) {
            abVar.mo68234a(this.f4452c);
        }
    }

    /* renamed from: a */
    public void m67932a(AbstractC2045ab abVar, Runnable runnable) {
        if (this.f4451b) {
            abVar.mo68234a(this.f4452c);
        } else {
            runnable.run();
        }
    }

    /* renamed from: b */
    public C2367m m67922b(AbstractC2045ab abVar) {
        m67933a(abVar);
        return this;
    }

    /* renamed from: a */
    public C2367m m67925a(Runnable runnable) {
        if (!m67920c()) {
            runnable.run();
        }
        return this;
    }

    /* renamed from: a */
    public C2367m m67930a(AbstractC2052ad adVar) {
        if (m67920c() && !adVar.mo68417a(this.f4452c)) {
            return m67935a();
        }
        return this;
    }

    /* renamed from: a */
    public C2367m m67927a(AbstractC2064ah ahVar) {
        if (!m67920c()) {
            return m67935a();
        }
        C2363i.m67994b(ahVar);
        return m67934a(ahVar.mo68411a(this.f4452c));
    }

    /* renamed from: a */
    public <U> C2364j<U> m67931a(AbstractC2049ac<U> acVar) {
        if (!m67920c()) {
            return C2364j.m67992a();
        }
        C2363i.m67994b(acVar);
        return C2364j.m67976b(acVar.mo68424a(this.f4452c));
    }

    /* renamed from: a */
    public C2366l m67928a(AbstractC2063ag agVar) {
        if (!m67920c()) {
            return C2366l.m67953a();
        }
        C2363i.m67994b(agVar);
        return C2366l.m67952a(agVar.m68413a(this.f4452c));
    }

    /* renamed from: d */
    public C2358h m67919d() {
        if (!m67920c()) {
            return C2358h.m68052a();
        }
        return C2358h.m68050a(this.f4452c);
    }

    /* renamed from: a */
    public C2367m m67926a(AbstractC2078am<C2367m> amVar) {
        if (m67920c()) {
            return this;
        }
        C2363i.m67994b(amVar);
        return (C2367m) C2363i.m67994b(amVar.mo68267b());
    }

    /* renamed from: b */
    public long m67923b(long j) {
        return this.f4451b ? this.f4452c : j;
    }

    /* renamed from: a */
    public long m67929a(AbstractC2059ae aeVar) {
        return this.f4451b ? this.f4452c : aeVar.mo67903a();
    }

    /* renamed from: b */
    public <X extends Throwable> long m67921b(AbstractC2078am<X> amVar) throws Throwable {
        if (this.f4451b) {
            return this.f4452c;
        }
        throw amVar.mo68267b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2367m)) {
            return false;
        }
        C2367m mVar = (C2367m) obj;
        if (!this.f4451b || !mVar.f4451b) {
            if (this.f4451b == mVar.f4451b) {
                return true;
            }
        } else if (this.f4452c == mVar.f4452c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (this.f4451b) {
            return C2363i.m67999a(Long.valueOf(this.f4452c));
        }
        return 0;
    }

    public String toString() {
        return this.f4451b ? String.format("OptionalLong[%s]", Long.valueOf(this.f4452c)) : "OptionalLong.empty";
    }
}
