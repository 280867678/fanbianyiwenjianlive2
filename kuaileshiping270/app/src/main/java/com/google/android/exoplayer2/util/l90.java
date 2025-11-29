package com.google.android.exoplayer2.util;

import java.util.List;

/* loaded from: classes6.dex */
public abstract class l90 extends m90 {
    public Object OooO0o;

    @Override // com.google.android.exoplayer2.util.m90
    public m90 OooO(String str, String str2) {
        if (OooOo0O() || !str.equals(OooOoO())) {
            OoooOO0();
            super.OooO(str, str2);
        } else {
            this.OooO0o = str2;
        }
        return this;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String OooO0o(String str) {
        OoooOO0();
        return super.OooO0o(str);
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String OooO0oo(String str) {
        z80.OooOO0(str);
        if (!OooOo0O()) {
            return str.equals(OooOoO()) ? (String) this.OooO0o : "";
        }
        return super.OooO0oo(str);
    }

    @Override // com.google.android.exoplayer2.util.m90
    public final c90 OooOO0() {
        OoooOO0();
        return (c90) this.OooO0o;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String OooOO0O() {
        return OooOo0o() ? Oooo00O().OooOO0O() : "";
    }

    @Override // com.google.android.exoplayer2.util.m90
    public int OooOOO() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOOo(String str) {
    }

    @Override // com.google.android.exoplayer2.util.m90
    public List<m90> OooOOoo() {
        throw new UnsupportedOperationException("Leaf Nodes do not have child nodes.");
    }

    @Override // com.google.android.exoplayer2.util.m90
    public boolean OooOo0(String str) {
        OoooOO0();
        return super.OooOo0(str);
    }

    @Override // com.google.android.exoplayer2.util.m90
    public final boolean OooOo0O() {
        return this.OooO0o instanceof c90;
    }

    public String OoooO() {
        return OooO0oo(OooOoO());
    }

    public final void OoooOO0() {
        if (!OooOo0O()) {
            Object obj = this.OooO0o;
            c90 c90Var = new c90();
            this.OooO0o = c90Var;
            if (obj != null) {
                c90Var.OooOo(OooOoO(), (String) obj);
            }
        }
    }
}
