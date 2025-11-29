package com.flurry.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class dk {

    /* renamed from: b  reason: collision with root package name */
    public static dk f1912b;

    /* renamed from: a  reason: collision with root package name */
    public final List<a> f1913a = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public Application.ActivityLifecycleCallbacks f1914c;

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void a(Activity activity);

        void b(Activity activity);

        void c(Activity activity);
    }

    public static synchronized dk a() {
        dk dkVar;
        synchronized (dk.class) {
            if (f1912b == null) {
                f1912b = new dk();
            }
            dkVar = f1912b;
        }
        return dkVar;
    }

    public final void a(a aVar) {
        synchronized (this.f1913a) {
            this.f1913a.add(aVar);
        }
    }

    public final void a(Context context, Cursor cursor) {
        if (this.f1914c == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                if (context instanceof Application) {
                    di.a().a(applicationContext, cursor);
                }
                dn.a().b();
                this.f1914c = new Application.ActivityLifecycleCallbacks() { // from class: com.flurry.sdk.dk.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        cy.a(3, "PerformanceMonitor", "onActivityPaused for activity: " + activity.toString());
                        for (a aVar : dk.this.f1913a) {
                            aVar.a();
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        cy.a(3, "PerformanceMonitor", "onActivityResumed for activity: " + activity.toString());
                        for (a aVar : dk.this.f1913a) {
                            aVar.b(activity);
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        cy.a(3, "PerformanceMonitor", "onActivityStarted for activity: " + activity.toString());
                        for (a aVar : dk.this.f1913a) {
                            aVar.a(activity);
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        cy.a(3, "PerformanceMonitor", "onActivityStopped for activity: " + activity.toString());
                        for (a aVar : dk.this.f1913a) {
                            aVar.c(activity);
                        }
                    }
                };
                ((Application) applicationContext).registerActivityLifecycleCallbacks(this.f1914c);
            }
        }
    }
}
