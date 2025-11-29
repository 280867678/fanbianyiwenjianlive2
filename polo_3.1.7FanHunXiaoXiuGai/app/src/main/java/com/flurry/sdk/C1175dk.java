package com.flurry.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.flurry.sdk.dk */
/* loaded from: classes.dex */
public final class C1175dk {

    /* renamed from: b */
    public static C1175dk f2711b;

    /* renamed from: a */
    public final List<AbstractC1177a> f2712a = new ArrayList();

    /* renamed from: c */
    public Application.ActivityLifecycleCallbacks f2713c;

    /* renamed from: com.flurry.sdk.dk$a */
    /* loaded from: classes.dex */
    public interface AbstractC1177a {
        /* renamed from: a */
        void mo19529a();

        /* renamed from: a */
        void mo19528a(Activity activity);

        /* renamed from: b */
        void mo19527b(Activity activity);

        /* renamed from: c */
        void mo19526c(Activity activity);
    }

    /* renamed from: a */
    public static synchronized C1175dk m19546a() {
        C1175dk dkVar;
        synchronized (C1175dk.class) {
            if (f2711b == null) {
                f2711b = new C1175dk();
            }
            dkVar = f2711b;
        }
        return dkVar;
    }

    /* renamed from: a */
    public final void m19544a(AbstractC1177a aVar) {
        synchronized (this.f2712a) {
            this.f2712a.add(aVar);
        }
    }

    /* renamed from: a */
    public final void m19545a(Context context, Cursor cursor) {
        if (this.f2713c == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                if (context instanceof Application) {
                    C1168di.m19558a().m19557a(applicationContext, cursor);
                }
                C1181dn.m19532a().m19530b();
                this.f2713c = new Application.ActivityLifecycleCallbacks() { // from class: com.flurry.sdk.dk.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        C1150cy.m19609a(3, "PerformanceMonitor", "onActivityPaused for activity: " + activity.toString());
                        for (AbstractC1177a aVar : C1175dk.this.f2712a) {
                            aVar.mo19529a();
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        C1150cy.m19609a(3, "PerformanceMonitor", "onActivityResumed for activity: " + activity.toString());
                        for (AbstractC1177a aVar : C1175dk.this.f2712a) {
                            aVar.mo19527b(activity);
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        C1150cy.m19609a(3, "PerformanceMonitor", "onActivityStarted for activity: " + activity.toString());
                        for (AbstractC1177a aVar : C1175dk.this.f2712a) {
                            aVar.mo19528a(activity);
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        C1150cy.m19609a(3, "PerformanceMonitor", "onActivityStopped for activity: " + activity.toString());
                        for (AbstractC1177a aVar : C1175dk.this.f2712a) {
                            aVar.mo19526c(activity);
                        }
                    }
                };
                ((Application) applicationContext).registerActivityLifecycleCallbacks(this.f2713c);
            }
        }
    }
}
