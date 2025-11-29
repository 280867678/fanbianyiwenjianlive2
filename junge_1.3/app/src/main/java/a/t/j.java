package a.t;

import a.e.e;
import a.h.j.m;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.os.Build;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class j implements Cloneable {
    public static final int[] v = {2, 1, 3, 4};
    public static final f w = new a();
    public static ThreadLocal<a.e.a<Animator, b>> x = new ThreadLocal<>();
    public ArrayList<r> l;
    public ArrayList<r> m;
    public c t;

    /* renamed from: b  reason: collision with root package name */
    public String f1425b = getClass().getName();

    /* renamed from: c  reason: collision with root package name */
    public long f1426c = -1;

    /* renamed from: d  reason: collision with root package name */
    public long f1427d = -1;

    /* renamed from: e  reason: collision with root package name */
    public TimeInterpolator f1428e = null;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList<Integer> f1429f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<View> f1430g = new ArrayList<>();
    public s h = new s();
    public s i = new s();
    public p j = null;
    public int[] k = v;
    public ArrayList<Animator> n = new ArrayList<>();
    public int o = 0;
    public boolean p = false;
    public boolean q = false;
    public ArrayList<d> r = null;
    public ArrayList<Animator> s = new ArrayList<>();
    public f u = w;

    /* loaded from: classes.dex */
    public static class a extends f {
        @Override // a.t.f
        public Path a(float f2, float f3, float f4, float f5) {
            Path path = new Path();
            path.moveTo(f2, f3);
            path.lineTo(f4, f5);
            return path;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public View f1431a;

        /* renamed from: b  reason: collision with root package name */
        public String f1432b;

        /* renamed from: c  reason: collision with root package name */
        public r f1433c;

        /* renamed from: d  reason: collision with root package name */
        public l0 f1434d;

        /* renamed from: e  reason: collision with root package name */
        public j f1435e;

        public b(View view, String str, j jVar, l0 l0Var, r rVar) {
            this.f1431a = view;
            this.f1432b = str;
            this.f1433c = rVar;
            this.f1434d = l0Var;
            this.f1435e = jVar;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(j jVar);

        void b(j jVar);

        void c(j jVar);

        void d(j jVar);

        void e(j jVar);
    }

    public static void c(s sVar, View view, r rVar) {
        sVar.f1456a.put(view, rVar);
        int id = view.getId();
        if (id >= 0) {
            if (sVar.f1457b.indexOfKey(id) >= 0) {
                sVar.f1457b.put(id, null);
            } else {
                sVar.f1457b.put(id, view);
            }
        }
        String k = m.k(view);
        if (k != null) {
            if (sVar.f1459d.e(k) >= 0) {
                sVar.f1459d.put(k, null);
            } else {
                sVar.f1459d.put(k, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                e<View> eVar = sVar.f1458c;
                if (eVar.f570b) {
                    eVar.d();
                }
                if (a.e.d.b(eVar.f571c, eVar.f573e, itemIdAtPosition) >= 0) {
                    View e2 = sVar.f1458c.e(itemIdAtPosition);
                    if (e2 != null) {
                        e2.setHasTransientState(false);
                        sVar.f1458c.g(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                view.setHasTransientState(true);
                sVar.f1458c.g(itemIdAtPosition, view);
            }
        }
    }

    public static a.e.a<Animator, b> o() {
        a.e.a<Animator, b> aVar = x.get();
        if (aVar != null) {
            return aVar;
        }
        a.e.a<Animator, b> aVar2 = new a.e.a<>();
        x.set(aVar2);
        return aVar2;
    }

    public static boolean t(r rVar, r rVar2, String str) {
        Object obj = rVar.f1453a.get(str);
        Object obj2 = rVar2.f1453a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    public void A(c cVar) {
        this.t = cVar;
    }

    public j B(TimeInterpolator timeInterpolator) {
        this.f1428e = timeInterpolator;
        return this;
    }

    public void C(f fVar) {
        if (fVar == null) {
            fVar = w;
        }
        this.u = fVar;
    }

    public void D(o oVar) {
    }

    public j E(long j) {
        this.f1426c = j;
        return this;
    }

    public void F() {
        if (this.o == 0) {
            ArrayList<d> arrayList = this.r;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.r.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((d) arrayList2.get(i)).c(this);
                }
            }
            this.q = false;
        }
        this.o++;
    }

    public String G(String str) {
        StringBuilder i = b.a.a.a.a.i(str);
        i.append(getClass().getSimpleName());
        i.append("@");
        i.append(Integer.toHexString(hashCode()));
        i.append(": ");
        String sb = i.toString();
        if (this.f1427d != -1) {
            sb = sb + "dur(" + this.f1427d + ") ";
        }
        if (this.f1426c != -1) {
            sb = sb + "dly(" + this.f1426c + ") ";
        }
        if (this.f1428e != null) {
            sb = sb + "interp(" + this.f1428e + ") ";
        }
        if (this.f1429f.size() <= 0 && this.f1430g.size() <= 0) {
            return sb;
        }
        String e2 = b.a.a.a.a.e(sb, "tgts(");
        if (this.f1429f.size() > 0) {
            for (int i2 = 0; i2 < this.f1429f.size(); i2++) {
                if (i2 > 0) {
                    e2 = b.a.a.a.a.e(e2, ", ");
                }
                StringBuilder i3 = b.a.a.a.a.i(e2);
                i3.append(this.f1429f.get(i2));
                e2 = i3.toString();
            }
        }
        if (this.f1430g.size() > 0) {
            for (int i4 = 0; i4 < this.f1430g.size(); i4++) {
                if (i4 > 0) {
                    e2 = b.a.a.a.a.e(e2, ", ");
                }
                StringBuilder i5 = b.a.a.a.a.i(e2);
                i5.append(this.f1430g.get(i4));
                e2 = i5.toString();
            }
        }
        return b.a.a.a.a.e(e2, ")");
    }

    public j a(d dVar) {
        if (this.r == null) {
            this.r = new ArrayList<>();
        }
        this.r.add(dVar);
        return this;
    }

    public j b(View view) {
        this.f1430g.add(view);
        return this;
    }

    public abstract void d(r rVar);

    public final void e(View view, boolean z) {
        if (view != null) {
            view.getId();
            if (view.getParent() instanceof ViewGroup) {
                r rVar = new r(view);
                if (z) {
                    g(rVar);
                } else {
                    d(rVar);
                }
                rVar.f1455c.add(this);
                f(rVar);
                c(z ? this.h : this.i, view, rVar);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    e(viewGroup.getChildAt(i), z);
                }
            }
        }
    }

    public void f(r rVar) {
    }

    public abstract void g(r rVar);

    public void h(ViewGroup viewGroup, boolean z) {
        i(z);
        if (this.f1429f.size() > 0 || this.f1430g.size() > 0) {
            for (int i = 0; i < this.f1429f.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f1429f.get(i).intValue());
                if (findViewById != null) {
                    r rVar = new r(findViewById);
                    if (z) {
                        g(rVar);
                    } else {
                        d(rVar);
                    }
                    rVar.f1455c.add(this);
                    f(rVar);
                    c(z ? this.h : this.i, findViewById, rVar);
                }
            }
            for (int i2 = 0; i2 < this.f1430g.size(); i2++) {
                View view = this.f1430g.get(i2);
                r rVar2 = new r(view);
                if (z) {
                    g(rVar2);
                } else {
                    d(rVar2);
                }
                rVar2.f1455c.add(this);
                f(rVar2);
                c(z ? this.h : this.i, view, rVar2);
            }
            return;
        }
        e(viewGroup, z);
    }

    public void i(boolean z) {
        s sVar;
        if (z) {
            this.h.f1456a.clear();
            this.h.f1457b.clear();
            sVar = this.h;
        } else {
            this.i.f1456a.clear();
            this.i.f1457b.clear();
            sVar = this.i;
        }
        sVar.f1458c.b();
    }

    /* renamed from: j */
    public j clone() {
        try {
            j jVar = (j) super.clone();
            jVar.s = new ArrayList<>();
            jVar.h = new s();
            jVar.i = new s();
            jVar.l = null;
            jVar.m = null;
            return jVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, r rVar, r rVar2) {
        return null;
    }

    public void l(ViewGroup viewGroup, s sVar, s sVar2, ArrayList<r> arrayList, ArrayList<r> arrayList2) {
        r rVar;
        View view;
        a.e.a<Animator, b> o = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            r rVar2 = arrayList.get(i);
            r rVar3 = arrayList2.get(i);
            if (rVar2 != null && !rVar2.f1455c.contains(this)) {
                rVar2 = null;
            }
            if (rVar3 != null && !rVar3.f1455c.contains(this)) {
                rVar3 = null;
            }
            if (!(rVar2 == null && rVar3 == null)) {
                if (rVar2 == null || rVar3 == null || r(rVar2, rVar3)) {
                    Animator k = k(viewGroup, rVar2, rVar3);
                    if (k != null) {
                        if (rVar3 != null) {
                            View view2 = rVar3.f1454b;
                            String[] p = p();
                            if (p != null && p.length > 0) {
                                rVar = new r(view2);
                                r rVar4 = sVar2.f1456a.get(view2);
                                if (rVar4 != null) {
                                    int i2 = 0;
                                    while (i2 < p.length) {
                                        rVar.f1453a.put(p[i2], rVar4.f1453a.get(p[i2]));
                                        i2++;
                                        k = k;
                                        size = size;
                                        rVar4 = rVar4;
                                    }
                                }
                                int i3 = o.f601d;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= i3) {
                                        break;
                                    }
                                    b bVar = o.get(o.h(i4));
                                    if (bVar.f1433c != null && bVar.f1431a == view2 && bVar.f1432b.equals(this.f1425b) && bVar.f1433c.equals(rVar)) {
                                        k = null;
                                        break;
                                    }
                                    i4++;
                                }
                            } else {
                                size = size;
                                k = k;
                                rVar = null;
                            }
                            view = view2;
                        } else {
                            size = size;
                            view = rVar2.f1454b;
                            k = k;
                            rVar = null;
                        }
                        if (k != null) {
                            o.put(k, new b(view, this.f1425b, this, a0.b(viewGroup), rVar));
                            this.s.add(k);
                        }
                    }
                    size = size;
                }
            }
            size = size;
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator = this.s.get(sparseIntArray.keyAt(i5));
                animator.setStartDelay(animator.getStartDelay() + (sparseIntArray.valueAt(i5) - Long.MAX_VALUE));
            }
        }
    }

    public void m() {
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            ArrayList<d> arrayList = this.r;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.r.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((d) arrayList2.get(i2)).e(this);
                }
            }
            for (int i3 = 0; i3 < this.h.f1458c.h(); i3++) {
                View i4 = this.h.f1458c.i(i3);
                if (i4 != null) {
                    WeakHashMap<View, String> weakHashMap = m.f910a;
                    i4.setHasTransientState(false);
                }
            }
            for (int i5 = 0; i5 < this.i.f1458c.h(); i5++) {
                View i6 = this.i.f1458c.i(i5);
                if (i6 != null) {
                    WeakHashMap<View, String> weakHashMap2 = m.f910a;
                    i6.setHasTransientState(false);
                }
            }
            this.q = true;
        }
    }

    public r n(View view, boolean z) {
        p pVar = this.j;
        if (pVar != null) {
            return pVar.n(view, z);
        }
        ArrayList<r> arrayList = z ? this.l : this.m;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = -1;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            r rVar = arrayList.get(i2);
            if (rVar == null) {
                return null;
            }
            if (rVar.f1454b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.m : this.l).get(i);
    }

    public String[] p() {
        return null;
    }

    public r q(View view, boolean z) {
        p pVar = this.j;
        if (pVar != null) {
            return pVar.q(view, z);
        }
        return (z ? this.h : this.i).f1456a.getOrDefault(view, null);
    }

    public boolean r(r rVar, r rVar2) {
        if (rVar == null || rVar2 == null) {
            return false;
        }
        String[] p = p();
        if (p != null) {
            for (String str : p) {
                if (!t(rVar, rVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : rVar.f1453a.keySet()) {
            if (t(rVar, rVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    public boolean s(View view) {
        return (this.f1429f.size() == 0 && this.f1430g.size() == 0) || this.f1429f.contains(Integer.valueOf(view.getId())) || this.f1430g.contains(view);
    }

    public String toString() {
        return G("");
    }

    public void u(View view) {
        int i;
        if (!this.q) {
            a.e.a<Animator, b> o = o();
            int i2 = o.f601d;
            l0 b2 = a0.b(view);
            int i3 = i2 - 1;
            while (true) {
                i = 0;
                if (i3 < 0) {
                    break;
                }
                b k = o.k(i3);
                if (k.f1431a != null && b2.equals(k.f1434d)) {
                    Animator h = o.h(i3);
                    if (Build.VERSION.SDK_INT >= 19) {
                        h.pause();
                    } else {
                        ArrayList<Animator.AnimatorListener> listeners = h.getListeners();
                        if (listeners != null) {
                            int size = listeners.size();
                            while (i < size) {
                                Animator.AnimatorListener animatorListener = listeners.get(i);
                                if (animatorListener instanceof a.t.a) {
                                    ((a.t.a) animatorListener).onAnimationPause(h);
                                }
                                i++;
                            }
                        }
                    }
                }
                i3--;
            }
            ArrayList<d> arrayList = this.r;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.r.clone();
                int size2 = arrayList2.size();
                while (i < size2) {
                    ((d) arrayList2.get(i)).a(this);
                    i++;
                }
            }
            this.p = true;
        }
    }

    public j v(d dVar) {
        ArrayList<d> arrayList = this.r;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.r.size() == 0) {
            this.r = null;
        }
        return this;
    }

    public j w(View view) {
        this.f1430g.remove(view);
        return this;
    }

    public void x(View view) {
        if (this.p) {
            if (!this.q) {
                a.e.a<Animator, b> o = o();
                int i = o.f601d;
                l0 b2 = a0.b(view);
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    b k = o.k(i2);
                    if (k.f1431a != null && b2.equals(k.f1434d)) {
                        Animator h = o.h(i2);
                        if (Build.VERSION.SDK_INT >= 19) {
                            h.resume();
                        } else {
                            ArrayList<Animator.AnimatorListener> listeners = h.getListeners();
                            if (listeners != null) {
                                int size = listeners.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    Animator.AnimatorListener animatorListener = listeners.get(i3);
                                    if (animatorListener instanceof a.t.a) {
                                        ((a.t.a) animatorListener).onAnimationResume(h);
                                    }
                                }
                            }
                        }
                    }
                }
                ArrayList<d> arrayList = this.r;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.r.clone();
                    int size2 = arrayList2.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        ((d) arrayList2.get(i4)).b(this);
                    }
                }
            }
            this.p = false;
        }
    }

    public void y() {
        F();
        a.e.a<Animator, b> o = o();
        Iterator<Animator> it = this.s.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (o.containsKey(next)) {
                F();
                if (next != null) {
                    next.addListener(new k(this, o));
                    long j = this.f1427d;
                    if (j >= 0) {
                        next.setDuration(j);
                    }
                    long j2 = this.f1426c;
                    if (j2 >= 0) {
                        next.setStartDelay(next.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.f1428e;
                    if (timeInterpolator != null) {
                        next.setInterpolator(timeInterpolator);
                    }
                    next.addListener(new l(this));
                    next.start();
                }
            }
        }
        this.s.clear();
        m();
    }

    public j z(long j) {
        this.f1427d = j;
        return this;
    }
}
