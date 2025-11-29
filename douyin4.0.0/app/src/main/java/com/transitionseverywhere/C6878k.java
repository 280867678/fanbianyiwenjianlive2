package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.p013b.ArrayMap;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C6905l;
import com.transitionseverywhere.utils.C6912n;
import com.transitionseverywhere.utils.ViewGroupOverlayUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TransitionManager.java */
/* renamed from: com.transitionseverywhere.k */
/* loaded from: classes2.dex */
public class C6878k {

    /* renamed from: c */
    private static String f34716c = "TransitionManager";

    /* renamed from: d */
    private static Transition f34717d = new AutoTransition();

    /* renamed from: e */
    private static final String[] f34718e = new String[0];

    /* renamed from: f */
    private static ArrayList<ViewGroup> f34719f = new ArrayList<>();

    /* renamed from: a */
    ArrayMap<C6875h, Transition> f34720a = new ArrayMap<>();

    /* renamed from: b */
    ArrayMap<C6875h, ArrayMap<C6875h, Transition>> f34721b = new ArrayMap<>();

    /* renamed from: a */
    public void m4526a(Transition transition) {
        f34717d = transition;
    }

    /* renamed from: a */
    public static Transition m4531a() {
        return f34717d;
    }

    /* renamed from: a */
    public void m4524a(C6875h hVar, Transition transition) {
        this.f34720a.put(hVar, transition);
    }

    /* renamed from: a */
    public void m4523a(C6875h hVar, C6875h hVar2, Transition transition) {
        ArrayMap<C6875h, Transition> aVar = this.f34721b.get(hVar2);
        if (aVar == null) {
            aVar = new ArrayMap<>();
            this.f34721b.put(hVar2, aVar);
        }
        aVar.put(hVar, transition);
    }

    /* renamed from: c */
    private Transition m4512c(C6875h hVar) {
        C6875h a;
        ArrayMap<C6875h, Transition> aVar;
        Transition transition;
        ViewGroup a2 = hVar.m4552a();
        if (a2 != null && (a = C6875h.m4551a(a2)) != null && (aVar = this.f34721b.get(hVar)) != null && (transition = aVar.get(a)) != null) {
            return transition;
        }
        Transition transition2 = this.f34720a.get(hVar);
        return transition2 != null ? transition2 : f34717d;
    }

