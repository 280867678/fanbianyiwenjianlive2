package tencent.p465o7;

import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.h */
/* loaded from: classes.dex */
public final class C3771h implements AbstractC3891p {

    /* renamed from: a */
    public final AbstractC3891p f15672a;

    /* renamed from: b */
    public final String f15673b;

    public C3771h() {
        throw null;
    }

    public C3771h(String str) {
        this.f15672a = AbstractC3891p.f15993G;
        this.f15673b = str;
    }

    public C3771h(String str, AbstractC3891p pVar) {
        this.f15672a = pVar;
        this.f15673b = str;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: b */
    public final Double mo5679b() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3771h)) {
            return false;
        }
        C3771h hVar = (C3771h) obj;
        return this.f15673b.equals(hVar.f15673b) && this.f15672a.equals(hVar.f15672a);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public final AbstractC3891p mo5678f() {
        return new C3771h(this.f15673b, this.f15672a.mo5678f());
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: g */
    public final Boolean mo5677g() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: h */
    public final String mo5676h() {
        throw new IllegalStateException("Control is not a String");
    }

    public final int hashCode() {
        return this.f15672a.hashCode() + (this.f15673b.hashCode() * 31);
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: i */
    public final Iterator mo5675i() {
        return null;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    public final AbstractC3891p mo5674l(String str, C3806j4 j4Var, List list) {
        throw new IllegalStateException("Control does not have functions");
    }
}
