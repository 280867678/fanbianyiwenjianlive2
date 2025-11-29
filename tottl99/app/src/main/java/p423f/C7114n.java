package p423f;

import java.io.Serializable;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.n */
/* loaded from: classes2.dex */
public final class C7114n<A, B, C> implements Serializable {

    /* renamed from: a */
    private final A f26290a;

    /* renamed from: b */
    private final B f26291b;

    /* renamed from: c */
    private final C f26292c;

    public C7114n(A a, B b, C c) {
        this.f26290a = a;
        this.f26291b = b;
        this.f26292c = c;
    }

    /* renamed from: a */
    public final A mo24833a() {
        return this.f26290a;
    }

    /* renamed from: b */
    public final B mo24834b() {
        return this.f26291b;
    }

    /* renamed from: c */
    public final C mo24835c() {
        return this.f26292c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7114n)) {
                return false;
            }
            C7114n c7114n = (C7114n) obj;
            return C7234l.m30613a(this.f26290a, c7114n.f26290a) && C7234l.m30613a(this.f26291b, c7114n.f26291b) && C7234l.m30613a(this.f26292c, c7114n.f26292c);
        }
        return true;
    }

    public int hashCode() {
        A a = this.f26290a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f26291b;
        int hashCode2 = (hashCode + (b != null ? b.hashCode() : 0)) * 31;
        C c = this.f26292c;
        if (c != null) {
            i = c.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return '(' + this.f26290a + ", " + this.f26291b + ", " + this.f26292c + ')';
    }
}
