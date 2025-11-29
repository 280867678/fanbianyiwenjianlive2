package tencent.p465o7;

import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.g */
/* loaded from: classes.dex */
public final class C3756g implements AbstractC3891p {

    /* renamed from: a */
    public final boolean f15661a;

    public C3756g(Boolean bool) {
        this.f15661a = bool == null ? false : bool.booleanValue();
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: b */
    public final Double mo5679b() {
        return Double.valueOf(true != this.f15661a ? 0.0d : 1.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3756g) && this.f15661a == ((C3756g) obj).f15661a;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public final AbstractC3891p mo5678f() {
        return new C3756g(Boolean.valueOf(this.f15661a));
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: g */
    public final Boolean mo5677g() {
        return Boolean.valueOf(this.f15661a);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: h */
    public final String mo5676h() {
        return Boolean.toString(this.f15661a);
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f15661a).hashCode();
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: i */
    public final Iterator mo5675i() {
        return null;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    public final AbstractC3891p mo5674l(String str, C3806j4 j4Var, List list) {
        if ("toString".equals(str)) {
            return new C3951t(Boolean.toString(this.f15661a));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.f15661a), str));
    }

    public final String toString() {
        return String.valueOf(this.f15661a);
    }
}
