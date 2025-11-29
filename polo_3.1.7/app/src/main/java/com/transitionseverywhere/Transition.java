package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.support.v4.util.ArrayMap;
import android.support.v4.util.LongSparseArray;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import e.v.f;
import e.v.g.k;
import java.util.ArrayList;
import java.util.Iterator;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Transition implements Cloneable {
    public static final int[] G = {2, 1, 3, 4};
    public static final ThreadLocal<ArrayMap<Animator, c>> H = new ThreadLocal<>();
    public e.v.c D;
    public ArrayMap<String, String> E;
    public ArrayList<e.v.e> u;
    public ArrayList<e.v.e> v;

    /* renamed from: b  reason: collision with root package name */
    public String f7427b = getClass().getName();

    /* renamed from: c  reason: collision with root package name */
    public long f7428c = -1;

    /* renamed from: d  reason: collision with root package name */
    public long f7429d = -1;

    /* renamed from: e  reason: collision with root package name */
    public TimeInterpolator f7430e = null;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList<Integer> f7431f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<View> f7432g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    public ArrayList<String> f7433h = null;

    /* renamed from: i  reason: collision with root package name */
    public ArrayList<Class> f7434i = null;
    public ArrayList<Integer> j = null;
    public ArrayList<View> k = null;
    public ArrayList<Class> l = null;
    public ArrayList<String> m = null;
    public ArrayList<Integer> n = null;
    public ArrayList<View> o = null;
    public ArrayList<Class> p = null;
    public f q = new f();
    public f r = new f();
    public TransitionSet s = null;
    public int[] t = G;
    public boolean w = false;
    public ArrayList<Animator> x = new ArrayList<>();
    public int y = 0;
    public boolean z = false;
    public boolean A = false;
    public ArrayList<d> B = null;
    public ArrayList<Animator> C = new ArrayList<>();
    public PathMotion F = PathMotion.f7426a;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ArrayMap f7435b;

        public a(ArrayMap arrayMap) {
            this.f7435b = arrayMap;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7435b.remove(animator);
            Transition.this.x.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.x.add(animator);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.a();
            animator.removeListener(this);
        }
    }

    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public View f7438a;

        /* renamed from: b  reason: collision with root package name */
        public String f7439b;

        /* renamed from: c  reason: collision with root package name */
        public e.v.e f7440c;

        /* renamed from: d  reason: collision with root package name */
        public Object f7441d;

        /* renamed from: e  reason: collision with root package name */
        public Transition f7442e;

        public c(View view, String str, Transition transition, Object obj, e.v.e eVar) {
            this.f7438a = view;
            this.f7439b = str;
            this.f7440c = eVar;
            this.f7441d = obj;
            this.f7442e = transition;
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(Transition transition);

        void b(Transition transition);

        void c(Transition transition);

        void d(Transition transition);
    }

    /* loaded from: classes2.dex */
    public static class e implements d {
        @Override // com.transitionseverywhere.Transition.d
        public void b(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.d
        public void c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.d
        public void d(Transition transition) {
        }
    }

    public static ArrayMap<Animator, c> j() {
        ArrayMap<Animator, c> arrayMap = H.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        ArrayMap<Animator, c> arrayMap2 = new ArrayMap<>();
        H.set(arrayMap2);
        return arrayMap2;
    }

    public Animator a(ViewGroup viewGroup, e.v.e eVar, e.v.e eVar2) {
        return null;
    }

    public abstract void a(e.v.e eVar);

    public long b() {
        return this.f7429d;
    }

    public TimeInterpolator c() {
        return this.f7430e;
    }

    public abstract void c(e.v.e eVar);

    public String d() {
        return this.f7427b;
    }

    public PathMotion e() {
        return this.F;
    }

    public long f() {
        return this.f7428c;
    }

    public String[] g() {
        return null;
    }

    public void h() {
        i();
        ArrayMap<Animator, c> j = j();
        Iterator<Animator> it = this.C.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (j.containsKey(next)) {
                i();
                a(next, j);
            }
        }
        this.C.clear();
        a();
    }

    public void i() {
        if (this.y == 0) {
            ArrayList<d> arrayList = this.B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.B.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((d) arrayList2.get(i2)).c(this);
                }
            }
            this.A = false;
        }
        this.y++;
    }

    public String toString() {
        return a("");
    }

    public Transition a(long j) {
        this.f7429d = j;
        return this;
    }

    public Transition b(long j) {
        this.f7428c = j;
        return this;
    }

    public e.v.e c(View view, boolean z) {
        TransitionSet transitionSet = this.s;
        if (transitionSet != null) {
            return transitionSet.c(view, z);
        }
        return (z ? this.q : this.r).f14168a.get(view);
    }

    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            try {
                transition.C = new ArrayList<>();
                transition.q = new f();
                transition.r = new f();
                transition.u = null;
                transition.v = null;
                return transition;
            } catch (CloneNotSupportedException unused) {
                return transition;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public Transition a(TimeInterpolator timeInterpolator) {
        this.f7430e = timeInterpolator;
        return this;
    }

    public final void b(ArrayMap<View, e.v.e> arrayMap, ArrayMap<View, e.v.e> arrayMap2) {
        e.v.e remove;
        View view;
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            View keyAt = arrayMap.keyAt(size);
            if (!(keyAt == null || !a(keyAt) || (remove = arrayMap2.remove(keyAt)) == null || (view = remove.f14165a) == null || !a(view))) {
                this.u.add(arrayMap.removeAt(size));
                this.v.add(remove);
            }
        }
    }

    public final void a(ArrayMap<View, e.v.e> arrayMap, ArrayMap<View, e.v.e> arrayMap2, LongSparseArray<View> longSparseArray, LongSparseArray<View> longSparseArray2) {
        View view;
        int size = longSparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            View valueAt = longSparseArray.valueAt(i2);
            if (valueAt != null && a(valueAt) && (view = longSparseArray2.get(longSparseArray.keyAt(i2))) != null && a(view)) {
                e.v.e eVar = arrayMap.get(valueAt);
                e.v.e eVar2 = arrayMap2.get(view);
                if (!(eVar == null || eVar2 == null)) {
                    this.u.add(eVar);
                    this.v.add(eVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    public void c(View view) {
        if (this.z) {
            if (!this.A) {
                ArrayMap<Animator, c> j = j();
                int size = j.size();
                Object c2 = k.c(view);
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    c valueAt = j.valueAt(i2);
                    if (!(valueAt.f7438a == null || c2 == null || !c2.equals(valueAt.f7441d))) {
                        e.v.g.a.c(j.keyAt(i2));
                    }
                }
                ArrayList<d> arrayList = this.B;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.B.clone();
                    int size2 = arrayList2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((d) arrayList2.get(i3)).d(this);
                    }
                }
            }
            this.z = false;
        }
    }

    public e.v.e b(View view, boolean z) {
        TransitionSet transitionSet = this.s;
        if (transitionSet != null) {
            return transitionSet.b(view, z);
        }
        ArrayList<e.v.e> arrayList = z ? this.u : this.v;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = -1;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            e.v.e eVar = arrayList.get(i3);
            if (eVar == null) {
                return null;
            }
            if (eVar.f14165a == view) {
                i2 = i3;
                break;
            }
            i3++;
        }
        if (i2 < 0) {
            return null;
        }
        return (z ? this.v : this.u).get(i2);
    }

    public final void a(ArrayMap<View, e.v.e> arrayMap, ArrayMap<View, e.v.e> arrayMap2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            View valueAt = sparseArray.valueAt(i2);
            if (valueAt != null && a(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i2))) != null && a(view)) {
                e.v.e eVar = arrayMap.get(valueAt);
                e.v.e eVar2 = arrayMap2.get(view);
                if (!(eVar == null || eVar2 == null)) {
                    this.u.add(eVar);
                    this.v.add(eVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    public void b(View view) {
        if (!this.A) {
            synchronized (H) {
                ArrayMap<Animator, c> j = j();
                int size = j.size();
                if (view != null) {
                    Object c2 = k.c(view);
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        c valueAt = j.valueAt(i2);
                        if (!(valueAt.f7438a == null || c2 == null || !c2.equals(valueAt.f7441d))) {
                            e.v.g.a.b(j.keyAt(i2));
                        }
                    }
                }
            }
            ArrayList<d> arrayList = this.B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.B.clone();
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ((d) arrayList2.get(i3)).b(this);
                }
            }
            this.z = true;
        }
    }

    public final void a(ArrayMap<View, e.v.e> arrayMap, ArrayMap<View, e.v.e> arrayMap2, ArrayMap<String, View> arrayMap3, ArrayMap<String, View> arrayMap4) {
        View view;
        int size = arrayMap3.size();
        for (int i2 = 0; i2 < size; i2++) {
            View valueAt = arrayMap3.valueAt(i2);
            if (valueAt != null && a(valueAt) && (view = arrayMap4.get(arrayMap3.keyAt(i2))) != null && a(view)) {
                e.v.e eVar = arrayMap.get(valueAt);
                e.v.e eVar2 = arrayMap2.get(view);
                if (!(eVar == null || eVar2 == null)) {
                    this.u.add(eVar);
                    this.v.add(eVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    public Transition b(d dVar) {
        ArrayList<d> arrayList = this.B;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.B.size() == 0) {
            this.B = null;
        }
        return this;
    }

    public final void a(ArrayMap<View, e.v.e> arrayMap, ArrayMap<View, e.v.e> arrayMap2) {
        for (int i2 = 0; i2 < arrayMap.size(); i2++) {
            this.u.add(arrayMap.valueAt(i2));
            this.v.add(null);
        }
        for (int i3 = 0; i3 < arrayMap2.size(); i3++) {
            this.v.add(arrayMap2.valueAt(i3));
            this.u.add(null);
        }
    }

    public void b(e.v.e eVar) {
        String[] a2;
        if (this.D != null && !eVar.f14166b.isEmpty() && (a2 = this.D.a()) != null) {
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= a2.length) {
                    z = true;
                    break;
                } else if (!eVar.f14166b.containsKey(a2[i2])) {
                    break;
                } else {
                    i2++;
                }
            }
            if (!z) {
                this.D.a(eVar);
            }
        }
    }

    public final void a(f fVar, f fVar2) {
        ArrayMap<View, e.v.e> arrayMap = new ArrayMap<>(fVar.f14168a);
        ArrayMap<View, e.v.e> arrayMap2 = new ArrayMap<>(fVar2.f14168a);
        int i2 = 0;
        while (true) {
            int[] iArr = this.t;
            if (i2 < iArr.length) {
                int i3 = iArr[i2];
                if (i3 == 1) {
                    b(arrayMap, arrayMap2);
                } else if (i3 == 2) {
                    a(arrayMap, arrayMap2, fVar.f14171d, fVar2.f14171d);
                } else if (i3 == 3) {
                    a(arrayMap, arrayMap2, fVar.f14169b, fVar2.f14169b);
                } else if (i3 == 4) {
                    a(arrayMap, arrayMap2, fVar.f14170c, fVar2.f14170c);
                }
                i2++;
            } else {
                a(arrayMap, arrayMap2);
                return;
            }
        }
    }

    public void a(ViewGroup viewGroup, f fVar, f fVar2, ArrayList<e.v.e> arrayList, ArrayList<e.v.e> arrayList2) {
        Animator a2;
        View view;
        Animator animator;
        e.v.e eVar;
        ArrayMap<Animator, c> j = j();
        this.C.size();
        SparseArray sparseArray = new SparseArray();
        int size = arrayList.size();
        long j2 = RecyclerView.FOREVER_NS;
        int i2 = 0;
        while (i2 < size) {
            e.v.e eVar2 = arrayList.get(i2);
            e.v.e eVar3 = arrayList2.get(i2);
            if (eVar2 != null && !eVar2.f14167c.contains(this)) {
                eVar2 = null;
            }
            if (eVar3 != null && !eVar3.f14167c.contains(this)) {
                eVar3 = null;
            }
            if (!(eVar2 == null && eVar3 == null)) {
                if ((eVar2 == null || eVar3 == null || a(eVar2, eVar3)) && (a2 = a(viewGroup, eVar2, eVar3)) != null) {
                    if (eVar3 != null) {
                        view = eVar3.f14165a;
                        String[] g2 = g();
                        if (view == null || g2 == null || g2.length <= 0) {
                            size = size;
                            i2 = i2;
                            animator = a2;
                            eVar = null;
                        } else {
                            eVar = new e.v.e();
                            eVar.f14165a = view;
                            animator = a2;
                            size = size;
                            e.v.e eVar4 = fVar2.f14168a.get(view);
                            if (eVar4 != null) {
                                int i3 = 0;
                                while (i3 < g2.length) {
                                    eVar.f14166b.put(g2[i3], eVar4.f14166b.get(g2[i3]));
                                    i3++;
                                    i2 = i2;
                                    eVar4 = eVar4;
                                }
                            }
                            synchronized (H) {
                                int size2 = j.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= size2) {
                                        break;
                                    }
                                    c cVar = j.get(j.keyAt(i4));
                                    if (cVar.f7440c != null && cVar.f7438a == view && (((cVar.f7439b == null && d() == null) || (cVar.f7439b != null && cVar.f7439b.equals(d()))) && cVar.f7440c.equals(eVar))) {
                                        animator = null;
                                        break;
                                    }
                                    i4++;
                                }
                            }
                        }
                    } else {
                        size = size;
                        i2 = i2;
                        view = eVar2.f14165a;
                        animator = a2;
                        eVar = null;
                    }
                    if (animator != null) {
                        e.v.c cVar2 = this.D;
                        if (cVar2 != null) {
                            long a3 = cVar2.a(viewGroup, this, eVar2, eVar3);
                            sparseArray.put(this.C.size(), Long.valueOf(a3));
                            j2 = Math.min(a3, j2);
                        }
                        j.put(animator, new c(view, d(), this, k.c(viewGroup), eVar));
                        this.C.add(animator);
                    }
                    i2++;
                }
            }
            size = size;
            i2 = i2;
            i2++;
        }
        if (sparseArray.size() != 0) {
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                Animator animator2 = this.C.get(sparseArray.keyAt(i5));
                animator2.setStartDelay((((Long) sparseArray.valueAt(i5)).longValue() - j2) + animator2.getStartDelay());
            }
        }
    }

    public boolean a(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        if (view == null) {
            return false;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.j;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.k;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.l;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.l.get(i2).isInstance(view)) {
                    return false;
                }
            }
        }
        String b2 = k.b(view);
        ArrayList<String> arrayList6 = this.m;
        if (!(arrayList6 == null || b2 == null || !arrayList6.contains(b2))) {
            return false;
        }
        if ((this.f7431f.size() == 0 && this.f7432g.size() == 0 && (((arrayList = this.f7434i) == null || arrayList.isEmpty()) && ((arrayList2 = this.f7433h) == null || arrayList2.isEmpty()))) || this.f7431f.contains(Integer.valueOf(id)) || this.f7432g.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList7 = this.f7433h;
        if (arrayList7 != null && arrayList7.contains(b2)) {
            return true;
        }
        if (this.f7434i != null) {
            for (int i3 = 0; i3 < this.f7434i.size(); i3++) {
                if (this.f7434i.get(i3).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(Animator animator, ArrayMap<Animator, c> arrayMap) {
        if (animator != null) {
            animator.addListener(new a(arrayMap));
            a(animator);
        }
    }

    public void a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> arrayMap;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        a(z);
        if ((this.f7431f.size() > 0 || this.f7432g.size() > 0) && (((arrayList = this.f7433h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f7434i) == null || arrayList2.isEmpty()))) {
            for (int i2 = 0; i2 < this.f7431f.size(); i2++) {
                View findViewById = viewGroup.findViewById(this.f7431f.get(i2).intValue());
                if (findViewById != null) {
                    e.v.e eVar = new e.v.e();
                    eVar.f14165a = findViewById;
                    if (z) {
                        c(eVar);
                    } else {
                        a(eVar);
                    }
                    eVar.f14167c.add(this);
                    b(eVar);
                    if (z) {
                        a(this.q, findViewById, eVar);
                    } else {
                        a(this.r, findViewById, eVar);
                    }
                }
            }
            for (int i3 = 0; i3 < this.f7432g.size(); i3++) {
                View view = this.f7432g.get(i3);
                e.v.e eVar2 = new e.v.e();
                eVar2.f14165a = view;
                if (z) {
                    c(eVar2);
                } else {
                    a(eVar2);
                }
                eVar2.f14167c.add(this);
                b(eVar2);
                if (z) {
                    a(this.q, view, eVar2);
                } else {
                    a(this.r, view, eVar2);
                }
            }
        } else {
            a((View) viewGroup, z);
        }
        if (!(z || (arrayMap = this.E) == null)) {
            int size = arrayMap.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                arrayList3.add(this.q.f14171d.remove(this.E.keyAt(i4)));
            }
            for (int i5 = 0; i5 < size; i5++) {
                View view2 = (View) arrayList3.get(i5);
                if (view2 != null) {
                    this.q.f14171d.put(this.E.valueAt(i5), view2);
                }
            }
        }
    }

    public static void a(f fVar, View view, e.v.e eVar) {
        fVar.f14168a.put(view, eVar);
        int id = view.getId();
        if (id >= 0) {
            if (fVar.f14169b.indexOfKey(id) >= 0) {
                fVar.f14169b.put(id, null);
            } else {
                fVar.f14169b.put(id, view);
            }
        }
        String b2 = k.b(view);
        if (b2 != null) {
            if (fVar.f14171d.containsKey(b2)) {
                fVar.f14171d.put(b2, null);
            } else {
                fVar.f14171d.put(b2, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (fVar.f14170c.indexOfKey(itemIdAtPosition) >= 0) {
                    View view2 = fVar.f14170c.get(itemIdAtPosition);
                    if (view2 != null) {
                        k.b(view2, false);
                        fVar.f14170c.put(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                k.b(view, true);
                fVar.f14170c.put(itemIdAtPosition, view);
            }
        }
    }

    public void a(boolean z) {
        if (z) {
            this.q.f14168a.clear();
            this.q.f14169b.clear();
            this.q.f14170c.clear();
            this.q.f14171d.clear();
            this.u = null;
            return;
        }
        this.r.f14168a.clear();
        this.r.f14169b.clear();
        this.r.f14170c.clear();
        this.r.f14171d.clear();
        this.v = null;
    }

    public final void a(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.j;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.k;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.l;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            if (this.l.get(i2).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        e.v.e eVar = new e.v.e();
                        eVar.f14165a = view;
                        if (z) {
                            c(eVar);
                        } else {
                            a(eVar);
                        }
                        eVar.f14167c.add(this);
                        b(eVar);
                        if (z) {
                            a(this.q, view, eVar);
                        } else {
                            a(this.r, view, eVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.n;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.o;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.p;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i3 = 0; i3 < size2; i3++) {
                                        if (this.p.get(i3).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                                    a(viewGroup.getChildAt(i4), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void a(ViewGroup viewGroup) {
        c cVar;
        this.u = new ArrayList<>();
        this.v = new ArrayList<>();
        a(this.q, this.r);
        ArrayMap<Animator, c> j = j();
        synchronized (H) {
            int size = j.size();
            Object c2 = k.c(viewGroup);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                Animator keyAt = j.keyAt(i2);
                if (!(keyAt == null || (cVar = j.get(keyAt)) == null || cVar.f7438a == null || cVar.f7441d != c2)) {
                    e.v.e eVar = cVar.f7440c;
                    View view = cVar.f7438a;
                    e.v.e c3 = c(view, true);
                    e.v.e b2 = b(view, true);
                    if (c3 == null && b2 == null) {
                        b2 = this.r.f14168a.get(view);
                    }
                    if (!(c3 == null && b2 == null) && cVar.f7442e.a(eVar, b2)) {
                        if (!keyAt.isRunning() && !e.v.g.a.a(keyAt)) {
                            j.remove(keyAt);
                        }
                        keyAt.cancel();
                    }
                }
            }
        }
        a(viewGroup, this.q, this.r, this.u, this.v);
        h();
    }

    public boolean a(e.v.e eVar, e.v.e eVar2) {
        if (eVar == null || eVar2 == null) {
            return false;
        }
        String[] g2 = g();
        if (g2 != null) {
            for (String str : g2) {
                if (!a(eVar, eVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : eVar.f14166b.keySet()) {
            if (a(eVar, eVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    public static boolean a(e.v.e eVar, e.v.e eVar2, String str) {
        if (eVar.f14166b.containsKey(str) != eVar2.f14166b.containsKey(str)) {
            return false;
        }
        Object obj = eVar.f14166b.get(str);
        Object obj2 = eVar2.f14166b.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void a(Animator animator) {
        if (animator == null) {
            a();
            return;
        }
        if (b() >= 0) {
            animator.setDuration(b());
        }
        if (f() >= 0) {
            animator.setStartDelay(f() + animator.getStartDelay());
        }
        if (c() != null) {
            animator.setInterpolator(c());
        }
        animator.addListener(new b());
        animator.start();
    }

    public void a() {
        this.y--;
        if (this.y == 0) {
            ArrayList<d> arrayList = this.B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.B.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((d) arrayList2.get(i2)).a(this);
                }
            }
            for (int i3 = 0; i3 < this.q.f14170c.size(); i3++) {
                View valueAt = this.q.f14170c.valueAt(i3);
                if (k.d(valueAt)) {
                    k.b(valueAt, false);
                }
            }
            for (int i4 = 0; i4 < this.r.f14170c.size(); i4++) {
                View valueAt2 = this.r.f14170c.valueAt(i4);
                if (k.d(valueAt2)) {
                    k.b(valueAt2, false);
                }
            }
            this.A = true;
        }
    }

    public Transition a(d dVar) {
        if (this.B == null) {
            this.B = new ArrayList<>();
        }
        this.B.add(dVar);
        return this;
    }

    public String a(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f7429d != -1) {
            str2 = str2 + "dur(" + this.f7429d + ") ";
        }
        if (this.f7428c != -1) {
            str2 = str2 + "dly(" + this.f7428c + ") ";
        }
        if (this.f7430e != null) {
            str2 = str2 + "interp(" + this.f7430e + ") ";
        }
        if (this.f7431f.size() <= 0 && this.f7432g.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f7431f.size() > 0) {
            String str4 = str3;
            for (int i2 = 0; i2 < this.f7431f.size(); i2++) {
                if (i2 > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f7431f.get(i2);
            }
            str3 = str4;
        }
        if (this.f7432g.size() > 0) {
            for (int i3 = 0; i3 < this.f7432g.size(); i3++) {
                if (i3 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f7432g.get(i3);
            }
        }
        return str3 + ")";
    }
}
