package com.flurry.sdk;

import android.app.Activity;
import android.view.ViewTreeObserver;
import com.flurry.android.FlurryAgent;
import com.flurry.sdk.dk;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class dn {

    /* renamed from: h  reason: collision with root package name */
    public static dn f1928h;

    /* renamed from: a  reason: collision with root package name */
    public dh f1929a;

    /* renamed from: i  reason: collision with root package name */
    public dk.a f1936i;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1931c = false;

    /* renamed from: d  reason: collision with root package name */
    public long f1932d = 0;

    /* renamed from: e  reason: collision with root package name */
    public long f1933e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f1934f = 0;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1935g = false;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, dh> f1930b = new HashMap();

    public static synchronized dn a() {
        dn dnVar;
        synchronized (dn.class) {
            if (f1928h == null) {
                f1928h = new dn();
            }
            dnVar = f1928h;
        }
        return dnVar;
    }

    public final void b() {
        if (this.f1936i == null) {
            cy.a(3, "ScreenTimeMonitor", "Register Screen Time metrics.");
            long nanoTime = System.nanoTime();
            this.f1933e = nanoTime;
            this.f1932d = nanoTime;
            this.f1936i = new dk.a() { // from class: com.flurry.sdk.dn.1
                @Override // com.flurry.sdk.dk.a
                public final void a(final Activity activity) {
                    cy.a(3, "ScreenTimeMonitor", "onActivityStarted for activity: " + activity.toString());
                    dn dnVar = dn.this;
                    dh dhVar = dnVar.f1929a;
                    dnVar.f1929a = new dh(activity.getClass().getSimpleName(), dhVar == null ? null : dhVar.f1882b);
                    dn.this.f1930b.put(activity.toString(), dn.this.f1929a);
                    dn dnVar2 = dn.this;
                    int i2 = dnVar2.f1934f + 1;
                    dnVar2.f1934f = i2;
                    if (i2 == 1 && !dnVar2.f1935g) {
                        cy.a(3, "ScreenTimeMonitor", "onForeground for activity: " + activity.toString());
                        long nanoTime2 = System.nanoTime();
                        dn dnVar3 = dn.this;
                        double d2 = nanoTime2 - dnVar3.f1933e;
                        Double.isNaN(d2);
                        long j = (long) (d2 / 1000000.0d);
                        dnVar3.f1933e = nanoTime2;
                        dnVar3.f1932d = nanoTime2;
                        if (dnVar3.f1931c) {
                            dn.a("fl.background.time", activity.getClass().getSimpleName(), j);
                        }
                    }
                    activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.flurry.sdk.dn.1.1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            dh dhVar2;
                            activity.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            dn dnVar4 = dn.this;
                            if (dnVar4.f1931c && (dhVar2 = dnVar4.f1929a) != null) {
                                double nanoTime3 = System.nanoTime() - dn.this.f1932d;
                                Double.isNaN(nanoTime3);
                                dhVar2.f1888h = (long) (nanoTime3 / 1000000.0d);
                                cy.a(3, "ScreenTimeMonitor", "Start timed event for activity: " + dn.this.f1929a.f1882b);
                                dh dhVar3 = dn.this.f1929a;
                                if (!dhVar3.f1886f) {
                                    cy.a(4, "ActivityScreenData", "Start timed activity event: " + dhVar3.f1882b);
                                    String str = dhVar3.f1881a;
                                    String str2 = dhVar3.f1883c;
                                    if (str2 != null) {
                                        dhVar3.f1885e.put("fl.previous.screen", str2);
                                    }
                                    dhVar3.f1885e.put("fl.current.screen", dhVar3.f1882b);
                                    dhVar3.f1885e.put("fl.resume.time", Long.toString(dhVar3.f1887g));
                                    dhVar3.f1885e.put("fl.layout.time", Long.toString(dhVar3.f1888h));
                                    FlurryAgent.logEvent(str, dhVar3.f1885e, true);
                                    dhVar3.f1886f = true;
                                }
                            }
                        }
                    });
                }

                @Override // com.flurry.sdk.dk.a
                public final void b(Activity activity) {
                    dh dhVar;
                    dn dnVar = dn.this;
                    if (dnVar.f1931c && (dhVar = dnVar.f1929a) != null) {
                        double nanoTime2 = System.nanoTime() - dn.this.f1932d;
                        Double.isNaN(nanoTime2);
                        dhVar.f1887g = (long) (nanoTime2 / 1000000.0d);
                    }
                }

                @Override // com.flurry.sdk.dk.a
                public final void c(Activity activity) {
                    dh remove = dn.this.f1930b.remove(activity.toString());
                    dn.this.f1935g = activity.isChangingConfigurations();
                    dn dnVar = dn.this;
                    int i2 = dnVar.f1934f - 1;
                    dnVar.f1934f = i2;
                    if (i2 == 0 && !dnVar.f1935g) {
                        cy.a(3, "ScreenTimeMonitor", "onBackground for activity: " + activity.toString());
                        long nanoTime2 = System.nanoTime();
                        dn dnVar2 = dn.this;
                        double d2 = nanoTime2 - dnVar2.f1933e;
                        Double.isNaN(d2);
                        long j = (long) (d2 / 1000000.0d);
                        dnVar2.f1933e = nanoTime2;
                        if (dnVar2.f1931c) {
                            dn.a("fl.foreground.time", activity.getClass().getSimpleName(), j);
                        }
                    }
                    if (dn.this.f1931c && remove != null) {
                        cy.a(3, "ScreenTimeMonitor", "End timed event: " + remove.f1882b);
                        if (remove.f1886f) {
                            cy.a(4, "ActivityScreenData", "End timed activity event: " + remove.f1882b);
                            String str = remove.f1881a;
                            double nanoTime3 = (double) (System.nanoTime() - remove.f1884d);
                            Double.isNaN(nanoTime3);
                            remove.f1885e.put("fl.duration", Long.toString((long) (nanoTime3 / 1000000.0d)));
                            FlurryAgent.endTimedEvent(str, remove.f1885e);
                            remove.f1886f = false;
                        }
                    }
                }

                @Override // com.flurry.sdk.dk.a
                public final void a() {
                    dn.this.f1932d = System.nanoTime();
                }
            };
            dk.a().a(this.f1936i);
        }
    }

    public static /* synthetic */ void a(String str, String str2, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("fl.current.screen", str2);
        hashMap.put(str, Long.toString(j));
        FlurryAgent.logEvent("Flurry.ForegroundTime", hashMap);
    }
}
