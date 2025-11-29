package d.b.a.v;

import a.b.a.g0;
import d.b.a.q.h;
import d.b.a.w.j;
import java.security.MessageDigest;

/* compiled from: ObjectKey.java */
/* loaded from: classes.dex */
public final class d implements h {

    /* renamed from: a  reason: collision with root package name */
    private final Object f7255a;

    public d(@g0 Object obj) {
        this.f7255a = j.a(obj);
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        messageDigest.update(this.f7255a.toString().getBytes(h.CHARSET));
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f7255a.equals(((d) obj).f7255a);
        }
        return false;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return this.f7255a.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f7255a + '}';
    }
}
