package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.packet.impl.d;
import com.alipay.sdk.packet.impl.e;
import com.alipay.sdk.util.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c {
        private static final String a = "alipay_cashier_statistic_v";

        c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static synchronized long a(Context context) {
            long j;
            synchronized (c.class) {
                long j2 = 0;
                try {
                    String b = j.b(null, context, a, null);
                    if (!TextUtils.isEmpty(b)) {
                        j2 = Long.parseLong(b);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    j.a(null, context, a, Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.statistic.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0010a {
        private static final String a = "RecordPref";
        private static final String b = "alipay_cashier_statistic_record";

        private C0010a() {
        }

        static synchronized String a(Context context, String str, String str2) {
            synchronized (C0010a.class) {
                com.alipay.sdk.util.c.a(a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C0011a b2 = b(context);
                    if (b2.a.size() > 20) {
                        b2.a.clear();
                    }
                    b2.a.put(str2, str);
                    a(context, b2);
                    return str2;
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static synchronized String a(Context context) {
            synchronized (C0010a.class) {
                com.alipay.sdk.util.c.a(a, "stat peek");
                if (context == null) {
                    return null;
                }
                C0011a b2 = b(context);
                if (b2.a.isEmpty()) {
                    return null;
                }
                return b2.a.entrySet().iterator().next().getValue();
            }
        }

        static synchronized int a(Context context, String str) {
            synchronized (C0010a.class) {
                com.alipay.sdk.util.c.a(a, "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C0011a b2 = b(context);
                    if (b2.a.isEmpty()) {
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : b2.a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        b2.a.remove((String) it2.next());
                    }
                    a(context, b2);
                    return arrayList.size();
                }
                return 0;
            }
        }

        private static synchronized C0011a b(Context context) {
            synchronized (C0010a.class) {
                try {
                    String b2 = j.b(null, context, b, null);
                    if (TextUtils.isEmpty(b2)) {
                        return new C0011a();
                    }
                    return new C0011a(b2);
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return new C0011a();
                }
            }
        }

        private static synchronized void a(Context context, C0011a aVar) {
            synchronized (C0010a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C0011a();
                    } catch (Throwable th) {
                        com.alipay.sdk.util.c.a(th);
                    }
                }
                j.a(null, context, b, aVar.a());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.statistic.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0011a {
            final LinkedHashMap<String, String> a = new LinkedHashMap<>();

            C0011a() {
            }

            C0011a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                }
            }

            String a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return new JSONArray().toString();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        static synchronized void a(Context context, com.alipay.sdk.app.statistic.c cVar, String str, String str2) {
            synchronized (b.class) {
                if (context != null && cVar != null && str != null) {
                    a(context, cVar.a(str), str2);
                }
            }
        }

        static synchronized void a(Context context) {
            synchronized (b.class) {
                a(context, null, null);
            }
        }

        private static synchronized void a(Context context, String str, String str2) {
            synchronized (b.class) {
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C0010a.a(context, str, str2);
                    }
                    new Thread(new com.alipay.sdk.app.statistic.b(str, context)).start();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized boolean b(Context context, String str) {
            synchronized (b.class) {
                com.alipay.sdk.util.c.a(com.alipay.sdk.cons.a.x, "stat sub " + str);
                if ((com.alipay.sdk.data.a.j().g() ? new d() : new e()).a((com.alipay.sdk.sys.a) null, context, str) == null) {
                    return false;
                }
                C0010a.a(context, str);
                return true;
            }
        }
    }

    private a() {
    }

    public static synchronized void a(Context context, com.alipay.sdk.sys.a aVar, String str, String str2) {
        synchronized (a.class) {
            if (context != null && aVar != null) {
                try {
                    C0010a.a(context, aVar.s.a(str), str2);
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                }
            }
        }
    }

    public static synchronized void b(Context context, com.alipay.sdk.sys.a aVar, String str, String str2) {
        synchronized (a.class) {
            if (context != null && aVar != null) {
                b.a(context, aVar.s, str, str2);
            }
        }
    }

    public static synchronized void a(Context context) {
        synchronized (a.class) {
            b.a(context);
        }
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, Throwable th) {
        if (aVar != null && th != null && th.getClass() != null) {
            aVar.s.a(str, th.getClass().getSimpleName(), th);
        }
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar != null) {
            aVar.s.a(str, str2, th, str3);
        }
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, String str2, Throwable th) {
        if (aVar != null) {
            aVar.s.a(str, str2, th);
        }
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.s.a(str, str2, str3);
        }
    }

    public static void b(com.alipay.sdk.sys.a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.s.b(str, str2, str3);
        }
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, String str2) {
        if (aVar != null) {
            aVar.s.a(str, str2);
        }
    }
}
