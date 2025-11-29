package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.CssParser;

/* loaded from: classes3.dex */
public class o0OOOO0o implements oo0oO0 {
    public final String OooO00o;
    public final OooO00o OooO0O0;
    public final o0O0oo0o OooO0OO;
    public final o0O0oo0o OooO0Oo;
    public final boolean OooO0o;
    public final o0O0oo0o OooO0o0;

    /* loaded from: classes3.dex */
    public enum OooO00o {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static OooO00o OooO00o(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public o0OOOO0o(String str, OooO00o oooO00o, o0O0oo0o o0o0oo0o, o0O0oo0o o0o0oo0o2, o0O0oo0o o0o0oo0o3, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = o0o0oo0o;
        this.OooO0Oo = o0o0oo0o2;
        this.OooO0o0 = o0o0oo0o3;
        this.OooO0o = z;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        return new o00OOO0(o0o0000Var, this);
    }

    public o0O0oo0o OooO0O0() {
        return this.OooO0Oo;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public o0O0oo0o OooO0Oo() {
        return this.OooO0o0;
    }

    public OooO00o OooO0o() {
        return this.OooO0O0;
    }

    public o0O0oo0o OooO0o0() {
        return this.OooO0OO;
    }

    public boolean OooO0oO() {
        return this.OooO0o;
    }

    public String toString() {
        return "Trim Path: {start: " + this.OooO0OO + ", end: " + this.OooO0Oo + ", offset: " + this.OooO0o0 + CssParser.RULE_END;
    }
}
