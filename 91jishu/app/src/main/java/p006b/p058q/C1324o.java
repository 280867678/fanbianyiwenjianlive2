package p006b.p058q;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p020d.C0926a;
import p006b.p028g.p038l.C1150w;

/* renamed from: b.q.o */
/* loaded from: classes.dex */
public class C1324o {

    /* renamed from: a */
    private static AbstractC1315m f6281a = new C1271b();

    /* renamed from: b */
    private static ThreadLocal<WeakReference<C0926a<ViewGroup, ArrayList<AbstractC1315m>>>> f6282b = new ThreadLocal<>();

    /* renamed from: c */
    static ArrayList<ViewGroup> f6283c = new ArrayList<>();

    /* renamed from: b.q.o$a */
    /* loaded from: classes.dex */
    public static class ViewTreeObserver$OnPreDrawListenerC1325a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a */
        AbstractC1315m f6284a;

        /* renamed from: b */
        ViewGroup f6285b;

        /* renamed from: b.q.o$a$a */
        /* loaded from: classes.dex */
        class C1326a extends C1323n {

            /* renamed from: a */
            final /* synthetic */ C0926a f6286a;

            C1326a(C0926a c0926a) {
                ViewTreeObserver$OnPreDrawListenerC1325a.this = r1;
                this.f6286a = c0926a;
            }

            @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
            /* renamed from: c */
            public void mo20961c(AbstractC1315m abstractC1315m) {
                ((ArrayList) this.f6286a.get(ViewTreeObserver$OnPreDrawListenerC1325a.this.f6285b)).remove(abstractC1315m);
                abstractC1315m.mo20991P(this);
            }
        }

        ViewTreeObserver$OnPreDrawListenerC1325a(AbstractC1315m abstractC1315m, ViewGroup viewGroup) {
            this.f6284a = abstractC1315m;
            this.f6285b = viewGroup;
        }

        /* renamed from: a */
        private void m20993a() {
            this.f6285b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f6285b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m20993a();
            if (!C1324o.f6283c.remove(this.f6285b)) {
                return true;
            }
            C0926a<ViewGroup, ArrayList<AbstractC1315m>> m20996c = C1324o.m20996c();
            ArrayList<AbstractC1315m> arrayList = m20996c.get(this.f6285b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                m20996c.put(this.f6285b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f6284a);
            this.f6284a.mo20986a(new C1326a(m20996c));
            this.f6284a.m21015j(this.f6285b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC1315m) it.next()).mo20989R(this.f6285b);
                }
            }
            this.f6284a.m21022O(this.f6285b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m20993a();
            C1324o.f6283c.remove(this.f6285b);
            ArrayList<AbstractC1315m> arrayList = C1324o.m20996c().get(this.f6285b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<AbstractC1315m> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo20989R(this.f6285b);
                }
            }
            this.f6284a.m21014k(true);
        }
    }

    /* renamed from: a */
    public static void m20998a(ViewGroup viewGroup) {
        m20997b(viewGroup, null);
    }

    /* renamed from: b */
    public static void m20997b(ViewGroup viewGroup, AbstractC1315m abstractC1315m) {
        if (f6283c.contains(viewGroup) || !C1150w.m21565S(viewGroup)) {
            return;
        }
        f6283c.add(viewGroup);
        if (abstractC1315m == null) {
            abstractC1315m = f6281a;
        }
        AbstractC1315m clone = abstractC1315m.clone();
        m20994e(viewGroup, clone);
        C1313l.m21036c(viewGroup, null);
        m20995d(viewGroup, clone);
    }

    /* renamed from: c */
    static C0926a<ViewGroup, ArrayList<AbstractC1315m>> m20996c() {
        C0926a<ViewGroup, ArrayList<AbstractC1315m>> c0926a;
        WeakReference<C0926a<ViewGroup, ArrayList<AbstractC1315m>>> weakReference = f6282b.get();
        if (weakReference == null || (c0926a = weakReference.get()) == null) {
            C0926a<ViewGroup, ArrayList<AbstractC1315m>> c0926a2 = new C0926a<>();
            f6282b.set(new WeakReference<>(c0926a2));
            return c0926a2;
        }
        return c0926a;
    }

    /* renamed from: d */
    private static void m20995d(ViewGroup viewGroup, AbstractC1315m abstractC1315m) {
        if (abstractC1315m == null || viewGroup == null) {
            return;
        }
        ViewTreeObserver$OnPreDrawListenerC1325a viewTreeObserver$OnPreDrawListenerC1325a = new ViewTreeObserver$OnPreDrawListenerC1325a(abstractC1315m, viewGroup);
        viewGroup.addOnAttachStateChangeListener(viewTreeObserver$OnPreDrawListenerC1325a);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC1325a);
    }

    /* renamed from: e */
    private static void m20994e(ViewGroup viewGroup, AbstractC1315m abstractC1315m) {
        ArrayList<AbstractC1315m> arrayList = m20996c().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<AbstractC1315m> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo20992N(viewGroup);
            }
        }
        if (abstractC1315m != null) {
            abstractC1315m.m21015j(viewGroup, true);
        }
        C1313l m21037b = C1313l.m21037b(viewGroup);
        if (m21037b != null) {
            m21037b.m21038a();
        }
    }
}
