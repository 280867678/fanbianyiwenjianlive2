package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.data.C2578a;
import com.alipay.sdk.packet.impl.C2600d;
import com.alipay.sdk.packet.impl.C2601e;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2621g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* renamed from: com.alipay.sdk.app.statistic.a */
/* loaded from: classes.dex */
public class C2568a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.statistic.a$a */
    /* loaded from: classes.dex */
    public static final class C2569a {
        /* renamed from: a */
        public static synchronized String m35656a(Context context, String str, String str2) {
            synchronized (C2569a.class) {
                C2613c.m35468a("RecordPref", "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C2570a b = m35655b(context);
                    if (b.f8828a.size() > 20) {
                        b.f8828a.clear();
                    }
                    b.f8828a.put(str2, str);
                    m35658a(context, b);
                    return str2;
                }
                return null;
            }
        }

        /* renamed from: b */
        public static synchronized C2570a m35655b(Context context) {
            synchronized (C2569a.class) {
                try {
                    String b = C2621g.m35436b(null, context, "alipay_cashier_statistic_record", null);
                    if (TextUtils.isEmpty(b)) {
                        return new C2570a();
                    }
                    return new C2570a(b);
                } catch (Throwable th) {
                    C2613c.m35466a(th);
                    return new C2570a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.statistic.a$a$a */
        /* loaded from: classes.dex */
        public static final class C2570a {

            /* renamed from: a */
            public final LinkedHashMap<String, String> f8828a = new LinkedHashMap<>();

            public C2570a() {
            }

            /* renamed from: a */
            public String m35654a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f8828a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    C2613c.m35466a(th);
                    return new JSONArray().toString();
                }
            }

            public C2570a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f8828a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    C2613c.m35466a(th);
                }
            }
        }

        /* renamed from: a */
        public static synchronized String m35659a(Context context) {
            synchronized (C2569a.class) {
                C2613c.m35468a("RecordPref", "stat peek");
                if (context == null) {
                    return null;
                }
                C2570a b = m35655b(context);
                if (b.f8828a.isEmpty()) {
                    return null;
                }
                return b.f8828a.entrySet().iterator().next().getValue();
            }
        }

        /* renamed from: a */
        public static synchronized int m35657a(Context context, String str) {
            synchronized (C2569a.class) {
                C2613c.m35468a("RecordPref", "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C2570a b = m35655b(context);
                    if (b.f8828a.isEmpty()) {
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : b.f8828a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        b.f8828a.remove((String) it.next());
                    }
                    m35658a(context, b);
                    return arrayList.size();
                }
                return 0;
            }
        }

        /* renamed from: a */
        public static synchronized void m35658a(Context context, C2570a aVar) {
            synchronized (C2569a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C2570a();
                    } catch (Throwable th) {
                        try {
                            C2613c.m35466a(th);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                C2621g.m35437a(null, context, "alipay_cashier_statistic_record", aVar.m35654a());
            }
        }
    }

    /* renamed from: com.alipay.sdk.app.statistic.a$b */
    /* loaded from: classes.dex */
    private static final class C2571b {
        /* renamed from: b */
        public static synchronized boolean m35650b(Context context, String str) {
            synchronized (C2571b.class) {
                C2613c.m35468a("mspl", "stat sub " + str);
                if ((C2578a.m35606p().m35615g() ? new C2600d() : new C2601e()).mo35533a((C2605a) null, context, str) == null) {
                    return false;
                }
                C2569a.m35657a(context, str);
                return true;
            }
        }

        /* renamed from: a */
        public static synchronized void m35653a(Context context, C2574b bVar, String str, String str2) {
            synchronized (C2571b.class) {
                if (context != null && bVar != null && str != null) {
                    m35651a(context, bVar.m35644a(str), str2);
                }
            }
        }

        /* renamed from: a */
        public static synchronized void m35651a(final Context context, final String str, String str2) {
            synchronized (C2571b.class) {
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C2569a.m35656a(context, str, str2);
                    }
                    new Thread(new Runnable() { // from class: com.alipay.sdk.app.statistic.a.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TextUtils.isEmpty(str) || C2571b.m35650b(context, str)) {
                                for (int i = 0; i < 4; i++) {
                                    String a = C2569a.m35659a(context);
                                    if (TextUtils.isEmpty(a) || !C2571b.m35650b(context, a)) {
                                        return;
                                    }
                                }
                            }
                        }
                    }).start();
                }
            }
        }
    }

    /* renamed from: com.alipay.sdk.app.statistic.a$c */
    /* loaded from: classes.dex */
    static final class C2573c {
        /* renamed from: a */
        public static synchronized long m35649a(Context context) {
            long j;
            synchronized (C2573c.class) {
                long j2 = 0;
                try {
                    String b = C2621g.m35436b(null, context, "alipay_cashier_statistic_v", null);
                    if (!TextUtils.isEmpty(b)) {
                        j2 = Long.parseLong(b);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    C2621g.m35437a(null, context, "alipay_cashier_statistic_v", Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    /* renamed from: a */
    public static synchronized void m35667a(Context context, C2605a aVar, String str, String str2) {
        synchronized (C2568a.class) {
            if (context != null && aVar != null) {
                try {
                    C2569a.m35656a(context, aVar.f8922i.m35644a(str), str2);
                } catch (Throwable th) {
                    C2613c.m35466a(th);
                }
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m35661b(Context context, C2605a aVar, String str, String str2) {
        synchronized (C2568a.class) {
            if (context != null && aVar != null) {
                C2571b.m35653a(context, aVar.f8922i, str, str2);
            }
        }
    }

    /* renamed from: b */
    public static void m35660b(C2605a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f8922i.m35635b(str, str2, str3);
        }
    }

    /* renamed from: a */
    public static void m35662a(C2605a aVar, String str, Throwable th) {
        if (aVar != null && th != null && th.getClass() != null) {
            aVar.f8922i.m35641a(str, th.getClass().getSimpleName(), th);
        }
    }

    /* renamed from: a */
    public static void m35663a(C2605a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar != null) {
            aVar.f8922i.m35640a(str, str2, th, str3);
        }
    }

    /* renamed from: a */
    public static void m35664a(C2605a aVar, String str, String str2, Throwable th) {
        if (aVar != null) {
            aVar.f8922i.m35641a(str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m35665a(C2605a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f8922i.m35642a(str, str2, str3);
        }
    }

    /* renamed from: a */
    public static void m35666a(C2605a aVar, String str, String str2) {
        if (aVar != null) {
            aVar.f8922i.m35643a(str, str2);
        }
    }
}
