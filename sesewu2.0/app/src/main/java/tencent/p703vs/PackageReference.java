package tencent.p703vs;

/* renamed from: tencent.vs.l */
/* loaded from: classes.dex */
public final class PackageReference implements ClassBasedDeclarationContainer {

    /* renamed from: a */
    public final Class<?> f22776a;

    public PackageReference(Class<?> cls, String str) {
        C5964j.m2153e(cls, "jClass");
        C5964j.m2153e(str, "moduleName");
        this.f22776a = cls;
    }

    @Override // tencent.p703vs.ClassBasedDeclarationContainer
    /* renamed from: a */
    public Class<?> mo2145a() {
        return this.f22776a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof PackageReference) && C5964j.m2157a(this.f22776a, ((PackageReference) obj).f22776a);
    }

    public int hashCode() {
        return this.f22776a.hashCode();
    }

    public String toString() {
        return C5964j.m2149i(this.f22776a.toString(), " (Kotlin reflection is not available)");
    }
}
