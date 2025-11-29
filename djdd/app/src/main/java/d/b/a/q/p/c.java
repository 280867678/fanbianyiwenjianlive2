package d.b.a.q.p;

import a.b.a.g0;
import d.b.a.q.h;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* loaded from: classes.dex */
final class c implements h {

    /* renamed from: a  reason: collision with root package name */
    private final h f6573a;

    /* renamed from: b  reason: collision with root package name */
    private final h f6574b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(h hVar, h hVar2) {
        this.f6573a = hVar;
        this.f6574b = hVar2;
    }

    h a() {
        return this.f6573a;
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f6573a.equals(cVar.f6573a) && this.f6574b.equals(cVar.f6574b);
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return (this.f6573a.hashCode() * 31) + this.f6574b.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f6573a + ", signature=" + this.f6574b + '}';
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        this.f6573a.a(messageDigest);
        this.f6574b.a(messageDigest);
    }
}
