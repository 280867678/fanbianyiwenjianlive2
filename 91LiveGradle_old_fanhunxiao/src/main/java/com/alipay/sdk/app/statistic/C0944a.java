package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.data.C0952a;
import com.alipay.sdk.packet.impl.C0973d;
import com.alipay.sdk.packet.impl.C0974e;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0994j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* renamed from: com.alipay.sdk.app.statistic.a */
public class C0944a {

    /* renamed from: com.alipay.sdk.app.statistic.a$c */
    static final class C0948c {
        /* renamed from: a */
        static synchronized long m1123a(Context context) {
            long j;
            synchronized (C0948c.class) {
                long j2 = 0;
                try {
                    String b = C0994j.m1346b(null, context, "alipay_cashier_statistic_v", null);
                    if (!TextUtils.isEmpty(b)) {
                        j2 = Long.parseLong(b);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    C0994j.m1345a(null, context, "alipay_cashier_statistic_v", Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.statistic.a$a */
    public static final class C0945a {
        /* renamed from: a */
        static synchronized String m1115a(Context context, String str, String str2) {
            synchronized (C0945a.class) {
                C0986c.m1315a("RecordPref", "stat append " + str2 + " , " + str);
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = UUID.randomUUID().toString();
                        }
                        C0946a b = m1117b(context);
                        if (b.f959a.size() > 20) {
                            b.f959a.clear();
                        }
                        b.f959a.put(str2, str);
                        m1116a(context, b);
                        return str2;
                    }
                }
                return null;
            }
        }

        /* renamed from: a */
        static synchronized String m1114a(Context context) {
            synchronized (C0945a.class) {
                C0986c.m1315a("RecordPref", "stat peek");
                if (context == null) {
                    return null;
                }
                C0946a b = m1117b(context);
                if (b.f959a.isEmpty()) {
                    return null;
                }
                try {
                    return b.f959a.entrySet().iterator().next().getValue();
                } catch (Throwable th) {
                    C0986c.m1317a(th);
                    return null;
                }
            }
        }

        /* renamed from: a */
        static synchronized int m1113a(Context context, String str) {
            synchronized (C0945a.class) {
                C0986c.m1315a("RecordPref", "stat remove " + str);
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C0946a b = m1117b(context);
                        if (b.f959a.isEmpty()) {
                            return 0;
                        }
                        try {
                            ArrayList arrayList = new ArrayList();
                            for (Map.Entry<String, String> entry : b.f959a.entrySet()) {
                                if (str.equals(entry.getValue())) {
                                    arrayList.add(entry.getKey());
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                b.f959a.remove((String) it.next());
                            }
                            m1116a(context, b);
                            return arrayList.size();
                        } catch (Throwable th) {
                            C0986c.m1317a(th);
                            int size = b.f959a.size();
                            m1116a(context, new C0946a());
                            return size;
                        }
                    }
                }
                return 0;
            }
        }

        /* renamed from: b */
        private static synchronized C0946a m1117b(Context context) {
            synchronized (C0945a.class) {
                try {
                    String b = C0994j.m1346b(null, context, "alipay_cashier_statistic_record", null);
                    if (TextUtils.isEmpty(b)) {
                        return new C0946a();
                    }
                    return new C0946a(b);
                } catch (Throwable th) {
                    C0986c.m1317a(th);
                    return new C0946a();
                }
            }
        }

        /* renamed from: a */
        private static synchronized void m1116a(Context context, C0946a aVar) {
            synchronized (C0945a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C0946a();
                    } catch (Throwable th) {
                        C0986c.m1317a(th);
                    }
                }
                C0994j.m1345a(null, context, "alipay_cashier_statistic_record", aVar.mo12666a());
            }
            return;
        }

        /* access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.statistic.a$a$a */
        public static final class C0946a {

            /* renamed from: a */
            final LinkedHashMap<String, String> f959a = new LinkedHashMap<>();

            C0946a() {
            }

            C0946a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f959a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    C0986c.m1317a(th);
                }
            }

            /* access modifiers changed from: package-private */
            /* renamed from: a */
            public String mo12666a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f959a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    C0986c.m1317a(th);
                    return new JSONArray().toString();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.statistic.a$b */
    public static final class C0947b {
        /* renamed from: a */
        static synchronized void m1119a(Context context, C0950c cVar, String str, String str2) {
            synchronized (C0947b.class) {
                if (context != null && cVar != null && str != null) {
                    m1120a(context, cVar.mo12668a(str), str2);
                }
            }
        }

        /* renamed from: a */
        private static synchronized void m1120a(Context context, String str, String str2) {
            synchronized (C0947b.class) {
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C0945a.m1115a(context, str, str2);
                    }
                    new Thread(new RunnableC0949b(str, context)).start();
                }
            }
        }

        /* access modifiers changed from: private */
        /* renamed from: b */
        public static synchronized boolean m1122b(Context context, String str) {
            synchronized (C0947b.class) {
                C0986c.m1315a("mspl", "stat sub " + str);
                try {
                    if ((C0952a.m1149j().mo12681g() ? new C0973d() : new C0974e()).mo12700a((C0978a) null, context, str) == null) {
                        return false;
                    }
                    C0945a.m1113a(context, str);
                    return true;
                } catch (Throwable th) {
                    C0986c.m1317a(th);
                    return false;
                }
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m1105a(Context context, C0978a aVar, String str, String str2) {
        synchronized (C0944a.class) {
            if (context != null && aVar != null) {
                try {
                    C0945a.m1115a(context, aVar.f1029s.mo12668a(str), str2);
                } catch (Throwable th) {
                    C0986c.m1317a(th);
                }
                return;
            }
            return;
        }
    }

    /* renamed from: b */
    public static synchronized void m1111b(Context context, C0978a aVar, String str, String str2) {
        synchronized (C0944a.class) {
            if (context != null && aVar != null) {
                C0947b.m1119a(context, aVar.f1029s, str, str2);
            }
        }
    }

    /* renamed from: a */
    public static void m1110a(C0978a aVar, String str, Throwable th) {
        if (aVar != null && th != null && th.getClass() != null) {
            aVar.f1029s.mo12671a(str, th.getClass().getSimpleName(), th);
        }
    }

    /* renamed from: a */
    public static void m1109a(C0978a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar != null) {
            aVar.f1029s.mo12672a(str, str2, th, str3);
        }
    }

    /* renamed from: a */
    public static void m1108a(C0978a aVar, String str, String str2, Throwable th) {
        if (aVar != null) {
            aVar.f1029s.mo12671a(str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m1107a(C0978a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f1029s.mo12670a(str, str2, str3);
        }
    }

    /* renamed from: b */
    public static void m1112b(C0978a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f1029s.mo12673b(str, str2, str3);
        }
    }

    /* renamed from: a */
    public static void m1106a(C0978a aVar, String str, String str2) {
        if (aVar != null) {
            aVar.f1029s.mo12669a(str, str2);
        }
    }
}
