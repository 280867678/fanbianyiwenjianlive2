package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.f7 */
/* loaded from: classes.dex */
public final class C3749f7 {

    /* renamed from: a */
    public final Object f15648a;

    /* renamed from: b */
    public final int f15649b;

    public C3749f7(Object obj, int i) {
        this.f15648a = obj;
        this.f15649b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3749f7)) {
            return false;
        }
        C3749f7 f7Var = (C3749f7) obj;
        return this.f15648a == f7Var.f15648a && this.f15649b == f7Var.f15649b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f15648a) * 65535) + this.f15649b;
    }
}
