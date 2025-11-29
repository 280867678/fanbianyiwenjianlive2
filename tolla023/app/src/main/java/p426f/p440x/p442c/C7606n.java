package p426f.p440x.p442c;

/* renamed from: f.x.c.n */
/* loaded from: classes2.dex */
public final class C7606n implements AbstractC7594d {

    /* renamed from: a */
    private final Class<?> f29956a;

    /* renamed from: b */
    private final String f29957b;

    public C7606n(Class<?> cls, String str) {
        C7603l.m1980e(cls, "jClass");
        C7603l.m1980e(str, "moduleName");
        this.f29956a = cls;
        this.f29957b = str;
    }

    @Override // p426f.p440x.p442c.AbstractC7594d
    /* renamed from: a */
    public Class<?> mo1967a() {
        return this.f29956a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7606n) && C7603l.m1984a(mo1967a(), ((C7606n) obj).mo1967a());
    }

    public int hashCode() {
        return mo1967a().hashCode();
    }

    public String toString() {
        return mo1967a().toString() + " (Kotlin reflection is not available)";
    }
}
