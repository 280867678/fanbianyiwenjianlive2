package d;

import d.j.b.d;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class b<A, B> implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public final A f2879b;

    /* renamed from: c  reason: collision with root package name */
    public final B f2880c;

    public b(A a2, B b2) {
        this.f2879b = a2;
        this.f2880c = b2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return d.a(this.f2879b, bVar.f2879b) && d.a(this.f2880c, bVar.f2880c);
    }

    public int hashCode() {
        A a2 = this.f2879b;
        int i = 0;
        int hashCode = (a2 != null ? a2.hashCode() : 0) * 31;
        B b2 = this.f2880c;
        if (b2 != null) {
            i = b2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return '(' + this.f2879b + ", " + this.f2880c + ')';
    }
}
