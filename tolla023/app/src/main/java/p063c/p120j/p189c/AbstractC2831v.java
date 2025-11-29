package p063c.p120j.p189c;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p192y.p193n.C2892f;

/* renamed from: c.j.c.v */
/* loaded from: classes.dex */
public abstract class AbstractC2831v<T> {

    /* renamed from: c.j.c.v$a */
    /* loaded from: classes.dex */
    public class C2832a extends AbstractC2831v<T> {
        C2832a() {
            AbstractC2831v.this = r1;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: d */
        public T mo16794d(C2792a c2792a) {
            if (c2792a.mo16897X() == EnumC2794b.NULL) {
                c2792a.mo16899T();
                return null;
            }
            return (T) AbstractC2831v.this.mo16794d(c2792a);
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: f */
        public void mo16793f(C2795c c2795c, T t) {
            if (t == null) {
                c2795c.mo16884M();
            } else {
                AbstractC2831v.this.mo16793f(c2795c, t);
            }
        }
    }

    /* renamed from: a */
    public final T m16993a(Reader reader) {
        return mo16794d(new C2792a(reader));
    }

    /* renamed from: b */
    public final T m16992b(String str) {
        return m16993a(new StringReader(str));
    }

    /* renamed from: c */
    public final AbstractC2831v<T> m16991c() {
        return new C2832a();
    }

    /* renamed from: d */
    public abstract T mo16794d(C2792a c2792a);

    /* renamed from: e */
    public final AbstractC2819l m16990e(T t) {
        try {
            C2892f c2892f = new C2892f();
            mo16793f(c2892f, t);
            return c2892f.m16878c0();
        } catch (IOException e) {
            throw new C2820m(e);
        }
    }

    /* renamed from: f */
    public abstract void mo16793f(C2795c c2795c, T t);
}
