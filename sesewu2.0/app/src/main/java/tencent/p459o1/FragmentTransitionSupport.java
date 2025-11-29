package tencent.p459o1;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import tencent.p459o1.AbstractC3628h;
import tencent.p768y0.FragmentTransitionImpl;

@SuppressLint({"RestrictedApi"})
/* renamed from: tencent.o1.d */
/* loaded from: classes.dex */
public class FragmentTransitionSupport extends FragmentTransitionImpl {

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: tencent.o1.d$a */
    /* loaded from: classes.dex */
    public class C3624a extends AbstractC3628h.AbstractC3631c {
        public C3624a(FragmentTransitionSupport dVar, Rect rect) {
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: tencent.o1.d$b */
    /* loaded from: classes.dex */
    public class C3625b implements AbstractC3628h.AbstractC3632d {

        /* renamed from: a */
        public final /* synthetic */ View f15344a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f15345b;

        public C3625b(FragmentTransitionSupport dVar, View view, ArrayList arrayList) {
            this.f15344a = view;
            this.f15345b = arrayList;
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: a */
        public void mo6449a(AbstractC3628h hVar) {
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: b */
        public void mo6476b(AbstractC3628h hVar) {
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: c */
        public void mo6437c(AbstractC3628h hVar) {
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: d */
        public void mo6436d(AbstractC3628h hVar) {
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: e */
        public void mo6435e(AbstractC3628h hVar) {
            hVar.mo6454v(this);
            this.f15344a.setVisibility(8);
            int size = this.f15345b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f15345b.get(i)).setVisibility(0);
            }
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: tencent.o1.d$c */
    /* loaded from: classes.dex */
    public class C3626c extends TransitionListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ Object f15346a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f15347b;

        /* renamed from: c */
        public final /* synthetic */ Object f15348c;

        /* renamed from: d */
        public final /* synthetic */ ArrayList f15349d;

        /* renamed from: e */
        public final /* synthetic */ Object f15350e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList f15351f;

        public C3626c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f15346a = obj;
            this.f15347b = arrayList;
            this.f15348c = obj2;
            this.f15349d = arrayList2;
            this.f15350e = obj3;
            this.f15351f = arrayList3;
        }

        @Override // tencent.p459o1.TransitionListenerAdapter, tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: a */
        public void mo6449a(AbstractC3628h hVar) {
            Object obj = this.f15346a;
            if (obj != null) {
                FragmentTransitionSupport.this.mo853p(obj, this.f15347b, null);
            }
            Object obj2 = this.f15348c;
            if (obj2 != null) {
                FragmentTransitionSupport.this.mo853p(obj2, this.f15349d, null);
            }
            Object obj3 = this.f15350e;
            if (obj3 != null) {
                FragmentTransitionSupport.this.mo853p(obj3, this.f15351f, null);
            }
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: e */
        public void mo6435e(AbstractC3628h hVar) {
            hVar.mo6454v(this);
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: tencent.o1.d$d */
    /* loaded from: classes.dex */
    public class C3627d extends AbstractC3628h.AbstractC3631c {
        public C3627d(FragmentTransitionSupport dVar, Rect rect) {
        }
    }

    /* renamed from: z */
    public static boolean m6492z(AbstractC3628h hVar) {
        return !FragmentTransitionImpl.m858k(hVar.f15359e) || !FragmentTransitionImpl.m858k(null) || !FragmentTransitionImpl.m858k(null);
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: a */
    public void mo868a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC3628h) obj).mo6461b(view);
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: b */
    public void mo867b(Object obj, ArrayList<View> arrayList) {
        AbstractC3628h hVar = (AbstractC3628h) obj;
        if (hVar != null) {
            int i = 0;
            if (hVar instanceof TransitionSet) {
                TransitionSet nVar = (TransitionSet) hVar;
                int size = nVar.f15389x.size();
                while (i < size) {
                    mo867b(nVar.m6466I(i), arrayList);
                    i++;
                }
            } else if (!m6492z(hVar) && FragmentTransitionImpl.m858k(hVar.f15360f)) {
                int size2 = arrayList.size();
                while (i < size2) {
                    hVar.mo6461b(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: c */
    public void mo866c(ViewGroup viewGroup, Object obj) {
        TransitionManager.m6475a(viewGroup, (AbstractC3628h) obj);
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: e */
    public boolean mo864e(Object obj) {
        return obj instanceof AbstractC3628h;
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: g */
    public Object mo862g(Object obj) {
        if (obj != null) {
            return ((AbstractC3628h) obj).clone();
        }
        return null;
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: l */
    public Object mo857l(Object obj, Object obj2, Object obj3) {
        AbstractC3628h hVar = (AbstractC3628h) obj;
        AbstractC3628h hVar2 = (AbstractC3628h) obj2;
        AbstractC3628h hVar3 = (AbstractC3628h) obj3;
        if (hVar != null && hVar2 != null) {
            TransitionSet nVar = new TransitionSet();
            nVar.m6467H(hVar);
            nVar.m6467H(hVar2);
            nVar.m6463L(1);
            hVar = nVar;
        } else if (hVar == null) {
            hVar = hVar2 != null ? hVar2 : null;
        }
        if (hVar3 == null) {
            return hVar;
        }
        TransitionSet nVar2 = new TransitionSet();
        if (hVar != null) {
            nVar2.m6467H(hVar);
        }
        nVar2.m6467H(hVar3);
        return nVar2;
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: m */
    public Object mo856m(Object obj, Object obj2, Object obj3) {
        TransitionSet nVar = new TransitionSet();
        if (obj != null) {
            nVar.m6467H((AbstractC3628h) obj);
        }
        if (obj2 != null) {
            nVar.m6467H((AbstractC3628h) obj2);
        }
        if (obj3 != null) {
            nVar.m6467H((AbstractC3628h) obj3);
        }
        return nVar;
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: o */
    public void mo854o(Object obj, View view) {
        if (obj != null) {
            ((AbstractC3628h) obj).mo6453w(view);
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: p */
    public void mo853p(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        AbstractC3628h hVar = (AbstractC3628h) obj;
        int i = 0;
        if (hVar instanceof TransitionSet) {
            TransitionSet nVar = (TransitionSet) hVar;
            int size = nVar.f15389x.size();
            while (i < size) {
                mo853p(nVar.m6466I(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m6492z(hVar)) {
            ArrayList<View> arrayList3 = hVar.f15360f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    hVar.mo6461b(arrayList2.get(i));
                    i++;
                }
                int size3 = arrayList.size();
                while (true) {
                    size3--;
                    if (size3 >= 0) {
                        hVar.mo6453w(arrayList.get(size3));
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: q */
    public void mo852q(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC3628h) obj).mo6462a(new C3625b(this, view, arrayList));
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: r */
    public void mo851r(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC3628h) obj).mo6462a(new C3626c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: s */
    public void mo850s(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC3628h) obj).mo6473A(new C3627d(this, rect));
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: t */
    public void mo849t(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m859j(view, rect);
            ((AbstractC3628h) obj).mo6473A(new C3624a(this, rect));
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: w */
    public void mo846w(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet nVar = (TransitionSet) obj;
        ArrayList<View> arrayList2 = nVar.f15360f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            FragmentTransitionImpl.m865d(arrayList2, arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        mo867b(nVar, arrayList);
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: x */
    public void mo845x(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet nVar = (TransitionSet) obj;
        if (nVar != null) {
            nVar.f15360f.clear();
            nVar.f15360f.addAll(arrayList2);
            mo853p(nVar, arrayList, arrayList2);
        }
    }

    @Override // tencent.p768y0.FragmentTransitionImpl
    /* renamed from: y */
    public Object mo844y(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet nVar = new TransitionSet();
        nVar.m6467H((AbstractC3628h) obj);
        return nVar;
    }
}
