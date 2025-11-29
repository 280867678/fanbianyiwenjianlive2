package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.p393a.C13184b;
import com.tencent.smtt.sdk.p393a.C13185c;
import com.tencent.smtt.sdk.p393a.C13186d;
import com.tencent.smtt.sdk.p393a.C13187e;
import com.tencent.smtt.sdk.p393a.C13192g;
import com.tencent.smtt.utils.C13265b;
import com.tencent.smtt.utils.C13296m;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.c */
/* loaded from: classes3.dex */
public class C13194c {

    /* renamed from: a */
    private static String f46157a = "EmergencyManager";

    /* renamed from: b */
    private static int f46158b = 0;

    /* renamed from: c */
    private static int f46159c = 1;

    /* renamed from: d */
    private static int f46160d = 2;

    /* renamed from: e */
    private static int f46161e = 3;

    /* renamed from: f */
    private static int f46162f = 4;

    /* renamed from: g */
    private static int f46163g = 5;

    /* renamed from: h */
    private static C13194c f46164h;

    /* renamed from: i */
    private long f46165i = 60000;

    /* renamed from: j */
    private long f46166j = 86400000;

    /* renamed from: k */
    private boolean f46167k = false;

    /* renamed from: l */
    private DexLoader f46168l;

    private C13194c() {
    }

    /* renamed from: a */
    public static synchronized C13194c m27045a() {
        C13194c cVar;
        synchronized (C13194c.class) {
            if (f46164h == null) {
                f46164h = new C13194c();
            }
            cVar = f46164h;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27043a(Context context, int i, List<C13184b> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C13192g a = C13192g.m27057a();
        List<String> a2 = a.m27055a(context, "emergence_ids");
        HashSet hashSet = new HashSet();
        if (a2 != null && !a2.isEmpty()) {
            for (String str : a2) {
                String[] a3 = C13192g.m27051a(str);
                if (a3 != null && a3.length == 2) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a3[0])));
                }
            }
        }
        for (C13184b bVar : list) {
            int b = bVar.m27080b();
            int a4 = bVar.m27082a();
            if (!hashSet.contains(Integer.valueOf(a4)) && !bVar.m27077e()) {
                linkedHashMap.put(Integer.valueOf(b), bVar.m27079c());
                a.m27053a(context, "emergence_ids", C13192g.m27050a(new String[]{String.valueOf(a4), String.valueOf(bVar.m27078d())}));
            }
        }
        C13197e.m27031a().m27029a(i, linkedHashMap);
        m27042a(context, Integer.valueOf(i), linkedHashMap);
    }

    /* renamed from: b */
    private void m27038b(final Context context) {
        String[] a;
        C13185c cVar = new C13185c();
        cVar.m27074a(C13265b.m26574a(context));
        cVar.m27072b(C13265b.m26562c(context));
        cVar.m27075a(Integer.valueOf(C13265b.m26565b(context)));
        cVar.m27071c(C13265b.m26575a());
        ArrayList arrayList = new ArrayList();
        for (String str : C13192g.m27057a().m27055a(context, "emergence_ids")) {
            try {
                if (!TextUtils.isEmpty(str) && (a = C13192g.m27051a(str)) != null && a.length == 2) {
                    int parseInt = Integer.parseInt(a[0]);
                    if (System.currentTimeMillis() < Long.parseLong(a[1])) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        cVar.m27073a(arrayList);
        new C13187e(context, C13296m.m26476a(context).m26470g(), cVar.m27076a()).m27065a(new C13187e.AbstractC13190a() { // from class: com.tencent.smtt.sdk.c.1
            @Override // com.tencent.smtt.sdk.p393a.C13187e.AbstractC13190a
            /* renamed from: a */
            public void mo27035a(String str2) {
                C13194c cVar2;
                ArrayList arrayList2;
                int i;
                Context context2;
                C13186d a2 = C13186d.m27069a(str2);
                if (a2 == null || a2.m27070a() != 0) {
                    cVar2 = C13194c.this;
                    context2 = context;
                    i = C13194c.f46161e;
                    arrayList2 = new ArrayList();
                } else {
                    C13192g.m27057a().m27054a(context, "emergence_req_interval", a2.m27068b());
                    List<C13184b> c = a2.m27067c();
                    if (c != null) {
                        C13194c.this.m27043a(context, C13194c.f46158b, c);
                        return;
                    }
                    cVar2 = C13194c.this;
                    context2 = context;
                    i = C13194c.f46160d;
                    arrayList2 = new ArrayList();
                }
                cVar2.m27043a(context2, i, arrayList2);
            }
        });
    }

    /* renamed from: a */
    public void m27044a(Context context) {
        if (!this.f46167k) {
            this.f46167k = true;
            C13192g a = C13192g.m27057a();
            if (!a.m27049b()) {
                a.m27056a(context);
                try {
                    try {
                        long b = C13192g.m27057a().m27047b(context, "emergence_timestamp");
                        long b2 = C13192g.m27057a().m27047b(context, "emergence_req_interval");
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - b > Math.min(Math.max(this.f46165i, b2), this.f46166j)) {
                            C13192g.m27057a().m27054a(context, "emergence_timestamp", currentTimeMillis);
                            m27038b(context);
                        } else {
                            m27043a(context, f46159c, new ArrayList());
                        }
                    } catch (Exception unused) {
                        m27043a(context, f46163g, new ArrayList());
                    }
                } finally {
                    C13192g.m27057a().m27046c();
                }
            } else {
                m27043a(context, f46162f, new ArrayList());
            }
        }
    }

    /* renamed from: a */
    public void m27042a(Context context, Integer num, Map<Integer, String> map) {
        if (this.f46168l != null) {
            TbsLog.m26597e(f46157a, "Dispatch emergency commands on tbs shell");
            this.f46168l.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.m26597e(f46157a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
        TbsLog.m26597e(f46157a, "Dispatch emergency commands on tbs extension");
        QbSdk.m27240a(context, num, map);
    }

    /* renamed from: a */
    public void m27041a(DexLoader dexLoader) {
        this.f46168l = dexLoader;
    }
}
