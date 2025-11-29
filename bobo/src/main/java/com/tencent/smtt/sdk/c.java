package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.a.b;
import com.tencent.smtt.sdk.a.d;
import com.tencent.smtt.sdk.a.e;
import com.tencent.smtt.sdk.a.g;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void a(Context context, int i2, List<b> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g a2 = g.a();
        List<String> a3 = a2.a(context, "emergence_ids");
        HashSet hashSet = new HashSet();
        if (a3 != null && !a3.isEmpty()) {
            for (String str : a3) {
                String[] a4 = g.a(str);
                if (a4 != null && a4.length == 2) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a4[0])));
                }
            }
        }
        for (b bVar : list) {
            int b2 = bVar.b();
            int a5 = bVar.a();
            if (!hashSet.contains(Integer.valueOf(a5)) && !bVar.e()) {
                linkedHashMap.put(Integer.valueOf(b2), bVar.c());
                a2.a(context, "emergence_ids", g.a(new String[]{String.valueOf(a5), String.valueOf(bVar.d())}));
            }
        }
        e.a().a(i2, linkedHashMap);
        a(context, Integer.valueOf(i2), linkedHashMap);
    }

    private void b(final Context context) {
        String[] a2;
        com.tencent.smtt.sdk.a.c cVar = new com.tencent.smtt.sdk.a.c();
        cVar.a(com.tencent.smtt.utils.b.a(context));
        cVar.b(com.tencent.smtt.utils.b.c(context));
        cVar.a(Integer.valueOf(com.tencent.smtt.utils.b.b(context)));
        cVar.c(com.tencent.smtt.utils.b.a());
        ArrayList arrayList = new ArrayList();
        for (String str : g.a().a(context, "emergence_ids")) {
            try {
                if (!TextUtils.isEmpty(str) && (a2 = g.a(str)) != null && a2.length == 2) {
                    int parseInt = Integer.parseInt(a2[0]);
                    if (System.currentTimeMillis() < Long.parseLong(a2[1])) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        cVar.a(arrayList);
        new e(context, m.a(context).g(), cVar.a()).a(new e.a() {
            /* class com.tencent.smtt.sdk.c.AnonymousClass1 */

            @Override // com.tencent.smtt.sdk.a.e.a
            public void a(String str) {
                c cVar;
                ArrayList arrayList;
                int i;
                Context context;
                d a2 = d.a(str);
                if (a2 == null || a2.a() != 0) {
                    cVar = c.this;
                    context = context;
                    i = c.e;
                    arrayList = new ArrayList();
                } else {
                    g.a().a(context, "emergence_req_interval", a2.b());
                    List<b> c = a2.c();
                    if (c != null) {
                        c.this.a((c) context, (Context) c.b, (int) c);
                        return;
                    }
                    cVar = c.this;
                    context = context;
                    i = c.d;
                    arrayList = new ArrayList();
                }
                cVar.a((c) context, (Context) i, (int) arrayList);
            }
        });
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0054, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        a(r10, com.tencent.smtt.sdk.c.g, new java.util.ArrayList());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0068, code lost:
        com.tencent.smtt.sdk.a.g.a().c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006f, code lost:
        throw r10;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0056 */
    public void a(Context context) {
        if (!this.k) {
            this.k = true;
            g a2 = g.a();
            if (!a2.b()) {
                a2.a(context);
                long b2 = g.a().b(context, "emergence_timestamp");
                long b3 = g.a().b(context, "emergence_req_interval");
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - b2 > Math.min(Math.max(this.i, b3), this.j)) {
                    g.a().a(context, "emergence_timestamp", currentTimeMillis);
                    b(context);
                } else {
                    a(context, c, new ArrayList());
                }
                g.a().c();
                return;
            }
            a(context, f, new ArrayList());
        }
    }

    public void a(Context context, Integer num, Map<Integer, String> map) {
        if (this.l != null) {
            TbsLog.e(a, "Dispatch emergency commands on tbs shell");
            this.l.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.e(a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
        TbsLog.e(a, "Dispatch emergency commands on tbs extension");
        QbSdk.a(context, num, map);
    }

    public void a(DexLoader dexLoader) {
        this.l = dexLoader;
    }
}
