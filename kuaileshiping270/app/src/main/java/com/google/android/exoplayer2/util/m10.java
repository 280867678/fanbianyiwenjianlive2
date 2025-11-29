package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public abstract class m10 extends AbstractC1875sz {
    public abstract m10 OooOOOo();

    public final String OooOOo0() {
        m10 m10Var;
        m10 OooO0O0 = l00.OooO0O0();
        if (this == OooO0O0) {
            return "Dispatchers.Main";
        }
        try {
            m10Var = OooO0O0.OooOOOo();
        } catch (UnsupportedOperationException unused) {
            m10Var = null;
        }
        if (this == m10Var) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public String toString() {
        String OooOOo0 = OooOOo0();
        if (OooOOo0 != null) {
            return OooOOo0;
        }
        return d00.OooO00o(this) + '@' + d00.OooO0O0(this);
    }
}
