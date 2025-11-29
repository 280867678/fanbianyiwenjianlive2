package androidx.lifecycle;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.a.a.c.b;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MediatorLiveData.java */
/* loaded from: classes.dex */
public class l<T> extends n<T> {
    private b<LiveData<?>, a<?>> l = new b<>();

    /* compiled from: MediatorLiveData.java */
    /* loaded from: classes.dex */
    private static class a<V> implements o<V> {

        /* renamed from: a  reason: collision with root package name */
        final LiveData<V> f1395a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super V> f1396b;

        /* renamed from: c  reason: collision with root package name */
        int f1397c = -1;

        a(LiveData<V> liveData, o<? super V> oVar) {
            this.f1395a = liveData;
            this.f1396b = oVar;
        }

        void a() {
            this.f1395a.a(this);
        }

        void b() {
            this.f1395a.b(this);
        }

        @Override // androidx.lifecycle.o
        public void a(@Nullable V v) {
            if (this.f1397c != this.f1395a.b()) {
                this.f1397c = this.f1395a.b();
                this.f1396b.a(v);
            }
        }
    }

    @MainThread
    public <S> void a(@NonNull LiveData<S> liveData, @NonNull o<? super S> oVar) {
        a<?> aVar = new a<>(liveData, oVar);
        a<?> b2 = this.l.b(liveData, aVar);
        if (b2 != null && b2.f1396b != oVar) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        } else if (b2 == null && c()) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    @CallSuper
    public void e() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().getValue().a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    @CallSuper
    public void f() {
        Iterator<Map.Entry<LiveData<?>, a<?>>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }

    @MainThread
    public <S> void a(@NonNull LiveData<S> liveData) {
        a<?> remove = this.l.remove(liveData);
        if (remove != null) {
            remove.b();
        }
    }
}
