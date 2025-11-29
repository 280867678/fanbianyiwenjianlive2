package tencent.p312j9;

/* compiled from: CycleDetector.java */
/* renamed from: tencent.j9.u */
/* loaded from: classes.dex */
public class C2635u {

    /* renamed from: a */
    public final Class<?> f11727a;

    /* renamed from: b */
    public final boolean f11728b;

    public C2635u(Class cls, boolean z, CycleDetector sVar) {
        this.f11727a = cls;
        this.f11728b = z;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2635u)) {
            return false;
        }
        C2635u uVar = (C2635u) obj;
        return uVar.f11727a.equals(this.f11727a) && uVar.f11728b == this.f11728b;
    }

    public int hashCode() {
        return ((this.f11727a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f11728b).hashCode();
    }
}
