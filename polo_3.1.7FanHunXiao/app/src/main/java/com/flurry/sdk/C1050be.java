package com.flurry.sdk;

import com.flurry.android.FlurryAgent;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: com.flurry.sdk.be */
/* loaded from: classes.dex */
public final class C1050be {

    /* renamed from: b */
    public static boolean f2376b = false;

    /* renamed from: c */
    public static boolean f2377c = false;

    /* renamed from: d */
    public static C1050be f2378d;

    /* renamed from: a */
    public int f2379a = 0;

    /* renamed from: com.flurry.sdk.be$a */
    /* loaded from: classes.dex */
    public static class C1051a {

        /* renamed from: a */
        public int f2380a = 0;

        /* renamed from: b */
        public Set<EnumC1395jo> f2381b = new TreeSet();

        /* renamed from: c */
        public int f2382c = 0;
    }

    /* renamed from: com.flurry.sdk.be$b */
    /* loaded from: classes.dex */
    public enum EnumC1052b {
        UNKNOWN(0),
        SUCCEED(1),
        IOEXCEPTION(2),
        EOF(3),
        PAYLOAD_ERROR(4),
        FRAME_MISSING(5);
        

        /* renamed from: g */
        public String f2390g = null;

        /* renamed from: h */
        public int f2391h = 0;

        /* renamed from: i */
        public int f2392i = 0;

        /* renamed from: j */
        public List<EnumC1395jo> f2393j = null;

        /* renamed from: k */
        public Set<EnumC1395jo> f2394k = null;

        /* renamed from: l */
        public final int f2395l;

        EnumC1052b(int i) {
            this.f2395l = i;
        }
    }

    /* renamed from: com.flurry.sdk.be$c */
    /* loaded from: classes.dex */
    public static class C1053c {

        /* renamed from: a */
        public int f2396a = 0;
    }

    /* renamed from: a */
    public static synchronized C1050be m19806a() {
        C1050be beVar;
        synchronized (C1050be.class) {
            if (f2378d == null) {
                f2378d = new C1050be();
            }
            beVar = f2378d;
        }
        return beVar;
    }

    /* renamed from: b */
    public final void m19803b() {
        C1053c b = C1237fb.m19463a().f2810d.mo19316b();
        C1051a c = C1237fb.m19463a().f2808b.f2822a.m19423c();
        HashMap hashMap = new HashMap();
        hashMap.put("fl.invalid.payload.count", String.valueOf(this.f2379a));
        hashMap.put("fl.payload.queue.size", String.valueOf(b.f2396a));
        hashMap.put("fl.drop.frame.count", String.valueOf(c.f2380a));
        hashMap.put("fl.drop.frame.types", String.valueOf(c.f2381b));
        hashMap.put("fl.auto.end.timed.events", String.valueOf(c.f2382c));
        this.f2379a = 0;
        b.f2396a = 0;
        c.f2380a = 0;
        c.f2381b.clear();
        c.f2382c = 0;
        m19804a("Flurry.SDKReport.SessionSummary", hashMap);
    }

    /* renamed from: a */
    public static void m19804a(String str, Map<String, String> map) {
        if (f2377c) {
            FlurryAgent.logEvent(str, map);
            C1150cy.m19609a(4, "SDKLogManager", "Log SDK events: " + str + " with " + map);
            if ("Flurry.SDKReport.DropFrame".equals(str)) {
                String str2 = map.get("fl.drop.reason");
                if (AbstractC1272fu.f2876b.f2884a.f2896j.equals(str2) || AbstractC1272fu.f2878d.f2884a.f2896j.equals(str2)) {
                    f2377c = false;
                    f2376b = false;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m19805a(String str, String str2, Throwable th) {
        FlurryAgent.onError(str, str2, th, Collections.emptyMap());
        C1150cy.m19609a(4, "SDKLogManager", "Log SDK internal errors. " + str2 + "SDKLogManager");
    }

    /* renamed from: b */
    public static void m19802b(String str, Map<String, String> map) {
        if (f2376b) {
            FlurryAgent.logEvent(str, map);
            C1150cy.m19609a(4, "SDKLogManager", "Log SDK internal events. " + str + "SDKLogManager");
        }
    }
}
