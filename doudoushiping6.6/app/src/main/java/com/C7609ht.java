package com;

import java.util.regex.Pattern;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* compiled from: ۖۢۖۢۢۢۖۖۢۖۖۖۖۢۢۢۖۖۢۢۢۢۖۖۢۖۢۢۢۖ */
/* renamed from: com.ht */
/* loaded from: classes6.dex */
public final class C7609ht {
    static {
        Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");
    }

    /* renamed from: a */
    public static int m44339a(String str, int i) {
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

    /* renamed from: a */
    public static int m44338a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    /* renamed from: a */
    public static long m44342a(C3966cg cgVar) {
        String a = cgVar.m57188a("Content-Length");
        if (a != null) {
            try {
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }
        return Long.parseLong(a);
    }

    /* renamed from: b */
    public static boolean m44337b(C7952jb jbVar) {
        if (jbVar.f25983a.f15410b.equals("HEAD")) {
            return false;
        }
        int i = jbVar.f25985c;
        if (((i >= 100 && i < 200) || i == 204 || i == 304) && m44341a(jbVar) == -1) {
            String a = jbVar.f25988f.m57188a(C20552k.f63617g);
            if (a == null) {
                a = null;
            }
            if (!C20551j.f63427b.equalsIgnoreCase(a)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static long m44341a(C7952jb jbVar) {
        String a = jbVar.f25988f.m57188a("Content-Length");
        if (a != null) {
            try {
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }
        return Long.parseLong(a);
    }

    /* renamed from: a */
    public static void m44340a(AbstractC11467ru ruVar, C4490dd ddVar, C3966cg cgVar) {
        if (ruVar != AbstractC11467ru.f39219a && !C11378qK.m33712a(ddVar, cgVar).isEmpty() && ((C11468rv) ruVar) == null) {
            throw null;
        }
    }
}
