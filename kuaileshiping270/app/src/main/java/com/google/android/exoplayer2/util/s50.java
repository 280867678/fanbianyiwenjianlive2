package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.extractor.p029ts.PsExtractor;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.material.badge.BadgeDrawable;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okio.Buffer;

/* loaded from: classes5.dex */
public final class s50 {
    public static final char[] OooOO0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String OooO;
    public final String OooO00o;
    public final String OooO0O0;
    public final String OooO0OO;
    public final String OooO0Oo;
    public final List<String> OooO0o;
    public final int OooO0o0;
    @Nullable
    public final List<String> OooO0oO;
    @Nullable
    public final String OooO0oo;

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        @Nullable
        public String OooO00o;
        @Nullable
        public String OooO0Oo;
        public final List<String> OooO0o;
        @Nullable
        public List<String> OooO0oO;
        @Nullable
        public String OooO0oo;
        public String OooO0O0 = "";
        public String OooO0OO = "";
        public int OooO0o0 = -1;

        public OooO00o() {
            ArrayList arrayList = new ArrayList();
            this.OooO0o = arrayList;
            arrayList.add("");
        }

        @Nullable
        public static String OooO0Oo(String str, int i, int i2) {
            return j60.OooO0OO(s50.OooOo00(str, i, i2, false));
        }

