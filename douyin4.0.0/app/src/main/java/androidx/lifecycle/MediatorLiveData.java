package androidx.lifecycle;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p004a.p005a.p007b.SafeIterableMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.lifecycle.m */
/* loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {

    /* renamed from: a */
    private SafeIterableMap<LiveData<?>, C0817a<?>> f7001a = new SafeIterableMap<>();

    @MainThread
    /* renamed from: a */
    public <S> void m37129a(@NonNull LiveData<S> liveData, @NonNull Observer<? super S> pVar) {
        C0817a<?> aVar = new C0817a<>(liveData, pVar);
        C0817a<?> a = this.f7001a.mo43864a(liveData, aVar);
        if (a != null && a.f7003b != pVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        } else if (a == null && m37190f()) {
            aVar.m37128a();
        }
    }

    @MainThread
    /* renamed from: a */
    public <S> void m37130a(@NonNull LiveData<S> liveData) {
        C0817a<?> b = this.f7001a.mo43862b(liveData);
        if (b != null) {
            b.m37127b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    @CallSuper
    /* renamed from: a */
    public void mo35868a() {
        Iterator<Map.Entry<LiveData<?>, C0817a<?>>> it = this.f7001a.iterator();
        while (it.hasNext()) {
            it.next().getValue().m37128a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    @CallSuper
    /* renamed from: d */
    public void mo35866d() {
        Iterator<Map.Entry<LiveData<?>, C0817a<?>>> it = this.f7001a.iterator();
        while (it.hasNext()) {
            it.next().getValue().m37127b();
        }
    }

    /* compiled from: MediatorLiveData.java */
    /* renamed from: androidx.lifecycle.m$a */
    /* loaded from: classes.dex */
    private static class C0817a<V> implements Observer<V> {

        /* renamed from: a */
        final LiveData<V> f7002a;

        /* renamed from: b */
        final Observer<? super V> f7003b;

        /* renamed from: c */
        int f7004c = -1;

        C0817a(LiveData<V> liveData, Observer<? super V> pVar) {
            this.f7002a = liveData;
            this.f7003b = pVar;
        }

        /* renamed from: a */
        void m37128a() {
            this.f7002a.m37196a(this);
        }

        /* renamed from: b */
        void m37127b() {
            this.f7002a.mo37087b(this);
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo8377a(@Nullable V v) {
            if (this.f7004c != this.f7002a.m37192c()) {
                this.f7004c = this.f7002a.m37192c();
                this.f7003b.mo8377a(v);
            }
        }
    }
}