    /* renamed from: c */
    private static void m4511c(C6875h hVar, Transition transition) {
        ViewGroup a = hVar.m4552a();
        if (!f34719f.contains(a)) {
            Transition transition2 = null;
            if (m4522b()) {
                f34719f.add(a);
                if (transition != null) {
                    transition2 = transition.clone();
                    transition2.mo4642b(a);
                }
                C6875h a2 = C6875h.m4551a(a);
                if (!(a2 == null || transition2 == null || !a2.m4544d())) {
                    transition2.mo4616d(true);
                }
            }
            m4513c(a, transition2);
            hVar.m4545c();
            m4519b(a, transition2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static ArrayList<Transition> m4510d(ViewGroup viewGroup) {
        ArrayList<Transition> arrayList = (ArrayList) viewGroup.getTag(C6833R.C6834id.runningTransitions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<Transition> arrayList2 = new ArrayList<>();
        viewGroup.setTag(C6833R.C6834id.runningTransitions, arrayList2);
        return arrayList2;
    }

    @TargetApi(12)
    /* renamed from: b */
    private static void m4519b(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null || !m4522b()) {
            f34719f.remove(viewGroup);
            return;
        }
        ViewGroupOverlayUtils.m4435a(viewGroup);
        View$OnAttachStateChangeListenerC6879a aVar = new View$OnAttachStateChangeListenerC6879a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransitionManager.java */
    @TargetApi(12)
    /* renamed from: com.transitionseverywhere.k$a */
    /* loaded from: classes2.dex */
    public static class View$OnAttachStateChangeListenerC6879a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        Transition f34722a;

        /* renamed from: b */
        ViewGroup f34723b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        View$OnAttachStateChangeListenerC6879a(Transition transition, ViewGroup viewGroup) {
            this.f34722a = transition;
            this.f34723b = viewGroup;
        }

        /* renamed from: a */
        private void m4509a() {
            this.f34723b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f34723b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m4509a();
            C6878k.f34719f.remove(this.f34723b);
            ArrayList d = C6878k.m4510d(this.f34723b);
            if (d.size() > 0) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo4611f(this.f34723b);
                }
            }
            this.f34722a.m4685c(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m4509a();
            if (!C6878k.f34719f.remove(this.f34723b)) {
                return true;
            }
            ArrayList d = C6878k.m4510d(this.f34723b);
            ArrayList arrayList = null;
            if (d.size() > 0) {
                arrayList = new ArrayList(d);
            }
            d.add(this.f34722a);
            this.f34722a.mo4652a(new Transition.C6852e() { // from class: com.transitionseverywhere.k.a.1
                @Override // com.transitionseverywhere.Transition.C6852e, com.transitionseverywhere.Transition.AbstractC6851d
                /* renamed from: b */
                public void mo4499b(Transition transition) {
                    C6878k.m4510d(View$OnAttachStateChangeListenerC6879a.this.f34723b).remove(transition);
                }
            });
            boolean c = C6878k.m4515c((View) this.f34723b);
            this.f34722a.m4705a(this.f34723b, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo4611f(this.f34723b);
                }
            }
            this.f34722a.m4706a(this.f34723b);
            return !c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m4515c(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean a = C6905l.m4420a(viewGroup);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            a = m4515c(viewGroup.getChildAt(i)) || a;
        }
        return a;
    }

    /* renamed from: c */
    private static void m4513c(ViewGroup viewGroup, Transition transition) {
        if (m4522b()) {
            ArrayList<Transition> d = m4510d(viewGroup);
            if (d.size() > 0) {
                Iterator<Transition> it = d.iterator();
                while (it.hasNext()) {
                    it.next().mo4614e(viewGroup);
                }
            }
            if (transition != null) {
                transition.m4705a(viewGroup, true);
            }
        }
        C6875h a = C6875h.m4551a(viewGroup);
        if (a != null) {
            a.m4547b();
        }
    }

    /* renamed from: a */
    public void m4525a(C6875h hVar) {
        m4511c(hVar, m4512c(hVar));
    }

    /* renamed from: b */
    public static void m4518b(C6875h hVar) {
        m4511c(hVar, f34717d);
    }

    /* renamed from: b */
    public static void m4517b(C6875h hVar, Transition transition) {
        m4511c(hVar, transition);
    }

    /* renamed from: a */
    public static void m4528a(ViewGroup viewGroup) {
        m4527a(viewGroup, (Transition) null);
    }

    /* renamed from: a */
    public static void m4527a(ViewGroup viewGroup, Transition transition) {
        if (!f34719f.contains(viewGroup) && C6912n.m4403a((View) viewGroup, true)) {
            f34719f.add(viewGroup);
            if (transition == null) {
                transition = f34717d;
            }
            Transition w = transition.clone();
            m4513c(viewGroup, w);
            C6875h.m4550a(viewGroup, null);
            m4519b(viewGroup, w);
        }
    }

    /* renamed from: b */
    public static void m4520b(ViewGroup viewGroup) {
        f34719f.remove(viewGroup);
        ArrayList<Transition> d = m4510d(viewGroup);
        if (!(d == null || d.isEmpty())) {
            ArrayList arrayList = new ArrayList(d);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Transition) arrayList.get(size)).m4672o();
            }
        }
    }

    /* renamed from: b */
    public static boolean m4522b() {
        return Build.VERSION.SDK_INT >= 14;
    }

    /* renamed from: a */
    public static void m4529a(View view, String str) {
        C6912n.m4404a(view, str);
    }

    /* renamed from: a */
    public static String m4530a(View view) {
        return C6912n.m4399c(view);
    }
}
