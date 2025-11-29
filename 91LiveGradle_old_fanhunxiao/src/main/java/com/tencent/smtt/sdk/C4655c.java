package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.p106a.C4645b;
import com.tencent.smtt.sdk.p106a.C4646c;
import com.tencent.smtt.sdk.p106a.C4647d;
import com.tencent.smtt.sdk.p106a.C4648e;
import com.tencent.smtt.sdk.p106a.C4653g;
import com.tencent.smtt.utils.C4726b;
import com.tencent.smtt.utils.C4757m;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.c */
public class C4655c {

    /* renamed from: a */
    private static String f2450a = "EmergencyManager";

    /* renamed from: b */
    private static int f2451b = 0;

    /* renamed from: c */
    private static int f2452c = 1;

    /* renamed from: d */
    private static int f2453d = 2;

    /* renamed from: e */
    private static int f2454e = 3;

    /* renamed from: f */
    private static int f2455f = 4;

    /* renamed from: g */
    private static int f2456g = 5;

    /* renamed from: h */
    private static C4655c f2457h;

    /* renamed from: i */
    private long f2458i = 60000;

    /* renamed from: j */
    private long f2459j = 86400000;

    /* renamed from: k */
    private boolean f2460k = false;

    /* renamed from: l */
    private DexLoader f2461l;

    private C4655c() {
    }

    /* renamed from: a */
    public static synchronized C4655c m2521a() {
        C4655c cVar;
        synchronized (C4655c.class) {
            if (f2457h == null) {
                f2457h = new C4655c();
            }
            cVar = f2457h;
        }
        return cVar;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: a */
    private void m2522a(Context context, int i, List<C4645b> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C4653g a = C4653g.m2509a();
        List<String> a2 = a.mo52289a(context, "emergence_ids");
        HashSet hashSet = new HashSet();
        if (a2 != null && !a2.isEmpty()) {
            for (String str : a2) {
                String[] a3 = C4653g.m2511a(str);
                if (a3 != null && a3.length == 2) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a3[0])));
                }
            }
        }
        for (C4645b bVar : list) {
            int b = bVar.mo52268b();
            int a4 = bVar.mo52267a();
            if (!hashSet.contains(Integer.valueOf(a4)) && !bVar.mo52271e()) {
                linkedHashMap.put(Integer.valueOf(b), bVar.mo52269c());
                a.mo52292a(context, "emergence_ids", C4653g.m2510a(new String[]{String.valueOf(a4), String.valueOf(bVar.mo52270d())}));
            }
        }
        C4658e.m2535a().mo52301a(i, linkedHashMap);
        mo52298a(context, Integer.valueOf(i), linkedHashMap);
    }

    /* renamed from: b */
    private void m2525b(final Context context) {
        String[] a;
        C4646c cVar = new C4646c();
        cVar.mo52275a(C4726b.m2996a(context));
        cVar.mo52277b(C4726b.m3008c(context));
        cVar.mo52274a(Integer.valueOf(C4726b.m3004b(context)));
        cVar.mo52278c(C4726b.m2995a());
        ArrayList arrayList = new ArrayList();
        for (String str : C4653g.m2509a().mo52289a(context, "emergence_ids")) {
            try {
                if (!TextUtils.isEmpty(str) && (a = C4653g.m2511a(str)) != null && a.length == 2) {
                    int parseInt = Integer.parseInt(a[0]);
                    if (System.currentTimeMillis() < Long.parseLong(a[1])) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        cVar.mo52276a(arrayList);
        new C4648e(context, C4757m.m3105a(context).mo52643g(), cVar.mo52273a()).mo52283a(new C4648e.AbstractC4651a() {
            /* class com.tencent.smtt.sdk.C4655c.C46561 */

            @Override // com.tencent.smtt.sdk.p106a.C4648e.AbstractC4651a
            /* renamed from: a */
            public void mo52286a(String str) {
                C4655c cVar;
                ArrayList arrayList;
                int i;
                Context context;
                C4647d a = C4647d.m2495a(str);
                if (a == null || a.mo52279a() != 0) {
                    cVar = C4655c.this;
                    context = context;
                    i = C4655c.f2454e;
                    arrayList = new ArrayList();
                } else {
                    C4653g.m2509a().mo52291a(context, "emergence_req_interval", a.mo52280b());
                    List<C4645b> c = a.mo52281c();
                    if (c != null) {
                        C4655c.this.m2522a((C4655c) context, (Context) C4655c.f2451b, (int) c);
                        return;
                    }
                    cVar = C4655c.this;
                    context = context;
                    i = C4655c.f2453d;
                    arrayList = new ArrayList();
                }
                cVar.m2522a((C4655c) context, (Context) i, (int) arrayList);
            }
        });
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:11|12) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0056, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        m2522a(r10, com.tencent.smtt.sdk.C4655c.f2456g, new java.util.ArrayList());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x006a, code lost:
        com.tencent.smtt.sdk.p106a.C4653g.m2509a().mo52296c();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0071, code lost:
        throw r10;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0058 */
    /* renamed from: a */
    public void mo52297a(Context context) {
        if (!this.f2460k) {
            this.f2460k = true;
            C4653g a = C4653g.m2509a();
            if (!a.mo52295b()) {
                a.mo52290a(context);
                long b = C4653g.m2509a().mo52294b(context, "emergence_timestamp");
                long b2 = C4653g.m2509a().mo52294b(context, "emergence_req_interval");
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - b > Math.min(Math.max(this.f2458i, b2), this.f2459j)) {
                    C4653g.m2509a().mo52291a(context, "emergence_timestamp", currentTimeMillis);
                    m2525b(context);
                } else {
                    m2522a(context, f2452c, new ArrayList());
                }
                C4653g.m2509a().mo52296c();
                return;
            }
            m2522a(context, f2455f, new ArrayList());
        }
    }

    /* renamed from: a */
    public void mo52298a(Context context, Integer num, Map<Integer, String> map) {
        if (this.f2461l != null) {
            TbsLog.m2973e(f2450a, "Dispatch emergency commands on tbs shell");
            this.f2461l.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.m2973e(f2450a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
        TbsLog.m2973e(f2450a, "Dispatch emergency commands on tbs extension");
        QbSdk.m2320a(context, num, map);
    }

    /* renamed from: a */
    public void mo52299a(DexLoader dexLoader) {
        this.f2461l = dexLoader;
    }
}
