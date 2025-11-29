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
    private static final String f8639a = "Transition";

    /* renamed from: b */
    private static final int f8640b = 1;

    /* renamed from: c */
    static final boolean f8641c = false;

    /* renamed from: d */
    public static final int f8642d = 1;

    /* renamed from: e */
    public static final int f8643e = 2;

    /* renamed from: f */
    public static final int f8644f = 3;

    /* renamed from: g */
    public static final int f8645g = 4;

    /* renamed from: o */
    private static final int f8646o = 4;

    /* renamed from: p */
    private static final String f8647p = "instance";

    /* renamed from: q */
    private static final String f8648q = "name";

    /* renamed from: r */
    private static final String f8649r = "id";

    /* renamed from: s */
    private static final String f8650s = "itemId";

    /* renamed from: K */
    private ArrayList<TransitionValues> f8663K;

    /* renamed from: L */
    private ArrayList<TransitionValues> f8664L;

    /* renamed from: T */
    private AbstractC1163c f8671T;

    /* renamed from: U */
    private ArrayMap<String, String> f8672U;

    /* renamed from: n */
    TransitionPropagation f8680n;

    /* renamed from: t */
    private static final int[] f8651t = {2, 1, 3, 4};

    /* renamed from: u */
    private static final PathMotion f8652u = new PathMotion() { // from class: androidx.transition.Transition.1
        @Override // androidx.transition.PathMotion
        /* renamed from: a */
        public Path mo35595a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };

    /* renamed from: M */
    private static ThreadLocal<ArrayMap<Animator, C1161a>> f8638M = new ThreadLocal<>();

    /* renamed from: v */
    private String f8681v = getClass().getName();

    /* renamed from: w */
    private long f8682w = -1;

    /* renamed from: h */
    long f8674h = -1;

    /* renamed from: x */
    private TimeInterpolator f8683x = null;

    /* renamed from: i */
    ArrayList<Integer> f8675i = new ArrayList<>();

    /* renamed from: j */
    ArrayList<View> f8676j = new ArrayList<>();

    /* renamed from: y */
    private ArrayList<String> f8684y = null;

    /* renamed from: z */
    private ArrayList<Class> f8685z = null;

    /* renamed from: A */
    private ArrayList<Integer> f8653A = null;

    /* renamed from: B */
    private ArrayList<View> f8654B = null;

    /* renamed from: C */
    private ArrayList<Class> f8655C = null;

    /* renamed from: D */
    private ArrayList<String> f8656D = null;

    /* renamed from: E */
    private ArrayList<Integer> f8657E = null;

    /* renamed from: F */
    private ArrayList<View> f8658F = null;

    /* renamed from: G */
    private ArrayList<Class> f8659G = null;

    /* renamed from: H */
    private TransitionValuesMaps f8660H = new TransitionValuesMaps();

    /* renamed from: I */
    private TransitionValuesMaps f8661I = new TransitionValuesMaps();

    /* renamed from: k */
    TransitionSet f8677k = null;

    /* renamed from: J */
    private int[] f8662J = f8651t;

    /* renamed from: N */
    private ViewGroup f8665N = null;

    /* renamed from: l */
    boolean f8678l = false;

    /* renamed from: m */
    ArrayList<Animator> f8679m = new ArrayList<>();

    /* renamed from: O */
    private int f8666O = 0;

    /* renamed from: P */
    private boolean f8667P = false;

    /* renamed from: Q */
    private boolean f8668Q = false;

    /* renamed from: R */
    private ArrayList<AbstractC1164d> f8669R = null;

    /* renamed from: S */
    private ArrayList<Animator> f8670S = new ArrayList<>();

    /* renamed from: V */
    private PathMotion f8673V = f8652u;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface MatchOrder {
    }

    /* renamed from: androidx.transition.Transition$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1163c {
        /* renamed from: a */
        public abstract Rect mo35445a(@NonNull Transition transition);
    }

    /* renamed from: androidx.transition.Transition$d */
    /* loaded from: classes.dex */
    public interface AbstractC1164d {
        /* renamed from: a */
        void mo35400a(@NonNull Transition transition);

        /* renamed from: b */
        void mo6274b(@NonNull Transition transition);

        /* renamed from: c */
        void mo35399c(@NonNull Transition transition);

        /* renamed from: d */
        void mo35398d(@NonNull Transition transition);

        /* renamed from: e */
        void mo35397e(@NonNull Transition transition);
    }

    /* renamed from: a */
    private static boolean m35638a(int i) {
        return i >= 1 && i <= 4;
    }

    @Nullable
    /* renamed from: a */
    public Animator mo17226a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo17225a(@NonNull TransitionValues xVar);

    @Nullable
    /* renamed from: a */
    public String[] mo35540a() {
        return null;
    }

    /* renamed from: b */
    public abstract void mo17224b(@NonNull TransitionValues xVar);

    public Transition() {
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8832c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long a = TypedArrayUtils.m39584a(obtainStyledAttributes, (XmlPullParser) xmlResourceParser, "duration", 1, -1);
        if (a >= 0) {
            mo35590a(a);
        }
        long a2 = TypedArrayUtils.m39584a(obtainStyledAttributes, (XmlPullParser) xmlResourceParser, "startDelay", 2, -1);
        if (a2 > 0) {
            mo35574b(a2);
        }
        int c = TypedArrayUtils.m39575c(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (c > 0) {
            mo35589a(AnimationUtils.loadInterpolator(context, c));
        }
        String a3 = TypedArrayUtils.m39586a(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (a3 != null) {
            m35622a(m35610d(a3));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static int[] m35610d(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if (f8647p.equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f8650s.equalsIgnoreCase(trim)) {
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
    public Transition mo35590a(long j) {
        this.f8674h = j;
        return this;
    }

    /* renamed from: d */
    public long m35612d() {
        return this.f8674h;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo35574b(long j) {
        this.f8682w = j;
        return this;
    }

    /* renamed from: e */
    public long m35609e() {
        return this.f8682w;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo35589a(@Nullable TimeInterpolator timeInterpolator) {
        this.f8683x = timeInterpolator;
        return this;
    }

    @Nullable
    /* renamed from: f */
    public TimeInterpolator m35607f() {
        return this.f8683x;
    }

    /* renamed from: a */
    public void m35622a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f8662J = f8651t;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!m35638a(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            } else if (m35621a(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.f8662J = (int[]) iArr.clone();
    }

    /* renamed from: a */
    private static boolean m35621a(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m35633a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2) {
        TransitionValues remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View b = aVar.m42201b(size);
            if (!(b == null || !m35618b(b) || (remove = aVar2.remove(b)) == null || remove.f8886b == null || !m35618b(remove.f8886b))) {
                this.f8663K.add(aVar.mo27354d(size));
                this.f8664L.add(remove);
            }
        }
    }

    /* renamed from: a */
    private void m35630a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, LongSparseArray<View> fVar, LongSparseArray<View> fVar2) {
        View a;
        int b = fVar.m42259b();
        for (int i = 0; i < b; i++) {
            View c = fVar.m42253c(i);
            if (c != null && m35618b(c) && (a = fVar2.m42264a(fVar.m42258b(i))) != null && m35618b(a)) {
                TransitionValues xVar = aVar.get(c);
                TransitionValues xVar2 = aVar2.get(a);
                if (!(xVar == null || xVar2 == null)) {
                    this.f8663K.add(xVar);
                    this.f8664L.add(xVar2);
                    aVar.remove(c);
                    aVar2.remove(a);
                }
            }
        }
    }

    /* renamed from: a */
    private void m35632a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m35618b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m35618b(view)) {
                TransitionValues xVar = aVar.get(valueAt);
                TransitionValues xVar2 = aVar2.get(view);
                if (!(xVar == null || xVar2 == null)) {
                    this.f8663K.add(xVar);
                    this.f8664L.add(xVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m35631a(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2, ArrayMap<String, View> aVar3, ArrayMap<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View c = aVar3.m42199c(i);
            if (c != null && m35618b(c) && (view = aVar4.get(aVar3.m42201b(i))) != null && m35618b(view)) {
                TransitionValues xVar = aVar.get(c);
                TransitionValues xVar2 = aVar2.get(view);
                if (!(xVar == null || xVar2 == null)) {
                    this.f8663K.add(xVar);
                    this.f8664L.add(xVar2);
                    aVar.remove(c);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    private void m35616b(ArrayMap<View, TransitionValues> aVar, ArrayMap<View, TransitionValues> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            TransitionValues c = aVar.m42199c(i);
            if (m35618b(c.f8886b)) {
                this.f8663K.add(c);
                this.f8664L.add(null);
            }
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            TransitionValues c2 = aVar2.m42199c(i2);
            if (m35618b(c2.f8886b)) {
                this.f8664L.add(c2);
                this.f8663K.add(null);
            }
        }
    }

    /* renamed from: a */
    private void m35627a(TransitionValuesMaps yVar, TransitionValuesMaps yVar2) {
        ArrayMap<View, TransitionValues> aVar = new ArrayMap<>(yVar.f8888a);
        ArrayMap<View, TransitionValues> aVar2 = new ArrayMap<>(yVar2.f8888a);
        int i = 0;
        while (true) {
            int[] iArr = this.f8662J;
            if (i < iArr.length) {
                switch (iArr[i]) {
                    case 1:
                        m35633a(aVar, aVar2);
                        break;
                    case 2:
                        m35631a(aVar, aVar2, yVar.f8891d, yVar2.f8891d);
                        break;
                    case 3:
                        m35632a(aVar, aVar2, yVar.f8889b, yVar2.f8889b);
                        break;
                    case 4:
                        m35630a(aVar, aVar2, yVar.f8890c, yVar2.f8890c);
                        break;
                }
                i++;
            } else {
                m35616b(aVar, aVar2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void mo35586a(ViewGroup viewGroup, TransitionValuesMaps yVar, TransitionValuesMaps yVar2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        int i;
        View view;
        Animator animator;
        TransitionValues xVar;
        ArrayMap<Animator, C1161a> b = m35620b();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            TransitionValues xVar2 = arrayList.get(i2);
            TransitionValues xVar3 = arrayList2.get(i2);
            if (xVar2 != null && !xVar2.f8887c.contains(this)) {
                xVar2 = null;
            }
            if (xVar3 != null && !xVar3.f8887c.contains(this)) {
                xVar3 = null;
            }
            if (xVar2 == null && xVar3 == null) {
                size = size;
                i = i2;
            } else if (xVar2 == null || xVar3 == null || mo35537a(xVar2, xVar3)) {
                Animator a = mo17226a(viewGroup, xVar2, xVar3);
                if (a != null) {
                    if (xVar3 != null) {
                        view = xVar3.f8886b;
                        String[] a2 = mo35540a();
                        if (view == null || a2 == null || a2.length <= 0) {
                            size = size;
                            i = i2;
                            animator = a;
                            xVar = null;
                        } else {
                            xVar = new TransitionValues();
                            xVar.f8886b = view;
                            size = size;
                            TransitionValues xVar4 = yVar2.f8888a.get(view);
                            if (xVar4 != null) {
                                int i3 = 0;
                                while (i3 < a2.length) {
                                    xVar.f8885a.put(a2[i3], xVar4.f8885a.get(a2[i3]));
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
                                C1161a aVar = b.get(b.m42201b(i4));
                                if (aVar.f8691c != null && aVar.f8689a == view && aVar.f8690b.equals(m35596t()) && aVar.f8691c.equals(xVar)) {
                                    animator = null;
                                    break;
                                }
                                i4++;
                            }
                        }
                    } else {
                        size = size;
                        i = i2;
                        view = xVar2.f8886b;
                        animator = a;
                        xVar = null;
                    }
                    if (animator != null) {
                        TransitionPropagation vVar = this.f8680n;
                        if (vVar != null) {
                            long a3 = vVar.mo35381a(viewGroup, this, xVar2, xVar3);
                            sparseIntArray.put(this.f8670S.size(), (int) a3);
                            j = Math.min(a3, j);
                        } else {
                            j = j;
                        }
                        b.put(animator, new C1161a(view, m35596t(), this, C1175aj.m35493b(viewGroup), xVar));
                        this.f8670S.add(animator);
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
                Animator animator2 = this.f8670S.get(sparseIntArray.keyAt(i5));
                animator2.setStartDelay((sparseIntArray.valueAt(i5) - j) + animator2.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m35618b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f8653A;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f8654B;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.f8655C;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f8655C.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (!(this.f8656D == null || ViewCompat.m39100R(view) == null || !this.f8656D.contains(ViewCompat.m39100R(view)))) {
            return false;
        }
        if ((this.f8675i.size() == 0 && this.f8676j.size() == 0 && (((arrayList = this.f8685z) == null || arrayList.isEmpty()) && ((arrayList2 = this.f8684y) == null || arrayList2.isEmpty()))) || this.f8675i.contains(Integer.valueOf(id)) || this.f8676j.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f8684y;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.m39100R(view))) {
            return true;
        }
        if (this.f8685z != null) {
            for (int i2 = 0; i2 < this.f8685z.size(); i2++) {
                if (this.f8685z.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static ArrayMap<Animator, C1161a> m35620b() {
        ArrayMap<Animator, C1161a> aVar = f8638M.get();
        if (aVar != null) {
            return aVar;
        }
        ArrayMap<Animator, C1161a> aVar2 = new ArrayMap<>();
        f8638M.set(aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public void mo35545g() {
        m35602l();
        ArrayMap<Animator, C1161a> b = m35620b();
        Iterator<Animator> it = this.f8670S.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (b.containsKey(next)) {
                m35602l();
                m35636a(next, b);
            }
        }
        this.f8670S.clear();
        m35601m();
    }

    /* renamed from: a */
    private void m35636a(Animator animator, final ArrayMap<Animator, C1161a> aVar) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f8679m.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    aVar.remove(animator2);
                    Transition.this.f8679m.remove(animator2);
                }
            });
            m35637a(animator);
        }
    }

    @NonNull
    /* renamed from: c */
    public Transition mo35564c(@NonNull View view) {
        this.f8676j.add(view);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo35575b(@IdRes int i) {
        if (i != 0) {
            this.f8675i.add(Integer.valueOf(i));
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo35578a(@NonNull String str) {
        if (this.f8684y == null) {
            this.f8684y = new ArrayList<>();
        }
        this.f8684y.add(str);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo35580a(@NonNull Class cls) {
        if (this.f8685z == null) {
            this.f8685z = new ArrayList<>();
        }
        this.f8685z.add(cls);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public Transition mo35556d(@NonNull View view) {
        this.f8676j.remove(view);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public Transition mo35566c(@IdRes int i) {
        if (i != 0) {
            this.f8675i.remove(Integer.valueOf(i));
        }
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo35568b(@NonNull String str) {
        ArrayList<String> arrayList = this.f8684y;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo35569b(@NonNull Class cls) {
        ArrayList<Class> arrayList = this.f8685z;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    /* renamed from: a */
    private static <T> ArrayList<T> m35623a(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return C1162b.m35594a(arrayList, t);
        }
        return C1162b.m35593b(arrayList, t);
    }

    @NonNull
    /* renamed from: a */
    public Transition mo35587a(@NonNull View view, boolean z) {
        this.f8654B = m35625a(this.f8654B, view, z);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo35591a(@IdRes int i, boolean z) {
        this.f8653A = m35626a(this.f8653A, i, z);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo35577a(@NonNull String str, boolean z) {
        this.f8656D = m35623a(this.f8656D, str, z);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition m35617b(@NonNull View view, boolean z) {
        this.f8658F = m35625a(this.f8658F, view, z);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition m35619b(@IdRes int i, boolean z) {
        this.f8657E = m35626a(this.f8657E, i, z);
        return this;
    }

    /* renamed from: a */
    private ArrayList<Integer> m35626a(ArrayList<Integer> arrayList, int i, boolean z) {
        if (i <= 0) {
            return arrayList;
        }
        if (z) {
            return C1162b.m35594a(arrayList, Integer.valueOf(i));
        }
        return C1162b.m35593b(arrayList, Integer.valueOf(i));
    }

    /* renamed from: a */
    private ArrayList<View> m35625a(ArrayList<View> arrayList, View view, boolean z) {
        if (view == null) {
            return arrayList;
        }
        if (z) {
            return C1162b.m35594a(arrayList, view);
        }
        return C1162b.m35593b(arrayList, view);
    }

    @NonNull
    /* renamed from: a */
    public Transition mo35579a(@NonNull Class cls, boolean z) {
        this.f8655C = m35624a(this.f8655C, cls, z);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition m35615b(@NonNull Class cls, boolean z) {
        this.f8659G = m35624a(this.f8659G, cls, z);
        return this;
    }

    /* renamed from: a */
    private ArrayList<Class> m35624a(ArrayList<Class> arrayList, Class cls, boolean z) {
        if (cls == null) {
            return arrayList;
        }
        if (z) {
            return C1162b.m35594a(arrayList, cls);
        }
        return C1162b.m35593b(arrayList, cls);
    }

    @NonNull
    /* renamed from: h */
    public List<Integer> m35606h() {
        return this.f8675i;
    }

    @NonNull
    /* renamed from: i */
    public List<View> m35605i() {
        return this.f8676j;
    }

    @Nullable
    /* renamed from: j */
    public List<String> m35604j() {
        return this.f8684y;
    }

    @Nullable
    /* renamed from: k */
    public List<Class> m35603k() {
        return this.f8685z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35634a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> aVar;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        m35613c(z);
        if ((this.f8675i.size() > 0 || this.f8676j.size() > 0) && (((arrayList = this.f8684y) == null || arrayList.isEmpty()) && ((arrayList2 = this.f8685z) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f8675i.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f8675i.get(i).intValue());
                if (findViewById != null) {
                    TransitionValues xVar = new TransitionValues();
                    xVar.f8886b = findViewById;
                    if (z) {
                        mo17225a(xVar);
                    } else {
                        mo17224b(xVar);
                    }
                    xVar.f8887c.add(this);
                    mo35561c(xVar);
                    if (z) {
                        m35628a(this.f8660H, findViewById, xVar);
                    } else {
                        m35628a(this.f8661I, findViewById, xVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f8676j.size(); i2++) {
                View view = this.f8676j.get(i2);
                TransitionValues xVar2 = new TransitionValues();
                xVar2.f8886b = view;
                if (z) {
                    mo17225a(xVar2);
                } else {
                    mo17224b(xVar2);
                }
                xVar2.f8887c.add(this);
                mo35561c(xVar2);
                if (z) {
                    m35628a(this.f8660H, view, xVar2);
                } else {
                    m35628a(this.f8661I, view, xVar2);
                }
            }
        } else {
            m35608e(viewGroup, z);
        }
        if (!(z || (aVar = this.f8672U) == null)) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f8660H.f8891d.remove(this.f8672U.m42201b(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f8660H.f8891d.put(this.f8672U.m42199c(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m35628a(TransitionValuesMaps yVar, View view, TransitionValues xVar) {
        yVar.f8888a.put(view, xVar);
        int id = view.getId();
        if (id >= 0) {
            if (yVar.f8889b.indexOfKey(id) >= 0) {
                yVar.f8889b.put(id, null);
            } else {
                yVar.f8889b.put(id, view);
            }
        }
        String R = ViewCompat.m39100R(view);
        if (R != null) {
            if (yVar.f8891d.containsKey(R)) {
                yVar.f8891d.put(R, null);
            } else {
                yVar.f8891d.put(R, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (yVar.f8890c.m42249d(itemIdAtPosition) >= 0) {
                    View a = yVar.f8890c.m42264a(itemIdAtPosition);
                    if (a != null) {
                        ViewCompat.m39046a(a, false);
                        yVar.f8890c.m42248d(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.m39046a(view, true);
                yVar.f8890c.m42248d(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m35613c(boolean z) {
        if (z) {
            this.f8660H.f8888a.clear();
            this.f8660H.f8889b.clear();
            this.f8660H.f8890c.m42250d();
            return;
        }
        this.f8661I.f8888a.clear();
        this.f8661I.f8889b.clear();
        this.f8661I.f8890c.m42250d();
    }

    /* renamed from: e */
    private void m35608e(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f8653A;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f8654B;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.f8655C;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f8655C.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        TransitionValues xVar = new TransitionValues();
                        xVar.f8886b = view;
                        if (z) {
                            mo17225a(xVar);
                        } else {
                            mo17224b(xVar);
                        }
                        xVar.f8887c.add(this);
                        mo35561c(xVar);
                        if (z) {
                            m35628a(this.f8660H, view, xVar);
                        } else {
                            m35628a(this.f8661I, view, xVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f8657E;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f8658F;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.f8659G;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f8659G.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m35608e(viewGroup.getChildAt(i3), z);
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
    public TransitionValues m35614c(@NonNull View view, boolean z) {
        TransitionSet transitionSet = this.f8677k;
        if (transitionSet != null) {
            return transitionSet.m35614c(view, z);
        }
        return (z ? this.f8660H : this.f8661I).f8888a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public TransitionValues m35611d(View view, boolean z) {
        TransitionSet transitionSet = this.f8677k;
        if (transitionSet != null) {
            return transitionSet.m35611d(view, z);
        }
        ArrayList<TransitionValues> arrayList = z ? this.f8663K : this.f8664L;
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
            if (xVar.f8886b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f8664L : this.f8663K).get(i);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: e */
    public void mo35549e(View view) {
        if (!this.f8668Q) {
            ArrayMap<Animator, C1161a> b = m35620b();
            int size = b.size();
            WindowIdImpl b2 = C1175aj.m35493b(view);
            for (int i = size - 1; i >= 0; i--) {
                C1161a c = b.m42199c(i);
                if (c.f8689a != null && b2.equals(c.f8692d)) {
                    AnimatorUtils.m35527a(b.m42201b(i));
                }
            }
            ArrayList<AbstractC1164d> arrayList = this.f8669R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f8669R.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC1164d) arrayList2.get(i2)).mo35399c(this);
                }
            }
            this.f8667P = true;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public void mo35546f(View view) {
        if (this.f8667P) {
            if (!this.f8668Q) {
                ArrayMap<Animator, C1161a> b = m35620b();
                int size = b.size();
                WindowIdImpl b2 = C1175aj.m35493b(view);
                for (int i = size - 1; i >= 0; i--) {
                    C1161a c = b.m42199c(i);
                    if (c.f8689a != null && b2.equals(c.f8692d)) {
                        AnimatorUtils.m35525b(b.m42201b(i));
                    }
                }
                ArrayList<AbstractC1164d> arrayList = this.f8669R;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f8669R.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC1164d) arrayList2.get(i2)).mo35398d(this);
                    }
                }
            }
            this.f8667P = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m35635a(ViewGroup viewGroup) {
        C1161a aVar;
        this.f8663K = new ArrayList<>();
        this.f8664L = new ArrayList<>();
        m35627a(this.f8660H, this.f8661I);
        ArrayMap<Animator, C1161a> b = m35620b();
        int size = b.size();
        WindowIdImpl b2 = C1175aj.m35493b(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator b3 = b.m42201b(i);
            if (!(b3 == null || (aVar = b.get(b3)) == null || aVar.f8689a == null || !b2.equals(aVar.f8692d))) {
                TransitionValues xVar = aVar.f8691c;
                View view = aVar.f8689a;
                TransitionValues c = m35614c(view, true);
                TransitionValues d = m35611d(view, true);
                if (!(c == null && d == null) && aVar.f8693e.mo35537a(xVar, d)) {
                    if (b3.isRunning() || b3.isStarted()) {
                        b3.cancel();
                    } else {
                        b.remove(b3);
                    }
                }
            }
        }
        mo35586a(viewGroup, this.f8660H, this.f8661I, this.f8663K, this.f8664L);
        mo35545g();
    }

    /* renamed from: a */
    public boolean mo35537a(@Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        if (xVar == null || xVar2 == null) {
            return false;
        }
        String[] a = mo35540a();
        if (a != null) {
            for (String str : a) {
                if (m35629a(xVar, xVar2, str)) {
                    return true;
                }
            }
            return false;
        }
        for (String str2 : xVar.f8885a.keySet()) {
            if (m35629a(xVar, xVar2, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m35629a(TransitionValues xVar, TransitionValues xVar2, String str) {
        Object obj = xVar.f8885a.get(str);
        Object obj2 = xVar2.f8885a.get(str);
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
    protected void m35637a(Animator animator) {
        if (animator == null) {
            m35601m();
            return;
        }
        if (m35612d() >= 0) {
            animator.setDuration(m35612d());
        }
        if (m35609e() >= 0) {
            animator.setStartDelay(m35609e());
        }
        if (m35607f() != null) {
            animator.setInterpolator(m35607f());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m35601m();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: l */
    public void m35602l() {
        if (this.f8666O == 0) {
            ArrayList<AbstractC1164d> arrayList = this.f8669R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f8669R.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC1164d) arrayList2.get(i)).mo35397e(this);
                }
            }
            this.f8668Q = false;
        }
        this.f8666O++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public void m35601m() {
        this.f8666O--;
        if (this.f8666O == 0) {
            ArrayList<AbstractC1164d> arrayList = this.f8669R;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f8669R.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC1164d) arrayList2.get(i)).mo6274b(this);
                }
            }
            for (int i2 = 0; i2 < this.f8660H.f8890c.m42259b(); i2++) {
                View c = this.f8660H.f8890c.m42253c(i2);
                if (c != null) {
                    ViewCompat.m39046a(c, false);
                }
            }
            for (int i3 = 0; i3 < this.f8661I.f8890c.m42259b(); i3++) {
                View c2 = this.f8661I.f8890c.m42253c(i3);
                if (c2 != null) {
                    ViewCompat.m39046a(c2, false);
                }
            }
            this.f8668Q = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public void mo35572b(ViewGroup viewGroup) {
        ArrayMap<Animator, C1161a> b = m35620b();
        int size = b.size();
        if (viewGroup != null) {
            WindowIdImpl b2 = C1175aj.m35493b(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                C1161a c = b.m42199c(i);
                if (!(c.f8689a == null || b2 == null || !b2.equals(c.f8692d))) {
                    b.m42201b(i).end();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: n */
    public void mo35543n() {
        for (int size = this.f8679m.size() - 1; size >= 0; size--) {
            this.f8679m.get(size).cancel();
        }
        ArrayList<AbstractC1164d> arrayList = this.f8669R;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f8669R.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((AbstractC1164d) arrayList2.get(i)).mo35400a(this);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public Transition mo35583a(@NonNull AbstractC1164d dVar) {
        if (this.f8669R == null) {
            this.f8669R = new ArrayList<>();
        }
        this.f8669R.add(dVar);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public Transition mo35571b(@NonNull AbstractC1164d dVar) {
        ArrayList<AbstractC1164d> arrayList = this.f8669R;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.f8669R.size() == 0) {
            this.f8669R = null;
        }
        return this;
    }

    /* renamed from: a */
    public void mo35585a(@Nullable PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f8673V = f8652u;
        } else {
            this.f8673V = pathMotion;
        }
    }

    @NonNull
    /* renamed from: o */
    public PathMotion m35600o() {
        return this.f8673V;
    }

    /* renamed from: a */
    public void mo35584a(@Nullable AbstractC1163c cVar) {
        this.f8671T = cVar;
    }

    @Nullable
    /* renamed from: p */
    public AbstractC1163c m35599p() {
        return this.f8671T;
    }

    @Nullable
    /* renamed from: q */
    public Rect m35598q() {
        AbstractC1163c cVar = this.f8671T;
        if (cVar == null) {
            return null;
        }
        return cVar.mo35445a(this);
    }

    /* renamed from: a */
    public void mo35581a(@Nullable TransitionPropagation vVar) {
        this.f8680n = vVar;
    }

    @Nullable
    /* renamed from: r */
    public TransitionPropagation m35597r() {
        return this.f8680n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo35561c(TransitionValues xVar) {
        String[] a;
        if (this.f8680n != null && !xVar.f8885a.isEmpty() && (a = this.f8680n.mo35382a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!xVar.f8885a.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f8680n.mo35380a(xVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Transition mo35563c(ViewGroup viewGroup) {
        this.f8665N = viewGroup;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo35551d(boolean z) {
        this.f8678l = z;
    }

    public String toString() {
        return mo35559c("");
    }

    /* renamed from: s */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f8670S = new ArrayList<>();
            transition.f8660H = new TransitionValuesMaps();
            transition.f8661I = new TransitionValuesMaps();
            transition.f8663K = null;
            transition.f8664L = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @NonNull
    /* renamed from: t */
    public String m35596t() {
        return this.f8681v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String mo35559c(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f8674h != -1) {
            str2 = str2 + "dur(" + this.f8674h + ") ";
        }
        if (this.f8682w != -1) {
            str2 = str2 + "dly(" + this.f8682w + ") ";
        }
        if (this.f8683x != null) {
            str2 = str2 + "interp(" + this.f8683x + ") ";
        }
        if (this.f8675i.size() <= 0 && this.f8676j.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f8675i.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f8675i.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f8675i.get(i);
            }
            str3 = str4;
        }
        if (this.f8676j.size() > 0) {
            for (int i2 = 0; i2 < this.f8676j.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f8676j.get(i2);
            }
        }
        return str3 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Transition$a */
    /* loaded from: classes.dex */
    public static class C1161a {

        /* renamed from: a */
        View f8689a;

        /* renamed from: b */
        String f8690b;

        /* renamed from: c */
        TransitionValues f8691c;

        /* renamed from: d */
        WindowIdImpl f8692d;

        /* renamed from: e */
        Transition f8693e;

        C1161a(View view, String str, Transition transition, WindowIdImpl arVar, TransitionValues xVar) {
            this.f8689a = view;
            this.f8690b = str;
            this.f8691c = xVar;
            this.f8692d = arVar;
            this.f8693e = transition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.transition.Transition$b */
    /* loaded from: classes.dex */
    public static class C1162b {
        private C1162b() {
        }

        /* renamed from: a */
        static <T> ArrayList<T> m35594a(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        /* renamed from: b */
        static <T> ArrayList<T> m35593b(ArrayList<T> arrayList, T t) {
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
