package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import android.arch.p001a.p003b.C0007a;
import android.arch.p001a.p003b.C0008b;
import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: android.arch.lifecycle.f */
/* loaded from: classes3.dex */
public class C0035f extends Lifecycle {

    /* renamed from: a */
    private static final String f78a = "LifecycleRegistry";

    /* renamed from: d */
    private final WeakReference<AbstractC0034e> f81d;

    /* renamed from: b */
    private C0007a<AbstractC0033d, C0037a> f79b = new C0007a<>();

    /* renamed from: e */
    private int f82e = 0;

    /* renamed from: f */
    private boolean f83f = false;

    /* renamed from: g */
    private boolean f84g = false;

    /* renamed from: h */
    private ArrayList<Lifecycle.State> f85h = new ArrayList<>();

    /* renamed from: c */
    private Lifecycle.State f80c = Lifecycle.State.INITIALIZED;

    public C0035f(@AbstractC0208af AbstractC0034e eVar) {
        this.f81d = new WeakReference<>(eVar);
    }

    @AbstractC0205ac
    /* renamed from: a */
    public void m72526a(@AbstractC0208af Lifecycle.State state) {
        m72520b(state);
    }

    /* renamed from: a */
    public void m72527a(@AbstractC0208af Lifecycle.Event event) {
        m72520b(m72521b(event));
    }

    /* renamed from: b */
    private void m72520b(Lifecycle.State state) {
        if (this.f80c != state) {
            this.f80c = state;
            if (this.f83f || this.f82e != 0) {
                this.f84g = true;
                return;
            }
            this.f83f = true;
            m72512e();
            this.f83f = false;
        }
    }

    /* renamed from: c */
    private boolean m72517c() {
        if (this.f79b.m72583a() == 0) {
            return true;
        }
        Lifecycle.State state = this.f79b.m72575d().getValue().f88a;
        Lifecycle.State state2 = this.f79b.m72574e().getValue().f88a;
        return state == state2 && this.f80c == state2;
    }

    /* renamed from: c */
    private Lifecycle.State m72515c(AbstractC0033d dVar) {
        Map.Entry<AbstractC0033d, C0037a> d = this.f79b.m72584d(dVar);
        Lifecycle.State state = null;
        Lifecycle.State state2 = d != null ? d.getValue().f88a : null;
        if (!this.f85h.isEmpty()) {
            ArrayList<Lifecycle.State> arrayList = this.f85h;
            state = arrayList.get(arrayList.size() - 1);
        }
        return m72525a(m72525a(this.f80c, state2), state);
    }

    @Override // android.arch.lifecycle.Lifecycle
    /* renamed from: a */
    public void mo72524a(@AbstractC0208af AbstractC0033d dVar) {
        AbstractC0034e eVar;
        C0037a aVar = new C0037a(dVar, this.f80c == Lifecycle.State.DESTROYED ? Lifecycle.State.DESTROYED : Lifecycle.State.INITIALIZED);
        if (this.f79b.mo72580a(dVar, aVar) == null && (eVar = this.f81d.get()) != null) {
            boolean z = this.f82e != 0 || this.f83f;
            Lifecycle.State c = m72515c(dVar);
            this.f82e++;
            while (aVar.f88a.compareTo(c) < 0 && this.f79b.m72585c(dVar)) {
                m72516c(aVar.f88a);
                aVar.m72510a(eVar, m72511e(aVar.f88a));
                m72514d();
                c = m72515c(dVar);
            }
            if (!z) {
                m72512e();
            }
            this.f82e--;
        }
    }

