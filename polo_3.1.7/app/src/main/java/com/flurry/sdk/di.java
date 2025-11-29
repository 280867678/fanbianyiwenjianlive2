package com.flurry.sdk;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.view.ViewTreeObserver;
import com.flurry.android.FlurryAgent;
import com.flurry.sdk.dk;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class di {

    /* renamed from: d  reason: collision with root package name */
    public static di f1889d;

    /* renamed from: e  reason: collision with root package name */
    public static final long f1890e = System.nanoTime();

    /* renamed from: f  reason: collision with root package name */
    public long f1894f;

    /* renamed from: g  reason: collision with root package name */
    public long f1895g;

    /* renamed from: h  reason: collision with root package name */
    public long f1896h;
    public dk.a j;

    /* renamed from: a  reason: collision with root package name */
    public boolean f1891a = false;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1892b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1893c = false;

    /* renamed from: i  reason: collision with root package name */
    public Map<String, String> f1897i = new HashMap();

    public static synchronized di a() {
        di diVar;
        synchronized (di.class) {
            if (f1889d == null) {
                f1889d = new di();
            }
            diVar = f1889d;
        }
        return diVar;
    }

    public final synchronized void b() {
        if (!this.f1897i.isEmpty()) {
            cy.a(4, "ColdStartMonitor", "Log Cold Start time event: " + this.f1897i);
            FlurryAgent.logEvent("Flurry.ColdStartTime", this.f1897i);
            this.f1897i.clear();
        }
    }

    public final void a(Context context, Cursor cursor) {
        if (this.j == null) {
            boolean z = true;
            if (cursor != null) {
                cursor.moveToFirst();
                this.f1894f = cursor.getLong(0);
                this.f1895g = cursor.getLong(1);
                this.f1896h = cursor.getLong(2);
                cursor.close();
            } else {
                Runtime runtime = Runtime.getRuntime();
                ActivityManager.MemoryInfo a2 = dl.a(context);
                this.f1894f = f1890e;
                this.f1895g = runtime.totalMemory() - runtime.freeMemory();
                this.f1896h = a2.totalMem - a2.availMem;
            }
            StringBuilder sb = new StringBuilder("Registered with Content Provider: ");
            if (cursor == null) {
                z = false;
            }
            sb.append(z);
            sb.append(", start time: ");
            sb.append(this.f1894f);
            sb.append(", runtime memory: ");
            sb.append(this.f1895g);
            sb.append(", system memory: ");
            sb.append(this.f1896h);
            cy.a(3, "ColdStartMonitor", sb.toString());
            this.j = new dk.a() { // from class: com.flurry.sdk.di.1
                @Override // com.flurry.sdk.dk.a
                public final void a() {
                }

                @Override // com.flurry.sdk.dk.a
                public final void a(final Activity activity) {
                    activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.flurry.sdk.di.1.1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            activity.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            di diVar = di.this;
                            activity.getApplication();
                            di.a(diVar);
                            di.this.a(activity, "onGlobalLayout", "fl.layout.time", "fl.layout.runtime.memory", "fl.layout.system.memory");
                            di.this.f1892b = true;
                            if (di.this.f1891a) {
                                di.this.b();
                            }
                        }
                    });
                }

                @Override // com.flurry.sdk.dk.a
                public final void b(Activity activity) {
                    di.this.a(activity, "onActivityResumed", "fl.resume.time", "fl.resume.runtime.memory", "fl.resume.system.memory");
                }

                @Override // com.flurry.sdk.dk.a
                public final void c(Activity activity) {
                }
            };
            dk.a().a(this.j);
        }
    }

    public final void a(Context context, String str, String str2, String str3, String str4) {
        double nanoTime = System.nanoTime() - this.f1894f;
        Double.isNaN(nanoTime);
        long j = (long) (nanoTime / 1000000.0d);
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.totalMemory() - runtime.freeMemory();
        long j2 = freeMemory - this.f1895g;
        if (j2 < 0) {
            j2 = 0;
        }
        ActivityManager.MemoryInfo a2 = dl.a(context);
        long j3 = a2.totalMem - a2.availMem;
        long j4 = j3 - this.f1896h;
        if (j4 < 0) {
            j4 = 0;
        }
        cy.a(3, "ColdStartMonitor", str + " time: " + j + ", runtime memory usage: " + freeMemory + ", system memory usage: " + j3);
        this.f1897i.put(str2, Long.toString(j));
        this.f1897i.put(str3, Long.toString(j2));
        this.f1897i.put(str4, Long.toString(j4));
    }

    public static /* synthetic */ void a(di diVar) {
        if (diVar.j != null) {
            dk a2 = dk.a();
            dk.a aVar = diVar.j;
            synchronized (a2.f1913a) {
                a2.f1913a.remove(aVar);
            }
            diVar.j = null;
        }
    }
}
