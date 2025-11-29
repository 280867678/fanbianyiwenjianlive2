package e.v;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.transitionseverywhere.AutoTransition;
import com.transitionseverywhere.R$id;
import com.transitionseverywhere.Transition;
import e.v.g.h;
import e.v.g.i;
import e.v.g.k;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TransitionManager.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static Transition f14159a = new AutoTransition();

    /* renamed from: b  reason: collision with root package name */
    public static ArrayList<ViewGroup> f14160b = new ArrayList<>();

    /* compiled from: TransitionManager.java */
    @TargetApi(12)
    /* loaded from: classes2.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: b  reason: collision with root package name */
        public Transition f14161b;

        /* renamed from: c  reason: collision with root package name */
        public ViewGroup f14162c;

        /* compiled from: TransitionManager.java */
        /* renamed from: e.v.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0167a extends Transition.e {
            public C0167a() {
            }

            @Override // com.transitionseverywhere.Transition.d
            public void a(Transition transition) {
                b.c(a.this.f14162c).remove(transition);
            }
        }

        public a(Transition transition, ViewGroup viewGroup) {
            this.f14161b = transition;
            this.f14162c = viewGroup;
        }

        public final void a() {
            this.f14162c.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f14162c.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!b.f14160b.remove(this.f14162c)) {
                return true;
            }
            ArrayList c2 = b.c(this.f14162c);
            ArrayList arrayList = null;
            if (c2.size() > 0) {
                arrayList = new ArrayList(c2);
            }
            c2.add(this.f14161b);
            this.f14161b.a(new C0167a());
            boolean b2 = b.b((View) this.f14162c);
            this.f14161b.a(this.f14162c, false);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).c(this.f14162c);
                }
            }
            this.f14161b.a(this.f14162c);
            return !b2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            b.f14160b.remove(this.f14162c);
            ArrayList c2 = b.c(this.f14162c);
            if (c2.size() > 0) {
                Iterator it = c2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).c(this.f14162c);
                }
            }
            this.f14161b.a(true);
        }
    }

    @TargetApi(12)
    public static void b(ViewGroup viewGroup, Transition transition) {
        if (transition == null || viewGroup == null || !b()) {
            f14160b.remove(viewGroup);
            return;
        }
        h.a(viewGroup);
        a aVar = new a(transition, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    public static ArrayList<Transition> c(ViewGroup viewGroup) {
        ArrayList<Transition> arrayList = (ArrayList) viewGroup.getTag(R$id.runningTransitions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<Transition> arrayList2 = new ArrayList<>();
        viewGroup.setTag(R$id.runningTransitions, arrayList2);
        return arrayList2;
    }

    public static void a(ViewGroup viewGroup, Transition transition) {
        if (!f14160b.contains(viewGroup) && k.a((View) viewGroup, true)) {
            f14160b.add(viewGroup);
            if (transition == null) {
                transition = f14159a;
            }
            Transition clone = transition.clone();
            c(viewGroup, clone);
            e.v.a.a(viewGroup, null);
            b(viewGroup, clone);
        }
    }

    public static void c(ViewGroup viewGroup, Transition transition) {
        if (b()) {
            ArrayList<Transition> c2 = c(viewGroup);
            if (c2.size() > 0) {
                Iterator<Transition> it = c2.iterator();
                while (it.hasNext()) {
                    it.next().b(viewGroup);
                }
            }
            if (transition != null) {
                transition.a(viewGroup, true);
            }
        }
        e.v.a a2 = e.v.a.a(viewGroup);
        if (a2 != null) {
            a2.a();
        }
    }

    public static boolean b(View view) {
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean a2 = i.a(viewGroup);
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            a2 = b(viewGroup.getChildAt(i2)) || a2;
        }
        return a2;
    }

    public static void b(ViewGroup viewGroup) {
        a(viewGroup, null);
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 14;
    }
}
