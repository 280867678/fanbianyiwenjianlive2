package g.k0.i;

import f.d.h.a;
import g.c0;
import g.e0;
import g.h;
import g.m;
import g.n;
import g.u;
import g.v;
import h.c;
import h.f;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* compiled from: HttpHeaders.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final f f12012a = f.d("\"\\");

    /* renamed from: b  reason: collision with root package name */
    private static final f f12013b = f.d("\t ,=");

    private e() {
    }

    public static long a(e0 e0Var) {
        return a(e0Var.F());
    }

    public static boolean b(u uVar) {
        return c(uVar).contains(i.c.f.ANY_MARKER);
    }

    public static boolean c(e0 e0Var) {
        return b(e0Var.F());
    }

    private static Set<String> d(e0 e0Var) {
        return c(e0Var.F());
    }

    public static u e(e0 e0Var) {
        return a(e0Var.J().O().c(), e0Var.F());
    }

    public static long a(u uVar) {
        return a(uVar.a(a.b.CONTENT_LENGTH));
    }

    private static String b(c cVar) {
        try {
            long c2 = cVar.c(f12013b);
            if (c2 == -1) {
                c2 = cVar.A();
            }
            if (c2 != 0) {
                return cVar.d(c2);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public static Set<String> c(u uVar) {
        Set<String> emptySet = Collections.emptySet();
        int d2 = uVar.d();
        Set<String> set = emptySet;
        for (int i2 = 0; i2 < d2; i2++) {
            if ("Vary".equalsIgnoreCase(uVar.a(i2))) {
                String b2 = uVar.b(i2);
                if (set.isEmpty()) {
                    set = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : b2.split(",")) {
                    set.add(str.trim());
                }
            }
        }
        return set;
    }

    private static long a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static boolean a(e0 e0Var, u uVar, c0 c0Var) {
        for (String str : d(e0Var)) {
            if (!g.k0.c.a(uVar.c(str), c0Var.b(str))) {
                return false;
            }
        }
        return true;
    }

    public static u a(u uVar, u uVar2) {
        Set<String> c2 = c(uVar2);
        if (c2.isEmpty()) {
            return new u.a().a();
        }
        u.a aVar = new u.a();
        int d2 = uVar.d();
        for (int i2 = 0; i2 < d2; i2++) {
            String a2 = uVar.a(i2);
            if (c2.contains(a2)) {
                aVar.a(a2, uVar.b(i2));
            }
        }
        return aVar.a();
    }

    public static boolean b(e0 e0Var) {
        if (e0Var.O().e().equals("HEAD")) {
            return false;
        }
        int D = e0Var.D();
        return (((D >= 100 && D < 200) || D == 204 || D == 304) && a(e0Var) == -1 && !"chunked".equalsIgnoreCase(e0Var.e("Transfer-Encoding"))) ? false : true;
    }

    public static int b(String str, int i2) {
        char charAt;
        while (i2 < str.length() && ((charAt = str.charAt(i2)) == ' ' || charAt == '\t')) {
            i2++;
        }
        return i2;
    }

    private static boolean c(c cVar) {
        boolean z = false;
        while (!cVar.f()) {
            byte j2 = cVar.j(0L);
            if (j2 != 44) {
                if (j2 != 32 && j2 != 9) {
                    break;
                }
                cVar.readByte();
            } else {
                cVar.readByte();
                z = true;
            }
        }
        return z;
    }

    public static List<h> a(u uVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < uVar.d(); i2++) {
            if (str.equalsIgnoreCase(uVar.a(i2))) {
                a(arrayList, new c().a(uVar.b(i2)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x007d, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x007d, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.util.List<g.h> r8, h.c r9) {
        /*
            r0 = 0
        L_0x0001:
            r1 = r0
        L_0x0002:
            if (r1 != 0) goto L_0x000e
            c(r9)
            java.lang.String r1 = b(r9)
            if (r1 != 0) goto L_0x000e
            return
        L_0x000e:
            boolean r2 = c(r9)
            java.lang.String r3 = b(r9)
            if (r3 != 0) goto L_0x002c
            boolean r9 = r9.f()
            if (r9 != 0) goto L_0x001f
            return
        L_0x001f:
            g.h r9 = new g.h
            java.util.Map r0 = java.util.Collections.emptyMap()
            r9.<init>(r1, r0)
            r8.add(r9)
            return
        L_0x002c:
            r4 = 61
            int r5 = a(r9, r4)
            boolean r6 = c(r9)
            if (r2 != 0) goto L_0x0060
            if (r6 != 0) goto L_0x0040
            boolean r2 = r9.f()
            if (r2 == 0) goto L_0x0060
        L_0x0040:
            g.h r2 = new g.h
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            java.lang.String r3 = a(r4, r5)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L_0x0001
        L_0x0060:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = a(r9, r4)
            int r5 = r5 + r6
        L_0x006a:
            if (r3 != 0) goto L_0x007b
            java.lang.String r3 = b(r9)
            boolean r5 = c(r9)
            if (r5 == 0) goto L_0x0077
            goto L_0x007d
        L_0x0077:
            int r5 = a(r9, r4)
        L_0x007b:
            if (r5 != 0) goto L_0x0088
        L_0x007d:
            g.h r4 = new g.h
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L_0x0002
        L_0x0088:
            r6 = 1
            if (r5 <= r6) goto L_0x008c
            return
        L_0x008c:
            boolean r6 = c(r9)
            if (r6 == 0) goto L_0x0093
            return
        L_0x0093:
            boolean r6 = r9.f()
            if (r6 != 0) goto L_0x00a8
            r6 = 0
            byte r6 = r9.j(r6)
            r7 = 34
            if (r6 != r7) goto L_0x00a8
            java.lang.String r6 = a(r9)
            goto L_0x00ac
        L_0x00a8:
            java.lang.String r6 = b(r9)
        L_0x00ac:
            if (r6 != 0) goto L_0x00af
            return
        L_0x00af:
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x00b8
            return
        L_0x00b8:
            boolean r3 = c(r9)
            if (r3 != 0) goto L_0x00c5
            boolean r3 = r9.f()
            if (r3 != 0) goto L_0x00c5
            return
        L_0x00c5:
            r3 = r0
            goto L_0x006a
        */
        throw new UnsupportedOperationException("Method not decompiled: g.k0.i.e.a(java.util.List, h.c):void");
    }

    private static int a(c cVar, byte b2) {
        int i2 = 0;
        while (!cVar.f() && cVar.j(0L) == b2) {
            i2++;
            cVar.readByte();
        }
        return i2;
    }

    private static String a(c cVar) {
        if (cVar.readByte() == 34) {
            c cVar2 = new c();
            while (true) {
                long c2 = cVar.c(f12012a);
                if (c2 == -1) {
                    return null;
                }
                if (cVar.j(c2) == 34) {
                    cVar2.b(cVar, c2);
                    cVar.readByte();
                    return cVar2.m();
                } else if (cVar.A() == c2 + 1) {
                    return null;
                } else {
                    cVar2.b(cVar, c2);
                    cVar.readByte();
                    cVar2.b(cVar, 1L);
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    private static String a(char c2, int i2) {
        char[] cArr = new char[i2];
        Arrays.fill(cArr, c2);
        return new String(cArr);
    }

    public static void a(n nVar, v vVar, u uVar) {
        if (nVar != n.NO_COOKIES) {
            List<m> a2 = m.a(vVar, uVar);
            if (!a2.isEmpty()) {
                nVar.a(vVar, a2);
            }
        }
    }

    public static int a(String str, int i2, String str2) {
        while (i2 < str.length() && str2.indexOf(str.charAt(i2)) == -1) {
            i2++;
        }
        return i2;
    }

    public static int a(String str, int i2) {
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
            return i2;
        }
    }
}