    /* renamed from: d */
    private void m72514d() {
        ArrayList<Lifecycle.State> arrayList = this.f85h;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: c */
    private void m72516c(Lifecycle.State state) {
        this.f85h.add(state);
    }

    @Override // android.arch.lifecycle.Lifecycle
    /* renamed from: b */
    public void mo72519b(@AbstractC0208af AbstractC0033d dVar) {
        this.f79b.mo72578b(dVar);
    }

    /* renamed from: b */
    public int m72522b() {
        return this.f79b.m72583a();
    }

    @Override // android.arch.lifecycle.Lifecycle
    @AbstractC0208af
    /* renamed from: a */
    public Lifecycle.State mo72528a() {
        return this.f80c;
    }

    /* renamed from: b */
    static Lifecycle.State m72521b(Lifecycle.Event event) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.lifecycle.f$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C00361 {

        /* renamed from: b */
        static final /* synthetic */ int[] f87b = new int[Lifecycle.State.values().length];

        static {
            try {
                f87b[Lifecycle.State.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87b[Lifecycle.State.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87b[Lifecycle.State.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87b[Lifecycle.State.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87b[Lifecycle.State.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f86a = new int[Lifecycle.Event.values().length];
            try {
                f86a[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86a[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86a[Lifecycle.Event.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86a[Lifecycle.Event.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f86a[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: d */
    private static Lifecycle.Event m72513d(Lifecycle.State state) {
        int i = C00361.f87b[state.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException();
        } else if (i == 2) {
            return Lifecycle.Event.ON_DESTROY;
        } else {
            if (i == 3) {
                return Lifecycle.Event.ON_STOP;
            }
            if (i == 4) {
                return Lifecycle.Event.ON_PAUSE;
            }
            if (i != 5) {
                throw new IllegalArgumentException("Unexpected state value " + state);
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: e */
    private static Lifecycle.Event m72511e(Lifecycle.State state) {
        int i = C00361.f87b[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return Lifecycle.Event.ON_START;
            }
            if (i == 3) {
                return Lifecycle.Event.ON_RESUME;
            }
            if (i == 4) {
                throw new IllegalArgumentException();
            } else if (i != 5) {
                throw new IllegalArgumentException("Unexpected state value " + state);
            }
        }
        return Lifecycle.Event.ON_CREATE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m72523a(AbstractC0034e eVar) {
        C0008b<AbstractC0033d, C0037a>.C0013d c = this.f79b.m72576c();
        while (c.hasNext() && !this.f84g) {
            Map.Entry next = c.next();
            C0037a aVar = (C0037a) next.getValue();
            while (aVar.f88a.compareTo(this.f80c) < 0 && !this.f84g && this.f79b.m72585c(next.getKey())) {
                m72516c(aVar.f88a);
                aVar.m72510a(eVar, m72511e(aVar.f88a));
                m72514d();
            }
        }
    }

    /* renamed from: b */
    private void m72518b(AbstractC0034e eVar) {
        Iterator<Map.Entry<AbstractC0033d, C0037a>> b = this.f79b.m72579b();
        while (b.hasNext() && !this.f84g) {
            Map.Entry<AbstractC0033d, C0037a> next = b.next();
            C0037a value = next.getValue();
            while (value.f88a.compareTo(this.f80c) > 0 && !this.f84g && this.f79b.m72585c(next.getKey())) {
                Lifecycle.Event d = m72513d(value.f88a);
                m72516c(m72521b(d));
                value.m72510a(eVar, d);
                m72514d();
            }
        }
    }

    /* renamed from: e */
    private void m72512e() {
        AbstractC0034e eVar = this.f81d.get();
        if (eVar == null) {
            Log.w(f78a, "LifecycleOwner is garbage collected, you shouldn't try dispatch new events from it.");
            return;
        }
        while (!m72517c()) {
            this.f84g = false;
            if (this.f80c.compareTo(this.f79b.m72575d().getValue().f88a) < 0) {
                m72518b(eVar);
            }
            Map.Entry<AbstractC0033d, C0037a> e = this.f79b.m72574e();
            if (!this.f84g && e != null && this.f80c.compareTo(e.getValue().f88a) > 0) {
                m72523a(eVar);
            }
        }
        this.f84g = false;
    }

    /* renamed from: a */
    static Lifecycle.State m72525a(@AbstractC0208af Lifecycle.State state, @AbstractC0209ag Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.arch.lifecycle.f$a */
    /* loaded from: classes3.dex */
    public static class C0037a {

        /* renamed from: a */
        Lifecycle.State f88a;

        /* renamed from: b */
        GenericLifecycleObserver f89b;

        C0037a(AbstractC0033d dVar, Lifecycle.State state) {
            this.f89b = C0039h.m72507a(dVar);
            this.f88a = state;
        }

        /* renamed from: a */
        void m72510a(AbstractC0034e eVar, Lifecycle.Event event) {
            Lifecycle.State b = C0035f.m72521b(event);
            this.f88a = C0035f.m72525a(this.f88a, b);
            this.f89b.mo72545a(eVar, event);
            this.f88a = b;
        }
    }
}
