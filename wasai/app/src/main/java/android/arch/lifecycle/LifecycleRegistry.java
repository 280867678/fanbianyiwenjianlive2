package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import android.arch.p005a.p007b.FastSafeIterableMap;
import android.arch.p005a.p007b.SafeIterableMap;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: android.arch.lifecycle.f */
/* loaded from: classes.dex */
public class LifecycleRegistry extends Lifecycle {

    /* renamed from: c */
    private final WeakReference<LifecycleOwner> f65c;

    /* renamed from: a */
    private FastSafeIterableMap<LifecycleObserver, C0018a> f63a = new FastSafeIterableMap<>();

    /* renamed from: d */
    private int f66d = 0;

    /* renamed from: e */
    private boolean f67e = false;

    /* renamed from: f */
    private boolean f68f = false;

    /* renamed from: g */
    private ArrayList<Lifecycle.EnumC0016b> f69g = new ArrayList<>();

    /* renamed from: b */
    private Lifecycle.EnumC0016b f64b = Lifecycle.EnumC0016b.INITIALIZED;

    public LifecycleRegistry(LifecycleOwner eVar) {
        this.f65c = new WeakReference<>(eVar);
    }

    /* renamed from: a */
    public void m26217a(Lifecycle.EnumC0016b bVar) {
        m26211b(bVar);
    }

    /* renamed from: a */
    public void m26218a(Lifecycle.EnumC0015a aVar) {
        m26211b(m26212b(aVar));
    }

    /* renamed from: b */
    private void m26211b(Lifecycle.EnumC0016b bVar) {
        if (this.f64b != bVar) {
            this.f64b = bVar;
            if (this.f67e || this.f66d != 0) {
                this.f68f = true;
                return;
            }
            this.f67e = true;
            m26205d();
            this.f67e = false;
        }
    }

    /* renamed from: b */
    private boolean m26213b() {
        if (this.f63a.m26277a() == 0) {
            return true;
        }
        Lifecycle.EnumC0016b bVar = this.f63a.m26269d().getValue().f72a;
        Lifecycle.EnumC0016b bVar2 = this.f63a.m26268e().getValue().f72a;
        return bVar == bVar2 && this.f64b == bVar2;
    }

