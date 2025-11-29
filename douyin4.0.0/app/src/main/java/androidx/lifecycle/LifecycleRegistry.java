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

/* renamed from: androidx.lifecycle.j */
/* loaded from: classes.dex */
public class LifecycleRegistry extends Lifecycle {

    /* renamed from: d */
    private final WeakReference<LifecycleOwner> f6988d;

    /* renamed from: b */
    private FastSafeIterableMap<LifecycleObserver, C0816a> f6986b = new FastSafeIterableMap<>();

    /* renamed from: e */
    private int f6989e = 0;

    /* renamed from: f */
    private boolean f6990f = false;

    /* renamed from: g */
    private boolean f6991g = false;

    /* renamed from: h */
    private ArrayList<Lifecycle.State> f6992h = new ArrayList<>();

    /* renamed from: c */
    private Lifecycle.State f6987c = Lifecycle.State.INITIALIZED;

    public LifecycleRegistry(@NonNull LifecycleOwner iVar) {
        this.f6988d = new WeakReference<>(iVar);
    }

    @MainThread
    @Deprecated
    /* renamed from: a */
    public void m37157a(@NonNull Lifecycle.State state) {
        m37151b(state);
    }

    @MainThread
    /* renamed from: b */
    public void m37151b(@NonNull Lifecycle.State state) {
        m37147c(state);
    }

    /* renamed from: a */
    public void m37158a(@NonNull Lifecycle.Event event) {
        m37147c(m37152b(event));
    }

    /* renamed from: c */
    private void m37147c(Lifecycle.State state) {
        if (this.f6987c != state) {
            this.f6987c = state;
            if (this.f6990f || this.f6989e != 0) {
                this.f6991g = true;
                return;
            }
            this.f6990f = true;
            m37143e();
            this.f6990f = false;
        }
    }

    /* renamed from: c */
    private boolean m37148c() {
        if (this.f6986b.m43866a() == 0) {
            return true;
        }
        Lifecycle.State state = this.f6986b.m43859d().getValue().f6995a;
        Lifecycle.State state2 = this.f6986b.m43858e().getValue().f6995a;
        return state == state2 && this.f6987c == state2;
    }

    /* renamed from: c */
    private Lifecycle.State m37146c(LifecycleObserver hVar) {
        Map.Entry<LifecycleObserver, C0816a> d = this.f6986b.m43867d(hVar);
        Lifecycle.State state = null;
        Lifecycle.State state2 = d != null ? d.getValue().f6995a : null;
        if (!this.f6992h.isEmpty()) {
            ArrayList<Lifecycle.State> arrayList = this.f6992h;
            state = arrayList.get(arrayList.size() - 1);
        }
        return m37156a(m37156a(this.f6987c, state2), state);
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: a */
    public void mo37155a(@NonNull LifecycleObserver hVar) {
        LifecycleOwner iVar;
        C0816a aVar = new C0816a(hVar, this.f6987c == Lifecycle.State.DESTROYED ? Lifecycle.State.DESTROYED : Lifecycle.State.INITIALIZED);
        if (this.f6986b.mo43864a(hVar, aVar) == null && (iVar = this.f6988d.get()) != null) {
            boolean z = this.f6989e != 0 || this.f6990f;
            Lifecycle.State c = m37146c(hVar);
            this.f6989e++;
            while (aVar.f6995a.compareTo(c) < 0 && this.f6986b.m43868c(hVar)) {
                m37144d(aVar.f6995a);
                aVar.m37140a(iVar, m37141f(aVar.f6995a));
                m37145d();
                c = m37146c(hVar);
            }
            if (!z) {
                m37143e();
            }
            this.f6989e--;
        }
    }

    /* renamed from: d */
    private void m37145d() {
        ArrayList<Lifecycle.State> arrayList = this.f6992h;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: d */
    private void m37144d(Lifecycle.State state) {
        this.f6992h.add(state);
    }

    @Override // androidx.lifecycle.Lifecycle
    /* renamed from: b */
    public void mo37150b(@NonNull LifecycleObserver hVar) {
        this.f6986b.mo43862b(hVar);
    }

    /* renamed from: b */
    public int m37153b() {
        return this.f6986b.m43866a();
    }

    @Override // androidx.lifecycle.Lifecycle
    @NonNull
    /* renamed from: a */
    public Lifecycle.State mo37159a() {
        return this.f6987c;
    }

    /* renamed from: b */
    static Lifecycle.State m37152b(Lifecycle.Event event) {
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
    private static Lifecycle.Event m37142e(Lifecycle.State state) {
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
    private static Lifecycle.Event m37141f(Lifecycle.State state) {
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
    private void m37154a(LifecycleOwner iVar) {
        SafeIterableMap<LifecycleObserver, C0816a>.C0047d c = this.f6986b.m43860c();
        while (c.hasNext() && !this.f6991g) {
            Map.Entry next = c.next();
            C0816a aVar = (C0816a) next.getValue();
            while (aVar.f6995a.compareTo(this.f6987c) < 0 && !this.f6991g && this.f6986b.m43868c(next.getKey())) {
                m37144d(aVar.f6995a);
                aVar.m37140a(iVar, m37141f(aVar.f6995a));
                m37145d();
            }
        }
    }

    /* renamed from: b */
    private void m37149b(LifecycleOwner iVar) {
        Iterator<Map.Entry<LifecycleObserver, C0816a>> b = this.f6986b.m43863b();
        while (b.hasNext() && !this.f6991g) {
            Map.Entry<LifecycleObserver, C0816a> next = b.next();
            C0816a value = next.getValue();
            while (value.f6995a.compareTo(this.f6987c) > 0 && !this.f6991g && this.f6986b.m43868c(next.getKey())) {
                Lifecycle.Event e = m37142e(value.f6995a);
                m37144d(m37152b(e));
                value.m37140a(iVar, e);
                m37145d();
            }
        }
    }

    /* renamed from: e */
    private void m37143e() {
        LifecycleOwner iVar = this.f6988d.get();
        if (iVar != null) {
            while (!m37148c()) {
                this.f6991g = false;
                if (this.f6987c.compareTo(this.f6986b.m43859d().getValue().f6995a) < 0) {
                    m37149b(iVar);
                }
                Map.Entry<LifecycleObserver, C0816a> e = this.f6986b.m43858e();
                if (!this.f6991g && e != null && this.f6987c.compareTo(e.getValue().f6995a) > 0) {
                    m37154a(iVar);
                }
            }
            this.f6991g = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
    }

    /* renamed from: a */
    static Lifecycle.State m37156a(@NonNull Lifecycle.State state, @Nullable Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifecycleRegistry.java */
    /* renamed from: androidx.lifecycle.j$a */
    /* loaded from: classes.dex */
    public static class C0816a {

        /* renamed from: a */
        Lifecycle.State f6995a;

        /* renamed from: b */
        LifecycleEventObserver f6996b;

        C0816a(LifecycleObserver hVar, Lifecycle.State state) {
            this.f6996b = Lifecycling.m37133b(hVar);
            this.f6995a = state;
        }

        /* renamed from: a */
        void m37140a(LifecycleOwner iVar, Lifecycle.Event event) {
            Lifecycle.State b = LifecycleRegistry.m37152b(event);
            this.f6995a = LifecycleRegistry.m37156a(this.f6995a, b);
            this.f6996b.onStateChanged(iVar, event);
            this.f6995a = b;
        }
    }
}
