package com.alipay.sdk.app.c;

import android.content.Context;
import android.text.TextUtils;
import c.a.b.h.f.d;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0115a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f3159a = "RecordPref";

        /* renamed from: b  reason: collision with root package name */
        private static final String f3160b = "alipay_cashier_statistic_record";

        private C0115a() {
        }

        static synchronized String a(Context context, String str, String str2) {
            synchronized (C0115a.class) {
                e.a(f3159a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C0116a b2 = b(context);
                    if (b2.f3161a.size() > 20) {
                        b2.f3161a.clear();
                    }
                    b2.f3161a.put(str2, str);
                    a(context, b2);
                    return str2;
                }
                return null;
            }
        }

        private static synchronized C0116a b(Context context) {
            synchronized (C0115a.class) {
                try {
                    String b2 = h.b(null, context, f3160b, null);
                    if (TextUtils.isEmpty(b2)) {
                        return new C0116a();
                    }
                    return new C0116a(b2);
                } catch (Throwable th) {
                    e.a(th);
                    return new C0116a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.alipay.sdk.app.c.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0116a {

            /* renamed from: a  reason: collision with root package name */
            final LinkedHashMap<String, String> f3161a = new LinkedHashMap<>();

            C0116a() {
            }

            String a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f3161a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    e.a(th);
                    return new JSONArray().toString();
                }
            }

            C0116a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.f3161a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    e.a(th);
                }
            }
        }

        static synchronized String a(Context context) {
            synchronized (C0115a.class) {
                e.a(f3159a, "stat peek");
                if (context == null) {
                    return null;
                }
                C0116a b2 = b(context);
                if (b2.f3161a.isEmpty()) {
                    return null;
                }
                return b2.f3161a.entrySet().iterator().next().getValue();
            }
        }

        static synchronized int a(Context context, String str) {
            synchronized (C0115a.class) {
                e.a(f3159a, "stat remove " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    C0116a b2 = b(context);
                    if (b2.f3161a.isEmpty()) {
                        return 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : b2.f3161a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        b2.f3161a.remove((String) it.next());
                    }
                    a(context, b2);
                    return arrayList.size();
                }
                return 0;
            }
        }

        private static synchronized void a(Context context, C0116a aVar) {
            synchronized (C0115a.class) {
                if (aVar == null) {
                    try {
                        aVar = new C0116a();
                    } catch (Throwable th) {
                        e.a(th);
                    }
                }
                h.a(null, context, f3160b, aVar.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.alipay.sdk.app.c.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class RunnableC0117a implements Runnable {
            final /* synthetic */ String o0;
            final /* synthetic */ Context p0;

            RunnableC0117a(String str, Context context) {
                this.o0 = str;
                this.p0 = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(this.o0) || b.b(this.p0, this.o0)) {
                    for (int i = 0; i < 4; i++) {
                        String a2 = C0115a.a(this.p0);
                        if (TextUtils.isEmpty(a2) || !b.b(this.p0, a2)) {
                            return;
                        }
                    }
                }
            }
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized boolean b(Context context, String str) {
            synchronized (b.class) {
                e.a(c.a.b.c.a.x, "stat sub " + str);
                if ((c.a.b.d.a.p().g() ? new d() : new c.a.b.h.f.e()).a((c.a.b.i.a) null, context, str) == null) {
                    return false;
                }
                C0115a.a(context, str);
                return true;
            }
        }

        static synchronized void a(Context context, com.alipay.sdk.app.c.b bVar, String str, String str2) {
            synchronized (b.class) {
                if (context != null && bVar != null && str != null) {
                    a(context, bVar.a(str), str2);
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
                        C0115a.a(context, str, str2);
                    }
                    new Thread(new RunnableC0117a(str, context)).start();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private static final String f3162a = "alipay_cashier_statistic_v";

        c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static synchronized long a(Context context) {
            long j;
            synchronized (c.class) {
                long j2 = 0;
                try {
                    String b2 = h.b(null, context, f3162a, null);
                    if (!TextUtils.isEmpty(b2)) {
                        j2 = Long.parseLong(b2);
                    }
                } catch (Throwable unused) {
                }
                j = j2 + 1;
                try {
                    h.a(null, context, f3162a, Long.toString(j));
                } catch (Throwable unused2) {
                }
            }
            return j;
        }
    }

    private a() {
    }

    public static synchronized void a(Context context, c.a.b.i.a aVar, String str, String str2) {
        synchronized (a.class) {
            if (context != null && aVar != null) {
                try {
                    C0115a.a(context, aVar.i.a(str), str2);
                } catch (Throwable th) {
                    e.a(th);
                }
            }
        }
    }

    public static synchronized void b(Context context, c.a.b.i.a aVar, String str, String str2) {
        synchronized (a.class) {
            if (context != null && aVar != null) {
                b.a(context, aVar.i, str, str2);
            }
        }
    }

    public static void b(c.a.b.i.a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.i.b(str, str2, str3);
        }
    }

    public static synchronized void a(Context context) {
        synchronized (a.class) {
            b.a(context);
        }
    }

    public static void a(c.a.b.i.a aVar, String str, Throwable th) {
        if (aVar != null && th != null && th.getClass() != null) {
            aVar.i.a(str, th.getClass().getSimpleName(), th);
        }
    }

    public static void a(c.a.b.i.a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar != null) {
            aVar.i.a(str, str2, th, str3);
        }
    }

    public static void a(c.a.b.i.a aVar, String str, String str2, Throwable th) {
        if (aVar != null) {
            aVar.i.a(str, str2, th);
        }
    }

    public static void a(c.a.b.i.a aVar, String str, String str2, String str3) {
        if (aVar != null) {
            aVar.i.a(str, str2, str3);
        }
    }

    public static void a(c.a.b.i.a aVar, String str, String str2) {
        if (aVar != null) {
            aVar.i.a(str, str2);
        }
    }
}
