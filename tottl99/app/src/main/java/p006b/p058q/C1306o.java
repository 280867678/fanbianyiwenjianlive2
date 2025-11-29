package p006b.p058q;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p020d.C0908a;
import p006b.p028g.p038l.C1132w;

/* renamed from: b.q.o */
/* loaded from: classes.dex */
public class C1306o {

    /* renamed from: a */
    private static AbstractC1297m f6275a = new C1253b();

    /* renamed from: b */
    private static ThreadLocal<WeakReference<C0908a<ViewGroup, ArrayList<AbstractC1297m>>>> f6276b = new ThreadLocal<>();

    /* renamed from: c */
    static ArrayList<ViewGroup> f6277c = new ArrayList<>();

    /* renamed from: b.q.o$a */
    /* loaded from: classes.dex */
    public static class ViewTreeObserver$OnPreDrawListenerC1307a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        AbstractC1297m f6278a;

        /* renamed from: b */
        ViewGroup f6279b;

        /* renamed from: b.q.o$a$a */
        /* loaded from: classes.dex */
        class C1308a extends C1305n {

            /* renamed from: a */
            final /* synthetic */ C0908a f6280a;

            C1308a(C0908a c0908a) {
                ViewTreeObserver$OnPreDrawListenerC1307a.this = r1;
                this.f6280a = c0908a;
            }

            @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
            /* renamed from: c */
            public void mo6402c(AbstractC1297m abstractC1297m) {
                ((ArrayList) this.f6280a.get(ViewTreeObserver$OnPreDrawListenerC1307a.this.f6279b)).remove(abstractC1297m);
                abstractC1297m.mo6455P(this);
            }
        }

        ViewTreeObserver$OnPreDrawListenerC1307a(AbstractC1297m abstractC1297m, ViewGroup viewGroup) {
            this.f6278a = abstractC1297m;
            this.f6279b = viewGroup;
        }

        /* renamed from: a */
        private void m7021a() {
            this.f6279b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f6279b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m7021a();
            if (!C1306o.f6277c.remove(this.f6279b)) {
                return true;
            }
            C0908a<ViewGroup, ArrayList<AbstractC1297m>> m7018c = C1306o.m7018c();
            ArrayList<AbstractC1297m> arrayList = m7018c.get(this.f6279b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                m7018c.put(this.f6279b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f6278a);
            this.f6278a.mo6460a(new C1308a(m7018c));
            this.f6278a.mo6473j(this.f6279b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC1297m) it.next()).mo6457R(this.f6279b);
                }
            }
            this.f6278a.mo6454O(this.f6279b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m7021a();
            C1306o.f6277c.remove(this.f6279b);
            ArrayList<AbstractC1297m> arrayList = C1306o.m7018c().get(this.f6279b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<AbstractC1297m> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo6457R(this.f6279b);
                }
            }
            this.f6278a.mo6474k(true);
        }
    }

    /* renamed from: a */
    public static void m7016a(ViewGroup viewGroup) {
        m7017b(viewGroup, null);
    }

    /* renamed from: b */
    public static void m7017b(ViewGroup viewGroup, AbstractC1297m abstractC1297m) {
        if (f6277c.contains(viewGroup) || !C1132w.m6283S(viewGroup)) {
            return;
        }
        f6277c.add(viewGroup);
        if (abstractC1297m == null) {
            abstractC1297m = f6275a;
        }
        AbstractC1297m clone = abstractC1297m.clone();
        m7020e(viewGroup, clone);
        C1295l.m6951c(viewGroup, null);
        m7019d(viewGroup, clone);
    }

    /* renamed from: c */
    static C0908a<ViewGroup, ArrayList<AbstractC1297m>> m7018c() {
        C0908a<ViewGroup, ArrayList<AbstractC1297m>> c0908a;
        WeakReference<C0908a<ViewGroup, ArrayList<AbstractC1297m>>> weakReference = f6276b.get();
        if (weakReference == null || (c0908a = weakReference.get()) == null) {
            C0908a<ViewGroup, ArrayList<AbstractC1297m>> c0908a2 = new C0908a<>();
            f6276b.set(new WeakReference<>(c0908a2));
            return c0908a2;
        }
        return c0908a;
    }

    /* renamed from: d */
    private static void m7019d(ViewGroup viewGroup, AbstractC1297m abstractC1297m) {
        if (abstractC1297m == null || viewGroup == null) {
            return;
        }
        ViewTreeObserver$OnPreDrawListenerC1307a viewTreeObserver$OnPreDrawListenerC1307a = new ViewTreeObserver$OnPreDrawListenerC1307a(abstractC1297m, viewGroup);
        viewGroup.addOnAttachStateChangeListener(viewTreeObserver$OnPreDrawListenerC1307a);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC1307a);
    }

    /* renamed from: e */
    private static void m7020e(ViewGroup viewGroup, AbstractC1297m abstractC1297m) {
        ArrayList<AbstractC1297m> arrayList = m7018c().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<AbstractC1297m> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo6453N(viewGroup);
            }
        }
        if (abstractC1297m != null) {
            abstractC1297m.mo6473j(viewGroup, true);
        }
        C1295l m6950b = C1295l.m6950b(viewGroup);
        if (m6950b != null) {
            m6950b.mo6445a();
        }
    }
}
