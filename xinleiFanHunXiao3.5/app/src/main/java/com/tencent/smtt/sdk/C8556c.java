package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.p128a.C8546b;
import com.tencent.smtt.sdk.p128a.C8547c;
import com.tencent.smtt.sdk.p128a.C8548d;
import com.tencent.smtt.sdk.p128a.C8549e;
import com.tencent.smtt.sdk.p128a.C8554g;
import com.tencent.smtt.utils.C8627b;
import com.tencent.smtt.utils.C8658m;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.c */
/* loaded from: classes9.dex */
public class C8556c {

    /* renamed from: a */
    private static String f3700a = "EmergencyManager";

    /* renamed from: b */
    private static int f3701b = 0;

    /* renamed from: c */
    private static int f3702c = 1;

    /* renamed from: d */
    private static int f3703d = 2;

    /* renamed from: e */
    private static int f3704e = 3;

    /* renamed from: f */
    private static int f3705f = 4;

    /* renamed from: g */
    private static int f3706g = 5;

    /* renamed from: h */
    private static C8556c f3707h;

    /* renamed from: i */
    private long f3708i = 60000;

    /* renamed from: j */
    private long f3709j = DateUtils.ONE_DAY_MILLIONS;

    /* renamed from: k */
    private boolean f3710k = false;

    /* renamed from: l */
    private DexLoader f3711l;

    private C8556c() {
    }

    /* renamed from: a */
    public static synchronized C8556c m844a() {
        C8556c cVar;
        synchronized (C8556c.class) {
            if (f3707h == null) {
                f3707h = new C8556c();
            }
            cVar = f3707h;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m842a(Context context, int i, List<C8546b> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C8554g a = C8554g.m856a();
        List<String> a2 = a.m854a(context, "emergence_ids");
        HashSet hashSet = new HashSet();
        if (a2 != null && !a2.isEmpty()) {
            for (String str : a2) {
                String[] a3 = C8554g.m850a(str);
                if (a3 != null && a3.length == 2) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a3[0])));
                }
            }
        }
        for (C8546b bVar : list) {
            int b = bVar.m879b();
            int a4 = bVar.m881a();
            if (!hashSet.contains(Integer.valueOf(a4)) && !bVar.m876e()) {
                linkedHashMap.put(Integer.valueOf(b), bVar.m878c());
                a.m852a(context, "emergence_ids", C8554g.m849a(new String[]{String.valueOf(a4), String.valueOf(bVar.m877d())}));
            }
        }
        C8559e.m830a().m828a(i, linkedHashMap);
        m841a(context, Integer.valueOf(i), linkedHashMap);
    }

    /* renamed from: b */
    private void m837b(final Context context) {
        String[] a;
        C8547c cVar = new C8547c();
        cVar.m873a(C8627b.m373a(context));
        cVar.m871b(C8627b.m361c(context));
        cVar.m874a(Integer.valueOf(C8627b.m364b(context)));
        cVar.m870c(C8627b.m374a());
        ArrayList arrayList = new ArrayList();
        for (String str : C8554g.m856a().m854a(context, "emergence_ids")) {
            try {
                if (!TextUtils.isEmpty(str) && (a = C8554g.m850a(str)) != null && a.length == 2) {
                    int parseInt = Integer.parseInt(a[0]);
                    if (System.currentTimeMillis() < Long.parseLong(a[1])) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        cVar.m872a(arrayList);
        new C8549e(context, C8658m.m275a(context).m269g(), cVar.m875a()).m864a(new C8549e.AbstractC8552a() { // from class: com.tencent.smtt.sdk.c.1
            @Override // com.tencent.smtt.sdk.p128a.C8549e.AbstractC8552a
            /* renamed from: a */
            public void mo834a(String str2) {
                C8556c cVar2;
                ArrayList arrayList2;
                int i;
                Context context2;
                C8548d a2 = C8548d.m868a(str2);
                if (a2 == null || a2.m869a() != 0) {
                    cVar2 = C8556c.this;
                    context2 = context;
                    i = C8556c.f3704e;
                    arrayList2 = new ArrayList();
                } else {
                    C8554g.m856a().m853a(context, "emergence_req_interval", a2.m867b());
                    List<C8546b> c = a2.m866c();
                    if (c != null) {
                        C8556c.this.m842a(context, C8556c.f3701b, c);
                        return;
                    }
                    cVar2 = C8556c.this;
                    context2 = context;
                    i = C8556c.f3703d;
                    arrayList2 = new ArrayList();
                }
                cVar2.m842a(context2, i, arrayList2);
            }
        });
    }

    /* renamed from: a */
    public void m843a(Context context) {
        if (!this.f3710k) {
            this.f3710k = true;
            C8554g a = C8554g.m856a();
            if (!a.m848b()) {
                a.m855a(context);
                try {
                    try {
                        long b = C8554g.m856a().m846b(context, "emergence_timestamp");
                        long b2 = C8554g.m856a().m846b(context, "emergence_req_interval");
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - b > Math.min(Math.max(this.f3708i, b2), this.f3709j)) {
                            C8554g.m856a().m853a(context, "emergence_timestamp", currentTimeMillis);
                            m837b(context);
                        } else {
                            m842a(context, f3702c, new ArrayList());
                        }
                    } catch (Exception unused) {
                        m842a(context, f3706g, new ArrayList());
                    }
                } finally {
                    C8554g.m856a().m845c();
                }
            } else {
                m842a(context, f3705f, new ArrayList());
            }
        }
    }

    /* renamed from: a */
    public void m841a(Context context, Integer num, Map<Integer, String> map) {
        if (this.f3711l != null) {
            TbsLog.m396e(f3700a, "Dispatch emergency commands on tbs shell");
            this.f3711l.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.m396e(f3700a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
        TbsLog.m396e(f3700a, "Dispatch emergency commands on tbs extension");
        QbSdk.m1039a(context, num, map);
    }

    /* renamed from: a */
    public void m840a(DexLoader dexLoader) {
        this.f3711l = dexLoader;
    }
}
