package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.ty */
/* loaded from: classes5.dex */
public abstract class AbstractC1909ty<T> extends j10 implements c10, AbstractC1476hu<T>, AbstractC2056xz {
    public final AbstractC1582ku OooO0o;
    public final AbstractC1582ku OooO0o0;

    public AbstractC1909ty(AbstractC1582ku kuVar, boolean z) {
        super(z);
        this.OooO0o = kuVar;
        this.OooO0o0 = kuVar.plus(this);
    }

    @Override // com.google.android.exoplayer2.util.j10
    public String OooOo00() {
        return d00.OooO00o(this) + " was cancelled";
    }

    @Override // com.google.android.exoplayer2.util.j10
    public String Oooo() {
        String OooO0O0 = C1838rz.OooO0O0(this.OooO0o0);
        if (OooO0O0 == null) {
            return super.Oooo();
        }
        return '\"' + OooO0O0 + "\":" + super.Oooo();
    }

    @Override // com.google.android.exoplayer2.util.j10
    public final void Oooo0(Throwable th) {
        C1946uz.OooO00o(this.OooO0o0, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.util.j10
    public final void OoooOO0(Object obj) {
        if (obj instanceof C1622lz) {
            C1622lz lzVar = (C1622lz) obj;
            o00O0O(lzVar.OooO00o, lzVar.OooO00o());
            return;
        }
        o00Oo0(obj);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public final AbstractC1582ku getContext() {
        return this.OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2056xz
    public AbstractC1582ku getCoroutineContext() {
        return this.OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.j10, com.google.android.exoplayer2.util.c10
    public boolean isActive() {
        return super.isActive();
    }

    @Override // com.google.android.exoplayer2.util.j10
    public final void o000oOoO() {
        o00Ooo();
    }

    public void o00O0O(Throwable th, boolean z) {
    }

    public void o00Oo0(T t) {
    }

    public void o00Ooo() {
    }

    public final <R> void o00o0O(a00 a00Var, R r, AbstractC1227aw<? super R, ? super AbstractC1476hu<? super T>, ? extends Object> awVar) {
        ooOO();
        a00Var.OooO00o(awVar, r, this);
    }

    public void o0OoOo0(Object obj) {
        OooOO0O(obj);
    }

    public final void ooOO() {
        Oooo0O0((c10) this.OooO0o.get(c10.OooO0OO));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public final void resumeWith(Object obj) {
        Object Oooo0oO = Oooo0oO(C1767pz.OooO0Oo(obj, null, 1, null));
        if (Oooo0oO != k10.OooO0O0) {
            o0OoOo0(Oooo0oO);
        }
    }
}
