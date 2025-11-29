package tencent.p122d7;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.d7.a */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C1504a implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: e */
    public static final ComponentCallbacks2C1504a f7403e = new ComponentCallbacks2C1504a();

    /* renamed from: a */
    public final AtomicBoolean f7404a = new AtomicBoolean();

    /* renamed from: b */
    public final AtomicBoolean f7405b = new AtomicBoolean();
    @GuardedBy("sInstance")

    /* renamed from: c */
    public final ArrayList<AbstractC1505a> f7406c = new ArrayList<>();
    @GuardedBy("sInstance")

    /* renamed from: d */
    public boolean f7407d = false;

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    /* renamed from: tencent.d7.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1505a {
        /* renamed from: a */
        void mo8600a(boolean z);
    }

    /* renamed from: a */
    public final void m9154a(boolean z) {
        synchronized (f7403e) {
            Iterator<AbstractC1505a> it = this.f7406c.iterator();
            while (it.hasNext()) {
                it.next().mo8600a(z);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.f7404a.compareAndSet(true, false);
        this.f7405b.set(true);
        if (compareAndSet) {
            m9154a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.f7404a.compareAndSet(true, false);
        this.f7405b.set(true);
        if (compareAndSet) {
            m9154a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.f7404a.compareAndSet(false, true)) {
            this.f7405b.set(true);
            m9154a(true);
        }
    }
}
