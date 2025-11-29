package p063c.p118i.p187c;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p190y.p191n.C2868f;

/* renamed from: c.i.c.v */
/* loaded from: classes.dex */
public abstract class AbstractC2807v<T> {

    /* renamed from: c.i.c.v$a */
    /* loaded from: classes.dex */
    public class C2808a extends AbstractC2807v<T> {
        C2808a() {
            AbstractC2807v.this = r1;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: d */
        public T mo15787d(C2768a c2768a) {
            if (c2768a.mo15890V() == EnumC2770b.NULL) {
                c2768a.mo15892R();
                return null;
            }
            return (T) AbstractC2807v.this.mo15787d(c2768a);
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: f */
        public void mo15786f(C2771c c2771c, T t) {
            if (t == null) {
                c2771c.mo15877K();
            } else {
                AbstractC2807v.this.mo15786f(c2771c, t);
            }
        }
    }

    /* renamed from: a */
    public final T m15986a(Reader reader) {
        return mo15787d(new C2768a(reader));
    }

    /* renamed from: b */
    public final T m15985b(String str) {
        return m15986a(new StringReader(str));
    }

    /* renamed from: c */
    public final AbstractC2807v<T> m15984c() {
        return new C2808a();
    }

    /* renamed from: d */
    public abstract T mo15787d(C2768a c2768a);

    /* renamed from: e */
    public final AbstractC2795l m15983e(T t) {
        try {
            C2868f c2868f = new C2868f();
            mo15786f(c2868f, t);
            return c2868f.m15871a0();
        } catch (IOException e) {
            throw new C2796m(e);
        }
    }

    /* renamed from: f */
    public abstract void mo15786f(C2771c c2771c, T t);
}
