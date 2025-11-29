package tencent.p768y0;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import tencent.p334k0.CancellationSignal;

/* renamed from: tencent.y0.r0 */
/* loaded from: classes.dex */
public class FragmentTransitionCompat21 extends FragmentTransitionImpl {

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: tencent.y0.r0$a */
    /* loaded from: classes.dex */
    public class C6911a extends Transition.EpicenterCallback {

        /* renamed from: a */
        public final /* synthetic */ Rect f26101a;

        public C6911a(FragmentTransitionCompat21 r0Var, Rect rect) {
            this.f26101a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f26101a;
        }
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: tencent.y0.r0$b */
    /* loaded from: classes.dex */
    public class C6912b implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ View f26102a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f26103b;

        public C6912b(FragmentTransitionCompat21 r0Var, View view, ArrayList arrayList) {
            this.f26102a = view;
            this.f26103b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f26102a.setVisibility(8);
            int size = this.f26103b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f26103b.get(i)).setVisibility(0);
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

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: tencent.y0.r0$c */
    /* loaded from: classes.dex */
    public class C6913c implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ Object f26104a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f26105b;

        /* renamed from: c */
        public final /* synthetic */ Object f26106c;

        /* renamed from: d */
        public final /* synthetic */ ArrayList f26107d;

        /* renamed from: e */
        public final /* synthetic */ Object f26108e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList f26109f;

        public C6913c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f26104a = obj;
            this.f26105b = arrayList;
            this.f26106c = obj2;
            this.f26107d = arrayList2;
            this.f26108e = obj3;
            this.f26109f = arrayList3;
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
            Object obj = this.f26104a;
            if (obj != null) {
                FragmentTransitionCompat21.this.mo853p(obj, this.f26105b, null);
            }
            Object obj2 = this.f26106c;
            if (obj2 != null) {
                FragmentTransitionCompat21.this.mo853p(obj2, this.f26107d, null);
            }
            Object obj3 = this.f26108e;
            if (obj3 != null) {
                FragmentTransitionCompat21.this.mo853p(obj3, this.f26109f, null);
            }
        }
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: tencent.y0.r0$d */
    /* loaded from: classes.dex */
    public class C6914d implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ Runnable f26110a;

        public C6914d(FragmentTransitionCompat21 r0Var, Runnable runnable) {
            this.f26110a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f26110a.run();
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

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: tencent.y0.r0$e */
    /* loaded from: classes.dex */
    public class C6915e extends Transition.EpicenterCallback {

        /* renamed from: a */
        public final /* synthetic */ Rect f26111a;

        public C6915e(FragmentTransitionCompat21 r0Var, Rect rect) {
            this.f26111a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f26111a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f26111a;
        }
    }

    /* renamed from: z */
    public static boolean m869z(Transition transition) {
        return !FragmentTransitionImpl.m858k(transition.getTargetIds()) || !FragmentTransitionImpl.m858k(transition.getTargetNames()) || !FragmentTransitionImpl.m858k(transition.getTargetTypes());
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: a */
    public void mo868a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: b */
    public void mo867b(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int transitionCount = transitionSet.getTransitionCount();
                while (i < transitionCount) {
                    mo867b(transitionSet.getTransitionAt(i), arrayList);
                    i++;
                }
            } else if (!m869z(transition) && FragmentTransitionImpl.m858k(transition.getTargets())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.addTarget(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: c */
    public void mo866c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: e */
    public boolean mo864e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: g */
    public Object mo862g(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: l */
    public Object mo857l(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().addTransition(transition).addTransition(transition2).setOrdering(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.addTransition(transition);
        }
        transitionSet.addTransition(transition3);
        return transitionSet;
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: m */
    public Object mo856m(Object obj, Object obj2, Object obj3) {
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

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: o */
    public void mo854o(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).removeTarget(view);
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: p */
    public void mo853p(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo853p(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m869z(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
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

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: q */
    public void mo852q(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new C6912b(this, view, arrayList));
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: r */
    public void mo851r(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new C6913c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: s */
    public void mo850s(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new C6915e(this, rect));
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: t */
    public void mo849t(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m859j(view, rect);
            ((Transition) obj).setEpicenterCallback(new C6911a(this, rect));
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: u */
    public void mo848u(Fragment mVar, Object obj, CancellationSignal aVar, Runnable runnable) {
        ((Transition) obj).addListener(new C6914d(this, runnable));
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: w */
    public void mo846w(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            FragmentTransitionImpl.m865d(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        mo867b(transitionSet, arrayList);
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: x */
    public void mo845x(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            mo853p(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: y */
    public Object mo844y(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }
}
