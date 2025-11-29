package com;

/* compiled from: ۖۢۖۢۢۖۢۢۢۢۖۖۖۢۢۖۢۢۢۖۢۢۖۖۢۢۢۖۖۢ */
/* renamed from: com.cp */
/* loaded from: classes6.dex */
public abstract class AbstractC4113cp implements AbstractC2608ak {

    /* renamed from: a */
    public final AbstractC2608ak f11980a;

    public AbstractC4113cp(AbstractC2608ak akVar) {
        if (akVar != null) {
            this.f11980a = akVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        return this.f11980a.mo26140b(tfVar, j);
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f11980a.mo26143b();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f11980a.toString() + ")";
    }
}
