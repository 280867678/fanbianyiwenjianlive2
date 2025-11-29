package tencent.p456nt;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import tencent.p332jt.C2793i0;
import tencent.p332jt.C2805v;
import tencent.p704vt.ByteString;

/* renamed from: tencent.nt.e */
/* loaded from: classes.dex */
public final class HttpHeaders {

    /* renamed from: a */
    public static final /* synthetic */ int f15034a = 0;

    static {
        ByteString.m2106i("\"\\");
        ByteString.m2106i("\t ,=");
    }

    /* renamed from: a */
    public static long m6694a(C2793i0 i0Var) {
        String c = i0Var.f12176f.m7605c("Content-Length");
        if (c != null) {
            try {
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }
        return Long.parseLong(c);
    }

    /* renamed from: b */
    public static boolean m6693b(C2793i0 i0Var) {
        if (i0Var.f12171a.f12099b.equals("HEAD")) {
            return false;
        }
        int i = i0Var.f12173c;
        if (((i >= 100 && i < 200) || i == 204 || i == 304) && m6694a(i0Var) == -1) {
            String c = i0Var.f12176f.m7605c("Transfer-Encoding");
            if (c == null) {
                c = null;
            }
            if (!"chunked".equalsIgnoreCase(c)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static int m6692c(String str, int i) {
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

    /* JADX WARN: Code restructure failed: missing block: B:165:0x02ae, code lost:
        if (r0 != null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b4, code lost:
        if (r21 <= 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0166, code lost:
        if (tencent.p332jt.Cookie.m7620b(r0, r6) == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0198, code lost:
        if (r11 != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a7, code lost:
        if (r11 == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a9, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02fe A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m6691d(tencent.p332jt.CookieJar r34, tencent.p332jt.HttpUrl r35, tencent.p332jt.C2805v r36) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p456nt.HttpHeaders.m6691d(tencent.jt.p, tencent.jt.w, tencent.jt.v):void");
    }

    /* renamed from: e */
    public static int m6690e(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    /* renamed from: f */
    public static Set<String> m6689f(C2805v vVar) {
        Set<String> emptySet = Collections.emptySet();
        int g = vVar.m7601g();
        for (int i = 0; i < g; i++) {
            if ("Vary".equalsIgnoreCase(vVar.m7604d(i))) {
                String h = vVar.m7600h(i);
                if (emptySet.isEmpty()) {
                    emptySet = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : h.split(",")) {
                    emptySet.add(str.trim());
                }
            }
        }
        return emptySet;
    }
}
