package p067e.p471v;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.transitionseverywhere.AutoTransition;
import com.transitionseverywhere.R$id;
import com.transitionseverywhere.Transition;
import java.util.ArrayList;
import java.util.Iterator;
import p067e.p471v.p472g.ViewGroupOverlayUtils;
import p067e.p471v.p472g.ViewGroupUtils;
import p067e.p471v.p472g.ViewUtils;

/* renamed from: e.v.b */
/* loaded from: classes2.dex */
public class TransitionManager {

    /* renamed from: a */
    public static Transition f20422a = new AutoTransition();

    /* renamed from: b */
    public static ArrayList<ViewGroup> f20423b = new ArrayList<>();

    /* compiled from: TransitionManager.java */
    @TargetApi(12)
    /* renamed from: e.v.b$a */
    /* loaded from: classes2.dex */
    public static class ViewTreeObserver$OnPreDrawListenerC6082a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: b */
        public Transition f20424b;

        /* renamed from: c */
        public ViewGroup f20425c;

        /* compiled from: TransitionManager.java */
        /* renamed from: e.v.b$a$a */
        /* loaded from: classes2.dex */
        public class C6083a extends Transition.C3863e {
            public C6083a() {
            }

            @Override // com.transitionseverywhere.Transition.AbstractC3862d
            /* renamed from: a */
            public void mo916a(Transition transition) {
                TransitionManager.m919c(ViewTreeObserver$OnPreDrawListenerC6082a.this.f20425c).remove(transition);
            }
        }

        public ViewTreeObserver$OnPreDrawListenerC6082a(Transition transition, ViewGroup viewGroup) {
            this.f20424b = transition;
            this.f20425c = viewGroup;
        }

        /* renamed from: a */
        public final void m917a() {
            this.f20425c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f20425c.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m917a();
            if (!TransitionManager.f20423b.remove(this.f20425c)) {
                return true;
            }
            ArrayList c = TransitionManager.m919c(this.f20425c);
            ArrayList arrayList = null;
            if (c.size() > 0) {
                arrayList = new ArrayList(c);
            }
            c.add(this.f20424b);
            this.f20424b.mo11130a(new C6083a());
            boolean b = TransitionManager.m922b((View) this.f20425c);
            this.f20424b.m11150a(this.f20425c, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo11123c(this.f20425c);
                }
            }
            this.f20424b.m11151a(this.f20425c);
            return !b;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m917a();
            TransitionManager.f20423b.remove(this.f20425c);
            ArrayList c = TransitionManager.m919c(this.f20425c);
            if (c.size() > 0) {
                Iterator it = c.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).mo11123c(this.f20425c);
                }
            }
            this.f20424b.m11145a(true);
        }
    }

    @TargetApi(12)
    /* renamed from: b */
    public static void m920b(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null || !m923b()) {
            f20423b.remove(viewGroup);
            return;
        }
        ViewGroupOverlayUtils.m879a(viewGroup);
        ViewTreeObserver$OnPreDrawListenerC6082a aVar = new ViewTreeObserver$OnPreDrawListenerC6082a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* renamed from: c */
    public static ArrayList<Transition> m919c(ViewGroup viewGroup) {
        ArrayList<Transition> arrayList = (ArrayList) viewGroup.getTag(R$id.runningTransitions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<Transition> arrayList2 = new ArrayList<>();
        viewGroup.setTag(R$id.runningTransitions, arrayList2);
        return arrayList2;
    }

    /* renamed from: a */
    public static void m924a(ViewGroup viewGroup, Transition transition) {
        if (!f20423b.contains(viewGroup) && ViewUtils.m858a((View) viewGroup, true)) {
            f20423b.add(viewGroup);
            if (transition == null) {
                transition = f20422a;
            }
            Transition clone = transition.clone();
            m918c(viewGroup, clone);
            Scene.m928a(viewGroup, null);
            m920b(viewGroup, clone);
        }
    }

    /* renamed from: c */
    public static void m918c(ViewGroup viewGroup, Transition transition) {
        if (m923b()) {
            ArrayList<Transition> c = m919c(viewGroup);
            if (c.size() > 0) {
                Iterator<Transition> it = c.iterator();
                while (it.hasNext()) {
                    it.next().mo11127b(viewGroup);
                }
            }
            if (transition != null) {
                transition.m11150a(viewGroup, true);
            }
        }
        Scene a = Scene.m929a(viewGroup);
        if (a != null) {
            a.m930a();
        }
    }

    /* renamed from: b */
    public static boolean m922b(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean a = ViewGroupUtils.m872a(viewGroup);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            a = m922b(viewGroup.getChildAt(i)) || a;
        }
        return a;
    }

    /* renamed from: b */
    public static void m921b(ViewGroup viewGroup) {
        m924a(viewGroup, null);
    }

    /* renamed from: b */
    public static boolean m923b() {
        return Build.VERSION.SDK_INT >= 14;
    }
}