        public static int OooOO0O(String str, int i, int i2) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(s50.OooO00o(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        public static int OooOOOO(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt == ':') {
                    return i;
                }
                if (charAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        public static int OooOo0(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public static int OooOo00(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char charAt = str.charAt(i);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char charAt2 = str.charAt(i);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (!(charAt2 == '+' || charAt2 == '-' || charAt2 == '.')) {
                                    if (charAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public final boolean OooO(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public OooO00o OooO00o(String str, @Nullable String str2) {
            if (str != null) {
                if (this.OooO0oO == null) {
                    this.OooO0oO = new ArrayList();
                }
                this.OooO0oO.add(s50.OooO0O0(str, " \"'<>#&=", true, false, true, true));
                this.OooO0oO.add(str2 != null ? s50.OooO0O0(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public OooO00o OooO0O0(String str, @Nullable String str2) {
            if (str != null) {
                if (this.OooO0oO == null) {
                    this.OooO0oO = new ArrayList();
                }
                this.OooO0oO.add(s50.OooO0O0(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
                this.OooO0oO.add(str2 != null ? s50.OooO0O0(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("name == null");
        }

        public s50 OooO0OO() {
            if (this.OooO00o == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.OooO0Oo != null) {
                return new s50(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        public OooO00o OooO0o(@Nullable String str) {
            this.OooO0oO = str != null ? s50.OooOoOO(s50.OooO0O0(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public int OooO0o0() {
            int i = this.OooO0o0;
            return i != -1 ? i : s50.OooO0o0(this.OooO00o);
        }

        public OooO00o OooO0oO(String str) {
            if (str != null) {
                String OooO0Oo = OooO0Oo(str, 0, str.length());
                if (OooO0Oo != null) {
                    this.OooO0Oo = OooO0Oo;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            throw new NullPointerException("host == null");
        }

        public final boolean OooO0oo(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        public OooO00o OooOO0(@Nullable s50 s50Var, String str) {
            int OooOo00;
            int OooOOO;
            int i;
            int Oooo000 = j60.Oooo000(str, 0, str.length());
            int Oooo00O = j60.Oooo00O(str, Oooo000, str.length());
            if (OooOo00(str, Oooo000, Oooo00O) != -1) {
                if (str.regionMatches(true, Oooo000, "https:", 0, 6)) {
                    this.OooO00o = "https";
                    Oooo000 += 6;
                } else if (str.regionMatches(true, Oooo000, "http:", 0, 5)) {
                    this.OooO00o = "http";
                    Oooo000 += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, OooOo00) + "'");
                }
            } else if (s50Var != null) {
                this.OooO00o = s50Var.OooO00o;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int OooOo0 = OooOo0(str, Oooo000, Oooo00O);
            char c = '?';
            char c2 = '#';
            if (OooOo0 >= 2 || s50Var == null || !s50Var.OooO00o.equals(this.OooO00o)) {
                int i2 = Oooo000 + OooOo0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    OooOOO = j60.OooOOO(str, i2, Oooo00O, "@/\\?#");
                    char charAt = OooOOO != Oooo00O ? str.charAt(OooOOO) : (char) 65535;
                    if (charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\' || charAt == c) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int OooOOO0 = j60.OooOOO0(str, i2, OooOOO, ':');
                            i = OooOOO;
                            String OooO00o = s50.OooO00o(str, i2, OooOOO0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                OooO00o = this.OooO0O0 + "%40" + OooO00o;
                            }
                            this.OooO0O0 = OooO00o;
                            if (OooOOO0 != i) {
                                this.OooO0OO = s50.OooO00o(str, OooOOO0 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = OooOOO;
                            this.OooO0OO += "%40" + s50.OooO00o(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                    }
                    c = '?';
                    c2 = '#';
                }
                int OooOOOO = OooOOOO(str, i2, OooOOO);
                int i3 = OooOOOO + 1;
                if (i3 < OooOOO) {
                    this.OooO0Oo = OooO0Oo(str, i2, OooOOOO);
                    int OooOO0O = OooOO0O(str, i3, OooOOO);
                    this.OooO0o0 = OooOO0O;
                    if (OooOO0O == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i3, OooOOO) + '\"');
                    }
                } else {
                    this.OooO0Oo = OooO0Oo(str, i2, OooOOOO);
                    this.OooO0o0 = s50.OooO0o0(this.OooO00o);
                }
                if (this.OooO0Oo != null) {
                    Oooo000 = OooOOO;
                } else {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i2, OooOOOO) + '\"');
                }
            } else {
                this.OooO0O0 = s50Var.OooOO0O();
                this.OooO0OO = s50Var.OooO0oO();
                this.OooO0Oo = s50Var.OooO0Oo;
                this.OooO0o0 = s50Var.OooO0o0;
                this.OooO0o.clear();
                this.OooO0o.addAll(s50Var.OooO());
                if (Oooo000 == Oooo00O || str.charAt(Oooo000) == '#') {
                    OooO0o(s50Var.OooOO0());
                }
            }
            int OooOOO2 = j60.OooOOO(str, Oooo000, Oooo00O, "?#");
            OooOOo(str, Oooo000, OooOOO2);
            if (OooOOO2 < Oooo00O && str.charAt(OooOOO2) == '?') {
                int OooOOO02 = j60.OooOOO0(str, OooOOO2, Oooo00O, '#');
                this.OooO0oO = s50.OooOoOO(s50.OooO00o(str, OooOOO2 + 1, OooOOO02, " \"'<>#", true, false, true, true, null));
                OooOOO2 = OooOOO02;
            }
            if (OooOOO2 < Oooo00O && str.charAt(OooOOO2) == '#') {
                this.OooO0oo = s50.OooO00o(str, 1 + OooOOO2, Oooo00O, "", true, false, false, false, null);
            }
            return this;
        }

        public OooO00o OooOO0o(String str) {
            if (str != null) {
                this.OooO0OO = s50.OooO0O0(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("password == null");
        }

        public OooO00o OooOOO(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i);
            }
            this.OooO0o0 = i;
            return this;
        }

        public final void OooOOO0() {
            List<String> list = this.OooO0o;
            if (!list.remove(list.size() - 1).isEmpty() || this.OooO0o.isEmpty()) {
                this.OooO0o.add("");
                return;
            }
            List<String> list2 = this.OooO0o;
            list2.set(list2.size() - 1, "");
        }

        public final void OooOOOo(String str, int i, int i2, boolean z, boolean z2) {
            String OooO00o = s50.OooO00o(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (!OooO0oo(OooO00o)) {
                if (OooO(OooO00o)) {
                    OooOOO0();
                    return;
                }
                List<String> list = this.OooO0o;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = this.OooO0o;
                    list2.set(list2.size() - 1, OooO00o);
                } else {
                    this.OooO0o.add(OooO00o);
                }
                if (z) {
                    this.OooO0o.add("");
                }
            }
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0041 -> B:10:0x0029). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void OooOOo(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L3
                return
            L3:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L1e
                r1 = 92
                if (r0 != r1) goto L13
                goto L1e
            L13:
                java.util.List<java.lang.String> r0 = r10.OooO0o
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L29
            L1e:
                java.util.List<java.lang.String> r0 = r10.OooO0o
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.OooO0o
                r0.add(r2)
                goto L41
            L29:
                r6 = r12
                if (r6 >= r13) goto L44
                java.lang.String r12 = "/\\"
                int r12 = com.google.android.exoplayer2.util.j60.OooOOO(r11, r6, r13, r12)
                if (r12 >= r13) goto L36
                r0 = 1
                goto L37
            L36:
                r0 = 0
            L37:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.OooOOOo(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L29
            L41:
                int r12 = r12 + 1
                goto L29
            L44:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.s50.OooO00o.OooOOo(java.lang.String, int, int):void");
        }

        public OooO00o OooOOo0() {
            int size = this.OooO0o.size();
            for (int i = 0; i < size; i++) {
                this.OooO0o.set(i, s50.OooO0O0(this.OooO0o.get(i), "[]", true, true, false, true));
            }
            List<String> list = this.OooO0oO;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.OooO0oO.get(i2);
                    if (str != null) {
                        this.OooO0oO.set(i2, s50.OooO0O0(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.OooO0oo;
            if (str2 != null) {
                this.OooO0oo = s50.OooO0O0(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public OooO00o OooOOoo(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.OooO00o = "http";
                } else if (str.equalsIgnoreCase("https")) {
                    this.OooO00o = "https";
                } else {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        public OooO00o OooOo0O(String str) {
            if (str != null) {
                this.OooO0O0 = s50.OooO0O0(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("username == null");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.OooO00o;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.OooO0O0.isEmpty() || !this.OooO0OO.isEmpty()) {
                sb.append(this.OooO0O0);
                if (!this.OooO0OO.isEmpty()) {
                    sb.append(':');
                    sb.append(this.OooO0OO);
                }
                sb.append('@');
            }
            String str2 = this.OooO0Oo;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.OooO0Oo);
                    sb.append(']');
                } else {
                    sb.append(this.OooO0Oo);
                }
            }
            if (!(this.OooO0o0 == -1 && this.OooO00o == null)) {
                int OooO0o0 = OooO0o0();
                String str3 = this.OooO00o;
                if (str3 == null || OooO0o0 != s50.OooO0o0(str3)) {
                    sb.append(':');
                    sb.append(OooO0o0);
                }
            }
            s50.OooOOoo(sb, this.OooO0o);
            if (this.OooO0oO != null) {
                sb.append('?');
                s50.OooOOOO(sb, this.OooO0oO);
            }
            if (this.OooO0oo != null) {
                sb.append('#');
                sb.append(this.OooO0oo);
            }
            return sb.toString();
        }
    }

    public s50(OooO00o oooO00o) {
        this.OooO00o = oooO00o.OooO00o;
        this.OooO0O0 = OooOo0(oooO00o.OooO0O0, false);
        this.OooO0OO = OooOo0(oooO00o.OooO0OO, false);
        this.OooO0Oo = oooO00o.OooO0Oo;
        this.OooO0o0 = oooO00o.OooO0o0();
        this.OooO0o = OooOo0O(oooO00o.OooO0o, false);
        List<String> list = oooO00o.OooO0oO;
        String str = null;
        this.OooO0oO = list != null ? OooOo0O(list, true) : null;
        String str2 = oooO00o.OooO0oo;
        this.OooO0oo = str2 != null ? OooOo0(str2, false) : str;
        this.OooO = oooO00o.toString();
    }

    public static String OooO00o(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || OooOo(str, i3, i2)))) && (codePointAt != 43 || !z3))) {
                    i3 += Character.charCount(codePointAt);
                }
            }
            Buffer buffer = new Buffer();
            buffer.writeUtf8(str, i, i3);
            OooO0Oo(buffer, str, i3, i2, str2, z, z2, z3, z4, charset);
            return buffer.readUtf8();
        }
        return str.substring(i, i2);
    }

    public static String OooO0O0(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return OooO00o(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    public static String OooO0OO(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        return OooO00o(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    public static void OooO0Oo(Buffer buffer, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        Buffer buffer2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt == 43 && z3) {
                    buffer.writeUtf8(z ? BadgeDrawable.DEFAULT_EXCEED_MAX_BADGE_NUMBER_SUFFIX : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !OooOo(str, i, i2)))))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                        buffer2.writeUtf8CodePoint(codePointAt);
                    } else {
                        buffer2.writeString(str, i, Character.charCount(codePointAt) + i, charset);
                    }
                    while (!buffer2.exhausted()) {
                        int readByte = buffer2.readByte() & 255;
                        buffer.writeByte(37);
                        buffer.writeByte((int) OooOO0[(readByte >> 4) & 15]);
                        buffer.writeByte((int) OooOO0[readByte & 15]);
                    }
                } else {
                    buffer.writeUtf8CodePoint(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static int OooO0o0(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return PsExtractor.SYSTEM_HEADER_START_CODE;
        }
        return -1;
    }

    public static s50 OooOO0o(String str) {
        OooO00o oooO00o = new OooO00o();
        oooO00o.OooOO0(null, str);
        return oooO00o.OooO0OO();
    }

    public static void OooOOOO(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(WebvttCueParser.CHAR_AMPERSAND);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static void OooOOoo(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append(WebvttCueParser.CHAR_SLASH);
            sb.append(list.get(i));
        }
    }

    public static boolean OooOo(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && j60.OooOO0(str.charAt(i + 1)) != -1 && j60.OooOO0(str.charAt(i3)) != -1;
    }

    public static String OooOo0(String str, boolean z) {
        return OooOo00(str, 0, str.length(), z);
    }

    public static String OooOo00(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i, i3);
                OooOo0o(buffer, str, i3, i2, z);
                return buffer.readUtf8();
            }
        }
        return str.substring(i, i2);
    }

    public static void OooOo0o(Buffer buffer, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt != 37 || (i3 = i + 2) >= i2) {
                if (codePointAt == 43 && z) {
                    buffer.writeByte(32);
                    i += Character.charCount(codePointAt);
                }
                buffer.writeUtf8CodePoint(codePointAt);
                i += Character.charCount(codePointAt);
            } else {
                int OooOO02 = j60.OooOO0(str.charAt(i + 1));
                int OooOO03 = j60.OooOO0(str.charAt(i3));
                if (!(OooOO02 == -1 || OooOO03 == -1)) {
                    buffer.writeByte((OooOO02 << 4) + OooOO03);
                    i = i3;
                    i += Character.charCount(codePointAt);
                }
                buffer.writeUtf8CodePoint(codePointAt);
                i += Character.charCount(codePointAt);
            }
        }
    }

    public static List<String> OooOoOO(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i, indexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            }
            i = indexOf + 1;
        }
        return arrayList;
    }

    public List<String> OooO() {
        int indexOf = this.OooO.indexOf(47, this.OooO00o.length() + 3);
        String str = this.OooO;
        int OooOOO = j60.OooOOO(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < OooOOO) {
            int i = indexOf + 1;
            int OooOOO0 = j60.OooOOO0(this.OooO, i, OooOOO, WebvttCueParser.CHAR_SLASH);
            arrayList.add(this.OooO.substring(i, OooOOO0));
            indexOf = OooOOO0;
        }
        return arrayList;
    }

    @Nullable
    public String OooO0o() {
        if (this.OooO0oo == null) {
            return null;
        }
        return this.OooO.substring(this.OooO.indexOf(35) + 1);
    }

    public String OooO0oO() {
        if (this.OooO0OO.isEmpty()) {
            return "";
        }
        int indexOf = this.OooO.indexOf(64);
        return this.OooO.substring(this.OooO.indexOf(58, this.OooO00o.length() + 3) + 1, indexOf);
    }

    public String OooO0oo() {
        int indexOf = this.OooO.indexOf(47, this.OooO00o.length() + 3);
        String str = this.OooO;
        return this.OooO.substring(indexOf, j60.OooOOO(str, indexOf, str.length(), "?#"));
    }

    @Nullable
    public String OooOO0() {
        if (this.OooO0oO == null) {
            return null;
        }
        int indexOf = this.OooO.indexOf(63) + 1;
        String str = this.OooO;
        return this.OooO.substring(indexOf, j60.OooOOO0(str, indexOf, str.length(), '#'));
    }

    public String OooOO0O() {
        if (this.OooO0O0.isEmpty()) {
            return "";
        }
        int length = this.OooO00o.length() + 3;
        String str = this.OooO;
        return this.OooO.substring(length, j60.OooOOO(str, length, str.length(), ":@"));
    }

    public boolean OooOOO() {
        return this.OooO00o.equals("https");
    }

    public String OooOOO0() {
        return this.OooO0Oo;
    }

    public OooO00o OooOOOo() {
        OooO00o oooO00o = new OooO00o();
        oooO00o.OooO00o = this.OooO00o;
        oooO00o.OooO0O0 = OooOO0O();
        oooO00o.OooO0OO = OooO0oO();
        oooO00o.OooO0Oo = this.OooO0Oo;
        oooO00o.OooO0o0 = this.OooO0o0 != OooO0o0(this.OooO00o) ? this.OooO0o0 : -1;
        oooO00o.OooO0o.clear();
        oooO00o.OooO0o.addAll(OooO());
        oooO00o.OooO0o(OooOO0());
        oooO00o.OooO0oo = OooO0o();
        return oooO00o;
    }

    public List<String> OooOOo() {
        return this.OooO0o;
    }

    @Nullable
    public OooO00o OooOOo0(String str) {
        try {
            OooO00o oooO00o = new OooO00o();
            oooO00o.OooOO0(this, str);
            return oooO00o;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final List<String> OooOo0O(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? OooOo0(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Nullable
    public String OooOoO() {
        if (this.OooO0oO == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        OooOOOO(sb, this.OooO0oO);
        return sb.toString();
    }

    public int OooOoO0() {
        return this.OooO0o0;
    }

    @Nullable
    public s50 OooOoo(String str) {
        OooO00o OooOOo0 = OooOOo0(str);
        if (OooOOo0 != null) {
            return OooOOo0.OooO0OO();
        }
        return null;
    }

    public String OooOoo0() {
        OooO00o OooOOo0 = OooOOo0("/...");
        OooOOo0.OooOo0O("");
        OooOOo0.OooOO0o("");
        return OooOOo0.OooO0OO().toString();
    }

    public String OooOooO() {
        return this.OooO00o;
    }

    public URI OooOooo() {
        OooO00o OooOOOo = OooOOOo();
        OooOOOo.OooOOo0();
        String oooO00o = OooOOOo.toString();
        try {
            return new URI(oooO00o);
        } catch (URISyntaxException e) {
            try {
                return URI.create(oooO00o.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof s50) && ((s50) obj).OooO.equals(this.OooO);
    }

    public int hashCode() {
        return this.OooO.hashCode();
    }

    public String toString() {
        return this.OooO;
    }
}
