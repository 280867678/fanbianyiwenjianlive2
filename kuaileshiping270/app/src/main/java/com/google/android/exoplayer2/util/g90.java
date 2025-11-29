package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.j90;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

/* loaded from: classes6.dex */
public class g90 extends i90 {
    public OooO00o OooOO0o = new OooO00o();
    public OooO0O0 OooOOO0 = OooO0O0.noQuirks;

    /* loaded from: classes6.dex */
    public static class OooO00o implements Cloneable {
        public CharsetEncoder OooO0o;
        public Charset OooO0o0;
        public j90.OooO0O0 OooO0oO;
        public j90.OooO0OO OooO0Oo = j90.OooO0OO.base;
        public boolean OooO0oo = true;
        public boolean OooO = false;
        public int OooOO0 = 1;
        public EnumC3019OooO00o OooOO0O = EnumC3019OooO00o.html;

        /* renamed from: com.google.android.exoplayer2.util.g90$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public enum EnumC3019OooO00o {
            html,
            xml
        }

        public OooO00o() {
            OooO0oO(Charset.forName("UTF8"));
        }

        public j90.OooO0OO OooO() {
            return this.OooO0Oo;
        }

        public OooO00o OooO0o(String str) {
            OooO0oO(Charset.forName(str));
            return this;
        }

        public OooO00o OooO0oO(Charset charset) {
            this.OooO0o0 = charset;
            return this;
        }

        /* renamed from: OooO0oo */
        public OooO00o clone() {
            try {
                OooO00o oooO00o = (OooO00o) super.clone();
                oooO00o.OooO0o(this.OooO0o0.name());
                oooO00o.OooO0Oo = j90.OooO0OO.valueOf(this.OooO0Oo.name());
                return oooO00o;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

        public int OooOO0() {
            return this.OooOO0;
        }

        public boolean OooOO0O() {
            return this.OooO;
        }

        public CharsetEncoder OooOO0o() {
            CharsetEncoder newEncoder = this.OooO0o0.newEncoder();
            this.OooO0o = newEncoder;
            this.OooO0oO = j90.OooO0O0.OooO00o(newEncoder.charset().name());
            return this.OooO0o;
        }

        public EnumC3019OooO00o OooOOO() {
            return this.OooOO0O;
        }

        public boolean OooOOO0() {
            return this.OooO0oo;
        }
    }

    /* loaded from: classes6.dex */
    public enum OooO0O0 {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public g90(String str) {
        super(v90.OooOO0O("#root", t90.OooO0OO), str);
    }

    @Override // com.google.android.exoplayer2.util.i90, com.google.android.exoplayer2.util.m90
    public String OooOoO() {
        return "#document";
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String OooOoo0() {
        return super.ooOO();
    }

    public g90 o000000(OooO0O0 oooO0O0) {
        this.OooOOO0 = oooO0O0;
        return this;
    }

    public OooO0O0 o000OOo() {
        return this.OooOOO0;
    }

    public OooO00o o0O0O00() {
        return this.OooOO0o;
    }

    /* renamed from: oo0o0Oo */
    public g90 clone() {
        g90 g90Var = (g90) super.clone();
        g90Var.OooOO0o = this.OooOO0o.clone();
        return g90Var;
    }
}
