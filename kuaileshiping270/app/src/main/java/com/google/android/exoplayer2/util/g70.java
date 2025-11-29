package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.r50;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import okio.ByteString;

/* loaded from: classes6.dex */
public final class g70 {
    static {
        ByteString.encodeUtf8("\"\\");
        ByteString.encodeUtf8("\t ,=");
    }

    public static int OooO(String str, int i) {
        char charAt;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\t')) {
            i++;
        }
        return i;
    }

    public static long OooO00o(r50 r50Var) {
        return OooOO0(r50Var.OooO0OO("Content-Length"));
    }

    public static long OooO0O0(b60 b60Var) {
        return OooO00o(b60Var.OooOO0());
    }

    public static boolean OooO0OO(b60 b60Var) {
        if (b60Var.OooOOo().OooO0oO().equals("HEAD")) {
            return false;
        }
        int OooO0OO = b60Var.OooO0OO();
        return (((OooO0OO >= 100 && OooO0OO < 200) || OooO0OO == 204 || OooO0OO == 304) && OooO0O0(b60Var) == -1 && !"chunked".equalsIgnoreCase(b60Var.OooO0o0("Transfer-Encoding"))) ? false : true;
    }

    public static boolean OooO0Oo(r50 r50Var) {
        return OooOO0O(r50Var).contains("*");
    }

    public static int OooO0o(String str, int i) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static boolean OooO0o0(b60 b60Var) {
        return OooO0Oo(b60Var.OooOO0());
    }

    public static void OooO0oO(k50 k50Var, s50 s50Var, r50 r50Var) {
        if (k50Var != k50.OooO00o) {
            List<j50> OooO0o = j50.OooO0o(s50Var, r50Var);
            if (!OooO0o.isEmpty()) {
                k50Var.OooO00o(s50Var, OooO0o);
            }
        }
    }

    public static int OooO0oo(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static long OooOO0(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Set<String> OooOO0O(r50 r50Var) {
        Set<String> emptySet = Collections.emptySet();
        int OooO0oo = r50Var.OooO0oo();
        for (int i = 0; i < OooO0oo; i++) {
            if ("Vary".equalsIgnoreCase(r50Var.OooO0o0(i))) {
                String OooO = r50Var.OooO(i);
                if (emptySet.isEmpty()) {
                    emptySet = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : OooO.split(",")) {
                    emptySet.add(str.trim());
                }
            }
        }
        return emptySet;
    }

    public static Set<String> OooOO0o(b60 b60Var) {
        return OooOO0O(b60Var.OooOO0());
    }

    public static r50 OooOOO(b60 b60Var) {
        return OooOOO0(b60Var.OooOOO0().OooOOo().OooO0o0(), b60Var.OooOO0());
    }

    public static r50 OooOOO0(r50 r50Var, r50 r50Var2) {
        Set<String> OooOO0O = OooOO0O(r50Var2);
        if (OooOO0O.isEmpty()) {
            return j60.OooO0OO;
        }
        r50.OooO00o oooO00o = new r50.OooO00o();
        int OooO0oo = r50Var.OooO0oo();
        for (int i = 0; i < OooO0oo; i++) {
            String OooO0o0 = r50Var.OooO0o0(i);
            if (OooOO0O.contains(OooO0o0)) {
                oooO00o.OooO00o(OooO0o0, r50Var.OooO(i));
            }
        }
        return oooO00o.OooO0Oo();
    }

    public static boolean OooOOOO(b60 b60Var, r50 r50Var, z50 z50Var) {
        for (String str : OooOO0o(b60Var)) {
            if (!Objects.equals(r50Var.OooOO0(str), z50Var.OooO0Oo(str))) {
                return false;
            }
        }
        return true;
    }
}
