package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.data.C1004a;
import com.alipay.sdk.packet.impl.C1026d;
import com.alipay.sdk.packet.impl.C1027e;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1048j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* renamed from: com.alipay.sdk.app.statistic.a */
/* loaded from: classes.dex */
public class C0994a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.app.statistic.a$c */
    /* loaded from: classes.dex */
    public static final class C0998c {

        /* renamed from: a */
        private static final String f325a = "alipay_cashier_statistic_v";

        C0998c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static synchronized long m2357a(Context context) {
            long j;
            synchronized (C0998c.class) {
                long j2 = 0;
                try {
                    String b = C1048j.m2127b(null, context, f325a, null);
                    if (!TextUtils.isEmpty(b)) {
                        j2 = Long.parseLong(b);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    C1048j.m2129a(null, context, f325a, Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.statistic.a$a */
    /* loaded from: classes.dex */
    public static final class C0995a {

        /* renamed from: a */
        private static final String f322a = "RecordPref";

        /* renamed from: b */
        private static final String f323b = "alipay_cashier_statistic_record";

        private C0995a() {
        }

        /* renamed from: a */
        static synchronized String m2365a(Context context, String str, String str2) {
            synchronized (C0995a.class) {
                C1040c.m2160a(f322a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C0996a b = m2364b(context);
                    if (b.f324a.size() > 20) {
                        b.f324a.clear();
                    }
                    b.f324a.put(str2, str);
                    m2367a(context, b);
                    return str2;
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static synchronized String m2368a(Context context) {
            synchronized (C0995a.class) {
                C1040c.m2160a(f322a, "stat peek");
                if (context == null) {
                    return null;
                }
                C0996a b = m2364b(context);
                if (b.f324a.isEmpty()) {
                    return null;
                }
                return b.f324a.entrySet().iterator().next().getValue();
            }
        }

        /* renamed from: a */
        static synchronized int m2366a(Context context, String str) {
            synchronized (C0995a.class) {
                C1040c.m2160a(f322a, "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C0996a b = m2364b(context);
                    if (b.f324a.isEmpty()) {
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : b.f324a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        b.f324a.remove((String) it2.next());
                    }
                    m2367a(context, b);
                    return arrayList.size();
                }
                return 0;
            }
        }

        /* renamed from: b */
        private static synchronized C0996a m2364b(Context context) {
            synchronized (C0995a.class) {
                try {
                    String b = C1048j.m2127b(null, context, f323b, null);
                    if (TextUtils.isEmpty(b)) {
                        return new C0996a();
                    }
                    return new C0996a(b);
                } catch (Throwable th) {
                    C1040c.m2158a(th);
                    return new C0996a();
                }
            }
        }

        /* renamed from: a */
        private static synchronized void m2367a(Context context, C0996a aVar) {
            synchronized (C0995a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C0996a();
                    } catch (Throwable th) {
                        C1040c.m2158a(th);
                    }
                }
                C1048j.m2129a(null, context, f323b, aVar.m2363a());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.statistic.a$a$a */
        /* loaded from: classes.dex */
        public static final class C0996a {

            /* renamed from: a */
            final LinkedHashMap<String, String> f324a = new LinkedHashMap<>();

            C0996a() {
            }

            C0996a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f324a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    C1040c.m2158a(th);
                }
            }

            /* renamed from: a */
            String m2363a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f324a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    C1040c.m2158a(th);
                    return new JSONArray().toString();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.statistic.a$b */
    /* loaded from: classes.dex */
    public static final class C0997b {
        private C0997b() {
        }

        /* renamed from: a */
        static synchronized void m2361a(Context context, C1000c cVar, String str, String str2) {
            synchronized (C0997b.class) {
                if (context != null && cVar != null && str != null) {
                    m2359a(context, cVar.m2352a(str), str2);
                }
            }
        }

        /* renamed from: a */
        static synchronized void m2362a(Context context) {
            synchronized (C0997b.class) {
                m2359a(context, null, null);
            }
        }

        /* renamed from: a */
        private static synchronized void m2359a(Context context, String str, String str2) {
            synchronized (C0997b.class) {
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C0995a.m2365a(context, str, str2);
                    }
                    new Thread(new RunnableC0999b(str, context)).start();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static synchronized boolean m2358b(Context context, String str) {
            synchronized (C0997b.class) {
                C1040c.m2160a(C1001a.f431x, "stat sub " + str);
                if ((C1004a.m2319j().m2322g() ? new C1026d() : new C1027e()).mo2243a((C1031a) null, context, str) == null) {
                    return false;
                }
                C0995a.m2366a(context, str);
                return true;
            }
        }
    }

    private C0994a() {
    }

    /* renamed from: a */
    public static synchronized void m2376a(Context context, C1031a aVar, String str, String str2) {
        synchronized (C0994a.class) {
            if (context != null && aVar != null) {
                try {
                    C0995a.m2365a(context, aVar.f582s.m2352a(str), str2);
                } catch (Throwable th) {
                    C1040c.m2158a(th);
                }
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m2370b(Context context, C1031a aVar, String str, String str2) {
        synchronized (C0994a.class) {
            if (context != null && aVar != null) {
                C0997b.m2361a(context, aVar.f582s, str, str2);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m2377a(Context context) {
        synchronized (C0994a.class) {
            C0997b.m2362a(context);
        }
    }

    /* renamed from: a */
    public static void m2371a(C1031a aVar, String str, Throwable th) {
        if (aVar != null && th != null && th.getClass() != null) {
            aVar.f582s.m2349a(str, th.getClass().getSimpleName(), th);
        }
    }

    /* renamed from: a */
    public static void m2372a(C1031a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar != null) {
            aVar.f582s.m2348a(str, str2, th, str3);
        }
    }

    /* renamed from: a */
    public static void m2373a(C1031a aVar, String str, String str2, Throwable th) {
        if (aVar != null) {
            aVar.f582s.m2349a(str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m2374a(C1031a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f582s.m2350a(str, str2, str3);
        }
    }

    /* renamed from: b */
    public static void m2369b(C1031a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f582s.m2343b(str, str2, str3);
        }
    }

    /* renamed from: a */
    public static void m2375a(C1031a aVar, String str, String str2) {
        if (aVar != null) {
            aVar.f582s.m2351a(str, str2);
        }
    }
}
