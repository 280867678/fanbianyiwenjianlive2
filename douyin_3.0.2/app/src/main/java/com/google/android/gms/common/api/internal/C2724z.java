package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.common.api.internal.z */
/* loaded from: classes.dex */
public final class C2724z extends AbstractC2587a {

    /* renamed from: a */
    private final WeakReference<C2725a> f19248a;

    public C2724z(Activity activity) {
        this(C2725a.m19354c(activity));
    }

    @VisibleForTesting(otherwise = 2)
    private C2724z(C2725a aVar) {
        this.f19248a = new WeakReference<>(aVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2587a
    /* renamed from: a */
    public final AbstractC2587a mo19358a(Runnable runnable) {
        C2725a aVar = this.f19248a.get();
        if (aVar != null) {
            aVar.m19356a(runnable);
            return this;
        }
        throw new IllegalStateException("The target activity has already been GC'd");
    }

    @VisibleForTesting(otherwise = 2)
    /* renamed from: com.google.android.gms.common.api.internal.z$a */
    /* loaded from: classes.dex */
    static class C2725a extends LifecycleCallback {

        /* renamed from: b */
        private List<Runnable> f19249b = new ArrayList();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static C2725a m19354c(Activity activity) {
            C2725a aVar;
            synchronized (activity) {
                AbstractC2704k a = m19760a(activity);
                aVar = (C2725a) a.mo19347a("LifecycleObserverOnStop", C2725a.class);
                if (aVar == null) {
                    aVar = new C2725a(a);
                }
            }
            return aVar;
        }

        private C2725a(AbstractC2704k kVar) {
            super(kVar);
            this.f18916a.mo19348a("LifecycleObserverOnStop", this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final synchronized void m19356a(Runnable runnable) {
            this.f19249b.add(runnable);
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        /* renamed from: d */
        public void mo15596d() {
            List<Runnable> list;
            synchronized (this) {
                list = this.f19249b;
                this.f19249b = new ArrayList();
            }
            for (Runnable runnable : list) {
                runnable.run();
            }
        }
    }
}
