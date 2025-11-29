package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public abstract class w90 {
    public OooOOO OooO00o;

    /* loaded from: classes6.dex */
    public static final class OooO extends w90 {
        public OooO() {
            super();
            this.OooO00o = OooOOO.EOF;
        }

        @Override // com.google.android.exoplayer2.util.w90
        public w90 OooOO0o() {
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends w90 {
        public String OooO0O0;

        public OooO0O0() {
            super();
            this.OooO00o = OooOOO.Character;
        }

        @Override // com.google.android.exoplayer2.util.w90
        public w90 OooOO0o() {
            this.OooO0O0 = null;
            return this;
        }

        public OooO0O0 OooOOOO(String str) {
            this.OooO0O0 = str;
            return this;
        }

        public String OooOOOo() {
            return this.OooO0O0;
        }

        public String toString() {
            return OooOOOo();
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0OO extends w90 {
        public final StringBuilder OooO0O0 = new StringBuilder();

        public OooO0OO() {
            super();
            this.OooO00o = OooOOO.Comment;
        }

        @Override // com.google.android.exoplayer2.util.w90
        public w90 OooOO0o() {
            w90.OooOOO0(this.OooO0O0);
            return this;
        }

        public String OooOOOO() {
            return this.OooO0O0.toString();
        }

        public String toString() {
            return "<!--" + OooOOOO() + "-->";
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0o extends w90 {
        public final StringBuilder OooO0O0 = new StringBuilder();
        public String OooO0OO = null;
        public final StringBuilder OooO0Oo = new StringBuilder();
        public final StringBuilder OooO0o0 = new StringBuilder();
        public boolean OooO0o = false;

        public OooO0o() {
            super();
            this.OooO00o = OooOOO.Doctype;
        }

        @Override // com.google.android.exoplayer2.util.w90
        public w90 OooOO0o() {
            w90.OooOOO0(this.OooO0O0);
            this.OooO0OO = null;
            w90.OooOOO0(this.OooO0Oo);
            w90.OooOOO0(this.OooO0o0);
            this.OooO0o = false;
            return this;
        }

        public String OooOOOO() {
            return this.OooO0O0.toString();
        }

        public String OooOOOo() {
            return this.OooO0OO;
        }

        public String OooOOo() {
            return this.OooO0o0.toString();
        }

        public String OooOOo0() {
            return this.OooO0Oo.toString();
        }

        public boolean OooOOoo() {
            return this.OooO0o;
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0 extends OooOOO0 {
        public OooOO0() {
            this.OooO00o = OooOOO.EndTag;
        }

        public String toString() {
            return "</" + OooOoO() + ">";
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0O extends OooOOO0 {
        public OooOO0O() {
            this.OooOO0 = new c90();
            this.OooO00o = OooOOO.StartTag;
        }

        @Override // com.google.android.exoplayer2.util.w90.OooOOO0, com.google.android.exoplayer2.util.w90
        public /* bridge */ /* synthetic */ w90 OooOO0o() {
            OooOooO();
            return this;
        }

        @Override // com.google.android.exoplayer2.util.w90.OooOOO0
        public OooOOO0 OooOooO() {
            super.OooOO0o();
            this.OooOO0 = new c90();
            return this;
        }

        public OooOO0O Oooo000(String str, c90 c90Var) {
            this.OooO0O0 = str;
            this.OooOO0 = c90Var;
            this.OooO0OO = a90.OooO00o(str);
            return this;
        }

        public String toString() {
            c90 c90Var = this.OooOO0;
            if (c90Var == null || c90Var.size() <= 0) {
                return "<" + OooOoO() + ">";
            }
            return "<" + OooOoO() + " " + this.OooOO0.toString() + ">";
        }
    }

    /* loaded from: classes6.dex */
    public enum OooOOO {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    /* loaded from: classes6.dex */
    public static abstract class OooOOO0 extends w90 {
        public String OooO0O0;
        public String OooO0OO;
        public String OooO0Oo;
        public String OooO0o;
        public c90 OooOO0;
        public StringBuilder OooO0o0 = new StringBuilder();
        public boolean OooO0oO = false;
        public boolean OooO0oo = false;
        public boolean OooO = false;

        public OooOOO0() {
            super();
        }

        public final void OooOOOO(char c) {
            OooOOOo(String.valueOf(c));
        }

        public final void OooOOOo(String str) {
            String str2 = this.OooO0Oo;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.OooO0Oo = str;
        }

        public final void OooOOo(String str) {
            OooOo0O();
            if (this.OooO0o0.length() == 0) {
                this.OooO0o = str;
            } else {
                this.OooO0o0.append(str);
            }
        }

        public final void OooOOo0(char c) {
            OooOo0O();
            this.OooO0o0.append(c);
        }

        public final void OooOOoo(int[] iArr) {
            OooOo0O();
            for (int i : iArr) {
                this.OooO0o0.appendCodePoint(i);
            }
        }

        public final c90 OooOo() {
            return this.OooOO0;
        }

        public final void OooOo0(String str) {
            String str2 = this.OooO0O0;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.OooO0O0 = str;
            this.OooO0OO = a90.OooO00o(str);
        }

        public final void OooOo00(char c) {
            OooOo0(String.valueOf(c));
        }

        public final void OooOo0O() {
            this.OooO0oo = true;
            String str = this.OooO0o;
            if (str != null) {
                this.OooO0o0.append(str);
                this.OooO0o = null;
            }
        }

        public final void OooOo0o() {
            if (this.OooO0Oo != null) {
                OooOoo0();
            }
        }

        public final String OooOoO() {
            String str = this.OooO0O0;
            z80.OooO0O0(str == null || str.length() == 0);
            return this.OooO0O0;
        }

        public final boolean OooOoO0() {
            return this.OooO;
        }

        public final OooOOO0 OooOoOO(String str) {
            this.OooO0O0 = str;
            this.OooO0OO = a90.OooO00o(str);
            return this;
        }

        public final String OooOoo() {
            return this.OooO0OO;
        }

        public final void OooOoo0() {
            String str;
            if (this.OooOO0 == null) {
                this.OooOO0 = new c90();
            }
            String str2 = this.OooO0Oo;
            if (str2 != null) {
                String trim = str2.trim();
                this.OooO0Oo = trim;
                if (trim.length() > 0) {
                    if (this.OooO0oo) {
                        str = this.OooO0o0.length() > 0 ? this.OooO0o0.toString() : this.OooO0o;
                    } else {
                        str = this.OooO0oO ? "" : null;
                    }
                    this.OooOO0.OooOo(this.OooO0Oo, str);
                }
            }
            this.OooO0Oo = null;
            this.OooO0oO = false;
            this.OooO0oo = false;
            w90.OooOOO0(this.OooO0o0);
            this.OooO0o = null;
        }

        /* renamed from: OooOooO */
        public OooOOO0 OooOO0o() {
            this.OooO0O0 = null;
            this.OooO0OO = null;
            this.OooO0Oo = null;
            w90.OooOOO0(this.OooO0o0);
            this.OooO0o = null;
            this.OooO0oO = false;
            this.OooO0oo = false;
            this.OooO = false;
            this.OooOO0 = null;
            return this;
        }

        public final void OooOooo() {
            this.OooO0oO = true;
        }
    }

    public static void OooOOO0(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public final boolean OooO() {
        return this.OooO00o == OooOOO.EOF;
    }

    public final OooO0O0 OooO00o() {
        return (OooO0O0) this;
    }

    public final OooO0OO OooO0O0() {
        return (OooO0OO) this;
    }

    public final OooO0o OooO0OO() {
        return (OooO0o) this;
    }

    public final OooOO0 OooO0Oo() {
        return (OooOO0) this;
    }

    public final boolean OooO0o() {
        return this.OooO00o == OooOOO.Character;
    }

    public final OooOO0O OooO0o0() {
        return (OooOO0O) this;
    }

    public final boolean OooO0oO() {
        return this.OooO00o == OooOOO.Comment;
    }

    public final boolean OooO0oo() {
        return this.OooO00o == OooOOO.Doctype;
    }

    public final boolean OooOO0() {
        return this.OooO00o == OooOOO.EndTag;
    }

    public final boolean OooOO0O() {
        return this.OooO00o == OooOOO.StartTag;
    }

    public abstract w90 OooOO0o();

    public String OooOOO() {
        return getClass().getSimpleName();
    }

    public w90() {
    }
}
