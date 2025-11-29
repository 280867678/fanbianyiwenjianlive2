package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.common.api.internal.z */
/* loaded from: classes.dex */
public final class C3087z extends AbstractC2950a {

    /* renamed from: a */
    private final WeakReference<C3088a> f21274a;

    public C3087z(Activity activity) {
        this(C3088a.m21939c(activity));
    }

    @VisibleForTesting(otherwise = 2)
    private C3087z(C3088a aVar) {
        this.f21274a = new WeakReference<>(aVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2950a
    /* renamed from: a */
    public final AbstractC2950a mo21943a(Runnable runnable) {
        C3088a aVar = this.f21274a.get();
        if (aVar != null) {
            aVar.m21941a(runnable);
            return this;
        }
        throw new IllegalStateException("The target activity has already been GC'd");
    }

    @VisibleForTesting(otherwise = 2)
    /* renamed from: com.google.android.gms.common.api.internal.z$a */
    /* loaded from: classes.dex */
    static class C3088a extends LifecycleCallback {

        /* renamed from: b */
        private List<Runnable> f21275b = new ArrayList();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static C3088a m21939c(Activity activity) {
            C3088a aVar;
            synchronized (activity) {
                AbstractC3067k a = m22345a(activity);
                aVar = (C3088a) a.mo21932a("LifecycleObserverOnStop", C3088a.class);
                if (aVar == null) {
                    aVar = new C3088a(a);
                }
            }
            return aVar;
        }

        private C3088a(AbstractC3067k kVar) {
            super(kVar);
            this.f20942a.mo21933a("LifecycleObserverOnStop", this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final synchronized void m21941a(Runnable runnable) {
            this.f21275b.add(runnable);
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        /* renamed from: d */
        public void mo18181d() {
            List<Runnable> list;
            synchronized (this) {
                list = this.f21275b;
                this.f21275b = new ArrayList();
            }
            for (Runnable runnable : list) {
                runnable.run();
            }
        }
    }
}
