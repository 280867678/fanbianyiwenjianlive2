package p423f.p437x.p439c;

/* renamed from: f.x.c.n */
/* loaded from: classes2.dex */
public final class C7237n implements AbstractC7225d {

    /* renamed from: a */
    private final Class<?> f26349a;

    /* renamed from: b */
    private final String f26350b;

    public C7237n(Class<?> cls, String str) {
        C7234l.m30617e(cls, "jClass");
        C7234l.m30617e(str, "moduleName");
        this.f26349a = cls;
        this.f26350b = str;
    }

    @Override // p423f.p437x.p439c.AbstractC7225d
    /* renamed from: a */
    public Class<?> mo25020a() {
        return this.f26349a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7237n) && C7234l.m30613a(mo25020a(), ((C7237n) obj).mo25020a());
    }

    public int hashCode() {
        return mo25020a().hashCode();
    }

    public String toString() {
        return mo25020a().toString() + " (Kotlin reflection is not available)";
    }
}
