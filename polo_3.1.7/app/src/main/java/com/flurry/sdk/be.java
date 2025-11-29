package com.flurry.sdk;

import com.flurry.android.FlurryAgent;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class be {

    /* renamed from: b  reason: collision with root package name */
    public static boolean f1608b = false;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1609c = false;

    /* renamed from: d  reason: collision with root package name */
    public static be f1610d;

    /* renamed from: a  reason: collision with root package name */
    public int f1611a = 0;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f1612a = 0;

        /* renamed from: b  reason: collision with root package name */
        public Set<jo> f1613b = new TreeSet();

        /* renamed from: c  reason: collision with root package name */
        public int f1614c = 0;
    }

    /* loaded from: classes.dex */
    public enum b {
        UNKNOWN(0),
        SUCCEED(1),
        IOEXCEPTION(2),
        EOF(3),
        PAYLOAD_ERROR(4),
        FRAME_MISSING(5);
        

        /* renamed from: g  reason: collision with root package name */
        public String f1621g = null;

        /* renamed from: h  reason: collision with root package name */
        public int f1622h = 0;

        /* renamed from: i  reason: collision with root package name */
        public int f1623i = 0;
        public List<jo> j = null;
        public Set<jo> k = null;
        public final int l;

        b(int i2) {
            this.l = i2;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public int f1624a = 0;
    }

    public static synchronized be a() {
        be beVar;
        synchronized (be.class) {
            if (f1610d == null) {
                f1610d = new be();
            }
            beVar = f1610d;
        }
        return beVar;
    }

    public final void b() {
        c b2 = fb.a().f2008d.b();
        a c2 = fb.a().f2006b.f2020a.c();
        HashMap hashMap = new HashMap();
        hashMap.put("fl.invalid.payload.count", String.valueOf(this.f1611a));
        hashMap.put("fl.payload.queue.size", String.valueOf(b2.f1624a));
        hashMap.put("fl.drop.frame.count", String.valueOf(c2.f1612a));
        hashMap.put("fl.drop.frame.types", String.valueOf(c2.f1613b));
        hashMap.put("fl.auto.end.timed.events", String.valueOf(c2.f1614c));
        this.f1611a = 0;
        b2.f1624a = 0;
        c2.f1612a = 0;
        c2.f1613b.clear();
        c2.f1614c = 0;
        a("Flurry.SDKReport.SessionSummary", hashMap);
    }

    public static void a(String str, Map<String, String> map) {
        if (f1609c) {
            FlurryAgent.logEvent(str, map);
            cy.a(4, "SDKLogManager", "Log SDK events: " + str + " with " + map);
            if ("Flurry.SDKReport.DropFrame".equals(str)) {
                String str2 = map.get("fl.drop.reason");
                if (fu.f2070b.f2078a.j.equals(str2) || fu.f2072d.f2078a.j.equals(str2)) {
                    f1609c = false;
                    f1608b = false;
                }
            }
        }
    }

    public static void a(String str, String str2, Throwable th) {
        FlurryAgent.onError(str, str2, th, Collections.emptyMap());
        cy.a(4, "SDKLogManager", "Log SDK internal errors. " + str2 + "SDKLogManager");
    }

    public static void b(String str, Map<String, String> map) {
        if (f1608b) {
            FlurryAgent.logEvent(str, map);
            cy.a(4, "SDKLogManager", "Log SDK internal events. " + str + "SDKLogManager");
        }
    }
}
