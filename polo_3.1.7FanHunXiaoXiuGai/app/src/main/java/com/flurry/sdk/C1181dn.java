package com.flurry.sdk;

import android.app.Activity;
import android.view.ViewTreeObserver;
import com.flurry.android.FlurryAgent;
import com.flurry.sdk.C1175dk;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.dn */
/* loaded from: classes.dex */
public final class C1181dn {

    /* renamed from: h */
    public static C1181dn f2729h;

    /* renamed from: a */
    public C1167dh f2730a;

    /* renamed from: i */
    public C1175dk.AbstractC1177a f2737i;

    /* renamed from: c */
    public boolean f2732c = false;

    /* renamed from: d */
    public long f2733d = 0;

    /* renamed from: e */
    public long f2734e = 0;

    /* renamed from: f */
    public int f2735f = 0;

    /* renamed from: g */
    public boolean f2736g = false;

    /* renamed from: b */
    public Map<String, C1167dh> f2731b = new HashMap();

    /* renamed from: a */
    public static synchronized C1181dn m19532a() {
        C1181dn dnVar;
        synchronized (C1181dn.class) {
            if (f2729h == null) {
                f2729h = new C1181dn();
            }
            dnVar = f2729h;
        }
        return dnVar;
    }

    /* renamed from: b */
    public final void m19530b() {
        if (this.f2737i == null) {
            C1150cy.m19609a(3, "ScreenTimeMonitor", "Register Screen Time metrics.");
            long nanoTime = System.nanoTime();
            this.f2734e = nanoTime;
            this.f2733d = nanoTime;
            this.f2737i = new C1175dk.AbstractC1177a() { // from class: com.flurry.sdk.dn.1
                @Override // com.flurry.sdk.C1175dk.AbstractC1177a
                /* renamed from: a */
                public final void mo19528a(final Activity activity) {
                    C1150cy.m19609a(3, "ScreenTimeMonitor", "onActivityStarted for activity: " + activity.toString());
                    C1181dn dnVar = C1181dn.this;
                    C1167dh dhVar = dnVar.f2730a;
                    dnVar.f2730a = new C1167dh(activity.getClass().getSimpleName(), dhVar == null ? null : dhVar.f2680b);
                    C1181dn.this.f2731b.put(activity.toString(), C1181dn.this.f2730a);
                    C1181dn dnVar2 = C1181dn.this;
                    int i = dnVar2.f2735f + 1;
                    dnVar2.f2735f = i;
                    if (i == 1 && !dnVar2.f2736g) {
                        C1150cy.m19609a(3, "ScreenTimeMonitor", "onForeground for activity: " + activity.toString());
                        long nanoTime2 = System.nanoTime();
                        C1181dn dnVar3 = C1181dn.this;
                        double d = nanoTime2 - dnVar3.f2734e;
                        Double.isNaN(d);
                        long j = (long) (d / 1000000.0d);
                        dnVar3.f2734e = nanoTime2;
                        dnVar3.f2733d = nanoTime2;
                        if (dnVar3.f2732c) {
                            C1181dn.m19531a("fl.background.time", activity.getClass().getSimpleName(), j);
                        }
                    }
                    activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.flurry.sdk.dn.1.1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            C1167dh dhVar2;
                            activity.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            C1181dn dnVar4 = C1181dn.this;
                            if (dnVar4.f2732c && (dhVar2 = dnVar4.f2730a) != null) {
                                double nanoTime3 = System.nanoTime() - C1181dn.this.f2733d;
                                Double.isNaN(nanoTime3);
                                dhVar2.f2686h = (long) (nanoTime3 / 1000000.0d);
                                C1150cy.m19609a(3, "ScreenTimeMonitor", "Start timed event for activity: " + C1181dn.this.f2730a.f2680b);
                                C1167dh dhVar3 = C1181dn.this.f2730a;
                                if (!dhVar3.f2684f) {
                                    C1150cy.m19609a(4, "ActivityScreenData", "Start timed activity event: " + dhVar3.f2680b);
                                    String str = dhVar3.f2679a;
                                    String str2 = dhVar3.f2681c;
                                    if (str2 != null) {
                                        dhVar3.f2683e.put("fl.previous.screen", str2);
                                    }
                                    dhVar3.f2683e.put("fl.current.screen", dhVar3.f2680b);
                                    dhVar3.f2683e.put("fl.resume.time", Long.toString(dhVar3.f2685g));
                                    dhVar3.f2683e.put("fl.layout.time", Long.toString(dhVar3.f2686h));
                                    FlurryAgent.logEvent(str, dhVar3.f2683e, true);
                                    dhVar3.f2684f = true;
                                }
                            }
                        }
                    });
                }

                @Override // com.flurry.sdk.C1175dk.AbstractC1177a
                /* renamed from: b */
                public final void mo19527b(Activity activity) {
                    C1167dh dhVar;
                    C1181dn dnVar = C1181dn.this;
                    if (dnVar.f2732c && (dhVar = dnVar.f2730a) != null) {
                        double nanoTime2 = System.nanoTime() - C1181dn.this.f2733d;
                        Double.isNaN(nanoTime2);
                        dhVar.f2685g = (long) (nanoTime2 / 1000000.0d);
                    }
                }

                @Override // com.flurry.sdk.C1175dk.AbstractC1177a
                /* renamed from: c */
                public final void mo19526c(Activity activity) {
                    C1167dh remove = C1181dn.this.f2731b.remove(activity.toString());
                    C1181dn.this.f2736g = activity.isChangingConfigurations();
                    C1181dn dnVar = C1181dn.this;
                    int i = dnVar.f2735f - 1;
                    dnVar.f2735f = i;
                    if (i == 0 && !dnVar.f2736g) {
                        C1150cy.m19609a(3, "ScreenTimeMonitor", "onBackground for activity: " + activity.toString());
                        long nanoTime2 = System.nanoTime();
                        C1181dn dnVar2 = C1181dn.this;
                        double d = nanoTime2 - dnVar2.f2734e;
                        Double.isNaN(d);
                        long j = (long) (d / 1000000.0d);
                        dnVar2.f2734e = nanoTime2;
                        if (dnVar2.f2732c) {
                            C1181dn.m19531a("fl.foreground.time", activity.getClass().getSimpleName(), j);
                        }
                    }
                    if (C1181dn.this.f2732c && remove != null) {
                        C1150cy.m19609a(3, "ScreenTimeMonitor", "End timed event: " + remove.f2680b);
                        if (remove.f2684f) {
                            C1150cy.m19609a(4, "ActivityScreenData", "End timed activity event: " + remove.f2680b);
                            String str = remove.f2679a;
                            double nanoTime3 = (double) (System.nanoTime() - remove.f2682d);
                            Double.isNaN(nanoTime3);
                            remove.f2683e.put("fl.duration", Long.toString((long) (nanoTime3 / 1000000.0d)));
                            FlurryAgent.endTimedEvent(str, remove.f2683e);
                            remove.f2684f = false;
                        }
                    }
                }

                @Override // com.flurry.sdk.C1175dk.AbstractC1177a
                /* renamed from: a */
                public final void mo19529a() {
                    C1181dn.this.f2733d = System.nanoTime();
                }
            };
            C1175dk.m19546a().m19544a(this.f2737i);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m19531a(String str, String str2, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.current.screen", str2);
        hashMap.put(str, Long.toString(j));
        FlurryAgent.logEvent("Flurry.ForegroundTime", hashMap);
    }
}
