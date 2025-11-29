package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.o00OOO0O;
import com.google.android.exoplayer2.util.o0OOOO0o;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class o00OOO0 implements o00O0O00, o00OOO0O.OooO0O0 {
    public final String OooO00o;
    public final boolean OooO0O0;
    public final List<o00OOO0O.OooO0O0> OooO0OO = new ArrayList();
    public final o0OOOO0o.OooO00o OooO0Oo;
    public final o00OOO0O<?, Float> OooO0o;
    public final o00OOO0O<?, Float> OooO0o0;
    public final o00OOO0O<?, Float> OooO0oO;

    public o00OOO0(o0o0000 o0o0000Var, o0OOOO0o o0oooo0o) {
        this.OooO00o = o0oooo0o.OooO0OO();
        this.OooO0O0 = o0oooo0o.OooO0oO();
        this.OooO0Oo = o0oooo0o.OooO0o();
        this.OooO0o0 = o0oooo0o.OooO0o0().OooO00o();
        this.OooO0o = o0oooo0o.OooO0O0().OooO00o();
        this.OooO0oO = o0oooo0o.OooO0Oo().OooO00o();
        o0o0000Var.OooO0o0(this.OooO0o0);
        o0o0000Var.OooO0o0(this.OooO0o);
        o0o0000Var.OooO0o0(this.OooO0oO);
        this.OooO0o0.OooO00o(this);
        this.OooO0o.OooO00o(this);
        this.OooO0oO.OooO00o(this);
    }

    public o0OOOO0o.OooO00o OooO() {
        return this.OooO0Oo;
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        for (int i = 0; i < this.OooO0OO.size(); i++) {
            this.OooO0OO.get(i).OooO00o();
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
    }

    public void OooO0OO(o00OOO0O.OooO0O0 oooO0O0) {
        this.OooO0OO.add(oooO0O0);
    }

    public o00OOO0O<?, Float> OooO0o0() {
        return this.OooO0o;
    }

    public o00OOO0O<?, Float> OooO0oO() {
        return this.OooO0oO;
    }

    public o00OOO0O<?, Float> OooO0oo() {
        return this.OooO0o0;
    }

    public boolean OooOO0() {
        return this.OooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO00o;
    }
}
