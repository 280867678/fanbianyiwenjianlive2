package p063c.p118i.p187c;

import java.io.IOException;
import java.io.StringWriter;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p190y.C2833l;

/* renamed from: c.i.c.l */
/* loaded from: classes.dex */
public abstract class AbstractC2777l {
    /* renamed from: b */
    public C2774i mo9904b() {
        if (mo9907e()) {
            return (C2774i) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: c */
    public C2780o mo9905c() {
        if (mo9909g()) {
            return (C2780o) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: d */
    public C2782q mo9906d() {
        if (mo9910h()) {
            return (C2782q) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: e */
    public boolean mo9907e() {
        return this instanceof C2774i;
    }

    /* renamed from: f */
    public boolean mo9908f() {
        return this instanceof C2779n;
    }

    /* renamed from: g */
    public boolean mo9909g() {
        return this instanceof C2780o;
    }

    /* renamed from: h */
    public boolean mo9910h() {
        return this instanceof C2782q;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C2753c c2753c = new C2753c(stringWriter);
            c2753c.mo9853R(true);
            C2833l.m13690b(this, c2753c);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
