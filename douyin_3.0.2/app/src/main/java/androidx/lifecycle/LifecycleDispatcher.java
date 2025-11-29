package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.lifecycle.h */
/* loaded from: classes.dex */
class LifecycleDispatcher {

    /* renamed from: a */
    private static AtomicBoolean f5531a = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m33479a(Context context) {
        if (!f5531a.getAndSet(true)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new C0685a());
        }
    }

    /* compiled from: LifecycleDispatcher.java */
    @VisibleForTesting
    /* renamed from: androidx.lifecycle.h$a */
    /* loaded from: classes.dex */
    static class C0685a extends EmptyActivityLifecycleCallbacks {
        @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        C0685a() {
        }

        @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            ReportFragment.m33504a(activity);
        }
    }

    private LifecycleDispatcher() {
    }
}
