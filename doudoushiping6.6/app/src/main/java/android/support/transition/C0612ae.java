package android.support.transition;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.util.ArrayMap;
import android.support.p019v4.view.ViewCompat;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: android.support.transition.ae */
/* loaded from: classes3.dex */
public class C0612ae {

    /* renamed from: a */
    private static final String f2628a = "TransitionManager";

    /* renamed from: b */
    private static Transition f2629b = new AutoTransition();

    /* renamed from: e */
    private static ThreadLocal<WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>>> f2630e = new ThreadLocal<>();

    /* renamed from: f */
    private static ArrayList<ViewGroup> f2631f = new ArrayList<>();

    /* renamed from: c */
    private ArrayMap<C0675z, Transition> f2632c = new ArrayMap<>();

    /* renamed from: d */
    private ArrayMap<C0675z, ArrayMap<C0675z, Transition>> f2633d = new ArrayMap<>();

    /* renamed from: a */
    public void m70644a(@AbstractC0208af C0675z zVar, @AbstractC0209ag Transition transition) {
        this.f2632c.put(zVar, transition);
    }

    /* renamed from: a */
    public void m70643a(@AbstractC0208af C0675z zVar, @AbstractC0208af C0675z zVar2, @AbstractC0209ag Transition transition) {
        ArrayMap<C0675z, Transition> arrayMap = this.f2633d.get(zVar2);
        if (arrayMap == null) {
            arrayMap = new ArrayMap<>();
            this.f2633d.put(zVar2, arrayMap);
        }
        arrayMap.put(zVar, transition);
    }

    /* renamed from: c */
    private Transition m70635c(C0675z zVar) {
        C0675z a;
        ArrayMap<C0675z, Transition> arrayMap;
        Transition transition;
        ViewGroup a2 = zVar.m70541a();
        if (a2 != null && (a = C0675z.m70540a(a2)) != null && (arrayMap = this.f2633d.get(zVar)) != null && (transition = arrayMap.get(a)) != null) {
            return transition;
        }
        Transition transition2 = this.f2632c.get(zVar);
        return transition2 != null ? transition2 : f2629b;
    }

    /* renamed from: c */
    private static void m70634c(C0675z zVar, Transition transition) {
        ViewGroup a = zVar.m70541a();
        if (f2631f.contains(a)) {
            return;
        }
        if (transition == null) {
            zVar.m70534c();
            return;
        }
        f2631f.add(a);
        Transition s = transition.clone();
        s.mo70714c(a);
        C0675z a2 = C0675z.m70540a(a);
        if (a2 != null && a2.m70533d()) {
            s.mo70704d(true);
        }
        m70633c(a, s);
        zVar.m70534c();
        m70636b(a, s);
    }

    /* renamed from: a */
    static ArrayMap<ViewGroup, ArrayList<Transition>> m70646a() {
        WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>> weakReference = f2630e.get();
        if (weakReference == null || weakReference.get() == null) {
            WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>> weakReference2 = new WeakReference<>(new ArrayMap());
            f2630e.set(weakReference2);
            weakReference = weakReference2;
        }
        return weakReference.get();
    }

    /* renamed from: b */
    private static void m70636b(ViewGroup viewGroup, Transition transition) {
        if (transition != null && viewGroup != null) {
            View$OnAttachStateChangeListenerC0613a aVar = new View$OnAttachStateChangeListenerC0613a(transition, viewGroup);
            viewGroup.addOnAttachStateChangeListener(aVar);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.ae$a */
    /* loaded from: classes3.dex */
    public static class View$OnAttachStateChangeListenerC0613a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        Transition f2634a;

        /* renamed from: b */
        ViewGroup f2635b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        View$OnAttachStateChangeListenerC0613a(Transition transition, ViewGroup viewGroup) {
            this.f2634a = transition;
            this.f2635b = viewGroup;
        }

        /* renamed from: a */
        private void m70632a() {
            this.f2635b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f2635b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m70632a();
            C0612ae.f2631f.remove(this.f2635b);
            ArrayList<Transition> arrayList = C0612ae.m70646a().get(this.f2635b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().mo70702e(this.f2635b);
                }
            }
            this.f2634a.m70771c(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m70632a();
            if (!C0612ae.f2631f.remove(this.f2635b)) {
                return true;
            }
            final ArrayMap<ViewGroup, ArrayList<Transition>> a = C0612ae.m70646a();
            ArrayList<Transition> arrayList = a.get(this.f2635b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                a.put(this.f2635b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f2634a);
            this.f2634a.mo70743a(new C0611ad() { // from class: android.support.transition.ae.a.1
                @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
                /* renamed from: b */
                public void mo70631b(@AbstractC0208af Transition transition) {
                    ((ArrayList) a.get(View$OnAttachStateChangeListenerC0613a.this.f2635b)).remove(transition);
                }
            });
            this.f2634a.m70785a(this.f2635b, false);
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).mo70702e(this.f2635b);
                }
            }
            this.f2634a.m70786a(this.f2635b);
            return true;
        }
    }

    /* renamed from: c */
    private static void m70633c(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = m70646a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().pause(viewGroup);
            }
        }
        if (transition != null) {
            transition.m70785a(viewGroup, true);
        }
        C0675z a = C0675z.m70540a(viewGroup);
        if (a != null) {
            a.m70536b();
        }
    }

    /* renamed from: a */
    public void m70645a(@AbstractC0208af C0675z zVar) {
        m70634c(zVar, m70635c(zVar));
    }

    /* renamed from: b */
    public static void m70639b(@AbstractC0208af C0675z zVar) {
        m70634c(zVar, f2629b);
    }

    /* renamed from: b */
    public static void m70638b(@AbstractC0208af C0675z zVar, @AbstractC0209ag Transition transition) {
        m70634c(zVar, transition);
    }

    /* renamed from: a */
    public static void m70642a(@AbstractC0208af ViewGroup viewGroup) {
        m70641a(viewGroup, (Transition) null);
    }

    /* renamed from: a */
    public static void m70641a(@AbstractC0208af ViewGroup viewGroup, @AbstractC0209ag Transition transition) {
        if (!f2631f.contains(viewGroup) && ViewCompat.isLaidOut(viewGroup)) {
            f2631f.add(viewGroup);
            if (transition == null) {
                transition = f2629b;
            }
            Transition s = transition.clone();
            m70633c(viewGroup, s);
            C0675z.m70539a(viewGroup, null);
            m70636b(viewGroup, s);
        }
    }

    /* renamed from: b */
    public static void m70637b(ViewGroup viewGroup) {
        f2631f.remove(viewGroup);
        ArrayList<Transition> arrayList = m70646a().get(viewGroup);
        if (!(arrayList == null || arrayList.isEmpty())) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((Transition) arrayList2.get(size)).mo70725b(viewGroup);
            }
        }
    }
}
