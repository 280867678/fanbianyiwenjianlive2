package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.cb */
/* loaded from: classes6.dex */
public final class C1280cb {
    public static C1280cb OooO0OO;
    public Application.ActivityLifecycleCallbacks OooO00o;
    public final List<OooO0O0> OooO0O0 = new ArrayList();

    /* renamed from: com.google.android.exoplayer2.util.cb$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements Application.ActivityLifecycleCallbacks {
        public OooO00o() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            C1779qa.OooO0OO(3, "PerformanceMonitor", "onActivityPaused for activity: " + activity.toString());
            for (OooO0O0 oooO0O0 : C1280cb.this.OooO0O0) {
                oooO0O0.mo965a();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C1779qa.OooO0OO(3, "PerformanceMonitor", "onActivityResumed for activity: " + activity.toString());
            for (OooO0O0 oooO0O0 : C1280cb.this.OooO0O0) {
                oooO0O0.OooO0OO(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            C1779qa.OooO0OO(3, "PerformanceMonitor", "onActivityStarted for activity: " + activity.toString());
            for (OooO0O0 oooO0O0 : C1280cb.this.OooO0O0) {
                oooO0O0.OooO00o(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            C1779qa.OooO0OO(3, "PerformanceMonitor", "onActivityStopped for activity: " + activity.toString());
            for (OooO0O0 oooO0O0 : C1280cb.this.OooO0O0) {
                oooO0O0.OooO0O0(activity);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.cb$OooO0O0 */
    /* loaded from: classes6.dex */
    public interface OooO0O0 {
        void OooO00o(Activity activity);

        void OooO0O0(Activity activity);

        void OooO0OO(Activity activity);

        /* renamed from: a */
        void mo965a();
    }

    public static synchronized C1280cb OooO00o() {
        C1280cb cbVar;
        synchronized (C1280cb.class) {
            if (OooO0OO == null) {
                OooO0OO = new C1280cb();
            }
            cbVar = OooO0OO;
        }
        return cbVar;
    }

    public final void OooO0O0(Context context, Cursor cursor) {
        if (this.OooO00o == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                if (context instanceof Application) {
                    C1243bb.OooO00o().OooO0O0(applicationContext, cursor);
                }
                C1353eb.OooO00o().OooO0OO();
                OooO00o oooO00o = new OooO00o();
                this.OooO00o = oooO00o;
                ((Application) applicationContext).registerActivityLifecycleCallbacks(oooO00o);
            }
        }
    }

    public final void OooO0OO(OooO0O0 oooO0O0) {
        synchronized (this.OooO0O0) {
            this.OooO0O0.add(oooO0O0);
        }
    }
}
