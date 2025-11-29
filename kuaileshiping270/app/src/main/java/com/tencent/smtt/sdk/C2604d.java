package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.p033a.C2590a;
import com.tencent.smtt.sdk.p033a.C2591b;
import com.tencent.smtt.sdk.p033a.C2592c;
import com.tencent.smtt.sdk.p033a.C2593d;
import com.tencent.smtt.sdk.p033a.C2594e;
import com.tencent.smtt.sdk.p033a.C2599g;
import com.tencent.smtt.utils.C2674b;
import com.tencent.smtt.utils.C2712n;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.d */
/* loaded from: classes4.dex */
public class C2604d {

    /* renamed from: a */
    public static String f1681a = "EmergencyManager";

    /* renamed from: b */
    public static int f1682b = 0;

    /* renamed from: c */
    public static int f1683c = 1;

    /* renamed from: d */
    public static int f1684d = 2;

    /* renamed from: e */
    public static int f1685e = 3;

    /* renamed from: f */
    public static int f1686f = 4;

    /* renamed from: g */
    public static int f1687g = 5;

    /* renamed from: h */
    public static C2604d f1688h;

    /* renamed from: i */
    public long f1689i = DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS;

    /* renamed from: j */
    public long f1690j = 86400000;

    /* renamed from: k */
    public boolean f1691k = false;

    /* renamed from: a */
    public static synchronized C2604d m674a() {
        C2604d dVar;
        synchronized (C2604d.class) {
            if (f1688h == null) {
                f1688h = new C2604d();
            }
            dVar = f1688h;
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m672a(Context context, int i, List<C2591b> list) {
        String str;
        StringBuilder sb;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2599g a = C2599g.m692a();
        List<String> a2 = a.m690a(context, "emergence_ids");
        HashSet hashSet = new HashSet();
        if (a2 != null && !a2.isEmpty()) {
            for (String str3 : a2) {
                String[] a3 = C2599g.m686a(str3);
                if (a3 != null && a3.length == 4) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a3[0])));
                }
            }
        }
        for (C2591b bVar : list) {
            int b = bVar.m718b();
            int a4 = bVar.m720a();
            if (hashSet.contains(Integer.valueOf(a4))) {
                str = f1681a;
                sb = new StringBuilder();
                sb.append("Command has been executed: ");
                sb.append(bVar.toString());
                str2 = ", ignored";
            } else if (bVar.m715e()) {
                str = f1681a;
                sb = new StringBuilder();
                sb.append("Command is out of date: ");
                sb.append(bVar.toString());
                sb.append(", now: ");
                str2 = C2590a.m721a(System.currentTimeMillis());
            } else {
                linkedHashMap.put(Integer.valueOf(b), bVar.m717c());
                a.m688a(context, "emergence_ids", C2599g.m685a(new String[]{String.valueOf(a4), String.valueOf(bVar.m718b()), String.valueOf(bVar.m717c()), String.valueOf(bVar.m716d())}));
            }
            sb.append(str2);
            TbsLog.m221d(str, sb.toString());
        }
        m671a(context, Integer.valueOf(i), linkedHashMap);
    }

    /* renamed from: b */
    private void m668b(final Context context) {
        String[] a;
        C2592c cVar = new C2592c();
        cVar.m712a(C2674b.m190a(context));
        cVar.m709b(C2674b.m178d(context));
        cVar.m713a(Integer.valueOf(C2674b.m181b(context)));
        cVar.m707c(C2674b.m179c(context));
        cVar.m706d("x5webview");
        cVar.m710b(Integer.valueOf(QbSdk.getTbsSdkVersion()));
        cVar.m708c(Integer.valueOf(QbSdk.getTbsVersion(context)));
        ArrayList arrayList = new ArrayList();
        for (String str : C2599g.m692a().m690a(context, "emergence_ids")) {
            try {
                if (!TextUtils.isEmpty(str) && (a = C2599g.m686a(str)) != null && a.length == 4) {
                    int parseInt = Integer.parseInt(a[0]);
                    if (System.currentTimeMillis() < Long.parseLong(a[3])) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        cVar.m711a(arrayList);
        new C2594e(context, C2712n.m80a(context).m71j(), cVar.m714a()).m700a(new C2594e.AbstractC2597a() { // from class: com.tencent.smtt.sdk.d.1
            @Override // com.tencent.smtt.sdk.p033a.C2594e.AbstractC2597a
            /* renamed from: a */
            public void mo665a(String str2) {
                C2604d dVar;
                ArrayList arrayList2;
                int i;
                Context context2;
                C2593d a2 = C2593d.m704a(str2);
                if (a2 == null || a2.m705a() != 0) {
                    dVar = C2604d.this;
                    context2 = context;
                    i = C2604d.f1685e;
                    arrayList2 = new ArrayList();
                } else {
                    C2599g.m692a().m689a(context, "emergence_req_interval", a2.m703b());
                    List<C2591b> c = a2.m702c();
                    if (c != null) {
                        C2604d.this.m672a(context, C2604d.f1682b, c);
                        return;
                    }
                    dVar = C2604d.this;
                    context2 = context;
                    i = C2604d.f1684d;
                    arrayList2 = new ArrayList();
                }
                dVar.m672a(context2, i, arrayList2);
            }
        });
    }

    /* renamed from: a */
    public void m673a(Context context) {
        if (!this.f1691k) {
            this.f1691k = true;
            C2599g a = C2599g.m692a();
            if (!a.m684b()) {
                a.m691a(context);
                try {
                    try {
                        long b = C2599g.m692a().m682b(context, "emergence_timestamp");
                        long b2 = C2599g.m692a().m682b(context, "emergence_req_interval");
                        long currentTimeMillis = System.currentTimeMillis();
                        long j = currentTimeMillis - b;
                        long min = Math.min(Math.max(this.f1689i, b2), this.f1690j);
                        if (j > min) {
                            String str = f1681a;
                            TbsLog.m221d(str, "Emergency configuration is out of date, attempt to query again, " + (j / 1000) + " seconds has past");
                            C2599g.m692a().m689a(context, "emergence_timestamp", currentTimeMillis);
                            m668b(context);
                        } else {
                            m672a(context, f1683c, new ArrayList());
                            String str2 = f1681a;
                            TbsLog.m221d(str2, "Emergency configuration is up to date, " + (j / 1000) + " seconds has past, need " + (Math.abs(j - min) / 1000) + " more seconds for an another request");
                        }
                    } catch (Exception e) {
                        m672a(context, f1687g, new ArrayList());
                        String str3 = f1681a;
                        TbsLog.m221d(str3, "Unexpected exception happened when query emergency configuration: " + e.getMessage());
                    }
                } finally {
                    C2599g.m692a().m681c();
                }
            } else {
                m672a(context, f1686f, new ArrayList());
            }
        }
    }

    /* renamed from: a */
    public void m671a(Context context, Integer num, Map<Integer, String> map) {
        C2659v a;
        C2601c.m680a().m675b(context);
        TbsLog.m218e(f1681a, "Dispatch emergency commands on tbs extension");
        QbSdk.m893a(context, num, map);
        C2608g a2 = C2608g.m657a(true);
        if (a2 != null && (a = a2.m661a()) != null) {
            DexLoader b = a.m362b();
            if (b != null) {
                TbsLog.m218e(f1681a, "Dispatch emergency commands on tbs shell");
                b.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
                return;
            }
            TbsLog.m218e(f1681a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
    }
}
