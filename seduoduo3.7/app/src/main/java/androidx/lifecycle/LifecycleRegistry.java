package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class LifecycleRegistry extends Lifecycle {

    /* renamed from: b */
    public FastSafeIterableMap<LifecycleObserver, ObserverWithState> f4617b;

    /* renamed from: c */
    public Lifecycle.State f4618c;

    /* renamed from: d */
    public final WeakReference<LifecycleOwner> f4619d;

    /* renamed from: e */
    public int f4620e;

    /* renamed from: f */
    public boolean f4621f;

    /* renamed from: g */
    public boolean f4622g;

    /* renamed from: h */
    public ArrayList<Lifecycle.State> f4623h;

    /* renamed from: i */
    public final boolean f4624i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ObserverWithState {

        /* renamed from: a */
        public Lifecycle.State f4625a;

        /* renamed from: b */
        public LifecycleEventObserver f4626b;

        public ObserverWithState(LifecycleObserver lifecycleObserver, Lifecycle.State state) {
            this.f4626b = Lifecycling.m38228a(lifecycleObserver);
            this.f4625a = state;
        }

        /* renamed from: a */
        public void m38230a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Lifecycle.State c = event.m38248c();
            this.f4625a = LifecycleRegistry.m38243a(this.f4625a, c);
            this.f4626b.mo36196a(lifecycleOwner, event);
            this.f4625a = c;
        }
    }

    public LifecycleRegistry(@NonNull LifecycleOwner lifecycleOwner) {
        this(lifecycleOwner, true);
    }

    @MainThread
    @Deprecated
    /* renamed from: a */
    public void m38244a(@NonNull Lifecycle.State state) {
        m38240a("markState");
        m38231d(state);
    }

    /* renamed from: b */
    public final void m38238b(Lifecycle.State state) {
        if (this.f4618c != state) {
            this.f4618c = state;
            if (this.f4621f || this.f4620e != 0) {
                this.f4622g = true;
                return;
            }
            this.f4621f = true;
            m38232d();
            this.f4621f = false;
        }
    }

    /* renamed from: c */
    public final Lifecycle.State m38233c(LifecycleObserver lifecycleObserver) {
        Map.Entry<LifecycleObserver, ObserverWithState> c = this.f4617b.m41559c(lifecycleObserver);
        Lifecycle.State state = null;
        Lifecycle.State state2 = c != null ? c.getValue().f4625a : null;
        if (!this.f4623h.isEmpty()) {
            ArrayList<Lifecycle.State> arrayList = this.f4623h;
            state = arrayList.get(arrayList.size() - 1);
        }
        return m38243a(m38243a(this.f4618c, state2), state);
    }

    @MainThread
    /* renamed from: d */
    public void m38231d(@NonNull Lifecycle.State state) {
        m38240a("setCurrentState");
        m38238b(state);
    }

    public LifecycleRegistry(@NonNull LifecycleOwner lifecycleOwner, boolean z) {
        this.f4617b = new FastSafeIterableMap<>();
        this.f4620e = 0;
        this.f4621f = false;
        this.f4622g = false;
        this.f4623h = new ArrayList<>();
        this.f4619d = new WeakReference<>(lifecycleOwner);
        this.f4618c = Lifecycle.State.INITIALIZED;
        this.f4624i = z;
    }

    /* renamed from: a */
    public void m38245a(@NonNull Lifecycle.Event event) {
        m38240a("handleLifecycleEvent");
        m38238b(event.m38248c());
    }

    /* renamed from: d */
    public final void m38232d() {
        LifecycleOwner lifecycleOwner = this.f4619d.get();
        if (lifecycleOwner != null) {
            while (!m38239b()) {
                this.f4622g = false;
                if (this.f4618c.compareTo(this.f4617b.m41558a().getValue().f4625a) < 0) {
                    m38241a(lifecycleOwner);
                }
                Map.Entry<LifecycleObserver, ObserverWithState> h = this.f4617b.m41553h();
                if (!this.f4622g && h != null && this.f4618c.compareTo(h.getValue().f4625a) > 0) {
                    m38236b(lifecycleOwner);
                }
            }
            this.f4622g = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: a */
    public void mo38242a(@NonNull LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner;
        m38240a("addObserver");
        Lifecycle.State state = this.f4618c;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        ObserverWithState observerWithState = new ObserverWithState(lifecycleObserver, state2);
        if (this.f4617b.mo41555b(lifecycleObserver, observerWithState) == null && (lifecycleOwner = this.f4619d.get()) != null) {
            boolean z = this.f4620e != 0 || this.f4621f;
            Lifecycle.State c = m38233c(lifecycleObserver);
            this.f4620e++;
            while (observerWithState.f4625a.compareTo(c) < 0 && this.f4617b.contains(lifecycleObserver)) {
                m38234c(observerWithState.f4625a);
                Lifecycle.Event b = Lifecycle.Event.m38249b(observerWithState.f4625a);
                if (b != null) {
                    observerWithState.m38230a(lifecycleOwner, b);
                    m38235c();
                    c = m38233c(lifecycleObserver);
                } else {
                    throw new IllegalStateException("no event up from " + observerWithState.f4625a);
                }
            }
            if (!z) {
                m38232d();
            }
            this.f4620e--;
        }
    }

    /* renamed from: c */
    public final void m38235c() {
        ArrayList<Lifecycle.State> arrayList = this.f4623h;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: c */
    public final void m38234c(Lifecycle.State state) {
        this.f4623h.add(state);
    }

    /* renamed from: b */
    public final boolean m38239b() {
        if (this.f4617b.size() == 0) {
            return true;
        }
        Lifecycle.State state = this.f4617b.m41558a().getValue().f4625a;
        Lifecycle.State state2 = this.f4617b.m41553h().getValue().f4625a;
        return state == state2 && this.f4618c == state2;
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: b */
    public void mo38237b(@NonNull LifecycleObserver lifecycleObserver) {
        m38240a("removeObserver");
        this.f4617b.remove(lifecycleObserver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m38236b(LifecycleOwner lifecycleOwner) {
        SafeIterableMap<LifecycleObserver, ObserverWithState>.IteratorWithAdditions e = this.f4617b.m41554e();
        while (e.hasNext() && !this.f4622g) {
            Map.Entry next = e.next();
            ObserverWithState observerWithState = (ObserverWithState) next.getValue();
            while (observerWithState.f4625a.compareTo(this.f4618c) < 0 && !this.f4622g && this.f4617b.contains(next.getKey())) {
                m38234c(observerWithState.f4625a);
                Lifecycle.Event b = Lifecycle.Event.m38249b(observerWithState.f4625a);
                if (b != null) {
                    observerWithState.m38230a(lifecycleOwner, b);
                    m38235c();
                } else {
                    throw new IllegalStateException("no event up from " + observerWithState.f4625a);
                }
            }
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    @NonNull
    /* renamed from: a */
    public Lifecycle.State mo38246a() {
        return this.f4618c;
    }

    /* renamed from: a */
    public final void m38241a(LifecycleOwner lifecycleOwner) {
        Iterator<Map.Entry<LifecycleObserver, ObserverWithState>> descendingIterator = this.f4617b.descendingIterator();
        while (descendingIterator.hasNext() && !this.f4622g) {
            Map.Entry<LifecycleObserver, ObserverWithState> next = descendingIterator.next();
            ObserverWithState value = next.getValue();
            while (value.f4625a.compareTo(this.f4618c) > 0 && !this.f4622g && this.f4617b.contains(next.getKey())) {
                Lifecycle.Event a = Lifecycle.Event.m38250a(value.f4625a);
                if (a != null) {
                    m38234c(a.m38248c());
                    value.m38230a(lifecycleOwner, a);
                    m38235c();
                } else {
                    throw new IllegalStateException("no event down from " + value.f4625a);
                }
            }
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: a */
    public final void m38240a(String str) {
        if (this.f4624i && !ArchTaskExecutor.m41565c().mo41563a()) {
            throw new IllegalStateException("Method " + str + " must be called on the main thread");
        }
    }

    /* renamed from: a */
    public static Lifecycle.State m38243a(@NonNull Lifecycle.State state, @Nullable Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }
}
