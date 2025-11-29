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
import com.transitionseverywhere.utils.C6889a;
import com.transitionseverywhere.utils.C6912n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: M */
    private static final String f34526M = "viewName";

    /* renamed from: N */
    private static final String f34527N = "id";

    /* renamed from: O */
    private static final String f34528O = "itemId";

    /* renamed from: P */
    private static final int[] f34529P = {2, 1, 3, 4};

    /* renamed from: T */
    private static final ThreadLocal<ArrayMap<Animator, C6848a>> f34530T = new ThreadLocal<>();

    /* renamed from: a */
    private static final String f34531a = "Transition";

    /* renamed from: b */
    private static final int f34532b = 1;

    /* renamed from: c */
    private static final int f34533c = 4;

    /* renamed from: d */
    private static final String f34534d = "instance";

    /* renamed from: e */
    private static final String f34535e = "name";

    /* renamed from: f */
    protected static final boolean f34536f = false;

    /* renamed from: g */
    public static final int f34537g = 1;

    /* renamed from: h */
    public static final int f34538h = 2;

    /* renamed from: i */
    public static final int f34539i = 3;

    /* renamed from: j */
    public static final int f34540j = 4;

    /* renamed from: A */
    ArrayList<C6883n> f34541A;

    /* renamed from: B */
    ArrayList<C6883n> f34542B;

    /* renamed from: I */
    AbstractC6881l f34549I;

    /* renamed from: J */
    AbstractC6850c f34550J;

    /* renamed from: K */
    ArrayMap<String, String> f34551K;

    /* renamed from: Q */
    private String f34553Q = getClass().getName();

    /* renamed from: k */
    long f34558k = -1;

    /* renamed from: l */
    long f34559l = -1;

    /* renamed from: m */
    TimeInterpolator f34560m = null;

    /* renamed from: n */
    ArrayList<Integer> f34561n = new ArrayList<>();

    /* renamed from: o */
    ArrayList<View> f34562o = new ArrayList<>();

    /* renamed from: p */
    ArrayList<String> f34563p = null;

    /* renamed from: q */
    ArrayList<Class> f34564q = null;

    /* renamed from: r */
    ArrayList<Integer> f34565r = null;

    /* renamed from: s */
    ArrayList<View> f34566s = null;

    /* renamed from: t */
    ArrayList<Class> f34567t = null;

    /* renamed from: u */
    ArrayList<String> f34568u = null;

    /* renamed from: v */
    ArrayList<Integer> f34569v = null;

    /* renamed from: w */
    ArrayList<View> f34570w = null;

    /* renamed from: x */
    ArrayList<Class> f34571x = null;

    /* renamed from: R */
    private C6884o f34554R = new C6884o();

    /* renamed from: S */
    private C6884o f34555S = new C6884o();

    /* renamed from: y */
    TransitionSet f34572y = null;

    /* renamed from: z */
    int[] f34573z = f34529P;

    /* renamed from: C */
    ViewGroup f34543C = null;

    /* renamed from: D */
    boolean f34544D = false;

    /* renamed from: U */
    private ArrayList<Animator> f34556U = new ArrayList<>();

    /* renamed from: E */
    int f34545E = 0;

    /* renamed from: F */
    boolean f34546F = false;

    /* renamed from: V */
    private boolean f34557V = false;

    /* renamed from: G */
    ArrayList<AbstractC6851d> f34547G = null;

    /* renamed from: H */
    ArrayList<Animator> f34548H = new ArrayList<>();

    /* renamed from: L */
    PathMotion f34552L = PathMotion.f34508a;

    /* renamed from: com.transitionseverywhere.Transition$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6850c {
        /* renamed from: a */
        public abstract Rect m4662a(Transition transition);
    }

    /* renamed from: com.transitionseverywhere.Transition$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6851d {
        /* renamed from: a */
        void mo4500a(Transition transition);

        /* renamed from: b */
        void mo4499b(Transition transition);

        /* renamed from: c */
        void mo4498c(Transition transition);

        /* renamed from: d */
        void mo4497d(Transition transition);

        /* renamed from: e */
        void mo4496e(Transition transition);
    }

    /* renamed from: com.transitionseverywhere.Transition$e */
    /* loaded from: classes2.dex */
    public static class C6852e implements AbstractC6851d {
        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: a */
        public void mo4500a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: b */
        public void mo4499b(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: c */
        public void mo4498c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: d */
        public void mo4497d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC6851d
        /* renamed from: e */
        public void mo4496e(Transition transition) {
        }
    }

    /* renamed from: a */
    private static boolean m4709a(int i) {
        return i >= 1 && i <= 4;
    }

    /* renamed from: a */
    public Animator mo4555a(ViewGroup viewGroup, C6883n nVar, C6883n nVar2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo4554a(C6883n nVar);

    /* renamed from: a */
    public String[] mo4594a() {
        return null;
    }

    /* renamed from: b */
    public abstract void mo4553b(C6883n nVar);

    /* renamed from: c */
    public void mo4598c(int i, boolean z) {
    }

    public Transition() {
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.Transition);
        long j = obtainStyledAttributes.getInt(C6833R.styleable.Transition_duration, -1);
        if (j >= 0) {
            mo4659a(j);
        } else {
            long j2 = obtainStyledAttributes.getInt(C6833R.styleable.Transition_android_duration, -1);
            if (j2 >= 0) {
                mo4659a(j2);
            }
        }
        long j3 = obtainStyledAttributes.getInt(C6833R.styleable.Transition_startDelay, -1);
        if (j3 > 0) {
            mo4644b(j3);
        }
        int resourceId = obtainStyledAttributes.getResourceId(C6833R.styleable.Transition_interpolator, 0);
        if (resourceId > 0) {
            mo4658a(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            int resourceId2 = obtainStyledAttributes.getResourceId(C6833R.styleable.Transition_android_interpolator, 0);
            if (resourceId2 > 0) {
                mo4658a(AnimationUtils.loadInterpolator(context, resourceId2));
            }
        }
        String string = obtainStyledAttributes.getString(C6833R.styleable.Transition_matchOrder);
        if (string != null) {
            m4694a(m4683d(string));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static int[] m4683d(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if (f34534d.equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f34526M.equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f34528O.equalsIgnoreCase(trim)) {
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
    public Transition mo4659a(long j) {
        this.f34559l = j;
        return this;
    }

    /* renamed from: e */
    public long m4682e() {
        return this.f34559l;
    }

    /* renamed from: b */
    public Transition mo4644b(long j) {
        this.f34558k = j;
        return this;
    }

    /* renamed from: f */
    public long m4680f() {
        return this.f34558k;
    }

    /* renamed from: a */
    public Transition mo4658a(TimeInterpolator timeInterpolator) {
        this.f34560m = timeInterpolator;
        return this;
    }

    /* renamed from: g */
    public TimeInterpolator m4679g() {
        return this.f34560m;
    }

    /* renamed from: a */
    public Transition m4694a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f34573z = f34529P;
        } else {
            for (int i = 0; i < iArr.length; i++) {
                if (!m4709a(iArr[i])) {
                    throw new IllegalArgumentException("matches contains invalid value");
                } else if (m4693a(iArr, i)) {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
            this.f34573z = (int[]) iArr.clone();
        }
        return this;
    }

    /* renamed from: a */
    private static boolean m4693a(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m4703a(ArrayMap<View, C6883n> aVar, ArrayMap<View, C6883n> aVar2) {
        C6883n remove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View b = aVar.m42201b(size);
            if (!(b == null || !m4690b(b) || (remove = aVar2.remove(b)) == null || remove.f34726a == null || !m4690b(remove.f34726a))) {
                this.f34541A.add(aVar.mo27354d(size));
                this.f34542B.add(remove);
            }
        }
    }

    /* renamed from: a */
    private void m4700a(ArrayMap<View, C6883n> aVar, ArrayMap<View, C6883n> aVar2, LongSparseArray<View> fVar, LongSparseArray<View> fVar2) {
        View a;
        int b = fVar.m42259b();
        for (int i = 0; i < b; i++) {
            View c = fVar.m42253c(i);
            if (c != null && m4690b(c) && (a = fVar2.m42264a(fVar.m42258b(i))) != null && m4690b(a)) {
                C6883n nVar = aVar.get(c);
                C6883n nVar2 = aVar2.get(a);
                if (!(nVar == null || nVar2 == null)) {
                    this.f34541A.add(nVar);
                    this.f34542B.add(nVar2);
                    aVar.remove(c);
                    aVar2.remove(a);
                }
            }
        }
    }

    /* renamed from: a */
    private void m4702a(ArrayMap<View, C6883n> aVar, ArrayMap<View, C6883n> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m4690b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m4690b(view)) {
                C6883n nVar = aVar.get(valueAt);
                C6883n nVar2 = aVar2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.f34541A.add(nVar);
                    this.f34542B.add(nVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m4701a(ArrayMap<View, C6883n> aVar, ArrayMap<View, C6883n> aVar2, ArrayMap<String, View> aVar3, ArrayMap<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View c = aVar3.m42199c(i);
            if (c != null && m4690b(c) && (view = aVar4.get(aVar3.m42201b(i))) != null && m4690b(view)) {
                C6883n nVar = aVar.get(c);
                C6883n nVar2 = aVar2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.f34541A.add(nVar);
                    this.f34542B.add(nVar2);
                    aVar.remove(c);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    private void m4688b(ArrayMap<View, C6883n> aVar, ArrayMap<View, C6883n> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            this.f34541A.add(aVar.m42199c(i));
            this.f34542B.add(null);
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            this.f34542B.add(aVar2.m42199c(i2));
            this.f34541A.add(null);
        }
    }

    /* renamed from: a */
    private void m4696a(C6884o oVar, C6884o oVar2) {
        ArrayMap<View, C6883n> aVar = new ArrayMap<>(oVar.f34729a);
        ArrayMap<View, C6883n> aVar2 = new ArrayMap<>(oVar2.f34729a);
        int i = 0;
        while (true) {
            int[] iArr = this.f34573z;
            if (i < iArr.length) {
                switch (iArr[i]) {
                    case 1:
                        m4703a(aVar, aVar2);
                        break;
                    case 2:
                        m4701a(aVar, aVar2, oVar.f34732d, oVar2.f34732d);
                        break;
                    case 3:
                        m4702a(aVar, aVar2, oVar.f34730b, oVar2.f34730b);
                        break;
                    case 4:
                        m4700a(aVar, aVar2, oVar.f34731c, oVar2.f34731c);
                        break;
                }
                i++;
            } else {
                m4688b(aVar, aVar2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4655a(ViewGroup viewGroup, C6884o oVar, C6884o oVar2, ArrayList<C6883n> arrayList, ArrayList<C6883n> arrayList2) {
        int i;
        View view;
        Animator animator;
        C6883n nVar;
        ArrayMap<Animator, C6848a> b = m4692b();
        this.f34548H.size();
        SparseArray sparseArray = new SparseArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            C6883n nVar2 = arrayList.get(i2);
            C6883n nVar3 = arrayList2.get(i2);
            if (nVar2 != null && !nVar2.f34728c.contains(this)) {
                nVar2 = null;
            }
            if (nVar3 != null && !nVar3.f34728c.contains(this)) {
                nVar3 = null;
            }
            if (nVar2 == null && nVar3 == null) {
                size = size;
                i = i2;
            } else if (nVar2 == null || nVar3 == null || mo4603a(nVar2, nVar3)) {
                Animator a = mo4555a(viewGroup, nVar2, nVar3);
                if (a != null) {
                    if (nVar3 != null) {
                        view = nVar3.f34726a;
                        String[] a2 = mo4594a();
                        if (view == null || a2 == null || a2.length <= 0) {
                            size = size;
                            i = i2;
                            animator = a;
                            nVar = null;
                        } else {
                            nVar = new C6883n();
                            nVar.f34726a = view;
                            animator = a;
                            size = size;
                            C6883n nVar4 = oVar2.f34729a.get(view);
                            if (nVar4 != null) {
                                int i3 = 0;
                                while (i3 < a2.length) {
                                    nVar.f34727b.put(a2[i3], nVar4.f34727b.get(a2[i3]));
                                    i3++;
                                    i2 = i2;
                                    nVar4 = nVar4;
                                }
                                i = i2;
                            } else {
                                i = i2;
                            }
                            synchronized (f34530T) {
                                int size2 = b.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= size2) {
                                        break;
                                    }
                                    C6848a aVar = b.get(b.m42201b(i4));
                                    if (aVar.f34579c != null && aVar.f34577a == view && (((aVar.f34578b == null && m4665x() == null) || (aVar.f34578b != null && aVar.f34578b.equals(m4665x()))) && aVar.f34579c.equals(nVar))) {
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
                        view = nVar2.f34726a;
                        animator = a;
                        nVar = null;
                    }
                    if (animator != null) {
                        AbstractC6881l lVar = this.f34549I;
                        if (lVar != null) {
                            long a3 = lVar.mo4508a(viewGroup, this, nVar2, nVar3);
                            sparseArray.put(this.f34548H.size(), Long.valueOf(a3));
                            j = Math.min(a3, j);
                        } else {
                            j = j;
                        }
                        b.put(animator, new C6848a(view, m4665x(), this, C6912n.m4395f(viewGroup), nVar));
                        this.f34548H.add(animator);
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
                Animator animator2 = this.f34548H.get(sparseArray.keyAt(i5));
                animator2.setStartDelay((((Long) sparseArray.valueAt(i5)).longValue() - j) + animator2.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m4690b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        if (view == null) {
            return false;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f34565r;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f34566s;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.f34567t;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f34567t.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        String c = C6912n.m4399c(view);
        ArrayList<String> arrayList6 = this.f34568u;
        if (!(arrayList6 == null || c == null || !arrayList6.contains(c))) {
            return false;
        }
        if ((this.f34561n.size() == 0 && this.f34562o.size() == 0 && (((arrayList = this.f34564q) == null || arrayList.isEmpty()) && ((arrayList2 = this.f34563p) == null || arrayList2.isEmpty()))) || this.f34561n.contains(Integer.valueOf(id)) || this.f34562o.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList7 = this.f34563p;
        if (arrayList7 != null && arrayList7.contains(c)) {
            return true;
        }
        if (this.f34564q != null) {
            for (int i2 = 0; i2 < this.f34564q.size(); i2++) {
                if (this.f34564q.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static ArrayMap<Animator, C6848a> m4692b() {
        ArrayMap<Animator, C6848a> aVar = f34530T.get();
        if (aVar != null) {
            return aVar;
        }
        ArrayMap<Animator, C6848a> aVar2 = new ArrayMap<>();
        f34530T.set(aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo4609h() {
        m4673n();
        ArrayMap<Animator, C6848a> b = m4692b();
        Iterator<Animator> it = this.f34548H.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (b.containsKey(next)) {
                m4673n();
                m4707a(next, b);
            }
        }
        this.f34548H.clear();
        m4672o();
    }

    /* renamed from: a */
    private void m4707a(Animator animator, final ArrayMap<Animator, C6848a> aVar) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.Transition.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f34556U.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    aVar.remove(animator2);
                    Transition.this.f34556U.remove(animator2);
                }
            });
            m4708a(animator);
        }
    }

    /* renamed from: c */
    public Transition mo4633c(int i) {
        if (i > 0) {
            this.f34561n.add(Integer.valueOf(i));
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4648a(String str) {
        if (str != null) {
            if (this.f34563p == null) {
                this.f34563p = new ArrayList<>();
            }
            this.f34563p.add(str);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4650a(Class cls) {
        if (cls != null) {
            if (this.f34564q == null) {
                this.f34564q = new ArrayList<>();
            }
            this.f34564q.add(cls);
        }
        return this;
    }

    /* renamed from: b */
    public Transition mo4635b(String str) {
        ArrayList<String> arrayList;
        if (!(str == null || (arrayList = this.f34563p) == null)) {
            arrayList.remove(str);
        }
        return this;
    }

    /* renamed from: d */
    public Transition mo4623d(int i) {
        if (i > 0) {
            this.f34561n.remove(Integer.valueOf(i));
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4660a(int i, boolean z) {
        if (i >= 0) {
            this.f34565r = m4695a(this.f34565r, Integer.valueOf(i), z);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4647a(String str, boolean z) {
        this.f34568u = m4695a(this.f34568u, str, z);
        return this;
    }

    /* renamed from: b */
    public Transition m4691b(int i, boolean z) {
        if (i >= 0) {
            this.f34569v = m4695a(this.f34569v, Integer.valueOf(i), z);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4656a(View view, boolean z) {
        this.f34566s = m4695a(this.f34566s, view, z);
        return this;
    }

    /* renamed from: b */
    public Transition m4689b(View view, boolean z) {
        this.f34570w = m4695a(this.f34570w, view, z);
        return this;
    }

    /* renamed from: a */
    private static <T> ArrayList<T> m4695a(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return C6849b.m4664a(arrayList, t);
        }
        return C6849b.m4663b(arrayList, t);
    }

    /* renamed from: a */
    public Transition mo4649a(Class cls, boolean z) {
        this.f34567t = m4695a(this.f34567t, cls, z);
        return this;
    }

    /* renamed from: b */
    public Transition m4687b(Class cls, boolean z) {
        this.f34571x = m4695a(this.f34571x, cls, z);
        return this;
    }

    /* renamed from: c */
    public Transition mo4631c(View view) {
        this.f34562o.add(view);
        return this;
    }

    /* renamed from: d */
    public Transition mo4621d(View view) {
        if (view != null) {
            this.f34562o.remove(view);
        }
        return this;
    }

    /* renamed from: b */
    public Transition mo4636b(Class cls) {
        if (cls != null) {
            this.f34564q.remove(cls);
        }
        return this;
    }

    /* renamed from: i */
    public List<Integer> m4678i() {
        return this.f34561n;
    }

    /* renamed from: j */
    public List<View> m4677j() {
        return this.f34562o;
    }

    /* renamed from: k */
    public List<String> m4676k() {
        return this.f34563p;
    }

    /* renamed from: l */
    public List<String> m4675l() {
        return this.f34563p;
    }

    /* renamed from: m */
    public List<Class> m4674m() {
        return this.f34564q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m4705a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> aVar;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        m4685c(z);
        if ((this.f34561n.size() > 0 || this.f34562o.size() > 0) && (((arrayList = this.f34563p) == null || arrayList.isEmpty()) && ((arrayList2 = this.f34564q) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f34561n.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f34561n.get(i).intValue());
                if (findViewById != null) {
                    C6883n nVar = new C6883n();
                    nVar.f34726a = findViewById;
                    if (z) {
                        mo4554a(nVar);
                    } else {
                        mo4553b(nVar);
                    }
                    nVar.f34728c.add(this);
                    mo4627c(nVar);
                    if (z) {
                        m4697a(this.f34554R, findViewById, nVar);
                    } else {
                        m4697a(this.f34555S, findViewById, nVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f34562o.size(); i2++) {
                View view = this.f34562o.get(i2);
                C6883n nVar2 = new C6883n();
                nVar2.f34726a = view;
                if (z) {
                    mo4554a(nVar2);
                } else {
                    mo4553b(nVar2);
                }
                nVar2.f34728c.add(this);
                mo4627c(nVar2);
                if (z) {
                    m4697a(this.f34554R, view, nVar2);
                } else {
                    m4697a(this.f34555S, view, nVar2);
                }
            }
        } else {
            m4681e(viewGroup, z);
        }
        if (!(z || (aVar = this.f34551K) == null)) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f34554R.f34732d.remove(this.f34551K.m42201b(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f34554R.f34732d.put(this.f34551K.m42199c(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    static void m4697a(C6884o oVar, View view, C6883n nVar) {
        oVar.f34729a.put(view, nVar);
        int id = view.getId();
        if (id >= 0) {
            if (oVar.f34730b.indexOfKey(id) >= 0) {
                oVar.f34730b.put(id, null);
            } else {
                oVar.f34730b.put(id, view);
            }
        }
        String c = C6912n.m4399c(view);
        if (c != null) {
            if (oVar.f34732d.containsKey(c)) {
                oVar.f34732d.put(c, null);
            } else {
                oVar.f34732d.put(c, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (oVar.f34731c.m42249d(itemIdAtPosition) >= 0) {
                    View a = oVar.f34731c.m42264a(itemIdAtPosition);
                    if (a != null) {
                        C6912n.m4400b(a, false);
                        oVar.f34731c.m42248d(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                C6912n.m4400b(view, true);
                oVar.f34731c.m42248d(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m4685c(boolean z) {
        if (z) {
            this.f34554R.f34729a.clear();
            this.f34554R.f34730b.clear();
            this.f34554R.f34731c.m42250d();
            this.f34554R.f34732d.clear();
            this.f34541A = null;
            return;
        }
        this.f34555S.f34729a.clear();
        this.f34555S.f34730b.clear();
        this.f34555S.f34731c.m42250d();
        this.f34555S.f34732d.clear();
        this.f34542B = null;
    }

    /* renamed from: e */
    private void m4681e(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f34565r;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f34566s;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.f34567t;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f34567t.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        C6883n nVar = new C6883n();
                        nVar.f34726a = view;
                        if (z) {
                            mo4554a(nVar);
                        } else {
                            mo4553b(nVar);
                        }
                        nVar.f34728c.add(this);
                        mo4627c(nVar);
                        if (z) {
                            m4697a(this.f34554R, view, nVar);
                        } else {
                            m4697a(this.f34555S, view, nVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f34569v;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f34570w;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.f34571x;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f34571x.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m4681e(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public C6883n m4686c(View view, boolean z) {
        TransitionSet transitionSet = this.f34572y;
        if (transitionSet != null) {
            return transitionSet.m4686c(view, z);
        }
        return (z ? this.f34554R : this.f34555S).f34729a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C6883n m4684d(View view, boolean z) {
        TransitionSet transitionSet = this.f34572y;
        if (transitionSet != null) {
            return transitionSet.m4684d(view, z);
        }
        ArrayList<C6883n> arrayList = z ? this.f34541A : this.f34542B;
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
            C6883n nVar = arrayList.get(i2);
            if (nVar == null) {
                return null;
            }
            if (nVar.f34726a == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f34542B : this.f34541A).get(i);
    }

    /* renamed from: e */
    public void mo4614e(View view) {
        if (!this.f34557V) {
            synchronized (f34530T) {
                ArrayMap<Animator, C6848a> b = m4692b();
                int size = b.size();
                if (view != null) {
                    Object f = C6912n.m4395f(view);
                    for (int i = size - 1; i >= 0; i--) {
                        C6848a c = b.m42199c(i);
                        if (!(c.f34577a == null || f == null || !f.equals(c.f34580d))) {
                            C6889a.m4483a(b.m42201b(i));
                        }
                    }
                }
            }
            ArrayList<AbstractC6851d> arrayList = this.f34547G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f34547G.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC6851d) arrayList2.get(i2)).mo4498c(this);
                }
            }
            this.f34546F = true;
        }
    }

    /* renamed from: f */
    public void mo4611f(View view) {
        if (this.f34546F) {
            if (!this.f34557V) {
                ArrayMap<Animator, C6848a> b = m4692b();
                int size = b.size();
                Object f = C6912n.m4395f(view);
                for (int i = size - 1; i >= 0; i--) {
                    C6848a c = b.m42199c(i);
                    if (!(c.f34577a == null || f == null || !f.equals(c.f34580d))) {
                        C6889a.m4476b(b.m42201b(i));
                    }
                }
                ArrayList<AbstractC6851d> arrayList = this.f34547G;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f34547G.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC6851d) arrayList2.get(i2)).mo4497d(this);
                    }
                }
            }
            this.f34546F = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m4706a(ViewGroup viewGroup) {
        C6848a aVar;
        this.f34541A = new ArrayList<>();
        this.f34542B = new ArrayList<>();
        m4696a(this.f34554R, this.f34555S);
        ArrayMap<Animator, C6848a> b = m4692b();
        synchronized (f34530T) {
            int size = b.size();
            Object f = C6912n.m4395f(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                Animator b2 = b.m42201b(i);
                if (!(b2 == null || (aVar = b.get(b2)) == null || aVar.f34577a == null || aVar.f34580d != f)) {
                    C6883n nVar = aVar.f34579c;
                    View view = aVar.f34577a;
                    C6883n c = m4686c(view, true);
                    C6883n d = m4684d(view, true);
                    if (c == null && d == null) {
                        d = this.f34555S.f34729a.get(view);
                    }
                    if (!(c == null && d == null) && aVar.f34581e.mo4603a(nVar, d)) {
                        if (!b2.isRunning() && !C6889a.m4474c(b2)) {
                            b.remove(b2);
                        }
                        b2.cancel();
                    }
                }
            }
        }
        mo4655a(viewGroup, this.f34554R, this.f34555S, this.f34541A, this.f34542B);
        mo4609h();
    }

    /* renamed from: a */
    public boolean mo4603a(C6883n nVar, C6883n nVar2) {
        if (nVar == null || nVar2 == null) {
            return false;
        }
        String[] a = mo4594a();
        if (a != null) {
            for (String str : a) {
                if (m4698a(nVar, nVar2, str)) {
                    return true;
                }
            }
            return false;
        }
        for (String str2 : nVar.f34727b.keySet()) {
            if (m4698a(nVar, nVar2, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m4698a(C6883n nVar, C6883n nVar2, String str) {
        if (nVar.f34727b.containsKey(str) != nVar2.f34727b.containsKey(str)) {
            return false;
        }
        Object obj = nVar.f34727b.get(str);
        Object obj2 = nVar2.f34727b.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: a */
    protected void m4708a(Animator animator) {
        if (animator == null) {
            m4672o();
            return;
        }
        if (m4682e() >= 0) {
            animator.setDuration(m4682e());
        }
        if (m4680f() >= 0) {
            animator.setStartDelay(m4680f() + animator.getStartDelay());
        }
        if (m4679g() != null) {
            animator.setInterpolator(m4679g());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.Transition.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m4672o();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m4673n() {
        if (this.f34545E == 0) {
            ArrayList<AbstractC6851d> arrayList = this.f34547G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f34547G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC6851d) arrayList2.get(i)).mo4496e(this);
                }
            }
            this.f34557V = false;
        }
        this.f34545E++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void m4672o() {
        this.f34545E--;
        if (this.f34545E == 0) {
            ArrayList<AbstractC6851d> arrayList = this.f34547G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f34547G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC6851d) arrayList2.get(i)).mo4499b(this);
                }
            }
            for (int i2 = 0; i2 < this.f34554R.f34731c.m42259b(); i2++) {
                View c = this.f34554R.f34731c.m42253c(i2);
                if (C6912n.m4393h(c)) {
                    C6912n.m4400b(c, false);
                }
            }
            for (int i3 = 0; i3 < this.f34555S.f34731c.m42259b(); i3++) {
                View c2 = this.f34555S.f34731c.m42253c(i3);
                if (C6912n.m4393h(c2)) {
                    C6912n.m4400b(c2, false);
                }
            }
            this.f34557V = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public void mo4608p() {
        for (int size = this.f34556U.size() - 1; size >= 0; size--) {
            this.f34556U.get(size).cancel();
        }
        ArrayList<AbstractC6851d> arrayList = this.f34547G;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f34547G.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((AbstractC6851d) arrayList2.get(i)).mo4500a(this);
            }
        }
    }

    /* renamed from: a */
    public Transition mo4652a(AbstractC6851d dVar) {
        if (this.f34547G == null) {
            this.f34547G = new ArrayList<>();
        }
        this.f34547G.add(dVar);
        return this;
    }

    /* renamed from: b */
    public Transition mo4639b(AbstractC6851d dVar) {
        ArrayList<AbstractC6851d> arrayList = this.f34547G;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.f34547G.size() == 0) {
            this.f34547G = null;
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo4653a(AbstractC6850c cVar) {
        this.f34550J = cVar;
        return this;
    }

    /* renamed from: q */
    public AbstractC6850c m4671q() {
        return this.f34550J;
    }

    /* renamed from: r */
    public Rect m4670r() {
        AbstractC6850c cVar = this.f34550J;
        if (cVar == null) {
            return null;
        }
        return cVar.m4662a(this);
    }

    /* renamed from: a */
    public Transition mo4654a(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f34552L = PathMotion.f34508a;
        } else {
            this.f34552L = pathMotion;
        }
        return this;
    }

    /* renamed from: s */
    public PathMotion m4669s() {
        return this.f34552L;
    }

    /* renamed from: a */
    public Transition mo4651a(AbstractC6881l lVar) {
        this.f34549I = lVar;
        return this;
    }

    /* renamed from: t */
    public AbstractC6881l m4668t() {
        return this.f34549I;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo4627c(C6883n nVar) {
        String[] a;
        if (this.f34549I != null && !nVar.f34727b.isEmpty() && (a = this.f34549I.mo4495a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!nVar.f34727b.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f34549I.mo4494a(nVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Transition mo4642b(ViewGroup viewGroup) {
        this.f34543C = viewGroup;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo4616d(boolean z) {
        this.f34544D = z;
    }

    /* renamed from: u */
    public boolean m4667u() {
        return this.f34544D;
    }

    /* renamed from: a */
    public void m4704a(ArrayMap<String, String> aVar) {
        this.f34551K = aVar;
    }

    /* renamed from: v */
    public ArrayMap<String, String> m4666v() {
        return this.f34551K;
    }

    public String toString() {
        return mo4625c("");
    }

    /* renamed from: w */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            try {
                transition.f34548H = new ArrayList<>();
                transition.f34554R = new C6884o();
                transition.f34555S = new C6884o();
                transition.f34541A = null;
                transition.f34542B = null;
                return transition;
            } catch (CloneNotSupportedException unused) {
                return transition;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    /* renamed from: x */
    public String m4665x() {
        return this.f34553Q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String mo4625c(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f34559l != -1) {
            str2 = str2 + "dur(" + this.f34559l + ") ";
        }
        if (this.f34558k != -1) {
            str2 = str2 + "dly(" + this.f34558k + ") ";
        }
        if (this.f34560m != null) {
            str2 = str2 + "interp(" + this.f34560m + ") ";
        }
        if (this.f34561n.size() <= 0 && this.f34562o.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f34561n.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f34561n.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f34561n.get(i);
            }
            str3 = str4;
        }
        if (this.f34562o.size() > 0) {
            for (int i2 = 0; i2 < this.f34562o.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f34562o.get(i2);
            }
        }
        return str3 + ")";
    }

    /* renamed from: com.transitionseverywhere.Transition$a */
    /* loaded from: classes2.dex */
    public static class C6848a {

        /* renamed from: a */
        public View f34577a;

        /* renamed from: b */
        String f34578b;

        /* renamed from: c */
        C6883n f34579c;

        /* renamed from: d */
        Object f34580d;

        /* renamed from: e */
        Transition f34581e;

        C6848a(View view, String str, Transition transition, Object obj, C6883n nVar) {
            this.f34577a = view;
            this.f34578b = str;
            this.f34579c = nVar;
            this.f34580d = obj;
            this.f34581e = transition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Transition$b */
    /* loaded from: classes2.dex */
    public static class C6849b {
        private C6849b() {
        }

        /* renamed from: a */
        static <T> ArrayList<T> m4664a(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        /* renamed from: b */
        static <T> ArrayList<T> m4663b(ArrayList<T> arrayList, T t) {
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
