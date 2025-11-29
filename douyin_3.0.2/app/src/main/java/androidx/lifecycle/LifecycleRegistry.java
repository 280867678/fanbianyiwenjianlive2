package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.p004a.p005a.p007b.FastSafeIterableMap;
import androidx.p004a.p005a.p007b.SafeIterableMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.lifecycle.l */
/* loaded from: classes.dex */
public class LifecycleRegistry extends Lifecycle {

    /* renamed from: d */
    private final WeakReference<LifecycleOwner> f5534d;

    /* renamed from: b */
    private FastSafeIterableMap<LifecycleObserver, C0687a> f5532b = new FastSafeIterableMap<>();

    /* renamed from: e */
    private int f5535e = 0;

    /* renamed from: f */
    private boolean f5536f = false;

    /* renamed from: g */
    private boolean f5537g = false;

    /* renamed from: h */
    private ArrayList<Lifecycle.State> f5538h = new ArrayList<>();

    /* renamed from: c */
    private Lifecycle.State f5533c = Lifecycle.State.INITIALIZED;

    public LifecycleRegistry(@NonNull LifecycleOwner kVar) {
        this.f5534d = new WeakReference<>(kVar);
    }

    @MainThread
    @Deprecated
    /* renamed from: a */
    public void m33476a(@NonNull Lifecycle.State state) {
        m33470b(state);
    }

    @MainThread
    /* renamed from: b */
    public void m33470b(@NonNull Lifecycle.State state) {
        m33466c(state);
    }

    /* renamed from: a */
    public void m33477a(@NonNull Lifecycle.Event event) {
        m33466c(m33471b(event));
    }

    /* renamed from: c */
    private void m33466c(Lifecycle.State state) {
        if (this.f5533c != state) {
            this.f5533c = state;
            if (this.f5536f || this.f5535e != 0) {
                this.f5537g = true;
                return;
            }
            this.f5536f = true;
            m33462e();
            this.f5536f = false;
        }
    }

    /* renamed from: c */
    private boolean m33467c() {
        if (this.f5532b.m38933a() == 0) {
            return true;
        }
        Lifecycle.State state = this.f5532b.m38926d().getValue().f5541a;
        Lifecycle.State state2 = this.f5532b.m38925e().getValue().f5541a;
        return state == state2 && this.f5533c == state2;
    }

