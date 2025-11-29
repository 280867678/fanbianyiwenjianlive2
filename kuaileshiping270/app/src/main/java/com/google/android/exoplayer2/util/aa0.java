package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.w90;
import java.io.Reader;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public abstract class aa0 {
    public o90 OooO00o;
    public y90 OooO0O0;
    public g90 OooO0OO;
    public ArrayList<i90> OooO0Oo;
    public w90 OooO0o;
    public String OooO0o0;
    public s90 OooO0oO;
    public t90 OooO0oo;
    public w90.OooOO0O OooO = new w90.OooOO0O();
    public w90.OooOO0 OooOO0 = new w90.OooOO0();

    public i90 OooO00o() {
        int size = this.OooO0Oo.size();
        if (size > 0) {
            return this.OooO0Oo.get(size - 1);
        }
        return null;
    }

    public void OooO0O0(Reader reader, String str, s90 s90Var, t90 t90Var) {
        z80.OooOO0O(reader, "String input must not be null");
        z80.OooOO0O(str, "BaseURI must not be null");
        this.OooO0OO = new g90(str);
        this.OooO0oo = t90Var;
        this.OooO00o = new o90(reader);
        this.OooO0oO = s90Var;
        this.OooO0o = null;
        this.OooO0O0 = new y90(this.OooO00o, s90Var);
        this.OooO0Oo = new ArrayList<>(32);
        this.OooO0o0 = str;
    }

    public g90 OooO0OO(Reader reader, String str, s90 s90Var, t90 t90Var) {
        OooO0O0(reader, str, s90Var, t90Var);
        OooO0oo();
        return this.OooO0OO;
    }

    public abstract boolean OooO0Oo(w90 w90Var);

    public boolean OooO0o(String str) {
        w90 w90Var = this.OooO0o;
        w90.OooOO0O oooOO0O = this.OooO;
        if (w90Var == oooOO0O) {
            w90.OooOO0O oooOO0O2 = new w90.OooOO0O();
            oooOO0O2.OooOoOO(str);
            return OooO0Oo(oooOO0O2);
        }
        oooOO0O.OooOooO();
        oooOO0O.OooOoOO(str);
        return OooO0Oo(oooOO0O);
    }

    public boolean OooO0o0(String str) {
        w90 w90Var = this.OooO0o;
        w90.OooOO0 oooOO0 = this.OooOO0;
        if (w90Var == oooOO0) {
            w90.OooOO0 oooOO02 = new w90.OooOO0();
            oooOO02.OooOoOO(str);
            return OooO0Oo(oooOO02);
        }
        oooOO0.OooOO0o();
        oooOO0.OooOoOO(str);
        return OooO0Oo(oooOO0);
    }

    public boolean OooO0oO(String str, c90 c90Var) {
        w90 w90Var = this.OooO0o;
        w90.OooOO0O oooOO0O = this.OooO;
        if (w90Var == oooOO0O) {
            w90.OooOO0O oooOO0O2 = new w90.OooOO0O();
            oooOO0O2.Oooo000(str, c90Var);
            return OooO0Oo(oooOO0O2);
        }
        oooOO0O.OooOooO();
        this.OooO.Oooo000(str, c90Var);
        return OooO0Oo(this.OooO);
    }

    public void OooO0oo() {
        w90 OooOo00;
        do {
            OooOo00 = this.OooO0O0.OooOo00();
            OooO0Oo(OooOo00);
            OooOo00.OooOO0o();
        } while (OooOo00.OooO00o != w90.OooOOO.EOF);
    }
}
