package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p007os.CancellationSignal;
import androidx.core.view.ViewCompat;
import androidx.fragment.C0351R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class SpecialEffectsController {

    /* renamed from: a */
    public final ViewGroup f4540a;

    /* renamed from: b */
    public final ArrayList<Operation> f4541b = new ArrayList<>();

    /* renamed from: c */
    public final ArrayList<Operation> f4542c = new ArrayList<>();

    /* renamed from: d */
    public boolean f4543d = false;

    /* renamed from: e */
    public boolean f4544e = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.SpecialEffectsController$3 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C04293 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4547a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f4548b = new int[Operation.LifecycleImpact.values().length];

        static {
            try {
                f4548b[Operation.LifecycleImpact.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4548b[Operation.LifecycleImpact.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4548b[Operation.LifecycleImpact.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4547a = new int[Operation.State.values().length];
            try {
                f4547a[Operation.State.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4547a[Operation.State.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4547a[Operation.State.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4547a[Operation.State.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class FragmentStateManagerOperation extends Operation {
        @NonNull

        /* renamed from: h */
        public final FragmentStateManager f4549h;

        public FragmentStateManagerOperation(@NonNull Operation.State state, @NonNull Operation.LifecycleImpact lifecycleImpact, @NonNull FragmentStateManager fragmentStateManager, @NonNull CancellationSignal cancellationSignal) {
            super(state, lifecycleImpact, fragmentStateManager.m38422k(), cancellationSignal);
            this.f4549h = fragmentStateManager;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        /* renamed from: b */
        public void mo38288b() {
            super.mo38288b();
            this.f4549h.m38421l();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        /* renamed from: h */
        public void mo38281h() {
            if (m38284e() == Operation.LifecycleImpact.ADDING) {
                Fragment k = this.f4549h.m38422k();
                View findFocus = k.f4195I.findFocus();
                if (findFocus != null) {
                    k.m38743c(findFocus);
                    if (FragmentManager.m38535c(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k);
                    }
                }
                View Fa = m38285d().m38808Fa();
                if (Fa.getParent() == null) {
                    this.f4549h.m38431b();
                    Fa.setAlpha(0.0f);
                }
                if (Fa.getAlpha() == 0.0f && Fa.getVisibility() == 0) {
                    Fa.setVisibility(4);
                }
                Fa.setAlpha(k.m38811E());
            }
        }
    }

    public SpecialEffectsController(@NonNull ViewGroup viewGroup) {
        this.f4540a = viewGroup;
    }

    @NonNull
    /* renamed from: a */
    public static SpecialEffectsController m38309a(@NonNull ViewGroup viewGroup, @NonNull FragmentManager fragmentManager) {
        return m38308a(viewGroup, fragmentManager.m38601G());
    }

    /* renamed from: a */
    public abstract void mo38303a(@NonNull List<Operation> list, boolean z);

    @Nullable
    /* renamed from: b */
    public final Operation m38300b(@NonNull Fragment fragment) {
        Iterator<Operation> it = this.f4542c.iterator();
        while (it.hasNext()) {
            Operation next = it.next();
            if (next.m38285d().equals(fragment) && !next.m38283f()) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m38297c(@NonNull FragmentStateManager fragmentStateManager) {
        if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.m38422k());
        }
        m38304a(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    @NonNull
    /* renamed from: d */
    public ViewGroup m38296d() {
        return this.f4540a;
    }

    /* renamed from: e */
    public void m38294e() {
        synchronized (this.f4541b) {
            m38293f();
            this.f4544e = false;
            int size = this.f4541b.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Operation operation = this.f4541b.get(size);
                Operation.State b = Operation.State.m38278b(operation.m38285d().f4195I);
                if (operation.m38286c() == Operation.State.VISIBLE && b != Operation.State.VISIBLE) {
                    this.f4544e = operation.m38285d().m38741ca();
                    break;
                }
                size--;
            }
        }
    }

    /* renamed from: f */
    public final void m38293f() {
        Iterator<Operation> it = this.f4541b.iterator();
        while (it.hasNext()) {
            Operation next = it.next();
            if (next.m38284e() == Operation.LifecycleImpact.ADDING) {
                next.m38290a(Operation.State.m38280a(next.m38285d().m38808Fa().getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Operation {
        @NonNull

        /* renamed from: a */
        public State f4550a;
        @NonNull

        /* renamed from: b */
        public LifecycleImpact f4551b;
        @NonNull

        /* renamed from: c */
        public final Fragment f4552c;
        @NonNull

        /* renamed from: d */
        public final List<Runnable> f4553d = new ArrayList();
        @NonNull

        /* renamed from: e */
        public final HashSet<CancellationSignal> f4554e = new HashSet<>();

        /* renamed from: f */
        public boolean f4555f = false;

        /* renamed from: g */
        public boolean f4556g = false;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        public Operation(@NonNull State state, @NonNull LifecycleImpact lifecycleImpact, @NonNull Fragment fragment, @NonNull CancellationSignal cancellationSignal) {
            this.f4550a = state;
            this.f4551b = lifecycleImpact;
            this.f4552c = fragment;
            cancellationSignal.m39897a(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.SpecialEffectsController.Operation.1
                @Override // androidx.core.p007os.CancellationSignal.OnCancelListener
                public void onCancel() {
                    Operation.this.m38292a();
                }
            });
        }

        /* renamed from: a */
        public final void m38292a() {
            if (!m38283f()) {
                this.f4555f = true;
                if (this.f4554e.isEmpty()) {
                    mo38288b();
                    return;
                }
                Iterator it = new ArrayList(this.f4554e).iterator();
                while (it.hasNext()) {
                    ((CancellationSignal) it.next()).m39898a();
                }
            }
        }

        /* renamed from: b */
        public final void m38287b(@NonNull CancellationSignal cancellationSignal) {
            mo38281h();
            this.f4554e.add(cancellationSignal);
        }

        @NonNull
        /* renamed from: c */
        public State m38286c() {
            return this.f4550a;
        }

        @NonNull
        /* renamed from: d */
        public final Fragment m38285d() {
            return this.f4552c;
        }

        @NonNull
        /* renamed from: e */
        public LifecycleImpact m38284e() {
            return this.f4551b;
        }

        /* renamed from: f */
        public final boolean m38283f() {
            return this.f4555f;
        }

        /* renamed from: g */
        public final boolean m38282g() {
            return this.f4556g;
        }

        /* renamed from: h */
        public void mo38281h() {
        }

        @NonNull
        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f4550a + "} {mLifecycleImpact = " + this.f4551b + "} {mFragment = " + this.f4552c + "}";
        }

        @CallSuper
        /* renamed from: b */
        public void mo38288b() {
            if (!this.f4556g) {
                if (FragmentManager.m38535c(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
                }
                this.f4556g = true;
                for (Runnable runnable : this.f4553d) {
                    runnable.run();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            @NonNull
            /* renamed from: a */
            public static State m38280a(int i) {
                if (i == 0) {
                    return VISIBLE;
                }
                if (i == 4) {
                    return INVISIBLE;
                }
                if (i == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i);
            }

            @NonNull
            /* renamed from: b */
            public static State m38278b(@NonNull View view) {
                if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
                    return INVISIBLE;
                }
                return m38280a(view.getVisibility());
            }

            /* renamed from: a */
            public void m38279a(@NonNull View view) {
                int i = C04293.f4547a[ordinal()];
                if (i == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (FragmentManager.m38535c(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                    }
                } else if (i == 2) {
                    if (FragmentManager.m38535c(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                } else if (i == 3) {
                    if (FragmentManager.m38535c(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                } else if (i == 4) {
                    if (FragmentManager.m38535c(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                    }
                    view.setVisibility(4);
                }
            }
        }

        /* renamed from: a */
        public final void m38290a(@NonNull State state, @NonNull LifecycleImpact lifecycleImpact) {
            int i = C04293.f4548b[lifecycleImpact.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (FragmentManager.m38535c(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4552c + " mFinalState = " + this.f4550a + " -> REMOVED. mLifecycleImpact  = " + this.f4551b + " to REMOVING.");
                    }
                    this.f4550a = State.REMOVED;
                    this.f4551b = LifecycleImpact.REMOVING;
                } else if (i == 3 && this.f4550a != State.REMOVED) {
                    if (FragmentManager.m38535c(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4552c + " mFinalState = " + this.f4550a + " -> " + state + ". ");
                    }
                    this.f4550a = state;
                }
            } else if (this.f4550a == State.REMOVED) {
                if (FragmentManager.m38535c(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4552c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f4551b + " to ADDING.");
                }
                this.f4550a = State.VISIBLE;
                this.f4551b = LifecycleImpact.ADDING;
            }
        }

        /* renamed from: a */
        public final void m38289a(@NonNull Runnable runnable) {
            this.f4553d.add(runnable);
        }

        /* renamed from: a */
        public final void m38291a(@NonNull CancellationSignal cancellationSignal) {
            if (this.f4554e.remove(cancellationSignal) && this.f4554e.isEmpty()) {
                mo38288b();
            }
        }
    }

    @Nullable
    /* renamed from: d */
    public Operation.LifecycleImpact m38295d(@NonNull FragmentStateManager fragmentStateManager) {
        Operation a = m38307a(fragmentStateManager.m38422k());
        Operation.LifecycleImpact e = a != null ? a.m38284e() : null;
        Operation b = m38300b(fragmentStateManager.m38422k());
        return (b == null || !(e == null || e == Operation.LifecycleImpact.NONE)) ? e : b.m38284e();
    }

    @NonNull
    /* renamed from: a */
    public static SpecialEffectsController m38308a(@NonNull ViewGroup viewGroup, @NonNull SpecialEffectsControllerFactory specialEffectsControllerFactory) {
        Object tag = viewGroup.getTag(C0351R.C0355id.special_effects_controller_view_tag);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        SpecialEffectsController a = specialEffectsControllerFactory.mo38277a(viewGroup);
        viewGroup.setTag(C0351R.C0355id.special_effects_controller_view_tag, a);
        return a;
    }

    /* renamed from: b */
    public void m38299b(@NonNull FragmentStateManager fragmentStateManager) {
        if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.m38422k());
        }
        m38304a(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, fragmentStateManager);
    }

    /* renamed from: c */
    public void m38298c() {
        if (this.f4544e) {
            this.f4544e = false;
            m38310a();
        }
    }

    @Nullable
    /* renamed from: a */
    public final Operation m38307a(@NonNull Fragment fragment) {
        Iterator<Operation> it = this.f4541b.iterator();
        while (it.hasNext()) {
            Operation next = it.next();
            if (next.m38285d().equals(fragment) && !next.m38283f()) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m38301b() {
        String str;
        String str2;
        boolean J = ViewCompat.m39667J(this.f4540a);
        synchronized (this.f4541b) {
            m38293f();
            Iterator<Operation> it = this.f4541b.iterator();
            while (it.hasNext()) {
                it.next().mo38281h();
            }
            Iterator it2 = new ArrayList(this.f4542c).iterator();
            while (it2.hasNext()) {
                Operation operation = (Operation) it2.next();
                if (FragmentManager.m38535c(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    if (J) {
                        str2 = "";
                    } else {
                        str2 = "Container " + this.f4540a + " is not attached to window. ";
                    }
                    sb.append(str2);
                    sb.append("Cancelling running operation ");
                    sb.append(operation);
                    Log.v("FragmentManager", sb.toString());
                }
                operation.m38292a();
            }
            Iterator it3 = new ArrayList(this.f4541b).iterator();
            while (it3.hasNext()) {
                Operation operation2 = (Operation) it3.next();
                if (FragmentManager.m38535c(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    if (J) {
                        str = "";
                    } else {
                        str = "Container " + this.f4540a + " is not attached to window. ";
                    }
                    sb2.append(str);
                    sb2.append("Cancelling pending operation ");
                    sb2.append(operation2);
                    Log.v("FragmentManager", sb2.toString());
                }
                operation2.m38292a();
            }
        }
    }

    /* renamed from: a */
    public void m38305a(@NonNull Operation.State state, @NonNull FragmentStateManager fragmentStateManager) {
        if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.m38422k());
        }
        m38304a(state, Operation.LifecycleImpact.ADDING, fragmentStateManager);
    }

    /* renamed from: a */
    public void m38306a(@NonNull FragmentStateManager fragmentStateManager) {
        if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.m38422k());
        }
        m38304a(Operation.State.GONE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    /* renamed from: a */
    public final void m38304a(@NonNull Operation.State state, @NonNull Operation.LifecycleImpact lifecycleImpact, @NonNull FragmentStateManager fragmentStateManager) {
        synchronized (this.f4541b) {
            CancellationSignal cancellationSignal = new CancellationSignal();
            Operation a = m38307a(fragmentStateManager.m38422k());
            if (a != null) {
                a.m38290a(state, lifecycleImpact);
                return;
            }
            final FragmentStateManagerOperation fragmentStateManagerOperation = new FragmentStateManagerOperation(state, lifecycleImpact, fragmentStateManager, cancellationSignal);
            this.f4541b.add(fragmentStateManagerOperation);
            fragmentStateManagerOperation.m38289a(new Runnable() { // from class: androidx.fragment.app.SpecialEffectsController.1
                @Override // java.lang.Runnable
                public void run() {
                    if (SpecialEffectsController.this.f4541b.contains(fragmentStateManagerOperation)) {
                        fragmentStateManagerOperation.m38286c().m38279a(fragmentStateManagerOperation.m38285d().f4195I);
                    }
                }
            });
            fragmentStateManagerOperation.m38289a(new Runnable() { // from class: androidx.fragment.app.SpecialEffectsController.2
                @Override // java.lang.Runnable
                public void run() {
                    SpecialEffectsController.this.f4541b.remove(fragmentStateManagerOperation);
                    SpecialEffectsController.this.f4542c.remove(fragmentStateManagerOperation);
                }
            });
        }
    }

    /* renamed from: a */
    public void m38302a(boolean z) {
        this.f4543d = z;
    }

    /* renamed from: a */
    public void m38310a() {
        if (!this.f4544e) {
            if (!ViewCompat.m39667J(this.f4540a)) {
                m38301b();
                this.f4543d = false;
                return;
            }
            synchronized (this.f4541b) {
                if (!this.f4541b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f4542c);
                    this.f4542c.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Operation operation = (Operation) it.next();
                        if (FragmentManager.m38535c(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + operation);
                        }
                        operation.m38292a();
                        if (!operation.m38282g()) {
                            this.f4542c.add(operation);
                        }
                    }
                    m38293f();
                    ArrayList arrayList2 = new ArrayList(this.f4541b);
                    this.f4541b.clear();
                    this.f4542c.addAll(arrayList2);
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((Operation) it2.next()).mo38281h();
                    }
                    mo38303a(arrayList2, this.f4543d);
                    this.f4543d = false;
                }
            }
        }
    }
}
