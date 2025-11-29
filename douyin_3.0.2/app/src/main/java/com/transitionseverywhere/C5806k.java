package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.p013b.ArrayMap;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C5833l;
import com.transitionseverywhere.utils.C5840n;
import com.transitionseverywhere.utils.ViewGroupOverlayUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TransitionManager.java */
/* renamed from: com.transitionseverywhere.k */
/* loaded from: classes2.dex */
public class C5806k {

    /* renamed from: c */
    private static String f31083c = "TransitionManager";

    /* renamed from: d */
    private static Transition f31084d = new AutoTransition();

    /* renamed from: e */
    private static final String[] f31085e = new String[0];

    /* renamed from: f */
    private static ArrayList<ViewGroup> f31086f = new ArrayList<>();

    /* renamed from: a */
    ArrayMap<C5803h, Transition> f31087a = new ArrayMap<>();

    /* renamed from: b */
    ArrayMap<C5803h, ArrayMap<C5803h, Transition>> f31088b = new ArrayMap<>();

    /* renamed from: a */
    public void m4610a(Transition transition) {
        f31084d = transition;
    }

    /* renamed from: a */
    public static Transition m4615a() {
        return f31084d;
    }

    /* renamed from: a */
    public void m4608a(C5803h hVar, Transition transition) {
        this.f31087a.put(hVar, transition);
    }

    /* renamed from: a */
    public void m4607a(C5803h hVar, C5803h hVar2, Transition transition) {
        ArrayMap<C5803h, Transition> aVar = this.f31088b.get(hVar2);
        if (aVar == null) {
            aVar = new ArrayMap<>();
            this.f31088b.put(hVar2, aVar);
        }
        aVar.put(hVar, transition);
    }

    /* renamed from: c */
    private Transition m4596c(C5803h hVar) {
        C5803h a;
        ArrayMap<C5803h, Transition> aVar;
        Transition transition;
        ViewGroup a2 = hVar.m4636a();
        if (a2 != null && (a = C5803h.m4635a(a2)) != null && (aVar = this.f31088b.get(hVar)) != null && (transition = aVar.get(a)) != null) {
            return transition;
        }
        Transition transition2 = this.f31087a.get(hVar);
        return transition2 != null ? transition2 : f31084d;
    }

