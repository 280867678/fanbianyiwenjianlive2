package com.tencent.smtt.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.p128a.C8540b;
import com.tencent.smtt.sdk.p128a.C8541c;
import com.tencent.smtt.sdk.p128a.C8542d;
import com.tencent.smtt.sdk.p128a.C8543e;
import com.tencent.smtt.sdk.p128a.C8548g;
import com.tencent.smtt.utils.C8621b;
import com.tencent.smtt.utils.C8652m;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.smtt.sdk.c */
/* loaded from: classes12.dex */
public class C8550c {

    /* renamed from: a */
    private static String f3702a = "EmergencyManager";

    /* renamed from: b */
    private static int f3703b = 0;

    /* renamed from: c */
    private static int f3704c = 1;

    /* renamed from: d */
    private static int f3705d = 2;

    /* renamed from: e */
    private static int f3706e = 3;

    /* renamed from: f */
    private static int f3707f = 4;

    /* renamed from: g */
    private static int f3708g = 5;

    /* renamed from: h */
    private static C8550c f3709h;

    /* renamed from: i */
    private long f3710i = 60000;

    /* renamed from: j */
    private long f3711j = DateUtils.ONE_DAY_MILLIONS;

    /* renamed from: k */
    private boolean f3712k = false;

    /* renamed from: l */
    private DexLoader f3713l;

    private C8550c() {
    }

    /* renamed from: a */
    public static synchronized C8550c m971a() {
        C8550c cVar;
        synchronized (C8550c.class) {
            if (f3709h == null) {
                f3709h = new C8550c();
            }
            cVar = f3709h;
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m969a(Context context, int i, List<C8540b> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C8548g a = C8548g.m983a();
        List<String> a2 = a.m981a(context, "emergence_ids");
        HashSet hashSet = new HashSet();
        if (a2 != null && !a2.isEmpty()) {
            for (String str : a2) {
                String[] a3 = C8548g.m977a(str);
                if (a3 != null && a3.length == 2) {
                    hashSet.add(Integer.valueOf(Integer.parseInt(a3[0])));
                }
            }
        }
        for (C8540b bVar : list) {
            int b = bVar.m1006b();
            int a4 = bVar.m1008a();
            if (!hashSet.contains(Integer.valueOf(a4)) && !bVar.m1003e()) {
                linkedHashMap.put(Integer.valueOf(b), bVar.m1005c());
                a.m979a(context, "emergence_ids", C8548g.m976a(new String[]{String.valueOf(a4), String.valueOf(bVar.m1004d())}));
            }
        }
        C8553e.m957a().m955a(i, linkedHashMap);
        m968a(context, Integer.valueOf(i), linkedHashMap);
    }

    /* renamed from: b */
    private void m964b(final Context context) {
        String[] a;
        C8541c cVar = new C8541c();
        cVar.m1000a(C8621b.m500a(context));
        cVar.m998b(C8621b.m488c(context));
        cVar.m1001a(Integer.valueOf(C8621b.m491b(context)));
        cVar.m997c(C8621b.m501a());
        ArrayList arrayList = new ArrayList();
        for (String str : C8548g.m983a().m981a(context, "emergence_ids")) {
            try {
                if (!TextUtils.isEmpty(str) && (a = C8548g.m977a(str)) != null && a.length == 2) {
                    int parseInt = Integer.parseInt(a[0]);
                    if (System.currentTimeMillis() < Long.parseLong(a[1])) {
                        arrayList.add(Integer.valueOf(parseInt));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        cVar.m999a(arrayList);
        new C8543e(context, C8652m.m402a(context).m396g(), cVar.m1002a()).m991a(new C8543e.AbstractC8546a() { // from class: com.tencent.smtt.sdk.c.1
            @Override // com.tencent.smtt.sdk.p128a.C8543e.AbstractC8546a
            /* renamed from: a */
            public void mo961a(String str2) {
                C8550c cVar2;
                ArrayList arrayList2;
                int i;
                Context context2;
                C8542d a2 = C8542d.m995a(str2);
                if (a2 == null || a2.m996a() != 0) {
                    cVar2 = C8550c.this;
                    context2 = context;
                    i = C8550c.f3706e;
                    arrayList2 = new ArrayList();
                } else {
                    C8548g.m983a().m980a(context, "emergence_req_interval", a2.m994b());
                    List<C8540b> c = a2.m993c();
                    if (c != null) {
                        C8550c.this.m969a(context, C8550c.f3703b, c);
                        return;
                    }
                    cVar2 = C8550c.this;
                    context2 = context;
                    i = C8550c.f3705d;
                    arrayList2 = new ArrayList();
                }
                cVar2.m969a(context2, i, arrayList2);
            }
        });
    }

    /* renamed from: a */
    public void m970a(Context context) {
        if (!this.f3712k) {
            this.f3712k = true;
            C8548g a = C8548g.m983a();
            if (!a.m975b()) {
                a.m982a(context);
                try {
                    try {
                        long b = C8548g.m983a().m973b(context, "emergence_timestamp");
                        long b2 = C8548g.m983a().m973b(context, "emergence_req_interval");
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - b > Math.min(Math.max(this.f3710i, b2), this.f3711j)) {
                            C8548g.m983a().m980a(context, "emergence_timestamp", currentTimeMillis);
                            m964b(context);
                        } else {
                            m969a(context, f3704c, new ArrayList());
                        }
                    } catch (Exception unused) {
                        m969a(context, f3708g, new ArrayList());
                    }
                } finally {
                    C8548g.m983a().m972c();
                }
            } else {
                m969a(context, f3707f, new ArrayList());
            }
        }
    }

    /* renamed from: a */
    public void m968a(Context context, Integer num, Map<Integer, String> map) {
        if (this.f3713l != null) {
            TbsLog.m523e(f3702a, "Dispatch emergency commands on tbs shell");
            this.f3713l.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "dispatchEmergencyCommand", new Class[]{Integer.class, Map.class}, num, map);
        } else {
            TbsLog.m523e(f3702a, "Dex loader is null, cancel commands dispatching of tbs shell");
        }
        TbsLog.m523e(f3702a, "Dispatch emergency commands on tbs extension");
        QbSdk.m1166a(context, num, map);
    }

    /* renamed from: a */
    public void m967a(DexLoader dexLoader) {
        this.f3713l = dexLoader;
    }
}
