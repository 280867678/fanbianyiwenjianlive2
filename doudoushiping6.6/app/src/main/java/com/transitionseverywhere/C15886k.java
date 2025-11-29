package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.os.Build;
import android.support.p019v4.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C15916k;
import com.transitionseverywhere.utils.C15919l;
import com.transitionseverywhere.utils.C15927n;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.transitionseverywhere.k */
/* loaded from: classes5.dex */
public class C15886k {

    /* renamed from: c */
    private static String f49387c = "TransitionManager";

    /* renamed from: d */
    private static Transition f49388d = new AutoTransition();

    /* renamed from: e */
    private static final String[] f49389e = new String[0];

    /* renamed from: f */
    private static ArrayList<ViewGroup> f49390f = new ArrayList<>();

    /* renamed from: a */
    ArrayMap<C15883h, Transition> f49391a = new ArrayMap<>();

    /* renamed from: b */
    ArrayMap<C15883h, ArrayMap<C15883h, Transition>> f49392b = new ArrayMap<>();

    /* renamed from: a */
    public void m24928a(Transition transition) {
        f49388d = transition;
    }

    /* renamed from: a */
    public static Transition m24933a() {
        return f49388d;
    }

    /* renamed from: a */
    public void m24926a(C15883h hVar, Transition transition) {
        this.f49391a.put(hVar, transition);
    }

    /* renamed from: a */
    public void m24925a(C15883h hVar, C15883h hVar2, Transition transition) {
        ArrayMap<C15883h, Transition> arrayMap = this.f49392b.get(hVar2);
        if (arrayMap == null) {
            arrayMap = new ArrayMap<>();
            this.f49392b.put(hVar2, arrayMap);
        }
        arrayMap.put(hVar, transition);
    }

    /* renamed from: c */
    private Transition m24914c(C15883h hVar) {
        C15883h a;
        ArrayMap<C15883h, Transition> arrayMap;
        Transition transition;
        ViewGroup a2 = hVar.m24954a();
        if (a2 != null && (a = C15883h.m24953a(a2)) != null && (arrayMap = this.f49392b.get(hVar)) != null && (transition = arrayMap.get(a)) != null) {
            return transition;
        }
        Transition transition2 = this.f49391a.get(hVar);
        return transition2 != null ? transition2 : f49388d;
    }

