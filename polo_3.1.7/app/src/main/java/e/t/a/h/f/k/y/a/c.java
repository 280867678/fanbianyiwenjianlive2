package e.t.a.h.f.k.y.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* compiled from: BasePopupSDK.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: b  reason: collision with root package name */
    public static volatile Application f13740b;

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<Activity> f13741a;

    /* compiled from: BasePopupSDK.java */
    /* loaded from: classes2.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (c.this.f13741a != null) {
                c.this.f13741a.clear();
            }
            c.this.f13741a = new WeakReference(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* compiled from: BasePopupSDK.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static c f13743a = new c(null);
    }

    public /* synthetic */ c(a aVar) {
        this();
    }

    public static Application c() {
        return f13740b;
    }

    public static c d() {
        return b.f13743a;
    }

    public final void b() {
        f13740b.registerActivityLifecycleCallbacks(new a());
    }

    public c() {
    }

    public synchronized void a(Context context) {
        if (f13740b == null) {
            f13740b = (Application) context.getApplicationContext();
            b();
        }
    }

    public Activity a() {
        WeakReference<Activity> weakReference = this.f13741a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
