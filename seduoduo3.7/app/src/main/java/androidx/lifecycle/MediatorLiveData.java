package androidx.lifecycle;

import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.internal.SafeIterableMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {

    /* renamed from: l */
    public SafeIterableMap<LiveData<?>, Source<?>> f4645l = new SafeIterableMap<>();

    /* loaded from: classes.dex */
    private static class Source<V> implements Observer<V> {

        /* renamed from: a */
        public final LiveData<V> f4646a;

        /* renamed from: b */
        public final Observer<? super V> f4647b;

        /* renamed from: c */
        public int f4648c = -1;

        public Source(LiveData<V> liveData, Observer<? super V> observer) {
            this.f4646a = liveData;
            this.f4647b = observer;
        }

        /* renamed from: a */
        public void m38207a() {
            this.f4646a.m38218a(this);
        }

        /* renamed from: b */
        public void m38206b() {
            this.f4646a.mo38163b(this);
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo38158a(@Nullable V v) {
            if (this.f4648c != this.f4646a.m38216b()) {
                this.f4648c = this.f4646a.m38216b();
                this.f4647b.mo38158a(v);
            }
        }
    }

    @MainThread
    /* renamed from: a */
    public <S> void m38208a(@NonNull LiveData<S> liveData, @NonNull Observer<? super S> observer) {
        Source<?> source = new Source<>(liveData, observer);
        Source<?> b = this.f4645l.mo41555b(liveData, source);
        if (b != null && b.f4647b != observer) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        } else if (b == null && m38214c()) {
            source.m38207a();
        }
    }

    @Override // androidx.lifecycle.LiveData
    @CallSuper
    /* renamed from: d */
    public void mo36842d() {
        Iterator<Map.Entry<LiveData<?>, Source<?>>> it = this.f4645l.iterator();
        while (it.hasNext()) {
            it.next().getValue().m38207a();
        }
    }

    @Override // androidx.lifecycle.LiveData
    @CallSuper
    /* renamed from: e */
    public void mo36841e() {
        Iterator<Map.Entry<LiveData<?>, Source<?>>> it = this.f4645l.iterator();
        while (it.hasNext()) {
            it.next().getValue().m38206b();
        }
    }

    @MainThread
    /* renamed from: a */
    public <S> void m38209a(@NonNull LiveData<S> liveData) {
        Source<?> remove = this.f4645l.remove(liveData);
        if (remove != null) {
            remove.m38206b();
        }
    }
}
