package p006b.p058q;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p020d.C0934a;
import p006b.p028g.p038l.C1158w;

/* renamed from: b.q.o */
/* loaded from: classes.dex */
public class C1332o {

    /* renamed from: a */
    private static AbstractC1323m f6268a = new C1279b();

    /* renamed from: b */
    private static ThreadLocal<WeakReference<C0934a<ViewGroup, ArrayList<AbstractC1323m>>>> f6269b = new ThreadLocal<>();

    /* renamed from: c */
    static ArrayList<ViewGroup> f6270c = new ArrayList<>();

    /* renamed from: b.q.o$a */
    /* loaded from: classes.dex */
    public static class ViewTreeObserver$OnPreDrawListenerC1333a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        AbstractC1323m f6271a;

        /* renamed from: b */
        ViewGroup f6272b;

        /* renamed from: b.q.o$a$a */
        /* loaded from: classes.dex */
        class C1334a extends C1331n {

            /* renamed from: a */
            final /* synthetic */ C0934a f6273a;

            C1334a(C0934a c0934a) {
                ViewTreeObserver$OnPreDrawListenerC1333a.this = r1;
                this.f6273a = c0934a;
            }

            @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
            /* renamed from: c */
            public void mo22006c(AbstractC1323m abstractC1323m) {
                ((ArrayList) this.f6273a.get(ViewTreeObserver$OnPreDrawListenerC1333a.this.f6272b)).remove(abstractC1323m);
                abstractC1323m.mo22036P(this);
            }
        }

        ViewTreeObserver$OnPreDrawListenerC1333a(AbstractC1323m abstractC1323m, ViewGroup viewGroup) {
            this.f6271a = abstractC1323m;
            this.f6272b = viewGroup;
        }

        /* renamed from: a */
        private void m22038a() {
            this.f6272b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f6272b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m22038a();
            if (!C1332o.f6270c.remove(this.f6272b)) {
                return true;
            }
            C0934a<ViewGroup, ArrayList<AbstractC1323m>> m22041c = C1332o.m22041c();
            ArrayList<AbstractC1323m> arrayList = m22041c.get(this.f6272b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                m22041c.put(this.f6272b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f6271a);
            this.f6271a.mo22031a(new C1334a(m22041c));
            this.f6271a.m22060j(this.f6272b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC1323m) it.next()).mo22034R(this.f6272b);
                }
            }
            this.f6271a.m22067O(this.f6272b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m22038a();
            C1332o.f6270c.remove(this.f6272b);
            ArrayList<AbstractC1323m> arrayList = C1332o.m22041c().get(this.f6272b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<AbstractC1323m> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo22034R(this.f6272b);
                }
            }
            this.f6271a.m22059k(true);
        }
    }

    /* renamed from: a */
    public static void m22043a(ViewGroup viewGroup) {
        m22042b(viewGroup, null);
    }

    /* renamed from: b */
    public static void m22042b(ViewGroup viewGroup, AbstractC1323m abstractC1323m) {
        if (f6270c.contains(viewGroup) || !C1158w.m22610S(viewGroup)) {
            return;
        }
        f6270c.add(viewGroup);
        if (abstractC1323m == null) {
            abstractC1323m = f6268a;
        }
        AbstractC1323m clone = abstractC1323m.clone();
        m22039e(viewGroup, clone);
        C1321l.m22081c(viewGroup, null);
        m22040d(viewGroup, clone);
    }

    /* renamed from: c */
    static C0934a<ViewGroup, ArrayList<AbstractC1323m>> m22041c() {
        C0934a<ViewGroup, ArrayList<AbstractC1323m>> c0934a;
        WeakReference<C0934a<ViewGroup, ArrayList<AbstractC1323m>>> weakReference = f6269b.get();
        if (weakReference == null || (c0934a = weakReference.get()) == null) {
            C0934a<ViewGroup, ArrayList<AbstractC1323m>> c0934a2 = new C0934a<>();
            f6269b.set(new WeakReference<>(c0934a2));
            return c0934a2;
        }
        return c0934a;
    }

    /* renamed from: d */
    private static void m22040d(ViewGroup viewGroup, AbstractC1323m abstractC1323m) {
        if (abstractC1323m == null || viewGroup == null) {
            return;
        }
        ViewTreeObserver$OnPreDrawListenerC1333a viewTreeObserver$OnPreDrawListenerC1333a = new ViewTreeObserver$OnPreDrawListenerC1333a(abstractC1323m, viewGroup);
        viewGroup.addOnAttachStateChangeListener(viewTreeObserver$OnPreDrawListenerC1333a);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC1333a);
    }

    /* renamed from: e */
    private static void m22039e(ViewGroup viewGroup, AbstractC1323m abstractC1323m) {
        ArrayList<AbstractC1323m> arrayList = m22041c().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<AbstractC1323m> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo22037N(viewGroup);
            }
        }
        if (abstractC1323m != null) {
            abstractC1323m.m22060j(viewGroup, true);
        }
        C1321l m22082b = C1321l.m22082b(viewGroup);
        if (m22082b != null) {
            m22082b.m22083a();
        }
    }
}
