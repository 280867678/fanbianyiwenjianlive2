package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import androidx.p013b.ArrayMap;
import androidx.p013b.LongSparseArray;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: a */
    private static final String f7253a = "Transition";

    /* renamed from: b */
    private static final int f7254b = 1;

    /* renamed from: c */
    static final boolean f7255c = false;

    /* renamed from: d */
    public static final int f7256d = 1;

    /* renamed from: e */
    public static final int f7257e = 2;

    /* renamed from: f */
    public static final int f7258f = 3;

    /* renamed from: g */
    public static final int f7259g = 4;

    /* renamed from: o */
    private static final int f7260o = 4;

    /* renamed from: p */
    private static final String f7261p = "instance";

    /* renamed from: q */
    private static final String f7262q = "name";

    /* renamed from: r */
    private static final String f7263r = "id";

    /* renamed from: s */
    private static final String f7264s = "itemId";

    /* renamed from: K */
    private ArrayList<TransitionValues> f7277K;

    /* renamed from: L */
    private ArrayList<TransitionValues> f7278L;

    /* renamed from: T */
    private AbstractC1002c f7285T;

    /* renamed from: U */
    private ArrayMap<String, String> f7286U;

    /* renamed from: n */
    TransitionPropagation f7294n;

    /* renamed from: t */
    private static final int[] f7265t = {2, 1, 3, 4};

    /* renamed from: u */
    private static final PathMotion f7266u = new PathMotion() { // from class: androidx.transition.Transition.1
        @Override // androidx.transition.PathMotion
        /* renamed from: a */
        public Path mo31609a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };

    /* renamed from: M */
    private static ThreadLocal<ArrayMap<Animator, C1000a>> f7252M = new ThreadLocal<>();

    /* renamed from: v */
    private String f7295v = getClass().getName();

    /* renamed from: w */
    private long f7296w = -1;

    /* renamed from: h */
    long f7288h = -1;

    /* renamed from: x */
    private TimeInterpolator f7297x = null;

    /* renamed from: i */
    ArrayList<Integer> f7289i = new ArrayList<>();

    /* renamed from: j */
    ArrayList<View> f7290j = new ArrayList<>();

    /* renamed from: y */
    private ArrayList<String> f7298y = null;

    /* renamed from: z */
    private ArrayList<Class> f7299z = null;

    /* renamed from: A */
    private ArrayList<Integer> f7267A = null;

    /* renamed from: B */
    private ArrayList<View> f7268B = null;

    /* renamed from: C */
    private ArrayList<Class> f7269C = null;

    /* renamed from: D */
    private ArrayList<String> f7270D = null;

    /* renamed from: E */
    private ArrayList<Integer> f7271E = null;

    /* renamed from: F */
    private ArrayList<View> f7272F = null;

    /* renamed from: G */
    private ArrayList<Class> f7273G = null;

    /* renamed from: H */
    private TransitionValuesMaps f7274H = new TransitionValuesMaps();

    /* renamed from: I */
    private TransitionValuesMaps f7275I = new TransitionValuesMaps();

    /* renamed from: k */
    TransitionSet f7291k = null;

    /* renamed from: J */
    private int[] f7276J = f7265t;

    /* renamed from: N */
    private ViewGroup f7279N = null;

    /* renamed from: l */
    boolean f7292l = false;

    /* renamed from: m */
    ArrayList<Animator> f7293m = new ArrayList<>();

    /* renamed from: O */
    private int f7280O = 0;

    /* renamed from: P */
    private boolean f7281P = false;

    /* renamed from: Q */
    private boolean f7282Q = false;

    /* renamed from: R */
    private ArrayList<AbstractC1003d> f7283R = null;

    /* renamed from: S */
    private ArrayList<Animator> f7284S = new ArrayList<>();

    /* renamed from: V */
    private PathMotion f7287V = f7266u;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface MatchOrder {
    }

    /* renamed from: androidx.transition.Transition$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1002c {
        /* renamed from: a */
        public abstract Rect mo31459a(@NonNull Transition transition);
    }

    /* renamed from: androidx.transition.Transition$d */
    /* loaded from: classes.dex */
    public interface AbstractC1003d {
        /* renamed from: a */
        void mo31414a(@NonNull Transition transition);

        /* renamed from: b */
        void mo10581b(@NonNull Transition transition);

        /* renamed from: c */
        void mo31413c(@NonNull Transition transition);

        /* renamed from: d */
        void mo31412d(@NonNull Transition transition);

        /* renamed from: e */
        void mo31411e(@NonNull Transition transition);
    }

    /* renamed from: a */
    private static boolean m31652a(int i) {
        return i >= 1 && i <= 4;
    }

    @Nullable
    /* renamed from: a */
    public Animator mo14641a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo14640a(@NonNull TransitionValues xVar);

    @Nullable
    /* renamed from: a */
    public String[] mo31554a() {
        return null;
    }

    /* renamed from: b */
    public abstract void mo14639b(@NonNull TransitionValues xVar);

    public Transition() {
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f7446c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long a = TypedArrayUtils.m35794a(obtainStyledAttributes, (XmlPullParser) xmlResourceParser, "duration", 1, -1);
        if (a >= 0) {
            mo31604a(a);
        }
        long a2 = TypedArrayUtils.m35794a(obtainStyledAttributes, (XmlPullParser) xmlResourceParser, "startDelay", 2, -1);
        if (a2 > 0) {
            mo31588b(a2);
        }
        int c = TypedArrayUtils.m35785c(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (c > 0) {
            mo31603a(AnimationUtils.loadInterpolator(context, c));
        }
        String a3 = TypedArrayUtils.m35796a(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (a3 != null) {
            m31636a(m31624d(a3));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static int[] m31624d(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if (f7261p.equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f7264s.equalsIgnoreCase(trim)) {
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

    @NonNull
    /* renamed from: a */
    public Transition mo31604a(long j) {
        this.f7288h = j;
        return this;
    }

    /* renamed from: d */
    public long m31626d() {
        return this.f7288h;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo31588b(long j) {
        this.f7296w = j;
        return this;
    }

    /* renamed from: e */
    public long m31623e() {
        return this.f7296w;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo31603a(@Nullable TimeInterpolator timeInterpolator) {
        this.f7297x = timeInterpolator;
        return this;
    }

    @Nullable
    /* renamed from: f */
    public TimeInterpolator m31621f() {
        return this.f7297x;
    }

    /* renamed from: a */
    public void m31636a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f7276J = f7265t;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!m31652a(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            } else if (m31635a(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.f7276J = (int[]) iArr.clone();
    }

    /* renamed from: a */
    private static boolean m31635a(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m31647a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2) {
        TransitionValues remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View b = aVar.m37279b(size);
            if (!(b == null || !m31632b(b) || (remove = aVar2.remove(b)) == null || remove.f7500b == null || !m31632b(remove.f7500b))) {
                this.f7277K.add(aVar.mo24221d(size));
                this.f7278L.add(remove);
            }
        }
    }

    /* renamed from: a */
    private void m31644a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, LongSparseArray<View> fVar, LongSparseArray<View> fVar2) {
        View a;
        int b = fVar.m37337b();
        for (int i = 0; i < b; i++) {
            View c = fVar.m37331c(i);
            if (c != null && m31632b(c) && (a = fVar2.m37342a(fVar.m37336b(i))) != null && m31632b(a)) {
                TransitionValues xVar = aVar.get(c);
                TransitionValues xVar2 = aVar2.get(a);
                if (!(xVar == null || xVar2 == null)) {
                    this.f7277K.add(xVar);
                    this.f7278L.add(xVar2);
                    aVar.remove(c);
                    aVar2.remove(a);
                }
            }
        }
    }

    /* renamed from: a */
    private void m31646a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m31632b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m31632b(view)) {
                TransitionValues xVar = aVar.get(valueAt);
                TransitionValues xVar2 = aVar2.get(view);
                if (!(xVar == null || xVar2 == null)) {
                    this.f7277K.add(xVar);
                    this.f7278L.add(xVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m31645a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, ArrayMap<String, View> aVar3, ArrayMap<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View c = aVar3.m37277c(i);
            if (c != null && m31632b(c) && (view = aVar4.get(aVar3.m37279b(i))) != null && m31632b(view)) {
                TransitionValues xVar = aVar.get(c);
                TransitionValues xVar2 = aVar2.get(view);
                if (!(xVar == null || xVar2 == null)) {
                    this.f7277K.add(xVar);
                    this.f7278L.add(xVar2);
                    aVar.remove(c);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    private void m31630b(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            TransitionValues c = aVar.m37277c(i);
            if (m31632b(c.f7500b)) {
                this.f7277K.add(c);
                this.f7278L.add(null);
            }
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            TransitionValues c2 = aVar2.m37277c(i2);
            if (m31632b(c2.f7500b)) {
                this.f7278L.add(c2);
                this.f7277K.add(null);
            }
        }
    }

    /* renamed from: a */
    private void m31641a(TransitionValuesMaps yVar, TransitionValuesMaps yVar2) {
        ArrayMap<View, TransitionValues> aVar = new ArrayMap<>(yVar.f7502a);
        ArrayMap<View, TransitionValues> aVar2 = new ArrayMap<>(yVar2.f7502a);
        int i = 0;
        while (true) {
            int[] iArr = this.f7276J;
            if (i < iArr.length) {
                switch (iArr[i]) {
                    case 1:
                        m31647a(aVar, aVar2);
                        break;
                    case 2:
                        m31645a(aVar, aVar2, yVar.f7505d, yVar2.f7505d);
                        break;
                    case 3:
                        m31646a(aVar, aVar2, yVar.f7503b, yVar2.f7503b);
                        break;
                    case 4:
                        m31644a(aVar, aVar2, yVar.f7504c, yVar2.f7504c);
                        break;
                }
                i++;
            } else {
                m31630b(aVar, aVar2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void mo31600a(ViewGroup viewGroup, TransitionValuesMaps yVar, TransitionValuesMaps yVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        int i;
        View view;
        Animator animator;
        TransitionValues xVar;
        ArrayMap<Animator, C1000a> b = m31634b();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            TransitionValues xVar2 = arrayList.get(i2);
            TransitionValues xVar3 = arrayList2.get(i2);
            if (xVar2 != null && !xVar2.f7501c.contains(this)) {
                xVar2 = null;
            }
            if (xVar3 != null && !xVar3.f7501c.contains(this)) {
                xVar3 = null;
            }
            if (xVar2 == null && xVar3 == null) {
                size = size;
                i = i2;
            } else if (xVar2 == null || xVar3 == null || mo31551a(xVar2, xVar3)) {
                Animator a = mo14641a(viewGroup, xVar2, xVar3);
                if (a != null) {
                    if (xVar3 != null) {
                        view = xVar3.f7500b;
                        String[] a2 = mo31554a();
                        if (view == null || a2 == null || a2.length <= 0) {
                            size = size;
                            i = i2;
                            animator = a;
                            xVar = null;
                        } else {
                            xVar = new TransitionValues();
                            xVar.f7500b = view;
                            size = size;
                            TransitionValues xVar4 = yVar2.f7502a.get(view);
                            if (xVar4 != null) {
                                int i3 = 0;
                                while (i3 < a2.length) {
                                    xVar.f7499a.put(a2[i3], xVar4.f7499a.get(a2[i3]));
                                    i3++;
                                    i2 = i2;
                                    xVar4 = xVar4;
                                }
                                i = i2;
                            } else {
                                i = i2;
                            }
                            int size2 = b.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    animator = a;
                                    break;
                                }
                                C1000a aVar = b.get(b.m37279b(i4));
                                if (aVar.f7305c != null && aVar.f7303a == view && aVar.f7304b.equals(m31610t()) && aVar.f7305c.equals(xVar)) {
                                    animator = null;
                                    break;
                                }
                                i4++;
                            }
                        }
                    } else {
                        size = size;
                        i = i2;
                        view = xVar2.f7500b;
                        animator = a;
                        xVar = null;
                    }
                    if (animator != null) {
                        TransitionPropagation vVar = this.f7294n;
                        if (vVar != null) {
                            long a3 = vVar.mo31395a(viewGroup, this, xVar2, xVar3);
                            sparseIntArray.put(this.f7284S.size(), (int) a3);
                            j = Math.min(a3, j);
                        } else {
                            j = j;
                        }
                        b.put(animator, new C1000a(view, m31610t(), this, C1014aj.m31507b(viewGroup), xVar));
                        this.f7284S.add(animator);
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
        if (j != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                Animator animator2 = this.f7284S.get(sparseIntArray.keyAt(i5));
                animator2.setStartDelay((sparseIntArray.valueAt(i5) - j) + animator2.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m31632b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f7267A;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f7268B;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.f7269C;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f7269C.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (!(this.f7270D == null || ViewCompat.m35332R(view) == null || !this.f7270D.contains(ViewCompat.m35332R(view)))) {
            return false;
        }
        if ((this.f7289i.size() == 0 && this.f7290j.size() == 0 && (((arrayList = this.f7299z) == null || arrayList.isEmpty()) && ((arrayList2 = this.f7298y) == null || arrayList2.isEmpty()))) || this.f7289i.contains(Integer.valueOf(id)) || this.f7290j.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f7298y;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.m35332R(view))) {
            return true;
        }
        if (this.f7299z != null) {
            for (int i2 = 0; i2 < this.f7299z.size(); i2++) {
                if (this.f7299z.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static ArrayMap<Animator, C1000a> m31634b() {
        ArrayMap<Animator, C1000a> aVar = f7252M.get();
        if (aVar != null) {
            return aVar;
        }
        ArrayMap<Animator, C1000a> aVar2 = new ArrayMap<>();
        f7252M.set(aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public void mo31559g() {
        m31616l();
        ArrayMap<Animator, C1000a> b = m31634b();
        Iterator<Animator> it = this.f7284S.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (b.containsKey(next)) {
                m31616l();
                m31650a(next, b);
            }
        }
        this.f7284S.clear();
        m31615m();
    }

    /* renamed from: a */
    private void m31650a(Animator animator, final ArrayMap<Animator, C1000a> aVar) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f7293m.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    aVar.remove(animator2);
                    Transition.this.f7293m.remove(animator2);
                }
            });
            m31651a(animator);
        }
    }

    @NonNull
    /* renamed from: c */
    public Transition mo31578c(@NonNull View view) {
        this.f7290j.add(view);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo31589b(@IdRes int i) {
        if (i != 0) {
            this.f7289i.add(Integer.valueOf(i));
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo31592a(@NonNull String str) {
        if (this.f7298y == null) {
            this.f7298y = new ArrayList<>();
        }
        this.f7298y.add(str);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo31594a(@NonNull Class cls) {
        if (this.f7299z == null) {
            this.f7299z = new ArrayList<>();
        }
        this.f7299z.add(cls);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public Transition mo31570d(@NonNull View view) {
        this.f7290j.remove(view);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public Transition mo31580c(@IdRes int i) {
        if (i != 0) {
            this.f7289i.remove(Integer.valueOf(i));
        }
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo31582b(@NonNull String str) {
        ArrayList<String> arrayList = this.f7298y;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo31583b(@NonNull Class cls) {
        ArrayList<Class> arrayList = this.f7299z;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    /* renamed from: a */
    private static <T> ArrayList<T> m31637a(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return C1001b.m31608a(arrayList, t);
        }
        return C1001b.m31607b(arrayList, t);
    }

    @NonNull
    /* renamed from: a */
    public Transition mo31601a(@NonNull View view, boolean z) {
        this.f7268B = m31639a(this.f7268B, view, z);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo31605a(@IdRes int i, boolean z) {
        this.f7267A = m31640a(this.f7267A, i, z);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo31591a(@NonNull String str, boolean z) {
        this.f7270D = m31637a(this.f7270D, str, z);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition m31631b(@NonNull View view, boolean z) {
        this.f7272F = m31639a(this.f7272F, view, z);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition m31633b(@IdRes int i, boolean z) {
        this.f7271E = m31640a(this.f7271E, i, z);
        return this;
    }

    /* renamed from: a */
    private ArrayList<Integer> m31640a(ArrayList<Integer> arrayList, int i, boolean z) {
        if (i <= 0) {
            return arrayList;
        }
        if (z) {
            return C1001b.m31608a(arrayList, Integer.valueOf(i));
        }
        return C1001b.m31607b(arrayList, Integer.valueOf(i));
    }

    /* renamed from: a */
    private ArrayList<View> m31639a(ArrayList<View> arrayList, View view, boolean z) {
        if (view == null) {
            return arrayList;
        }
        if (z) {
            return C1001b.m31608a(arrayList, view);
        }
        return C1001b.m31607b(arrayList, view);
    }

    @NonNull
    /* renamed from: a */
    public Transition mo31593a(@NonNull Class cls, boolean z) {
        this.f7269C = m31638a(this.f7269C, cls, z);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition m31629b(@NonNull Class cls, boolean z) {
        this.f7273G = m31638a(this.f7273G, cls, z);
        return this;
    }

    /* renamed from: a */
    private ArrayList<Class> m31638a(ArrayList<Class> arrayList, Class cls, boolean z) {
        if (cls == null) {
            return arrayList;
        }
        if (z) {
            return C1001b.m31608a(arrayList, cls);
        }
        return C1001b.m31607b(arrayList, cls);
    }

    @NonNull
    /* renamed from: h */
    public List<Integer> m31620h() {
        return this.f7289i;
    }

    @NonNull
    /* renamed from: i */
    public List<View> m31619i() {
        return this.f7290j;
    }

    @Nullable
    /* renamed from: j */
    public List<String> m31618j() {
        return this.f7298y;
    }

    @Nullable
    /* renamed from: k */
    public List<Class> m31617k() {
        return this.f7299z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m31648a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> aVar;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        m31627c(z);
        if ((this.f7289i.size() > 0 || this.f7290j.size() > 0) && (((arrayList = this.f7298y) == null || arrayList.isEmpty()) && ((arrayList2 = this.f7299z) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f7289i.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f7289i.get(i).intValue());
                if (findViewById != null) {
                    TransitionValues xVar = new TransitionValues();
                    xVar.f7500b = findViewById;
                    if (z) {
                        mo14640a(xVar);
                    } else {
                        mo14639b(xVar);
                    }
                    xVar.f7501c.add(this);
                    mo31575c(xVar);
                    if (z) {
                        m31642a(this.f7274H, findViewById, xVar);
                    } else {
                        m31642a(this.f7275I, findViewById, xVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f7290j.size(); i2++) {
                View view = this.f7290j.get(i2);
                TransitionValues xVar2 = new TransitionValues();
                xVar2.f7500b = view;
                if (z) {
                    mo14640a(xVar2);
                } else {
                    mo14639b(xVar2);
                }
                xVar2.f7501c.add(this);
                mo31575c(xVar2);
                if (z) {
                    m31642a(this.f7274H, view, xVar2);
                } else {
                    m31642a(this.f7275I, view, xVar2);
                }
            }
        } else {
            m31622e(viewGroup, z);
        }
        if (!(z || (aVar = this.f7286U) == null)) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f7274H.f7505d.remove(this.f7286U.m37279b(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f7274H.f7505d.put(this.f7286U.m37277c(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m31642a(TransitionValuesMaps yVar, View view, TransitionValues xVar) {
        yVar.f7502a.put(view, xVar);
        int id = view.getId();
        if (id >= 0) {
            if (yVar.f7503b.indexOfKey(id) >= 0) {
                yVar.f7503b.put(id, null);
            } else {
                yVar.f7503b.put(id, view);
            }
        }
        String R = ViewCompat.m35332R(view);
        if (R != null) {
            if (yVar.f7505d.containsKey(R)) {
                yVar.f7505d.put(R, null);
            } else {
                yVar.f7505d.put(R, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (yVar.f7504c.m37327d(itemIdAtPosition) >= 0) {
                    View a = yVar.f7504c.m37342a(itemIdAtPosition);
                    if (a != null) {
                        ViewCompat.m35281a(a, false);
                        yVar.f7504c.m37326d(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.m35281a(view, true);
                yVar.f7504c.m37326d(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m31627c(boolean z) {
        if (z) {
            this.f7274H.f7502a.clear();
            this.f7274H.f7503b.clear();
            this.f7274H.f7504c.m37328d();
            return;
        }
        this.f7275I.f7502a.clear();
        this.f7275I.f7503b.clear();
        this.f7275I.f7504c.m37328d();
    }

    /* renamed from: e */
    private void m31622e(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f7267A;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f7268B;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.f7269C;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f7269C.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        TransitionValues xVar = new TransitionValues();
                        xVar.f7500b = view;
                        if (z) {
                            mo14640a(xVar);
                        } else {
                            mo14639b(xVar);
                        }
                        xVar.f7501c.add(this);
                        mo31575c(xVar);
                        if (z) {
                            m31642a(this.f7274H, view, xVar);
                        } else {
                            m31642a(this.f7275I, view, xVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f7271E;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f7272F;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.f7273G;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f7273G.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m31622e(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Nullable
    /* renamed from: c */
    public TransitionValues m31628c(@NonNull View view, boolean z) {
        TransitionSet transitionSet = this.f7291k;
        if (transitionSet != null) {
            return transitionSet.m31628c(view, z);
        }
        return (z ? this.f7274H : this.f7275I).f7502a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public TransitionValues m31625d(View view, boolean z) {
        TransitionSet transitionSet = this.f7291k;
        if (transitionSet != null) {
            return transitionSet.m31625d(view, z);
        }
        ArrayList<TransitionValues> arrayList = z ? this.f7277K : this.f7278L;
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
            TransitionValues xVar = arrayList.get(i2);
            if (xVar == null) {
                return null;
            }
            if (xVar.f7500b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f7278L : this.f7277K).get(i);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: e */
    public void mo31563e(View view) {
        if (!this.f7282Q) {
            ArrayMap<Animator, C1000a> b = m31634b();
            int size = b.size();
            WindowIdImpl b2 = C1014aj.m31507b(view);
            for (int i = size - 1; i >= 0; i--) {
                C1000a c = b.m37277c(i);
                if (c.f7303a != null && b2.equals(c.f7306d)) {
                    AnimatorUtils.m31541a(b.m37279b(i));
                }
            }
            ArrayList<AbstractC1003d> arrayList = this.f7283R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f7283R.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC1003d) arrayList2.get(i2)).mo31413c(this);
                }
            }
            this.f7281P = true;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public void mo31560f(View view) {
        if (this.f7281P) {
            if (!this.f7282Q) {
                ArrayMap<Animator, C1000a> b = m31634b();
                int size = b.size();
                WindowIdImpl b2 = C1014aj.m31507b(view);
                for (int i = size - 1; i >= 0; i--) {
                    C1000a c = b.m37277c(i);
                    if (c.f7303a != null && b2.equals(c.f7306d)) {
                        AnimatorUtils.m31539b(b.m37279b(i));
                    }
                }
                ArrayList<AbstractC1003d> arrayList = this.f7283R;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f7283R.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC1003d) arrayList2.get(i2)).mo31412d(this);
                    }
                }
            }
            this.f7281P = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m31649a(ViewGroup viewGroup) {
        C1000a aVar;
        this.f7277K = new ArrayList<>();
        this.f7278L = new ArrayList<>();
        m31641a(this.f7274H, this.f7275I);
        ArrayMap<Animator, C1000a> b = m31634b();
        int size = b.size();
        WindowIdImpl b2 = C1014aj.m31507b(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator b3 = b.m37279b(i);
            if (!(b3 == null || (aVar = b.get(b3)) == null || aVar.f7303a == null || !b2.equals(aVar.f7306d))) {
                TransitionValues xVar = aVar.f7305c;
                View view = aVar.f7303a;
                TransitionValues c = m31628c(view, true);
                TransitionValues d = m31625d(view, true);
                if (!(c == null && d == null) && aVar.f7307e.mo31551a(xVar, d)) {
                    if (b3.isRunning() || b3.isStarted()) {
                        b3.cancel();
                    } else {
                        b.remove(b3);
                    }
                }
            }
        }
        mo31600a(viewGroup, this.f7274H, this.f7275I, this.f7277K, this.f7278L);
        mo31559g();
    }

    /* renamed from: a */
    public boolean mo31551a(@Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        if (xVar == null || xVar2 == null) {
            return false;
        }
        String[] a = mo31554a();
        if (a != null) {
            for (String str : a) {
                if (m31643a(xVar, xVar2, str)) {
                    return true;
                }
            }
            return false;
        }
        for (String str2 : xVar.f7499a.keySet()) {
            if (m31643a(xVar, xVar2, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m31643a(TransitionValues xVar, TransitionValues xVar2, String str) {
        Object obj = xVar.f7499a.get(str);
        Object obj2 = xVar2.f7499a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    protected void m31651a(Animator animator) {
        if (animator == null) {
            m31615m();
            return;
        }
        if (m31626d() >= 0) {
            animator.setDuration(m31626d());
        }
        if (m31623e() >= 0) {
            animator.setStartDelay(m31623e());
        }
        if (m31621f() != null) {
            animator.setInterpolator(m31621f());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m31615m();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: l */
    public void m31616l() {
        if (this.f7280O == 0) {
            ArrayList<AbstractC1003d> arrayList = this.f7283R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f7283R.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC1003d) arrayList2.get(i)).mo31411e(this);
                }
            }
            this.f7282Q = false;
        }
        this.f7280O++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public void m31615m() {
        this.f7280O--;
        if (this.f7280O == 0) {
            ArrayList<AbstractC1003d> arrayList = this.f7283R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f7283R.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC1003d) arrayList2.get(i)).mo10581b(this);
                }
            }
            for (int i2 = 0; i2 < this.f7274H.f7504c.m37337b(); i2++) {
                View c = this.f7274H.f7504c.m37331c(i2);
                if (c != null) {
                    ViewCompat.m35281a(c, false);
                }
            }
            for (int i3 = 0; i3 < this.f7275I.f7504c.m37337b(); i3++) {
                View c2 = this.f7275I.f7504c.m37331c(i3);
                if (c2 != null) {
                    ViewCompat.m35281a(c2, false);
                }
            }
            this.f7282Q = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void mo31586b(ViewGroup viewGroup) {
        ArrayMap<Animator, C1000a> b = m31634b();
        int size = b.size();
        if (viewGroup != null) {
            WindowIdImpl b2 = C1014aj.m31507b(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                C1000a c = b.m37277c(i);
                if (!(c.f7303a == null || b2 == null || !b2.equals(c.f7306d))) {
                    b.m37279b(i).end();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public void mo31557n() {
        for (int size = this.f7293m.size() - 1; size >= 0; size--) {
            this.f7293m.get(size).cancel();
        }
        ArrayList<AbstractC1003d> arrayList = this.f7283R;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f7283R.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((AbstractC1003d) arrayList2.get(i)).mo31414a(this);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public Transition mo31597a(@NonNull AbstractC1003d dVar) {
        if (this.f7283R == null) {
            this.f7283R = new ArrayList<>();
        }
        this.f7283R.add(dVar);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo31585b(@NonNull AbstractC1003d dVar) {
        ArrayList<AbstractC1003d> arrayList = this.f7283R;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.f7283R.size() == 0) {
            this.f7283R = null;
        }
        return this;
    }

    /* renamed from: a */
    public void mo31599a(@Nullable PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f7287V = f7266u;
        } else {
            this.f7287V = pathMotion;
        }
    }

    @NonNull
    /* renamed from: o */
    public PathMotion m31614o() {
        return this.f7287V;
    }

    /* renamed from: a */
    public void mo31598a(@Nullable AbstractC1002c cVar) {
        this.f7285T = cVar;
    }

    @Nullable
    /* renamed from: p */
    public AbstractC1002c m31613p() {
        return this.f7285T;
    }

    @Nullable
    /* renamed from: q */
    public Rect m31612q() {
        AbstractC1002c cVar = this.f7285T;
        if (cVar == null) {
            return null;
        }
        return cVar.mo31459a(this);
    }

    /* renamed from: a */
    public void mo31595a(@Nullable TransitionPropagation vVar) {
        this.f7294n = vVar;
    }

    @Nullable
    /* renamed from: r */
    public TransitionPropagation m31611r() {
        return this.f7294n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo31575c(TransitionValues xVar) {
        String[] a;
        if (this.f7294n != null && !xVar.f7499a.isEmpty() && (a = this.f7294n.mo31396a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!xVar.f7499a.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f7294n.mo31394a(xVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Transition mo31577c(ViewGroup viewGroup) {
        this.f7279N = viewGroup;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo31565d(boolean z) {
        this.f7292l = z;
    }

    public String toString() {
        return mo31573c("");
    }

    /* renamed from: s */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f7284S = new ArrayList<>();
            transition.f7274H = new TransitionValuesMaps();
            transition.f7275I = new TransitionValuesMaps();
            transition.f7277K = null;
            transition.f7278L = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @NonNull
    /* renamed from: t */
    public String m31610t() {
        return this.f7295v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String mo31573c(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f7288h != -1) {
            str2 = str2 + "dur(" + this.f7288h + ") ";
        }
        if (this.f7296w != -1) {
            str2 = str2 + "dly(" + this.f7296w + ") ";
        }
        if (this.f7297x != null) {
            str2 = str2 + "interp(" + this.f7297x + ") ";
        }
        if (this.f7289i.size() <= 0 && this.f7290j.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f7289i.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f7289i.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f7289i.get(i);
            }
            str3 = str4;
        }
        if (this.f7290j.size() > 0) {
            for (int i2 = 0; i2 < this.f7290j.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f7290j.get(i2);
            }
        }
        return str3 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Transition$a */
    /* loaded from: classes.dex */
    public static class C1000a {

        /* renamed from: a */
        View f7303a;

        /* renamed from: b */
        String f7304b;

        /* renamed from: c */
        TransitionValues f7305c;

        /* renamed from: d */
        WindowIdImpl f7306d;

        /* renamed from: e */
        Transition f7307e;

        C1000a(View view, String str, Transition transition, WindowIdImpl arVar, TransitionValues xVar) {
            this.f7303a = view;
            this.f7304b = str;
            this.f7305c = xVar;
            this.f7306d = arVar;
            this.f7307e = transition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Transition$b */
    /* loaded from: classes.dex */
    public static class C1001b {
        private C1001b() {
        }

        /* renamed from: a */
        static <T> ArrayList<T> m31608a(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        /* renamed from: b */
        static <T> ArrayList<T> m31607b(ArrayList<T> arrayList, T t) {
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
