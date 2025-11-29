package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class z extends com.google.android.gms.common.api.internal.a {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<a> f5913a;

    public z(Activity activity) {
        this(a.b(activity));
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final com.google.android.gms.common.api.internal.a a(Runnable runnable) {
        a aVar = this.f5913a.get();
        if (aVar != null) {
            aVar.a(runnable);
            return this;
        }
        throw new IllegalStateException("The target activity has already been GC'd");
    }

    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes.dex */
    static class a extends LifecycleCallback {
        private List<Runnable> p0 = new ArrayList();

        private a(k kVar) {
            super(kVar);
            this.o0.a("LifecycleObserverOnStop", this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized void a(Runnable runnable) {
            this.p0.add(runnable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a b(Activity activity) {
            a aVar;
            synchronized (activity) {
                k a2 = LifecycleCallback.a(activity);
                aVar = (a) a2.a("LifecycleObserverOnStop", a.class);
                if (aVar == null) {
                    aVar = new a(a2);
                }
            }
            return aVar;
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        public void e() {
            List<Runnable> list;
            synchronized (this) {
                list = this.p0;
                this.p0 = new ArrayList();
            }
            for (Runnable runnable : list) {
                runnable.run();
            }
        }
    }

    @VisibleForTesting(otherwise = 2)
    private z(a aVar) {
        this.f5913a = new WeakReference<>(aVar);
    }
}
