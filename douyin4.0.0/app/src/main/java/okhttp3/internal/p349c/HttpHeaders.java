package okhttp3.internal.p349c;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.internal.C7516c;
import okio.ByteString;
import okio.C7593c;

/* renamed from: okhttp3.internal.c.e */
/* loaded from: classes2.dex */
public final class HttpHeaders {

    /* renamed from: a */
    private static final ByteString f36774a = ByteString.encodeUtf8("\"\\");

    /* renamed from: b */
    private static final ByteString f36775b = ByteString.encodeUtf8("\t ,=");

    private HttpHeaders() {
    }

    /* renamed from: a */
    public static long m1597a(C7483ad adVar) {
        return m1594a(adVar.m1847g());
    }

    /* renamed from: a */
    public static long m1594a(C7580u uVar) {
        return m1601a(uVar.m1063a(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_LENGTH));
    }

    /* renamed from: a */
    private static long m1601a(String str) {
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
    public static boolean m1596a(C7483ad adVar, C7580u uVar, C7478ab abVar) {
        for (String str : m1581e(adVar)) {
            if (!C7516c.m1639a(uVar.m1054c(str), abVar.m1888b(str))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m1588b(C7483ad adVar) {
        return m1587b(adVar.m1847g());
    }

    /* renamed from: b */
    public static boolean m1587b(C7580u uVar) {
        return m1584c(uVar).contains("*");
    }

    /* renamed from: e */
    private static Set<String> m1581e(C7483ad adVar) {
        return m1584c(adVar.m1847g());
    }

    /* renamed from: c */
    public static Set<String> m1584c(C7580u uVar) {
        Set<String> emptySet = Collections.emptySet();
        int a = uVar.m1065a();
        Set<String> set = emptySet;
        for (int i = 0; i < a; i++) {
            if ("Vary".equalsIgnoreCase(uVar.m1064a(i))) {
                String b = uVar.m1057b(i);
                if (set.isEmpty()) {
                    set = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : b.split(",")) {
                    set.add(str.trim());
                }
            }
        }
        return set;
    }

    /* renamed from: c */
    public static C7580u m1585c(C7483ad adVar) {
        return m1592a(adVar.m1843k().m1857a().m1887c(), adVar.m1847g());
    }

    /* renamed from: a */
    public static C7580u m1592a(C7580u uVar, C7580u uVar2) {
        Set<String> c = m1584c(uVar2);
        if (c.isEmpty()) {
            return new C7580u.C7581a().m1050a();
        }
        C7580u.C7581a aVar = new C7580u.C7581a();
        int a = uVar.m1065a();
        for (int i = 0; i < a; i++) {
            String a2 = uVar.m1064a(i);
            if (c.contains(a2)) {
                aVar.m1048a(a2, uVar.m1057b(i));
            }
        }
        return aVar.m1050a();
    }

    /* renamed from: a */
    public static List<Challenge> m1593a(C7580u uVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uVar.m1065a(); i++) {
            if (str.equalsIgnoreCase(uVar.m1064a(i))) {
                m1598a(arrayList, new C7593c().mo690b(uVar.m1057b(i)));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static void m1598a(List<Challenge> list, C7593c cVar) {
        String str;
        String str2 = null;
        while (true) {
            if (str2 == null) {
                m1591a(cVar);
                str2 = m1583c(cVar);
                if (str2 == null) {
                    return;
                }
            }
            boolean a = m1591a(cVar);
            str2 = m1583c(cVar);
            if (str2 != null) {
                int a2 = m1590a(cVar, (byte) 61);
                boolean a3 = m1591a(cVar);
                if (a || (!a3 && !cVar.mo648g())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int a4 = a2 + m1590a(cVar, (byte) 61);
                    while (true) {
                        if (str2 == null) {
                            str2 = m1583c(cVar);
                            if (m1591a(cVar)) {
                                break;
                            }
                            a4 = m1590a(cVar, (byte) 61);
                        }
                        if (a4 == 0) {
                            break;
                        } else if (a4 <= 1 && !m1591a(cVar)) {
                            if (cVar.mo648g() || cVar.m771c(0L) != 34) {
                                str = m1583c(cVar);
                            } else {
                                str = m1586b(cVar);
                            }
                            if (str == null || ((String) linkedHashMap.put(str2, str)) != null) {
                                return;
                            }
                            if (m1591a(cVar) || cVar.mo648g()) {
                                str2 = null;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    list.add(new Challenge(str2, linkedHashMap));
                } else {
                    list.add(new Challenge(str2, Collections.singletonMap(null, str2 + m1602a('=', a2))));
                    str2 = null;
                }
            } else if (cVar.mo648g()) {
                list.add(new Challenge(str2, Collections.emptyMap()));
                return;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private static boolean m1591a(C7593c cVar) {
        boolean z = false;
        while (!cVar.mo648g()) {
            byte c = cVar.m771c(0L);
            if (c != 44) {
                if (c != 32 && c != 9) {
                    break;
                }
                cVar.mo644j();
            } else {
                cVar.mo644j();
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    private static int m1590a(C7593c cVar, byte b) {
        int i = 0;
        while (!cVar.mo648g() && cVar.m771c(0L) == b) {
            i++;
            cVar.mo644j();
        }
        return i;
    }

    /* renamed from: b */
    private static String m1586b(C7593c cVar) {
        if (cVar.mo644j() == 34) {
            C7593c cVar2 = new C7593c();
            while (true) {
                long c = cVar.mo652c(f36774a);
                if (c == -1) {
                    return null;
                }
                if (cVar.m771c(c) == 34) {
                    cVar2.mo615a_(cVar, c);
                    cVar.mo644j();
                    return cVar2.mo634t();
                } else if (cVar.m777b() == c + 1) {
                    return null;
                } else {
                    cVar2.mo615a_(cVar, c);
                    cVar.mo644j();
                    cVar2.mo615a_(cVar, 1L);
                }
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: c */
    private static String m1583c(C7593c cVar) {
        try {
            long c = cVar.mo652c(f36775b);
            if (c == -1) {
                c = cVar.m777b();
            }
            if (c != 0) {
                return cVar.mo650e(c);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    private static String m1602a(char c, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c);
        return new String(cArr);
    }

    /* renamed from: a */
    public static void m1595a(CookieJar nVar, HttpUrl vVar, C7580u uVar) {
        if (nVar != CookieJar.f37285a) {
            List<Cookie> a = Cookie.m1149a(vVar, uVar);
            if (!a.isEmpty()) {
                nVar.mo1126a(vVar, a);
            }
        }
    }

    /* renamed from: d */
    public static boolean m1582d(C7483ad adVar) {
        if (adVar.m1857a().m1889b().equals("HEAD")) {
            return false;
        }
        int c = adVar.m1851c();
        return (((c >= 100 && c < 200) || c == 204 || c == 304) && m1597a(adVar) == -1 && !"chunked".equalsIgnoreCase(adVar.m1852b("Transfer-Encoding"))) ? false : true;
    }

    /* renamed from: a */
    public static int m1599a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    /* renamed from: a */
    public static int m1600a(String str, int i) {
        char charAt;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\t')) {
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public static int m1589b(String str, int i) {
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
