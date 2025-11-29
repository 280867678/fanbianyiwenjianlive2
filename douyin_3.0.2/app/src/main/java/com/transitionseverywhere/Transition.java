package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.p013b.ArrayMap;
import androidx.p013b.LongSparseArray;
import com.transitionseverywhere.utils.C5817a;
import com.transitionseverywhere.utils.C5840n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: M */
    private static final String f30893M = "viewName";

    /* renamed from: N */
    private static final String f30894N = "id";

    /* renamed from: O */
    private static final String f30895O = "itemId";

    /* renamed from: P */
    private static final int[] f30896P = {2, 1, 3, 4};

    /* renamed from: T */
    private static final ThreadLocal<ArrayMap<Animator, C5776a>> f30897T = new ThreadLocal<>();

    /* renamed from: a */
    private static final String f30898a = "Transition";

    /* renamed from: b */
    private static final int f30899b = 1;

    /* renamed from: c */
    private static final int f30900c = 4;

    /* renamed from: d */
    private static final String f30901d = "instance";

    /* renamed from: e */
    private static final String f30902e = "name";

    /* renamed from: f */
    protected static final boolean f30903f = false;

    /* renamed from: g */
    public static final int f30904g = 1;

    /* renamed from: h */
    public static final int f30905h = 2;

    /* renamed from: i */
    public static final int f30906i = 3;

    /* renamed from: j */
    public static final int f30907j = 4;

    /* renamed from: A */
    ArrayList<C5811n> f30908A;

    /* renamed from: B */
    ArrayList<C5811n> f30909B;

    /* renamed from: I */
    AbstractC5809l f30916I;

    /* renamed from: J */
    AbstractC5778c f30917J;

    /* renamed from: K */
    ArrayMap<String, String> f30918K;

    /* renamed from: Q */
    private String f30920Q = getClass().getName();

    /* renamed from: k */
    long f30925k = -1;

    /* renamed from: l */
    long f30926l = -1;

    /* renamed from: m */
    TimeInterpolator f30927m = null;

    /* renamed from: n */
    ArrayList<Integer> f30928n = new ArrayList<>();

    /* renamed from: o */
    ArrayList<View> f30929o = new ArrayList<>();

    /* renamed from: p */
    ArrayList<String> f30930p = null;

    /* renamed from: q */
    ArrayList<Class> f30931q = null;

    /* renamed from: r */
    ArrayList<Integer> f30932r = null;

    /* renamed from: s */
    ArrayList<View> f30933s = null;

    /* renamed from: t */
    ArrayList<Class> f30934t = null;

    /* renamed from: u */
    ArrayList<String> f30935u = null;

    /* renamed from: v */
    ArrayList<Integer> f30936v = null;

    /* renamed from: w */
    ArrayList<View> f30937w = null;

    /* renamed from: x */
    ArrayList<Class> f30938x = null;

    /* renamed from: R */
    private C5812o f30921R = new C5812o();

    /* renamed from: S */
    private C5812o f30922S = new C5812o();

    /* renamed from: y */
    TransitionSet f30939y = null;

    /* renamed from: z */
    int[] f30940z = f30896P;

    /* renamed from: C */
    ViewGroup f30910C = null;

    /* renamed from: D */
    boolean f30911D = false;

    /* renamed from: U */
    private ArrayList<Animator> f30923U = new ArrayList<>();

    /* renamed from: E */
    int f30912E = 0;

    /* renamed from: F */
    boolean f30913F = false;

    /* renamed from: V */
    private boolean f30924V = false;

    /* renamed from: G */
    ArrayList<AbstractC5779d> f30914G = null;

    /* renamed from: H */
    ArrayList<Animator> f30915H = new ArrayList<>();

    /* renamed from: L */
    PathMotion f30919L = PathMotion.f30875a;

    /* renamed from: com.transitionseverywhere.Transition$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5778c {
        /* renamed from: a */
        public abstract Rect m4746a(Transition transition);
    }

    /* renamed from: com.transitionseverywhere.Transition$d */
    /* loaded from: classes2.dex */
    public interface AbstractC5779d {
        /* renamed from: a */
        void mo4584a(Transition transition);

        /* renamed from: b */
        void mo4583b(Transition transition);

        /* renamed from: c */
        void mo4582c(Transition transition);

        /* renamed from: d */
        void mo4581d(Transition transition);

        /* renamed from: e */
        void mo4580e(Transition transition);
    }

    /* renamed from: com.transitionseverywhere.Transition$e */
    /* loaded from: classes2.dex */
    public static class C5780e implements AbstractC5779d {
        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: a */
        public void mo4584a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: b */
        public void mo4583b(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: c */
        public void mo4582c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: d */
        public void mo4581d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: e */
        public void mo4580e(Transition transition) {
        }
    }

    /* renamed from: a */
    private static boolean m4793a(int i) {
        return i >= 1 && i <= 4;
    }

    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo4638a(C5811n nVar);

    /* renamed from: a */
    public String[] mo4678a() {
        return null;
    }

    /* renamed from: b */
    public abstract void mo4637b(C5811n nVar);

    /* renamed from: c */
    public void mo4682c(int i, boolean z) {
    }

    public Transition() {
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.Transition);
        long j = obtainStyledAttributes.getInt(C5761R.styleable.Transition_duration, -1);
        if (j >= 0) {
            mo4743a(j);
        } else {
            long j2 = obtainStyledAttributes.getInt(C5761R.styleable.Transition_android_duration, -1);
            if (j2 >= 0) {
                mo4743a(j2);
            }
        }
        long j3 = obtainStyledAttributes.getInt(C5761R.styleable.Transition_startDelay, -1);
        if (j3 > 0) {
            mo4728b(j3);
        }
        int resourceId = obtainStyledAttributes.getResourceId(C5761R.styleable.Transition_interpolator, 0);
        if (resourceId > 0) {
            mo4742a(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            int resourceId2 = obtainStyledAttributes.getResourceId(C5761R.styleable.Transition_android_interpolator, 0);
            if (resourceId2 > 0) {
                mo4742a(AnimationUtils.loadInterpolator(context, resourceId2));
            }
        }
        String string = obtainStyledAttributes.getString(C5761R.styleable.Transition_matchOrder);
        if (string != null) {
            m4778a(m4767d(string));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static int[] m4767d(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if (f30901d.equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f30893M.equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f30895O.equalsIgnoreCase(trim)) {
                iArr[i] = 4;
            } else if (trim.isEmpty()) {
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                i--;
                iArr = iArr2;
            } else {
                throw new InflateException("Unknown match type in matchOrder: '" + trim + "'");
            }
            i++;
        }
        return iArr;
    }

    /* renamed from: a */
    public Transition mo4743a(long j) {
        this.f30926l = j;
        return this;
    }

    /* renamed from: e */
    public long m4766e() {
        return this.f30926l;
    }

    /* renamed from: b */
    public Transition mo4728b(long j) {
        this.f30925k = j;
        return this;
    }

    /* renamed from: f */
    public long m4764f() {
        return this.f30925k;
    }

    /* renamed from: a */
    public Transition mo4742a(TimeInterpolator timeInterpolator) {
        this.f30927m = timeInterpolator;
        return this;
    }

    /* renamed from: g */
    public TimeInterpolator m4763g() {
        return this.f30927m;
    }

    /* renamed from: a */
    public Transition m4778a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f30940z = f30896P;
        } else {
            for (int i = 0; i < iArr.length; i++) {
                if (!m4793a(iArr[i])) {
                    throw new IllegalArgumentException("matches contains invalid value");
                } else if (m4777a(iArr, i)) {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
            this.f30940z = (int[]) iArr.clone();
        }
        return this;
    }

    /* renamed from: a */
    private static boolean m4777a(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m4787a(ArrayMap<View, C5811n> aVar, ArrayMap<View, C5811n> aVar2) {
        C5811n remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View b = aVar.m37279b(size);
            if (!(b == null || !m4774b(b) || (remove = aVar2.remove(b)) == null || remove.f31093a == null || !m4774b(remove.f31093a))) {
                this.f30908A.add(aVar.mo24221d(size));
                this.f30909B.add(remove);
            }
        }
    }

    /* renamed from: a */
    private void m4784a(ArrayMap<View, C5811n> aVar, ArrayMap<View, C5811n> aVar2, LongSparseArray<View> fVar, LongSparseArray<View> fVar2) {
        View a;
        int b = fVar.m37337b();
        for (int i = 0; i < b; i++) {
            View c = fVar.m37331c(i);
            if (c != null && m4774b(c) && (a = fVar2.m37342a(fVar.m37336b(i))) != null && m4774b(a)) {
                C5811n nVar = aVar.get(c);
                C5811n nVar2 = aVar2.get(a);
                if (!(nVar == null || nVar2 == null)) {
                    this.f30908A.add(nVar);
                    this.f30909B.add(nVar2);
                    aVar.remove(c);
                    aVar2.remove(a);
                }
            }
        }
    }

    /* renamed from: a */
    private void m4786a(ArrayMap<View, C5811n> aVar, ArrayMap<View, C5811n> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m4774b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m4774b(view)) {
                C5811n nVar = aVar.get(valueAt);
                C5811n nVar2 = aVar2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.f30908A.add(nVar);
                    this.f30909B.add(nVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m4785a(ArrayMap<View, C5811n> aVar, ArrayMap<View, C5811n> aVar2, ArrayMap<String, View> aVar3, ArrayMap<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View c = aVar3.m37277c(i);
            if (c != null && m4774b(c) && (view = aVar4.get(aVar3.m37279b(i))) != null && m4774b(view)) {
                C5811n nVar = aVar.get(c);
                C5811n nVar2 = aVar2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.f30908A.add(nVar);
                    this.f30909B.add(nVar2);
                    aVar.remove(c);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    private void m4772b(ArrayMap<View, C5811n> aVar, ArrayMap<View, C5811n> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            this.f30908A.add(aVar.m37277c(i));
            this.f30909B.add(null);
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            this.f30909B.add(aVar2.m37277c(i2));
            this.f30908A.add(null);
        }
    }

    /* renamed from: a */
    private void m4780a(C5812o oVar, C5812o oVar2) {
        ArrayMap<View, C5811n> aVar = new ArrayMap<>(oVar.f31096a);
        ArrayMap<View, C5811n> aVar2 = new ArrayMap<>(oVar2.f31096a);
        int i = 0;
        while (true) {
            int[] iArr = this.f30940z;
            if (i < iArr.length) {
                switch (iArr[i]) {
                    case 1:
                        m4787a(aVar, aVar2);
                        break;
                    case 2:
                        m4785a(aVar, aVar2, oVar.f31099d, oVar2.f31099d);
                        break;
                    case 3:
                        m4786a(aVar, aVar2, oVar.f31097b, oVar2.f31097b);
                        break;
                    case 4:
                        m4784a(aVar, aVar2, oVar.f31098c, oVar2.f31098c);
                        break;
                }
                i++;
            } else {
                m4772b(aVar, aVar2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4739a(ViewGroup viewGroup, C5812o oVar, C5812o oVar2, ArrayList<C5811n> arrayList, ArrayList<C5811n> arrayList2) {
        int i;
        View view;
        Animator animator;
        C5811n nVar;
        ArrayMap<Animator, C5776a> b = m4776b();
        this.f30915H.size();
        SparseArray sparseArray = new SparseArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            C5811n nVar2 = arrayList.get(i2);
            C5811n nVar3 = arrayList2.get(i2);
            if (nVar2 != null && !nVar2.f31095c.contains(this)) {
                nVar2 = null;
            }
            if (nVar3 != null && !nVar3.f31095c.contains(this)) {
                nVar3 = null;
            }
            if (nVar2 == null && nVar3 == null) {
                size = size;
                i = i2;
            } else if (nVar2 == null || nVar3 == null || mo4687a(nVar2, nVar3)) {
                Animator a = mo4639a(viewGroup, nVar2, nVar3);
                if (a != null) {
                    if (nVar3 != null) {
                        view = nVar3.f31093a;
                        String[] a2 = mo4678a();
                        if (view == null || a2 == null || a2.length <= 0) {
                            size = size;
                            i = i2;
                            animator = a;
                            nVar = null;
                        } else {
                            nVar = new C5811n();
                            nVar.f31093a = view;
                            animator = a;
                            size = size;
                            C5811n nVar4 = oVar2.f31096a.get(view);
                            if (nVar4 != null) {
                                int i3 = 0;
                                while (i3 < a2.length) {
                                    nVar.f31094b.put(a2[i3], nVar4.f31094b.get(a2[i3]));
                                    i3++;
                                    i2 = i2;
                                    nVar4 = nVar4;
                                }
                                i = i2;
                            } else {
                                i = i2;
                            }
                            synchronized (f30897T) {
                                int size2 = b.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= size2) {
                                        break;
                                    }
                                    C5776a aVar = b.get(b.m37279b(i4));
                                    if (aVar.f30946c != null && aVar.f30944a == view && (((aVar.f30945b == null && m4749x() == null) || (aVar.f30945b != null && aVar.f30945b.equals(m4749x()))) && aVar.f30946c.equals(nVar))) {
                                        animator = null;
                                        break;
                                    }
                                    i4++;
                                }
                            }
                        }
                    } else {
                        size = size;
                        i = i2;
                        view = nVar2.f31093a;
                        animator = a;
                        nVar = null;
                    }
                    if (animator != null) {
                        AbstractC5809l lVar = this.f30916I;
                        if (lVar != null) {
                            long a3 = lVar.mo4592a(viewGroup, this, nVar2, nVar3);
                            sparseArray.put(this.f30915H.size(), Long.valueOf(a3));
                            j = Math.min(a3, j);
                        } else {
                            j = j;
                        }
                        b.put(animator, new C5776a(view, m4749x(), this, C5840n.m4479f(viewGroup), nVar));
                        this.f30915H.add(animator);
                    }
                } else {
                    size = size;
                    i = i2;
                }
            } else {
                size = size;
                i = i2;
            }
            i2 = i + 1;
        }
        if (sparseArray.size() != 0) {
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                Animator animator2 = this.f30915H.get(sparseArray.keyAt(i5));
                animator2.setStartDelay((((Long) sparseArray.valueAt(i5)).longValue() - j) + animator2.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m4774b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        if (view == null) {
            return false;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f30932r;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f30933s;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.f30934t;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f30934t.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        String c = C5840n.m4483c(view);
        ArrayList<String> arrayList6 = this.f30935u;
        if (!(arrayList6 == null || c == null || !arrayList6.contains(c))) {
            return false;
        }
        if ((this.f30928n.size() == 0 && this.f30929o.size() == 0 && (((arrayList = this.f30931q) == null || arrayList.isEmpty()) && ((arrayList2 = this.f30930p) == null || arrayList2.isEmpty()))) || this.f30928n.contains(Integer.valueOf(id)) || this.f30929o.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList7 = this.f30930p;
        if (arrayList7 != null && arrayList7.contains(c)) {
            return true;
        }
        if (this.f30931q != null) {
            for (int i2 = 0; i2 < this.f30931q.size(); i2++) {
                if (this.f30931q.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static ArrayMap<Animator, C5776a> m4776b() {
        ArrayMap<Animator, C5776a> aVar = f30897T.get();
        if (aVar != null) {
            return aVar;
        }
        ArrayMap<Animator, C5776a> aVar2 = new ArrayMap<>();
        f30897T.set(aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo4693h() {
        m4757n();
        ArrayMap<Animator, C5776a> b = m4776b();
        Iterator<Animator> it = this.f30915H.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (b.containsKey(next)) {
                m4757n();
                m4791a(next, b);
            }
        }
        this.f30915H.clear();
        m4756o();
    }

    /* renamed from: a */
    private void m4791a(Animator animator, final ArrayMap<Animator, C5776a> aVar) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.Transition.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f30923U.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    aVar.remove(animator2);
                    Transition.this.f30923U.remove(animator2);
                }
            });
            m4792a(animator);
        }
    }

    /* renamed from: c */
    public Transition mo4717c(int i) {
        if (i > 0) {
            this.f30928n.add(Integer.valueOf(i));
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4732a(String str) {
        if (str != null) {
            if (this.f30930p == null) {
                this.f30930p = new ArrayList<>();
            }
            this.f30930p.add(str);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4734a(Class cls) {
        if (cls != null) {
            if (this.f30931q == null) {
                this.f30931q = new ArrayList<>();
            }
            this.f30931q.add(cls);
        }
        return this;
    }

    /* renamed from: b */
    public Transition mo4719b(String str) {
        ArrayList<String> arrayList;
        if (!(str == null || (arrayList = this.f30930p) == null)) {
            arrayList.remove(str);
        }
        return this;
    }

    /* renamed from: d */
    public Transition mo4707d(int i) {
        if (i > 0) {
            this.f30928n.remove(Integer.valueOf(i));
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4744a(int i, boolean z) {
        if (i >= 0) {
            this.f30932r = m4779a(this.f30932r, Integer.valueOf(i), z);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4731a(String str, boolean z) {
        this.f30935u = m4779a(this.f30935u, str, z);
        return this;
    }

    /* renamed from: b */
    public Transition m4775b(int i, boolean z) {
        if (i >= 0) {
            this.f30936v = m4779a(this.f30936v, Integer.valueOf(i), z);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4740a(View view, boolean z) {
        this.f30933s = m4779a(this.f30933s, view, z);
        return this;
    }

    /* renamed from: b */
    public Transition m4773b(View view, boolean z) {
        this.f30937w = m4779a(this.f30937w, view, z);
        return this;
    }

    /* renamed from: a */
    private static <T> ArrayList<T> m4779a(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return C5777b.m4748a(arrayList, t);
        }
        return C5777b.m4747b(arrayList, t);
    }

    /* renamed from: a */
    public Transition mo4733a(Class cls, boolean z) {
        this.f30934t = m4779a(this.f30934t, cls, z);
        return this;
    }

    /* renamed from: b */
    public Transition m4771b(Class cls, boolean z) {
        this.f30938x = m4779a(this.f30938x, cls, z);
        return this;
    }

    /* renamed from: c */
    public Transition mo4715c(View view) {
        this.f30929o.add(view);
        return this;
    }

    /* renamed from: d */
    public Transition mo4705d(View view) {
        if (view != null) {
            this.f30929o.remove(view);
        }
        return this;
    }

    /* renamed from: b */
    public Transition mo4720b(Class cls) {
        if (cls != null) {
            this.f30931q.remove(cls);
        }
        return this;
    }

    /* renamed from: i */
    public List<Integer> m4762i() {
        return this.f30928n;
    }

    /* renamed from: j */
    public List<View> m4761j() {
        return this.f30929o;
    }

    /* renamed from: k */
    public List<String> m4760k() {
        return this.f30930p;
    }

    /* renamed from: l */
    public List<String> m4759l() {
        return this.f30930p;
    }

    /* renamed from: m */
    public List<Class> m4758m() {
        return this.f30931q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m4789a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> aVar;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        m4769c(z);
        if ((this.f30928n.size() > 0 || this.f30929o.size() > 0) && (((arrayList = this.f30930p) == null || arrayList.isEmpty()) && ((arrayList2 = this.f30931q) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f30928n.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f30928n.get(i).intValue());
                if (findViewById != null) {
                    C5811n nVar = new C5811n();
                    nVar.f31093a = findViewById;
                    if (z) {
                        mo4638a(nVar);
                    } else {
                        mo4637b(nVar);
                    }
                    nVar.f31095c.add(this);
                    mo4711c(nVar);
                    if (z) {
                        m4781a(this.f30921R, findViewById, nVar);
                    } else {
                        m4781a(this.f30922S, findViewById, nVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f30929o.size(); i2++) {
                View view = this.f30929o.get(i2);
                C5811n nVar2 = new C5811n();
                nVar2.f31093a = view;
                if (z) {
                    mo4638a(nVar2);
                } else {
                    mo4637b(nVar2);
                }
                nVar2.f31095c.add(this);
                mo4711c(nVar2);
                if (z) {
                    m4781a(this.f30921R, view, nVar2);
                } else {
                    m4781a(this.f30922S, view, nVar2);
                }
            }
        } else {
            m4765e(viewGroup, z);
        }
        if (!(z || (aVar = this.f30918K) == null)) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f30921R.f31099d.remove(this.f30918K.m37279b(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f30921R.f31099d.put(this.f30918K.m37277c(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    static void m4781a(C5812o oVar, View view, C5811n nVar) {
        oVar.f31096a.put(view, nVar);
        int id = view.getId();
        if (id >= 0) {
            if (oVar.f31097b.indexOfKey(id) >= 0) {
                oVar.f31097b.put(id, null);
            } else {
                oVar.f31097b.put(id, view);
            }
        }
        String c = C5840n.m4483c(view);
        if (c != null) {
            if (oVar.f31099d.containsKey(c)) {
                oVar.f31099d.put(c, null);
            } else {
                oVar.f31099d.put(c, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (oVar.f31098c.m37327d(itemIdAtPosition) >= 0) {
                    View a = oVar.f31098c.m37342a(itemIdAtPosition);
                    if (a != null) {
                        C5840n.m4484b(a, false);
                        oVar.f31098c.m37326d(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                C5840n.m4484b(view, true);
                oVar.f31098c.m37326d(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m4769c(boolean z) {
        if (z) {
            this.f30921R.f31096a.clear();
            this.f30921R.f31097b.clear();
            this.f30921R.f31098c.m37328d();
            this.f30921R.f31099d.clear();
            this.f30908A = null;
            return;
        }
        this.f30922S.f31096a.clear();
        this.f30922S.f31097b.clear();
        this.f30922S.f31098c.m37328d();
        this.f30922S.f31099d.clear();
        this.f30909B = null;
    }

    /* renamed from: e */
    private void m4765e(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f30932r;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f30933s;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.f30934t;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f30934t.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        C5811n nVar = new C5811n();
                        nVar.f31093a = view;
                        if (z) {
                            mo4638a(nVar);
                        } else {
                            mo4637b(nVar);
                        }
                        nVar.f31095c.add(this);
                        mo4711c(nVar);
                        if (z) {
                            m4781a(this.f30921R, view, nVar);
                        } else {
                            m4781a(this.f30922S, view, nVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f30936v;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f30937w;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.f30938x;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f30938x.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m4765e(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public C5811n m4770c(View view, boolean z) {
        TransitionSet transitionSet = this.f30939y;
        if (transitionSet != null) {
            return transitionSet.m4770c(view, z);
        }
        return (z ? this.f30921R : this.f30922S).f31096a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C5811n m4768d(View view, boolean z) {
        TransitionSet transitionSet = this.f30939y;
        if (transitionSet != null) {
            return transitionSet.m4768d(view, z);
        }
        ArrayList<C5811n> arrayList = z ? this.f30908A : this.f30909B;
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
            C5811n nVar = arrayList.get(i2);
            if (nVar == null) {
                return null;
            }
            if (nVar.f31093a == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f30909B : this.f30908A).get(i);
    }

    /* renamed from: e */
    public void mo4698e(View view) {
        if (!this.f30924V) {
            synchronized (f30897T) {
                ArrayMap<Animator, C5776a> b = m4776b();
                int size = b.size();
                if (view != null) {
                    Object f = C5840n.m4479f(view);
                    for (int i = size - 1; i >= 0; i--) {
                        C5776a c = b.m37277c(i);
                        if (!(c.f30944a == null || f == null || !f.equals(c.f30947d))) {
                            C5817a.m4567a(b.m37279b(i));
                        }
                    }
                }
            }
            ArrayList<AbstractC5779d> arrayList = this.f30914G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f30914G.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC5779d) arrayList2.get(i2)).mo4582c(this);
                }
            }
            this.f30913F = true;
        }
    }

    /* renamed from: f */
    public void mo4695f(View view) {
        if (this.f30913F) {
            if (!this.f30924V) {
                ArrayMap<Animator, C5776a> b = m4776b();
                int size = b.size();
                Object f = C5840n.m4479f(view);
                for (int i = size - 1; i >= 0; i--) {
                    C5776a c = b.m37277c(i);
                    if (!(c.f30944a == null || f == null || !f.equals(c.f30947d))) {
                        C5817a.m4560b(b.m37279b(i));
                    }
                }
                ArrayList<AbstractC5779d> arrayList = this.f30914G;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f30914G.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC5779d) arrayList2.get(i2)).mo4581d(this);
                    }
                }
            }
            this.f30913F = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m4790a(ViewGroup viewGroup) {
        C5776a aVar;
        this.f30908A = new ArrayList<>();
        this.f30909B = new ArrayList<>();
        m4780a(this.f30921R, this.f30922S);
        ArrayMap<Animator, C5776a> b = m4776b();
        synchronized (f30897T) {
            int size = b.size();
            Object f = C5840n.m4479f(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                Animator b2 = b.m37279b(i);
                if (!(b2 == null || (aVar = b.get(b2)) == null || aVar.f30944a == null || aVar.f30947d != f)) {
                    C5811n nVar = aVar.f30946c;
                    View view = aVar.f30944a;
                    C5811n c = m4770c(view, true);
                    C5811n d = m4768d(view, true);
                    if (c == null && d == null) {
                        d = this.f30922S.f31096a.get(view);
                    }
                    if (!(c == null && d == null) && aVar.f30948e.mo4687a(nVar, d)) {
                        if (!b2.isRunning() && !C5817a.m4558c(b2)) {
                            b.remove(b2);
                        }
                        b2.cancel();
                    }
                }
            }
        }
        mo4739a(viewGroup, this.f30921R, this.f30922S, this.f30908A, this.f30909B);
        mo4693h();
    }

    /* renamed from: a */
    public boolean mo4687a(C5811n nVar, C5811n nVar2) {
        if (nVar == null || nVar2 == null) {
            return false;
        }
        String[] a = mo4678a();
        if (a != null) {
            for (String str : a) {
                if (m4782a(nVar, nVar2, str)) {
                    return true;
                }
            }
            return false;
        }
        for (String str2 : nVar.f31094b.keySet()) {
            if (m4782a(nVar, nVar2, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m4782a(C5811n nVar, C5811n nVar2, String str) {
        if (nVar.f31094b.containsKey(str) != nVar2.f31094b.containsKey(str)) {
            return false;
        }
        Object obj = nVar.f31094b.get(str);
        Object obj2 = nVar2.f31094b.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: a */
    protected void m4792a(Animator animator) {
        if (animator == null) {
            m4756o();
            return;
        }
        if (m4766e() >= 0) {
            animator.setDuration(m4766e());
        }
        if (m4764f() >= 0) {
            animator.setStartDelay(m4764f() + animator.getStartDelay());
        }
        if (m4763g() != null) {
            animator.setInterpolator(m4763g());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.Transition.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m4756o();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m4757n() {
        if (this.f30912E == 0) {
            ArrayList<AbstractC5779d> arrayList = this.f30914G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f30914G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC5779d) arrayList2.get(i)).mo4580e(this);
                }
            }
            this.f30924V = false;
        }
        this.f30912E++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void m4756o() {
        this.f30912E--;
        if (this.f30912E == 0) {
            ArrayList<AbstractC5779d> arrayList = this.f30914G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f30914G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC5779d) arrayList2.get(i)).mo4583b(this);
                }
            }
            for (int i2 = 0; i2 < this.f30921R.f31098c.m37337b(); i2++) {
                View c = this.f30921R.f31098c.m37331c(i2);
                if (C5840n.m4477h(c)) {
                    C5840n.m4484b(c, false);
                }
            }
            for (int i3 = 0; i3 < this.f30922S.f31098c.m37337b(); i3++) {
                View c2 = this.f30922S.f31098c.m37331c(i3);
                if (C5840n.m4477h(c2)) {
                    C5840n.m4484b(c2, false);
                }
            }
            this.f30924V = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public void mo4692p() {
        for (int size = this.f30923U.size() - 1; size >= 0; size--) {
            this.f30923U.get(size).cancel();
        }
        ArrayList<AbstractC5779d> arrayList = this.f30914G;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f30914G.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((AbstractC5779d) arrayList2.get(i)).mo4584a(this);
            }
        }
    }

    /* renamed from: a */
    public Transition mo4736a(AbstractC5779d dVar) {
        if (this.f30914G == null) {
            this.f30914G = new ArrayList<>();
        }
        this.f30914G.add(dVar);
        return this;
    }

    /* renamed from: b */
    public Transition mo4723b(AbstractC5779d dVar) {
        ArrayList<AbstractC5779d> arrayList = this.f30914G;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.f30914G.size() == 0) {
            this.f30914G = null;
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4737a(AbstractC5778c cVar) {
        this.f30917J = cVar;
        return this;
    }

    /* renamed from: q */
    public AbstractC5778c m4755q() {
        return this.f30917J;
    }

    /* renamed from: r */
    public Rect m4754r() {
        AbstractC5778c cVar = this.f30917J;
        if (cVar == null) {
            return null;
        }
        return cVar.m4746a(this);
    }

    /* renamed from: a */
    public Transition mo4738a(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f30919L = PathMotion.f30875a;
        } else {
            this.f30919L = pathMotion;
        }
        return this;
    }

    /* renamed from: s */
    public PathMotion m4753s() {
        return this.f30919L;
    }

    /* renamed from: a */
    public Transition mo4735a(AbstractC5809l lVar) {
        this.f30916I = lVar;
        return this;
    }

    /* renamed from: t */
    public AbstractC5809l m4752t() {
        return this.f30916I;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo4711c(C5811n nVar) {
        String[] a;
        if (this.f30916I != null && !nVar.f31094b.isEmpty() && (a = this.f30916I.mo4579a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!nVar.f31094b.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f30916I.mo4578a(nVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Transition mo4726b(ViewGroup viewGroup) {
        this.f30910C = viewGroup;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo4700d(boolean z) {
        this.f30911D = z;
    }

    /* renamed from: u */
    public boolean m4751u() {
        return this.f30911D;
    }

    /* renamed from: a */
    public void m4788a(ArrayMap<String, String> aVar) {
        this.f30918K = aVar;
    }

    /* renamed from: v */
    public ArrayMap<String, String> m4750v() {
        return this.f30918K;
    }

    public String toString() {
        return mo4709c("");
    }

    /* renamed from: w */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            try {
                transition.f30915H = new ArrayList<>();
                transition.f30921R = new C5812o();
                transition.f30922S = new C5812o();
                transition.f30908A = null;
                transition.f30909B = null;
                return transition;
            } catch (CloneNotSupportedException unused) {
                return transition;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    /* renamed from: x */
    public String m4749x() {
        return this.f30920Q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String mo4709c(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f30926l != -1) {
            str2 = str2 + "dur(" + this.f30926l + ") ";
        }
        if (this.f30925k != -1) {
            str2 = str2 + "dly(" + this.f30925k + ") ";
        }
        if (this.f30927m != null) {
            str2 = str2 + "interp(" + this.f30927m + ") ";
        }
        if (this.f30928n.size() <= 0 && this.f30929o.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f30928n.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f30928n.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f30928n.get(i);
            }
            str3 = str4;
        }
        if (this.f30929o.size() > 0) {
            for (int i2 = 0; i2 < this.f30929o.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f30929o.get(i2);
            }
        }
        return str3 + ")";
    }

    /* renamed from: com.transitionseverywhere.Transition$a */
    /* loaded from: classes2.dex */
    public static class C5776a {

        /* renamed from: a */
        public View f30944a;

        /* renamed from: b */
        String f30945b;

        /* renamed from: c */
        C5811n f30946c;

        /* renamed from: d */
        Object f30947d;

        /* renamed from: e */
        Transition f30948e;

        C5776a(View view, String str, Transition transition, Object obj, C5811n nVar) {
            this.f30944a = view;
            this.f30945b = str;
            this.f30946c = nVar;
            this.f30947d = obj;
            this.f30948e = transition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Transition$b */
    /* loaded from: classes2.dex */
    public static class C5777b {
        private C5777b() {
        }

        /* renamed from: a */
        static <T> ArrayList<T> m4748a(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        /* renamed from: b */
        static <T> ArrayList<T> m4747b(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }
}