    /* renamed from: c */
    private Lifecycle.State m33465c(LifecycleObserver jVar) {
        Map.Entry<LifecycleObserver, C0687a> d = this.f5532b.m38934d(jVar);
        Lifecycle.State state = null;
        Lifecycle.State state2 = d != null ? d.getValue().f5541a : null;
        if (!this.f5538h.isEmpty()) {
            ArrayList<Lifecycle.State> arrayList = this.f5538h;
            state = arrayList.get(arrayList.size() - 1);
        }
        return m33475a(m33475a(this.f5533c, state2), state);
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: a */
    public void mo33474a(@NonNull LifecycleObserver jVar) {
        LifecycleOwner kVar;
        C0687a aVar = new C0687a(jVar, this.f5533c == Lifecycle.State.DESTROYED ? Lifecycle.State.DESTROYED : Lifecycle.State.INITIALIZED);
        if (this.f5532b.mo38931a(jVar, aVar) == null && (kVar = this.f5534d.get()) != null) {
            boolean z = this.f5535e != 0 || this.f5536f;
            Lifecycle.State c = m33465c(jVar);
            this.f5535e++;
            while (aVar.f5541a.compareTo(c) < 0 && this.f5532b.m38935c(jVar)) {
                m33463d(aVar.f5541a);
                aVar.m33459a(kVar, m33460f(aVar.f5541a));
                m33464d();
                c = m33465c(jVar);
            }
            if (!z) {
                m33462e();
            }
            this.f5535e--;
        }
    }

    /* renamed from: d */
    private void m33464d() {
        ArrayList<Lifecycle.State> arrayList = this.f5538h;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: d */
    private void m33463d(Lifecycle.State state) {
        this.f5538h.add(state);
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: b */
    public void mo33469b(@NonNull LifecycleObserver jVar) {
        this.f5532b.mo38929b(jVar);
    }

    /* renamed from: b */
    public int m33472b() {
        return this.f5532b.m38933a();
    }

    @Override // androidx.lifecycle.Lifecycle
    @NonNull
    /* renamed from: a */
    public Lifecycle.State mo33478a() {
        return this.f5533c;
    }

    /* renamed from: b */
    static Lifecycle.State m33471b(Lifecycle.Event event) {
        switch (event) {
            case ON_CREATE:
            case ON_STOP:
                return Lifecycle.State.CREATED;
            case ON_START:
            case ON_PAUSE:
                return Lifecycle.State.STARTED;
            case ON_RESUME:
                return Lifecycle.State.RESUMED;
            case ON_DESTROY:
                return Lifecycle.State.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + event);
        }
    }

    /* renamed from: e */
    private static Lifecycle.Event m33461e(Lifecycle.State state) {
        switch (state) {
            case INITIALIZED:
                throw new IllegalArgumentException();
            case CREATED:
                return Lifecycle.Event.ON_DESTROY;
            case STARTED:
                return Lifecycle.Event.ON_STOP;
            case RESUMED:
                return Lifecycle.Event.ON_PAUSE;
            case DESTROYED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException("Unexpected state value " + state);
        }
    }

    /* renamed from: f */
    private static Lifecycle.Event m33460f(Lifecycle.State state) {
        switch (state) {
            case INITIALIZED:
            case DESTROYED:
                return Lifecycle.Event.ON_CREATE;
            case CREATED:
                return Lifecycle.Event.ON_START;
            case STARTED:
                return Lifecycle.Event.ON_RESUME;
            case RESUMED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException("Unexpected state value " + state);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m33473a(LifecycleOwner kVar) {
        SafeIterableMap<LifecycleObserver, C0687a>.C0047d c = this.f5532b.m38927c();
        while (c.hasNext() && !this.f5537g) {
            Map.Entry next = c.next();
            C0687a aVar = (C0687a) next.getValue();
            while (aVar.f5541a.compareTo(this.f5533c) < 0 && !this.f5537g && this.f5532b.m38935c(next.getKey())) {
                m33463d(aVar.f5541a);
                aVar.m33459a(kVar, m33460f(aVar.f5541a));
                m33464d();
            }
        }
    }

    /* renamed from: b */
    private void m33468b(LifecycleOwner kVar) {
        Iterator<Map.Entry<LifecycleObserver, C0687a>> b = this.f5532b.m38930b();
        while (b.hasNext() && !this.f5537g) {
            Map.Entry<LifecycleObserver, C0687a> next = b.next();
            C0687a value = next.getValue();
            while (value.f5541a.compareTo(this.f5533c) > 0 && !this.f5537g && this.f5532b.m38935c(next.getKey())) {
                Lifecycle.Event e = m33461e(value.f5541a);
                m33463d(m33471b(e));
                value.m33459a(kVar, e);
                m33464d();
            }
        }
    }

    /* renamed from: e */
    private void m33462e() {
        LifecycleOwner kVar = this.f5534d.get();
        if (kVar != null) {
            while (!m33467c()) {
                this.f5537g = false;
                if (this.f5533c.compareTo(this.f5532b.m38926d().getValue().f5541a) < 0) {
                    m33468b(kVar);
                }
                Map.Entry<LifecycleObserver, C0687a> e = this.f5532b.m38925e();
                if (!this.f5537g && e != null && this.f5533c.compareTo(e.getValue().f5541a) > 0) {
                    m33473a(kVar);
                }
            }
            this.f5537g = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
    }

    /* renamed from: a */
    static Lifecycle.State m33475a(@NonNull Lifecycle.State state, @Nullable Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifecycleRegistry.java */
    /* renamed from: androidx.lifecycle.l$a */
    /* loaded from: classes.dex */
    public static class C0687a {

        /* renamed from: a */
        Lifecycle.State f5541a;

        /* renamed from: b */
        LifecycleEventObserver f5542b;

        C0687a(LifecycleObserver jVar, Lifecycle.State state) {
            this.f5542b = Lifecycling.m33452b(jVar);
            this.f5541a = state;
        }

        /* renamed from: a */
        void m33459a(LifecycleOwner kVar, Lifecycle.Event event) {
            Lifecycle.State b = LifecycleRegistry.m33471b(event);
            this.f5541a = LifecycleRegistry.m33475a(this.f5541a, b);
            this.f5542b.mo31869a(kVar, event);
            this.f5541a = b;
        }
    }
}
