package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.support.p001v4.util.ArrayMap;
import android.support.p001v4.util.LongSparseArray;
import android.support.p004v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import p067e.p471v.TransitionPropagation;
import p067e.p471v.TransitionValues;
import p067e.p471v.TransitionValuesMaps;
import p067e.p471v.p472g.AnimatorUtils;
import p067e.p471v.p472g.ViewUtils;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: G */
    public static final int[] f11581G = {2, 1, 3, 4};

    /* renamed from: H */
    public static final ThreadLocal<ArrayMap<Animator, C3861c>> f11582H = new ThreadLocal<>();

    /* renamed from: D */
    public TransitionPropagation f11586D;

    /* renamed from: E */
    public ArrayMap<String, String> f11587E;

    /* renamed from: u */
    public ArrayList<TransitionValues> f11608u;

    /* renamed from: v */
    public ArrayList<TransitionValues> f11609v;

    /* renamed from: b */
    public String f11589b = getClass().getName();

    /* renamed from: c */
    public long f11590c = -1;

    /* renamed from: d */
    public long f11591d = -1;

    /* renamed from: e */
    public TimeInterpolator f11592e = null;

    /* renamed from: f */
    public ArrayList<Integer> f11593f = new ArrayList<>();

    /* renamed from: g */
    public ArrayList<View> f11594g = new ArrayList<>();

    /* renamed from: h */
    public ArrayList<String> f11595h = null;

    /* renamed from: i */
    public ArrayList<Class> f11596i = null;

    /* renamed from: j */
    public ArrayList<Integer> f11597j = null;

    /* renamed from: k */
    public ArrayList<View> f11598k = null;

    /* renamed from: l */
    public ArrayList<Class> f11599l = null;

    /* renamed from: m */
    public ArrayList<String> f11600m = null;

    /* renamed from: n */
    public ArrayList<Integer> f11601n = null;

    /* renamed from: o */
    public ArrayList<View> f11602o = null;

    /* renamed from: p */
    public ArrayList<Class> f11603p = null;

    /* renamed from: q */
    public TransitionValuesMaps f11604q = new TransitionValuesMaps();

    /* renamed from: r */
    public TransitionValuesMaps f11605r = new TransitionValuesMaps();

    /* renamed from: s */
    public TransitionSet f11606s = null;

    /* renamed from: t */
    public int[] f11607t = f11581G;

    /* renamed from: w */
    public boolean f11610w = false;

    /* renamed from: x */
    public ArrayList<Animator> f11611x = new ArrayList<>();

    /* renamed from: y */
    public int f11612y = 0;

    /* renamed from: z */
    public boolean f11613z = false;

    /* renamed from: A */
    public boolean f11583A = false;

    /* renamed from: B */
    public ArrayList<AbstractC3862d> f11584B = null;

    /* renamed from: C */
    public ArrayList<Animator> f11585C = new ArrayList<>();

    /* renamed from: F */
    public PathMotion f11588F = PathMotion.f11580a;

    /* renamed from: com.transitionseverywhere.Transition$a */
    /* loaded from: classes2.dex */
    public class C3859a extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ ArrayMap f11614b;

        public C3859a(ArrayMap arrayMap) {
            this.f11614b = arrayMap;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f11614b.remove(animator);
            Transition.this.f11611x.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.f11611x.add(animator);
        }
    }

    /* renamed from: com.transitionseverywhere.Transition$b */
    /* loaded from: classes2.dex */
    public class C3860b extends AnimatorListenerAdapter {
        public C3860b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.m11160a();
            animator.removeListener(this);
        }
    }

    /* renamed from: com.transitionseverywhere.Transition$c */
    /* loaded from: classes2.dex */
    public static class C3861c {

        /* renamed from: a */
        public View f11617a;

        /* renamed from: b */
        public String f11618b;

        /* renamed from: c */
        public TransitionValues f11619c;

        /* renamed from: d */
        public Object f11620d;

        /* renamed from: e */
        public Transition f11621e;

        public C3861c(View view, String str, Transition transition, Object obj, TransitionValues eVar) {
            this.f11617a = view;
            this.f11618b = str;
            this.f11619c = eVar;
            this.f11620d = obj;
            this.f11621e = transition;
        }
    }

    /* renamed from: com.transitionseverywhere.Transition$d */
    /* loaded from: classes2.dex */
    public interface AbstractC3862d {
        /* renamed from: a */
        void mo916a(Transition transition);

        /* renamed from: b */
        void mo11105b(Transition transition);

        /* renamed from: c */
        void mo11104c(Transition transition);

        /* renamed from: d */
        void mo11103d(Transition transition);
    }

    /* renamed from: com.transitionseverywhere.Transition$e */
    /* loaded from: classes2.dex */
    public static class C3863e implements AbstractC3862d {
        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: b */
        public void mo11105b(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: c */
        public void mo11104c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: d */
        public void mo11103d(Transition transition) {
        }
    }

    /* renamed from: j */
    public static ArrayMap<Animator, C3861c> m11135j() {
        ArrayMap<Animator, C3861c> arrayMap = f11582H.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        ArrayMap<Animator, C3861c> arrayMap2 = new ArrayMap<>();
        f11582H.set(arrayMap2);
        return arrayMap2;
    }

    /* renamed from: a */
    public Animator mo11116a(ViewGroup viewGroup, TransitionValues eVar, TransitionValues eVar2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo11115a(TransitionValues eVar);

    /* renamed from: b */
    public long m11144b() {
        return this.f11591d;
    }

    /* renamed from: c */
    public TimeInterpolator m11141c() {
        return this.f11592e;
    }

    /* renamed from: c */
    public abstract void mo11109c(TransitionValues eVar);

    /* renamed from: d */
    public String m11139d() {
        return this.f11589b;
    }

    /* renamed from: e */
    public PathMotion m11138e() {
        return this.f11588F;
    }

    /* renamed from: f */
    public long m11137f() {
        return this.f11590c;
    }

    /* renamed from: g */
    public String[] mo11108g() {
        return null;
    }

    /* renamed from: h */
    public void mo11121h() {
        m11136i();
        ArrayMap<Animator, C3861c> j = m11135j();
        Iterator<Animator> it = this.f11585C.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (j.containsKey(next)) {
                m11136i();
                m11158a(next, j);
            }
        }
        this.f11585C.clear();
        m11160a();
    }

    /* renamed from: i */
    public void m11136i() {
        if (this.f11612y == 0) {
            ArrayList<AbstractC3862d> arrayList = this.f11584B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f11584B.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC3862d) arrayList2.get(i)).mo11104c(this);
                }
            }
            this.f11583A = false;
        }
        this.f11612y++;
    }

    public String toString() {
        return mo11129a("");
    }

    /* renamed from: a */
    public Transition mo11133a(long j) {
        this.f11591d = j;
        return this;
    }

    /* renamed from: b */
    public Transition mo11128b(long j) {
        this.f11590c = j;
        return this;
    }

    /* renamed from: c */
    public TransitionValues m11140c(View view, boolean z) {
        TransitionSet transitionSet = this.f11606s;
        if (transitionSet != null) {
            return transitionSet.m11140c(view, z);
        }
        return (z ? this.f11604q : this.f11605r).f20431a.get(view);
    }

    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            try {
                transition.f11585C = new ArrayList<>();
                transition.f11604q = new TransitionValuesMaps();
                transition.f11605r = new TransitionValuesMaps();
                transition.f11608u = null;
                transition.f11609v = null;
                return transition;
            } catch (CloneNotSupportedException unused) {
                return transition;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public Transition mo11132a(TimeInterpolator timeInterpolator) {
        this.f11592e = timeInterpolator;
        return this;
    }

    /* renamed from: b */
    public final void m11143b(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2) {
        TransitionValues remove;
        View view;
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            View keyAt = arrayMap.keyAt(size);
            if (!(keyAt == null || !m11153a(keyAt) || (remove = arrayMap2.remove(keyAt)) == null || (view = remove.f20428a) == null || !m11153a(view))) {
                this.f11608u.add(arrayMap.removeAt(size));
                this.f11609v.add(remove);
            }
        }
    }

    /* renamed from: a */
    public final void m11155a(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, LongSparseArray<View> longSparseArray, LongSparseArray<View> longSparseArray2) {
        View view;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = longSparseArray.valueAt(i);
            if (valueAt != null && m11153a(valueAt) && (view = longSparseArray2.get(longSparseArray.keyAt(i))) != null && m11153a(view)) {
                TransitionValues eVar = arrayMap.get(valueAt);
                TransitionValues eVar2 = arrayMap2.get(view);
                if (!(eVar == null || eVar2 == null)) {
                    this.f11608u.add(eVar);
                    this.f11609v.add(eVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: c */
    public void mo11123c(View view) {
        if (this.f11613z) {
            if (!this.f11583A) {
                ArrayMap<Animator, C3861c> j = m11135j();
                int size = j.size();
                Object c = ViewUtils.m854c(view);
                for (int i = size - 1; i >= 0; i--) {
                    C3861c valueAt = j.valueAt(i);
                    if (!(valueAt.f11617a == null || c == null || !c.equals(valueAt.f11620d))) {
                        AnimatorUtils.m902c(j.keyAt(i));
                    }
                }
                ArrayList<AbstractC3862d> arrayList = this.f11584B;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f11584B.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC3862d) arrayList2.get(i2)).mo11103d(this);
                    }
                }
            }
            this.f11613z = false;
        }
    }

    /* renamed from: b */
    public TransitionValues m11142b(View view, boolean z) {
        TransitionSet transitionSet = this.f11606s;
        if (transitionSet != null) {
            return transitionSet.m11142b(view, z);
        }
        ArrayList<TransitionValues> arrayList = z ? this.f11608u : this.f11609v;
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
            TransitionValues eVar = arrayList.get(i2);
            if (eVar == null) {
                return null;
            }
            if (eVar.f20428a == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f11609v : this.f11608u).get(i);
    }

    /* renamed from: a */
    public final void m11154a(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m11153a(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m11153a(view)) {
                TransitionValues eVar = arrayMap.get(valueAt);
                TransitionValues eVar2 = arrayMap2.get(view);
                if (!(eVar == null || eVar2 == null)) {
                    this.f11608u.add(eVar);
                    this.f11609v.add(eVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    public void mo11127b(View view) {
        if (!this.f11583A) {
            synchronized (f11582H) {
                ArrayMap<Animator, C3861c> j = m11135j();
                int size = j.size();
                if (view != null) {
                    Object c = ViewUtils.m854c(view);
                    for (int i = size - 1; i >= 0; i--) {
                        C3861c valueAt = j.valueAt(i);
                        if (!(valueAt.f11617a == null || c == null || !c.equals(valueAt.f11620d))) {
                            AnimatorUtils.m903b(j.keyAt(i));
                        }
                    }
                }
            }
            ArrayList<AbstractC3862d> arrayList = this.f11584B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f11584B.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC3862d) arrayList2.get(i2)).mo11105b(this);
                }
            }
            this.f11613z = true;
        }
    }

    /* renamed from: a */
    public final void m11156a(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, ArrayMap<String, View> arrayMap3, ArrayMap<String, View> arrayMap4) {
        View view;
        int size = arrayMap3.size();
        for (int i = 0; i < size; i++) {
            View valueAt = arrayMap3.valueAt(i);
            if (valueAt != null && m11153a(valueAt) && (view = arrayMap4.get(arrayMap3.keyAt(i))) != null && m11153a(view)) {
                TransitionValues eVar = arrayMap.get(valueAt);
                TransitionValues eVar2 = arrayMap2.get(view);
                if (!(eVar == null || eVar2 == null)) {
                    this.f11608u.add(eVar);
                    this.f11609v.add(eVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    public Transition mo11126b(AbstractC3862d dVar) {
        ArrayList<AbstractC3862d> arrayList = this.f11584B;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.f11584B.size() == 0) {
            this.f11584B = null;
        }
        return this;
    }

    /* renamed from: a */
    public final void m11157a(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2) {
        for (int i = 0; i < arrayMap.size(); i++) {
            this.f11608u.add(arrayMap.valueAt(i));
            this.f11609v.add(null);
        }
        for (int i2 = 0; i2 < arrayMap2.size(); i2++) {
            this.f11609v.add(arrayMap2.valueAt(i2));
            this.f11608u.add(null);
        }
    }

    /* renamed from: b */
    public void mo11124b(TransitionValues eVar) {
        String[] a;
        if (this.f11586D != null && !eVar.f20429b.isEmpty() && (a = this.f11586D.m915a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!eVar.f20429b.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f11586D.m913a(eVar);
            }
        }
    }

    /* renamed from: a */
    public final void m11146a(TransitionValuesMaps fVar, TransitionValuesMaps fVar2) {
        ArrayMap<View, TransitionValues> arrayMap = new ArrayMap<>(fVar.f20431a);
        ArrayMap<View, TransitionValues> arrayMap2 = new ArrayMap<>(fVar2.f20431a);
        int i = 0;
        while (true) {
            int[] iArr = this.f11607t;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 == 1) {
                    m11143b(arrayMap, arrayMap2);
                } else if (i2 == 2) {
                    m11156a(arrayMap, arrayMap2, fVar.f20434d, fVar2.f20434d);
                } else if (i2 == 3) {
                    m11154a(arrayMap, arrayMap2, fVar.f20432b, fVar2.f20432b);
                } else if (i2 == 4) {
                    m11155a(arrayMap, arrayMap2, fVar.f20433c, fVar2.f20433c);
                }
                i++;
            } else {
                m11157a(arrayMap, arrayMap2);
                return;
            }
        }
    }

    /* renamed from: a */
    public void mo11131a(ViewGroup viewGroup, TransitionValuesMaps fVar, TransitionValuesMaps fVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        Animator a;
        View view;
        Animator animator;
        TransitionValues eVar;
        ArrayMap<Animator, C3861c> j = m11135j();
        this.f11585C.size();
        SparseArray sparseArray = new SparseArray();
        int size = arrayList.size();
        long j2 = RecyclerView.FOREVER_NS;
        int i = 0;
        while (i < size) {
            TransitionValues eVar2 = arrayList.get(i);
            TransitionValues eVar3 = arrayList2.get(i);
            if (eVar2 != null && !eVar2.f20430c.contains(this)) {
                eVar2 = null;
            }
            if (eVar3 != null && !eVar3.f20430c.contains(this)) {
                eVar3 = null;
            }
            if (!(eVar2 == null && eVar3 == null)) {
                if ((eVar2 == null || eVar3 == null || mo11113a(eVar2, eVar3)) && (a = mo11116a(viewGroup, eVar2, eVar3)) != null) {
                    if (eVar3 != null) {
                        view = eVar3.f20428a;
                        String[] g = mo11108g();
                        if (view == null || g == null || g.length <= 0) {
                            size = size;
                            i = i;
                            animator = a;
                            eVar = null;
                        } else {
                            eVar = new TransitionValues();
                            eVar.f20428a = view;
                            animator = a;
                            size = size;
                            TransitionValues eVar4 = fVar2.f20431a.get(view);
                            if (eVar4 != null) {
                                int i2 = 0;
                                while (i2 < g.length) {
                                    eVar.f20429b.put(g[i2], eVar4.f20429b.get(g[i2]));
                                    i2++;
                                    i = i;
                                    eVar4 = eVar4;
                                }
                            }
                            synchronized (f11582H) {
                                int size2 = j.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= size2) {
                                        break;
                                    }
                                    C3861c cVar = j.get(j.keyAt(i3));
                                    if (cVar.f11619c != null && cVar.f11617a == view && (((cVar.f11618b == null && m11139d() == null) || (cVar.f11618b != null && cVar.f11618b.equals(m11139d()))) && cVar.f11619c.equals(eVar))) {
                                        animator = null;
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                    } else {
                        size = size;
                        i = i;
                        view = eVar2.f20428a;
                        animator = a;
                        eVar = null;
                    }
                    if (animator != null) {
                        TransitionPropagation cVar2 = this.f11586D;
                        if (cVar2 != null) {
                            long a2 = cVar2.m914a(viewGroup, this, eVar2, eVar3);
                            sparseArray.put(this.f11585C.size(), Long.valueOf(a2));
                            j2 = Math.min(a2, j2);
                        }
                        j.put(animator, new C3861c(view, m11139d(), this, ViewUtils.m854c(viewGroup), eVar));
                        this.f11585C.add(animator);
                    }
                    i++;
                }
            }
            size = size;
            i = i;
            i++;
        }
        if (sparseArray.size() != 0) {
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                Animator animator2 = this.f11585C.get(sparseArray.keyAt(i4));
                animator2.setStartDelay((((Long) sparseArray.valueAt(i4)).longValue() - j2) + animator2.getStartDelay());
            }
        }
    }

    /* renamed from: a */
    public boolean m11153a(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        if (view == null) {
            return false;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f11597j;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f11598k;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.f11599l;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f11599l.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        String b = ViewUtils.m857b(view);
        ArrayList<String> arrayList6 = this.f11600m;
        if (!(arrayList6 == null || b == null || !arrayList6.contains(b))) {
            return false;
        }
        if ((this.f11593f.size() == 0 && this.f11594g.size() == 0 && (((arrayList = this.f11596i) == null || arrayList.isEmpty()) && ((arrayList2 = this.f11595h) == null || arrayList2.isEmpty()))) || this.f11593f.contains(Integer.valueOf(id)) || this.f11594g.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList7 = this.f11595h;
        if (arrayList7 != null && arrayList7.contains(b)) {
            return true;
        }
        if (this.f11596i != null) {
            for (int i2 = 0; i2 < this.f11596i.size(); i2++) {
                if (this.f11596i.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m11158a(Animator animator, ArrayMap<Animator, C3861c> arrayMap) {
        if (animator != null) {
            animator.addListener(new C3859a(arrayMap));
            m11159a(animator);
        }
    }

    /* renamed from: a */
    public void m11150a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> arrayMap;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        m11145a(z);
        if ((this.f11593f.size() > 0 || this.f11594g.size() > 0) && (((arrayList = this.f11595h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f11596i) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f11593f.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f11593f.get(i).intValue());
                if (findViewById != null) {
                    TransitionValues eVar = new TransitionValues();
                    eVar.f20428a = findViewById;
                    if (z) {
                        mo11109c(eVar);
                    } else {
                        mo11115a(eVar);
                    }
                    eVar.f20430c.add(this);
                    mo11124b(eVar);
                    if (z) {
                        m11147a(this.f11604q, findViewById, eVar);
                    } else {
                        m11147a(this.f11605r, findViewById, eVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f11594g.size(); i2++) {
                View view = this.f11594g.get(i2);
                TransitionValues eVar2 = new TransitionValues();
                eVar2.f20428a = view;
                if (z) {
                    mo11109c(eVar2);
                } else {
                    mo11115a(eVar2);
                }
                eVar2.f20430c.add(this);
                mo11124b(eVar2);
                if (z) {
                    m11147a(this.f11604q, view, eVar2);
                } else {
                    m11147a(this.f11605r, view, eVar2);
                }
            }
        } else {
            m11152a((View) viewGroup, z);
        }
        if (!(z || (arrayMap = this.f11587E) == null)) {
            int size = arrayMap.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f11604q.f20434d.remove(this.f11587E.keyAt(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f11604q.f20434d.put(this.f11587E.valueAt(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m11147a(TransitionValuesMaps fVar, View view, TransitionValues eVar) {
        fVar.f20431a.put(view, eVar);
        int id = view.getId();
        if (id >= 0) {
            if (fVar.f20432b.indexOfKey(id) >= 0) {
                fVar.f20432b.put(id, null);
            } else {
                fVar.f20432b.put(id, view);
            }
        }
        String b = ViewUtils.m857b(view);
        if (b != null) {
            if (fVar.f20434d.containsKey(b)) {
                fVar.f20434d.put(b, null);
            } else {
                fVar.f20434d.put(b, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (fVar.f20433c.indexOfKey(itemIdAtPosition) >= 0) {
                    View view2 = fVar.f20433c.get(itemIdAtPosition);
                    if (view2 != null) {
                        ViewUtils.m855b(view2, false);
                        fVar.f20433c.put(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewUtils.m855b(view, true);
                fVar.f20433c.put(itemIdAtPosition, view);
            }
        }
    }

    /* renamed from: a */
    public void m11145a(boolean z) {
        if (z) {
            this.f11604q.f20431a.clear();
            this.f11604q.f20432b.clear();
            this.f11604q.f20433c.clear();
            this.f11604q.f20434d.clear();
            this.f11608u = null;
            return;
        }
        this.f11605r.f20431a.clear();
        this.f11605r.f20432b.clear();
        this.f11605r.f20433c.clear();
        this.f11605r.f20434d.clear();
        this.f11609v = null;
    }

    /* renamed from: a */
    public final void m11152a(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f11597j;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f11598k;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.f11599l;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f11599l.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        TransitionValues eVar = new TransitionValues();
                        eVar.f20428a = view;
                        if (z) {
                            mo11109c(eVar);
                        } else {
                            mo11115a(eVar);
                        }
                        eVar.f20430c.add(this);
                        mo11124b(eVar);
                        if (z) {
                            m11147a(this.f11604q, view, eVar);
                        } else {
                            m11147a(this.f11605r, view, eVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f11601n;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f11602o;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.f11603p;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f11603p.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m11152a(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m11151a(ViewGroup viewGroup) {
        C3861c cVar;
        this.f11608u = new ArrayList<>();
        this.f11609v = new ArrayList<>();
        m11146a(this.f11604q, this.f11605r);
        ArrayMap<Animator, C3861c> j = m11135j();
        synchronized (f11582H) {
            int size = j.size();
            Object c = ViewUtils.m854c(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                Animator keyAt = j.keyAt(i);
                if (!(keyAt == null || (cVar = j.get(keyAt)) == null || cVar.f11617a == null || cVar.f11620d != c)) {
                    TransitionValues eVar = cVar.f11619c;
                    View view = cVar.f11617a;
                    TransitionValues c2 = m11140c(view, true);
                    TransitionValues b = m11142b(view, true);
                    if (c2 == null && b == null) {
                        b = this.f11605r.f20431a.get(view);
                    }
                    if (!(c2 == null && b == null) && cVar.f11621e.mo11113a(eVar, b)) {
                        if (!keyAt.isRunning() && !AnimatorUtils.m909a(keyAt)) {
                            j.remove(keyAt);
                        }
                        keyAt.cancel();
                    }
                }
            }
        }
        mo11131a(viewGroup, this.f11604q, this.f11605r, this.f11608u, this.f11609v);
        mo11121h();
    }

    /* renamed from: a */
    public boolean mo11113a(TransitionValues eVar, TransitionValues eVar2) {
        if (eVar == null || eVar2 == null) {
            return false;
        }
        String[] g = mo11108g();
        if (g != null) {
            for (String str : g) {
                if (!m11148a(eVar, eVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : eVar.f20429b.keySet()) {
            if (m11148a(eVar, eVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: a */
    public static boolean m11148a(TransitionValues eVar, TransitionValues eVar2, String str) {
        if (eVar.f20429b.containsKey(str) != eVar2.f20429b.containsKey(str)) {
            return false;
        }
        Object obj = eVar.f20429b.get(str);
        Object obj2 = eVar2.f20429b.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: a */
    public void m11159a(Animator animator) {
        if (animator == null) {
            m11160a();
            return;
        }
        if (m11144b() >= 0) {
            animator.setDuration(m11144b());
        }
        if (m11137f() >= 0) {
            animator.setStartDelay(m11137f() + animator.getStartDelay());
        }
        if (m11141c() != null) {
            animator.setInterpolator(m11141c());
        }
        animator.addListener(new C3860b());
        animator.start();
    }

    /* renamed from: a */
    public void m11160a() {
        this.f11612y--;
        if (this.f11612y == 0) {
            ArrayList<AbstractC3862d> arrayList = this.f11584B;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f11584B.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC3862d) arrayList2.get(i)).mo916a(this);
                }
            }
            for (int i2 = 0; i2 < this.f11604q.f20433c.size(); i2++) {
                View valueAt = this.f11604q.f20433c.valueAt(i2);
                if (ViewUtils.m853d(valueAt)) {
                    ViewUtils.m855b(valueAt, false);
                }
            }
            for (int i3 = 0; i3 < this.f11605r.f20433c.size(); i3++) {
                View valueAt2 = this.f11605r.f20433c.valueAt(i3);
                if (ViewUtils.m853d(valueAt2)) {
                    ViewUtils.m855b(valueAt2, false);
                }
            }
            this.f11583A = true;
        }
    }

    /* renamed from: a */
    public Transition mo11130a(AbstractC3862d dVar) {
        if (this.f11584B == null) {
            this.f11584B = new ArrayList<>();
        }
        this.f11584B.add(dVar);
        return this;
    }

    /* renamed from: a */
    public String mo11129a(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f11591d != -1) {
            str2 = str2 + "dur(" + this.f11591d + ") ";
        }
        if (this.f11590c != -1) {
            str2 = str2 + "dly(" + this.f11590c + ") ";
        }
        if (this.f11592e != null) {
            str2 = str2 + "interp(" + this.f11592e + ") ";
        }
        if (this.f11593f.size() <= 0 && this.f11594g.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f11593f.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f11593f.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f11593f.get(i);
            }
            str3 = str4;
        }
        if (this.f11594g.size() > 0) {
            for (int i2 = 0; i2 < this.f11594g.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f11594g.get(i2);
            }
        }
        return str3 + ")";
    }
}
