package d.b.a.q;

import a.b.a.g0;
import a.b.a.h0;
import a.b.v.l.a;
import a.b.v.l.r;
import d.b.a.w.b;
import java.security.MessageDigest;

/* compiled from: Options.java */
/* loaded from: classes.dex */
public final class k implements h {

    /* renamed from: a  reason: collision with root package name */
    private final a<j<?>, Object> f6418a = new b();

    public void a(@g0 k kVar) {
        this.f6418a.a((r<? extends j<?>, ? extends Object>) kVar.f6418a);
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f6418a.equals(((k) obj).f6418a);
        }
        return false;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return this.f6418a.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f6418a + '}';
    }

    @g0
    public <T> k a(@g0 j<T> jVar, @g0 T t) {
        this.f6418a.put(jVar, t);
        return this;
    }

    @h0
    public <T> T a(@g0 j<T> jVar) {
        return this.f6418a.containsKey(jVar) ? (T) this.f6418a.get(jVar) : jVar.a();
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        for (int i2 = 0; i2 < this.f6418a.size(); i2++) {
            a(this.f6418a.b(i2), this.f6418a.d(i2), messageDigest);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void a(@g0 j<T> jVar, @g0 Object obj, @g0 MessageDigest messageDigest) {
        jVar.a((j<T>) obj, messageDigest);
    }
}
