package com.alipay.sdk.app.p107a;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p108b.C1446a;
import com.alipay.sdk.p112f.p113a.C1466d;
import com.alipay.sdk.p112f.p113a.C1467e;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1494h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* renamed from: com.alipay.sdk.app.a.a */
/* loaded from: classes.dex */
public class C1436a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.app.a.a$c */
    /* loaded from: classes.dex */
    public static final class C1441c {

        /* renamed from: a */
        private static final String f9687a = "alipay_cashier_statistic_v";

        C1441c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static synchronized long m28925a(Context context) {
            long j;
            synchronized (C1441c.class) {
                long j2 = 0;
                try {
                    String b = C1494h.m28660b(null, context, f9687a, null);
                    if (!TextUtils.isEmpty(b)) {
                        j2 = Long.parseLong(b);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    C1494h.m28662a(null, context, f9687a, Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.a.a$a */
    /* loaded from: classes.dex */
    public static final class C1437a {

        /* renamed from: a */
        private static final String f9682a = "RecordPref";

        /* renamed from: b */
        private static final String f9683b = "alipay_cashier_statistic_record";

        private C1437a() {
        }

        /* renamed from: a */
        static synchronized String m28933a(Context context, String str, String str2) {
            synchronized (C1437a.class) {
                C1487e.m28691a(f9682a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C1438a b = m28932b(context);
                    if (b.f9684a.size() > 20) {
                        b.f9684a.clear();
                    }
                    b.f9684a.put(str2, str);
                    m28935a(context, b);
                    return str2;
                }
                return null;
            }
        }

        /* renamed from: a */
        static synchronized String m28936a(Context context) {
            synchronized (C1437a.class) {
                C1487e.m28691a(f9682a, "stat peek");
                if (context == null) {
                    return null;
                }
                C1438a b = m28932b(context);
                if (b.f9684a.isEmpty()) {
                    return null;
                }
                return b.f9684a.entrySet().iterator().next().getValue();
            }
        }

        /* renamed from: a */
        static synchronized int m28934a(Context context, String str) {
            synchronized (C1437a.class) {
                C1487e.m28691a(f9682a, "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C1438a b = m28932b(context);
                    if (b.f9684a.isEmpty()) {
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : b.f9684a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        b.f9684a.remove((String) it.next());
                    }
                    m28935a(context, b);
                    return arrayList.size();
                }
                return 0;
            }
        }

        /* renamed from: b */
        private static synchronized C1438a m28932b(Context context) {
            synchronized (C1437a.class) {
                try {
                    String b = C1494h.m28660b(null, context, f9683b, null);
                    if (TextUtils.isEmpty(b)) {
                        return new C1438a();
                    }
                    return new C1438a(b);
                } catch (Throwable th) {
                    C1487e.m28689a(th);
                    return new C1438a();
                }
            }
        }

        /* renamed from: a */
        private static synchronized void m28935a(Context context, C1438a aVar) {
            synchronized (C1437a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C1438a();
                    } catch (Throwable th) {
                        try {
                            C1487e.m28689a(th);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                C1494h.m28662a(null, context, f9683b, aVar.m28931a());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.a.a$a$a */
        /* loaded from: classes.dex */
        public static final class C1438a {

            /* renamed from: a */
            final LinkedHashMap<String, String> f9684a = new LinkedHashMap<>();

            C1438a() {
            }

            C1438a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f9684a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    C1487e.m28689a(th);
                }
            }

            /* renamed from: a */
            String m28931a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f9684a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    C1487e.m28689a(th);
                    return new JSONArray().toString();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.a.a$b */
    /* loaded from: classes.dex */
    public static final class C1439b {
        private C1439b() {
        }

        /* renamed from: a */
        static synchronized void m28929a(Context context, C1442b bVar, String str, String str2) {
            synchronized (C1439b.class) {
                if (context != null && bVar != null && str != null) {
                    m28927a(context, bVar.m28920a(str), str2);
                }
            }
        }

        /* renamed from: a */
        static synchronized void m28930a(Context context) {
            synchronized (C1439b.class) {
                m28927a(context, null, null);
            }
        }

        /* renamed from: a */
        private static synchronized void m28927a(final Context context, final String str, String str2) {
            synchronized (C1439b.class) {
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C1437a.m28933a(context, str, str2);
                    }
                    new Thread(new Runnable() { // from class: com.alipay.sdk.app.a.a.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TextUtils.isEmpty(str) || C1439b.m28926b(context, str)) {
                                for (int i = 0; i < 4; i++) {
                                    String a = C1437a.m28936a(context);
                                    if (TextUtils.isEmpty(a) || !C1439b.m28926b(context, a)) {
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
        public static synchronized boolean m28926b(Context context, String str) {
            synchronized (C1439b.class) {
                C1487e.m28691a(C1422a.f9587x, "stat sub " + str);
                if ((C1446a.m28867p().m28876g() ? new C1466d() : new C1467e()).mo28797a((C1473a) null, context, str) == null) {
                    return false;
                }
                C1437a.m28934a(context, str);
                return true;
            }
        }
    }

    private C1436a() {
    }

    /* renamed from: a */
    public static synchronized void m28944a(Context context, C1473a aVar, String str, String str2) {
        synchronized (C1436a.class) {
            if (context != null && aVar != null) {
                try {
                    C1437a.m28933a(context, aVar.f9927u.m28920a(str), str2);
                } catch (Throwable th) {
                    C1487e.m28689a(th);
                }
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m28938b(Context context, C1473a aVar, String str, String str2) {
        synchronized (C1436a.class) {
            if (context != null && aVar != null) {
                C1439b.m28929a(context, aVar.f9927u, str, str2);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m28945a(Context context) {
        synchronized (C1436a.class) {
            C1439b.m28930a(context);
        }
    }

    /* renamed from: a */
    public static void m28939a(C1473a aVar, String str, Throwable th) {
        if (aVar != null && th != null && th.getClass() != null) {
            aVar.f9927u.m28917a(str, th.getClass().getSimpleName(), th);
        }
    }

    /* renamed from: a */
    public static void m28940a(C1473a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar != null) {
            aVar.f9927u.m28916a(str, str2, th, str3);
        }
    }

    /* renamed from: a */
    public static void m28941a(C1473a aVar, String str, String str2, Throwable th) {
        if (aVar != null) {
            aVar.f9927u.m28917a(str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m28942a(C1473a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f9927u.m28918a(str, str2, str3);
        }
    }

    /* renamed from: b */
    public static void m28937b(C1473a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f9927u.m28911b(str, str2, str3);
        }
    }

    /* renamed from: a */
    public static void m28943a(C1473a aVar, String str, String str2) {
        if (aVar != null) {
            aVar.f9927u.m28919a(str, str2);
        }
    }
}
