package p006b.p058q;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0596u;
import java.util.ArrayList;
import java.util.List;
import p006b.p058q.AbstractC1315m;

@SuppressLint({"RestrictedApi"})
/* renamed from: b.q.e */
/* loaded from: classes.dex */
public class C1292e extends AbstractC0596u {

    /* renamed from: b.q.e$a */
    /* loaded from: classes.dex */
    class C1293a extends AbstractC1315m.AbstractC1320e {

        /* renamed from: a */
        final /* synthetic */ Rect f6182a;

        C1293a(Rect rect) {
            this.f6182a = rect;
        }
    }

    /* renamed from: b.q.e$b */
    /* loaded from: classes.dex */
    class C1294b implements AbstractC1315m.AbstractC1321f {

        /* renamed from: a */
        final /* synthetic */ View f6184a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f6185b;

        C1294b(View view, ArrayList arrayList) {
            this.f6184a = view;
            this.f6185b = arrayList;
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: a */
        public void mo20962a(AbstractC1315m abstractC1315m) {
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: b */
        public void mo21001b(AbstractC1315m abstractC1315m) {
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: c */
        public void mo20961c(AbstractC1315m abstractC1315m) {
            abstractC1315m.mo20991P(this);
            this.f6184a.setVisibility(8);
            int size = this.f6185b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f6185b.get(i)).setVisibility(0);
            }
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: d */
        public void mo21000d(AbstractC1315m abstractC1315m) {
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: e */
        public void mo20999e(AbstractC1315m abstractC1315m) {
        }
    }

    /* renamed from: b.q.e$c */
    /* loaded from: classes.dex */
    class C1295c extends C1323n {

        /* renamed from: a */
        final /* synthetic */ Object f6187a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f6188b;

        /* renamed from: c */
        final /* synthetic */ Object f6189c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f6190d;

        /* renamed from: e */
        final /* synthetic */ Object f6191e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f6192f;

        C1295c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f6187a = obj;
            this.f6188b = arrayList;
            this.f6189c = obj2;
            this.f6190d = arrayList2;
            this.f6191e = obj3;
            this.f6192f = arrayList3;
        }

        @Override // p006b.p058q.C1323n, p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: a */
        public void mo20962a(AbstractC1315m abstractC1315m) {
            Object obj = this.f6187a;
            if (obj != null) {
                C1292e.this.mo21067q(obj, this.f6188b, null);
            }
            Object obj2 = this.f6189c;
            if (obj2 != null) {
                C1292e.this.mo21067q(obj2, this.f6190d, null);
            }
            Object obj3 = this.f6191e;
            if (obj3 != null) {
                C1292e.this.mo21067q(obj3, this.f6192f, null);
            }
        }

        @Override // p006b.p058q.AbstractC1315m.AbstractC1321f
        /* renamed from: c */
        public void mo20961c(AbstractC1315m abstractC1315m) {
            abstractC1315m.mo20991P(this);
        }
    }

    /* renamed from: b.q.e$d */
    /* loaded from: classes.dex */
    class C1296d extends AbstractC1315m.AbstractC1320e {

        /* renamed from: a */
        final /* synthetic */ Rect f6194a;

        C1296d(Rect rect) {
            this.f6194a = rect;
        }
    }

    /* renamed from: C */
    private static boolean m21076C(AbstractC1315m abstractC1315m) {
        return !AbstractC0596u.m24007l(abstractC1315m.m21003z()) || !AbstractC0596u.m24007l(abstractC1315m.m21035A()) || !AbstractC0596u.m24007l(abstractC1315m.m21034B());
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: A */
    public void mo21078A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        C1328q c1328q = (C1328q) obj;
        if (c1328q != null) {
            c1328q.m21033C().clear();
            c1328q.m21033C().addAll(arrayList2);
            mo21067q(c1328q, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: B */
    public Object mo21077B(Object obj) {
        if (obj == null) {
            return null;
        }
        C1328q c1328q = new C1328q();
        c1328q.m20975j0((AbstractC1315m) obj);
        return c1328q;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: a */
    public void mo21075a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1315m) obj).mo20984b(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: b */
    public void mo21074b(Object obj, ArrayList<View> arrayList) {
        AbstractC1315m abstractC1315m = (AbstractC1315m) obj;
        if (abstractC1315m == null) {
            return;
        }
        int i = 0;
        if (abstractC1315m instanceof C1328q) {
            C1328q c1328q = (C1328q) abstractC1315m;
            int m20971m0 = c1328q.m20971m0();
            while (i < m20971m0) {
                mo21074b(c1328q.m20973l0(i), arrayList);
                i++;
            }
        } else if (m21076C(abstractC1315m) || !AbstractC0596u.m24007l(abstractC1315m.m21033C())) {
        } else {
            int size = arrayList.size();
            while (i < size) {
                abstractC1315m.mo20984b(arrayList.get(i));
                i++;
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: c */
    public void mo21073c(ViewGroup viewGroup, Object obj) {
        C1324o.m20997b(viewGroup, (AbstractC1315m) obj);
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: e */
    public boolean mo21072e(Object obj) {
        return obj instanceof AbstractC1315m;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: g */
    public Object mo21071g(Object obj) {
        if (obj != null) {
            return ((AbstractC1315m) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: m */
    public Object mo21070m(Object obj, Object obj2, Object obj3) {
        AbstractC1315m abstractC1315m = (AbstractC1315m) obj;
        AbstractC1315m abstractC1315m2 = (AbstractC1315m) obj2;
        AbstractC1315m abstractC1315m3 = (AbstractC1315m) obj3;
        if (abstractC1315m != null && abstractC1315m2 != null) {
            abstractC1315m = new C1328q().m20975j0(abstractC1315m).m20975j0(abstractC1315m2).m20965r0(1);
        } else if (abstractC1315m == null) {
            abstractC1315m = abstractC1315m2 != null ? abstractC1315m2 : null;
        }
        if (abstractC1315m3 != null) {
            C1328q c1328q = new C1328q();
            if (abstractC1315m != null) {
                c1328q.m20975j0(abstractC1315m);
            }
            c1328q.m20975j0(abstractC1315m3);
            return c1328q;
        }
        return abstractC1315m;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: n */
    public Object mo21069n(Object obj, Object obj2, Object obj3) {
        C1328q c1328q = new C1328q();
        if (obj != null) {
            c1328q.m20975j0((AbstractC1315m) obj);
        }
        if (obj2 != null) {
            c1328q.m20975j0((AbstractC1315m) obj2);
        }
        if (obj3 != null) {
            c1328q.m20975j0((AbstractC1315m) obj3);
        }
        return c1328q;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: p */
    public void mo21068p(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1315m) obj).mo20990Q(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: q */
    public void mo21067q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        AbstractC1315m abstractC1315m = (AbstractC1315m) obj;
        int i = 0;
        if (abstractC1315m instanceof C1328q) {
            C1328q c1328q = (C1328q) abstractC1315m;
            int m20971m0 = c1328q.m20971m0();
            while (i < m20971m0) {
                mo21067q(c1328q.m20973l0(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m21076C(abstractC1315m)) {
            List<View> m21033C = abstractC1315m.m21033C();
            if (m21033C.size() != arrayList.size() || !m21033C.containsAll(arrayList)) {
                return;
            }
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                abstractC1315m.mo20984b(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC1315m.mo20990Q(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: r */
    public void mo21066r(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC1315m) obj).mo20986a(new C1294b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: t */
    public void mo21065t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC1315m) obj).mo20986a(new C1295c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: u */
    public void mo21064u(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC1315m) obj).mo20985a0(new C1296d(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: v */
    public void mo21063v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m24008k(view, rect);
            ((AbstractC1315m) obj).mo20985a0(new C1293a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: z */
    public void mo21062z(Object obj, View view, ArrayList<View> arrayList) {
        C1328q c1328q = (C1328q) obj;
        List<View> m21033C = c1328q.m21033C();
        m21033C.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC0596u.m24013d(m21033C, arrayList.get(i));
        }
        m21033C.add(view);
        arrayList.add(view);
        mo21074b(c1328q, arrayList);
    }
}
