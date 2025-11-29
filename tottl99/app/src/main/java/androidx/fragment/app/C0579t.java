package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p034h.C1020a;

/* renamed from: androidx.fragment.app.t */
/* loaded from: classes.dex */
class C0579t extends AbstractC0585u {

    /* renamed from: androidx.fragment.app.t$a */
    /* loaded from: classes.dex */
    class C0580a extends Transition.EpicenterCallback {

        /* renamed from: a */
        final /* synthetic */ Rect f3247a;

        C0580a(Rect rect) {
            this.f3247a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f3247a;
        }
    }

    /* renamed from: androidx.fragment.app.t$b */
    /* loaded from: classes.dex */
    class C0581b implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ View f3249a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f3250b;

        C0581b(View view, ArrayList arrayList) {
            this.f3249a = view;
            this.f3250b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f3249a.setVisibility(8);
            int size = this.f3250b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f3250b.get(i)).setVisibility(0);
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
    class C0582c implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ Object f3252a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f3253b;

        /* renamed from: c */
        final /* synthetic */ Object f3254c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f3255d;

        /* renamed from: e */
        final /* synthetic */ Object f3256e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f3257f;

        C0582c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f3252a = obj;
            this.f3253b = arrayList;
            this.f3254c = obj2;
            this.f3255d = arrayList2;
            this.f3256e = obj3;
            this.f3257f = arrayList3;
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
            Object obj = this.f3252a;
            if (obj != null) {
                C0579t.this.mo3495q(obj, this.f3253b, null);
            }
            Object obj2 = this.f3254c;
            if (obj2 != null) {
                C0579t.this.mo3495q(obj2, this.f3255d, null);
            }
            Object obj3 = this.f3256e;
            if (obj3 != null) {
                C0579t.this.mo3495q(obj3, this.f3257f, null);
            }
        }
    }

    /* renamed from: androidx.fragment.app.t$d */
    /* loaded from: classes.dex */
    class C0583d implements Transition.TransitionListener {

        /* renamed from: a */
        final /* synthetic */ Runnable f3259a;

        C0583d(Runnable runnable) {
            this.f3259a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f3259a.run();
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
    class C0584e extends Transition.EpicenterCallback {

        /* renamed from: a */
        final /* synthetic */ Rect f3261a;

        C0584e(Rect rect) {
            this.f3261a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f3261a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f3261a;
        }
    }

    /* renamed from: C */
    private static boolean m3168C(Transition transition) {
        return !AbstractC0585u.m3189l(transition.getTargetIds()) || !AbstractC0585u.m3189l(transition.getTargetNames()) || !AbstractC0585u.m3189l(transition.getTargetTypes());
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: A */
    public void mo3485A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            mo3495q(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: B */
    public Object mo3486B(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: a */
    public void mo3487a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: b */
    public void mo3488b(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo3488b(transitionSet.getTransitionAt(i), arrayList);
                i++;
            }
        } else if (m3168C(transition) || !AbstractC0585u.m3189l(transition.getTargets())) {
        } else {
            int size = arrayList.size();
            while (i < size) {
                transition.addTarget(arrayList.get(i));
                i++;
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: c */
    public void mo3489c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: e */
    public boolean mo3490e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: g */
    public Object mo3491g(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: m */
    public Object mo3492m(Object obj, Object obj2, Object obj3) {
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

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: n */
    public Object mo3493n(Object obj, Object obj2, Object obj3) {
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

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: p */
    public void mo3494p(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).removeTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: q */
    public void mo3495q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo3495q(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m3168C(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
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

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: r */
    public void mo3496r(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new C0581b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: t */
    public void mo3497t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new C0582c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: u */
    public void mo3498u(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new C0584e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: v */
    public void mo3499v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            mo3521k(view, rect);
            ((Transition) obj).setEpicenterCallback(new C0580a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: w */
    public void mo3500w(Fragment fragment, Object obj, C1020a c1020a, Runnable runnable) {
        ((Transition) obj).addListener(new C0583d(runnable));
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: z */
    public void mo3501z(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC0585u.m3186d(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        mo3488b(transitionSet, arrayList);
    }
}
