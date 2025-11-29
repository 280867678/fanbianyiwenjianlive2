package android.arch.lifecycle;

import android.arch.p001a.p003b.C0008b;
import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0235i;
import java.util.Iterator;
import java.util.Map;

/* renamed from: android.arch.lifecycle.i */
/* loaded from: classes3.dex */
public class C0040i<T> extends C0043k<T> {

    /* renamed from: a */
    private C0008b<LiveData<?>, C0041a<?>> f94a = new C0008b<>();

    @AbstractC0205ac
    /* renamed from: a */
    public <S> void m72500a(@AbstractC0208af LiveData<S> liveData, @AbstractC0208af AbstractC0044l<S> lVar) {
        C0041a<?> aVar = new C0041a<>(liveData, lVar);
        C0041a<?> a = this.f94a.mo72580a(liveData, aVar);
        if (a != null && a.f96b != lVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        } else if (a == null && hasActiveObservers()) {
            aVar.m72499a();
        }
    }

    @AbstractC0205ac
    /* renamed from: a */
    public <S> void m72501a(@AbstractC0208af LiveData<S> liveData) {
        C0041a<?> b = this.f94a.mo72578b(liveData);
        if (b != null) {
            b.m72498b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.LiveData
    @AbstractC0235i
    public void onActive() {
        Iterator<Map.Entry<LiveData<?>, C0041a<?>>> it2 = this.f94a.iterator();
        while (it2.hasNext()) {
            it2.next().getValue().m72499a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.LiveData
    @AbstractC0235i
    public void onInactive() {
        Iterator<Map.Entry<LiveData<?>, C0041a<?>>> it2 = this.f94a.iterator();
        while (it2.hasNext()) {
            it2.next().getValue().m72498b();
        }
    }

    /* renamed from: android.arch.lifecycle.i$a */
    /* loaded from: classes3.dex */
    private static class C0041a<V> implements AbstractC0044l<V> {

        /* renamed from: a */
        final LiveData<V> f95a;

        /* renamed from: b */
        final AbstractC0044l<V> f96b;

        /* renamed from: c */
        int f97c = -1;

        C0041a(LiveData<V> liveData, AbstractC0044l<V> lVar) {
            this.f95a = liveData;
            this.f96b = lVar;
        }

        /* renamed from: a */
        void m72499a() {
            this.f95a.observeForever(this);
        }

        /* renamed from: b */
        void m72498b() {
            this.f95a.removeObserver(this);
        }

        @Override // android.arch.lifecycle.AbstractC0044l
        public void onChanged(@AbstractC0209ag V v) {
            if (this.f97c != this.f95a.getVersion()) {
                this.f97c = this.f95a.getVersion();
                this.f96b.onChanged(v);
            }
        }
    }
}
