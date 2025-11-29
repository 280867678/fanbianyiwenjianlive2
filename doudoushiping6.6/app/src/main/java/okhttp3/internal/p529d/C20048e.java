package okhttp3.internal.p529d;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.AbstractC20141n;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20005h;
import okhttp3.C20139m;
import okhttp3.C20154u;
import okhttp3.C20156v;
import okhttp3.internal.C20026c;
import okio.ByteString;
import okio.C20173c;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* renamed from: okhttp3.internal.d.e */
/* loaded from: classes3.dex */
public final class C20048e {

    /* renamed from: a */
    private static final ByteString f61773a = ByteString.encodeUtf8("\"\\");

    /* renamed from: b */
    private static final ByteString f61774b = ByteString.encodeUtf8("\t ,=");

    private C20048e() {
    }

    /* renamed from: a */
    public static long m8230a(C19977ad adVar) {
        return m8227a(adVar.m8532g());
    }

    /* renamed from: a */
    public static long m8227a(C20154u uVar) {
        return m8234a(uVar.m7748a("Content-Length"));
    }

    /* renamed from: a */
    private static long m8234a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: a */
    public static boolean m8229a(C19977ad adVar, C20154u uVar, C19971ab abVar) {
        for (String str : m8214e(adVar)) {
            if (!C20026c.m8334a(uVar.m7739c(str), abVar.m8568b(str))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m8221b(C19977ad adVar) {
        return m8220b(adVar.m8532g());
    }

    /* renamed from: b */
    public static boolean m8220b(C20154u uVar) {
        return m8217c(uVar).contains("*");
    }

    /* renamed from: e */
    private static Set<String> m8214e(C19977ad adVar) {
        return m8217c(adVar.m8532g());
    }

    /* renamed from: c */
    public static Set<String> m8217c(C20154u uVar) {
        Set<String> emptySet = Collections.emptySet();
        int a = uVar.m7750a();
        Set<String> set = emptySet;
        for (int i = 0; i < a; i++) {
            if (C20552k.f63508ad.equalsIgnoreCase(uVar.m7749a(i))) {
                String b = uVar.m7742b(i);
                if (set.isEmpty()) {
                    set = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : b.split(C16737c.f52602r)) {
                    set.add(str.trim());
                }
            }
        }
        return set;
    }

    /* renamed from: c */
    public static C20154u m8218c(C19977ad adVar) {
        return m8225a(adVar.m8528k().m8542a().m8567c(), adVar.m8532g());
    }

    /* renamed from: a */
    public static C20154u m8225a(C20154u uVar, C20154u uVar2) {
        Set<String> c = m8217c(uVar2);
        if (c.isEmpty()) {
            return new C20154u.C20155a().m7735a();
        }
        C20154u.C20155a aVar = new C20154u.C20155a();
        int a = uVar.m7750a();
        for (int i = 0; i < a; i++) {
            String a2 = uVar.m7749a(i);
            if (c.contains(a2)) {
                aVar.m7733a(a2, uVar.m7742b(i));
            }
        }
        return aVar.m7735a();
    }

    /* renamed from: a */
    public static List<C20005h> m8226a(C20154u uVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uVar.m7750a(); i++) {
            if (str.equalsIgnoreCase(uVar.m7749a(i))) {
                m8231a(arrayList, new C20173c().mo7384b(uVar.m7742b(i)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0080, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0080, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m8231a(java.util.List<okhttp3.C20005h> r8, okio.C20173c r9) {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Le
            m8224a(r9)
            java.lang.String r1 = m8216c(r9)
            if (r1 != 0) goto Le
            return
        Le:
            boolean r2 = m8224a(r9)
            java.lang.String r3 = m8216c(r9)
            if (r3 != 0) goto L2c
            boolean r9 = r9.mo7343f()
            if (r9 != 0) goto L1f
            return
        L1f:
            okhttp3.h r9 = new okhttp3.h
            java.util.Map r0 = java.util.Collections.emptyMap()
            r9.<init>(r1, r0)
            r8.add(r9)
            return
        L2c:
            r4 = 61
            int r5 = m8223a(r9, r4)
            boolean r6 = m8224a(r9)
            if (r2 != 0) goto L63
            if (r6 != 0) goto L40
            boolean r2 = r9.mo7343f()
            if (r2 == 0) goto L63
        L40:
            okhttp3.h r2 = new okhttp3.h
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            java.lang.String r3 = m8235a(r4, r5)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r6, r3)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L1
        L63:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = m8223a(r9, r4)
            int r5 = r5 + r6
        L6d:
            if (r3 != 0) goto L7e
            java.lang.String r3 = m8216c(r9)
            boolean r5 = m8224a(r9)
            if (r5 == 0) goto L7a
            goto L80
        L7a:
            int r5 = m8223a(r9, r4)
        L7e:
            if (r5 != 0) goto L8b
        L80:
            okhttp3.h r4 = new okhttp3.h
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L2
        L8b:
            r6 = 1
            if (r5 <= r6) goto L8f
            return
        L8f:
            boolean r6 = m8224a(r9)
            if (r6 == 0) goto L96
            return
        L96:
            boolean r6 = r9.mo7343f()
            if (r6 != 0) goto Lab
            r6 = 0
            byte r6 = r9.m7465c(r6)
            r7 = 34
            if (r6 != r7) goto Lab
            java.lang.String r6 = m8219b(r9)
            goto Laf
        Lab:
            java.lang.String r6 = m8216c(r9)
        Laf:
            if (r6 != 0) goto Lb2
            return
        Lb2:
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lbb
            return
        Lbb:
            boolean r3 = m8224a(r9)
            if (r3 != 0) goto Lc8
            boolean r3 = r9.mo7343f()
            if (r3 != 0) goto Lc8
            return
        Lc8:
            r3 = r0
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p529d.C20048e.m8231a(java.util.List, okio.c):void");
    }

    /* renamed from: a */
    private static boolean m8224a(C20173c cVar) {
        boolean z = false;
        while (!cVar.mo7343f()) {
            byte c = cVar.m7465c(0L);
            if (c != 44) {
                if (c != 32 && c != 9) {
                    break;
                }
                cVar.mo7339i();
            } else {
                cVar.mo7339i();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    private static int m8223a(C20173c cVar, byte b) {
        int i = 0;
        while (!cVar.mo7343f() && cVar.m7465c(0L) == b) {
            i++;
            cVar.mo7339i();
        }
        return i;
    }

    /* renamed from: b */
    private static String m8219b(C20173c cVar) {
        if (cVar.mo7339i() == 34) {
            C20173c cVar2 = new C20173c();
            while (true) {
                long c = cVar.mo7346c(f61773a);
                if (c == -1) {
                    return null;
                }
                if (cVar.m7465c(c) == 34) {
                    cVar2.write(cVar, c);
                    cVar.mo7339i();
                    return cVar2.mo7328s();
                } else if (cVar.m7488a() == c + 1) {
                    return null;
                } else {
                    cVar2.write(cVar, c);
                    cVar.mo7339i();
                    cVar2.write(cVar, 1L);
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    private static String m8216c(C20173c cVar) {
        try {
            long c = cVar.mo7346c(f61774b);
            if (c == -1) {
                c = cVar.m7488a();
            }
            if (c != 0) {
                return cVar.mo7344e(c);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    private static String m8235a(char c, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c);
        return new String(cArr);
    }

    /* renamed from: a */
    public static void m8228a(AbstractC20141n nVar, C20156v vVar, C20154u uVar) {
        if (nVar != AbstractC20141n.f62239a) {
            List<C20139m> a = C20139m.m7834a(vVar, uVar);
            if (!a.isEmpty()) {
                nVar.mo7811a(vVar, a);
            }
        }
    }

    /* renamed from: d */
    public static boolean m8215d(C19977ad adVar) {
        if (adVar.m8542a().m8569b().equals("HEAD")) {
            return false;
        }
        int c = adVar.m8536c();
        return (((c >= 100 && c < 200) || c == 204 || c == 304) && m8230a(adVar) == -1 && !C20551j.f63427b.equalsIgnoreCase(adVar.m8537b(C20552k.f63617g))) ? false : true;
    }

    /* renamed from: a */
    public static int m8232a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    /* renamed from: a */
    public static int m8233a(String str, int i) {
        char charAt;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\t')) {
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public static int m8222b(String str, int i) {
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
}
