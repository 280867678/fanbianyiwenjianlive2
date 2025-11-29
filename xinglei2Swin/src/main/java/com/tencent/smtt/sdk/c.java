package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.a.b;
import com.tencent.smtt.sdk.a.d;
import com.tencent.smtt.sdk.a.e;
import com.tencent.smtt.sdk.a.e.a;
import com.tencent.smtt.sdk.a.g;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class c {
    private static String a = "EmergencyManager";
    private static int b = 0;
    private static int c = 1;
    private static int d = 2;
    private static int e = 3;
    private static int f = 4;
    private static int g = 5;
    private static c h;
    private long i = 60000;
    private long j = DateUtils.ONE_DAY_MILLIONS;
    private boolean k = false;
    private DexLoader l;

    private c() {
    }

    public static synchronized c a() {
        c cVar;
        synchronized (c.class) {
            if (h == null) {
                h = new c();
            }
            cVar = h;
        }
        return cVar;
    }

    private void a(Context context, int i, List<b> list) {
        Map linkedHashMap = new LinkedHashMap();
        g a = g.a();
        String str = "emergence_ids";
        List<String> a2 = a.a(context, str);
        Set hashSet = new HashSet();
        if (!(a2 == null || a2.isEmpty())) {
            for (String a3 : a2) {
                String[] a4 = g.a(a3);
                if (a4 != null && a4.length == 2) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a4[0])));
                }
            }
        }
        for (b bVar : list) {
            int b = bVar.b();
            if (!hashSet.contains(Integer.valueOf(bVar.a()))) {
                if (!bVar.e()) {
                    linkedHashMap.put(Integer.valueOf(b), bVar.c());
                    a.a(context, str, g.a(new String[]{String.valueOf(r8), String.valueOf(bVar.d())}));
                }
            }
        }
        e.a().a(i, linkedHashMap);
        a(context, Integer.valueOf(i), linkedHashMap);
    }

    private void b(final Context context) {
        com.tencent.smtt.sdk.a.c cVar = new com.tencent.smtt.sdk.a.c();
        cVar.a(com.tencent.smtt.utils.b.a(context));
        cVar.b(com.tencent.smtt.utils.b.c(context));
        cVar.a(Integer.valueOf(com.tencent.smtt.utils.b.b(context)));
        cVar.c(com.tencent.smtt.utils.b.a());
        List arrayList = new ArrayList();
        for (String str : g.a().a(context, "emergence_ids")) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    String[] a = g.a(str);
                    if (a != null && a.length == 2) {
                        int parseInt = Integer.parseInt(a[0]);
                        if (System.currentTimeMillis() < Long.parseLong(a[1])) {
                            arrayList.add(Integer.valueOf(parseInt));
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        cVar.a(arrayList);
        new e(context, m.a(context).g(), cVar.a()).a(new a(this) {
            final /* synthetic */ c b;

            public void a(String str) {
                c cVar;
                Context context;
                int d;
                List arrayList;
                d a = d.a(str);
                if (a == null || a.a() != 0) {
                    cVar = this.b;
                    context = context;
                    d = c.e;
                    arrayList = new ArrayList();
                } else {
                    g.a().a(context, "emergence_req_interval", a.b());
                    List c = a.c();
                    if (c != null) {
                        this.b.a(context, c.b, c);
                        return;
                    }
                    cVar = this.b;
                    context = context;
                    d = c.d;
                    arrayList = new ArrayList();
                }
                cVar.a(context, d, arrayList);
            }
        });
    }

    public void a(android.content.Context r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = "emergence_timestamp";
        r1 = r9.k;
        if (r1 != 0) goto L_0x007a;
    L_0x0006:
        r1 = 1;
        r9.k = r1;
        r1 = com.tencent.smtt.sdk.a.g.a();
        r2 = r1.b();
        if (r2 != 0) goto L_0x0070;
    L_0x0013:
        r1.a(r10);
        r1 = com.tencent.smtt.sdk.a.g.a();	 Catch:{ Exception -> 0x0056 }
        r1 = r1.b(r10, r0);	 Catch:{ Exception -> 0x0056 }
        r3 = com.tencent.smtt.sdk.a.g.a();	 Catch:{ Exception -> 0x0056 }
        r4 = "emergence_req_interval";	 Catch:{ Exception -> 0x0056 }
        r3 = r3.b(r10, r4);	 Catch:{ Exception -> 0x0056 }
        r5 = java.lang.System.currentTimeMillis();	 Catch:{ Exception -> 0x0056 }
        r1 = r5 - r1;	 Catch:{ Exception -> 0x0056 }
        r7 = r9.i;	 Catch:{ Exception -> 0x0056 }
        r3 = java.lang.Math.max(r7, r3);	 Catch:{ Exception -> 0x0056 }
        r7 = r9.j;	 Catch:{ Exception -> 0x0056 }
        r3 = java.lang.Math.min(r3, r7);	 Catch:{ Exception -> 0x0056 }
        r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ Exception -> 0x0056 }
        if (r7 <= 0) goto L_0x0049;	 Catch:{ Exception -> 0x0056 }
    L_0x003e:
        r1 = com.tencent.smtt.sdk.a.g.a();	 Catch:{ Exception -> 0x0056 }
        r1.a(r10, r0, r5);	 Catch:{ Exception -> 0x0056 }
        r9.b(r10);	 Catch:{ Exception -> 0x0056 }
        goto L_0x0060;	 Catch:{ Exception -> 0x0056 }
    L_0x0049:
        r0 = c;	 Catch:{ Exception -> 0x0056 }
        r1 = new java.util.ArrayList;	 Catch:{ Exception -> 0x0056 }
        r1.<init>();	 Catch:{ Exception -> 0x0056 }
        r9.a(r10, r0, r1);	 Catch:{ Exception -> 0x0056 }
        goto L_0x0060;
    L_0x0054:
        r10 = move-exception;
        goto L_0x0068;
    L_0x0056:
        r0 = g;	 Catch:{ all -> 0x0054 }
        r1 = new java.util.ArrayList;	 Catch:{ all -> 0x0054 }
        r1.<init>();	 Catch:{ all -> 0x0054 }
        r9.a(r10, r0, r1);	 Catch:{ all -> 0x0054 }
    L_0x0060:
        r10 = com.tencent.smtt.sdk.a.g.a();
        r10.c();
        goto L_0x007a;
    L_0x0068:
        r0 = com.tencent.smtt.sdk.a.g.a();
        r0.c();
        throw r10;
    L_0x0070:
        r0 = f;
        r1 = new java.util.ArrayList;
        r1.<init>();
        r9.a(r10, r0, r1);
    L_0x007a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.c.a(android.content.Context):void");
    }

    public void a(Context context, Integer num, Map<Integer, String> map) {
        if (this.l != null) {
            TbsLog.e(a, "Dispatch emergency commands on tbs shell");
            this.l.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.e(a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
        TbsLog.e(a, "Dispatch emergency commands on tbs extension");
        QbSdk.a(context, num, (Map) map);
    }

    public void a(DexLoader dexLoader) {
        this.l = dexLoader;
    }
}
