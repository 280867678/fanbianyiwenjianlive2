package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.g90;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes6.dex */
public class b90 implements Map.Entry<String, String>, Cloneable {
    public static final String[] OooO0oO = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    public String OooO0Oo;
    public c90 OooO0o;
    public String OooO0o0;

    public b90(String str, String str2) {
        this(str, str2, null);
    }

    public static void OooOO0O(String str, String str2, Appendable appendable, g90.OooO00o oooO00o) throws IOException {
        appendable.append(str);
        if (!OooOOO(str, str2, oooO00o)) {
            appendable.append("=\"");
            j90.OooO0o0(appendable, c90.OooOO0o(str2), oooO00o, true, false, false);
            appendable.append('\"');
        }
    }

    public static boolean OooOO0o(String str) {
        return Arrays.binarySearch(OooO0oO, str) >= 0;
    }

    public static boolean OooOOO(String str, String str2, g90.OooO00o oooO00o) {
        return (str2 == null || "".equals(str2) || str2.equalsIgnoreCase(str)) && oooO00o.OooOOO() == g90.OooO00o.EnumC3019OooO00o.html && OooOO0o(str);
    }

    public String OooO() {
        StringBuilder sb = new StringBuilder();
        try {
            OooOO0(sb, new g90("").o0O0O00());
            return sb.toString();
        } catch (IOException e) {
            throw new v80(e);
        }
    }

    /* renamed from: OooO0o */
    public b90 clone() {
        try {
            return (b90) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: OooO0oO */
    public String getKey() {
        return this.OooO0Oo;
    }

    /* renamed from: OooO0oo */
    public String getValue() {
        return this.OooO0o0;
    }

    public void OooOO0(Appendable appendable, g90.OooO00o oooO00o) throws IOException {
        OooOO0O(this.OooO0Oo, this.OooO0o0, appendable, oooO00o);
    }

    /* renamed from: OooOOO0 */
    public String setValue(String str) {
        int OooOo0;
        String OooOOOO = this.OooO0o.OooOOOO(this.OooO0Oo);
        c90 c90Var = this.OooO0o;
        if (!(c90Var == null || (OooOo0 = c90Var.OooOo0(this.OooO0Oo)) == -1)) {
            this.OooO0o.OooO0o[OooOo0] = str;
        }
        this.OooO0o0 = str;
        return OooOOOO;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b90 b90Var = (b90) obj;
        String str = this.OooO0Oo;
        if (str == null ? b90Var.OooO0Oo != null : !str.equals(b90Var.OooO0Oo)) {
            return false;
        }
        String str2 = this.OooO0o0;
        String str3 = b90Var.OooO0o0;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String str = this.OooO0Oo;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.OooO0o0;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return OooO();
    }

    public b90(String str, String str2, c90 c90Var) {
        z80.OooOO0(str);
        this.OooO0Oo = str.trim();
        z80.OooO0oo(str);
        this.OooO0o0 = str2;
        this.OooO0o = c90Var;
    }
}
