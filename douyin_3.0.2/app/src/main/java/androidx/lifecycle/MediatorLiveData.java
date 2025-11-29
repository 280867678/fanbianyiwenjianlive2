package androidx.lifecycle;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p004a.p005a.p007b.SafeIterableMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.lifecycle.o */
/* loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {

    /* renamed from: a */
    private SafeIterableMap<LiveData<?>, C0688a<?>> f5547a = new SafeIterableMap<>();

    @MainThread
    /* renamed from: a */
    public <S> void m33448a(@NonNull LiveData<S> liveData, @NonNull Observer<? super S> rVar) {
        C0688a<?> aVar = new C0688a<>(liveData, rVar);
        C0688a<?> a = this.f5547a.mo38931a(liveData, aVar);
        if (a != null && a.f5549b != rVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        } else if (a == null && m33509f()) {
            aVar.m33447a();
        }
    }

    @MainThread
    /* renamed from: a */
    public <S> void m33449a(@NonNull LiveData<S> liveData) {
        C0688a<?> b = this.f5547a.mo38929b(liveData);
        if (b != null) {
            b.m33446b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    @CallSuper
    /* renamed from: a */
    public void mo30549a() {
        Iterator<Map.Entry<LiveData<?>, C0688a<?>>> it = this.f5547a.iterator();
        while (it.hasNext()) {
            it.next().getValue().m33447a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    @CallSuper
    /* renamed from: d */
    public void mo30548d() {
        Iterator<Map.Entry<LiveData<?>, C0688a<?>>> it = this.f5547a.iterator();
        while (it.hasNext()) {
            it.next().getValue().m33446b();
        }
    }

    /* compiled from: MediatorLiveData.java */
    /* renamed from: androidx.lifecycle.o$a */
    /* loaded from: classes.dex */
    private static class C0688a<V> implements Observer<V> {

        /* renamed from: a */
        final LiveData<V> f5548a;

        /* renamed from: b */
        final Observer<? super V> f5549b;

        /* renamed from: c */
        int f5550c = -1;

        C0688a(LiveData<V> liveData, Observer<? super V> rVar) {
            this.f5548a = liveData;
            this.f5549b = rVar;
        }

        /* renamed from: a */
        void m33447a() {
            this.f5548a.m33515a(this);
        }

        /* renamed from: b */
        void m33446b() {
            this.f5548a.mo33389b(this);
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo30559a(@Nullable V v) {
            if (this.f5550c != this.f5548a.m33511c()) {
                this.f5550c = this.f5548a.m33511c();
                this.f5549b.mo30559a(v);
            }
        }
    }
}
