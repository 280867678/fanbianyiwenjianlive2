package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {

    /* renamed from: a */
    public static final int[] f6070a = {2, 1, 3, 4};

    /* renamed from: b */
    public static final PathMotion f6071b = new PathMotion() { // from class: androidx.transition.Transition.1
        @Override // androidx.transition.PathMotion
        /* renamed from: a */
        public Path mo19347a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    };

    /* renamed from: c */
    public static ThreadLocal<ArrayMap<Animator, AnimationInfo>> f6072c = new ThreadLocal<>();

    /* renamed from: G */
    public TransitionPropagation f6079G;

    /* renamed from: H */
    public EpicenterCallback f6080H;

    /* renamed from: I */
    public ArrayMap<String, String> f6081I;

    /* renamed from: w */
    public ArrayList<TransitionValues> f6102w;

    /* renamed from: x */
    public ArrayList<TransitionValues> f6103x;

    /* renamed from: d */
    public String f6083d = getClass().getName();

    /* renamed from: e */
    public long f6084e = -1;

    /* renamed from: f */
    public long f6085f = -1;

    /* renamed from: g */
    public TimeInterpolator f6086g = null;

    /* renamed from: h */
    public ArrayList<Integer> f6087h = new ArrayList<>();

    /* renamed from: i */
    public ArrayList<View> f6088i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<String> f6089j = null;

    /* renamed from: k */
    public ArrayList<Class<?>> f6090k = null;

    /* renamed from: l */
    public ArrayList<Integer> f6091l = null;

    /* renamed from: m */
    public ArrayList<View> f6092m = null;

    /* renamed from: n */
    public ArrayList<Class<?>> f6093n = null;

    /* renamed from: o */
    public ArrayList<String> f6094o = null;

    /* renamed from: p */
    public ArrayList<Integer> f6095p = null;

    /* renamed from: q */
    public ArrayList<View> f6096q = null;

    /* renamed from: r */
    public ArrayList<Class<?>> f6097r = null;

    /* renamed from: s */
    public TransitionValuesMaps f6098s = new TransitionValuesMaps();

    /* renamed from: t */
    public TransitionValuesMaps f6099t = new TransitionValuesMaps();

    /* renamed from: u */
    public TransitionSet f6100u = null;

    /* renamed from: v */
    public int[] f6101v = f6070a;

    /* renamed from: y */
    public ViewGroup f6104y = null;

    /* renamed from: z */
    public boolean f6105z = false;

    /* renamed from: A */
    public ArrayList<Animator> f6073A = new ArrayList<>();

    /* renamed from: B */
    public int f6074B = 0;

    /* renamed from: C */
    public boolean f6075C = false;

    /* renamed from: D */
    public boolean f6076D = false;

    /* renamed from: E */
    public ArrayList<TransitionListener> f6077E = null;

    /* renamed from: F */
    public ArrayList<Animator> f6078F = new ArrayList<>();

    /* renamed from: J */
    public PathMotion f6082J = f6071b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AnimationInfo {

        /* renamed from: a */
        public View f6107a;

        /* renamed from: b */
        public String f6108b;

        /* renamed from: c */
        public TransitionValues f6109c;

        /* renamed from: d */
        public WindowIdImpl f6110d;

        /* renamed from: e */
        public Transition f6111e;

        public AnimationInfo(View view, String str, Transition transition, WindowIdImpl windowIdImpl, TransitionValues transitionValues) {
            this.f6107a = view;
            this.f6108b = str;
            this.f6109c = transitionValues;
            this.f6110d = windowIdImpl;
            this.f6111e = transition;
        }
    }

    /* loaded from: classes.dex */
    private static class ArrayListManager {
    }

    /* loaded from: classes.dex */
    public static abstract class EpicenterCallback {
        /* renamed from: a */
        public abstract Rect mo36494a(@NonNull Transition transition);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface MatchOrder {
    }

    /* loaded from: classes.dex */
    public interface TransitionListener {
        /* renamed from: a */
        void mo7465a(@NonNull Transition transition);

        /* renamed from: b */
        void mo19290b(@NonNull Transition transition);

        /* renamed from: c */
        void mo7464c(@NonNull Transition transition);

        /* renamed from: d */
        void mo7452d(@NonNull Transition transition);

        /* renamed from: e */
        void mo19289e(@NonNull Transition transition);
    }

    public Transition() {
    }

    /* renamed from: a */
    public static boolean m36529a(int i) {
        return i >= 1 && i <= 4;
    }

    /* renamed from: a */
    public static int[] m36516a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if (VUserManagerService.ATTR_ID.equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if ("instance".equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if (VUserManagerService.TAG_NAME.equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if ("itemId".equalsIgnoreCase(trim)) {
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

    /* renamed from: j */
    public static ArrayMap<Animator, AnimationInfo> m36501j() {
        ArrayMap<Animator, AnimationInfo> arrayMap = f6072c.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        ArrayMap<Animator, AnimationInfo> arrayMap2 = new ArrayMap<>();
        f6072c.set(arrayMap2);
        return arrayMap2;
    }

    @Nullable
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo7450a(@NonNull TransitionValues transitionValues);

    @NonNull
    /* renamed from: b */
    public Transition mo36477b(long j) {
        this.f6084e = j;
        return this;
    }

    /* renamed from: c */
    public long m36509c() {
        return this.f6085f;
    }

    /* renamed from: c */
    public abstract void mo7449c(@NonNull TransitionValues transitionValues);

    public void cancel() {
        for (int size = this.f6073A.size() - 1; size >= 0; size--) {
            this.f6073A.get(size).cancel();
        }
        ArrayList<TransitionListener> arrayList = this.f6077E;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f6077E.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((TransitionListener) arrayList2.get(i)).mo19289e(this);
            }
        }
    }

    @NonNull
    /* renamed from: d */
    public Transition mo36470d(@NonNull View view) {
        this.f6088i.remove(view);
        return this;
    }

    /* renamed from: e */
    public void mo36469e(View view) {
        if (this.f6075C) {
            if (!this.f6076D) {
                ArrayMap<Animator, AnimationInfo> j = m36501j();
                int size = j.size();
                WindowIdImpl d = ViewUtils.m36431d(view);
                for (int i = size - 1; i >= 0; i--) {
                    AnimationInfo e = j.m41421e(i);
                    if (e.f6107a != null && d.equals(e.f6110d)) {
                        AnimatorUtils.m36650b(j.m41422c(i));
                    }
                }
                ArrayList<TransitionListener> arrayList = this.f6077E;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f6077E.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((TransitionListener) arrayList2.get(i2)).mo7465a(this);
                    }
                }
            }
            this.f6075C = false;
        }
    }

    @Nullable
    /* renamed from: f */
    public TimeInterpolator m36505f() {
        return this.f6086g;
    }

    @NonNull
    /* renamed from: g */
    public String m36504g() {
        return this.f6083d;
    }

    @NonNull
    /* renamed from: h */
    public PathMotion m36503h() {
        return this.f6082J;
    }

    @Nullable
    /* renamed from: i */
    public TransitionPropagation m36502i() {
        return this.f6079G;
    }

    /* renamed from: k */
    public long m36500k() {
        return this.f6084e;
    }

    @NonNull
    /* renamed from: l */
    public List<Integer> m36499l() {
        return this.f6087h;
    }

    @Nullable
    /* renamed from: m */
    public List<String> m36498m() {
        return this.f6089j;
    }

    @Nullable
    /* renamed from: n */
    public List<Class<?>> m36497n() {
        return this.f6090k;
    }

    @NonNull
    /* renamed from: o */
    public List<View> m36496o() {
        return this.f6088i;
    }

    @Nullable
    /* renamed from: p */
    public String[] mo7447p() {
        return null;
    }

    /* renamed from: q */
    public void mo36468q() {
        m36495r();
        ArrayMap<Animator, AnimationInfo> j = m36501j();
        Iterator<Animator> it = this.f6078F.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (j.containsKey(next)) {
                m36495r();
                m36527a(next, j);
            }
        }
        this.f6078F.clear();
        m36530a();
    }

    /* renamed from: r */
    public void m36495r() {
        if (this.f6074B == 0) {
            ArrayList<TransitionListener> arrayList = this.f6077E;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6077E.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((TransitionListener) arrayList2.get(i)).mo19290b(this);
                }
            }
            this.f6076D = false;
        }
        this.f6074B++;
    }

    public String toString() {
        return mo36473b("");
    }

    /* renamed from: b */
    public final void m36510b(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2) {
        TransitionValues remove;
        for (int size = arrayMap.size() - 1; size >= 0; size--) {
            View c = arrayMap.m41422c(size);
            if (c != null && m36512b(c) && (remove = arrayMap2.remove(c)) != null && m36512b(remove.f6136b)) {
                this.f6102w.add(arrayMap.mo32105d(size));
                this.f6103x.add(remove);
            }
        }
    }

    @Nullable
    /* renamed from: c */
    public TransitionValues m36508c(@NonNull View view, boolean z) {
        TransitionSet transitionSet = this.f6100u;
        if (transitionSet != null) {
            return transitionSet.m36508c(view, z);
        }
        return (z ? this.f6098s : this.f6099t).f6138a.get(view);
    }

    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f6078F = new ArrayList<>();
            transition.f6098s = new TransitionValuesMaps();
            transition.f6099t = new TransitionValuesMaps();
            transition.f6102w = null;
            transition.f6103x = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: d */
    public Rect m36507d() {
        EpicenterCallback epicenterCallback = this.f6080H;
        if (epicenterCallback == null) {
            return null;
        }
        return epicenterCallback.mo36494a(this);
    }

    /* renamed from: c */
    public void mo36471c(View view) {
        if (!this.f6076D) {
            ArrayMap<Animator, AnimationInfo> j = m36501j();
            int size = j.size();
            WindowIdImpl d = ViewUtils.m36431d(view);
            for (int i = size - 1; i >= 0; i--) {
                AnimationInfo e = j.m41421e(i);
                if (e.f6107a != null && d.equals(e.f6110d)) {
                    AnimatorUtils.m36652a(j.m41422c(i));
                }
            }
            ArrayList<TransitionListener> arrayList = this.f6077E;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6077E.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((TransitionListener) arrayList2.get(i2)).mo7464c(this);
                }
            }
            this.f6075C = true;
        }
    }

    /* renamed from: b */
    public boolean m36512b(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.f6091l;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f6092m;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f6093n;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.f6093n.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (!(this.f6094o == null || ViewCompat.m39675B(view) == null || !this.f6094o.contains(ViewCompat.m39675B(view)))) {
            return false;
        }
        if ((this.f6087h.size() == 0 && this.f6088i.size() == 0 && (((arrayList = this.f6090k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f6089j) == null || arrayList2.isEmpty()))) || this.f6087h.contains(Integer.valueOf(id)) || this.f6088i.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f6089j;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.m39675B(view))) {
            return true;
        }
        if (this.f6090k != null) {
            for (int i2 = 0; i2 < this.f6090k.size(); i2++) {
                if (this.f6090k.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    /* renamed from: e */
    public EpicenterCallback m36506e() {
        return this.f6080H;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo36486a(long j) {
        this.f6085f = j;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public Transition mo36485a(@Nullable TimeInterpolator timeInterpolator) {
        this.f6086g = timeInterpolator;
        return this;
    }

    /* renamed from: a */
    public void m36514a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f6101v = f6070a;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!m36529a(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            } else if (m36513a(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.f6101v = (int[]) iArr.clone();
    }

    /* renamed from: b */
    public TransitionValues m36511b(View view, boolean z) {
        TransitionSet transitionSet = this.f6100u;
        if (transitionSet != null) {
            return transitionSet.m36511b(view, z);
        }
        ArrayList<TransitionValues> arrayList = z ? this.f6102w : this.f6103x;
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
            TransitionValues transitionValues = arrayList.get(i2);
            if (transitionValues == null) {
                return null;
            }
            if (transitionValues.f6136b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.f6103x : this.f6102w).get(i);
    }

    /* renamed from: a */
    public static boolean m36513a(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"RestrictedApi"})
    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6061c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long b = TypedArrayUtils.m40058b(obtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (b >= 0) {
            mo36486a(b);
        }
        long b2 = TypedArrayUtils.m40058b(obtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (b2 > 0) {
            mo36477b(b2);
        }
        int c = TypedArrayUtils.m40057c(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (c > 0) {
            mo36485a(AnimationUtils.loadInterpolator(context, c));
        }
        String a = TypedArrayUtils.m40065a(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (a != null) {
            m36514a(m36516a(a));
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final void m36520a(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, LongSparseArray<View> longSparseArray, LongSparseArray<View> longSparseArray2) {
        View b;
        int e = longSparseArray.m41457e();
        for (int i = 0; i < e; i++) {
            View c = longSparseArray.m41462c(i);
            if (c != null && m36512b(c) && (b = longSparseArray2.m41465b(longSparseArray.m41469a(i))) != null && m36512b(b)) {
                TransitionValues transitionValues = arrayMap.get(c);
                TransitionValues transitionValues2 = arrayMap2.get(b);
                if (!(transitionValues == null || transitionValues2 == null)) {
                    this.f6102w.add(transitionValues);
                    this.f6103x.add(transitionValues2);
                    arrayMap.remove(c);
                    arrayMap2.remove(b);
                }
            }
        }
    }

    @NonNull
    /* renamed from: b */
    public Transition mo36476b(@NonNull TransitionListener transitionListener) {
        ArrayList<TransitionListener> arrayList = this.f6077E;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(transitionListener);
        if (this.f6077E.size() == 0) {
            this.f6077E = null;
        }
        return this;
    }

    /* renamed from: b */
    public void mo36474b(TransitionValues transitionValues) {
        String[] a;
        if (this.f6079G != null && !transitionValues.f6135a.isEmpty() && (a = this.f6079G.mo36406a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a.length) {
                    z = true;
                    break;
                } else if (!transitionValues.f6135a.containsKey(a[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f6079G.mo36405a(transitionValues);
            }
        }
    }

    /* renamed from: a */
    public final void m36522a(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && m36512b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && m36512b(view)) {
                TransitionValues transitionValues = arrayMap.get(valueAt);
                TransitionValues transitionValues2 = arrayMap2.get(view);
                if (!(transitionValues == null || transitionValues2 == null)) {
                    this.f6102w.add(transitionValues);
                    this.f6103x.add(transitionValues2);
                    arrayMap.remove(valueAt);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: b */
    public String mo36473b(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f6085f != -1) {
            str2 = str2 + "dur(" + this.f6085f + ") ";
        }
        if (this.f6084e != -1) {
            str2 = str2 + "dly(" + this.f6084e + ") ";
        }
        if (this.f6086g != null) {
            str2 = str2 + "interp(" + this.f6086g + ") ";
        }
        if (this.f6087h.size() <= 0 && this.f6088i.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f6087h.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.f6087h.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.f6087h.get(i);
            }
            str3 = str4;
        }
        if (this.f6088i.size() > 0) {
            for (int i2 = 0; i2 < this.f6088i.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f6088i.get(i2);
            }
        }
        return str3 + ")";
    }

    /* renamed from: a */
    public final void m36521a(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2, ArrayMap<String, View> arrayMap3, ArrayMap<String, View> arrayMap4) {
        View view;
        int size = arrayMap3.size();
        for (int i = 0; i < size; i++) {
            View e = arrayMap3.m41421e(i);
            if (e != null && m36512b(e) && (view = arrayMap4.get(arrayMap3.m41422c(i))) != null && m36512b(view)) {
                TransitionValues transitionValues = arrayMap.get(e);
                TransitionValues transitionValues2 = arrayMap2.get(view);
                if (!(transitionValues == null || transitionValues2 == null)) {
                    this.f6102w.add(transitionValues);
                    this.f6103x.add(transitionValues2);
                    arrayMap.remove(e);
                    arrayMap2.remove(view);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m36523a(ArrayMap<View, TransitionValues> arrayMap, ArrayMap<View, TransitionValues> arrayMap2) {
        for (int i = 0; i < arrayMap.size(); i++) {
            TransitionValues e = arrayMap.m41421e(i);
            if (m36512b(e.f6136b)) {
                this.f6102w.add(e);
                this.f6103x.add(null);
            }
        }
        for (int i2 = 0; i2 < arrayMap2.size(); i2++) {
            TransitionValues e2 = arrayMap2.m41421e(i2);
            if (m36512b(e2.f6136b)) {
                this.f6103x.add(e2);
                this.f6102w.add(null);
            }
        }
    }

    /* renamed from: a */
    public final void m36517a(TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2) {
        ArrayMap<View, TransitionValues> arrayMap = new ArrayMap<>(transitionValuesMaps.f6138a);
        ArrayMap<View, TransitionValues> arrayMap2 = new ArrayMap<>(transitionValuesMaps2.f6138a);
        int i = 0;
        while (true) {
            int[] iArr = this.f6101v;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 == 1) {
                    m36510b(arrayMap, arrayMap2);
                } else if (i2 == 2) {
                    m36521a(arrayMap, arrayMap2, transitionValuesMaps.f6141d, transitionValuesMaps2.f6141d);
                } else if (i2 == 3) {
                    m36522a(arrayMap, arrayMap2, transitionValuesMaps.f6139b, transitionValuesMaps2.f6139b);
                } else if (i2 == 4) {
                    m36520a(arrayMap, arrayMap2, transitionValuesMaps.f6140c, transitionValuesMaps2.f6140c);
                }
                i++;
            } else {
                m36523a(arrayMap, arrayMap2);
                return;
            }
        }
    }

    /* renamed from: a */
    public void mo36483a(ViewGroup viewGroup, TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        int i;
        int i2;
        Animator a;
        View view;
        Animator animator;
        TransitionValues transitionValues;
        TransitionValues transitionValues2;
        Animator animator2;
        ArrayMap<Animator, AnimationInfo> j = m36501j();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j2 = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            TransitionValues transitionValues3 = arrayList.get(i3);
            TransitionValues transitionValues4 = arrayList2.get(i3);
            if (transitionValues3 != null && !transitionValues3.f6137c.contains(this)) {
                transitionValues3 = null;
            }
            if (transitionValues4 != null && !transitionValues4.f6137c.contains(this)) {
                transitionValues4 = null;
            }
            if (!(transitionValues3 == null && transitionValues4 == null)) {
                if ((transitionValues3 == null || transitionValues4 == null || mo36414a(transitionValues3, transitionValues4)) && (a = mo7451a(viewGroup, transitionValues3, transitionValues4)) != null) {
                    if (transitionValues4 != null) {
                        view = transitionValues4.f6136b;
                        String[] p = mo7447p();
                        if (p != null && p.length > 0) {
                            transitionValues2 = new TransitionValues(view);
                            i2 = size;
                            TransitionValues transitionValues5 = transitionValuesMaps2.f6138a.get(view);
                            if (transitionValues5 != null) {
                                for (int i4 = 0; i4 < p.length; i4++) {
                                    Map<String, Object> map = transitionValues2.f6135a;
                                    String str = p[i4];
                                    i3 = i3;
                                    Map<String, Object> map2 = transitionValues5.f6135a;
                                    transitionValues5 = transitionValues5;
                                    map.put(str, map2.get(p[i4]));
                                }
                            }
                            i = i3;
                            int size2 = j.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size2) {
                                    animator2 = a;
                                    break;
                                }
                                AnimationInfo animationInfo = j.get(j.m41422c(i5));
                                if (animationInfo.f6109c != null && animationInfo.f6107a == view && animationInfo.f6108b.equals(m36504g()) && animationInfo.f6109c.equals(transitionValues2)) {
                                    animator2 = null;
                                    break;
                                }
                                i5++;
                            }
                        } else {
                            i2 = size;
                            i = i3;
                            animator2 = a;
                            transitionValues2 = null;
                        }
                        animator = animator2;
                        transitionValues = transitionValues2;
                    } else {
                        i2 = size;
                        i = i3;
                        view = transitionValues3.f6136b;
                        animator = a;
                        transitionValues = null;
                    }
                    if (animator != null) {
                        TransitionPropagation transitionPropagation = this.f6079G;
                        if (transitionPropagation != null) {
                            long a2 = transitionPropagation.mo36487a(viewGroup, this, transitionValues3, transitionValues4);
                            sparseIntArray.put(this.f6078F.size(), (int) a2);
                            j2 = Math.min(a2, j2);
                        }
                        j2 = j2;
                        j.put(animator, new AnimationInfo(view, m36504g(), this, ViewUtils.m36431d(viewGroup), transitionValues));
                        this.f6078F.add(animator);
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
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator3 = this.f6078F.get(sparseIntArray.keyAt(i6));
                animator3.setStartDelay((sparseIntArray.valueAt(i6) - j2) + animator3.getStartDelay());
            }
        }
    }

    /* renamed from: a */
    public final void m36527a(Animator animator, final ArrayMap<Animator, AnimationInfo> arrayMap) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    arrayMap.remove(animator2);
                    Transition.this.f6073A.remove(animator2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    Transition.this.f6073A.add(animator2);
                }
            });
            m36528a(animator);
        }
    }

    @NonNull
    /* renamed from: a */
    public Transition mo36484a(@NonNull View view) {
        this.f6088i.add(view);
        return this;
    }

    /* renamed from: a */
    public void m36524a(ViewGroup viewGroup, boolean z) {
        ArrayMap<String, String> arrayMap;
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        m36515a(z);
        if ((this.f6087h.size() > 0 || this.f6088i.size() > 0) && (((arrayList = this.f6089j) == null || arrayList.isEmpty()) && ((arrayList2 = this.f6090k) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f6087h.size(); i++) {
                View findViewById = viewGroup.findViewById(this.f6087h.get(i).intValue());
                if (findViewById != null) {
                    TransitionValues transitionValues = new TransitionValues(findViewById);
                    if (z) {
                        mo7449c(transitionValues);
                    } else {
                        mo7450a(transitionValues);
                    }
                    transitionValues.f6137c.add(this);
                    mo36474b(transitionValues);
                    if (z) {
                        m36518a(this.f6098s, findViewById, transitionValues);
                    } else {
                        m36518a(this.f6099t, findViewById, transitionValues);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f6088i.size(); i2++) {
                View view = this.f6088i.get(i2);
                TransitionValues transitionValues2 = new TransitionValues(view);
                if (z) {
                    mo7449c(transitionValues2);
                } else {
                    mo7450a(transitionValues2);
                }
                transitionValues2.f6137c.add(this);
                mo36474b(transitionValues2);
                if (z) {
                    m36518a(this.f6098s, view, transitionValues2);
                } else {
                    m36518a(this.f6099t, view, transitionValues2);
                }
            }
        } else {
            m36526a((View) viewGroup, z);
        }
        if (!(z || (arrayMap = this.f6081I) == null)) {
            int size = arrayMap.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.f6098s.f6141d.remove(this.f6081I.m41422c(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.f6098s.f6141d.put(this.f6081I.m41421e(i4), view2);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m36518a(TransitionValuesMaps transitionValuesMaps, View view, TransitionValues transitionValues) {
        transitionValuesMaps.f6138a.put(view, transitionValues);
        int id = view.getId();
        if (id >= 0) {
            if (transitionValuesMaps.f6139b.indexOfKey(id) >= 0) {
                transitionValuesMaps.f6139b.put(id, null);
            } else {
                transitionValuesMaps.f6139b.put(id, view);
            }
        }
        String B = ViewCompat.m39675B(view);
        if (B != null) {
            if (transitionValuesMaps.f6141d.containsKey(B)) {
                transitionValuesMaps.f6141d.put(B, null);
            } else {
                transitionValuesMaps.f6141d.put(B, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (transitionValuesMaps.f6140c.m41461c(itemIdAtPosition) >= 0) {
                    View b = transitionValuesMaps.f6140c.m41465b(itemIdAtPosition);
                    if (b != null) {
                        ViewCompat.m39615c(b, false);
                        transitionValuesMaps.f6140c.m41460c(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.m39615c(view, true);
                transitionValuesMaps.f6140c.m41460c(itemIdAtPosition, view);
            }
        }
    }

    /* renamed from: a */
    public void m36515a(boolean z) {
        if (z) {
            this.f6098s.f6138a.clear();
            this.f6098s.f6139b.clear();
            this.f6098s.f6140c.m41470a();
            return;
        }
        this.f6099t.f6138a.clear();
        this.f6099t.f6139b.clear();
        this.f6099t.f6140c.m41470a();
    }

    /* renamed from: a */
    public final void m36526a(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.f6091l;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.f6092m;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class<?>> arrayList3 = this.f6093n;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.f6093n.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        TransitionValues transitionValues = new TransitionValues(view);
                        if (z) {
                            mo7449c(transitionValues);
                        } else {
                            mo7450a(transitionValues);
                        }
                        transitionValues.f6137c.add(this);
                        mo36474b(transitionValues);
                        if (z) {
                            m36518a(this.f6098s, view, transitionValues);
                        } else {
                            m36518a(this.f6099t, view, transitionValues);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.f6095p;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.f6096q;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class<?>> arrayList6 = this.f6097r;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.f6097r.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    m36526a(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m36525a(ViewGroup viewGroup) {
        AnimationInfo animationInfo;
        this.f6102w = new ArrayList<>();
        this.f6103x = new ArrayList<>();
        m36517a(this.f6098s, this.f6099t);
        ArrayMap<Animator, AnimationInfo> j = m36501j();
        int size = j.size();
        WindowIdImpl d = ViewUtils.m36431d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator c = j.m41422c(i);
            if (!(c == null || (animationInfo = j.get(c)) == null || animationInfo.f6107a == null || !d.equals(animationInfo.f6110d))) {
                TransitionValues transitionValues = animationInfo.f6109c;
                View view = animationInfo.f6107a;
                TransitionValues c2 = m36508c(view, true);
                TransitionValues b = m36511b(view, true);
                if (c2 == null && b == null) {
                    b = this.f6099t.f6138a.get(view);
                }
                if (!(c2 == null && b == null) && animationInfo.f6111e.mo36414a(transitionValues, b)) {
                    if (c.isRunning() || c.isStarted()) {
                        c.cancel();
                    } else {
                        j.remove(c);
                    }
                }
            }
        }
        mo36483a(viewGroup, this.f6098s, this.f6099t, this.f6102w, this.f6103x);
        mo36468q();
    }

    /* renamed from: a */
    public boolean mo36414a(@Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null) {
            return false;
        }
        String[] p = mo7447p();
        if (p != null) {
            for (String str : p) {
                if (!m36519a(transitionValues, transitionValues2, str)) {
                }
            }
            return false;
        }
        for (String str2 : transitionValues.f6135a.keySet()) {
            if (m36519a(transitionValues, transitionValues2, str2)) {
            }
        }
        return false;
        return true;
    }

    /* renamed from: a */
    public static boolean m36519a(TransitionValues transitionValues, TransitionValues transitionValues2, String str) {
        Object obj = transitionValues.f6135a.get(str);
        Object obj2 = transitionValues2.f6135a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    /* renamed from: a */
    public void m36528a(Animator animator) {
        if (animator == null) {
            m36530a();
            return;
        }
        if (m36509c() >= 0) {
            animator.setDuration(m36509c());
        }
        if (m36500k() >= 0) {
            animator.setStartDelay(m36500k() + animator.getStartDelay());
        }
        if (m36505f() != null) {
            animator.setInterpolator(m36505f());
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.Transition.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                Transition.this.m36530a();
                animator2.removeListener(this);
            }
        });
        animator.start();
    }

    /* renamed from: a */
    public void m36530a() {
        this.f6074B--;
        if (this.f6074B == 0) {
            ArrayList<TransitionListener> arrayList = this.f6077E;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f6077E.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((TransitionListener) arrayList2.get(i)).mo7452d(this);
                }
            }
            for (int i2 = 0; i2 < this.f6098s.f6140c.m41457e(); i2++) {
                View c = this.f6098s.f6140c.m41462c(i2);
                if (c != null) {
                    ViewCompat.m39615c(c, false);
                }
            }
            for (int i3 = 0; i3 < this.f6099t.f6140c.m41457e(); i3++) {
                View c2 = this.f6099t.f6140c.m41462c(i3);
                if (c2 != null) {
                    ViewCompat.m39615c(c2, false);
                }
            }
            this.f6076D = true;
        }
    }

    @NonNull
    /* renamed from: a */
    public Transition mo36481a(@NonNull TransitionListener transitionListener) {
        if (this.f6077E == null) {
            this.f6077E = new ArrayList<>();
        }
        this.f6077E.add(transitionListener);
        return this;
    }

    /* renamed from: a */
    public void mo19338a(@Nullable PathMotion pathMotion) {
        if (pathMotion == null) {
            this.f6082J = f6071b;
        } else {
            this.f6082J = pathMotion;
        }
    }

    /* renamed from: a */
    public void mo36482a(@Nullable EpicenterCallback epicenterCallback) {
        this.f6080H = epicenterCallback;
    }

    /* renamed from: a */
    public void mo36479a(@Nullable TransitionPropagation transitionPropagation) {
        this.f6079G = transitionPropagation;
    }
}
