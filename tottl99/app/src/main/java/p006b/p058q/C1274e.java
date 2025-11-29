package p006b.p058q;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC0585u;
import java.util.ArrayList;
import java.util.List;
import p006b.p058q.AbstractC1297m;

@SuppressLint({"RestrictedApi"})
/* renamed from: b.q.e */
/* loaded from: classes.dex */
public class C1274e extends AbstractC0585u {

    /* renamed from: b.q.e$a */
    /* loaded from: classes.dex */
    class C1275a extends AbstractC1297m.AbstractC1302e {

        /* renamed from: a */
        final /* synthetic */ Rect f6176a;

        C1275a(Rect rect) {
            this.f6176a = rect;
        }
    }

    /* renamed from: b.q.e$b */
    /* loaded from: classes.dex */
    class C1276b implements AbstractC1297m.AbstractC1303f {

        /* renamed from: a */
        final /* synthetic */ View f6178a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f6179b;

        C1276b(View view, ArrayList arrayList) {
            this.f6178a = view;
            this.f6179b = arrayList;
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: a */
        public void mo6423a(AbstractC1297m abstractC1297m) {
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: b */
        public void mo6401b(AbstractC1297m abstractC1297m) {
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: c */
        public void mo6402c(AbstractC1297m abstractC1297m) {
            abstractC1297m.mo6455P(this);
            this.f6178a.setVisibility(8);
            int size = this.f6179b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f6179b.get(i)).setVisibility(0);
            }
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: d */
        public void mo6403d(AbstractC1297m abstractC1297m) {
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: e */
        public void mo6404e(AbstractC1297m abstractC1297m) {
        }
    }

    /* renamed from: b.q.e$c */
    /* loaded from: classes.dex */
    class C1277c extends C1305n {

        /* renamed from: a */
        final /* synthetic */ Object f6181a;

        /* renamed from: b */
        final /* synthetic */ ArrayList f6182b;

        /* renamed from: c */
        final /* synthetic */ Object f6183c;

        /* renamed from: d */
        final /* synthetic */ ArrayList f6184d;

        /* renamed from: e */
        final /* synthetic */ Object f6185e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f6186f;

        C1277c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f6181a = obj;
            this.f6182b = arrayList;
            this.f6183c = obj2;
            this.f6184d = arrayList2;
            this.f6185e = obj3;
            this.f6186f = arrayList3;
        }

        @Override // p006b.p058q.C1305n, p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: a */
        public void mo6423a(AbstractC1297m abstractC1297m) {
            Object obj = this.f6181a;
            if (obj != null) {
                C1274e.this.mo3495q(obj, this.f6182b, null);
            }
            Object obj2 = this.f6183c;
            if (obj2 != null) {
                C1274e.this.mo3495q(obj2, this.f6184d, null);
            }
            Object obj3 = this.f6185e;
            if (obj3 != null) {
                C1274e.this.mo3495q(obj3, this.f6186f, null);
            }
        }

        @Override // p006b.p058q.AbstractC1297m.AbstractC1303f
        /* renamed from: c */
        public void mo6402c(AbstractC1297m abstractC1297m) {
            abstractC1297m.mo6455P(this);
        }
    }

    /* renamed from: b.q.e$d */
    /* loaded from: classes.dex */
    class C1278d extends AbstractC1297m.AbstractC1302e {

        /* renamed from: a */
        final /* synthetic */ Rect f6188a;

        C1278d(Rect rect) {
            this.f6188a = rect;
        }
    }

    /* renamed from: C */
    private static boolean m6879C(AbstractC1297m abstractC1297m) {
        return !AbstractC0585u.m3189l(abstractC1297m.mo6487z()) || !AbstractC0585u.m3189l(abstractC1297m.mo6448A()) || !AbstractC0585u.m3189l(abstractC1297m.mo6449B());
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: A */
    public void mo3485A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        C1310q c1310q = (C1310q) obj;
        if (c1310q != null) {
            c1310q.mo6450C().clear();
            c1310q.mo6450C().addAll(arrayList2);
            mo3495q(c1310q, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: B */
    public Object mo3486B(Object obj) {
        if (obj == null) {
            return null;
        }
        C1310q c1310q = new C1310q();
        c1310q.mo6496j0((AbstractC1297m) obj);
        return c1310q;
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: a */
    public void mo3487a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1297m) obj).mo6462b(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: b */
    public void mo3488b(Object obj, ArrayList<View> arrayList) {
        AbstractC1297m abstractC1297m = (AbstractC1297m) obj;
        if (abstractC1297m == null) {
            return;
        }
        int i = 0;
        if (abstractC1297m instanceof C1310q) {
            C1310q c1310q = (C1310q) abstractC1297m;
            int mo6498m0 = c1310q.mo6498m0();
            while (i < mo6498m0) {
                mo3488b(c1310q.mo6497l0(i), arrayList);
                i++;
            }
        } else if (m6879C(abstractC1297m) || !AbstractC0585u.m3189l(abstractC1297m.mo6450C())) {
        } else {
            int size = arrayList.size();
            while (i < size) {
                abstractC1297m.mo6462b(arrayList.get(i));
                i++;
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: c */
    public void mo3489c(ViewGroup viewGroup, Object obj) {
        C1306o.m7017b(viewGroup, (AbstractC1297m) obj);
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: e */
    public boolean mo3490e(Object obj) {
        return obj instanceof AbstractC1297m;
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: g */
    public Object mo3491g(Object obj) {
        if (obj != null) {
            return ((AbstractC1297m) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: m */
    public Object mo3492m(Object obj, Object obj2, Object obj3) {
        AbstractC1297m abstractC1297m = (AbstractC1297m) obj;
        AbstractC1297m abstractC1297m2 = (AbstractC1297m) obj2;
        AbstractC1297m abstractC1297m3 = (AbstractC1297m) obj3;
        if (abstractC1297m != null && abstractC1297m2 != null) {
            abstractC1297m = new C1310q().mo6496j0(abstractC1297m).mo6496j0(abstractC1297m2).mo6503r0(1);
        } else if (abstractC1297m == null) {
            abstractC1297m = abstractC1297m2 != null ? abstractC1297m2 : null;
        }
        if (abstractC1297m3 != null) {
            C1310q c1310q = new C1310q();
            if (abstractC1297m != null) {
                c1310q.mo6496j0(abstractC1297m);
            }
            c1310q.mo6496j0(abstractC1297m3);
            return c1310q;
        }
        return abstractC1297m;
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: n */
    public Object mo3493n(Object obj, Object obj2, Object obj3) {
        C1310q c1310q = new C1310q();
        if (obj != null) {
            c1310q.mo6496j0((AbstractC1297m) obj);
        }
        if (obj2 != null) {
            c1310q.mo6496j0((AbstractC1297m) obj2);
        }
        if (obj3 != null) {
            c1310q.mo6496j0((AbstractC1297m) obj3);
        }
        return c1310q;
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: p */
    public void mo3494p(Object obj, View view) {
        if (obj != null) {
            ((AbstractC1297m) obj).mo6456Q(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: q */
    public void mo3495q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        AbstractC1297m abstractC1297m = (AbstractC1297m) obj;
        int i = 0;
        if (abstractC1297m instanceof C1310q) {
            C1310q c1310q = (C1310q) abstractC1297m;
            int mo6498m0 = c1310q.mo6498m0();
            while (i < mo6498m0) {
                mo3495q(c1310q.mo6497l0(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m6879C(abstractC1297m)) {
            List<View> mo6450C = abstractC1297m.mo6450C();
            if (mo6450C.size() != arrayList.size() || !mo6450C.containsAll(arrayList)) {
                return;
            }
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                abstractC1297m.mo6462b(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC1297m.mo6456Q(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: r */
    public void mo3496r(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC1297m) obj).mo6460a(new C1276b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: t */
    public void mo3497t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC1297m) obj).mo6460a(new C1277c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: u */
    public void mo3498u(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC1297m) obj).mo6461a0(new C1278d(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: v */
    public void mo3499v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            mo3521k(view, rect);
            ((AbstractC1297m) obj).mo6461a0(new C1275a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC0585u
    /* renamed from: z */
    public void mo3501z(Object obj, View view, ArrayList<View> arrayList) {
        C1310q c1310q = (C1310q) obj;
        List<View> mo6450C = c1310q.mo6450C();
        mo6450C.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC0585u.m3186d(mo6450C, arrayList.get(i));
        }
        mo6450C.add(view);
        arrayList.add(view);
        mo3488b(c1310q, arrayList);
    }
}
