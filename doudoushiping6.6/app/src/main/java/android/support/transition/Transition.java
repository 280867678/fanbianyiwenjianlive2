package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0248v;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.util.ArrayMap;
import android.support.p019v4.util.LongSparseArray;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* loaded from: classes3.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: a */
    private static final String f2495a = "Transition";

    /* renamed from: b */
    private static final int f2496b = 1;

    /* renamed from: c */
    static final boolean f2497c = false;

    /* renamed from: d */
    public static final int f2498d = 1;

    /* renamed from: e */
    public static final int f2499e = 2;

    /* renamed from: f */
    public static final int f2500f = 3;

    /* renamed from: g */
    public static final int f2501g = 4;

    /* renamed from: n */
    private static final int f2502n = 4;

    /* renamed from: o */
    private static final String f2503o = "instance";

    /* renamed from: p */
    private static final String f2504p = "name";

    /* renamed from: q */
    private static final String f2505q = "id";

    /* renamed from: r */
    private static final String f2506r = "itemId";

    /* renamed from: J */
    private ArrayList<C0618ah> f2518J;

    /* renamed from: K */
    private ArrayList<C0618ah> f2519K;

    /* renamed from: T */
    private AbstractC0587c f2527T;

    /* renamed from: U */
    private ArrayMap<String, String> f2528U;

    /* renamed from: m */
    AbstractC0615af f2535m;

    /* renamed from: s */
    private static final int[] f2507s = {2, 1, 3, 4};

    /* renamed from: t */
    private static final PathMotion f2508t = new PathMotion() { // from class: android.support.transition.Transition.1
        @Override // android.support.transition.PathMotion
        /* renamed from: a */
        public Path mo70753a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };

    /* renamed from: L */
    private static ThreadLocal<ArrayMap<Animator, C0585a>> f2494L = new ThreadLocal<>();

    /* renamed from: u */
    private String f2536u = getClass().getName();

    /* renamed from: v */
    private long f2537v = -1;

    /* renamed from: h */
    long f2530h = -1;

    /* renamed from: w */
    private TimeInterpolator f2538w = null;

    /* renamed from: i */
    ArrayList<Integer> f2531i = new ArrayList<>();

    /* renamed from: j */
    ArrayList<View> f2532j = new ArrayList<>();

    /* renamed from: x */
    private ArrayList<String> f2539x = null;

    /* renamed from: y */
    private ArrayList<Class> f2540y = null;

    /* renamed from: z */
    private ArrayList<Integer> f2541z = null;

    /* renamed from: A */
    private ArrayList<View> f2509A = null;

    /* renamed from: B */
    private ArrayList<Class> f2510B = null;

    /* renamed from: C */
    private ArrayList<String> f2511C = null;

    /* renamed from: D */
    private ArrayList<Integer> f2512D = null;

    /* renamed from: E */
    private ArrayList<View> f2513E = null;

    /* renamed from: F */
    private ArrayList<Class> f2514F = null;

    /* renamed from: G */
    private C0619ai f2515G = new C0619ai();

    /* renamed from: H */
    private C0619ai f2516H = new C0619ai();

    /* renamed from: k */
    TransitionSet f2533k = null;

    /* renamed from: I */
    private int[] f2517I = f2507s;

    /* renamed from: M */
    private ViewGroup f2520M = null;

    /* renamed from: l */
    boolean f2534l = false;

    /* renamed from: N */
    private ArrayList<Animator> f2521N = new ArrayList<>();

    /* renamed from: O */
    private int f2522O = 0;

    /* renamed from: P */
    private boolean f2523P = false;

    /* renamed from: Q */
    private boolean f2524Q = false;

    /* renamed from: R */
    private ArrayList<AbstractC0589e> f2525R = null;

    /* renamed from: S */
    private ArrayList<Animator> f2526S = new ArrayList<>();

    /* renamed from: V */
    private PathMotion f2529V = f2508t;

    /* renamed from: android.support.transition.Transition$c */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0587c {
        /* renamed from: a */
        public abstract Rect mo70750a(@AbstractC0208af Transition transition);
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: android.support.transition.Transition$d */
    /* loaded from: classes3.dex */
    public @interface AbstractC0588d {
    }

    /* renamed from: android.support.transition.Transition$e */
    /* loaded from: classes3.dex */
    public interface AbstractC0589e {
        /* renamed from: a */
        void mo70650a(@AbstractC0208af Transition transition);

        /* renamed from: b */
        void mo70631b(@AbstractC0208af Transition transition);

        /* renamed from: c */
        void mo70649c(@AbstractC0208af Transition transition);

        /* renamed from: d */
        void mo70648d(@AbstractC0208af Transition transition);

        /* renamed from: e */
        void mo70647e(@AbstractC0208af Transition transition);
    }

    /* renamed from: a */
    private static boolean m70797a(int i) {
        return i >= 1 && i <= 4;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public Animator mo70677a(@AbstractC0208af ViewGroup viewGroup, @AbstractC0209ag C0618ah ahVar, @AbstractC0209ag C0618ah ahVar2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo70680a(@AbstractC0208af C0618ah ahVar);

    @AbstractC0209ag
    /* renamed from: a */
    public String[] mo70681a() {
        return null;
    }

    /* renamed from: b */
    public abstract void mo70675b(@AbstractC0208af C0618ah ahVar);

    public Transition() {
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2592c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long namedInt = TypedArrayUtils.getNamedInt(obtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (namedInt >= 0) {
            mo70747a(namedInt);
        }
        long namedInt2 = TypedArrayUtils.getNamedInt(obtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (namedInt2 > 0) {
            mo70730b(namedInt2);
        }
        int namedResourceId = TypedArrayUtils.getNamedResourceId(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (namedResourceId > 0) {
            mo70746a(AnimationUtils.loadInterpolator(context, namedResourceId));
        }
        String namedString = TypedArrayUtils.getNamedString(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (namedString != null) {
            m70780a(m70768d(namedString));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static int[] m70768d(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, C16737c.f52602r);
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if (f2503o.equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f2506r.equalsIgnoreCase(trim)) {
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

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70747a(long j) {
        this.f2530h = j;
        return this;
    }

    /* renamed from: d */
    public long m70770d() {
        return this.f2530h;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Transition mo70730b(long j) {
        this.f2537v = j;
        return this;
    }

    /* renamed from: e */
    public long m70767e() {
        return this.f2537v;
    }

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70746a(@AbstractC0209ag TimeInterpolator timeInterpolator) {
        this.f2538w = timeInterpolator;
        return this;
    }

    @AbstractC0209ag
    /* renamed from: f */
    public TimeInterpolator m70765f() {
        return this.f2538w;
    }

    /* renamed from: a */
    public void m70780a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f2517I = f2507s;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!m70797a(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            } else if (m70779a(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.f2517I = (int[]) iArr.clone();
    }

    /* renamed from: a */
    private static boolean m70779a(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m70790a(ArrayMap<View, C0618ah> arrayMap, ArrayMap<View, C0618ah> arrayMap2) {
        C0618ah remove;
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            View keyAt = arrayMap.keyAt(size);
            if (!(keyAt == null || !m70775b(keyAt) || (remove = arrayMap2.remove(keyAt)) == null || remove.f2643b == null || !m70775b(remove.f2643b))) {
                this.f2518J.add(arrayMap.removeAt(size));
                this.f2519K.add(remove);
            }
        }
    }

    /* renamed from: a */
    private void m70788a(ArrayMap<View, C0618ah> arrayMap, ArrayMap<View, C0618ah> arrayMap2, LongSparseArray<View> longSparseArray, LongSparseArray<View> longSparseArray2) {
        View view;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = longSparseArray.valueAt(i);
            if (valueAt != null && m70775b(valueAt) && (view = longSparseArray2.get(longSparseArray.keyAt(i))) != null && m70775b(view)) {
                C0618ah ahVar = arrayMap.get(valueAt);
                C0618ah ahVar2 = arrayMap2.get(view);
                if (!(ahVar == null || ahVar2 == null)) {
                    this.f2518J.add(ahVar);
                    this.f2519K.add(ahVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m70787a(ArrayMap<View, C0618ah> arrayMap, ArrayMap<View, C0618ah> arrayMap2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m70775b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m70775b(view)) {
                C0618ah ahVar = arrayMap.get(valueAt);
                C0618ah ahVar2 = arrayMap2.get(view);
                if (!(ahVar == null || ahVar2 == null)) {
                    this.f2518J.add(ahVar);
                    this.f2519K.add(ahVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m70789a(ArrayMap<View, C0618ah> arrayMap, ArrayMap<View, C0618ah> arrayMap2, ArrayMap<String, View> arrayMap3, ArrayMap<String, View> arrayMap4) {
        View view;
        int size = arrayMap3.size();
        for (int i = 0; i < size; i++) {
            View valueAt = arrayMap3.valueAt(i);
            if (valueAt != null && m70775b(valueAt) && (view = arrayMap4.get(arrayMap3.keyAt(i))) != null && m70775b(view)) {
                C0618ah ahVar = arrayMap.get(valueAt);
                C0618ah ahVar2 = arrayMap2.get(view);
                if (!(ahVar == null || ahVar2 == null)) {
                    this.f2518J.add(ahVar);
                    this.f2519K.add(ahVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    private void m70776b(ArrayMap<View, C0618ah> arrayMap, ArrayMap<View, C0618ah> arrayMap2) {
        for (int i = 0; i < arrayMap.size(); i++) {
            C0618ah valueAt = arrayMap.valueAt(i);
            if (m70775b(valueAt.f2643b)) {
                this.f2518J.add(valueAt);
                this.f2519K.add(null);
            }
        }
        for (int i2 = 0; i2 < arrayMap2.size(); i2++) {
            C0618ah valueAt2 = arrayMap2.valueAt(i2);
            if (m70775b(valueAt2.f2643b)) {
                this.f2519K.add(valueAt2);
                this.f2518J.add(null);
            }
        }
    }

    /* renamed from: a */
    private void m70792a(C0619ai aiVar, C0619ai aiVar2) {
        ArrayMap<View, C0618ah> arrayMap = new ArrayMap<>(aiVar.f2645a);
        ArrayMap<View, C0618ah> arrayMap2 = new ArrayMap<>(aiVar2.f2645a);
        int i = 0;
        while (true) {
            int[] iArr = this.f2517I;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 == 1) {
                    m70790a(arrayMap, arrayMap2);
                } else if (i2 == 2) {
                    m70789a(arrayMap, arrayMap2, aiVar.f2648d, aiVar2.f2648d);
                } else if (i2 == 3) {
                    m70787a(arrayMap, arrayMap2, aiVar.f2646b, aiVar2.f2646b);
                } else if (i2 == 4) {
                    m70788a(arrayMap, arrayMap2, aiVar.f2647c, aiVar2.f2647c);
                }
                i++;
            } else {
                m70776b(arrayMap, arrayMap2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void mo70737a(ViewGroup viewGroup, C0619ai aiVar, C0619ai aiVar2, ArrayList<C0618ah> arrayList, ArrayList<C0618ah> arrayList2) {
        int i;
        int i2;
        Animator a;
        View view;
        Animator animator;
        C0618ah ahVar;
        C0618ah ahVar2;
        Animator animator2;
        ArrayMap<Animator, C0585a> b = m70778b();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            C0618ah ahVar3 = arrayList.get(i3);
            C0618ah ahVar4 = arrayList2.get(i3);
            if (ahVar3 != null && !ahVar3.f2644c.contains(this)) {
                ahVar3 = null;
            }
            if (ahVar4 != null && !ahVar4.f2644c.contains(this)) {
                ahVar4 = null;
            }
            if (!(ahVar3 == null && ahVar4 == null)) {
                if ((ahVar3 == null || ahVar4 == null || mo70679a(ahVar3, ahVar4)) && (a = mo70677a(viewGroup, ahVar3, ahVar4)) != null) {
                    if (ahVar4 != null) {
                        view = ahVar4.f2643b;
                        String[] a2 = mo70681a();
                        if (view == null || a2 == null || a2.length <= 0) {
                            i2 = size;
                            i = i3;
                            animator2 = a;
                            ahVar2 = null;
                        } else {
                            ahVar2 = new C0618ah();
                            ahVar2.f2643b = view;
                            i2 = size;
                            C0618ah ahVar5 = aiVar2.f2645a.get(view);
                            if (ahVar5 != null) {
                                for (int i4 = 0; i4 < a2.length; i4++) {
                                    Map<String, Object> map = ahVar2.f2642a;
                                    String str = a2[i4];
                                    i3 = i3;
                                    Map<String, Object> map2 = ahVar5.f2642a;
                                    ahVar5 = ahVar5;
                                    map.put(str, map2.get(a2[i4]));
                                }
                            }
                            i = i3;
                            int size2 = b.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size2) {
                                    animator2 = a;
                                    break;
                                }
                                C0585a aVar = b.get(b.keyAt(i5));
                                if (aVar.f2547c != null && aVar.f2545a == view && aVar.f2546b.equals(m70754t()) && aVar.f2547c.equals(ahVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i5++;
                            }
                        }
                        animator = animator2;
                        ahVar = ahVar2;
                    } else {
                        i2 = size;
                        i = i3;
                        view = ahVar3.f2643b;
                        animator = a;
                        ahVar = null;
                    }
                    if (animator != null) {
                        AbstractC0615af afVar = this.f2535m;
                        if (afVar != null) {
                            long a3 = afVar.mo70570a(viewGroup, this, ahVar3, ahVar4);
                            sparseIntArray.put(this.f2526S.size(), (int) a3);
                            j = Math.min(a3, j);
                        }
                        j = j;
                        b.put(animator, new C0585a(view, m70754t(), this, C0633at.m70607b(viewGroup), ahVar));
                        this.f2526S.add(animator);
                    }
                    i3 = i + 1;
                    size = i2;
                }
            }
            i2 = size;
            i = i3;
            i3 = i + 1;
            size = i2;
        }
        if (j != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator3 = this.f2526S.get(sparseIntArray.keyAt(i6));
                animator3.setStartDelay((sparseIntArray.valueAt(i6) - j) + animator3.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m70775b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f2541z;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f2509A;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.f2510B;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f2510B.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (!(this.f2511C == null || ViewCompat.getTransitionName(view) == null || !this.f2511C.contains(ViewCompat.getTransitionName(view)))) {
            return false;
        }
        if ((this.f2531i.size() == 0 && this.f2532j.size() == 0 && (((arrayList = this.f2540y) == null || arrayList.isEmpty()) && ((arrayList2 = this.f2539x) == null || arrayList2.isEmpty()))) || this.f2531i.contains(Integer.valueOf(id)) || this.f2532j.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f2539x;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.getTransitionName(view))) {
            return true;
        }
        if (this.f2540y != null) {
            for (int i2 = 0; i2 < this.f2540y.size(); i2++) {
                if (this.f2540y.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static ArrayMap<Animator, C0585a> m70778b() {
        ArrayMap<Animator, C0585a> arrayMap = f2494L.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        ArrayMap<Animator, C0585a> arrayMap2 = new ArrayMap<>();
        f2494L.set(arrayMap2);
        return arrayMap2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public void mo70698g() {
        m70760l();
        ArrayMap<Animator, C0585a> b = m70778b();
        Iterator<Animator> it2 = this.f2526S.iterator();
        while (it2.hasNext()) {
            Animator next = it2.next();
            if (b.containsKey(next)) {
                m70760l();
                m70795a(next, b);
            }
        }
        this.f2526S.clear();
        m70759m();
    }

    /* renamed from: a */
    private void m70795a(Animator animator, final ArrayMap<Animator, C0585a> arrayMap) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.Transition.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f2521N.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    arrayMap.remove(animator2);
                    Transition.this.f2521N.remove(animator2);
                }
            });
            m70796a(animator);
        }
    }

    @AbstractC0208af
    /* renamed from: c */
    public Transition mo70715c(@AbstractC0208af View view) {
        this.f2532j.add(view);
        return this;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Transition mo70731b(@AbstractC0248v int i) {
        if (i != 0) {
            this.f2531i.add(Integer.valueOf(i));
        }
        return this;
    }

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70734a(@AbstractC0208af String str) {
        if (this.f2539x == null) {
            this.f2539x = new ArrayList<>();
        }
        this.f2539x.add(str);
        return this;
    }

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70736a(@AbstractC0208af Class cls) {
        if (this.f2540y == null) {
            this.f2540y = new ArrayList<>();
        }
        this.f2540y.add(cls);
        return this;
    }

    @AbstractC0208af
    /* renamed from: d */
    public Transition mo70708d(@AbstractC0208af View view) {
        this.f2532j.remove(view);
        return this;
    }

    @AbstractC0208af
    /* renamed from: c */
    public Transition mo70721c(@AbstractC0248v int i) {
        if (i != 0) {
            this.f2531i.remove(Integer.valueOf(i));
        }
        return this;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Transition mo70723b(@AbstractC0208af String str) {
        ArrayList<String> arrayList = this.f2539x;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Transition mo70724b(@AbstractC0208af Class cls) {
        ArrayList<Class> arrayList = this.f2540y;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    /* renamed from: a */
    private static <T> ArrayList<T> m70781a(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return C0586b.m70752a(arrayList, t);
        }
        return C0586b.m70751b(arrayList, t);
    }

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70738a(@AbstractC0208af View view, boolean z) {
        this.f2509A = m70783a(this.f2509A, view, z);
        return this;
    }

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70748a(@AbstractC0248v int i, boolean z) {
        this.f2541z = m70784a(this.f2541z, i, z);
        return this;
    }

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70733a(@AbstractC0208af String str, boolean z) {
        this.f2511C = m70781a(this.f2511C, str, z);
        return this;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Transition m70774b(@AbstractC0208af View view, boolean z) {
        this.f2513E = m70783a(this.f2513E, view, z);
        return this;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Transition m70777b(@AbstractC0248v int i, boolean z) {
        this.f2512D = m70784a(this.f2512D, i, z);
        return this;
    }

    /* renamed from: a */
    private ArrayList<Integer> m70784a(ArrayList<Integer> arrayList, int i, boolean z) {
        if (i <= 0) {
            return arrayList;
        }
        if (z) {
            return C0586b.m70752a(arrayList, Integer.valueOf(i));
        }
        return C0586b.m70751b(arrayList, Integer.valueOf(i));
    }

    /* renamed from: a */
    private ArrayList<View> m70783a(ArrayList<View> arrayList, View view, boolean z) {
        if (view == null) {
            return arrayList;
        }
        if (z) {
            return C0586b.m70752a(arrayList, view);
        }
        return C0586b.m70751b(arrayList, view);
    }

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70735a(@AbstractC0208af Class cls, boolean z) {
        this.f2510B = m70782a(this.f2510B, cls, z);
        return this;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Transition m70773b(@AbstractC0208af Class cls, boolean z) {
        this.f2514F = m70782a(this.f2514F, cls, z);
        return this;
    }

    /* renamed from: a */
    private ArrayList<Class> m70782a(ArrayList<Class> arrayList, Class cls, boolean z) {
        if (cls == null) {
            return arrayList;
        }
        if (z) {
            return C0586b.m70752a(arrayList, cls);
        }
        return C0586b.m70751b(arrayList, cls);
    }

    @AbstractC0208af
    /* renamed from: h */
    public List<Integer> m70764h() {
        return this.f2531i;
    }

    @AbstractC0208af
    /* renamed from: i */
    public List<View> m70763i() {
        return this.f2532j;
    }

    @AbstractC0209ag
    /* renamed from: j */
    public List<String> m70762j() {
        return this.f2539x;
    }

    @AbstractC0209ag
    /* renamed from: k */
    public List<Class> m70761k() {
        return this.f2540y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m70785a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> arrayMap;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        m70771c(z);
        if ((this.f2531i.size() > 0 || this.f2532j.size() > 0) && (((arrayList = this.f2539x) == null || arrayList.isEmpty()) && ((arrayList2 = this.f2540y) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f2531i.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f2531i.get(i).intValue());
                if (findViewById != null) {
                    C0618ah ahVar = new C0618ah();
                    ahVar.f2643b = findViewById;
                    if (z) {
                        mo70680a(ahVar);
                    } else {
                        mo70675b(ahVar);
                    }
                    ahVar.f2644c.add(this);
                    mo70716c(ahVar);
                    if (z) {
                        m70791a(this.f2515G, findViewById, ahVar);
                    } else {
                        m70791a(this.f2516H, findViewById, ahVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f2532j.size(); i2++) {
                View view = this.f2532j.get(i2);
                C0618ah ahVar2 = new C0618ah();
                ahVar2.f2643b = view;
                if (z) {
                    mo70680a(ahVar2);
                } else {
                    mo70675b(ahVar2);
                }
                ahVar2.f2644c.add(this);
                mo70716c(ahVar2);
                if (z) {
                    m70791a(this.f2515G, view, ahVar2);
                } else {
                    m70791a(this.f2516H, view, ahVar2);
                }
            }
        } else {
            m70766e(viewGroup, z);
        }
        if (!(z || (arrayMap = this.f2528U) == null)) {
            int size = arrayMap.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f2515G.f2648d.remove(this.f2528U.keyAt(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f2515G.f2648d.put(this.f2528U.valueAt(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m70791a(C0619ai aiVar, View view, C0618ah ahVar) {
        aiVar.f2645a.put(view, ahVar);
        int id = view.getId();
        if (id >= 0) {
            if (aiVar.f2646b.indexOfKey(id) >= 0) {
                aiVar.f2646b.put(id, null);
            } else {
                aiVar.f2646b.put(id, view);
            }
        }
        String transitionName = ViewCompat.getTransitionName(view);
        if (transitionName != null) {
            if (aiVar.f2648d.containsKey(transitionName)) {
                aiVar.f2648d.put(transitionName, null);
            } else {
                aiVar.f2648d.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (aiVar.f2647c.indexOfKey(itemIdAtPosition) >= 0) {
                    View view2 = aiVar.f2647c.get(itemIdAtPosition);
                    if (view2 != null) {
                        ViewCompat.setHasTransientState(view2, false);
                        aiVar.f2647c.put(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.setHasTransientState(view, true);
                aiVar.f2647c.put(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m70771c(boolean z) {
        if (z) {
            this.f2515G.f2645a.clear();
            this.f2515G.f2646b.clear();
            this.f2515G.f2647c.clear();
            return;
        }
        this.f2516H.f2645a.clear();
        this.f2516H.f2646b.clear();
        this.f2516H.f2647c.clear();
    }

    /* renamed from: e */
    private void m70766e(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f2541z;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f2509A;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.f2510B;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f2510B.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        C0618ah ahVar = new C0618ah();
                        ahVar.f2643b = view;
                        if (z) {
                            mo70680a(ahVar);
                        } else {
                            mo70675b(ahVar);
                        }
                        ahVar.f2644c.add(this);
                        mo70716c(ahVar);
                        if (z) {
                            m70791a(this.f2515G, view, ahVar);
                        } else {
                            m70791a(this.f2516H, view, ahVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f2512D;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f2513E;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.f2514F;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f2514F.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m70766e(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @AbstractC0209ag
    /* renamed from: c */
    public C0618ah m70772c(@AbstractC0208af View view, boolean z) {
        TransitionSet transitionSet = this.f2533k;
        if (transitionSet != null) {
            return transitionSet.m70772c(view, z);
        }
        return (z ? this.f2515G : this.f2516H).f2645a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C0618ah m70769d(View view, boolean z) {
        TransitionSet transitionSet = this.f2533k;
        if (transitionSet != null) {
            return transitionSet.m70769d(view, z);
        }
        ArrayList<C0618ah> arrayList = z ? this.f2518J : this.f2519K;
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
            C0618ah ahVar = arrayList.get(i2);
            if (ahVar == null) {
                return null;
            }
            if (ahVar.f2643b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f2519K : this.f2518J).get(i);
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    public void pause(View view) {
        if (!this.f2524Q) {
            ArrayMap<Animator, C0585a> b = m70778b();
            int size = b.size();
            AbstractC0647bd b2 = C0633at.m70607b(view);
            for (int i = size - 1; i >= 0; i--) {
                C0585a valueAt = b.valueAt(i);
                if (valueAt.f2545a != null && b2.equals(valueAt.f2548d)) {
                    C0596a.m70665a(b.keyAt(i));
                }
            }
            ArrayList<AbstractC0589e> arrayList = this.f2525R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f2525R.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC0589e) arrayList2.get(i2)).mo70649c(this);
                }
            }
            this.f2523P = true;
        }
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: e */
    public void mo70702e(View view) {
        if (this.f2523P) {
            if (!this.f2524Q) {
                ArrayMap<Animator, C0585a> b = m70778b();
                int size = b.size();
                AbstractC0647bd b2 = C0633at.m70607b(view);
                for (int i = size - 1; i >= 0; i--) {
                    C0585a valueAt = b.valueAt(i);
                    if (valueAt.f2545a != null && b2.equals(valueAt.f2548d)) {
                        C0596a.m70663b(b.keyAt(i));
                    }
                }
                ArrayList<AbstractC0589e> arrayList = this.f2525R;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f2525R.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC0589e) arrayList2.get(i2)).mo70648d(this);
                    }
                }
            }
            this.f2523P = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m70786a(ViewGroup viewGroup) {
        C0585a aVar;
        this.f2518J = new ArrayList<>();
        this.f2519K = new ArrayList<>();
        m70792a(this.f2515G, this.f2516H);
        ArrayMap<Animator, C0585a> b = m70778b();
        int size = b.size();
        AbstractC0647bd b2 = C0633at.m70607b(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator keyAt = b.keyAt(i);
            if (!(keyAt == null || (aVar = b.get(keyAt)) == null || aVar.f2545a == null || !b2.equals(aVar.f2548d))) {
                C0618ah ahVar = aVar.f2547c;
                View view = aVar.f2545a;
                C0618ah c = m70772c(view, true);
                C0618ah d = m70769d(view, true);
                if (!(c == null && d == null) && aVar.f2549e.mo70679a(ahVar, d)) {
                    if (keyAt.isRunning() || keyAt.isStarted()) {
                        keyAt.cancel();
                    } else {
                        b.remove(keyAt);
                    }
                }
            }
        }
        mo70737a(viewGroup, this.f2515G, this.f2516H, this.f2518J, this.f2519K);
        mo70698g();
    }

    /* renamed from: a */
    public boolean mo70679a(@AbstractC0209ag C0618ah ahVar, @AbstractC0209ag C0618ah ahVar2) {
        if (ahVar == null || ahVar2 == null) {
            return false;
        }
        String[] a = mo70681a();
        if (a != null) {
            for (String str : a) {
                if (!m70793a(ahVar, ahVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : ahVar.f2642a.keySet()) {
            if (m70793a(ahVar, ahVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: a */
    private static boolean m70793a(C0618ah ahVar, C0618ah ahVar2, String str) {
        Object obj = ahVar.f2642a.get(str);
        Object obj2 = ahVar2.f2642a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    protected void m70796a(Animator animator) {
        if (animator == null) {
            m70759m();
            return;
        }
        if (m70770d() >= 0) {
            animator.setDuration(m70770d());
        }
        if (m70767e() >= 0) {
            animator.setStartDelay(m70767e());
        }
        if (m70765f() != null) {
            animator.setInterpolator(m70765f());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.Transition.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m70759m();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: l */
    public void m70760l() {
        if (this.f2522O == 0) {
            ArrayList<AbstractC0589e> arrayList = this.f2525R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f2525R.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC0589e) arrayList2.get(i)).mo70647e(this);
                }
            }
            this.f2524Q = false;
        }
        this.f2522O++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public void m70759m() {
        this.f2522O--;
        if (this.f2522O == 0) {
            ArrayList<AbstractC0589e> arrayList = this.f2525R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f2525R.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC0589e) arrayList2.get(i)).mo70631b(this);
                }
            }
            for (int i2 = 0; i2 < this.f2515G.f2647c.size(); i2++) {
                View valueAt = this.f2515G.f2647c.valueAt(i2);
                if (valueAt != null) {
                    ViewCompat.setHasTransientState(valueAt, false);
                }
            }
            for (int i3 = 0; i3 < this.f2516H.f2647c.size(); i3++) {
                View valueAt2 = this.f2516H.f2647c.valueAt(i3);
                if (valueAt2 != null) {
                    ViewCompat.setHasTransientState(valueAt2, false);
                }
            }
            this.f2524Q = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void mo70725b(ViewGroup viewGroup) {
        ArrayMap<Animator, C0585a> b = m70778b();
        int size = b.size();
        if (viewGroup != null) {
            AbstractC0647bd b2 = C0633at.m70607b(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                C0585a valueAt = b.valueAt(i);
                if (!(valueAt.f2545a == null || b2 == null || !b2.equals(valueAt.f2548d))) {
                    b.keyAt(i).end();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public void mo70697n() {
        for (int size = this.f2521N.size() - 1; size >= 0; size--) {
            this.f2521N.get(size).cancel();
        }
        ArrayList<AbstractC0589e> arrayList = this.f2525R;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f2525R.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((AbstractC0589e) arrayList2.get(i)).mo70650a(this);
            }
        }
    }

    @AbstractC0208af
    /* renamed from: a */
    public Transition mo70743a(@AbstractC0208af AbstractC0589e eVar) {
        if (this.f2525R == null) {
            this.f2525R = new ArrayList<>();
        }
        this.f2525R.add(eVar);
        return this;
    }

    @AbstractC0208af
    /* renamed from: b */
    public Transition mo70728b(@AbstractC0208af AbstractC0589e eVar) {
        ArrayList<AbstractC0589e> arrayList = this.f2525R;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(eVar);
        if (this.f2525R.size() == 0) {
            this.f2525R = null;
        }
        return this;
    }

    /* renamed from: a */
    public void mo70745a(@AbstractC0209ag PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f2529V = f2508t;
        } else {
            this.f2529V = pathMotion;
        }
    }

    @AbstractC0208af
    /* renamed from: o */
    public PathMotion m70758o() {
        return this.f2529V;
    }

    /* renamed from: a */
    public void mo70744a(@AbstractC0209ag AbstractC0587c cVar) {
        this.f2527T = cVar;
    }

    @AbstractC0209ag
    /* renamed from: p */
    public AbstractC0587c m70757p() {
        return this.f2527T;
    }

    @AbstractC0209ag
    /* renamed from: q */
    public Rect m70756q() {
        AbstractC0587c cVar = this.f2527T;
        if (cVar == null) {
            return null;
        }
        return cVar.mo70750a(this);
    }

    /* renamed from: a */
    public void mo70740a(@AbstractC0209ag AbstractC0615af afVar) {
        this.f2535m = afVar;
    }

    @AbstractC0209ag
    /* renamed from: r */
    public AbstractC0615af m70755r() {
        return this.f2535m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo70716c(C0618ah ahVar) {
        String[] a;
        if (this.f2535m != null && !ahVar.f2642a.isEmpty() && (a = this.f2535m.mo70581a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!ahVar.f2642a.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f2535m.mo70580a(ahVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Transition mo70714c(ViewGroup viewGroup) {
        this.f2520M = viewGroup;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo70704d(boolean z) {
        this.f2534l = z;
    }

    public String toString() {
        return mo70712c("");
    }

    /* renamed from: s */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f2526S = new ArrayList<>();
            transition.f2515G = new C0619ai();
            transition.f2516H = new C0619ai();
            transition.f2518J = null;
            transition.f2519K = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @AbstractC0208af
    /* renamed from: t */
    public String m70754t() {
        return this.f2536u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String mo70712c(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f2530h != -1) {
            str2 = str2 + "dur(" + this.f2530h + ") ";
        }
        if (this.f2537v != -1) {
            str2 = str2 + "dly(" + this.f2537v + ") ";
        }
        if (this.f2538w != null) {
            str2 = str2 + "interp(" + this.f2538w + ") ";
        }
        if (this.f2531i.size() <= 0 && this.f2532j.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f2531i.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f2531i.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f2531i.get(i);
            }
            str3 = str4;
        }
        if (this.f2532j.size() > 0) {
            for (int i2 = 0; i2 < this.f2532j.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f2532j.get(i2);
            }
        }
        return str3 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.Transition$a */
    /* loaded from: classes3.dex */
    public static class C0585a {

        /* renamed from: a */
        View f2545a;

        /* renamed from: b */
        String f2546b;

        /* renamed from: c */
        C0618ah f2547c;

        /* renamed from: d */
        AbstractC0647bd f2548d;

        /* renamed from: e */
        Transition f2549e;

        C0585a(View view, String str, Transition transition, AbstractC0647bd bdVar, C0618ah ahVar) {
            this.f2545a = view;
            this.f2546b = str;
            this.f2547c = ahVar;
            this.f2548d = bdVar;
            this.f2549e = transition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.Transition$b */
    /* loaded from: classes3.dex */
    public static class C0586b {
        private C0586b() {
        }

        /* renamed from: a */
        static <T> ArrayList<T> m70752a(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        /* renamed from: b */
        static <T> ArrayList<T> m70751b(ArrayList<T> arrayList, T t) {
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
