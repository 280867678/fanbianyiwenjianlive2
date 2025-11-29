package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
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

/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static String f7028a = "EmergencyManager";

    /* renamed from: b  reason: collision with root package name */
    public static int f7029b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static int f7030c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static int f7031d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static int f7032e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static int f7033f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static int f7034g = 5;

    /* renamed from: h  reason: collision with root package name */
    public static c f7035h;

    /* renamed from: i  reason: collision with root package name */
    public long f7036i = 60000;
    public long j = 86400000;
    public boolean k = false;
    public DexLoader l;

    public static synchronized c a() {
        c cVar;
        synchronized (c.class) {
            if (f7035h == null) {
                f7035h = new c();
            }
            cVar = f7035h;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, int i2, List<b> list) {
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
        new e(context, m.a(context).g(), cVar.a()).a(new e.a() { // from class: com.tencent.smtt.sdk.c.1
            @Override // com.tencent.smtt.sdk.a.e.a
            public void a(String str2) {
                c cVar2;
                ArrayList arrayList2;
                int i2;
                Context context2;
                d a3 = d.a(str2);
                if (a3 == null || a3.a() != 0) {
                    cVar2 = c.this;
                    context2 = context;
                    i2 = c.f7032e;
                    arrayList2 = new ArrayList();
                } else {
                    g.a().a(context, "emergence_req_interval", a3.b());
                    List<b> c2 = a3.c();
                    if (c2 != null) {
                        c.this.a(context, c.f7029b, c2);
                        return;
                    }
                    cVar2 = c.this;
                    context2 = context;
                    i2 = c.f7031d;
                    arrayList2 = new ArrayList();
                }
                cVar2.a(context2, i2, arrayList2);
            }
        });
    }

    public void a(Context context) {
        if (!this.k) {
            this.k = true;
            g a2 = g.a();
            if (!a2.b()) {
                a2.a(context);
                try {
                    try {
                        long b2 = g.a().b(context, "emergence_timestamp");
                        long b3 = g.a().b(context, "emergence_req_interval");
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - b2 > Math.min(Math.max(this.f7036i, b3), this.j)) {
                            g.a().a(context, "emergence_timestamp", currentTimeMillis);
                            b(context);
                        } else {
                            a(context, f7030c, new ArrayList());
                        }
                    } catch (Exception unused) {
                        a(context, f7034g, new ArrayList());
                    }
                } finally {
                    g.a().c();
                }
            } else {
                a(context, f7033f, new ArrayList());
            }
        }
    }

    public void a(Context context, Integer num, Map<Integer, String> map) {
        if (this.l != null) {
            TbsLog.e(f7028a, "Dispatch emergency commands on tbs shell");
            this.l.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.e(f7028a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
        TbsLog.e(f7028a, "Dispatch emergency commands on tbs extension");
        QbSdk.a(context, num, map);
    }

    public void a(DexLoader dexLoader) {
        this.l = dexLoader;
    }
}
