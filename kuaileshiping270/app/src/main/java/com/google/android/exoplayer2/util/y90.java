package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.w90;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class y90 {
    public static final char[] OooOOo;
    public w90.OooOOO0 OooO;
    public final o90 OooO00o;
    public final s90 OooO0O0;
    public w90 OooO0Oo;
    public String OooOOOO;
    public z90 OooO0OO = z90.OooO0Oo;
    public boolean OooO0o0 = false;
    public String OooO0o = null;
    public StringBuilder OooO0oO = new StringBuilder(1024);
    public StringBuilder OooO0oo = new StringBuilder(1024);
    public w90.OooOO0O OooOO0 = new w90.OooOO0O();
    public w90.OooOO0 OooOO0O = new w90.OooOO0();
    public w90.OooO0O0 OooOO0o = new w90.OooO0O0();
    public w90.OooO0o OooOOO0 = new w90.OooO0o();
    public w90.OooO0OO OooOOO = new w90.OooO0OO();
    public final int[] OooOOOo = new int[1];
    public final int[] OooOOo0 = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', WebvttCueParser.CHAR_SPACE, WebvttCueParser.CHAR_LESS_THAN, WebvttCueParser.CHAR_AMPERSAND};
        OooOOo = cArr;
        Arrays.sort(cArr);
    }

    public y90(o90 o90Var, s90 s90Var) {
        this.OooO00o = o90Var;
        this.OooO0O0 = s90Var;
    }

    public void OooO(char c) {
        OooOO0(String.valueOf(c));
    }

    public void OooO00o(z90 z90Var) {
        this.OooO00o.OooO00o();
        this.OooO0OO = z90Var;
    }

    public String OooO0O0() {
        return this.OooOOOO;
    }

    public final void OooO0OO(String str) {
        if (this.OooO0O0.OooO0o()) {
            this.OooO0O0.add(new r90(this.OooO00o.OooOooo(), "Invalid character reference: %s", str));
        }
    }

    public int[] OooO0Oo(Character ch, boolean z) {
        int i;
        if (this.OooO00o.OooOOo()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.OooO00o.OooOOo0()) || this.OooO00o.OooOoO0(OooOOo)) {
            return null;
        }
        int[] iArr = this.OooOOOo;
        this.OooO00o.OooOOoo();
        if (this.OooO00o.OooOo00("#")) {
            boolean OooOo0 = this.OooO00o.OooOo0("X");
            o90 o90Var = this.OooO00o;
            String OooO0oO = OooOo0 ? o90Var.OooO0oO() : o90Var.OooO0o();
            if (OooO0oO.length() == 0) {
                OooO0OO("numeric reference with no numerals");
                this.OooO00o.Oooo00O();
                return null;
            }
            if (!this.OooO00o.OooOo00(";")) {
                OooO0OO("missing semicolon");
            }
            try {
                i = Integer.valueOf(OooO0oO, OooOo0 ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                i = -1;
            }
            if (i == -1 || ((i >= 55296 && i <= 57343) || i > 1114111)) {
                OooO0OO("character outside of valid range");
                iArr[0] = 65533;
                return iArr;
            }
            iArr[0] = i;
            return iArr;
        }
        String OooO = this.OooO00o.OooO();
        boolean OooOo0O = this.OooO00o.OooOo0O(WebvttCueParser.CHAR_SEMI_COLON);
        if (!(j90.OooO0o(OooO) || (j90.OooO0oO(OooO) && OooOo0O))) {
            this.OooO00o.Oooo00O();
            if (OooOo0O) {
                OooO0OO(String.format("invalid named referenece '%s'", OooO));
            }
            return null;
        } else if (!z || (!this.OooO00o.OooOoo0() && !this.OooO00o.OooOoO() && !this.OooO00o.OooOo('=', '-', '_'))) {
            if (!this.OooO00o.OooOo00(";")) {
                OooO0OO("missing semicolon");
            }
            int OooO0Oo = j90.OooO0Oo(OooO, this.OooOOo0);
            if (OooO0Oo == 1) {
                iArr[0] = this.OooOOo0[0];
                return iArr;
            } else if (OooO0Oo == 2) {
                return this.OooOOo0;
            } else {
                z80.OooO00o("Unexpected characters returned for " + OooO);
                throw null;
            }
        } else {
            this.OooO00o.Oooo00O();
            return null;
        }
    }

    public void OooO0o() {
        this.OooOOO0.OooOO0o();
    }

    public void OooO0o0() {
        this.OooOOO.OooOO0o();
    }

    public w90.OooOOO0 OooO0oO(boolean z) {
        w90.OooOOO0 oooOOO0;
        if (z) {
            oooOOO0 = this.OooOO0;
            oooOOO0.OooOooO();
        } else {
            oooOOO0 = this.OooOO0O;
            oooOOO0.OooOO0o();
        }
        this.OooO = oooOOO0;
        return oooOOO0;
    }

    public void OooO0oo() {
        w90.OooOOO0(this.OooO0oo);
    }

    public void OooOO0(String str) {
        if (this.OooO0o == null) {
            this.OooO0o = str;
            return;
        }
        if (this.OooO0oO.length() == 0) {
            this.OooO0oO.append(this.OooO0o);
        }
        this.OooO0oO.append(str);
    }

    public void OooOO0O(w90 w90Var) {
        z80.OooO0OO(this.OooO0o0, "There is an unread token pending!");
        this.OooO0Oo = w90Var;
        this.OooO0o0 = true;
        w90.OooOOO oooOOO = w90Var.OooO00o;
        if (oooOOO == w90.OooOOO.StartTag) {
            this.OooOOOO = ((w90.OooOO0O) w90Var).OooO0O0;
        } else if (oooOOO == w90.OooOOO.EndTag && ((w90.OooOO0) w90Var).OooOO0 != null) {
            OooOOo0("Attributes incorrectly present on end tag");
        }
    }

    public void OooOO0o(int[] iArr) {
        OooOO0(new String(iArr, 0, iArr.length));
    }

    public void OooOOO() {
        OooOO0O(this.OooOOO0);
    }

    public void OooOOO0() {
        OooOO0O(this.OooOOO);
    }

    public void OooOOOO() {
        this.OooO.OooOo0o();
        OooOO0O(this.OooO);
    }

    public void OooOOOo(z90 z90Var) {
        if (this.OooO0O0.OooO0o()) {
            this.OooO0O0.add(new r90(this.OooO00o.OooOooo(), "Unexpectedly reached end of file (EOF) in input state [%s]", z90Var));
        }
    }

    public void OooOOo(z90 z90Var) {
        if (this.OooO0O0.OooO0o()) {
            this.OooO0O0.add(new r90(this.OooO00o.OooOooo(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.OooO00o.OooOOo0()), z90Var));
        }
    }

    public void OooOOo0(String str) {
        if (this.OooO0O0.OooO0o()) {
            this.OooO0O0.add(new r90(this.OooO00o.OooOooo(), str));
        }
    }

    public boolean OooOOoo() {
        return this.OooOOOO != null && this.OooO.OooOoO().equalsIgnoreCase(this.OooOOOO);
    }

    public void OooOo0(z90 z90Var) {
        this.OooO0OO = z90Var;
    }

    public w90 OooOo00() {
        while (!this.OooO0o0) {
            this.OooO0OO.OooOOO(this, this.OooO00o);
        }
        if (this.OooO0oO.length() > 0) {
            String sb = this.OooO0oO.toString();
            StringBuilder sb2 = this.OooO0oO;
            sb2.delete(0, sb2.length());
            this.OooO0o = null;
            w90.OooO0O0 oooO0O0 = this.OooOO0o;
            oooO0O0.OooOOOO(sb);
            return oooO0O0;
        }
        String str = this.OooO0o;
        if (str != null) {
            w90.OooO0O0 oooO0O02 = this.OooOO0o;
            oooO0O02.OooOOOO(str);
            this.OooO0o = null;
            return oooO0O02;
        }
        this.OooO0o0 = false;
        return this.OooO0Oo;
    }
}
