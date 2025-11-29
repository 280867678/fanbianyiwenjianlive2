package p063c.p120j.p189c;

import java.io.IOException;
import java.io.StringWriter;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p192y.C2875l;

/* renamed from: c.j.c.l */
/* loaded from: classes.dex */
public abstract class AbstractC2819l {
    /* renamed from: b */
    public C2816i m17016b() {
        if (m17013e()) {
            return (C2816i) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: c */
    public C2822o m17015c() {
        if (m17011g()) {
            return (C2822o) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: d */
    public C2824q m17014d() {
        if (m17010h()) {
            return (C2824q) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: e */
    public boolean m17013e() {
        return this instanceof C2816i;
    }

    /* renamed from: f */
    public boolean m17012f() {
        return this instanceof C2821n;
    }

    /* renamed from: g */
    public boolean m17011g() {
        return this instanceof C2822o;
    }

    /* renamed from: h */
    public boolean m17010h() {
        return this instanceof C2824q;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C2795c c2795c = new C2795c(stringWriter);
            c2795c.m17066T(true);
            C2875l.m16920b(this, c2795c);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
