package io.fabric.sdk.android;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Set;

/* renamed from: io.fabric.sdk.android.a */
/* loaded from: classes.dex */
public class C17552a {

    /* renamed from: a */
    private final Application f55715a;

    /* renamed from: b */
    private C17553a f55716b;

    /* renamed from: io.fabric.sdk.android.a$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC17555b {
        /* renamed from: a */
        public void mo18057a(Activity activity) {
        }

        /* renamed from: a */
        public void mo18056a(Activity activity, Bundle bundle) {
        }

        /* renamed from: b */
        public void mo18055b(Activity activity) {
        }

        /* renamed from: b */
        public void mo18091b(Activity activity, Bundle bundle) {
        }

        /* renamed from: c */
        public void mo18090c(Activity activity) {
        }

        /* renamed from: d */
        public void mo18089d(Activity activity) {
        }

        /* renamed from: e */
        public void mo18088e(Activity activity) {
        }
    }

    public C17552a(Context context) {
        this.f55715a = (Application) context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 14) {
            this.f55716b = new C17553a(this.f55715a);
        }
    }

    /* renamed from: a */
    public boolean m18096a(AbstractC17555b bVar) {
        C17553a aVar = this.f55716b;
        return aVar != null && aVar.m18092a(bVar);
    }

    /* renamed from: a */
    public void m18097a() {
        C17553a aVar = this.f55716b;
        if (aVar != null) {
            aVar.m18095a();
        }
    }

    /* renamed from: io.fabric.sdk.android.a$a */
    /* loaded from: classes.dex */
    private static class C17553a {

        /* renamed from: a */
        private final Set<Application.ActivityLifecycleCallbacks> f55717a = new HashSet();

        /* renamed from: b */
        private final Application f55718b;

        C17553a(Application application) {
            this.f55718b = application;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @TargetApi(14)
        /* renamed from: a */
        public void m18095a() {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f55717a) {
                this.f55718b.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @TargetApi(14)
        /* renamed from: a */
        public boolean m18092a(final AbstractC17555b bVar) {
            if (this.f55718b == null) {
                return false;
            }
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: io.fabric.sdk.android.a.a.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    bVar.mo18056a(activity, bundle);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    bVar.mo18057a(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    bVar.mo18055b(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    bVar.mo18090c(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    bVar.mo18089d(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    bVar.mo18091b(activity, bundle);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    bVar.mo18088e(activity);
                }
            };
            this.f55718b.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            this.f55717a.add(activityLifecycleCallbacks);
            return true;
        }
    }
}
