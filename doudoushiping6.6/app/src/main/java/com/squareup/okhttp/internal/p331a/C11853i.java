package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.AbstractC11811b;
import com.squareup.okhttp.C11825g;
import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.internal.C11886g;
import com.squareup.okhttp.internal.C11892i;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import org.eclipse.jetty.http.C20552k;

/* renamed from: com.squareup.okhttp.internal.a.i */
/* loaded from: classes5.dex */
public final class C11853i {

    /* renamed from: e */
    private static final Comparator<String> f40262e = new Comparator<String>() { // from class: com.squareup.okhttp.internal.a.i.1
        /* renamed from: a */
        public int compare(String str, String str2) {
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
        }
    };

    /* renamed from: a */
    static final String f40258a = C11886g.m32386a().m32382b();

    /* renamed from: b */
    public static final String f40259b = f40258a + "-Sent-Millis";

    /* renamed from: c */
    public static final String f40260c = f40258a + "-Received-Millis";

    /* renamed from: d */
    public static final String f40261d = f40258a + "-Selected-Protocol";

    private C11853i() {
    }

    /* renamed from: a */
    public static long m32551a(C11952s sVar) {
        return m32554a(sVar.m31978e());
    }

    /* renamed from: a */
    public static long m32550a(C11958u uVar) {
        return m32554a(uVar.m31928g());
    }

    /* renamed from: a */
    public static long m32554a(C11942n nVar) {
        return m32544b(nVar.m32078a("Content-Length"));
    }

    /* renamed from: b */
    private static long m32544b(String str) {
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
    public static Map<String, List<String>> m32553a(C11942n nVar, String str) {
        TreeMap treeMap = new TreeMap(f40262e);
        for (int i = 0; i < nVar.m32080a(); i++) {
            String a = nVar.m32079a(i);
            String b = nVar.m32074b(i);
            ArrayList arrayList = new ArrayList();
            List list = (List) treeMap.get(a);
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.add(b);
            treeMap.put(a, Collections.unmodifiableList(arrayList));
        }
        if (str != null) {
            treeMap.put(null, Collections.unmodifiableList(Collections.singletonList(str)));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    /* renamed from: a */
    public static void m32552a(C11952s.C11954a aVar, Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if ("Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                if (!entry.getValue().isEmpty()) {
                    aVar.m31957b(key, m32547a(entry.getValue()));
                }
            }
        }
    }

    /* renamed from: a */
    private static String m32547a(List<String> list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(list.get(i));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m32549a(C11958u uVar, C11942n nVar, C11952s sVar) {
        for (String str : m32542d(uVar)) {
            if (!C11892i.m32363a(nVar.m32071c(str), sVar.m31983b(str))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m32545b(C11958u uVar) {
        return m32542d(uVar).contains("*");
    }

    /* renamed from: d */
    private static Set<String> m32542d(C11958u uVar) {
        Set<String> emptySet = Collections.emptySet();
        C11942n g = uVar.m31928g();
        Set<String> set = emptySet;
        for (int i = 0; i < g.m32080a(); i++) {
            if (C20552k.f63508ad.equalsIgnoreCase(g.m32079a(i))) {
                String b = g.m32074b(i);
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
    public static C11942n m32543c(C11958u uVar) {
        Set<String> d = m32542d(uVar);
        if (d.isEmpty()) {
            return new C11942n.C11944a().m32070a();
        }
        C11942n e = uVar.m31920k().m31943a().m31978e();
        C11942n.C11944a aVar = new C11942n.C11944a();
        for (int i = 0; i < e.m32080a(); i++) {
            String a = e.m32079a(i);
            if (d.contains(a)) {
                aVar.m32067a(a, e.m32074b(i));
            }
        }
        return aVar.m32070a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m32548a(String str) {
        return !"Connection".equalsIgnoreCase(str) && !C20552k.f63461J.equalsIgnoreCase(str) && !C20552k.f63477Z.equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !C20552k.f63617g.equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    /* renamed from: b */
    public static List<C11825g> m32546b(C11942n nVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < nVar.m32080a(); i++) {
            if (str.equalsIgnoreCase(nVar.m32079a(i))) {
                String b = nVar.m32074b(i);
                int i2 = 0;
                while (i2 < b.length()) {
                    int a = C11838c.m32627a(b, i2, ConstantUtils.PLACEHOLDER_STR_ONE);
                    String trim = b.substring(i2, a).trim();
                    int a2 = C11838c.m32628a(b, a);
                    if (!b.regionMatches(true, a2, "realm=\"", 0, 7)) {
                        break;
                    }
                    int i3 = a2 + 7;
                    int a3 = C11838c.m32627a(b, i3, "\"");
                    String substring = b.substring(i3, a3);
                    i2 = C11838c.m32628a(b, C11838c.m32627a(b, a3 + 1, C16737c.f52602r) + 1);
                    arrayList.add(new C11825g(trim, substring));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static C11952s m32555a(AbstractC11811b bVar, C11958u uVar, Proxy proxy) throws IOException {
        return uVar.m31936c() == 407 ? bVar.mo32648b(proxy, uVar) : bVar.mo32651a(proxy, uVar);
    }
}
