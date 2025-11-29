package p421f.p435x.p437c;

/* renamed from: f.x.c.n */
/* loaded from: classes2.dex */
public final class C7264n implements AbstractC7252d {

    /* renamed from: a */
    private final Class<?> f29198a;

    /* renamed from: b */
    private final String f29199b;

    public C7264n(Class<?> cls, String str) {
        C7261l.m1863e(cls, "jClass");
        C7261l.m1863e(str, "moduleName");
        this.f29198a = cls;
        this.f29199b = str;
    }

    @Override // p421f.p435x.p437c.AbstractC7252d
    /* renamed from: a */
    public Class<?> mo1850a() {
        return this.f29198a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7264n) && C7261l.m1867a(mo1850a(), ((C7264n) obj).mo1850a());
    }

    public int hashCode() {
        return mo1850a().hashCode();
    }

    public String toString() {
        return mo1850a().toString() + " (Kotlin reflection is not available)";
    }
}
