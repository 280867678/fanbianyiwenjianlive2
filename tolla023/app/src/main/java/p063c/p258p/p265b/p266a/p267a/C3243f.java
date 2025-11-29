package p063c.p258p.p265b.p266a.p267a;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* renamed from: c.p.b.a.a.f */
/* loaded from: classes.dex */
public class C3243f {

    /* renamed from: a */
    private static final Pattern f13314a = Pattern.compile("([\t\r\n])+");

    /* renamed from: c.p.b.a.a.f$a */
    /* loaded from: classes.dex */
    static class C3244a implements Comparator<String> {
        C3244a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    }

    /* renamed from: a */
    public static int m15782a(String str) {
        if (str.length() > 0) {
            int i = 0;
            for (char c : str.toCharArray()) {
                i = (i * 31) + c;
            }
            return i;
        }
        return 0;
    }

    /* renamed from: b */
    public static Map<String, String> m15781b(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        TreeMap treeMap = new TreeMap(new C3244a());
        treeMap.putAll(map);
        return treeMap;
    }

    /* renamed from: c */
    public static boolean m15780c(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: d */
    public static String m15779d(String str) {
        return (str == null || "".equals(str)) ? str : f13314a.matcher(str).replaceAll("");
    }
}
