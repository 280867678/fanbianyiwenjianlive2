package a.t;

import a.h.j.m;
import a.l.a.c0;
import a.t.j;
import a.t.n;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.junge.algorithmAide.R;
import java.util.ArrayList;
import java.util.Iterator;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public class e extends c0 {

    /* loaded from: classes.dex */
    public class a extends j.c {
        public a(e eVar, Rect rect) {
        }
    }

    /* loaded from: classes.dex */
    public class b implements j.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f1390a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ArrayList f1391b;

        public b(e eVar, View view, ArrayList arrayList) {
            this.f1390a = view;
            this.f1391b = arrayList;
        }

        @Override // a.t.j.d
        public void a(j jVar) {
        }

        @Override // a.t.j.d
        public void b(j jVar) {
        }

        @Override // a.t.j.d
        public void c(j jVar) {
        }

        @Override // a.t.j.d
        public void d(j jVar) {
        }

        @Override // a.t.j.d
        public void e(j jVar) {
            jVar.v(this);
            this.f1390a.setVisibility(8);
            int size = this.f1391b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f1391b.get(i)).setVisibility(0);
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends m {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Object f1392a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ArrayList f1393b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Object f1394c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ArrayList f1395d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Object f1396e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ ArrayList f1397f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f1392a = obj;
            this.f1393b = arrayList;
            this.f1394c = obj2;
            this.f1395d = arrayList2;
            this.f1396e = obj3;
            this.f1397f = arrayList3;
        }

        @Override // a.t.m, a.t.j.d
        public void c(j jVar) {
            Object obj = this.f1392a;
            if (obj != null) {
                e.this.n(obj, this.f1393b, null);
            }
            Object obj2 = this.f1394c;
            if (obj2 != null) {
                e.this.n(obj2, this.f1395d, null);
            }
            Object obj3 = this.f1396e;
            if (obj3 != null) {
                e.this.n(obj3, this.f1397f, null);
            }
        }

        @Override // a.t.j.d
        public void e(j jVar) {
            jVar.v(this);
        }
    }

    /* loaded from: classes.dex */
    public class d extends j.c {
        public d(e eVar, Rect rect) {
        }
    }

    public static boolean v(j jVar) {
        return !c0.k(jVar.f1429f) || !c0.k(null) || !c0.k(null);
    }

    @Override // a.l.a.c0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((j) obj).b(view);
        }
    }

    @Override // a.l.a.c0
    public void b(Object obj, ArrayList<View> arrayList) {
        j jVar = (j) obj;
        if (jVar != null) {
            int i = 0;
            if (jVar instanceof p) {
                p pVar = (p) jVar;
                int size = pVar.y.size();
                while (i < size) {
                    b(pVar.I(i), arrayList);
                    i++;
                }
            } else if (!v(jVar) && c0.k(jVar.f1430g)) {
                int size2 = arrayList.size();
                while (i < size2) {
                    jVar.b(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    @Override // a.l.a.c0
    public void c(ViewGroup viewGroup, Object obj) {
        j jVar = (j) obj;
        if (!n.f1443c.contains(viewGroup) && m.m(viewGroup)) {
            n.f1443c.add(viewGroup);
            j j = jVar.clone();
            ArrayList<j> orDefault = n.a().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<j> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().u(viewGroup);
                }
            }
            if (j != null) {
                j.h(viewGroup, true);
            }
            if (((i) viewGroup.getTag(R.id.transition_current_scene)) == null) {
                viewGroup.setTag(R.id.transition_current_scene, null);
                if (j != null) {
                    n.a aVar = new n.a(j, viewGroup);
                    viewGroup.addOnAttachStateChangeListener(aVar);
                    viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
                    return;
                }
                return;
            }
            throw null;
        }
    }

    @Override // a.l.a.c0
    public boolean e(Object obj) {
        return obj instanceof j;
    }

    @Override // a.l.a.c0
    public Object g(Object obj) {
        if (obj != null) {
            return ((j) obj).clone();
        }
        return null;
    }

    @Override // a.l.a.c0
    public Object l(Object obj, Object obj2, Object obj3) {
        p pVar = new p();
        if (obj != null) {
            pVar.H((j) obj);
        }
        if (obj2 != null) {
            pVar.H((j) obj2);
        }
        if (obj3 != null) {
            pVar.H((j) obj3);
        }
        return pVar;
    }

    @Override // a.l.a.c0
    public void m(Object obj, View view) {
        if (obj != null) {
            ((j) obj).w(view);
        }
    }

    @Override // a.l.a.c0
    public void n(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        j jVar = (j) obj;
        int i = 0;
        if (jVar instanceof p) {
            p pVar = (p) jVar;
            int size = pVar.y.size();
            while (i < size) {
                n(pVar.I(i), arrayList, arrayList2);
                i++;
            }
        } else if (!v(jVar)) {
            ArrayList<View> arrayList3 = jVar.f1430g;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    jVar.b(arrayList2.get(i));
                    i++;
                }
                int size3 = arrayList.size();
                while (true) {
                    size3--;
                    if (size3 >= 0) {
                        jVar.w(arrayList.get(size3));
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // a.l.a.c0
    public void o(Object obj, View view, ArrayList<View> arrayList) {
        ((j) obj).a(new b(this, view, arrayList));
    }

    @Override // a.l.a.c0
    public void p(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((j) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // a.l.a.c0
    public void q(Object obj, Rect rect) {
        if (obj != null) {
            ((j) obj).A(new d(this, rect));
        }
    }

    @Override // a.l.a.c0
    public void r(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            j(view, rect);
            ((j) obj).A(new a(this, rect));
        }
    }

    @Override // a.l.a.c0
    public void s(Object obj, View view, ArrayList<View> arrayList) {
        p pVar = (p) obj;
        ArrayList<View> arrayList2 = pVar.f1430g;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c0.d(arrayList2, arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(pVar, arrayList);
    }

    @Override // a.l.a.c0
    public void t(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        p pVar = (p) obj;
        if (pVar != null) {
            pVar.f1430g.clear();
            pVar.f1430g.addAll(arrayList2);
            n(pVar, arrayList, arrayList2);
        }
    }

    @Override // a.l.a.c0
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        p pVar = new p();
        pVar.H((j) obj);
        return pVar;
    }
}
