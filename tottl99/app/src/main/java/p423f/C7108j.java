package p423f;

import java.io.Serializable;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.j */
/* loaded from: classes2.dex */
public final class C7108j<A, B> implements Serializable {

    /* renamed from: a */
    private final A f26283a;

    /* renamed from: b */
    private final B f26284b;

    public C7108j(A a, B b) {
        this.f26283a = a;
        this.f26284b = b;
    }

    /* renamed from: a */
    public final A mo24821a() {
        return this.f26283a;
    }

    /* renamed from: b */
    public final B mo24822b() {
        return this.f26284b;
    }

    /* renamed from: c */
    public final A mo24823c() {
        return this.f26283a;
    }

    /* renamed from: d */
    public final B mo24824d() {
        return this.f26284b;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7108j)) {
                return false;
            }
            C7108j c7108j = (C7108j) obj;
            return C7234l.m30613a(this.f26283a, c7108j.f26283a) && C7234l.m30613a(this.f26284b, c7108j.f26284b);
        }
        return true;
    }

    public int hashCode() {
        A a = this.f26283a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f26284b;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return '(' + this.f26283a + ", " + this.f26284b + ')';
    }
}
