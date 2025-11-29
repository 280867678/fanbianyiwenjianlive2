package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public class f10 extends j10 implements AbstractC1552jz {
    public final boolean OooO0o0 = o0OoOo0();

    public f10(c10 c10Var) {
        super(true);
        Oooo0O0(c10Var);
    }

    @Override // com.google.android.exoplayer2.util.j10
    public boolean OooOoo() {
        return this.OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.j10
    public boolean OooOooO() {
        return true;
    }

    public final boolean o0OoOo0() {
        j10 j10Var;
        AbstractC1412fz Oooo000 = Oooo000();
        if (!(Oooo000 instanceof C1447gz)) {
            Oooo000 = null;
        }
        C1447gz gzVar = (C1447gz) Oooo000;
        if (!(gzVar == null || (j10Var = (j10) gzVar.OooO0oO) == null)) {
            while (!j10Var.OooOoo()) {
                AbstractC1412fz Oooo0002 = j10Var.Oooo000();
                if (!(Oooo0002 instanceof C1447gz)) {
                    Oooo0002 = null;
                }
                C1447gz gzVar2 = (C1447gz) Oooo0002;
                if (gzVar2 != null) {
                    j10Var = (j10) gzVar2.OooO0oO;
                    if (j10Var == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