    /* renamed from: c */
    private Lifecycle.EnumC0016b m26206c(LifecycleObserver dVar) {
        Map.Entry<LifecycleObserver, C0018a> d = this.f63a.m26278d(dVar);
        Lifecycle.EnumC0016b bVar = null;
        Lifecycle.EnumC0016b bVar2 = d != null ? d.getValue().f72a : null;
        if (!this.f69g.isEmpty()) {
            ArrayList<Lifecycle.EnumC0016b> arrayList = this.f69g;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        return m26216a(m26216a(this.f64b, bVar2), bVar);
    }

    @Override // android.arch.lifecycle.Lifecycle
    /* renamed from: a */
    public void mo26215a(LifecycleObserver dVar) {
        LifecycleOwner eVar;
        C0018a aVar = new C0018a(dVar, this.f64b == Lifecycle.EnumC0016b.DESTROYED ? Lifecycle.EnumC0016b.DESTROYED : Lifecycle.EnumC0016b.INITIALIZED);
        if (this.f63a.mo26274a(dVar, aVar) == null && (eVar = this.f65c.get()) != null) {
            boolean z = this.f66d != 0 || this.f67e;
            Lifecycle.EnumC0016b c = m26206c(dVar);
            this.f66d++;
            while (aVar.f72a.compareTo(c) < 0 && this.f63a.m26279c(dVar)) {
                m26207c(aVar.f72a);
                aVar.m26202a(eVar, m26203e(aVar.f72a));
                m26208c();
                c = m26206c(dVar);
            }
            if (!z) {
                m26205d();
            }
            this.f66d--;
        }
    }

    /* renamed from: c */
    private void m26208c() {
        ArrayList<Lifecycle.EnumC0016b> arrayList = this.f69g;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: c */
    private void m26207c(Lifecycle.EnumC0016b bVar) {
        this.f69g.add(bVar);
    }

    @Override // android.arch.lifecycle.Lifecycle
    /* renamed from: b */
    public void mo26210b(LifecycleObserver dVar) {
        this.f63a.mo26272b(dVar);
    }

    @Override // android.arch.lifecycle.Lifecycle
    /* renamed from: a */
    public Lifecycle.EnumC0016b mo26219a() {
        return this.f64b;
    }

    /* renamed from: b */
    static Lifecycle.EnumC0016b m26212b(Lifecycle.EnumC0015a aVar) {
        switch (aVar) {
            case ON_CREATE:
            case ON_STOP:
                return Lifecycle.EnumC0016b.CREATED;
            case ON_START:
            case ON_PAUSE:
                return Lifecycle.EnumC0016b.STARTED;
            case ON_RESUME:
                return Lifecycle.EnumC0016b.RESUMED;
            case ON_DESTROY:
                return Lifecycle.EnumC0016b.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + aVar);
        }
    }

    /* renamed from: d */
    private static Lifecycle.EnumC0015a m26204d(Lifecycle.EnumC0016b bVar) {
        switch (bVar) {
            case INITIALIZED:
                throw new IllegalArgumentException();
            case CREATED:
                return Lifecycle.EnumC0015a.ON_DESTROY;
            case STARTED:
                return Lifecycle.EnumC0015a.ON_STOP;
            case RESUMED:
                return Lifecycle.EnumC0015a.ON_PAUSE;
            case DESTROYED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException("Unexpected state value " + bVar);
        }
    }

    /* renamed from: e */
    private static Lifecycle.EnumC0015a m26203e(Lifecycle.EnumC0016b bVar) {
        switch (bVar) {
            case INITIALIZED:
            case DESTROYED:
                return Lifecycle.EnumC0015a.ON_CREATE;
            case CREATED:
                return Lifecycle.EnumC0015a.ON_START;
            case STARTED:
                return Lifecycle.EnumC0015a.ON_RESUME;
            case RESUMED:
                throw new IllegalArgumentException();
            default:
                throw new IllegalArgumentException("Unexpected state value " + bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m26214a(LifecycleOwner eVar) {
        SafeIterableMap<LifecycleObserver, C0018a>.C0006d c = this.f63a.m26270c();
        while (c.hasNext() && !this.f68f) {
            Map.Entry next = c.next();
            C0018a aVar = (C0018a) next.getValue();
            while (aVar.f72a.compareTo(this.f64b) < 0 && !this.f68f && this.f63a.m26279c(next.getKey())) {
                m26207c(aVar.f72a);
                aVar.m26202a(eVar, m26203e(aVar.f72a));
                m26208c();
            }
        }
    }

    /* renamed from: b */
    private void m26209b(LifecycleOwner eVar) {
        Iterator<Map.Entry<LifecycleObserver, C0018a>> b = this.f63a.m26273b();
        while (b.hasNext() && !this.f68f) {
            Map.Entry<LifecycleObserver, C0018a> next = b.next();
            C0018a value = next.getValue();
            while (value.f72a.compareTo(this.f64b) > 0 && !this.f68f && this.f63a.m26279c(next.getKey())) {
                Lifecycle.EnumC0015a d = m26204d(value.f72a);
                m26207c(m26212b(d));
                value.m26202a(eVar, d);
                m26208c();
            }
        }
    }

    /* renamed from: d */
    private void m26205d() {
        LifecycleOwner eVar = this.f65c.get();
        if (eVar == null) {
            Log.w("LifecycleRegistry", "LifecycleOwner is garbage collected, you shouldn't try dispatch new events from it.");
            return;
        }
        while (!m26213b()) {
            this.f68f = false;
            if (this.f64b.compareTo(this.f63a.m26269d().getValue().f72a) < 0) {
                m26209b(eVar);
            }
            Map.Entry<LifecycleObserver, C0018a> e = this.f63a.m26268e();
            if (!this.f68f && e != null && this.f64b.compareTo(e.getValue().f72a) > 0) {
                m26214a(eVar);
            }
        }
        this.f68f = false;
    }

    /* renamed from: a */
    static Lifecycle.EnumC0016b m26216a(Lifecycle.EnumC0016b bVar, Lifecycle.EnumC0016b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifecycleRegistry.java */
    /* renamed from: android.arch.lifecycle.f$a */
    /* loaded from: classes.dex */
    public static class C0018a {

        /* renamed from: a */
        Lifecycle.EnumC0016b f72a;

        /* renamed from: b */
        GenericLifecycleObserver f73b;

        C0018a(LifecycleObserver dVar, Lifecycle.EnumC0016b bVar) {
            this.f73b = Lifecycling.m26199a(dVar);
            this.f72a = bVar;
        }

        /* renamed from: a */
        void m26202a(LifecycleOwner eVar, Lifecycle.EnumC0015a aVar) {
            Lifecycle.EnumC0016b b = LifecycleRegistry.m26212b(aVar);
            this.f72a = LifecycleRegistry.m26216a(this.f72a, b);
            this.f73b.mo26230a(eVar, aVar);
            this.f72a = b;
        }
    }
}
