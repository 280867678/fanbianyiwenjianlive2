package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.p013b.ArrayMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.transition.u */
/* loaded from: classes.dex */
public class TransitionManager {

    /* renamed from: b */
    private static final String f8869b = "TransitionManager";

    /* renamed from: d */
    private ArrayMap<Scene, Transition> f8872d = new ArrayMap<>();

    /* renamed from: e */
    private ArrayMap<Scene, ArrayMap<Scene, Transition>> f8873e = new ArrayMap<>();

    /* renamed from: c */
    private static Transition f8870c = new AutoTransition();

    /* renamed from: f */
    private static ThreadLocal<WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>>> f8871f = new ThreadLocal<>();

    /* renamed from: a */
    static ArrayList<ViewGroup> f8868a = new ArrayList<>();

    /* renamed from: a */
    public void m35392a(@NonNull Scene oVar, @Nullable Transition transition) {
        this.f8872d.put(oVar, transition);
    }

    /* renamed from: a */
    public void m35391a(@NonNull Scene oVar, @NonNull Scene oVar2, @Nullable Transition transition) {
        ArrayMap<Scene, Transition> aVar = this.f8873e.get(oVar2);
        if (aVar == null) {
            aVar = new ArrayMap<>();
            this.f8873e.put(oVar2, aVar);
        }
        aVar.put(oVar, transition);
    }

    /* renamed from: c */
    private Transition m35385c(Scene oVar) {
        Scene a;
        ArrayMap<Scene, Transition> aVar;
        Transition transition;
        ViewGroup a2 = oVar.m35421a();
        if (a2 != null && (a = Scene.m35420a(a2)) != null && (aVar = this.f8873e.get(oVar)) != null && (transition = aVar.get(a)) != null) {
            return transition;
        }
        Transition transition2 = this.f8872d.get(oVar);
        return transition2 != null ? transition2 : f8870c;
    }

    /* renamed from: c */
    private static void m35384c(Scene oVar, Transition transition) {
        ViewGroup a = oVar.m35421a();
        if (f8868a.contains(a)) {
            return;
        }
        if (transition == null) {
            oVar.m35414c();
            return;
        }
        f8868a.add(a);
        Transition s = transition.clone();
        s.mo35563c(a);
        Scene a2 = Scene.m35420a(a);
        if (a2 != null && a2.m35413d()) {
            s.mo35551d(true);
        }
        m35386c(a, s);
        oVar.m35414c();
        m35389b(a, s);
    }

    /* renamed from: a */
    static ArrayMap<ViewGroup, ArrayList<Transition>> m35396a() {
        ArrayMap<ViewGroup, ArrayList<Transition>> aVar;
        WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>> weakReference = f8871f.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        ArrayMap<ViewGroup, ArrayList<Transition>> aVar2 = new ArrayMap<>();
        f8871f.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    /* renamed from: b */
    private static void m35389b(ViewGroup viewGroup, Transition transition) {
        if (transition != null && viewGroup != null) {
            View$OnAttachStateChangeListenerC1196a aVar = new View$OnAttachStateChangeListenerC1196a(transition, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionManager.java */
    /* renamed from: androidx.transition.u$a */
    /* loaded from: classes.dex */
    public static class View$OnAttachStateChangeListenerC1196a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        Transition f8874a;

        /* renamed from: b */
        ViewGroup f8875b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        View$OnAttachStateChangeListenerC1196a(Transition transition, ViewGroup viewGroup) {
            this.f8874a = transition;
            this.f8875b = viewGroup;
        }

        /* renamed from: a */
        private void m35383a() {
            this.f8875b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f8875b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m35383a();
            TransitionManager.f8868a.remove(this.f8875b);
            ArrayList<Transition> arrayList = TransitionManager.m35396a().get(this.f8875b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo35546f(this.f8875b);
                }
            }
            this.f8874a.m35613c(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m35383a();
            if (!TransitionManager.f8868a.remove(this.f8875b)) {
                return true;
            }
            final ArrayMap<ViewGroup, ArrayList<Transition>> a = TransitionManager.m35396a();
            ArrayList<Transition> arrayList = a.get(this.f8875b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                a.put(this.f8875b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f8874a);
            this.f8874a.mo35583a(new TransitionListenerAdapter() { // from class: androidx.transition.u.a.1
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1164d
                /* renamed from: b */
                public void mo6274b(@NonNull Transition transition) {
                    ((ArrayList) a.get(View$OnAttachStateChangeListenerC1196a.this.f8875b)).remove(transition);
                }
            });
            this.f8874a.m35634a(this.f8875b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo35546f(this.f8875b);
                }
            }
            this.f8874a.m35635a(this.f8875b);
            return true;
        }
    }

    /* renamed from: c */
    private static void m35386c(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = m35396a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo35549e(viewGroup);
            }
        }
        if (transition != null) {
            transition.m35634a(viewGroup, true);
        }
        Scene a = Scene.m35420a(viewGroup);
        if (a != null) {
            a.m35416b();
        }
    }

    /* renamed from: a */
    public void m35393a(@NonNull Scene oVar) {
        m35384c(oVar, m35385c(oVar));
    }

    /* renamed from: b */
    public static void m35388b(@NonNull Scene oVar) {
        m35384c(oVar, f8870c);
    }

    /* renamed from: b */
    public static void m35387b(@NonNull Scene oVar, @Nullable Transition transition) {
        m35384c(oVar, transition);
    }

    /* renamed from: a */
    public static void m35395a(@NonNull ViewGroup viewGroup) {
        m35394a(viewGroup, (Transition) null);
    }

    /* renamed from: a */
    public static void m35394a(@NonNull ViewGroup viewGroup, @Nullable Transition transition) {
        if (!f8868a.contains(viewGroup) && ViewCompat.m39035ag(viewGroup)) {
            f8868a.add(viewGroup);
            if (transition == null) {
                transition = f8870c;
            }
            Transition s = transition.clone();
            m35386c(viewGroup, s);
            Scene.m35419a(viewGroup, null);
            m35389b(viewGroup, s);
        }
    }

    /* renamed from: b */
    public static void m35390b(ViewGroup viewGroup) {
        f8868a.remove(viewGroup);
        ArrayList<Transition> arrayList = m35396a().get(viewGroup);
        if (!(arrayList == null || arrayList.isEmpty())) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((Transition) arrayList2.get(size)).mo35572b(viewGroup);
            }
        }
    }
}
