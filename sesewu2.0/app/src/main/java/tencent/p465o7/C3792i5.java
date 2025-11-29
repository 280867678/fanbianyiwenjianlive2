package tencent.p465o7;

import android.content.Context;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.i5 */
/* loaded from: classes.dex */
public final class C3792i5 extends AbstractC3673a6 {

    /* renamed from: a */
    public final Context f15711a;

    /* renamed from: b */
    public final AbstractC3763g6 f15712b;

    public C3792i5(Context context, @Nullable AbstractC3763g6 g6Var) {
        this.f15711a = context;
        this.f15712b = g6Var;
    }

    @Override // tencent.p465o7.AbstractC3673a6
    /* renamed from: a */
    public final Context mo6166a() {
        return this.f15711a;
    }

    @Override // tencent.p465o7.AbstractC3673a6
    @Nullable
    /* renamed from: b */
    public final AbstractC3763g6 mo6165b() {
        return this.f15712b;
    }

    public final boolean equals(Object obj) {
        AbstractC3763g6 g6Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3673a6) {
            AbstractC3673a6 a6Var = (AbstractC3673a6) obj;
            if (this.f15711a.equals(a6Var.mo6166a()) && ((g6Var = this.f15712b) != null ? g6Var.equals(a6Var.mo6165b()) : a6Var.mo6165b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f15711a.hashCode() ^ 1000003) * 1000003;
        AbstractC3763g6 g6Var = this.f15712b;
        return hashCode ^ (g6Var == null ? 0 : g6Var.hashCode());
    }

    public final String toString() {
        String obj = this.f15711a.toString();
        String valueOf = String.valueOf(this.f15712b);
        return "FlagsContext{context=" + obj + ", hermeticFileOverrides=" + valueOf + "}";
    }
}
