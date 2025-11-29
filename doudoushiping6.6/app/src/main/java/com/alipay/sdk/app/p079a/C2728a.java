package com.alipay.sdk.app.p079a;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p080b.C2746a;
import com.alipay.sdk.p084f.p085a.C2766d;
import com.alipay.sdk.p084f.p085a.C2767e;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2795k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* renamed from: com.alipay.sdk.app.a.a */
/* loaded from: classes2.dex */
public class C2728a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alipay.sdk.app.a.a$c */
    /* loaded from: classes2.dex */
    public static final class C2732c {

        /* renamed from: a */
        private static final String f5445a = "alipay_cashier_statistic_v";

        C2732c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static synchronized long m66819a(Context context) {
            long j;
            synchronized (C2732c.class) {
                long j2 = 0;
                try {
                    String b = C2795k.m66549b(null, context, f5445a, null);
                    if (!TextUtils.isEmpty(b)) {
                        j2 = Long.parseLong(b);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    C2795k.m66551a(null, context, f5445a, Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.a.a$a */
    /* loaded from: classes2.dex */
    public static final class C2729a {

        /* renamed from: a */
        private static final String f5442a = "RecordPref";

        /* renamed from: b */
        private static final String f5443b = "alipay_cashier_statistic_record";

        private C2729a() {
        }

        /* renamed from: a */
        static synchronized String m66827a(Context context, String str, String str2) {
            synchronized (C2729a.class) {
                C2788e.m66579a(f5442a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C2730a b = m66826b(context);
                    if (b.f5444a.size() > 20) {
                        b.f5444a.clear();
                    }
                    b.f5444a.put(str2, str);
                    m66829a(context, b);
                    return str2;
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public static synchronized String m66830a(Context context) {
            synchronized (C2729a.class) {
                C2788e.m66579a(f5442a, "stat peek");
                if (context == null) {
                    return null;
                }
                C2730a b = m66826b(context);
                if (b.f5444a.isEmpty()) {
                    return null;
                }
                return b.f5444a.entrySet().iterator().next().getValue();
            }
        }

        /* renamed from: a */
        static synchronized int m66828a(Context context, String str) {
            synchronized (C2729a.class) {
                C2788e.m66579a(f5442a, "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C2730a b = m66826b(context);
                    if (b.f5444a.isEmpty()) {
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : b.f5444a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        b.f5444a.remove((String) it2.next());
                    }
                    m66829a(context, b);
                    return arrayList.size();
                }
                return 0;
            }
        }

        /* renamed from: b */
        private static synchronized C2730a m66826b(Context context) {
            synchronized (C2729a.class) {
                try {
                    String b = C2795k.m66549b(null, context, f5443b, null);
                    if (TextUtils.isEmpty(b)) {
                        return new C2730a();
                    }
                    return new C2730a(b);
                } catch (Throwable th) {
                    C2788e.m66577a(th);
                    return new C2730a();
                }
            }
        }

        /* renamed from: a */
        private static synchronized void m66829a(Context context, C2730a aVar) {
            synchronized (C2729a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C2730a();
                    } catch (Throwable th) {
                        try {
                            C2788e.m66577a(th);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                C2795k.m66551a(null, context, f5443b, aVar.m66825a());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.a.a$a$a */
        /* loaded from: classes2.dex */
        public static final class C2730a {

            /* renamed from: a */
            final LinkedHashMap<String, String> f5444a = new LinkedHashMap<>();

            C2730a() {
            }

            C2730a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f5444a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    C2788e.m66577a(th);
                }
            }

            /* renamed from: a */
            String m66825a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f5444a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    C2788e.m66577a(th);
                    return new JSONArray().toString();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.a.a$b */
    /* loaded from: classes2.dex */
    public static final class C2731b {
        private C2731b() {
        }

        /* renamed from: a */
        static synchronized void m66823a(Context context, C2734c cVar, String str, String str2) {
            synchronized (C2731b.class) {
                if (context != null && cVar != null && str != null) {
                    m66821a(context, cVar.m66814a(str), str2);
                }
            }
        }

        /* renamed from: a */
        static synchronized void m66824a(Context context) {
            synchronized (C2731b.class) {
                m66821a(context, null, null);
            }
        }

        /* renamed from: a */
        private static synchronized void m66821a(Context context, String str, String str2) {
            synchronized (C2731b.class) {
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C2729a.m66827a(context, str, str2);
                    }
                    new Thread(new RunnableC2733b(str, context)).start();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static synchronized boolean m66820b(Context context, String str) {
            synchronized (C2731b.class) {
                C2788e.m66579a(C2719a.f5359x, "stat sub " + str);
                if ((C2746a.m66762j().m66765g() ? new C2766d() : new C2767e()).mo66689a((C2773a) null, context, str) == null) {
                    return false;
                }
                C2729a.m66828a(context, str);
                return true;
            }
        }
    }

    private C2728a() {
    }

    /* renamed from: a */
    public static synchronized void m66838a(Context context, C2773a aVar, String str, String str2) {
        synchronized (C2728a.class) {
            if (context != null && aVar != null) {
                try {
                    C2729a.m66827a(context, aVar.f5681s.m66814a(str), str2);
                } catch (Throwable th) {
                    C2788e.m66577a(th);
                }
            }
        }
    }

    /* renamed from: b */
    public static synchronized void m66832b(Context context, C2773a aVar, String str, String str2) {
        synchronized (C2728a.class) {
            if (context != null && aVar != null) {
                C2731b.m66823a(context, aVar.f5681s, str, str2);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m66839a(Context context) {
        synchronized (C2728a.class) {
            C2731b.m66824a(context);
        }
    }

    /* renamed from: a */
    public static void m66833a(C2773a aVar, String str, Throwable th) {
        if (aVar != null && th != null && th.getClass() != null) {
            aVar.f5681s.m66811a(str, th.getClass().getSimpleName(), th);
        }
    }

    /* renamed from: a */
    public static void m66834a(C2773a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar != null) {
            aVar.f5681s.m66810a(str, str2, th, str3);
        }
    }

    /* renamed from: a */
    public static void m66835a(C2773a aVar, String str, String str2, Throwable th) {
        if (aVar != null) {
            aVar.f5681s.m66811a(str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m66836a(C2773a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f5681s.m66812a(str, str2, str3);
        }
    }

    /* renamed from: b */
    public static void m66831b(C2773a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.f5681s.m66805b(str, str2, str3);
        }
    }

    /* renamed from: a */
    public static void m66837a(C2773a aVar, String str, String str2) {
        if (aVar != null) {
            aVar.f5681s.m66813a(str, str2);
        }
    }
}