    /* renamed from: c */
    private static void m4595c(C5803h hVar, Transition transition) {
        ViewGroup a = hVar.m4636a();
        if (!f31086f.contains(a)) {
            Transition transition2 = null;
            if (m4606b()) {
                f31086f.add(a);
                if (transition != null) {
                    transition2 = transition.clone();
                    transition2.mo4726b(a);
                }
                C5803h a2 = C5803h.m4635a(a);
                if (!(a2 == null || transition2 == null || !a2.m4628d())) {
                    transition2.mo4700d(true);
                }
            }
            m4597c(a, transition2);
            hVar.m4629c();
            m4603b(a, transition2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static ArrayList<Transition> m4594d(ViewGroup viewGroup) {
        ArrayList<Transition> arrayList = (ArrayList) viewGroup.getTag(C5761R.C5762id.runningTransitions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<Transition> arrayList2 = new ArrayList<>();
        viewGroup.setTag(C5761R.C5762id.runningTransitions, arrayList2);
        return arrayList2;
    }

    @TargetApi(12)
    /* renamed from: b */
    private static void m4603b(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null || !m4606b()) {
            f31086f.remove(viewGroup);
            return;
        }
        ViewGroupOverlayUtils.m4519a(viewGroup);
        View$OnAttachStateChangeListenerC5807a aVar = new View$OnAttachStateChangeListenerC5807a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionManager.java */
    @TargetApi(12)
    /* renamed from: com.transitionseverywhere.k$a */
    /* loaded from: classes2.dex */
    public static class View$OnAttachStateChangeListenerC5807a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        Transition f31089a;

        /* renamed from: b */
        ViewGroup f31090b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        View$OnAttachStateChangeListenerC5807a(Transition transition, ViewGroup viewGroup) {
            this.f31089a = transition;
            this.f31090b = viewGroup;
        }

        /* renamed from: a */
        private void m4593a() {
            this.f31090b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f31090b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m4593a();
            C5806k.f31086f.remove(this.f31090b);
            ArrayList d = C5806k.m4594d(this.f31090b);
            if (d.size() > 0) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo4695f(this.f31090b);
                }
            }
            this.f31089a.m4769c(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m4593a();
            if (!C5806k.f31086f.remove(this.f31090b)) {
                return true;
            }
            ArrayList d = C5806k.m4594d(this.f31090b);
            ArrayList arrayList = null;
            if (d.size() > 0) {
                arrayList = new ArrayList(d);
            }
            d.add(this.f31089a);
            this.f31089a.mo4736a(new Transition.C5780e() { // from class: com.transitionseverywhere.k.a.1
                @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
                /* renamed from: b */
                public void mo4583b(Transition transition) {
                    C5806k.m4594d(View$OnAttachStateChangeListenerC5807a.this.f31090b).remove(transition);
                }
            });
            boolean c = C5806k.m4599c((View) this.f31090b);
            this.f31089a.m4789a(this.f31090b, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo4695f(this.f31090b);
                }
            }
            this.f31089a.m4790a(this.f31090b);
            return !c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m4599c(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean a = C5833l.m4504a(viewGroup);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            a = m4599c(viewGroup.getChildAt(i)) || a;
        }
        return a;
    }

    /* renamed from: c */
    private static void m4597c(ViewGroup viewGroup, Transition transition) {
        if (m4606b()) {
            ArrayList<Transition> d = m4594d(viewGroup);
            if (d.size() > 0) {
                Iterator<Transition> it = d.iterator();
                while (it.hasNext()) {
                    it.next().mo4698e(viewGroup);
                }
            }
            if (transition != null) {
                transition.m4789a(viewGroup, true);
            }
        }
        C5803h a = C5803h.m4635a(viewGroup);
        if (a != null) {
            a.m4631b();
        }
    }

    /* renamed from: a */
    public void m4609a(C5803h hVar) {
        m4595c(hVar, m4596c(hVar));
    }

    /* renamed from: b */
    public static void m4602b(C5803h hVar) {
        m4595c(hVar, f31084d);
    }

    /* renamed from: b */
    public static void m4601b(C5803h hVar, Transition transition) {
        m4595c(hVar, transition);
    }

    /* renamed from: a */
    public static void m4612a(ViewGroup viewGroup) {
        m4611a(viewGroup, (Transition) null);
    }

    /* renamed from: a */
    public static void m4611a(ViewGroup viewGroup, Transition transition) {
        if (!f31086f.contains(viewGroup) && C5840n.m4487a((View) viewGroup, true)) {
            f31086f.add(viewGroup);
            if (transition == null) {
                transition = f31084d;
            }
            Transition w = transition.clone();
            m4597c(viewGroup, w);
            C5803h.m4634a(viewGroup, null);
            m4603b(viewGroup, w);
        }
    }

    /* renamed from: b */
    public static void m4604b(ViewGroup viewGroup) {
        f31086f.remove(viewGroup);
        ArrayList<Transition> d = m4594d(viewGroup);
        if (!(d == null || d.isEmpty())) {
            ArrayList arrayList = new ArrayList(d);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Transition) arrayList.get(size)).m4756o();
            }
        }
    }

    /* renamed from: b */
    public static boolean m4606b() {
        return Build.VERSION.SDK_INT >= 14;
    }

    /* renamed from: a */
    public static void m4613a(View view, String str) {
        C5840n.m4488a(view, str);
    }

    /* renamed from: a */
    public static String m4614a(View view) {
        return C5840n.m4483c(view);
    }
}
