package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TransitionManager.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: c  reason: collision with root package name */
    private static final String f2058c = "TransitionManager";

    /* renamed from: d  reason: collision with root package name */
    private static Transition f2059d = new AutoTransition();
    private static ThreadLocal<WeakReference<b.b.a<ViewGroup, ArrayList<Transition>>>> e = new ThreadLocal<>();
    static ArrayList<ViewGroup> f = new ArrayList<>();

    /* renamed from: a  reason: collision with root package name */
    private b.b.a<o, Transition> f2060a = new b.b.a<>();

    /* renamed from: b  reason: collision with root package name */
    private b.b.a<o, b.b.a<o, Transition>> f2061b = new b.b.a<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionManager.java */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        Transition o0;
        ViewGroup p0;

        /* compiled from: TransitionManager.java */
        /* renamed from: androidx.transition.t$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0061a extends s {
            final /* synthetic */ b.b.a o0;

            C0061a(b.b.a aVar) {
                this.o0 = aVar;
            }

            @Override // androidx.transition.s, androidx.transition.Transition.g
            public void c(@NonNull Transition transition) {
                ((ArrayList) this.o0.get(a.this.p0)).remove(transition);
            }
        }

        a(Transition transition, ViewGroup viewGroup) {
            this.o0 = transition;
            this.p0 = viewGroup;
        }

        private void a() {
            this.p0.getViewTreeObserver().removeOnPreDrawListener(this);
            this.p0.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!t.f.remove(this.p0)) {
                return true;
            }
            b.b.a<ViewGroup, ArrayList<Transition>> a2 = t.a();
            ArrayList<Transition> arrayList = a2.get(this.p0);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                a2.put(this.p0, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.o0);
            this.o0.a(new C0061a(a2));
            this.o0.a(this.p0, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).e(this.p0);
                }
            }
            this.o0.b(this.p0);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            t.f.remove(this.p0);
            ArrayList<Transition> arrayList = t.a().get(this.p0);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().e(this.p0);
                }
            }
            this.o0.a(true);
        }
    }

    private Transition b(o oVar) {
        o a2;
        b.b.a<o, Transition> aVar;
        Transition transition;
        ViewGroup c2 = oVar.c();
        if (c2 != null && (a2 = o.a(c2)) != null && (aVar = this.f2061b.get(oVar)) != null && (transition = aVar.get(a2)) != null) {
            return transition;
        }
        Transition transition2 = this.f2060a.get(oVar);
        return transition2 != null ? transition2 : f2059d;
    }

    private static void c(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().c((View) viewGroup);
            }
        }
        if (transition != null) {
            transition.a(viewGroup, true);
        }
        o a2 = o.a(viewGroup);
        if (a2 != null) {
            a2.b();
        }
    }

    public void a(@NonNull o oVar, @Nullable Transition transition) {
        this.f2060a.put(oVar, transition);
    }

    public void a(@NonNull o oVar, @NonNull o oVar2, @Nullable Transition transition) {
        b.b.a<o, Transition> aVar = this.f2061b.get(oVar2);
        if (aVar == null) {
            aVar = new b.b.a<>();
            this.f2061b.put(oVar2, aVar);
        }
        aVar.put(oVar, transition);
    }

    static b.b.a<ViewGroup, ArrayList<Transition>> a() {
        b.b.a<ViewGroup, ArrayList<Transition>> aVar;
        WeakReference<b.b.a<ViewGroup, ArrayList<Transition>>> weakReference = e.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        b.b.a<ViewGroup, ArrayList<Transition>> aVar2 = new b.b.a<>();
        e.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private static void b(o oVar, Transition transition) {
        ViewGroup c2 = oVar.c();
        if (f.contains(c2)) {
            return;
        }
        if (transition == null) {
            oVar.a();
            return;
        }
        f.add(c2);
        Transition clone = transition.clone();
        clone.c(c2);
        o a2 = o.a(c2);
        if (a2 != null && a2.d()) {
            clone.b(true);
        }
        c(c2, clone);
        oVar.a();
        b(c2, clone);
    }

    public static void c(@NonNull o oVar) {
        b(oVar, f2059d);
    }

    public static void c(@NonNull o oVar, @Nullable Transition transition) {
        b(oVar, transition);
    }

    public void a(@NonNull o oVar) {
        b(oVar, b(oVar));
    }

    public static void a(@NonNull ViewGroup viewGroup) {
        a(viewGroup, (Transition) null);
    }

    public static void a(@NonNull ViewGroup viewGroup, @Nullable Transition transition) {
        if (!f.contains(viewGroup) && ViewCompat.q0(viewGroup)) {
            f.add(viewGroup);
            if (transition == null) {
                transition = f2059d;
            }
            Transition clone = transition.clone();
            c(viewGroup, clone);
            o.a(viewGroup, null);
            b(viewGroup, clone);
        }
    }

    private static void b(ViewGroup viewGroup, Transition transition) {
        if (transition != null && viewGroup != null) {
            a aVar = new a(transition, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    public static void b(ViewGroup viewGroup) {
        f.remove(viewGroup);
        ArrayList<Transition> arrayList = a().get(viewGroup);
        if (!(arrayList == null || arrayList.isEmpty())) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((Transition) arrayList2.get(size)).a(viewGroup);
            }
        }
    }
}
