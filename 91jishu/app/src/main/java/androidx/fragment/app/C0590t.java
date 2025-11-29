package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p034h.C1038a;

/* renamed from: androidx.fragment.app.t */
/* loaded from: classes.dex */
class C0590t extends AbstractC0596u {

    /* renamed from: androidx.fragment.app.t$a */
    /* loaded from: classes.dex */
    class C0591a extends Transition.EpicenterCallback {

        /* renamed from: a */
        final /* synthetic */ Rect f3248a;

        C0591a(Rect rect) {
            this.f3248a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f3248a;
        }
    }

    /* renamed from: androidx.fragment.app.t$b */
    /* loaded from: classes.dex */
    class C0592b implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ View f3250a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f3251b;

        C0592b(View view, ArrayList arrayList) {
            this.f3250a = view;
            this.f3251b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f3250a.setVisibility(8);
            int size = this.f3251b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f3251b.get(i)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }
    }

    /* renamed from: androidx.fragment.app.t$c */
    /* loaded from: classes.dex */
    class C0593c implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ Object f3253a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f3254b;

        /* renamed from: c */
        final /* synthetic */ Object f3255c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f3256d;

        /* renamed from: e */
        final /* synthetic */ Object f3257e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f3258f;

        C0593c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f3253a = obj;
            this.f3254b = arrayList;
            this.f3255c = obj2;
            this.f3256d = arrayList2;
            this.f3257e = obj3;
            this.f3258f = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f3253a;
            if (obj != null) {
                C0590t.this.mo21067q(obj, this.f3254b, null);
            }
            Object obj2 = this.f3255c;
            if (obj2 != null) {
                C0590t.this.mo21067q(obj2, this.f3256d, null);
            }
            Object obj3 = this.f3257e;
            if (obj3 != null) {
                C0590t.this.mo21067q(obj3, this.f3258f, null);
            }
        }
    }

    /* renamed from: androidx.fragment.app.t$d */
    /* loaded from: classes.dex */
    class C0594d implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ Runnable f3260a;

        C0594d(Runnable runnable) {
            this.f3260a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f3260a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* renamed from: androidx.fragment.app.t$e */
    /* loaded from: classes.dex */
    class C0595e extends Transition.EpicenterCallback {

        /* renamed from: a */
        final /* synthetic */ Rect f3262a;

        C0595e(Rect rect) {
            this.f3262a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f3262a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f3262a;
        }
    }

    /* renamed from: C */
    private static boolean m24014C(Transition transition) {
        return !AbstractC0596u.m24007l(transition.getTargetIds()) || !AbstractC0596u.m24007l(transition.getTargetNames()) || !AbstractC0596u.m24007l(transition.getTargetTypes());
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: A */
    public void mo21078A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            mo21067q(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: B */
    public Object mo21077B(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: a */
    public void mo21075a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: b */
    public void mo21074b(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo21074b(transitionSet.getTransitionAt(i), arrayList);
                i++;
            }
        } else if (m24014C(transition) || !AbstractC0596u.m24007l(transition.getTargets())) {
        } else {
            int size = arrayList.size();
            while (i < size) {
                transition.addTarget(arrayList.get(i));
                i++;
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: c */
    public void mo21073c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: e */
    public boolean mo21072e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: g */
    public Object mo21071g(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: m */
    public Object mo21070m(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().addTransition(transition).addTransition(transition2).setOrdering(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 != null) {
            TransitionSet transitionSet = new TransitionSet();
            if (transition != null) {
                transitionSet.addTransition(transition);
            }
            transitionSet.addTransition(transition3);
            return transitionSet;
        }
        return transition;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: n */
    public Object mo21069n(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: p */
    public void mo21068p(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).removeTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: q */
    public void mo21067q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo21067q(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m24014C(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                transition.addTarget(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.removeTarget(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: r */
    public void mo21066r(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new C0592b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: t */
    public void mo21065t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new C0593c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: u */
    public void mo21064u(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new C0595e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: v */
    public void mo21063v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m24008k(view, rect);
            ((Transition) obj).setEpicenterCallback(new C0591a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: w */
    public void mo24004w(Fragment fragment, Object obj, C1038a c1038a, Runnable runnable) {
        ((Transition) obj).addListener(new C0594d(runnable));
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: z */
    public void mo21062z(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC0596u.m24013d(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        mo21074b(transitionSet, arrayList);
    }
}
