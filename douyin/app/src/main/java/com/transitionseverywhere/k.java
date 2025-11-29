package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.l;
import com.transitionseverywhere.utils.n;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TransitionManager.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: c  reason: collision with root package name */
    private static String f9674c = "TransitionManager";

    /* renamed from: d  reason: collision with root package name */
    private static Transition f9675d = new AutoTransition();
    private static final String[] e = new String[0];
    private static ArrayList<ViewGroup> f = new ArrayList<>();

    /* renamed from: a  reason: collision with root package name */
    b.b.a<h, Transition> f9676a = new b.b.a<>();

    /* renamed from: b  reason: collision with root package name */
    b.b.a<h, b.b.a<h, Transition>> f9677b = new b.b.a<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionManager.java */
    @TargetApi(12)
    /* loaded from: classes2.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        Transition o0;
        ViewGroup p0;

        /* compiled from: TransitionManager.java */
        /* renamed from: com.transitionseverywhere.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0362a extends Transition.g {
            C0362a() {
            }

            @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
            public void b(Transition transition) {
                k.d(a.this.p0).remove(transition);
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
            if (!k.f.remove(this.p0)) {
                return true;
            }
            ArrayList d2 = k.d(this.p0);
            ArrayList arrayList = null;
            if (d2.size() > 0) {
                arrayList = new ArrayList(d2);
            }
            d2.add(this.o0);
            this.o0.a(new C0362a());
            boolean b2 = k.b((View) this.p0);
            this.o0.a(this.p0, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).e(this.p0);
                }
            }
            this.o0.a(this.p0);
            return !b2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            k.f.remove(this.p0);
            ArrayList d2 = k.d(this.p0);
            if (d2.size() > 0) {
                Iterator it = d2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).e(this.p0);
                }
            }
            this.o0.a(true);
        }
    }

    public static Transition b() {
        return f9675d;
    }

    private static void c(ViewGroup viewGroup, Transition transition) {
        if (c()) {
            ArrayList<Transition> d2 = d(viewGroup);
            if (d2.size() > 0) {
                Iterator<Transition> it = d2.iterator();
                while (it.hasNext()) {
                    it.next().c(viewGroup);
                }
            }
            if (transition != null) {
                transition.a(viewGroup, true);
            }
        }
        h a2 = h.a(viewGroup);
        if (a2 != null) {
            a2.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<Transition> d(ViewGroup viewGroup) {
        ArrayList<Transition> arrayList = (ArrayList) viewGroup.getTag(R.id.runningTransitions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<Transition> arrayList2 = new ArrayList<>();
        viewGroup.setTag(R.id.runningTransitions, arrayList2);
        return arrayList2;
    }

    private Transition b(h hVar) {
        h a2;
        b.b.a<h, Transition> aVar;
        Transition transition;
        ViewGroup c2 = hVar.c();
        if (c2 != null && (a2 = h.a(c2)) != null && (aVar = this.f9677b.get(hVar)) != null && (transition = aVar.get(a2)) != null) {
            return transition;
        }
        Transition transition2 = this.f9676a.get(hVar);
        return transition2 != null ? transition2 : f9675d;
    }

    public void a(Transition transition) {
        f9675d = transition;
    }

    public void a(h hVar, Transition transition) {
        this.f9676a.put(hVar, transition);
    }

    public void a(h hVar, h hVar2, Transition transition) {
        b.b.a<h, Transition> aVar = this.f9677b.get(hVar2);
        if (aVar == null) {
            aVar = new b.b.a<>();
            this.f9677b.put(hVar2, aVar);
        }
        aVar.put(hVar, transition);
    }

    private static void b(h hVar, Transition transition) {
        ViewGroup c2 = hVar.c();
        if (!f.contains(c2)) {
            Transition transition2 = null;
            if (c()) {
                f.add(c2);
                if (transition != null) {
                    transition2 = transition.clone();
                    transition2.b(c2);
                }
                h a2 = h.a(c2);
                if (!(a2 == null || transition2 == null || !a2.d())) {
                    transition2.b(true);
                }
            }
            c(c2, transition2);
            hVar.a();
            b(c2, transition2);
        }
    }

    public static void c(h hVar) {
        b(hVar, f9675d);
    }

    public static void c(h hVar, Transition transition) {
        b(hVar, transition);
    }

    public void a(h hVar) {
        b(hVar, b(hVar));
    }

    public static void a(ViewGroup viewGroup, Transition transition) {
        if (!f.contains(viewGroup) && n.a((View) viewGroup, true)) {
            f.add(viewGroup);
            if (transition == null) {
                transition = f9675d;
            }
            Transition clone = transition.clone();
            c(viewGroup, clone);
            h.a(viewGroup, null);
            b(viewGroup, clone);
        }
    }

    public static void c(ViewGroup viewGroup) {
        f.remove(viewGroup);
        ArrayList<Transition> d2 = d(viewGroup);
        if (!(d2 == null || d2.isEmpty())) {
            ArrayList arrayList = new ArrayList(d2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Transition) arrayList.get(size)).d();
            }
        }
    }

    public static void a(View view, String str) {
        n.a(view, str);
    }

    public static boolean c() {
        return Build.VERSION.SDK_INT >= 14;
    }

    public static String c(View view) {
        return n.c(view);
    }

    @TargetApi(12)
    private static void b(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null || !c()) {
            f.remove(viewGroup);
            return;
        }
        com.transitionseverywhere.utils.k.a(viewGroup);
        a aVar = new a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean a2 = l.a(viewGroup);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            a2 = b(viewGroup.getChildAt(i)) || a2;
        }
        return a2;
    }

    public static void b(ViewGroup viewGroup) {
        a(viewGroup, (Transition) null);
    }
}
