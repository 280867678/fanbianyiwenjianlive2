package p063c.p118i.p187c;

import java.io.IOException;
import java.io.StringWriter;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p190y.C2851l;

/* renamed from: c.i.c.l */
/* loaded from: classes.dex */
public abstract class AbstractC2795l {
    /* renamed from: b */
    public C2792i m16009b() {
        if (m16006e()) {
            return (C2792i) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: c */
    public C2798o m16008c() {
        if (m16004g()) {
            return (C2798o) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: d */
    public C2800q m16007d() {
        if (m16003h()) {
            return (C2800q) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: e */
    public boolean m16006e() {
        return this instanceof C2792i;
    }

    /* renamed from: f */
    public boolean m16005f() {
        return this instanceof C2797n;
    }

    /* renamed from: g */
    public boolean m16004g() {
        return this instanceof C2798o;
    }

    /* renamed from: h */
    public boolean m16003h() {
        return this instanceof C2800q;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C2771c c2771c = new C2771c(stringWriter);
            c2771c.m16059R(true);
            C2851l.m15913b(this, c2771c);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
