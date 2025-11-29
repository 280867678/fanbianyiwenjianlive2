package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public abstract class q00 extends AbstractC1875sz {
    public long OooO0Oo;
    public r20<j00<?>> OooO0o;
    public boolean OooO0o0;

    public static /* synthetic */ void OooOo0(q00 q00Var, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            q00Var.OooOo00(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    public final void OooOOOo(boolean z) {
        long OooOOo0 = this.OooO0Oo - OooOOo0(z);
        this.OooO0Oo = OooOOo0;
        if (OooOOo0 <= 0) {
            if (c00.OooO00o()) {
                if (!(this.OooO0Oo == 0)) {
                    throw new AssertionError();
                }
            }
            if (this.OooO0o0) {
                shutdown();
            }
        }
    }

    public final void OooOOo(j00<?> j00Var) {
        r20<j00<?>> r20Var = this.OooO0o;
        if (r20Var == null) {
            r20Var = new r20<>();
            this.OooO0o = r20Var;
        }
        r20Var.OooO00o(j00Var);
    }

    public final long OooOOo0(boolean z) {
        return z ? 4294967296L : 1L;
    }

    public long OooOOoo() {
        r20<j00<?>> r20Var = this.OooO0o;
        return (r20Var == null || r20Var.OooO0OO()) ? Long.MAX_VALUE : 0L;
    }

    public final boolean OooOo() {
        j00<?> OooO0Oo;
        r20<j00<?>> r20Var = this.OooO0o;
        if (r20Var == null || (OooO0Oo = r20Var.OooO0Oo()) == null) {
            return false;
        }
        OooO0Oo.run();
        return true;
    }

    public final void OooOo00(boolean z) {
        this.OooO0Oo += OooOOo0(z);
        if (!z) {
            this.OooO0o0 = true;
        }
    }

    public final boolean OooOo0O() {
        return this.OooO0Oo >= OooOOo0(true);
    }

    public final boolean OooOo0o() {
        r20<j00<?>> r20Var = this.OooO0o;
        if (r20Var != null) {
            return r20Var.OooO0OO();
        }
        return true;
    }

    public void shutdown() {
    }
}
