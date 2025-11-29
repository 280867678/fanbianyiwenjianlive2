package com.flurry.sdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.view.ViewTreeObserver;
import com.flurry.android.FlurryAgent;
import com.flurry.sdk.C1175dk;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.di */
/* loaded from: classes.dex */
public final class C1168di {

    /* renamed from: d */
    public static C1168di f2687d;

    /* renamed from: e */
    public static final long f2688e = System.nanoTime();

    /* renamed from: f */
    public long f2692f;

    /* renamed from: g */
    public long f2693g;

    /* renamed from: h */
    public long f2694h;

    /* renamed from: j */
    public C1175dk.AbstractC1177a f2696j;

    /* renamed from: a */
    public boolean f2689a = false;

    /* renamed from: b */
    public boolean f2690b = false;

    /* renamed from: c */
    public boolean f2691c = false;

    /* renamed from: i */
    public Map<String, String> f2695i = new HashMap();

    /* renamed from: a */
    public static synchronized C1168di m19558a() {
        C1168di diVar;
        synchronized (C1168di.class) {
            if (f2687d == null) {
                f2687d = new C1168di();
            }
            diVar = f2687d;
        }
        return diVar;
    }

    /* renamed from: b */
    public final synchronized void m19553b() {
        if (!this.f2695i.isEmpty()) {
            C1150cy.m19609a(4, "ColdStartMonitor", "Log Cold Start time event: " + this.f2695i);
            FlurryAgent.logEvent("Flurry.ColdStartTime", this.f2695i);
            this.f2695i.clear();
        }
    }

    /* renamed from: a */
    public final void m19557a(Context context, Cursor cursor) {
        if (this.f2696j == null) {
            boolean z = true;
            if (cursor != null) {
                cursor.moveToFirst();
                this.f2692f = cursor.getLong(0);
                this.f2693g = cursor.getLong(1);
                this.f2694h = cursor.getLong(2);
                cursor.close();
            } else {
                Runtime runtime = Runtime.getRuntime();
                ActivityManager.MemoryInfo a = C1178dl.m19541a(context);
                this.f2692f = f2688e;
                this.f2693g = runtime.totalMemory() - runtime.freeMemory();
                this.f2694h = a.totalMem - a.availMem;
            }
            StringBuilder sb = new StringBuilder("Registered with Content Provider: ");
            if (cursor == null) {
                z = false;
            }
            sb.append(z);
            sb.append(", start time: ");
            sb.append(this.f2692f);
            sb.append(", runtime memory: ");
            sb.append(this.f2693g);
            sb.append(", system memory: ");
            sb.append(this.f2694h);
            C1150cy.m19609a(3, "ColdStartMonitor", sb.toString());
            this.f2696j = new C1175dk.AbstractC1177a() { // from class: com.flurry.sdk.di.1
                @Override // com.flurry.sdk.C1175dk.AbstractC1177a
                /* renamed from: a */
                public final void mo19529a() {
                }

                @Override // com.flurry.sdk.C1175dk.AbstractC1177a
                /* renamed from: a */
                public final void mo19528a(final Activity activity) {
                    activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.flurry.sdk.di.1.1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            activity.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            C1168di diVar = C1168di.this;
                            activity.getApplication();
                            C1168di.m19555a(diVar);
                            C1168di.this.m19556a(activity, "onGlobalLayout", "fl.layout.time", "fl.layout.runtime.memory", "fl.layout.system.memory");
                            C1168di.this.f2690b = true;
                            if (C1168di.this.f2689a) {
                                C1168di.this.m19553b();
                            }
                        }
                    });
                }

                @Override // com.flurry.sdk.C1175dk.AbstractC1177a
                /* renamed from: b */
                public final void mo19527b(Activity activity) {
                    C1168di.this.m19556a(activity, "onActivityResumed", "fl.resume.time", "fl.resume.runtime.memory", "fl.resume.system.memory");
                }

                @Override // com.flurry.sdk.C1175dk.AbstractC1177a
                /* renamed from: c */
                public final void mo19526c(Activity activity) {
                }
            };
            C1175dk.m19546a().m19544a(this.f2696j);
        }
    }

    /* renamed from: a */
    public final void m19556a(Context context, String str, String str2, String str3, String str4) {
        double nanoTime = System.nanoTime() - this.f2692f;
        Double.isNaN(nanoTime);
        long j = (long) (nanoTime / 1000000.0d);
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.totalMemory() - runtime.freeMemory();
        long j2 = freeMemory - this.f2693g;
        if (j2 < 0) {
            j2 = 0;
        }
        ActivityManager.MemoryInfo a = C1178dl.m19541a(context);
        long j3 = a.totalMem - a.availMem;
        long j4 = j3 - this.f2694h;
        if (j4 < 0) {
            j4 = 0;
        }
        C1150cy.m19609a(3, "ColdStartMonitor", str + " time: " + j + ", runtime memory usage: " + freeMemory + ", system memory usage: " + j3);
        this.f2695i.put(str2, Long.toString(j));
        this.f2695i.put(str3, Long.toString(j2));
        this.f2695i.put(str4, Long.toString(j4));
    }

    /* renamed from: a */
    public static /* synthetic */ void m19555a(C1168di diVar) {
        if (diVar.f2696j != null) {
            C1175dk a = C1175dk.m19546a();
            C1175dk.AbstractC1177a aVar = diVar.f2696j;
            synchronized (a.f2712a) {
                a.f2712a.remove(aVar);
            }
            diVar.f2696j = null;
        }
    }
}
