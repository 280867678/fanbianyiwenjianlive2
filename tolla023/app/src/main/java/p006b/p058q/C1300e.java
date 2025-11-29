package p006b.p058q;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0596u;
import java.util.ArrayList;
import java.util.List;
import p006b.p058q.AbstractC1323m;

@SuppressLint({"RestrictedApi"})
/* renamed from: b.q.e */
/* loaded from: classes.dex */
public class C1300e extends AbstractC0596u {

    /* renamed from: b.q.e$a */
    /* loaded from: classes.dex */
    class C1301a extends AbstractC1323m.AbstractC1328e {

        /* renamed from: a */
        final /* synthetic */ Rect f6169a;

        C1301a(Rect rect) {
            this.f6169a = rect;
        }
    }

    /* renamed from: b.q.e$b */
    /* loaded from: classes.dex */
    class C1302b implements AbstractC1323m.AbstractC1329f {

        /* renamed from: a */
        final /* synthetic */ View f6171a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f6172b;

        C1302b(View view, ArrayList arrayList) {
            this.f6171a = view;
            this.f6172b = arrayList;
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: a */
        public void mo22007a(AbstractC1323m abstractC1323m) {
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: b */
        public void mo22046b(AbstractC1323m abstractC1323m) {
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: c */
        public void mo22006c(AbstractC1323m abstractC1323m) {
            abstractC1323m.mo22036P(this);
            this.f6171a.setVisibility(8);
            int size = this.f6172b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f6172b.get(i)).setVisibility(0);
            }
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: d */
        public void mo22045d(AbstractC1323m abstractC1323m) {
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: e */
        public void mo22044e(AbstractC1323m abstractC1323m) {
        }
    }

    /* renamed from: b.q.e$c */
    /* loaded from: classes.dex */
    class C1303c extends C1331n {

        /* renamed from: a */
        final /* synthetic */ Object f6174a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f6175b;

        /* renamed from: c */
        final /* synthetic */ Object f6176c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f6177d;

        /* renamed from: e */
        final /* synthetic */ Object f6178e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f6179f;

        C1303c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f6174a = obj;
            this.f6175b = arrayList;
            this.f6176c = obj2;
            this.f6177d = arrayList2;
            this.f6178e = obj3;
            this.f6179f = arrayList3;
        }

        @Override // p006b.p058q.C1331n, p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: a */
        public void mo22007a(AbstractC1323m abstractC1323m) {
            Object obj = this.f6174a;
            if (obj != null) {
                C1300e.this.mo22112q(obj, this.f6175b, null);
            }
            Object obj2 = this.f6176c;
            if (obj2 != null) {
                C1300e.this.mo22112q(obj2, this.f6177d, null);
            }
            Object obj3 = this.f6178e;
            if (obj3 != null) {
                C1300e.this.mo22112q(obj3, this.f6179f, null);
            }
        }

        @Override // p006b.p058q.AbstractC1323m.AbstractC1329f
        /* renamed from: c */
        public void mo22006c(AbstractC1323m abstractC1323m) {
            abstractC1323m.mo22036P(this);
        }
    }

    /* renamed from: b.q.e$d */
    /* loaded from: classes.dex */
    class C1304d extends AbstractC1323m.AbstractC1328e {

        /* renamed from: a */
        final /* synthetic */ Rect f6181a;

        C1304d(Rect rect) {
            this.f6181a = rect;
        }
    }

    /* renamed from: C */
    private static boolean m22121C(AbstractC1323m abstractC1323m) {
        return !AbstractC0596u.m25042l(abstractC1323m.m22048z()) || !AbstractC0596u.m25042l(abstractC1323m.m22080A()) || !AbstractC0596u.m25042l(abstractC1323m.m22079B());
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: A */
    public void mo22123A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        C1336q c1336q = (C1336q) obj;
        if (c1336q != null) {
            c1336q.m22078C().clear();
            c1336q.m22078C().addAll(arrayList2);
            mo22112q(c1336q, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: B */
    public Object mo22122B(Object obj) {
        if (obj == null) {
            return null;
        }
        C1336q c1336q = new C1336q();
        c1336q.m22020j0((AbstractC1323m) obj);
        return c1336q;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: a */
    public void mo22120a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1323m) obj).mo22029b(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: b */
    public void mo22119b(Object obj, ArrayList<View> arrayList) {
        AbstractC1323m abstractC1323m = (AbstractC1323m) obj;
        if (abstractC1323m == null) {
            return;
        }
        int i = 0;
        if (abstractC1323m instanceof C1336q) {
            C1336q c1336q = (C1336q) abstractC1323m;
            int m22016m0 = c1336q.m22016m0();
            while (i < m22016m0) {
                mo22119b(c1336q.m22017l0(i), arrayList);
                i++;
            }
        } else if (m22121C(abstractC1323m) || !AbstractC0596u.m25042l(abstractC1323m.m22078C())) {
        } else {
            int size = arrayList.size();
            while (i < size) {
                abstractC1323m.mo22029b(arrayList.get(i));
                i++;
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: c */
    public void mo22118c(ViewGroup viewGroup, Object obj) {
        C1332o.m22042b(viewGroup, (AbstractC1323m) obj);
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: e */
    public boolean mo22117e(Object obj) {
        return obj instanceof AbstractC1323m;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: g */
    public Object mo22116g(Object obj) {
        if (obj != null) {
            return ((AbstractC1323m) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: m */
    public Object mo22115m(Object obj, Object obj2, Object obj3) {
        AbstractC1323m abstractC1323m = (AbstractC1323m) obj;
        AbstractC1323m abstractC1323m2 = (AbstractC1323m) obj2;
        AbstractC1323m abstractC1323m3 = (AbstractC1323m) obj3;
        if (abstractC1323m != null && abstractC1323m2 != null) {
            abstractC1323m = new C1336q().m22020j0(abstractC1323m).m22020j0(abstractC1323m2).m22010r0(1);
        } else if (abstractC1323m == null) {
            abstractC1323m = abstractC1323m2 != null ? abstractC1323m2 : null;
        }
        if (abstractC1323m3 != null) {
            C1336q c1336q = new C1336q();
            if (abstractC1323m != null) {
                c1336q.m22020j0(abstractC1323m);
            }
            c1336q.m22020j0(abstractC1323m3);
            return c1336q;
        }
        return abstractC1323m;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: n */
    public Object mo22114n(Object obj, Object obj2, Object obj3) {
        C1336q c1336q = new C1336q();
        if (obj != null) {
            c1336q.m22020j0((AbstractC1323m) obj);
        }
        if (obj2 != null) {
            c1336q.m22020j0((AbstractC1323m) obj2);
        }
        if (obj3 != null) {
            c1336q.m22020j0((AbstractC1323m) obj3);
        }
        return c1336q;
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: p */
    public void mo22113p(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1323m) obj).mo22035Q(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: q */
    public void mo22112q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        AbstractC1323m abstractC1323m = (AbstractC1323m) obj;
        int i = 0;
        if (abstractC1323m instanceof C1336q) {
            C1336q c1336q = (C1336q) abstractC1323m;
            int m22016m0 = c1336q.m22016m0();
            while (i < m22016m0) {
                mo22112q(c1336q.m22017l0(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m22121C(abstractC1323m)) {
            List<View> m22078C = abstractC1323m.m22078C();
            if (m22078C.size() != arrayList.size() || !m22078C.containsAll(arrayList)) {
                return;
            }
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                abstractC1323m.mo22029b(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC1323m.mo22035Q(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: r */
    public void mo22111r(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC1323m) obj).mo22031a(new C1302b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: t */
    public void mo22110t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC1323m) obj).mo22031a(new C1303c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: u */
    public void mo22109u(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC1323m) obj).mo22030a0(new C1304d(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: v */
    public void mo22108v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m25043k(view, rect);
            ((AbstractC1323m) obj).mo22030a0(new C1301a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0596u
    /* renamed from: z */
    public void mo22107z(Object obj, View view, ArrayList<View> arrayList) {
        C1336q c1336q = (C1336q) obj;
        List<View> m22078C = c1336q.m22078C();
        m22078C.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC0596u.m25048d(m22078C, arrayList.get(i));
        }
        m22078C.add(view);
        arrayList.add(view);
        mo22119b(c1336q, arrayList);
    }
}
