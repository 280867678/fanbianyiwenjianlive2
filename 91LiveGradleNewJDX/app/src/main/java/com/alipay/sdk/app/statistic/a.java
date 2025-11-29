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

/* loaded from: classes2.dex */
public class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class c {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static synchronized long a(Context context) {
            long j;
            synchronized (c.class) {
                long j2 = 0;
                try {
                    String b2 = j.b(null, context, "alipay_cashier_statistic_v", null);
                    if (!TextUtils.isEmpty(b2)) {
                        j2 = Long.parseLong(b2);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    j.a(null, context, "alipay_cashier_statistic_v", Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.statistic.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0007a {
        static synchronized String a(Context context, String str, String str2) {
            synchronized (C0007a.class) {
                com.alipay.sdk.util.c.a("RecordPref", "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C0008a b2 = b(context);
                    if (b2.f355a.size() > 20) {
                        b2.f355a.clear();
                    }
                    b2.f355a.put(str2, str);
                    a(context, b2);
                    return str2;
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static synchronized String a(Context context) {
            synchronized (C0007a.class) {
                com.alipay.sdk.util.c.a("RecordPref", "stat peek");
                if (context == null) {
                    return null;
                }
                C0008a b2 = b(context);
                if (b2.f355a.isEmpty()) {
                    return null;
                }
                return b2.f355a.entrySet().iterator().next().getValue();
            }
        }

        static synchronized int a(Context context, String str) {
            synchronized (C0007a.class) {
                com.alipay.sdk.util.c.a("RecordPref", "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C0008a b2 = b(context);
                    if (b2.f355a.isEmpty()) {
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : b2.f355a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        b2.f355a.remove((String) it2.next());
                    }
                    a(context, b2);
                    return arrayList.size();
                }
                return 0;
            }
        }

        private static synchronized C0008a b(Context context) {
            synchronized (C0007a.class) {
                try {
                    String b2 = j.b(null, context, "alipay_cashier_statistic_record", null);
                    if (TextUtils.isEmpty(b2)) {
                        return new C0008a();
                    }
                    return new C0008a(b2);
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return new C0008a();
                }
            }
        }

        private static synchronized void a(Context context, C0008a aVar) {
            synchronized (C0007a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C0008a();
                    } catch (Throwable th) {
                        com.alipay.sdk.util.c.a(th);
                    }
                }
                j.a(null, context, "alipay_cashier_statistic_record", aVar.a());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.statistic.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0008a {

            /* renamed from: a  reason: collision with root package name */
            final LinkedHashMap<String, String> f355a = new LinkedHashMap<>();

            C0008a() {
            }

            C0008a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f355a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                }
            }

            String a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f355a.entrySet()) {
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
    /* loaded from: classes2.dex */
    public static final class b {
        static synchronized void a(Context context, com.alipay.sdk.app.statistic.c cVar, String str, String str2) {
            synchronized (b.class) {
                if (context != null && cVar != null && str != null) {
                    a(context, cVar.a(str), str2);
                }
            }
        }

        private static synchronized void a(Context context, String str, String str2) {
            synchronized (b.class) {
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        C0007a.a(context, str, str2);
                    }
                    new Thread(new com.alipay.sdk.app.statistic.b(str, context)).start();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized boolean b(Context context, String str) {
            synchronized (b.class) {
                com.alipay.sdk.util.c.a("mspl", "stat sub " + str);
                if ((com.alipay.sdk.data.a.j().g() ? new d() : new e()).a((com.alipay.sdk.sys.a) null, context, str) == null) {
                    return false;
                }
                C0007a.a(context, str);
                return true;
            }
        }
    }

    public static synchronized void a(Context context, com.alipay.sdk.sys.a aVar, String str, String str2) {
        synchronized (a.class) {
            if (context != null && aVar != null) {
                try {
                    C0007a.a(context, aVar.s.a(str), str2);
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
