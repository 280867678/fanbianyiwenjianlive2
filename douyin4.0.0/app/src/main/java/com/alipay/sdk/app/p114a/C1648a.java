package com.alipay.sdk.app.p114a;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p115b.C1658a;
import com.alipay.sdk.p119f.p120a.C1678d;
import com.alipay.sdk.p119f.p120a.C1679e;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1706h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* renamed from: com.alipay.sdk.app.a.a */
/* loaded from: classes.dex */
public class C1648a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.app.a.a$c */
    /* loaded from: classes.dex */
    public static final class C1653c {

        /* renamed from: a */
        private static final String f11217a = "alipay_cashier_statistic_v";

        C1653c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static synchronized long m32769a(Context context) {
            long j;
            synchronized (C1653c.class) {
                long j2 = 0;
                try {
                    String b = C1706h.m32504b(null, context, f11217a, null);
                    if (!TextUtils.isEmpty(b)) {
                        j2 = Long.parseLong(b);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    C1706h.m32506a(null, context, f11217a, Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.a.a$a */
    /* loaded from: classes.dex */
    public static final class C1649a {

        /* renamed from: a */
        private static final String f11212a = "RecordPref";

        /* renamed from: b */
        private static final String f11213b = "alipay_cashier_statistic_record";

        private C1649a() {
        }

        /* renamed from: a */
        static synchronized String m32777a(Context context, String str, String str2) {
            synchronized (C1649a.class) {
                C1699e.m32535a(f11212a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C1650a b = m32776b(context);
                    if (b.f11214a.size() > 20) {
                        b.f11214a.clear();
                    }
                    b.f11214a.put(str2, str);
                    m32779a(context, b);
                    return str2;
                }
                return null;
            }
        }

        /* renamed from: a */
        static synchronized String m32780a(Context context) {
            synchronized (C1649a.class) {
                C1699e.m32535a(f11212a, "stat peek");
                if (context == null) {
                    return null;
                }
                C1650a b = m32776b(context);
                if (b.f11214a.isEmpty()) {
                    return null;
                }
                return b.f11214a.entrySet().iterator().next().getValue();
            }
        }

        /* renamed from: a */
        static synchronized int m32778a(Context context, String str) {
            synchronized (C1649a.class) {
                C1699e.m32535a(f11212a, "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C1650a b = m32776b(context);
                    if (b.f11214a.isEmpty()) {
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : b.f11214a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        b.f11214a.remove((String) it.next());
                    }
                    m32779a(context, b);
                    return arrayList.size();
                }
                return 0;
            }
        }

        /* renamed from: b */
        private static synchronized C1650a m32776b(Context context) {
            synchronized (C1649a.class) {
                try {
                    String b = C1706h.m32504b(null, context, f11213b, null);
                    if (TextUtils.isEmpty(b)) {
                        return new C1650a();
                    }
                    return new C1650a(b);
                } catch (Throwable th) {
                    C1699e.m32533a(th);
                    return new C1650a();
                }
            }
        }

        /* renamed from: a */
        private static synchronized void m32779a(Context context, C1650a aVar) {
            synchronized (C1649a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C1650a();
                    } catch (Throwable th) {
                        try {
                            C1699e.m32533a(th);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                C1706h.m32506a(null, context, f11213b, aVar.m32775a());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.a.a$a$a */
        /* loaded from: classes.dex */
        public static final class C1650a {

            /* renamed from: a */
            final LinkedHashMap<String, String> f11214a = new LinkedHashMap<>();

            C1650a() {
            }

            C1650a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f11214a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    C1699e.m32533a(th);
                }
            }

            /* renamed from: a */
            String m32775a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f11214a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    C1699e.m32533a(th);
                    return new JSONArray().toString();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.a.a$b */
    /* loaded from: classes.dex */
    public static final class C1651b {
        private C1651b() {
        }

        /* renamed from: a */
        static synchronized void m32773a(Context context, C1654b bVar, String str, String str2) {
            synchronized (C1651b.class) {
                if (context != null && bVar != null && str != null) {
                    m32771a(context, bVar.m32764a(str), str2);
                }
            }
        }

        /* renamed from: a */
        static synchronized void m32774a(Context context) {
            synchronized (C1651b.class) {
                m32771a(context, null, null);
            }
        }

        /* renamed from: a */
        private static synchronized void m32771a(final Context context, final String str, String str2) {
            synchronized (C1651b.class) {
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C1649a.m32777a(context, str, str2);
                    }
                    new Thread(new Runnable() { // from class: com.alipay.sdk.app.a.a.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TextUtils.isEmpty(str) || C1651b.m32770b(context, str)) {
                                for (int i = 0; i < 4; i++) {
                                    String a = C1649a.m32780a(context);
                                    if (TextUtils.isEmpty(a) || !C1651b.m32770b(context, a)) {
                                        return;
                                    }
                                }
                            }
                        }
                    }).start();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static synchronized boolean m32770b(Context context, String str) {
            synchronized (C1651b.class) {
                C1699e.m32535a(C1634a.f11117x, "stat sub " + str);
                if ((C1658a.m32711p().m32720g() ? new C1678d() : new C1679e()).mo32641a((C1685a) null, context, str) == null) {
                    return false;
                }
                C1649a.m32778a(context, str);
                return true;
            }
        }
    }

    private C1648a() {
    }

    /* renamed from: a */
    public static synchronized void m32788a(Context context, C1685a aVar, String str, String str2) {
        synchronized (C1648a.class) {
            if (context != null && aVar != null) {
                try {
                    C1649a.m32777a(context, aVar.f11457u.m32764a(str), str2);
                } catch (Throwable th) {
                    C1699e.m32533a(th);
                }
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m32782b(Context context, C1685a aVar, String str, String str2) {
        synchronized (C1648a.class) {
            if (context != null && aVar != null) {
                C1651b.m32773a(context, aVar.f11457u, str, str2);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m32789a(Context context) {
        synchronized (C1648a.class) {
            C1651b.m32774a(context);
        }
    }

    /* renamed from: a */
    public static void m32783a(C1685a aVar, String str, Throwable th) {
        if (aVar != null && th != null && th.getClass() != null) {
            aVar.f11457u.m32761a(str, th.getClass().getSimpleName(), th);
        }
    }

    /* renamed from: a */
    public static void m32784a(C1685a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar != null) {
            aVar.f11457u.m32760a(str, str2, th, str3);
        }
    }

    /* renamed from: a */
    public static void m32785a(C1685a aVar, String str, String str2, Throwable th) {
        if (aVar != null) {
            aVar.f11457u.m32761a(str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m32786a(C1685a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f11457u.m32762a(str, str2, str3);
        }
    }

    /* renamed from: b */
    public static void m32781b(C1685a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f11457u.m32755b(str, str2, str3);
        }
    }

    /* renamed from: a */
    public static void m32787a(C1685a aVar, String str, String str2) {
        if (aVar != null) {
            aVar.f11457u.m32763a(str, str2);
        }
    }
}