    /* renamed from: c */
    private static void m24913c(C15883h hVar, Transition transition) {
        ViewGroup a = hVar.m24954a();
        if (!f49390f.contains(a)) {
            Transition transition2 = null;
            if (m24924b()) {
                f49390f.add(a);
                if (transition != null) {
                    transition2 = transition.clone();
                    transition2.mo25043b(a);
                }
                C15883h a2 = C15883h.m24953a(a);
                if (!(a2 == null || transition2 == null || !a2.m24946d())) {
                    transition2.mo25017d(true);
                }
            }
            m24915c(a, transition2);
            hVar.m24947c();
            m24921b(a, transition2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static ArrayList<Transition> m24912d(ViewGroup viewGroup) {
        ArrayList<Transition> arrayList = (ArrayList) viewGroup.getTag(C15837R.C15838id.runningTransitions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<Transition> arrayList2 = new ArrayList<>();
        viewGroup.setTag(C15837R.C15838id.runningTransitions, arrayList2);
        return arrayList2;
    }

    @TargetApi(12)
    /* renamed from: b */
    private static void m24921b(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null || !m24924b()) {
            f49390f.remove(viewGroup);
            return;
        }
        C15916k.m24837a(viewGroup);
        View$OnAttachStateChangeListenerC15887a aVar = new View$OnAttachStateChangeListenerC15887a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(12)
    /* renamed from: com.transitionseverywhere.k$a */
    /* loaded from: classes5.dex */
    public static class View$OnAttachStateChangeListenerC15887a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        Transition f49393a;

        /* renamed from: b */
        ViewGroup f49394b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        View$OnAttachStateChangeListenerC15887a(Transition transition, ViewGroup viewGroup) {
            this.f49393a = transition;
            this.f49394b = viewGroup;
        }

        /* renamed from: a */
        private void m24911a() {
            this.f49394b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f49394b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m24911a();
            C15886k.f49390f.remove(this.f49394b);
            ArrayList d = C15886k.m24912d(this.f49394b);
            if (d.size() > 0) {
                Iterator it2 = d.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).mo25015e(this.f49394b);
                }
            }
            this.f49393a.m25086c(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m24911a();
            if (!C15886k.f49390f.remove(this.f49394b)) {
                return true;
            }
            ArrayList d = C15886k.m24912d(this.f49394b);
            ArrayList arrayList = null;
            if (d.size() > 0) {
                arrayList = new ArrayList(d);
            }
            d.add(this.f49393a);
            this.f49393a.mo25053a(new Transition.C15857e() { // from class: com.transitionseverywhere.k.a.1
                @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
                /* renamed from: b */
                public void mo24901b(Transition transition) {
                    C15886k.m24912d(View$OnAttachStateChangeListenerC15887a.this.f49394b).remove(transition);
                }
            });
            boolean c = C15886k.m24917c((View) this.f49394b);
            this.f49393a.m25101a(this.f49394b, false);
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Transition) it2.next()).mo25015e(this.f49394b);
                }
            }
            this.f49393a.m25102a(this.f49394b);
            return !c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m24917c(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean a = C15919l.m24822a(viewGroup);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            a = m24917c(viewGroup.getChildAt(i)) || a;
        }
        return a;
    }

    /* renamed from: c */
    private static void m24915c(ViewGroup viewGroup, Transition transition) {
        if (m24924b()) {
            ArrayList<Transition> d = m24912d(viewGroup);
            if (d.size() > 0) {
                Iterator<Transition> it2 = d.iterator();
                while (it2.hasNext()) {
                    it2.next().pause(viewGroup);
                }
            }
            if (transition != null) {
                transition.m25101a(viewGroup, true);
            }
        }
        C15883h a = C15883h.m24953a(viewGroup);
        if (a != null) {
            a.m24949b();
        }
    }

    /* renamed from: a */
    public void m24927a(C15883h hVar) {
        m24913c(hVar, m24914c(hVar));
    }

    /* renamed from: b */
    public static void m24920b(C15883h hVar) {
        m24913c(hVar, f49388d);
    }

    /* renamed from: b */
    public static void m24919b(C15883h hVar, Transition transition) {
        m24913c(hVar, transition);
    }

    /* renamed from: a */
    public static void m24930a(ViewGroup viewGroup) {
        m24929a(viewGroup, (Transition) null);
    }

    /* renamed from: a */
    public static void m24929a(ViewGroup viewGroup, Transition transition) {
        if (!f49390f.contains(viewGroup) && C15927n.m24805a((View) viewGroup, true)) {
            f49390f.add(viewGroup);
            if (transition == null) {
                transition = f49388d;
            }
            Transition w = transition.clone();
            m24915c(viewGroup, w);
            C15883h.m24952a(viewGroup, null);
            m24921b(viewGroup, w);
        }
    }

    /* renamed from: b */
    public static void m24922b(ViewGroup viewGroup) {
        f49390f.remove(viewGroup);
        ArrayList<Transition> d = m24912d(viewGroup);
        if (!(d == null || d.isEmpty())) {
            ArrayList arrayList = new ArrayList(d);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Transition) arrayList.get(size)).m25073o();
            }
        }
    }

    /* renamed from: b */
    public static boolean m24924b() {
        return Build.VERSION.SDK_INT >= 14;
    }

    /* renamed from: a */
    public static void m24931a(View view, String str) {
        C15927n.m24806a(view, str);
    }

    /* renamed from: a */
    public static String m24932a(View view) {
        return C15927n.m24801c(view);
    }
}
