package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2086as;
import com.p042a.p043a.p044a.AbstractC2100bc;
import com.p042a.p043a.p044a.AbstractC2111d;
import com.p042a.p043a.p044a.AbstractC2138m;

/* renamed from: com.a.a.e */
/* loaded from: classes2.dex */
public class C2351e<T> {

    /* renamed from: a */
    private final T f4428a;

    /* renamed from: b */
    private final Throwable f4429b;

    /* renamed from: a */
    public static <T> C2351e<T> m68118a(AbstractC2100bc<T, Throwable> bcVar) {
        try {
            return new C2351e<>(bcVar.m68381a(), null);
        } catch (Throwable th) {
            return new C2351e<>(null, th);
        }
    }

    /* renamed from: a */
    public static <T> C2351e<T> m68113a(Throwable th) {
        return new C2351e<>(null, th);
    }

    private C2351e(T t, Throwable th) {
        this.f4428a = t;
        this.f4429b = th;
    }

    /* renamed from: a */
    public T m68121a() {
        return this.f4428a;
    }

    /* renamed from: a */
    public T m68114a(T t) {
        return this.f4429b == null ? this.f4428a : t;
    }

    /* renamed from: b */
    public C2364j<T> m68112b() {
        return C2364j.m67976b(this.f4428a);
    }

    /* renamed from: c */
    public Throwable m68108c() {
        return this.f4429b;
    }

    /* renamed from: d */
    public T m68107d() throws Throwable {
        Throwable th = this.f4429b;
        if (th == null) {
            return this.f4428a;
        }
        throw th;
    }

    /* renamed from: e */
    public T m68106e() throws RuntimeException {
        Throwable th = this.f4429b;
        if (th == null) {
            return this.f4428a;
        }
        throw new RuntimeException(th);
    }

    /* renamed from: b */
    public <E extends Throwable> T m68109b(E e) throws Throwable {
        Throwable th = this.f4429b;
        if (th == null) {
            return this.f4428a;
        }
        e.initCause(th);
        throw e;
    }

    /* renamed from: a */
    public C2351e<T> m68120a(AbstractC2078am<C2351e<T>> amVar) {
        if (this.f4429b == null) {
            return this;
        }
        C2363i.m67994b(amVar);
        return (C2351e) C2363i.m67994b(amVar.mo68267b());
    }

    /* renamed from: a */
    public <U> C2351e<U> m68119a(AbstractC2086as<? super T, ? extends U, Throwable> asVar) {
        Throwable th = this.f4429b;
        if (th != null) {
            return new C2351e<>(null, th);
        }
        C2363i.m67994b(asVar);
        try {
            return new C2351e<>(asVar.m68393a((T) this.f4428a), null);
        } catch (Throwable th2) {
            return new C2351e<>(null, th2);
        }
    }

    /* renamed from: a */
    public C2351e<T> m68117a(AbstractC2111d<? super T> dVar) {
        if (this.f4429b == null) {
            dVar.mo61113a((T) this.f4428a);
        }
        return this;
    }

    /* renamed from: b */
    public C2351e<T> m68110b(AbstractC2111d<Throwable> dVar) {
        Throwable th = this.f4429b;
        if (th != null) {
            dVar.mo61113a(th);
        }
        return this;
    }

    /* renamed from: a */
    public <E extends Throwable> C2351e<T> m68115a(Class<E> cls, AbstractC2111d<? super E> dVar) {
        Throwable th = this.f4429b;
        if (th != null && cls.isAssignableFrom(th.getClass())) {
            dVar.mo61113a(this.f4429b);
        }
        return this;
    }

    /* renamed from: b */
    public C2351e<T> m68111b(AbstractC2086as<Throwable, ? extends T, Throwable> asVar) {
        if (this.f4429b == null) {
            return this;
        }
        C2363i.m67994b(asVar);
        try {
            return new C2351e<>(asVar.m68393a(this.f4429b), null);
        } catch (Throwable th) {
            return new C2351e<>(null, th);
        }
    }

    /* renamed from: a */
    public C2351e<T> m68116a(AbstractC2138m<Throwable, ? extends C2351e<T>> mVar) {
        if (this.f4429b == null) {
            return this;
        }
        C2363i.m67994b(mVar);
        return (C2351e) C2363i.m67994b(mVar.mo61126a(this.f4429b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2351e)) {
            return false;
        }
        C2351e eVar = (C2351e) obj;
        return C2363i.m67998a(this.f4428a, eVar.f4428a) && C2363i.m67998a(this.f4429b, eVar.f4429b);
    }

    public int hashCode() {
        return C2363i.m67995a(this.f4428a, this.f4429b);
    }

    public String toString() {
        Throwable th = this.f4429b;
        if (th == null) {
            return String.format("Exceptional value %s", this.f4428a);
        }
        return String.format("Exceptional throwable %s", th);
    }
}
