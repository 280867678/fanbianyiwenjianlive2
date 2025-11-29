package androidx.work.impl;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.work.impl.i */
/* loaded from: classes.dex */
public class WorkManagerLiveDataTracker {
    @VisibleForTesting

    /* renamed from: a */
    final Set<LiveData> f8396a = Collections.newSetFromMap(new IdentityHashMap());

    /* renamed from: a */
    public <T> LiveData<T> m30643a(LiveData<T> liveData) {
        return new C1180a(this, liveData);
    }

    /* renamed from: b */
    void m30642b(LiveData liveData) {
        this.f8396a.add(liveData);
    }

    /* renamed from: c */
    void m30641c(LiveData liveData) {
        this.f8396a.remove(liveData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerLiveDataTracker.java */
    /* renamed from: androidx.work.impl.i$a */
    /* loaded from: classes.dex */
    public static class C1180a<T> extends MediatorLiveData<T> {

        /* renamed from: a */
        private final WorkManagerLiveDataTracker f8397a;

        /* JADX WARN: Multi-variable type inference failed */
        C1180a(WorkManagerLiveDataTracker iVar, LiveData<T> liveData) {
            this.f8397a = iVar;
            m33448a(liveData, (Observer<T>) new Observer<T>() { // from class: androidx.work.impl.i.a.1
                @Override // androidx.lifecycle.Observer
                /* renamed from: a */
                public void mo30559a(@Nullable T t) {
                    C1180a.this.mo33388b((C1180a) t);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
        /* renamed from: a */
        public void mo30549a() {
            super.mo30549a();
            this.f8397a.m30642b(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
        /* renamed from: d */
        public void mo30548d() {
            super.mo30548d();
            this.f8397a.m30641c(this);
        }
    }
}
