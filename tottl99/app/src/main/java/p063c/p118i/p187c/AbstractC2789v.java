package p063c.p118i.p187c;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p190y.p191n.C2850f;

/* renamed from: c.i.c.v */
/* loaded from: classes.dex */
public abstract class AbstractC2789v<T> {

    /* renamed from: c.i.c.v$a */
    /* loaded from: classes.dex */
    public class C2790a extends AbstractC2789v<T> {
        C2790a() {
            AbstractC2789v.this = r1;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: d */
        public T mo9816d(C2750a c2750a) {
            if (c2750a.mo9835V() == EnumC2752b.NULL) {
                c2750a.mo9833R();
                return null;
            }
            return (T) AbstractC2789v.this.mo9816d(c2750a);
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: f */
        public void mo9817f(C2753c c2753c, T t) {
            if (t == null) {
                c2753c.mo9850K();
            } else {
                AbstractC2789v.this.mo9817f(c2753c, t);
            }
        }
    }

    /* renamed from: a */
    public final T mo9933a(Reader reader) {
        return mo9816d(new C2750a(reader));
    }

    /* renamed from: b */
    public final T mo9934b(String str) {
        return mo9933a(new StringReader(str));
    }

    /* renamed from: c */
    public final AbstractC2789v<T> mo9935c() {
        return new C2790a();
    }

    /* renamed from: d */
    public abstract T mo9816d(C2750a c2750a);

    /* renamed from: e */
    public final AbstractC2777l mo9936e(T t) {
        try {
            C2850f c2850f = new C2850f();
            mo9817f(c2850f, t);
            return c2850f.mo10030a0();
        } catch (IOException e) {
            throw new C2778m(e);
        }
    }

    /* renamed from: f */
    public abstract void mo9817f(C2753c c2753c, T t);
}
