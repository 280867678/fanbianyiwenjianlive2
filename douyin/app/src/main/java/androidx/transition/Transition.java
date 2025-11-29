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
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    private static final String V0 = "Transition";
    static final boolean W0 = false;
    public static final int X0 = 1;
    private static final int Y0 = 1;
    public static final int Z0 = 2;
    public static final int a1 = 3;
    public static final int b1 = 4;
    private static final int c1 = 4;
    private static final String d1 = "instance";
    private static final String e1 = "name";
    private static final String f1 = "id";
    private static final String g1 = "itemId";
    private static final int[] h1 = {2, 1, 3, 4};
    private static final PathMotion i1 = new a();
    private static ThreadLocal<b.b.a<Animator, d>> j1 = new ThreadLocal<>();
    private ArrayList<w> H0;
    private ArrayList<w> I0;
    u R0;
    private f S0;
    private b.b.a<String, String> T0;
    private String o0 = getClass().getName();
    private long p0 = -1;
    long q0 = -1;
    private TimeInterpolator r0 = null;
    ArrayList<Integer> s0 = new ArrayList<>();
    ArrayList<View> t0 = new ArrayList<>();
    private ArrayList<String> u0 = null;
    private ArrayList<Class> v0 = null;
    private ArrayList<Integer> w0 = null;
    private ArrayList<View> x0 = null;
    private ArrayList<Class> y0 = null;
    private ArrayList<String> z0 = null;
    private ArrayList<Integer> A0 = null;
    private ArrayList<View> B0 = null;
    private ArrayList<Class> C0 = null;
    private x D0 = new x();
    private x E0 = new x();
    TransitionSet F0 = null;
    private int[] G0 = h1;
    private ViewGroup J0 = null;
    boolean K0 = false;
    ArrayList<Animator> L0 = new ArrayList<>();
    private int M0 = 0;
    private boolean N0 = false;
    private boolean O0 = false;
    private ArrayList<g> P0 = null;
    private ArrayList<Animator> Q0 = new ArrayList<>();
    private PathMotion U0 = i1;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface MatchOrder {
    }

    /* loaded from: classes.dex */
    static class a extends PathMotion {
        a() {
        }

        @Override // androidx.transition.PathMotion
        public Path a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        final /* synthetic */ b.b.a o0;

        b(b.b.a aVar) {
            this.o0 = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.o0.remove(animator);
            Transition.this.L0.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.L0.add(animator);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.c();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        View f1978a;

        /* renamed from: b  reason: collision with root package name */
        String f1979b;

        /* renamed from: c  reason: collision with root package name */
        w f1980c;

        /* renamed from: d  reason: collision with root package name */
        q0 f1981d;
        Transition e;

        d(View view, String str, Transition transition, q0 q0Var, w wVar) {
            this.f1978a = view;
            this.f1979b = str;
            this.f1980c = wVar;
            this.f1981d = q0Var;
            this.e = transition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e {
        private e() {
        }

        static <T> ArrayList<T> a(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        static <T> ArrayList<T> b(ArrayList<T> arrayList, T t) {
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

    /* loaded from: classes.dex */
    public static abstract class f {
        public abstract Rect a(@NonNull Transition transition);
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(@NonNull Transition transition);

        void b(@NonNull Transition transition);

        void c(@NonNull Transition transition);

        void d(@NonNull Transition transition);

        void e(@NonNull Transition transition);
    }

    public Transition() {
    }

    private static boolean c(int i) {
        return i >= 1 && i <= 4;
    }

    private static int[] d(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if (d1.equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (g1.equalsIgnoreCase(trim)) {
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

    private void e(View view, boolean z) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.w0;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.x0;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.y0;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            if (this.y0.get(i).isInstance(view)) {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        w wVar = new w();
                        wVar.f2070b = view;
                        if (z) {
                            c(wVar);
                        } else {
                            a(wVar);
                        }
                        wVar.f2071c.add(this);
                        b(wVar);
                        if (z) {
                            a(this.D0, view, wVar);
                        } else {
                            a(this.E0, view, wVar);
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.A0;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.B0;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.C0;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        if (this.C0.get(i2).isInstance(view)) {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                    e(viewGroup.getChildAt(i3), z);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static b.b.a<Animator, d> s() {
        b.b.a<Animator, d> aVar = j1.get();
        if (aVar != null) {
            return aVar;
        }
        b.b.a<Animator, d> aVar2 = new b.b.a<>();
        j1.set(aVar2);
        return aVar2;
    }

    @Nullable
    public Animator a(@NonNull ViewGroup viewGroup, @Nullable w wVar, @Nullable w wVar2) {
        return null;
    }

    @NonNull
    public Transition a(long j) {
        this.q0 = j;
        return this;
    }

    public abstract void a(@NonNull w wVar);

    @NonNull
    public Transition b(long j) {
        this.p0 = j;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w c(View view, boolean z) {
        TransitionSet transitionSet = this.F0;
        if (transitionSet != null) {
            return transitionSet.c(view, z);
        }
        ArrayList<w> arrayList = z ? this.H0 : this.I0;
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
            w wVar = arrayList.get(i2);
            if (wVar == null) {
                return null;
            }
            if (wVar.f2070b == view) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i < 0) {
            return null;
        }
        return (z ? this.I0 : this.H0).get(i);
    }

    public abstract void c(@NonNull w wVar);

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void cancel() {
        for (int size = this.L0.size() - 1; size >= 0; size--) {
            this.L0.get(size).cancel();
        }
        ArrayList<g> arrayList = this.P0;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.P0.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((g) arrayList2.get(i)).d(this);
            }
        }
    }

    @Nullable
    public f f() {
        return this.S0;
    }

    @Nullable
    public TimeInterpolator g() {
        return this.r0;
    }

    @NonNull
    public String h() {
        return this.o0;
    }

    @NonNull
    public PathMotion i() {
        return this.U0;
    }

    @Nullable
    public u j() {
        return this.R0;
    }

    public long k() {
        return this.p0;
    }

    @NonNull
    public List<Integer> l() {
        return this.s0;
    }

    @Nullable
    public List<String> m() {
        return this.u0;
    }

    @Nullable
    public List<Class> n() {
        return this.v0;
    }

    @NonNull
    public List<View> o() {
        return this.t0;
    }

    @Nullable
    public String[] p() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void q() {
        r();
        b.b.a<Animator, d> s = s();
        Iterator<Animator> it = this.Q0.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (s.containsKey(next)) {
                r();
                a(next, s);
            }
        }
        this.Q0.clear();
        c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void r() {
        if (this.M0 == 0) {
            ArrayList<g> arrayList = this.P0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.P0.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((g) arrayList2.get(i)).a(this);
                }
            }
            this.O0 = false;
        }
        this.M0++;
    }

    public String toString() {
        return c("");
    }

    private void b(b.b.a<View, w> aVar, b.b.a<View, w> aVar2) {
        w remove;
        View view;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View b2 = aVar.b(size);
            if (!(b2 == null || !b(b2) || (remove = aVar2.remove(b2)) == null || (view = remove.f2070b) == null || !b(view))) {
                this.H0.add(aVar.c(size));
                this.I0.add(remove);
            }
        }
    }

    @NonNull
    public Transition a(@Nullable TimeInterpolator timeInterpolator) {
        this.r0 = timeInterpolator;
        return this;
    }

    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.Q0 = new ArrayList<>();
            transition.D0 = new x();
            transition.E0 = new x();
            transition.H0 = null;
            transition.I0 = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public void a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.G0 = h1;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!c(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            } else if (a(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.G0 = (int[]) iArr.clone();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void c(View view) {
        if (!this.O0) {
            b.b.a<Animator, d> s = s();
            int size = s.size();
            q0 d2 = i0.d(view);
            for (int i = size - 1; i >= 0; i--) {
                d d3 = s.d(i);
                if (d3.f1978a != null && d2.equals(d3.f1981d)) {
                    androidx.transition.a.a(s.b(i));
                }
            }
            ArrayList<g> arrayList = this.P0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.P0.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((g) arrayList2.get(i2)).b(this);
                }
            }
            this.N0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.w0;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.x0;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.y0;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.y0.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (!(this.z0 == null || ViewCompat.V(view) == null || !this.z0.contains(ViewCompat.V(view)))) {
            return false;
        }
        if ((this.s0.size() == 0 && this.t0.size() == 0 && (((arrayList = this.v0) == null || arrayList.isEmpty()) && ((arrayList2 = this.u0) == null || arrayList2.isEmpty()))) || this.s0.contains(Integer.valueOf(id)) || this.t0.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.u0;
        if (arrayList6 != null && arrayList6.contains(ViewCompat.V(view))) {
            return true;
        }
        if (this.v0 != null) {
            for (int i2 = 0; i2 < this.v0.size(); i2++) {
                if (this.v0.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean a(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    private void a(b.b.a<View, w> aVar, b.b.a<View, w> aVar2, b.b.f<View> fVar, b.b.f<View> fVar2) {
        View c2;
        int e2 = fVar.e();
        for (int i = 0; i < e2; i++) {
            View c3 = fVar.c(i);
            if (c3 != null && b(c3) && (c2 = fVar2.c(fVar.a(i))) != null && b(c2)) {
                w wVar = aVar.get(c3);
                w wVar2 = aVar2.get(c2);
                if (!(wVar == null || wVar2 == null)) {
                    this.H0.add(wVar);
                    this.I0.add(wVar2);
                    aVar.remove(c3);
                    aVar2.remove(c2);
                }
            }
        }
    }

    public long d() {
        return this.q0;
    }

    @NonNull
    public Transition d(@NonNull View view) {
        this.t0.remove(view);
        return this;
    }

    @Nullable
    public w d(@NonNull View view, boolean z) {
        TransitionSet transitionSet = this.F0;
        if (transitionSet != null) {
            return transitionSet.d(view, z);
        }
        return (z ? this.D0 : this.E0).f2072a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void c() {
        this.M0--;
        if (this.M0 == 0) {
            ArrayList<g> arrayList = this.P0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.P0.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((g) arrayList2.get(i)).c(this);
                }
            }
            for (int i2 = 0; i2 < this.D0.f2074c.e(); i2++) {
                View c2 = this.D0.f2074c.c(i2);
                if (c2 != null) {
                    ViewCompat.e(c2, false);
                }
            }
            for (int i3 = 0; i3 < this.E0.f2074c.e(); i3++) {
                View c3 = this.E0.f2074c.c(i3);
                if (c3 != null) {
                    ViewCompat.e(c3, false);
                }
            }
            this.O0 = true;
        }
    }

    private void a(b.b.a<View, w> aVar, b.b.a<View, w> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && b(view)) {
                w wVar = aVar.get(valueAt);
                w wVar2 = aVar2.get(view);
                if (!(wVar == null || wVar2 == null)) {
                    this.H0.add(wVar);
                    this.I0.add(wVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void e(View view) {
        if (this.N0) {
            if (!this.O0) {
                b.b.a<Animator, d> s = s();
                int size = s.size();
                q0 d2 = i0.d(view);
                for (int i = size - 1; i >= 0; i--) {
                    d d3 = s.d(i);
                    if (d3.f1978a != null && d2.equals(d3.f1981d)) {
                        androidx.transition.a.b(s.b(i));
                    }
                }
                ArrayList<g> arrayList = this.P0;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.P0.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((g) arrayList2.get(i2)).e(this);
                    }
                }
            }
            this.N0 = false;
        }
    }

    @NonNull
    public Transition b(@IdRes int i) {
        if (i != 0) {
            this.s0.remove(Integer.valueOf(i));
        }
        return this;
    }

    @NonNull
    public Transition b(@NonNull String str) {
        ArrayList<String> arrayList = this.u0;
        if (arrayList != null) {
            arrayList.remove(str);
        }
        return this;
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f2031c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long b2 = androidx.core.content.res.g.b(obtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (b2 >= 0) {
            a(b2);
        }
        long b3 = androidx.core.content.res.g.b(obtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (b3 > 0) {
            b(b3);
        }
        int c2 = androidx.core.content.res.g.c(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (c2 > 0) {
            a(AnimationUtils.loadInterpolator(context, c2));
        }
        String a2 = androidx.core.content.res.g.a(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (a2 != null) {
            a(d(a2));
        }
        obtainStyledAttributes.recycle();
    }

    @NonNull
    public Transition b(@NonNull Class cls) {
        ArrayList<Class> arrayList = this.v0;
        if (arrayList != null) {
            arrayList.remove(cls);
        }
        return this;
    }

    @NonNull
    public Transition b(@NonNull View view, boolean z) {
        this.x0 = a(this.x0, view, z);
        return this;
    }

    @NonNull
    public Transition b(@IdRes int i, boolean z) {
        this.w0 = a(this.w0, i, z);
        return this;
    }

    @NonNull
    public Transition b(@NonNull Class cls, boolean z) {
        this.y0 = a(this.y0, cls, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ViewGroup viewGroup) {
        d dVar;
        this.H0 = new ArrayList<>();
        this.I0 = new ArrayList<>();
        a(this.D0, this.E0);
        b.b.a<Animator, d> s = s();
        int size = s.size();
        q0 d2 = i0.d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator b2 = s.b(i);
            if (!(b2 == null || (dVar = s.get(b2)) == null || dVar.f1978a == null || !d2.equals(dVar.f1981d))) {
                w wVar = dVar.f1980c;
                View view = dVar.f1978a;
                w d3 = d(view, true);
                w c2 = c(view, true);
                if (!(d3 == null && c2 == null) && dVar.e.a(wVar, c2)) {
                    if (b2.isRunning() || b2.isStarted()) {
                        b2.cancel();
                    } else {
                        s.remove(b2);
                    }
                }
            }
        }
        a(viewGroup, this.D0, this.E0, this.H0, this.I0);
        q();
    }

    private void a(b.b.a<View, w> aVar, b.b.a<View, w> aVar2, b.b.a<String, View> aVar3, b.b.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View d2 = aVar3.d(i);
            if (d2 != null && b(d2) && (view = aVar4.get(aVar3.b(i))) != null && b(view)) {
                w wVar = aVar.get(d2);
                w wVar2 = aVar2.get(view);
                if (!(wVar == null || wVar2 == null)) {
                    this.H0.add(wVar);
                    this.I0.add(wVar2);
                    aVar.remove(d2);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Transition c(ViewGroup viewGroup) {
        this.J0 = viewGroup;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.q0 != -1) {
            str2 = str2 + "dur(" + this.q0 + ") ";
        }
        if (this.p0 != -1) {
            str2 = str2 + "dly(" + this.p0 + ") ";
        }
        if (this.r0 != null) {
            str2 = str2 + "interp(" + this.r0 + ") ";
        }
        if (this.s0.size() <= 0 && this.t0.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.s0.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.s0.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.s0.get(i);
            }
            str3 = str4;
        }
        if (this.t0.size() > 0) {
            for (int i2 = 0; i2 < this.t0.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.t0.get(i2);
            }
        }
        return str3 + ")";
    }

    @Nullable
    public Rect e() {
        f fVar = this.S0;
        if (fVar == null) {
            return null;
        }
        return fVar.a(this);
    }

    private void a(b.b.a<View, w> aVar, b.b.a<View, w> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            w d2 = aVar.d(i);
            if (b(d2.f2070b)) {
                this.H0.add(d2);
                this.I0.add(null);
            }
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            w d3 = aVar2.d(i2);
            if (b(d3.f2070b)) {
                this.I0.add(d3);
                this.H0.add(null);
            }
        }
    }

    @NonNull
    public Transition b(@NonNull g gVar) {
        ArrayList<g> arrayList = this.P0;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(gVar);
        if (this.P0.size() == 0) {
            this.P0 = null;
        }
        return this;
    }

    private void a(x xVar, x xVar2) {
        b.b.a<View, w> aVar = new b.b.a<>(xVar.f2072a);
        b.b.a<View, w> aVar2 = new b.b.a<>(xVar2.f2072a);
        int i = 0;
        while (true) {
            int[] iArr = this.G0;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 == 1) {
                    b(aVar, aVar2);
                } else if (i2 == 2) {
                    a(aVar, aVar2, xVar.f2075d, xVar2.f2075d);
                } else if (i2 == 3) {
                    a(aVar, aVar2, xVar.f2073b, xVar2.f2073b);
                } else if (i2 == 4) {
                    a(aVar, aVar2, xVar.f2074c, xVar2.f2074c);
                }
                i++;
            } else {
                a(aVar, aVar2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(w wVar) {
        String[] a2;
        if (this.R0 != null && !wVar.f2069a.isEmpty() && (a2 = this.R0.a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a2.length) {
                    z = true;
                    break;
                } else if (!wVar.f2069a.containsKey(a2[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.R0.a(wVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        this.K0 = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(ViewGroup viewGroup, x xVar, x xVar2, ArrayList<w> arrayList, ArrayList<w> arrayList2) {
        Animator a2;
        View view;
        Animator animator;
        w wVar;
        b.b.a<Animator, d> s = s();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i = 0;
        while (i < size) {
            w wVar2 = arrayList.get(i);
            w wVar3 = arrayList2.get(i);
            if (wVar2 != null && !wVar2.f2071c.contains(this)) {
                wVar2 = null;
            }
            if (wVar3 != null && !wVar3.f2071c.contains(this)) {
                wVar3 = null;
            }
            if (!(wVar2 == null && wVar3 == null)) {
                if ((wVar2 == null || wVar3 == null || a(wVar2, wVar3)) && (a2 = a(viewGroup, wVar2, wVar3)) != null) {
                    if (wVar3 != null) {
                        view = wVar3.f2070b;
                        String[] p = p();
                        if (view == null || p == null || p.length <= 0) {
                            size = size;
                            i = i;
                            animator = a2;
                            wVar = null;
                        } else {
                            wVar = new w();
                            wVar.f2070b = view;
                            size = size;
                            w wVar4 = xVar2.f2072a.get(view);
                            if (wVar4 != null) {
                                int i2 = 0;
                                while (i2 < p.length) {
                                    wVar.f2069a.put(p[i2], wVar4.f2069a.get(p[i2]));
                                    i2++;
                                    i = i;
                                    wVar4 = wVar4;
                                }
                            }
                            int size2 = s.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    animator = a2;
                                    break;
                                }
                                d dVar = s.get(s.b(i3));
                                if (dVar.f1980c != null && dVar.f1978a == view && dVar.f1979b.equals(h()) && dVar.f1980c.equals(wVar)) {
                                    animator = null;
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        size = size;
                        i = i;
                        view = wVar2.f2070b;
                        animator = a2;
                        wVar = null;
                    }
                    if (animator != null) {
                        u uVar = this.R0;
                        if (uVar != null) {
                            long a3 = uVar.a(viewGroup, this, wVar2, wVar3);
                            sparseIntArray.put(this.Q0.size(), (int) a3);
                            j = Math.min(a3, j);
                        }
                        s.put(animator, new d(view, h(), this, i0.d(viewGroup), wVar));
                        this.Q0.add(animator);
                    }
                    i++;
                }
            }
            size = size;
            i = i;
            i++;
        }
        if (j != 0) {
            for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                Animator animator2 = this.Q0.get(sparseIntArray.keyAt(i4));
                animator2.setStartDelay((sparseIntArray.valueAt(i4) - j) + animator2.getStartDelay());
            }
        }
    }

    private void a(Animator animator, b.b.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            a(animator);
        }
    }

    @NonNull
    public Transition a(@NonNull View view) {
        this.t0.add(view);
        return this;
    }

    @NonNull
    public Transition a(@IdRes int i) {
        if (i != 0) {
            this.s0.add(Integer.valueOf(i));
        }
        return this;
    }

    @NonNull
    public Transition a(@NonNull String str) {
        if (this.u0 == null) {
            this.u0 = new ArrayList<>();
        }
        this.u0.add(str);
        return this;
    }

    @NonNull
    public Transition a(@NonNull Class cls) {
        if (this.v0 == null) {
            this.v0 = new ArrayList<>();
        }
        this.v0.add(cls);
        return this;
    }

    private static <T> ArrayList<T> a(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return e.a(arrayList, t);
        }
        return e.b(arrayList, t);
    }

    @NonNull
    public Transition a(@NonNull String str, boolean z) {
        this.z0 = a(this.z0, str, z);
        return this;
    }

    @NonNull
    public Transition a(@NonNull View view, boolean z) {
        this.B0 = a(this.B0, view, z);
        return this;
    }

    @NonNull
    public Transition a(@IdRes int i, boolean z) {
        this.A0 = a(this.A0, i, z);
        return this;
    }

    private ArrayList<Integer> a(ArrayList<Integer> arrayList, int i, boolean z) {
        if (i <= 0) {
            return arrayList;
        }
        if (z) {
            return e.a(arrayList, Integer.valueOf(i));
        }
        return e.b(arrayList, Integer.valueOf(i));
    }

    private ArrayList<View> a(ArrayList<View> arrayList, View view, boolean z) {
        if (view == null) {
            return arrayList;
        }
        if (z) {
            return e.a(arrayList, view);
        }
        return e.b(arrayList, view);
    }

    @NonNull
    public Transition a(@NonNull Class cls, boolean z) {
        this.C0 = a(this.C0, cls, z);
        return this;
    }

    private ArrayList<Class> a(ArrayList<Class> arrayList, Class cls, boolean z) {
        if (cls == null) {
            return arrayList;
        }
        if (z) {
            return e.a(arrayList, cls);
        }
        return e.b(arrayList, cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ViewGroup viewGroup, boolean z) {
        b.b.a<String, String> aVar;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        a(z);
        if ((this.s0.size() > 0 || this.t0.size() > 0) && (((arrayList = this.u0) == null || arrayList.isEmpty()) && ((arrayList2 = this.v0) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.s0.size(); i++) {
                View findViewById = viewGroup.findViewById(this.s0.get(i).intValue());
                if (findViewById != null) {
                    w wVar = new w();
                    wVar.f2070b = findViewById;
                    if (z) {
                        c(wVar);
                    } else {
                        a(wVar);
                    }
                    wVar.f2071c.add(this);
                    b(wVar);
                    if (z) {
                        a(this.D0, findViewById, wVar);
                    } else {
                        a(this.E0, findViewById, wVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.t0.size(); i2++) {
                View view = this.t0.get(i2);
                w wVar2 = new w();
                wVar2.f2070b = view;
                if (z) {
                    c(wVar2);
                } else {
                    a(wVar2);
                }
                wVar2.f2071c.add(this);
                b(wVar2);
                if (z) {
                    a(this.D0, view, wVar2);
                } else {
                    a(this.E0, view, wVar2);
                }
            }
        } else {
            e(viewGroup, z);
        }
        if (!(z || (aVar = this.T0) == null)) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.D0.f2075d.remove(this.T0.b(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.D0.f2075d.put(this.T0.d(i4), view2);
                }
            }
        }
    }

    private static void a(x xVar, View view, w wVar) {
        xVar.f2072a.put(view, wVar);
        int id = view.getId();
        if (id >= 0) {
            if (xVar.f2073b.indexOfKey(id) >= 0) {
                xVar.f2073b.put(id, null);
            } else {
                xVar.f2073b.put(id, view);
            }
        }
        String V = ViewCompat.V(view);
        if (V != null) {
            if (xVar.f2075d.containsKey(V)) {
                xVar.f2075d.put(V, null);
            } else {
                xVar.f2075d.put(V, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (xVar.f2074c.d(itemIdAtPosition) >= 0) {
                    View c2 = xVar.f2074c.c(itemIdAtPosition);
                    if (c2 != null) {
                        ViewCompat.e(c2, false);
                        xVar.f2074c.c(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                ViewCompat.e(view, true);
                xVar.f2074c.c(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        if (z) {
            this.D0.f2072a.clear();
            this.D0.f2073b.clear();
            this.D0.f2074c.c();
            return;
        }
        this.E0.f2072a.clear();
        this.E0.f2073b.clear();
        this.E0.f2074c.c();
    }

    public boolean a(@Nullable w wVar, @Nullable w wVar2) {
        if (wVar == null || wVar2 == null) {
            return false;
        }
        String[] p = p();
        if (p != null) {
            for (String str : p) {
                if (!a(wVar, wVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : wVar.f2069a.keySet()) {
            if (a(wVar, wVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    private static boolean a(w wVar, w wVar2, String str) {
        Object obj = wVar.f2069a.get(str);
        Object obj2 = wVar2.f2069a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected void a(Animator animator) {
        if (animator == null) {
            c();
            return;
        }
        if (d() >= 0) {
            animator.setDuration(d());
        }
        if (k() >= 0) {
            animator.setStartDelay(k());
        }
        if (g() != null) {
            animator.setInterpolator(g());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(ViewGroup viewGroup) {
        b.b.a<Animator, d> s = s();
        int size = s.size();
        if (viewGroup != null) {
            q0 d2 = i0.d(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                d d3 = s.d(i);
                if (!(d3.f1978a == null || d2 == null || !d2.equals(d3.f1981d))) {
                    s.b(i).end();
                }
            }
        }
    }

    @NonNull
    public Transition a(@NonNull g gVar) {
        if (this.P0 == null) {
            this.P0 = new ArrayList<>();
        }
        this.P0.add(gVar);
        return this;
    }

    public void a(@Nullable PathMotion pathMotion) {
        if (pathMotion == null) {
            this.U0 = i1;
        } else {
            this.U0 = pathMotion;
        }
    }

    public void a(@Nullable f fVar) {
        this.S0 = fVar;
    }

    public void a(@Nullable u uVar) {
        this.R0 = uVar;
    }
}
