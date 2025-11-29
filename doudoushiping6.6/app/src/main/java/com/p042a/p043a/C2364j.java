package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2070al;
import com.p042a.p043a.p044a.AbstractC2078am;
import com.p042a.p043a.p044a.AbstractC2101bd;
import com.p042a.p043a.p044a.AbstractC2102be;
import com.p042a.p043a.p044a.AbstractC2103bf;
import com.p042a.p043a.p044a.AbstractC2111d;
import com.p042a.p043a.p044a.AbstractC2138m;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.j */
/* loaded from: classes2.dex */
public class C2364j<T> {

    /* renamed from: a */
    private static final C2364j<?> f4442a = new C2364j<>();

    /* renamed from: b */
    private final T f4443b;

    /* renamed from: a */
    public static <T> C2364j<T> m67982a(T t) {
        return new C2364j<>(t);
    }

    /* renamed from: b */
    public static <T> C2364j<T> m67976b(T t) {
        return t == null ? m67992a() : m67982a(t);
    }

    /* renamed from: a */
    public static <T> C2364j<T> m67992a() {
        return (C2364j<T>) f4442a;
    }

    private C2364j() {
        this.f4443b = null;
    }

    private C2364j(T t) {
        this.f4443b = (T) C2363i.m67994b(t);
    }

    /* renamed from: b */
    public T m67980b() {
        T t = this.f4443b;
        if (t != null) {
            return t;
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: c */
    public boolean m67975c() {
        return this.f4443b != null;
    }

    /* renamed from: a */
    public void m67986a(AbstractC2111d<? super T> dVar) {
        Object obj = (T) this.f4443b;
        if (obj != null) {
            dVar.mo61113a(obj);
        }
    }

    /* renamed from: a */
    public void m67985a(AbstractC2111d<? super T> dVar, Runnable runnable) {
        Object obj = (T) this.f4443b;
        if (obj != null) {
            dVar.mo61113a(obj);
        } else {
            runnable.run();
        }
    }

    /* renamed from: b */
    public C2364j<T> m67978b(AbstractC2111d<? super T> dVar) {
        m67986a((AbstractC2111d) dVar);
        return this;
    }

    /* renamed from: a */
    public C2364j<T> m67981a(Runnable runnable) {
        if (this.f4443b == null) {
            runnable.run();
        }
        return this;
    }

    /* renamed from: a */
    public C2364j<T> m67991a(AbstractC2070al<? super T> alVar) {
        if (m67975c() && !alVar.mo61213a((T) this.f4443b)) {
            return m67992a();
        }
        return this;
    }

    /* renamed from: a */
    public <U> C2364j<U> m67984a(AbstractC2138m<? super T, ? extends U> mVar) {
        return !m67975c() ? m67992a() : m67976b(mVar.mo61126a((T) this.f4443b));
    }

    /* renamed from: a */
    public C2366l m67988a(AbstractC2102be<? super T> beVar) {
        return !m67975c() ? C2366l.m67953a() : C2366l.m67952a(beVar.mo68053a((T) this.f4443b));
    }

    /* renamed from: a */
    public C2367m m67987a(AbstractC2103bf<? super T> bfVar) {
        return !m67975c() ? C2367m.m67935a() : C2367m.m67934a(bfVar.mo68002a((T) this.f4443b));
    }

    /* renamed from: a */
    public C2365k m67989a(AbstractC2101bd<? super T> bdVar) {
        return !m67975c() ? C2365k.m67971a() : C2365k.m67970a(bdVar.mo68137a((T) this.f4443b));
    }

    /* renamed from: b */
    public <U> C2364j<U> m67977b(AbstractC2138m<? super T, C2364j<U>> mVar) {
        return !m67975c() ? m67992a() : (C2364j) C2363i.m67994b(mVar.mo61126a((T) this.f4443b));
    }

    /* renamed from: d */
    public C2375o<T> m67972d() {
        return !m67975c() ? C2375o.m67901a() : C2375o.m67864a(this.f4443b);
    }

    /* renamed from: a */
    public <R> C2364j<R> m67983a(Class<R> cls) {
        C2363i.m67994b(cls);
        if (!m67975c()) {
            return m67992a();
        }
        return m67976b(cls.isInstance(this.f4443b) ? this.f4443b : null);
    }

    /* renamed from: a */
    public C2364j<T> m67990a(AbstractC2078am<C2364j<T>> amVar) {
        if (m67975c()) {
            return this;
        }
        C2363i.m67994b(amVar);
        return (C2364j) C2363i.m67994b(amVar.mo68267b());
    }

    /* renamed from: c */
    public T m67973c(T t) {
        T t2 = this.f4443b;
        return t2 != null ? t2 : t;
    }

    /* renamed from: b */
    public T m67979b(AbstractC2078am<? extends T> amVar) {
        T t = this.f4443b;
        return t != null ? t : amVar.mo68267b();
    }

    /* renamed from: c */
    public <X extends Throwable> T m67974c(AbstractC2078am<? extends X> amVar) throws Throwable {
        T t = this.f4443b;
        if (t != null) {
            return t;
        }
        throw amVar.mo68267b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2364j)) {
            return false;
        }
        return C2363i.m67998a(this.f4443b, ((C2364j) obj).f4443b);
    }

    public int hashCode() {
        return C2363i.m67999a(this.f4443b);
    }

    public String toString() {
        T t = this.f4443b;
        return t != null ? String.format("Optional[%s]", t) : "Optional.empty";
    }
}
