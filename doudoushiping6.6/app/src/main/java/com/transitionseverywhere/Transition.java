package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.support.p019v4.util.ArrayMap;
import android.support.p019v4.util.LongSparseArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import com.transitionseverywhere.utils.C15897a;
import com.transitionseverywhere.utils.C15927n;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

@TargetApi(14)
/* loaded from: classes5.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: M */
    private static final String f49197M = "viewName";

    /* renamed from: N */
    private static final String f49198N = "id";

    /* renamed from: O */
    private static final String f49199O = "itemId";

    /* renamed from: P */
    private static final int[] f49200P = {2, 1, 3, 4};

    /* renamed from: T */
    private static final ThreadLocal<ArrayMap<Animator, C15853a>> f49201T = new ThreadLocal<>();

    /* renamed from: a */
    private static final String f49202a = "Transition";

    /* renamed from: b */
    private static final int f49203b = 1;

    /* renamed from: c */
    private static final int f49204c = 4;

    /* renamed from: d */
    private static final String f49205d = "instance";

    /* renamed from: e */
    private static final String f49206e = "name";

    /* renamed from: f */
    protected static final boolean f49207f = false;

    /* renamed from: g */
    public static final int f49208g = 1;

    /* renamed from: h */
    public static final int f49209h = 2;

    /* renamed from: i */
    public static final int f49210i = 3;

    /* renamed from: j */
    public static final int f49211j = 4;

    /* renamed from: A */
    ArrayList<C15891n> f49212A;

    /* renamed from: B */
    ArrayList<C15891n> f49213B;

    /* renamed from: I */
    AbstractC15889l f49220I;

    /* renamed from: J */
    AbstractC15855c f49221J;

    /* renamed from: K */
    ArrayMap<String, String> f49222K;

    /* renamed from: Q */
    private String f49224Q = getClass().getName();

    /* renamed from: k */
    long f49229k = -1;

    /* renamed from: l */
    long f49230l = -1;

    /* renamed from: m */
    TimeInterpolator f49231m = null;

    /* renamed from: n */
    ArrayList<Integer> f49232n = new ArrayList<>();

    /* renamed from: o */
    ArrayList<View> f49233o = new ArrayList<>();

    /* renamed from: p */
    ArrayList<String> f49234p = null;

    /* renamed from: q */
    ArrayList<Class> f49235q = null;

    /* renamed from: r */
    ArrayList<Integer> f49236r = null;

    /* renamed from: s */
    ArrayList<View> f49237s = null;

    /* renamed from: t */
    ArrayList<Class> f49238t = null;

    /* renamed from: u */
    ArrayList<String> f49239u = null;

    /* renamed from: v */
    ArrayList<Integer> f49240v = null;

    /* renamed from: w */
    ArrayList<View> f49241w = null;

    /* renamed from: x */
    ArrayList<Class> f49242x = null;

    /* renamed from: R */
    private C15892o f49225R = new C15892o();

    /* renamed from: S */
    private C15892o f49226S = new C15892o();

    /* renamed from: y */
    TransitionSet f49243y = null;

    /* renamed from: z */
    int[] f49244z = f49200P;

    /* renamed from: C */
    ViewGroup f49214C = null;

    /* renamed from: D */
    boolean f49215D = false;

    /* renamed from: U */
    private ArrayList<Animator> f49227U = new ArrayList<>();

    /* renamed from: E */
    int f49216E = 0;

    /* renamed from: F */
    boolean f49217F = false;

    /* renamed from: V */
    private boolean f49228V = false;

    /* renamed from: G */
    ArrayList<AbstractC15856d> f49218G = null;

    /* renamed from: H */
    ArrayList<Animator> f49219H = new ArrayList<>();

    /* renamed from: L */
    PathMotion f49223L = PathMotion.f49179a;

    /* renamed from: com.transitionseverywhere.Transition$c */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC15855c {
        /* renamed from: a */
        public abstract Rect m25063a(Transition transition);
    }

    /* renamed from: com.transitionseverywhere.Transition$d */
    /* loaded from: classes5.dex */
    public interface AbstractC15856d {
        /* renamed from: a */
        void mo24902a(Transition transition);

        /* renamed from: b */
        void mo24901b(Transition transition);

        /* renamed from: c */
        void mo24900c(Transition transition);

        /* renamed from: d */
        void mo24899d(Transition transition);

        /* renamed from: e */
        void mo24898e(Transition transition);
    }

    /* renamed from: com.transitionseverywhere.Transition$e */
    /* loaded from: classes5.dex */
    public static class C15857e implements AbstractC15856d {
        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: a */
        public void mo24902a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: b */
        public void mo24901b(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: c */
        public void mo24900c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: d */
        public void mo24899d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.AbstractC15856d
        /* renamed from: e */
        public void mo24898e(Transition transition) {
        }
    }

    /* renamed from: a */
    private static boolean m25110a(int i) {
        return i >= 1 && i <= 4;
    }

    /* renamed from: a */
    public Animator mo24957a(ViewGroup viewGroup, C15891n nVar, C15891n nVar2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo24956a(C15891n nVar);

    /* renamed from: a */
    public String[] mo24996a() {
        return null;
    }

    /* renamed from: b */
    public abstract void mo24955b(C15891n nVar);

    /* renamed from: c */
    public void mo25000c(int i, boolean z) {
    }

    public Transition() {
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.Transition);
        long j = obtainStyledAttributes.getInt(C15837R.styleable.Transition_duration, -1);
        if (j >= 0) {
            mo25060a(j);
        } else {
            long j2 = obtainStyledAttributes.getInt(C15837R.styleable.Transition_android_duration, -1);
            if (j2 >= 0) {
                mo25060a(j2);
            }
        }
        long j3 = obtainStyledAttributes.getInt(C15837R.styleable.Transition_startDelay, -1);
        if (j3 > 0) {
            mo25045b(j3);
        }
        int resourceId = obtainStyledAttributes.getResourceId(C15837R.styleable.Transition_interpolator, 0);
        if (resourceId > 0) {
            mo25059a(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            int resourceId2 = obtainStyledAttributes.getResourceId(C15837R.styleable.Transition_android_interpolator, 0);
            if (resourceId2 > 0) {
                mo25059a(AnimationUtils.loadInterpolator(context, resourceId2));
            }
        }
        String string = obtainStyledAttributes.getString(C15837R.styleable.Transition_matchOrder);
        if (string != null) {
            m25095a(m25084d(string));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    private static int[] m25084d(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, C16737c.f52602r);
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if (f49205d.equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f49197M.equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (f49199O.equalsIgnoreCase(trim)) {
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
    public Transition mo25060a(long j) {
        this.f49230l = j;
        return this;
    }

    /* renamed from: e */
    public long m25083e() {
        return this.f49230l;
    }

    /* renamed from: b */
    public Transition mo25045b(long j) {
        this.f49229k = j;
        return this;
    }

    /* renamed from: f */
    public long m25081f() {
        return this.f49229k;
    }

    /* renamed from: a */
    public Transition mo25059a(TimeInterpolator timeInterpolator) {
        this.f49231m = timeInterpolator;
        return this;
    }

    /* renamed from: g */
    public TimeInterpolator m25080g() {
        return this.f49231m;
    }

    /* renamed from: a */
    public Transition m25095a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f49244z = f49200P;
        } else {
            for (int i = 0; i < iArr.length; i++) {
                if (!m25110a(iArr[i])) {
                    throw new IllegalArgumentException("matches contains invalid value");
                } else if (m25094a(iArr, i)) {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
            this.f49244z = (int[]) iArr.clone();
        }
        return this;
    }

    /* renamed from: a */
    private static boolean m25094a(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m25106a(ArrayMap<View, C15891n> arrayMap, ArrayMap<View, C15891n> arrayMap2) {
        C15891n remove;
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            View keyAt = arrayMap.keyAt(size);
            if (!(keyAt == null || !m25090b(keyAt) || (remove = arrayMap2.remove(keyAt)) == null || remove.f49397a == null || !m25090b(remove.f49397a))) {
                this.f49212A.add(arrayMap.removeAt(size));
                this.f49213B.add(remove);
            }
        }
    }

    /* renamed from: a */
    private void m25104a(ArrayMap<View, C15891n> arrayMap, ArrayMap<View, C15891n> arrayMap2, LongSparseArray<View> longSparseArray, LongSparseArray<View> longSparseArray2) {
        View view;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = longSparseArray.valueAt(i);
            if (valueAt != null && m25090b(valueAt) && (view = longSparseArray2.get(longSparseArray.keyAt(i))) != null && m25090b(view)) {
                C15891n nVar = arrayMap.get(valueAt);
                C15891n nVar2 = arrayMap2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.f49212A.add(nVar);
                    this.f49213B.add(nVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m25103a(ArrayMap<View, C15891n> arrayMap, ArrayMap<View, C15891n> arrayMap2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m25090b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m25090b(view)) {
                C15891n nVar = arrayMap.get(valueAt);
                C15891n nVar2 = arrayMap2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.f49212A.add(nVar);
                    this.f49213B.add(nVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    private void m25105a(ArrayMap<View, C15891n> arrayMap, ArrayMap<View, C15891n> arrayMap2, ArrayMap<String, View> arrayMap3, ArrayMap<String, View> arrayMap4) {
        View view;
        int size = arrayMap3.size();
        for (int i = 0; i < size; i++) {
            View valueAt = arrayMap3.valueAt(i);
            if (valueAt != null && m25090b(valueAt) && (view = arrayMap4.get(arrayMap3.keyAt(i))) != null && m25090b(view)) {
                C15891n nVar = arrayMap.get(valueAt);
                C15891n nVar2 = arrayMap2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.f49212A.add(nVar);
                    this.f49213B.add(nVar2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    private void m25091b(ArrayMap<View, C15891n> arrayMap, ArrayMap<View, C15891n> arrayMap2) {
        for (int i = 0; i < arrayMap.size(); i++) {
            this.f49212A.add(arrayMap.valueAt(i));
            this.f49213B.add(null);
        }
        for (int i2 = 0; i2 < arrayMap2.size(); i2++) {
            this.f49213B.add(arrayMap2.valueAt(i2));
            this.f49212A.add(null);
        }
    }

    /* renamed from: a */
    private void m25097a(C15892o oVar, C15892o oVar2) {
        ArrayMap<View, C15891n> arrayMap = new ArrayMap<>(oVar.f49400a);
        ArrayMap<View, C15891n> arrayMap2 = new ArrayMap<>(oVar2.f49400a);
        int i = 0;
        while (true) {
            int[] iArr = this.f49244z;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 == 1) {
                    m25106a(arrayMap, arrayMap2);
                } else if (i2 == 2) {
                    m25105a(arrayMap, arrayMap2, oVar.f49403d, oVar2.f49403d);
                } else if (i2 == 3) {
                    m25103a(arrayMap, arrayMap2, oVar.f49401b, oVar2.f49401b);
                } else if (i2 == 4) {
                    m25104a(arrayMap, arrayMap2, oVar.f49402c, oVar2.f49402c);
                }
                i++;
            } else {
                m25091b(arrayMap, arrayMap2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo25056a(ViewGroup viewGroup, C15892o oVar, C15892o oVar2, ArrayList<C15891n> arrayList, ArrayList<C15891n> arrayList2) {
        int i;
        int i2;
        Animator a;
        View view;
        Animator animator;
        C15891n nVar;
        C15891n nVar2;
        Animator animator2;
        ArrayMap<Animator, C15853a> b = m25093b();
        this.f49219H.size();
        SparseArray sparseArray = new SparseArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            C15891n nVar3 = arrayList.get(i3);
            C15891n nVar4 = arrayList2.get(i3);
            if (nVar3 != null && !nVar3.f49399c.contains(this)) {
                nVar3 = null;
            }
            if (nVar4 != null && !nVar4.f49399c.contains(this)) {
                nVar4 = null;
            }
            if (!(nVar3 == null && nVar4 == null)) {
                if ((nVar3 == null || nVar4 == null || mo25005a(nVar3, nVar4)) && (a = mo24957a(viewGroup, nVar3, nVar4)) != null) {
                    if (nVar4 != null) {
                        view = nVar4.f49397a;
                        String[] a2 = mo24996a();
                        if (view == null || a2 == null || a2.length <= 0) {
                            i2 = size;
                            i = i3;
                            animator2 = a;
                            nVar2 = null;
                        } else {
                            nVar2 = new C15891n();
                            nVar2.f49397a = view;
                            Animator animator3 = a;
                            i2 = size;
                            C15891n nVar5 = oVar2.f49400a.get(view);
                            if (nVar5 != null) {
                                for (int i4 = 0; i4 < a2.length; i4++) {
                                    Map<String, Object> map = nVar2.f49398b;
                                    String str = a2[i4];
                                    i3 = i3;
                                    Map<String, Object> map2 = nVar5.f49398b;
                                    nVar5 = nVar5;
                                    map.put(str, map2.get(a2[i4]));
                                }
                            }
                            i = i3;
                            synchronized (f49201T) {
                                int size2 = b.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= size2) {
                                        break;
                                    }
                                    C15853a aVar = b.get(b.keyAt(i5));
                                    if (aVar.f49250c != null && aVar.f49248a == view && (((aVar.f49249b == null && m25066x() == null) || (aVar.f49249b != null && aVar.f49249b.equals(m25066x()))) && aVar.f49250c.equals(nVar2))) {
                                        animator3 = null;
                                        break;
                                    }
                                    i5++;
                                }
                            }
                            animator2 = animator3;
                        }
                        animator = animator2;
                        nVar = nVar2;
                    } else {
                        i2 = size;
                        i = i3;
                        view = nVar3.f49397a;
                        animator = a;
                        nVar = null;
                    }
                    if (animator != null) {
                        AbstractC15889l lVar = this.f49220I;
                        if (lVar != null) {
                            long a3 = lVar.mo24910a(viewGroup, this, nVar3, nVar4);
                            sparseArray.put(this.f49219H.size(), Long.valueOf(a3));
                            j = Math.min(a3, j);
                        }
                        j = j;
                        b.put(animator, new C15853a(view, m25066x(), this, C15927n.m24797f(viewGroup), nVar));
                        this.f49219H.add(animator);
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
        if (sparseArray.size() != 0) {
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                Animator animator4 = this.f49219H.get(sparseArray.keyAt(i6));
                animator4.setStartDelay((((Long) sparseArray.valueAt(i6)).longValue() - j) + animator4.getStartDelay());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m25090b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        if (view == null) {
            return false;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f49236r;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f49237s;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.f49238t;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f49238t.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        String c = C15927n.m24801c(view);
        ArrayList<String> arrayList6 = this.f49239u;
        if (!(arrayList6 == null || c == null || !arrayList6.contains(c))) {
            return false;
        }
        if ((this.f49232n.size() == 0 && this.f49233o.size() == 0 && (((arrayList = this.f49235q) == null || arrayList.isEmpty()) && ((arrayList2 = this.f49234p) == null || arrayList2.isEmpty()))) || this.f49232n.contains(Integer.valueOf(id)) || this.f49233o.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList7 = this.f49234p;
        if (arrayList7 != null && arrayList7.contains(c)) {
            return true;
        }
        if (this.f49235q != null) {
            for (int i2 = 0; i2 < this.f49235q.size(); i2++) {
                if (this.f49235q.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static ArrayMap<Animator, C15853a> m25093b() {
        ArrayMap<Animator, C15853a> arrayMap = f49201T.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        ArrayMap<Animator, C15853a> arrayMap2 = new ArrayMap<>();
        f49201T.set(arrayMap2);
        return arrayMap2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo25011h() {
        m25074n();
        ArrayMap<Animator, C15853a> b = m25093b();
        Iterator<Animator> it2 = this.f49219H.iterator();
        while (it2.hasNext()) {
            Animator next = it2.next();
            if (b.containsKey(next)) {
                m25074n();
                m25108a(next, b);
            }
        }
        this.f49219H.clear();
        m25073o();
    }

    /* renamed from: a */
    private void m25108a(Animator animator, final ArrayMap<Animator, C15853a> arrayMap) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.Transition.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f49227U.add(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    arrayMap.remove(animator2);
                    Transition.this.f49227U.remove(animator2);
                }
            });
            m25109a(animator);
        }
    }

    /* renamed from: c */
    public Transition mo25034c(int i) {
        if (i > 0) {
            this.f49232n.add(Integer.valueOf(i));
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo25049a(String str) {
        if (str != null) {
            if (this.f49234p == null) {
                this.f49234p = new ArrayList<>();
            }
            this.f49234p.add(str);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo25051a(Class cls) {
        if (cls != null) {
            if (this.f49235q == null) {
                this.f49235q = new ArrayList<>();
            }
            this.f49235q.add(cls);
        }
        return this;
    }

    /* renamed from: b */
    public Transition mo25036b(String str) {
        ArrayList<String> arrayList;
        if (!(str == null || (arrayList = this.f49234p) == null)) {
            arrayList.remove(str);
        }
        return this;
    }

    /* renamed from: d */
    public Transition mo25024d(int i) {
        if (i > 0) {
            this.f49232n.remove(Integer.valueOf(i));
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo25061a(int i, boolean z) {
        if (i >= 0) {
            this.f49236r = m25096a(this.f49236r, Integer.valueOf(i), z);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo25048a(String str, boolean z) {
        this.f49239u = m25096a(this.f49239u, str, z);
        return this;
    }

    /* renamed from: b */
    public Transition m25092b(int i, boolean z) {
        if (i >= 0) {
            this.f49240v = m25096a(this.f49240v, Integer.valueOf(i), z);
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo25057a(View view, boolean z) {
        this.f49237s = m25096a(this.f49237s, view, z);
        return this;
    }

    /* renamed from: b */
    public Transition m25089b(View view, boolean z) {
        this.f49241w = m25096a(this.f49241w, view, z);
        return this;
    }

    /* renamed from: a */
    private static <T> ArrayList<T> m25096a(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return C15854b.m25065a(arrayList, t);
        }
        return C15854b.m25064b(arrayList, t);
    }

    /* renamed from: a */
    public Transition mo25050a(Class cls, boolean z) {
        this.f49238t = m25096a(this.f49238t, cls, z);
        return this;
    }

    /* renamed from: b */
    public Transition m25088b(Class cls, boolean z) {
        this.f49242x = m25096a(this.f49242x, cls, z);
        return this;
    }

    /* renamed from: c */
    public Transition mo25032c(View view) {
        this.f49233o.add(view);
        return this;
    }

    /* renamed from: d */
    public Transition mo25022d(View view) {
        if (view != null) {
            this.f49233o.remove(view);
        }
        return this;
    }

    /* renamed from: b */
    public Transition mo25037b(Class cls) {
        if (cls != null) {
            this.f49235q.remove(cls);
        }
        return this;
    }

    /* renamed from: i */
    public List<Integer> m25079i() {
        return this.f49232n;
    }

    /* renamed from: j */
    public List<View> m25078j() {
        return this.f49233o;
    }

    /* renamed from: k */
    public List<String> m25077k() {
        return this.f49234p;
    }

    /* renamed from: l */
    public List<String> m25076l() {
        return this.f49234p;
    }

    /* renamed from: m */
    public List<Class> m25075m() {
        return this.f49235q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25101a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> arrayMap;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        m25086c(z);
        if ((this.f49232n.size() > 0 || this.f49233o.size() > 0) && (((arrayList = this.f49234p) == null || arrayList.isEmpty()) && ((arrayList2 = this.f49235q) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f49232n.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f49232n.get(i).intValue());
                if (findViewById != null) {
                    C15891n nVar = new C15891n();
                    nVar.f49397a = findViewById;
                    if (z) {
                        mo24956a(nVar);
                    } else {
                        mo24955b(nVar);
                    }
                    nVar.f49399c.add(this);
                    mo25028c(nVar);
                    if (z) {
                        m25098a(this.f49225R, findViewById, nVar);
                    } else {
                        m25098a(this.f49226S, findViewById, nVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f49233o.size(); i2++) {
                View view = this.f49233o.get(i2);
                C15891n nVar2 = new C15891n();
                nVar2.f49397a = view;
                if (z) {
                    mo24956a(nVar2);
                } else {
                    mo24955b(nVar2);
                }
                nVar2.f49399c.add(this);
                mo25028c(nVar2);
                if (z) {
                    m25098a(this.f49225R, view, nVar2);
                } else {
                    m25098a(this.f49226S, view, nVar2);
                }
            }
        } else {
            m25082e(viewGroup, z);
        }
        if (!(z || (arrayMap = this.f49222K) == null)) {
            int size = arrayMap.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f49225R.f49403d.remove(this.f49222K.keyAt(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f49225R.f49403d.put(this.f49222K.valueAt(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    static void m25098a(C15892o oVar, View view, C15891n nVar) {
        oVar.f49400a.put(view, nVar);
        int id = view.getId();
        if (id >= 0) {
            if (oVar.f49401b.indexOfKey(id) >= 0) {
                oVar.f49401b.put(id, null);
            } else {
                oVar.f49401b.put(id, view);
            }
        }
        String c = C15927n.m24801c(view);
        if (c != null) {
            if (oVar.f49403d.containsKey(c)) {
                oVar.f49403d.put(c, null);
            } else {
                oVar.f49403d.put(c, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (oVar.f49402c.indexOfKey(itemIdAtPosition) >= 0) {
                    View view2 = oVar.f49402c.get(itemIdAtPosition);
                    if (view2 != null) {
                        C15927n.m24802b(view2, false);
                        oVar.f49402c.put(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                C15927n.m24802b(view, true);
                oVar.f49402c.put(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m25086c(boolean z) {
        if (z) {
            this.f49225R.f49400a.clear();
            this.f49225R.f49401b.clear();
            this.f49225R.f49402c.clear();
            this.f49225R.f49403d.clear();
            this.f49212A = null;
            return;
        }
        this.f49226S.f49400a.clear();
        this.f49226S.f49401b.clear();
        this.f49226S.f49402c.clear();
        this.f49226S.f49403d.clear();
        this.f49213B = null;
    }

    /* renamed from: e */
    private void m25082e(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f49236r;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f49237s;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.f49238t;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f49238t.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        C15891n nVar = new C15891n();
                        nVar.f49397a = view;
                        if (z) {
                            mo24956a(nVar);
                        } else {
                            mo24955b(nVar);
                        }
                        nVar.f49399c.add(this);
                        mo25028c(nVar);
                        if (z) {
                            m25098a(this.f49225R, view, nVar);
                        } else {
                            m25098a(this.f49226S, view, nVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f49240v;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f49241w;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.f49242x;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f49242x.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m25082e(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public C15891n m25087c(View view, boolean z) {
        TransitionSet transitionSet = this.f49243y;
        if (transitionSet != null) {
            return transitionSet.m25087c(view, z);
        }
        return (z ? this.f49225R : this.f49226S).f49400a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C15891n m25085d(View view, boolean z) {
        TransitionSet transitionSet = this.f49243y;
        if (transitionSet != null) {
            return transitionSet.m25085d(view, z);
        }
        ArrayList<C15891n> arrayList = z ? this.f49212A : this.f49213B;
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
            C15891n nVar = arrayList.get(i2);
            if (nVar == null) {
                return null;
            }
            if (nVar.f49397a == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f49213B : this.f49212A).get(i);
    }

    public void pause(View view) {
        if (!this.f49228V) {
            synchronized (f49201T) {
                ArrayMap<Animator, C15853a> b = m25093b();
                int size = b.size();
                if (view != null) {
                    Object f = C15927n.m24797f(view);
                    for (int i = size - 1; i >= 0; i--) {
                        C15853a valueAt = b.valueAt(i);
                        if (!(valueAt.f49248a == null || f == null || !f.equals(valueAt.f49251d))) {
                            C15897a.m24885a(b.keyAt(i));
                        }
                    }
                }
            }
            ArrayList<AbstractC15856d> arrayList = this.f49218G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f49218G.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((AbstractC15856d) arrayList2.get(i2)).mo24900c(this);
                }
            }
            this.f49217F = true;
        }
    }

    /* renamed from: e */
    public void mo25015e(View view) {
        if (this.f49217F) {
            if (!this.f49228V) {
                ArrayMap<Animator, C15853a> b = m25093b();
                int size = b.size();
                Object f = C15927n.m24797f(view);
                for (int i = size - 1; i >= 0; i--) {
                    C15853a valueAt = b.valueAt(i);
                    if (!(valueAt.f49248a == null || f == null || !f.equals(valueAt.f49251d))) {
                        C15897a.m24878b(b.keyAt(i));
                    }
                }
                ArrayList<AbstractC15856d> arrayList = this.f49218G;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f49218G.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((AbstractC15856d) arrayList2.get(i2)).mo24899d(this);
                    }
                }
            }
            this.f49217F = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25102a(ViewGroup viewGroup) {
        C15853a aVar;
        this.f49212A = new ArrayList<>();
        this.f49213B = new ArrayList<>();
        m25097a(this.f49225R, this.f49226S);
        ArrayMap<Animator, C15853a> b = m25093b();
        synchronized (f49201T) {
            int size = b.size();
            Object f = C15927n.m24797f(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                Animator keyAt = b.keyAt(i);
                if (!(keyAt == null || (aVar = b.get(keyAt)) == null || aVar.f49248a == null || aVar.f49251d != f)) {
                    C15891n nVar = aVar.f49250c;
                    View view = aVar.f49248a;
                    C15891n c = m25087c(view, true);
                    C15891n d = m25085d(view, true);
                    if (c == null && d == null) {
                        d = this.f49226S.f49400a.get(view);
                    }
                    if (!(c == null && d == null) && aVar.f49252e.mo25005a(nVar, d)) {
                        if (!keyAt.isRunning() && !C15897a.m24876c(keyAt)) {
                            b.remove(keyAt);
                        }
                        keyAt.cancel();
                    }
                }
            }
        }
        mo25056a(viewGroup, this.f49225R, this.f49226S, this.f49212A, this.f49213B);
        mo25011h();
    }

    /* renamed from: a */
    public boolean mo25005a(C15891n nVar, C15891n nVar2) {
        if (nVar == null || nVar2 == null) {
            return false;
        }
        String[] a = mo24996a();
        if (a != null) {
            for (String str : a) {
                if (!m25099a(nVar, nVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : nVar.f49398b.keySet()) {
            if (m25099a(nVar, nVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: a */
    private static boolean m25099a(C15891n nVar, C15891n nVar2, String str) {
        if (nVar.f49398b.containsKey(str) != nVar2.f49398b.containsKey(str)) {
            return false;
        }
        Object obj = nVar.f49398b.get(str);
        Object obj2 = nVar2.f49398b.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: a */
    protected void m25109a(Animator animator) {
        if (animator == null) {
            m25073o();
            return;
        }
        if (m25083e() >= 0) {
            animator.setDuration(m25083e());
        }
        if (m25081f() >= 0) {
            animator.setStartDelay(m25081f() + animator.getStartDelay());
        }
        if (m25080g() != null) {
            animator.setInterpolator(m25080g());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.Transition.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m25073o();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m25074n() {
        if (this.f49216E == 0) {
            ArrayList<AbstractC15856d> arrayList = this.f49218G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f49218G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC15856d) arrayList2.get(i)).mo24898e(this);
                }
            }
            this.f49228V = false;
        }
        this.f49216E++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void m25073o() {
        this.f49216E--;
        if (this.f49216E == 0) {
            ArrayList<AbstractC15856d> arrayList = this.f49218G;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f49218G.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((AbstractC15856d) arrayList2.get(i)).mo24901b(this);
                }
            }
            for (int i2 = 0; i2 < this.f49225R.f49402c.size(); i2++) {
                View valueAt = this.f49225R.f49402c.valueAt(i2);
                if (C15927n.m24795h(valueAt)) {
                    C15927n.m24802b(valueAt, false);
                }
            }
            for (int i3 = 0; i3 < this.f49226S.f49402c.size(); i3++) {
                View valueAt2 = this.f49226S.f49402c.valueAt(i3);
                if (C15927n.m24795h(valueAt2)) {
                    C15927n.m24802b(valueAt2, false);
                }
            }
            this.f49228V = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public void mo25010p() {
        for (int size = this.f49227U.size() - 1; size >= 0; size--) {
            this.f49227U.get(size).cancel();
        }
        ArrayList<AbstractC15856d> arrayList = this.f49218G;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f49218G.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((AbstractC15856d) arrayList2.get(i)).mo24902a(this);
            }
        }
    }

    /* renamed from: a */
    public Transition mo25053a(AbstractC15856d dVar) {
        if (this.f49218G == null) {
            this.f49218G = new ArrayList<>();
        }
        this.f49218G.add(dVar);
        return this;
    }

    /* renamed from: b */
    public Transition mo25040b(AbstractC15856d dVar) {
        ArrayList<AbstractC15856d> arrayList = this.f49218G;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.f49218G.size() == 0) {
            this.f49218G = null;
        }
        return this;
    }

    /* renamed from: a */
    public Transition mo25054a(AbstractC15855c cVar) {
        this.f49221J = cVar;
        return this;
    }

    /* renamed from: q */
    public AbstractC15855c m25072q() {
        return this.f49221J;
    }

    /* renamed from: r */
    public Rect m25071r() {
        AbstractC15855c cVar = this.f49221J;
        if (cVar == null) {
            return null;
        }
        return cVar.m25063a(this);
    }

    /* renamed from: a */
    public Transition mo25055a(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f49223L = PathMotion.f49179a;
        } else {
            this.f49223L = pathMotion;
        }
        return this;
    }

    /* renamed from: s */
    public PathMotion m25070s() {
        return this.f49223L;
    }

    /* renamed from: a */
    public Transition mo25052a(AbstractC15889l lVar) {
        this.f49220I = lVar;
        return this;
    }

    /* renamed from: t */
    public AbstractC15889l m25069t() {
        return this.f49220I;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo25028c(C15891n nVar) {
        String[] a;
        if (this.f49220I != null && !nVar.f49398b.isEmpty() && (a = this.f49220I.mo24897a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!nVar.f49398b.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f49220I.mo24896a(nVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Transition mo25043b(ViewGroup viewGroup) {
        this.f49214C = viewGroup;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo25017d(boolean z) {
        this.f49215D = z;
    }

    /* renamed from: u */
    public boolean m25068u() {
        return this.f49215D;
    }

    /* renamed from: a */
    public void m25107a(ArrayMap<String, String> arrayMap) {
        this.f49222K = arrayMap;
    }

    /* renamed from: v */
    public ArrayMap<String, String> m25067v() {
        return this.f49222K;
    }

    public String toString() {
        return mo25026c("");
    }

    /* renamed from: w */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            try {
                transition.f49219H = new ArrayList<>();
                transition.f49225R = new C15892o();
                transition.f49226S = new C15892o();
                transition.f49212A = null;
                transition.f49213B = null;
                return transition;
            } catch (CloneNotSupportedException unused) {
                return transition;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    /* renamed from: x */
    public String m25066x() {
        return this.f49224Q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String mo25026c(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f49230l != -1) {
            str2 = str2 + "dur(" + this.f49230l + ") ";
        }
        if (this.f49229k != -1) {
            str2 = str2 + "dly(" + this.f49229k + ") ";
        }
        if (this.f49231m != null) {
            str2 = str2 + "interp(" + this.f49231m + ") ";
        }
        if (this.f49232n.size() <= 0 && this.f49233o.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f49232n.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f49232n.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f49232n.get(i);
            }
            str3 = str4;
        }
        if (this.f49233o.size() > 0) {
            for (int i2 = 0; i2 < this.f49233o.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f49233o.get(i2);
            }
        }
        return str3 + ")";
    }

    /* renamed from: com.transitionseverywhere.Transition$a */
    /* loaded from: classes5.dex */
    public static class C15853a {

        /* renamed from: a */
        public View f49248a;

        /* renamed from: b */
        String f49249b;

        /* renamed from: c */
        C15891n f49250c;

        /* renamed from: d */
        Object f49251d;

        /* renamed from: e */
        Transition f49252e;

        C15853a(View view, String str, Transition transition, Object obj, C15891n nVar) {
            this.f49248a = view;
            this.f49249b = str;
            this.f49250c = nVar;
            this.f49251d = obj;
            this.f49252e = transition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Transition$b */
    /* loaded from: classes5.dex */
    public static class C15854b {
        private C15854b() {
        }

        /* renamed from: a */
        static <T> ArrayList<T> m25065a(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        /* renamed from: b */
        static <T> ArrayList<T> m25064b(ArrayList<T> arrayList, T t) {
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
