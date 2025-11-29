package cn.jiguang.p102bh;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* renamed from: cn.jiguang.bh.k */
/* loaded from: classes.dex */
public class C1092k {

    /* renamed from: d */
    private static C1092k f5785d;

    /* renamed from: a */
    private String[] f5786a = null;

    /* renamed from: b */
    private C1088g[] f5787b = null;

    /* renamed from: c */
    private int f5788c = -1;

    static {
        m20023c();
    }

    public C1092k() {
        if (m20022d() || m20021e()) {
            return;
        }
        if (this.f5786a != null && this.f5787b != null) {
            return;
        }
        if (System.getProperty("java.vendor").indexOf("Android") != -1) {
            m20019g();
        } else {
            m20020f();
        }
    }

    /* renamed from: a */
    private int m20029a(String str) {
        try {
            int parseInt = Integer.parseInt(str.substring(6));
            if (parseInt >= 0) {
                return parseInt;
            }
            return -1;
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: a */
    private void m20030a(int i) {
        if (this.f5788c < 0 && i > 0) {
            this.f5788c = i;
        }
    }

    /* renamed from: a */
    private void m20028a(String str, List list) {
        if (!list.contains(str)) {
            list.add(str);
        }
    }

    /* renamed from: a */
    private void m20027a(List list, List list2) {
        if (this.f5786a == null && list.size() > 0) {
            this.f5786a = (String[]) list.toArray(new String[0]);
        }
        if (this.f5787b == null && list2.size() > 0) {
            this.f5787b = (C1088g[]) list2.toArray(new C1088g[0]);
        }
    }

    /* renamed from: b */
    public static synchronized C1092k m20026b() {
        C1092k kVar;
        synchronized (C1092k.class) {
            kVar = f5785d;
        }
        return kVar;
    }

    /* renamed from: b */
    private void m20025b(String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
            ArrayList arrayList = new ArrayList(0);
            ArrayList arrayList2 = new ArrayList(0);
            int i = -1;
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else if (readLine.startsWith("nameserver")) {
                        StringTokenizer stringTokenizer = new StringTokenizer(readLine);
                        stringTokenizer.nextToken();
                        m20028a(stringTokenizer.nextToken(), arrayList);
                    } else if (readLine.startsWith("domain")) {
                        StringTokenizer stringTokenizer2 = new StringTokenizer(readLine);
                        stringTokenizer2.nextToken();
                        if (stringTokenizer2.hasMoreTokens() && arrayList2.isEmpty()) {
                            m20024b(stringTokenizer2.nextToken(), arrayList2);
                        }
                    } else if (readLine.startsWith("search")) {
                        if (!arrayList2.isEmpty()) {
                            arrayList2.clear();
                        }
                        StringTokenizer stringTokenizer3 = new StringTokenizer(readLine);
                        stringTokenizer3.nextToken();
                        while (stringTokenizer3.hasMoreTokens()) {
                            m20024b(stringTokenizer3.nextToken(), arrayList2);
                        }
                    } else if (readLine.startsWith("options")) {
                        StringTokenizer stringTokenizer4 = new StringTokenizer(readLine);
                        stringTokenizer4.nextToken();
                        while (stringTokenizer4.hasMoreTokens()) {
                            String nextToken = stringTokenizer4.nextToken();
                            if (nextToken.startsWith("ndots:")) {
                                i = m20029a(nextToken);
                            }
                        }
                    }
                } catch (IOException unused) {
                }
            }
            bufferedReader.close();
            m20027a(arrayList, arrayList2);
            m20030a(i);
        } catch (FileNotFoundException unused2) {
        }
    }

    /* renamed from: b */
    private void m20024b(String str, List list) {
        try {
            C1088g a = C1088g.m20072a(str, C1088g.f5767a);
            if (!list.contains(a)) {
                list.add(a);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static void m20023c() {
        C1092k kVar = new C1092k();
        synchronized (C1092k.class) {
            f5785d = kVar;
        }
    }

    /* renamed from: d */
    private boolean m20022d() {
        ArrayList arrayList = new ArrayList(0);
        ArrayList arrayList2 = new ArrayList(0);
        String property = System.getProperty("dns.server");
        if (property != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property, ",");
            while (stringTokenizer.hasMoreTokens()) {
                m20028a(stringTokenizer.nextToken(), arrayList);
            }
        }
        String property2 = System.getProperty("dns.search");
        if (property2 != null) {
            StringTokenizer stringTokenizer2 = new StringTokenizer(property2, ",");
            while (stringTokenizer2.hasMoreTokens()) {
                m20024b(stringTokenizer2.nextToken(), arrayList2);
            }
        }
        m20027a(arrayList, arrayList2);
        return (this.f5786a == null || this.f5787b == null) ? false : true;
    }

    /* renamed from: e */
    private boolean m20021e() {
        ArrayList arrayList = new ArrayList(0);
        ArrayList arrayList2 = new ArrayList(0);
        try {
            Class<?>[] clsArr = new Class[0];
            Object[] objArr = new Object[0];
            Class<?> cls = Class.forName("sun.net.dns.ResolverConfiguration");
            Object invoke = cls.getDeclaredMethod("open", clsArr).invoke(null, objArr);
            List<String> list = (List) cls.getMethod("nameservers", clsArr).invoke(invoke, objArr);
            List<String> list2 = (List) cls.getMethod("searchlist", clsArr).invoke(invoke, objArr);
            if (list.size() == 0) {
                return false;
            }
            if (list.size() > 0) {
                for (String str : list) {
                    m20028a(str, arrayList);
                }
            }
            if (list2.size() > 0) {
                for (String str2 : list2) {
                    m20024b(str2, arrayList2);
                }
            }
            m20027a(arrayList, arrayList2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    private void m20020f() {
        m20025b("/etc/resolv.conf");
    }

    /* renamed from: g */
    private void m20019g() {
        ArrayList arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            String[] strArr = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};
            for (int i = 0; i < strArr.length; i++) {
                String str = (String) method.invoke(null, strArr[i]);
                if (str != null && ((str.matches("^\\d+(\\.\\d+){3}$") || str.matches("^[0-9a-f]+(:[0-9a-f]*)+:[0-9a-f]+$")) && !arrayList.contains(str))) {
                    arrayList.add(str);
                }
            }
        } catch (Exception unused) {
        }
        m20027a(arrayList, arrayList2);
    }

    /* renamed from: a */
    public String[] m20031a() {
        return this.f5786a;
    }
}
