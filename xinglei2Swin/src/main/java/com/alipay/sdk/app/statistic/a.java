package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.packet.impl.d;
import com.alipay.sdk.packet.impl.e;
import com.alipay.sdk.util.j;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.UUID;
import org.json.JSONArray;

public class a {

    private static final class a {
        private static final String a = "RecordPref";
        private static final String b = "alipay_cashier_statistic_record";

        private static final class a {
            final LinkedHashMap<String, String> a = new LinkedHashMap();

            a() {
            }

            a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.a.put(jSONArray2.getString(null), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                }
            }

            String a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Entry entry : this.a.entrySet()) {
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

        private a() {
        }

        static synchronized String a(Context context, String str, String str2) {
            synchronized (a.class) {
                String str3 = a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("stat append ");
                stringBuilder.append(str2);
                stringBuilder.append(" , ");
                stringBuilder.append(str);
                com.alipay.sdk.util.c.a(str3, stringBuilder.toString());
                if (context != null) {
                    if (!TextUtils.isEmpty(str)) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = UUID.randomUUID().toString();
                        }
                        a b = b(context);
                        if (b.a.size() > 20) {
                            b.a.clear();
                        }
                        b.a.put(str2, str);
                        a(context, b);
                        return str2;
                    }
                }
                return null;
            }
        }

        static synchronized String a(Context context) {
            synchronized (a.class) {
                com.alipay.sdk.util.c.a(a, "stat peek");
                if (context == null) {
                    return null;
                }
                context = b(context);
                if (context.a.isEmpty()) {
                    return null;
                }
                try {
                    String str = (String) ((Entry) context.a.entrySet().iterator().next()).getValue();
                    return str;
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return null;
                }
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static synchronized int a(android.content.Context r6, java.lang.String r7) {
            /*
            r0 = com.alipay.sdk.app.statistic.a.a.class;
            monitor-enter(r0);
            r1 = "RecordPref";
            r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0093 }
            r2.<init>();	 Catch:{ all -> 0x0093 }
            r3 = "stat remove ";
            r2.append(r3);	 Catch:{ all -> 0x0093 }
            r2.append(r7);	 Catch:{ all -> 0x0093 }
            r2 = r2.toString();	 Catch:{ all -> 0x0093 }
            com.alipay.sdk.util.c.a(r1, r2);	 Catch:{ all -> 0x0093 }
            r1 = 0;
            if (r6 == 0) goto L_0x0091;
        L_0x001c:
            r2 = android.text.TextUtils.isEmpty(r7);	 Catch:{ all -> 0x0093 }
            if (r2 == 0) goto L_0x0023;
        L_0x0022:
            goto L_0x0091;
        L_0x0023:
            r2 = b(r6);	 Catch:{ all -> 0x0093 }
            r3 = r2.a;	 Catch:{ all -> 0x0093 }
            r3 = r3.isEmpty();	 Catch:{ all -> 0x0093 }
            if (r3 == 0) goto L_0x0031;
        L_0x002f:
            monitor-exit(r0);
            return r1;
        L_0x0031:
            r1 = new java.util.ArrayList;	 Catch:{ all -> 0x007d }
            r1.<init>();	 Catch:{ all -> 0x007d }
            r3 = r2.a;	 Catch:{ all -> 0x007d }
            r3 = r3.entrySet();	 Catch:{ all -> 0x007d }
            r3 = r3.iterator();	 Catch:{ all -> 0x007d }
        L_0x0040:
            r4 = r3.hasNext();	 Catch:{ all -> 0x007d }
            if (r4 == 0) goto L_0x005e;
        L_0x0046:
            r4 = r3.next();	 Catch:{ all -> 0x007d }
            r4 = (java.util.Map.Entry) r4;	 Catch:{ all -> 0x007d }
            r5 = r4.getValue();	 Catch:{ all -> 0x007d }
            r5 = r7.equals(r5);	 Catch:{ all -> 0x007d }
            if (r5 == 0) goto L_0x0040;
        L_0x0056:
            r4 = r4.getKey();	 Catch:{ all -> 0x007d }
            r1.add(r4);	 Catch:{ all -> 0x007d }
            goto L_0x0040;
        L_0x005e:
            r7 = r1.iterator();	 Catch:{ all -> 0x007d }
        L_0x0062:
            r3 = r7.hasNext();	 Catch:{ all -> 0x007d }
            if (r3 == 0) goto L_0x0074;
        L_0x0068:
            r3 = r7.next();	 Catch:{ all -> 0x007d }
            r3 = (java.lang.String) r3;	 Catch:{ all -> 0x007d }
            r4 = r2.a;	 Catch:{ all -> 0x007d }
            r4.remove(r3);	 Catch:{ all -> 0x007d }
            goto L_0x0062;
        L_0x0074:
            a(r6, r2);	 Catch:{ all -> 0x007d }
            r6 = r1.size();	 Catch:{ all -> 0x007d }
            monitor-exit(r0);
            return r6;
        L_0x007d:
            r7 = move-exception;
            com.alipay.sdk.util.c.a(r7);	 Catch:{ all -> 0x0093 }
            r7 = r2.a;	 Catch:{ all -> 0x0093 }
            r7 = r7.size();	 Catch:{ all -> 0x0093 }
            r1 = new com.alipay.sdk.app.statistic.a$a$a;	 Catch:{ all -> 0x0093 }
            r1.<init>();	 Catch:{ all -> 0x0093 }
            a(r6, r1);	 Catch:{ all -> 0x0093 }
            monitor-exit(r0);
            return r7;
        L_0x0091:
            monitor-exit(r0);
            return r1;
        L_0x0093:
            r6 = move-exception;
            monitor-exit(r0);
            goto L_0x0097;
        L_0x0096:
            throw r6;
        L_0x0097:
            goto L_0x0096;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.a.a.a(android.content.Context, java.lang.String):int");
        }

        private static synchronized a b(Context context) {
            synchronized (a.class) {
                try {
                    context = j.b(null, context, b, null);
                    if (TextUtils.isEmpty(context)) {
                        context = new a();
                        return context;
                    }
                    a aVar = new a(context);
                    return aVar;
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return new a();
                }
            }
        }

        private static synchronized void a(Context context, a aVar) {
            synchronized (a.class) {
                if (aVar == null) {
                    try {
                        aVar = new a();
                    } catch (Throwable th) {
                        com.alipay.sdk.util.c.a(th);
                    }
                }
                j.a(null, context, b, aVar.a());
            }
            return;
        }
    }

    private static final class b {
        private b() {
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        static synchronized void a(android.content.Context r1, com.alipay.sdk.app.statistic.c r2, java.lang.String r3, java.lang.String r4) {
            /*
            r0 = com.alipay.sdk.app.statistic.a.b.class;
            monitor-enter(r0);
            if (r1 == 0) goto L_0x0016;
        L_0x0005:
            if (r2 == 0) goto L_0x0016;
        L_0x0007:
            if (r3 != 0) goto L_0x000a;
        L_0x0009:
            goto L_0x0016;
        L_0x000a:
            r2 = r2.a(r3);	 Catch:{ all -> 0x0013 }
            a(r1, r2, r4);	 Catch:{ all -> 0x0013 }
            monitor-exit(r0);
            return;
        L_0x0013:
            r1 = move-exception;
            monitor-exit(r0);
            throw r1;
        L_0x0016:
            monitor-exit(r0);
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.a.b.a(android.content.Context, com.alipay.sdk.app.statistic.c, java.lang.String, java.lang.String):void");
        }

        static synchronized void a(Context context) {
            synchronized (b.class) {
                a(context, null, null);
            }
        }

        private static synchronized void a(Context context, String str, String str2) {
            synchronized (b.class) {
                if (context == null) {
                    return;
                }
                if (!TextUtils.isEmpty(str)) {
                    a.a(context, str, str2);
                }
                new Thread(new b(str, context)).start();
            }
        }

        private static synchronized boolean b(Context context, String str) {
            synchronized (b.class) {
                String str2 = com.alipay.sdk.cons.a.x;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("stat sub ");
                stringBuilder.append(str);
                com.alipay.sdk.util.c.a(str2, stringBuilder.toString());
                try {
                    if ((com.alipay.sdk.data.a.j().g() ? new d() : new e()).a(null, context, str) != null) {
                        a.a(context, str);
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    return false;
                }
            }
        }
    }

    static final class c {
        private static final String a = "alipay_cashier_statistic_v";

        c() {
        }

        static synchronized long a(android.content.Context r6) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.alipay.sdk.app.statistic.a.c.class;
            monitor-enter(r0);
            r1 = 0;
            r2 = 0;
            r4 = "alipay_cashier_statistic_v";	 Catch:{ all -> 0x0016 }
            r4 = com.alipay.sdk.util.j.b(r1, r6, r4, r1);	 Catch:{ all -> 0x0016 }
            r5 = android.text.TextUtils.isEmpty(r4);	 Catch:{ all -> 0x0016 }
            if (r5 != 0) goto L_0x0016;	 Catch:{ all -> 0x0016 }
        L_0x0012:
            r2 = java.lang.Long.parseLong(r4);	 Catch:{ all -> 0x0016 }
        L_0x0016:
            r4 = 1;
            r2 = r2 + r4;
            r4 = "alipay_cashier_statistic_v";	 Catch:{ all -> 0x0022 }
            r5 = java.lang.Long.toString(r2);	 Catch:{ all -> 0x0022 }
            com.alipay.sdk.util.j.a(r1, r6, r4, r5);	 Catch:{ all -> 0x0022 }
        L_0x0022:
            monitor-exit(r0);
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.a.c.a(android.content.Context):long");
        }
    }

    private a() {
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void a(android.content.Context r1, com.alipay.sdk.sys.a r2, java.lang.String r3, java.lang.String r4) {
        /*
        r0 = com.alipay.sdk.app.statistic.a.class;
        monitor-enter(r0);
        if (r1 == 0) goto L_0x001b;
    L_0x0005:
        if (r2 != 0) goto L_0x0008;
    L_0x0007:
        goto L_0x001b;
    L_0x0008:
        r2 = r2.s;	 Catch:{ all -> 0x0012 }
        r2 = r2.a(r3);	 Catch:{ all -> 0x0012 }
        com.alipay.sdk.app.statistic.a.a.a(r1, r2, r4);	 Catch:{ all -> 0x0012 }
        goto L_0x0016;
    L_0x0012:
        r1 = move-exception;
        com.alipay.sdk.util.c.a(r1);	 Catch:{ all -> 0x0018 }
    L_0x0016:
        monitor-exit(r0);
        return;
    L_0x0018:
        r1 = move-exception;
        monitor-exit(r0);
        throw r1;
    L_0x001b:
        monitor-exit(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.a.a(android.content.Context, com.alipay.sdk.sys.a, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void b(android.content.Context r1, com.alipay.sdk.sys.a r2, java.lang.String r3, java.lang.String r4) {
        /*
        r0 = com.alipay.sdk.app.statistic.a.class;
        monitor-enter(r0);
        if (r1 == 0) goto L_0x0012;
    L_0x0005:
        if (r2 != 0) goto L_0x0008;
    L_0x0007:
        goto L_0x0012;
    L_0x0008:
        r2 = r2.s;	 Catch:{ all -> 0x000f }
        com.alipay.sdk.app.statistic.a.b.a(r1, r2, r3, r4);	 Catch:{ all -> 0x000f }
        monitor-exit(r0);
        return;
    L_0x000f:
        r1 = move-exception;
        monitor-exit(r0);
        throw r1;
    L_0x0012:
        monitor-exit(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.statistic.a.b(android.content.Context, com.alipay.sdk.sys.a, java.lang.String, java.lang.String):void");
    }

    public static synchronized void a(Context context) {
        synchronized (a.class) {
            b.a(context);
        }
    }

    public static void a(com.alipay.sdk.sys.a aVar, String str, Throwable th) {
        if (aVar != null && th != null) {
            if (th.getClass() != null) {
                aVar.s.a(str, th.getClass().getSimpleName(), th);
            }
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
