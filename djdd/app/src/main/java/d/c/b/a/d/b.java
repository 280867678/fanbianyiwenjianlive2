package d.c.b.a.d;

import com.ali.auth.third.login.LoginConstants;
import d.c.b.a.e.a;
import d.c.b.a.e.m;
import d.c.b.a.e.r;
import d.c.b.a.g.b;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

/* compiled from: HttpHeaderParser.java */
/* loaded from: classes.dex */
public class b {
    public static b.a a(m mVar) {
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = mVar.f7447c;
        String str = map.get("Date");
        long a2 = str != null ? a(str) : 0L;
        String str2 = map.get("Cache-Control");
        int i2 = 0;
        if (str2 != null) {
            String[] split = str2.split(",", 0);
            j3 = 0;
            int i3 = 0;
            j2 = 0;
            while (i2 < split.length) {
                String trim = split[i2].trim();
                if (trim.equals("no-cache") || trim.equals("no-store")) {
                    return null;
                }
                if (trim.startsWith("max-age=")) {
                    try {
                        j3 = Long.parseLong(trim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (trim.startsWith("stale-while-revalidate=")) {
                    j2 = Long.parseLong(trim.substring(23));
                } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                    i3 = 1;
                }
                i2++;
            }
            i2 = i3;
            z = true;
        } else {
            j3 = 0;
            j2 = 0;
            z = false;
        }
        String str3 = map.get("Expires");
        long a3 = str3 != null ? a(str3) : 0L;
        String str4 = map.get("Last-Modified");
        long a4 = str4 != null ? a(str4) : 0L;
        String str5 = map.get("ETag");
        if (z) {
            j5 = currentTimeMillis + (j3 * 1000);
            if (i2 == 0) {
                Long.signum(j2);
                j4 = (j2 * 1000) + j5;
                b.a aVar = new b.a();
                aVar.f7480a = mVar.f7445a;
                aVar.f7481b = mVar.f7446b;
                aVar.f7482c = str5;
                aVar.f7486g = j5;
                aVar.f7485f = j4;
                aVar.f7483d = a2;
                aVar.f7484e = a4;
                aVar.f7487h = map;
                aVar.f7488i = mVar.f7448d;
                return aVar;
            }
            j4 = j5;
            b.a aVar2 = new b.a();
            aVar2.f7480a = mVar.f7445a;
            aVar2.f7481b = mVar.f7446b;
            aVar2.f7482c = str5;
            aVar2.f7486g = j5;
            aVar2.f7485f = j4;
            aVar2.f7483d = a2;
            aVar2.f7484e = a4;
            aVar2.f7487h = map;
            aVar2.f7488i = mVar.f7448d;
            return aVar2;
        } else if (a2 <= 0 || a3 < a2) {
            j5 = 0;
            j4 = j5;
            b.a aVar22 = new b.a();
            aVar22.f7480a = mVar.f7445a;
            aVar22.f7481b = mVar.f7446b;
            aVar22.f7482c = str5;
            aVar22.f7486g = j5;
            aVar22.f7485f = j4;
            aVar22.f7483d = a2;
            aVar22.f7484e = a4;
            aVar22.f7487h = map;
            aVar22.f7488i = mVar.f7448d;
            return aVar22;
        } else {
            j4 = (a3 - a2) + currentTimeMillis;
            j5 = j4;
            b.a aVar222 = new b.a();
            aVar222.f7480a = mVar.f7445a;
            aVar222.f7481b = mVar.f7446b;
            aVar222.f7482c = str5;
            aVar222.f7486g = j5;
            aVar222.f7485f = j4;
            aVar222.f7483d = a2;
            aVar222.f7484e = a4;
            aVar222.f7487h = map;
            aVar222.f7488i = mVar.f7448d;
            return aVar222;
        }
    }

    public static List<a> b(Map<String, String> map) {
        if (map == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new a(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    public static long a(String str) {
        try {
            return a().parse(str).getTime();
        } catch (Throwable th) {
            r.a(th, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    public static String a(long j2) {
        return a().format(new Date(j2));
    }

    private static SimpleDateFormat a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    public static String a(Map<String, String> map, String str) {
        String str2 = map.get("Content-Type");
        if (str2 != null) {
            String[] split = str2.split(";", 0);
            for (int i2 = 1; i2 < split.length; i2++) {
                String[] split2 = split[i2].trim().split(LoginConstants.EQUAL, 0);
                if (split2.length == 2 && split2[0].equals("charset")) {
                    return split2[1];
                }
            }
        }
        return str;
    }

    public static String a(Map<String, String> map) {
        return a(map, "ISO-8859-1");
    }

    public static Map<String, String> a(List<a> list) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        if (list != null) {
            for (a aVar : list) {
                treeMap.put(aVar.a(), aVar.b());
            }
        }
        return treeMap;
    }
}
