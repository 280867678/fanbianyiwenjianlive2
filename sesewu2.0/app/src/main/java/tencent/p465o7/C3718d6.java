package tencent.p465o7;

import javax.annotation.CheckForNull;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.d6 */
/* loaded from: classes.dex */
public final class C3718d6 extends AbstractC3733e6 {

    /* renamed from: a */
    public static final C3718d6 f15601a = new C3718d6();

    @Override // tencent.p465o7.AbstractC3733e6
    /* renamed from: a */
    public final Object mo6193a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // tencent.p465o7.AbstractC3733e6
    /* renamed from: b */
    public final boolean mo6192b() {
        return false;
    }

    public final boolean equals(@CheckForNull Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
