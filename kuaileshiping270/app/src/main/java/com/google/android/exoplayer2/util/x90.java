package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public class x90 {
    public String OooO00o;
    public int OooO0O0 = 0;

    public x90(String str) {
        z80.OooOO0(str);
        this.OooO00o = str;
    }

    public static String OooOOoo(String str) {
        StringBuilder OooOOO0 = y80.OooOOO0();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        char c = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 != '\\') {
                OooOOO0.append(c2);
            } else if (c != 0 && c == '\\') {
                OooOOO0.append(c2);
            }
            i++;
            c = c2;
        }
        return OooOOO0.toString();
    }

    public boolean OooO() {
        boolean z = false;
        while (OooOOOO()) {
            this.OooO0O0++;
            z = true;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0068 A[EDGE_INSN: B:38:0x0068->B:30:0x0068 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String OooO00o(char r9, char r10) {
        /*
            r8 = this;
            r0 = 0
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = -1
            r5 = -1
        L6:
            boolean r6 = r8.OooOO0()
            if (r6 == 0) goto Ld
            goto L68
        Ld:
            char r6 = r8.OooO0OO()
            java.lang.Character r6 = java.lang.Character.valueOf(r6)
            if (r0 == 0) goto L1b
            r7 = 92
            if (r0 == r7) goto L5b
        L1b:
            r7 = 39
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L33
            r7 = 34
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L3b
        L33:
            char r7 = r6.charValue()
            if (r7 == r9) goto L3b
            r2 = r2 ^ 1
        L3b:
            if (r2 == 0) goto L3e
            goto L66
        L3e:
            java.lang.Character r7 = java.lang.Character.valueOf(r9)
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L4f
            int r3 = r3 + 1
            if (r4 != r1) goto L5b
            int r4 = r8.OooO0O0
            goto L5b
        L4f:
            java.lang.Character r7 = java.lang.Character.valueOf(r10)
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L5b
            int r3 = r3 + (-1)
        L5b:
            if (r3 <= 0) goto L62
            if (r0 == 0) goto L62
            int r0 = r8.OooO0O0
            r5 = r0
        L62:
            char r0 = r6.charValue()
        L66:
            if (r3 > 0) goto L6
        L68:
            if (r5 < 0) goto L71
            java.lang.String r9 = r8.OooO00o
            java.lang.String r9 = r9.substring(r4, r5)
            goto L73
        L71:
            java.lang.String r9 = ""
        L73:
            if (r3 > 0) goto L76
            return r9
        L76:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r0 = "Did not find balanced marker at '"
            r10.append(r0)
            r10.append(r9)
            java.lang.String r9 = "'"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.google.android.exoplayer2.util.z80.OooO00o(r9)
            r9 = 0
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.x90.OooO00o(char, char):java.lang.String");
    }

    public String OooO0O0(String str) {
        String OooO0oO = OooO0oO(str);
        OooOO0O(str);
        return OooO0oO;
    }

    public char OooO0OO() {
        String str = this.OooO00o;
        int i = this.OooO0O0;
        this.OooO0O0 = i + 1;
        return str.charAt(i);
    }

    public void OooO0Oo(String str) {
        if (OooOO0o(str)) {
            int length = str.length();
            if (length <= OooOOo()) {
                this.OooO0O0 += length;
                return;
            }
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        throw new IllegalStateException("Queue did not match expected sequence");
    }

    public String OooO0o() {
        int i = this.OooO0O0;
        while (!OooOO0() && (OooOOOo() || OooOOO("*|", "|", "_", "-"))) {
            this.OooO0O0++;
        }
        return this.OooO00o.substring(i, this.OooO0O0);
    }

    public String OooO0o0() {
        int i = this.OooO0O0;
        while (!OooOO0() && (OooOOOo() || OooOOO0('-', '_'))) {
            this.OooO0O0++;
        }
        return this.OooO00o.substring(i, this.OooO0O0);
    }

    public String OooO0oO(String str) {
        int indexOf = this.OooO00o.indexOf(str, this.OooO0O0);
        if (indexOf == -1) {
            return OooOOo0();
        }
        String substring = this.OooO00o.substring(this.OooO0O0, indexOf);
        this.OooO0O0 += substring.length();
        return substring;
    }

    public String OooO0oo(String... strArr) {
        int i = this.OooO0O0;
        while (!OooOO0() && !OooOOO(strArr)) {
            this.OooO0O0++;
        }
        return this.OooO00o.substring(i, this.OooO0O0);
    }

    public boolean OooOO0() {
        return OooOOo() == 0;
    }

    public boolean OooOO0O(String str) {
        if (!OooOO0o(str)) {
            return false;
        }
        this.OooO0O0 += str.length();
        return true;
    }

    public boolean OooOO0o(String str) {
        return this.OooO00o.regionMatches(true, this.OooO0O0, str, 0, str.length());
    }

    public boolean OooOOO(String... strArr) {
        for (String str : strArr) {
            if (OooOO0o(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean OooOOO0(char... cArr) {
        if (OooOO0()) {
            return false;
        }
        for (char c : cArr) {
            if (this.OooO00o.charAt(this.OooO0O0) == c) {
                return true;
            }
        }
        return false;
    }

    public boolean OooOOOO() {
        return !OooOO0() && y80.OooO0oO(this.OooO00o.charAt(this.OooO0O0));
    }

    public boolean OooOOOo() {
        return !OooOO0() && Character.isLetterOrDigit(this.OooO00o.charAt(this.OooO0O0));
    }

    public final int OooOOo() {
        return this.OooO00o.length() - this.OooO0O0;
    }

    public String OooOOo0() {
        String str = this.OooO00o;
        String substring = str.substring(this.OooO0O0, str.length());
        this.OooO0O0 = this.OooO00o.length();
        return substring;
    }

    public String toString() {
        return this.OooO00o.substring(this.OooO0O0);
    }
}
