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
    private static final String f7483b = "TransitionManager";

    /* renamed from: d */
    private ArrayMap<Scene, Transition> f7486d = new ArrayMap<>();

    /* renamed from: e */
    private ArrayMap<Scene, ArrayMap<Scene, Transition>> f7487e = new ArrayMap<>();

    /* renamed from: c */
    private static Transition f7484c = new AutoTransition();

    /* renamed from: f */
    private static ThreadLocal<WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>>> f7485f = new ThreadLocal<>();

    /* renamed from: a */
    static ArrayList<ViewGroup> f7482a = new ArrayList<>();

    /* renamed from: a */
    public void m31406a(@NonNull Scene oVar, @Nullable Transition transition) {
        this.f7486d.put(oVar, transition);
    }

    /* renamed from: a */
    public void m31405a(@NonNull Scene oVar, @NonNull Scene oVar2, @Nullable Transition transition) {
        ArrayMap<Scene, Transition> aVar = this.f7487e.get(oVar2);
        if (aVar == null) {
            aVar = new ArrayMap<>();
            this.f7487e.put(oVar2, aVar);
        }
        aVar.put(oVar, transition);
    }

    /* renamed from: c */
    private Transition m31399c(Scene oVar) {
        Scene a;
        ArrayMap<Scene, Transition> aVar;
        Transition transition;
        ViewGroup a2 = oVar.m31435a();
        if (a2 != null && (a = Scene.m31434a(a2)) != null && (aVar = this.f7487e.get(oVar)) != null && (transition = aVar.get(a)) != null) {
            return transition;
        }
        Transition transition2 = this.f7486d.get(oVar);
        return transition2 != null ? transition2 : f7484c;
    }

    /* renamed from: c */
    private static void m31398c(Scene oVar, Transition transition) {
        ViewGroup a = oVar.m31435a();
        if (f7482a.contains(a)) {
            return;
        }
        if (transition == null) {
            oVar.m31428c();
            return;
        }
        f7482a.add(a);
        Transition s = transition.clone();
        s.mo31577c(a);
        Scene a2 = Scene.m31434a(a);
        if (a2 != null && a2.m31427d()) {
            s.mo31565d(true);
        }
        m31400c(a, s);
        oVar.m31428c();
        m31403b(a, s);
    }

    /* renamed from: a */
    static ArrayMap<ViewGroup, ArrayList<Transition>> m31410a() {
        ArrayMap<ViewGroup, ArrayList<Transition>> aVar;
        WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>> weakReference = f7485f.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        ArrayMap<ViewGroup, ArrayList<Transition>> aVar2 = new ArrayMap<>();
        f7485f.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    /* renamed from: b */
    private static void m31403b(ViewGroup viewGroup, Transition transition) {
        if (transition != null && viewGroup != null) {
            View$OnAttachStateChangeListenerC1035a aVar = new View$OnAttachStateChangeListenerC1035a(transition, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionManager.java */
    /* renamed from: androidx.transition.u$a */
    /* loaded from: classes.dex */
    public static class View$OnAttachStateChangeListenerC1035a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        Transition f7488a;

        /* renamed from: b */
        ViewGroup f7489b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        View$OnAttachStateChangeListenerC1035a(Transition transition, ViewGroup viewGroup) {
            this.f7488a = transition;
            this.f7489b = viewGroup;
        }

        /* renamed from: a */
        private void m31397a() {
            this.f7489b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f7489b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m31397a();
            TransitionManager.f7482a.remove(this.f7489b);
            ArrayList<Transition> arrayList = TransitionManager.m31410a().get(this.f7489b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo31560f(this.f7489b);
                }
            }
            this.f7488a.m31627c(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m31397a();
            if (!TransitionManager.f7482a.remove(this.f7489b)) {
                return true;
            }
            final ArrayMap<ViewGroup, ArrayList<Transition>> a = TransitionManager.m31410a();
            ArrayList<Transition> arrayList = a.get(this.f7489b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                a.put(this.f7489b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f7488a);
            this.f7488a.mo31597a(new TransitionListenerAdapter() { // from class: androidx.transition.u.a.1
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.AbstractC1003d
                /* renamed from: b */
                public void mo10581b(@NonNull Transition transition) {
                    ((ArrayList) a.get(View$OnAttachStateChangeListenerC1035a.this.f7489b)).remove(transition);
                }
            });
            this.f7488a.m31648a(this.f7489b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo31560f(this.f7489b);
                }
            }
            this.f7488a.m31649a(this.f7489b);
            return true;
        }
    }

    /* renamed from: c */
    private static void m31400c(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = m31410a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo31563e(viewGroup);
            }
        }
        if (transition != null) {
            transition.m31648a(viewGroup, true);
        }
        Scene a = Scene.m31434a(viewGroup);
        if (a != null) {
            a.m31430b();
        }
    }

    /* renamed from: a */
    public void m31407a(@NonNull Scene oVar) {
        m31398c(oVar, m31399c(oVar));
    }

    /* renamed from: b */
    public static void m31402b(@NonNull Scene oVar) {
        m31398c(oVar, f7484c);
    }

    /* renamed from: b */
    public static void m31401b(@NonNull Scene oVar, @Nullable Transition transition) {
        m31398c(oVar, transition);
    }

    /* renamed from: a */
    public static void m31409a(@NonNull ViewGroup viewGroup) {
        m31408a(viewGroup, (Transition) null);
    }

    /* renamed from: a */
    public static void m31408a(@NonNull ViewGroup viewGroup, @Nullable Transition transition) {
        if (!f7482a.contains(viewGroup) && ViewCompat.m35274ae(viewGroup)) {
            f7482a.add(viewGroup);
            if (transition == null) {
                transition = f7484c;
            }
            Transition s = transition.clone();
            m31400c(viewGroup, s);
            Scene.m31433a(viewGroup, null);
            m31403b(viewGroup, s);
        }
    }

    /* renamed from: b */
    public static void m31404b(ViewGroup viewGroup) {
        f7482a.remove(viewGroup);
        ArrayList<Transition> arrayList = m31410a().get(viewGroup);
        if (!(arrayList == null || arrayList.isEmpty())) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((Transition) arrayList2.get(size)).mo31586b(viewGroup);
            }
        }
    }
}
