package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: LifecycleRegistry.java */
/* loaded from: classes.dex */
public class j extends Lifecycle {

    /* renamed from: d  reason: collision with root package name */
    private final WeakReference<i> f1390d;

    /* renamed from: b  reason: collision with root package name */
    private b.a.a.c.a<h, b> f1388b = new b.a.a.c.a<>();
    private int e = 0;
    private boolean f = false;
    private boolean g = false;
    private ArrayList<Lifecycle.State> h = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private Lifecycle.State f1389c = Lifecycle.State.INITIALIZED;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifecycleRegistry.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1391a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f1392b = new int[Lifecycle.State.values().length];

        static {
            try {
                f1392b[Lifecycle.State.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1392b[Lifecycle.State.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1392b[Lifecycle.State.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1392b[Lifecycle.State.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1392b[Lifecycle.State.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f1391a = new int[Lifecycle.Event.values().length];
            try {
                f1391a[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1391a[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1391a[Lifecycle.Event.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1391a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1391a[Lifecycle.Event.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1391a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1391a[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifecycleRegistry.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        Lifecycle.State f1393a;

        /* renamed from: b  reason: collision with root package name */
        g f1394b;

        b(h hVar, Lifecycle.State state) {
            this.f1394b = Lifecycling.b(hVar);
            this.f1393a = state;
        }

        void a(i iVar, Lifecycle.Event event) {
            Lifecycle.State b2 = j.b(event);
            this.f1393a = j.a(this.f1393a, b2);
            this.f1394b.onStateChanged(iVar, event);
            this.f1393a = b2;
        }
    }

    public j(@NonNull i iVar) {
        this.f1390d = new WeakReference<>(iVar);
    }

    private boolean c() {
        if (this.f1388b.size() == 0) {
            return true;
        }
        Lifecycle.State state = this.f1388b.b().getValue().f1393a;
        Lifecycle.State state2 = this.f1388b.d().getValue().f1393a;
        return state == state2 && this.f1389c == state2;
    }

    private void d(Lifecycle.State state) {
        if (this.f1389c != state) {
            this.f1389c = state;
            if (this.f || this.e != 0) {
                this.g = true;
                return;
            }
            this.f = true;
            e();
            this.f = false;
        }
    }

    private void e(Lifecycle.State state) {
        this.h.add(state);
    }

    private static Lifecycle.Event f(Lifecycle.State state) {
        int i = a.f1392b[state.ordinal()];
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

    @MainThread
    @Deprecated
    public void a(@NonNull Lifecycle.State state) {
        b(state);
    }

    @MainThread
    public void b(@NonNull Lifecycle.State state) {
        d(state);
    }

    private void e() {
        i iVar = this.f1390d.get();
        if (iVar != null) {
            while (!c()) {
                this.g = false;
                if (this.f1389c.compareTo(this.f1388b.b().getValue().f1393a) < 0) {
                    a(iVar);
                }
                Map.Entry<h, b> d2 = this.f1388b.d();
                if (!this.g && d2 != null && this.f1389c.compareTo(d2.getValue().f1393a) > 0) {
                    b(iVar);
                }
            }
            this.g = false;
            return;
        }
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
    }

    public void a(@NonNull Lifecycle.Event event) {
        d(b(event));
    }

    @Override // androidx.lifecycle.Lifecycle
    public void b(@NonNull h hVar) {
        this.f1388b.remove(hVar);
    }

    public int b() {
        return this.f1388b.size();
    }

    static Lifecycle.State b(Lifecycle.Event event) {
        switch (a.f1391a[event.ordinal()]) {
            case 1:
            case 2:
                return Lifecycle.State.CREATED;
            case 3:
            case 4:
                return Lifecycle.State.STARTED;
            case 5:
                return Lifecycle.State.RESUMED;
            case 6:
                return Lifecycle.State.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + event);
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public void a(@NonNull h hVar) {
        i iVar;
        Lifecycle.State state = this.f1389c;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar = new b(hVar, state2);
        if (this.f1388b.b(hVar, bVar) == null && (iVar = this.f1390d.get()) != null) {
            boolean z = this.e != 0 || this.f;
            Lifecycle.State c2 = c(hVar);
            this.e++;
            while (bVar.f1393a.compareTo(c2) < 0 && this.f1388b.contains(hVar)) {
                e(bVar.f1393a);
                bVar.a(iVar, f(bVar.f1393a));
                d();
                c2 = c(hVar);
            }
            if (!z) {
                e();
            }
            this.e--;
        }
    }

    private Lifecycle.State c(h hVar) {
        Map.Entry<h, b> b2 = this.f1388b.b(hVar);
        Lifecycle.State state = null;
        Lifecycle.State state2 = b2 != null ? b2.getValue().f1393a : null;
        if (!this.h.isEmpty()) {
            ArrayList<Lifecycle.State> arrayList = this.h;
            state = arrayList.get(arrayList.size() - 1);
        }
        return a(a(this.f1389c, state2), state);
    }

    private void d() {
        ArrayList<Lifecycle.State> arrayList = this.h;
        arrayList.remove(arrayList.size() - 1);
    }

    private static Lifecycle.Event c(Lifecycle.State state) {
        int i = a.f1392b[state.ordinal()];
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

    /* JADX WARN: Multi-variable type inference failed */
    private void b(i iVar) {
        b.a.a.c.b<h, b>.d c2 = this.f1388b.c();
        while (c2.hasNext() && !this.g) {
            Map.Entry next = c2.next();
            b bVar = (b) next.getValue();
            while (bVar.f1393a.compareTo(this.f1389c) < 0 && !this.g && this.f1388b.contains(next.getKey())) {
                e(bVar.f1393a);
                bVar.a(iVar, f(bVar.f1393a));
                d();
            }
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    @NonNull
    public Lifecycle.State a() {
        return this.f1389c;
    }

    private void a(i iVar) {
        Iterator<Map.Entry<h, b>> a2 = this.f1388b.a();
        while (a2.hasNext() && !this.g) {
            Map.Entry<h, b> next = a2.next();
            b value = next.getValue();
            while (value.f1393a.compareTo(this.f1389c) > 0 && !this.g && this.f1388b.contains(next.getKey())) {
                Lifecycle.Event c2 = c(value.f1393a);
                e(b(c2));
                value.a(iVar, c2);
                d();
            }
        }
    }

    static Lifecycle.State a(@NonNull Lifecycle.State state, @Nullable Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }
}
