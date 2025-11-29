package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.CssParser;
import com.google.android.exoplayer2.util.p50;
import com.google.android.exoplayer2.util.r50;
import com.google.android.exoplayer2.util.s50;
import com.google.android.exoplayer2.util.v50;
import com.google.android.exoplayer2.util.z50;
import java.io.IOException;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSink;

/* loaded from: classes6.dex */
public final class bb0 {
    public static final char[] OooOO0o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern OooOOO0 = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    @Nullable
    public v50.OooO00o OooO;
    public final String OooO00o;
    public final s50 OooO0O0;
    @Nullable
    public String OooO0OO;
    @Nullable
    public s50.OooO00o OooO0Oo;
    public final r50.OooO00o OooO0o;
    public final z50.OooO00o OooO0o0 = new z50.OooO00o();
    @Nullable
    public u50 OooO0oO;
    public final boolean OooO0oo;
    @Nullable
    public p50.OooO00o OooOO0;
    @Nullable
    public a60 OooOO0O;

    /* loaded from: classes6.dex */
    public static class OooO00o extends a60 {
        public final a60 OooO00o;
        public final u50 OooO0O0;

        public OooO00o(a60 a60Var, u50 u50Var) {
            this.OooO00o = a60Var;
            this.OooO0O0 = u50Var;
        }

        @Override // com.google.android.exoplayer2.util.a60
        public void OooO(BufferedSink bufferedSink) throws IOException {
            this.OooO00o.OooO(bufferedSink);
        }

        @Override // com.google.android.exoplayer2.util.a60
        public long OooO00o() throws IOException {
            return this.OooO00o.OooO00o();
        }

        @Override // com.google.android.exoplayer2.util.a60
        public u50 OooO0O0() {
            return this.OooO0O0;
        }
    }

    public bb0(String str, s50 s50Var, @Nullable String str2, @Nullable r50 r50Var, @Nullable u50 u50Var, boolean z, boolean z2, boolean z3) {
        this.OooO00o = str;
        this.OooO0O0 = s50Var;
        this.OooO0OO = str2;
        this.OooO0oO = u50Var;
        this.OooO0oo = z;
        if (r50Var != null) {
            this.OooO0o = r50Var.OooO0o();
        } else {
            this.OooO0o = new r50.OooO00o();
        }
        if (z2) {
            this.OooOO0 = new p50.OooO00o();
        } else if (z3) {
            v50.OooO00o oooO00o = new v50.OooO00o();
            this.OooO = oooO00o;
            oooO00o.OooO0Oo(v50.OooO0o);
        }
    }

    public static String OooO0oO(String str, boolean z) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, 0, i);
                OooO0oo(buffer, str, i, length, z);
                return buffer.readUtf8();
            }
            i += Character.charCount(codePointAt);
        }
        return str;
    }

    public static void OooO0oo(Buffer buffer, String str, int i, int i2, boolean z) {
        Buffer buffer2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    buffer2.writeUtf8CodePoint(codePointAt);
                    while (!buffer2.exhausted()) {
                        int readByte = buffer2.readByte() & 255;
                        buffer.writeByte(37);
                        buffer.writeByte((int) OooOO0o[(readByte >> 4) & 15]);
                        buffer.writeByte((int) OooOO0o[readByte & 15]);
                    }
                } else {
                    buffer.writeUtf8CodePoint(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    public z50.OooO00o OooO() {
        s50 s50Var;
        s50.OooO00o oooO00o = this.OooO0Oo;
        if (oooO00o != null) {
            s50Var = oooO00o.OooO0OO();
        } else {
            s50Var = this.OooO0O0.OooOoo(this.OooO0OO);
            if (s50Var == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.OooO0O0 + ", Relative: " + this.OooO0OO);
            }
        }
        OooO00o oooO00o2 = this.OooOO0O;
        if (oooO00o2 == null) {
            p50.OooO00o oooO00o3 = this.OooOO0;
            if (oooO00o3 != null) {
                oooO00o2 = oooO00o3.OooO0OO();
            } else {
                v50.OooO00o oooO00o4 = this.OooO;
                if (oooO00o4 != null) {
                    oooO00o2 = oooO00o4.OooO0OO();
                } else if (this.OooO0oo) {
                    oooO00o2 = a60.OooO0o0(null, new byte[0]);
                }
            }
        }
        u50 u50Var = this.OooO0oO;
        if (u50Var != null) {
            if (oooO00o2 != null) {
                oooO00o2 = new OooO00o(oooO00o2, u50Var);
            } else {
                this.OooO0o.OooO00o("Content-Type", u50Var.toString());
            }
        }
        z50.OooO00o oooO00o5 = this.OooO0o0;
        oooO00o5.OooOO0(s50Var);
        oooO00o5.OooO0Oo(this.OooO0o.OooO0Oo());
        oooO00o5.OooO0o0(this.OooO00o, oooO00o2);
        return oooO00o5;
    }

    public void OooO00o(String str, String str2, boolean z) {
        if (z) {
            this.OooOO0.OooO0O0(str, str2);
        } else {
            this.OooOO0.OooO00o(str, str2);
        }
    }

    public void OooO0O0(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.OooO0oO = u50.OooO0OO(str2);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e);
            }
        } else {
            this.OooO0o.OooO00o(str, str2);
        }
    }

    public void OooO0OO(r50 r50Var, a60 a60Var) {
        this.OooO.OooO00o(r50Var, a60Var);
    }

    public void OooO0Oo(v50.OooO0O0 oooO0O0) {
        this.OooO.OooO0O0(oooO0O0);
    }

    public void OooO0o(String str, @Nullable String str2, boolean z) {
        String str3 = this.OooO0OO;
        if (str3 != null) {
            s50.OooO00o OooOOo0 = this.OooO0O0.OooOOo0(str3);
            this.OooO0Oo = OooOOo0;
            if (OooOOo0 != null) {
                this.OooO0OO = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.OooO0O0 + ", Relative: " + this.OooO0OO);
            }
        }
        if (z) {
            this.OooO0Oo.OooO00o(str, str2);
        } else {
            this.OooO0Oo.OooO0O0(str, str2);
        }
    }

    public void OooO0o0(String str, String str2, boolean z) {
        if (this.OooO0OO != null) {
            String OooO0oO = OooO0oO(str2, z);
            String str3 = this.OooO0OO;
            String replace = str3.replace(CssParser.RULE_START + str + CssParser.RULE_END, OooO0oO);
            if (!OooOOO0.matcher(replace).matches()) {
                this.OooO0OO = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    public void OooOO0(a60 a60Var) {
        this.OooOO0O = a60Var;
    }

    public void OooOO0O(Object obj) {
        this.OooO0OO = obj.toString();
    }
}
