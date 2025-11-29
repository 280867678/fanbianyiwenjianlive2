package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.p058a.C3708b;
import com.tencent.smtt.sdk.p058a.C3709c;
import com.tencent.smtt.sdk.p058a.C3710d;
import com.tencent.smtt.sdk.p058a.C3711e;
import com.tencent.smtt.sdk.p058a.C3716g;
import com.tencent.smtt.utils.C3789b;
import com.tencent.smtt.utils.C3820m;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.c */
/* loaded from: classes2.dex */
public class C3718c {

    /* renamed from: a */
    public static String f11105a = "EmergencyManager";

    /* renamed from: b */
    public static int f11106b = 0;

    /* renamed from: c */
    public static int f11107c = 1;

    /* renamed from: d */
    public static int f11108d = 2;

    /* renamed from: e */
    public static int f11109e = 3;

    /* renamed from: f */
    public static int f11110f = 4;

    /* renamed from: g */
    public static int f11111g = 5;

    /* renamed from: h */
    public static C3718c f11112h;

    /* renamed from: i */
    public long f11113i = 60000;

    /* renamed from: j */
    public long f11114j = 86400000;

    /* renamed from: k */
    public boolean f11115k = false;

    /* renamed from: l */
    public DexLoader f11116l;

    /* renamed from: a */
    public static synchronized C3718c m11784a() {
        C3718c cVar;
        synchronized (C3718c.class) {
            if (f11112h == null) {
                f11112h = new C3718c();
            }
            cVar = f11112h;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11782a(Context context, int i, List<C3708b> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C3716g a = C3716g.m11796a();
        List<String> a2 = a.m11794a(context, "emergence_ids");
        HashSet hashSet = new HashSet();
        if (a2 != null && !a2.isEmpty()) {
            for (String str : a2) {
                String[] a3 = C3716g.m11790a(str);
                if (a3 != null && a3.length == 2) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a3[0])));
                }
            }
        }
        for (C3708b bVar : list) {
            int b = bVar.m11819b();
            int a4 = bVar.m11821a();
            if (!hashSet.contains(Integer.valueOf(a4)) && !bVar.m11816e()) {
                linkedHashMap.put(Integer.valueOf(b), bVar.m11818c());
                a.m11792a(context, "emergence_ids", C3716g.m11789a(new String[]{String.valueOf(a4), String.valueOf(bVar.m11817d())}));
            }
        }
        C3721e.m11770a().m11768a(i, linkedHashMap);
        m11781a(context, Integer.valueOf(i), linkedHashMap);
    }

    /* renamed from: b */
    private void m11777b(final Context context) {
        String[] a;
        C3709c cVar = new C3709c();
        cVar.m11813a(C3789b.m11313a(context));
        cVar.m11811b(C3789b.m11301c(context));
        cVar.m11814a(Integer.valueOf(C3789b.m11304b(context)));
        cVar.m11810c(C3789b.m11314a());
        ArrayList arrayList = new ArrayList();
        for (String str : C3716g.m11796a().m11794a(context, "emergence_ids")) {
            try {
                if (!TextUtils.isEmpty(str) && (a = C3716g.m11790a(str)) != null && a.length == 2) {
                    int parseInt = Integer.parseInt(a[0]);
                    if (System.currentTimeMillis() < Long.parseLong(a[1])) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        cVar.m11812a(arrayList);
        new C3711e(context, C3820m.m11215a(context).m11209g(), cVar.m11815a()).m11804a(new C3711e.AbstractC3714a() { // from class: com.tencent.smtt.sdk.c.1
            @Override // com.tencent.smtt.sdk.p058a.C3711e.AbstractC3714a
            /* renamed from: a */
            public void mo11774a(String str2) {
                C3718c cVar2;
                ArrayList arrayList2;
                int i;
                Context context2;
                C3710d a2 = C3710d.m11808a(str2);
                if (a2 == null || a2.m11809a() != 0) {
                    cVar2 = C3718c.this;
                    context2 = context;
                    i = C3718c.f11109e;
                    arrayList2 = new ArrayList();
                } else {
                    C3716g.m11796a().m11793a(context, "emergence_req_interval", a2.m11807b());
                    List<C3708b> c = a2.m11806c();
                    if (c != null) {
                        C3718c.this.m11782a(context, C3718c.f11106b, c);
                        return;
                    }
                    cVar2 = C3718c.this;
                    context2 = context;
                    i = C3718c.f11108d;
                    arrayList2 = new ArrayList();
                }
                cVar2.m11782a(context2, i, arrayList2);
            }
        });
    }

    /* renamed from: a */
    public void m11783a(Context context) {
        if (!this.f11115k) {
            this.f11115k = true;
            C3716g a = C3716g.m11796a();
            if (!a.m11788b()) {
                a.m11795a(context);
                try {
                    try {
                        long b = C3716g.m11796a().m11786b(context, "emergence_timestamp");
                        long b2 = C3716g.m11796a().m11786b(context, "emergence_req_interval");
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - b > Math.min(Math.max(this.f11113i, b2), this.f11114j)) {
                            C3716g.m11796a().m11793a(context, "emergence_timestamp", currentTimeMillis);
                            m11777b(context);
                        } else {
                            m11782a(context, f11107c, new ArrayList());
                        }
                    } catch (Exception unused) {
                        m11782a(context, f11111g, new ArrayList());
                    }
                } finally {
                    C3716g.m11796a().m11785c();
                }
            } else {
                m11782a(context, f11110f, new ArrayList());
            }
        }
    }

    /* renamed from: a */
    public void m11781a(Context context, Integer num, Map<Integer, String> map) {
        if (this.f11116l != null) {
            TbsLog.m11336e(f11105a, "Dispatch emergency commands on tbs shell");
            this.f11116l.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.m11336e(f11105a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
        TbsLog.m11336e(f11105a, "Dispatch emergency commands on tbs extension");
        QbSdk.m11979a(context, num, map);
    }

    /* renamed from: a */
    public void m11780a(DexLoader dexLoader) {
        this.f11116l = dexLoader;
    }
}
