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
import com.transitionseverywhere.utils.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class Transition implements Cloneable {
    private static final String V0 = "Transition";
    protected static final boolean W0 = false;
    public static final int X0 = 1;
    private static final int Y0 = 1;
    public static final int Z0 = 2;
    public static final int a1 = 3;
    public static final int b1 = 4;
    private static final int c1 = 4;
    private static final String d1 = "instance";
    private static final String e1 = "name";
    private static final String f1 = "viewName";
    private static final String g1 = "id";
    private static final String h1 = "itemId";
    private static final int[] i1 = {2, 1, 3, 4};
    private static final ThreadLocal<b.b.a<Animator, c>> j1 = new ThreadLocal<>();
    ArrayList<n> H0;
    ArrayList<n> I0;
    l R0;
    e S0;
    b.b.a<String, String> T0;
    private String o0 = getClass().getName();
    long p0 = -1;
    long q0 = -1;
    TimeInterpolator r0 = null;
    ArrayList<Integer> s0 = new ArrayList<>();
    ArrayList<View> t0 = new ArrayList<>();
    ArrayList<String> u0 = null;
    ArrayList<Class> v0 = null;
    ArrayList<Integer> w0 = null;
    ArrayList<View> x0 = null;
    ArrayList<Class> y0 = null;
    ArrayList<String> z0 = null;
    ArrayList<Integer> A0 = null;
    ArrayList<View> B0 = null;
    ArrayList<Class> C0 = null;
    private o D0 = new o();
    private o E0 = new o();
    TransitionSet F0 = null;
    int[] G0 = i1;
    ViewGroup J0 = null;
    boolean K0 = false;
    private ArrayList<Animator> L0 = new ArrayList<>();
    int M0 = 0;
    boolean N0 = false;
    private boolean O0 = false;
    ArrayList<f> P0 = null;
    ArrayList<Animator> Q0 = new ArrayList<>();
    PathMotion U0 = PathMotion.f9643a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {
        final /* synthetic */ b.b.a o0;

        a(b.b.a aVar) {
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
    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.d();
            animator.removeListener(this);
        }
    }

    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public View f9648a;

        /* renamed from: b  reason: collision with root package name */
        String f9649b;

        /* renamed from: c  reason: collision with root package name */
        n f9650c;

        /* renamed from: d  reason: collision with root package name */
        Object f9651d;
        Transition e;

        c(View view, String str, Transition transition, Object obj, n nVar) {
            this.f9648a = view;
            this.f9649b = str;
            this.f9650c = nVar;
            this.f9651d = obj;
            this.e = transition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class d {
        private d() {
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

    /* loaded from: classes2.dex */
    public static abstract class e {
        public abstract Rect a(Transition transition);
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a(Transition transition);

        void b(Transition transition);

        void c(Transition transition);

        void d(Transition transition);

        void e(Transition transition);
    }

    /* loaded from: classes2.dex */
    public static class g implements f {
        @Override // com.transitionseverywhere.Transition.f
        public void a(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void c(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void d(Transition transition) {
        }

        @Override // com.transitionseverywhere.Transition.f
        public void e(Transition transition) {
        }
    }

    public Transition() {
    }

    private static b.b.a<Animator, c> A() {
        b.b.a<Animator, c> aVar = j1.get();
        if (aVar != null) {
            return aVar;
        }
        b.b.a<Animator, c> aVar2 = new b.b.a<>();
        j1.set(aVar2);
        return aVar2;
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
            } else if (f1.equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if (h1.equalsIgnoreCase(trim)) {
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

    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        return null;
    }

    public abstract void a(n nVar);

    public Transition b(long j) {
        this.p0 = j;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n c(View view, boolean z) {
        TransitionSet transitionSet = this.F0;
        if (transitionSet != null) {
            return transitionSet.c(view, z);
        }
        ArrayList<n> arrayList = z ? this.H0 : this.I0;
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
            n nVar = arrayList.get(i2);
            if (nVar == null) {
                return null;
            }
            if (nVar.f9679a == view) {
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

    public void c(int i, boolean z) {
    }

    public abstract void c(n nVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public void cancel() {
        for (int size = this.L0.size() - 1; size >= 0; size--) {
            this.L0.get(size).cancel();
        }
        ArrayList<f> arrayList = this.P0;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.P0.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((f) arrayList2.get(i)).a(this);
            }
        }
    }

    public long e() {
        return this.q0;
    }

    public Rect f() {
        e eVar = this.S0;
        if (eVar == null) {
            return null;
        }
        return eVar.a(this);
    }

    public e g() {
        return this.S0;
    }

    public TimeInterpolator h() {
        return this.r0;
    }

    public String i() {
        return this.o0;
    }

    public b.b.a<String, String> j() {
        return this.T0;
    }

    public PathMotion k() {
        return this.U0;
    }

    public l l() {
        return this.R0;
    }

    public long m() {
        return this.p0;
    }

    public List<Integer> n() {
        return this.s0;
    }

    public List<String> o() {
        return this.u0;
    }

    public List<Class> p() {
        return this.v0;
    }

    public List<String> q() {
        return this.u0;
    }

    public List<View> r() {
        return this.t0;
    }

    public String[] s() {
        return null;
    }

    public String toString() {
        return c("");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void y() {
        z();
        b.b.a<Animator, c> A = A();
        Iterator<Animator> it = this.Q0.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (A.containsKey(next)) {
                z();
                a(next, A);
            }
        }
        this.Q0.clear();
        d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void z() {
        if (this.M0 == 0) {
            ArrayList<f> arrayList = this.P0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.P0.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((f) arrayList2.get(i)).d(this);
                }
            }
            this.O0 = false;
        }
        this.M0++;
    }

    private void b(b.b.a<View, n> aVar, b.b.a<View, n> aVar2) {
        n remove;
        View view;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View b2 = aVar.b(size);
            if (!(b2 == null || !b(b2) || (remove = aVar2.remove(b2)) == null || (view = remove.f9679a) == null || !b(view))) {
                this.H0.add(aVar.c(size));
                this.I0.add(remove);
            }
        }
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
                        n nVar = new n();
                        nVar.f9679a = view;
                        if (z) {
                            c(nVar);
                        } else {
                            a(nVar);
                        }
                        nVar.f9681c.add(this);
                        b(nVar);
                        if (z) {
                            a(this.D0, view, nVar);
                        } else {
                            a(this.E0, view, nVar);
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

    public Transition a(long j) {
        this.q0 = j;
        return this;
    }

    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            try {
                transition.Q0 = new ArrayList<>();
                transition.D0 = new o();
                transition.E0 = new o();
                transition.H0 = null;
                transition.I0 = null;
                return transition;
            } catch (CloneNotSupportedException unused) {
                return transition;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public Transition a(TimeInterpolator timeInterpolator) {
        this.r0 = timeInterpolator;
        return this;
    }

    public Transition a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.G0 = i1;
        } else {
            for (int i = 0; i < iArr.length; i++) {
                if (!c(iArr[i])) {
                    throw new IllegalArgumentException("matches contains invalid value");
                } else if (a(iArr, i)) {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
            this.G0 = (int[]) iArr.clone();
        }
        return this;
    }

    public void c(View view) {
        if (!this.O0) {
            synchronized (j1) {
                b.b.a<Animator, c> A = A();
                int size = A.size();
                if (view != null) {
                    Object e2 = n.e(view);
                    for (int i = size - 1; i >= 0; i--) {
                        c d2 = A.d(i);
                        if (!(d2.f9648a == null || e2 == null || !e2.equals(d2.f9651d))) {
                            com.transitionseverywhere.utils.a.b(A.b(i));
                        }
                    }
                }
            }
            ArrayList<f> arrayList = this.P0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.P0.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((f) arrayList2.get(i2)).c(this);
                }
            }
            this.N0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        if (view == null) {
            return false;
        }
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
        String c2 = n.c(view);
        ArrayList<String> arrayList6 = this.z0;
        if (!(arrayList6 == null || c2 == null || !arrayList6.contains(c2))) {
            return false;
        }
        if ((this.s0.size() == 0 && this.t0.size() == 0 && (((arrayList = this.v0) == null || arrayList.isEmpty()) && ((arrayList2 = this.u0) == null || arrayList2.isEmpty()))) || this.s0.contains(Integer.valueOf(id)) || this.t0.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList7 = this.u0;
        if (arrayList7 != null && arrayList7.contains(c2)) {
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

    private void a(b.b.a<View, n> aVar, b.b.a<View, n> aVar2, b.b.f<View> fVar, b.b.f<View> fVar2) {
        View c2;
        int e2 = fVar.e();
        for (int i = 0; i < e2; i++) {
            View c3 = fVar.c(i);
            if (c3 != null && b(c3) && (c2 = fVar2.c(fVar.a(i))) != null && b(c2)) {
                n nVar = aVar.get(c3);
                n nVar2 = aVar2.get(c2);
                if (!(nVar == null || nVar2 == null)) {
                    this.H0.add(nVar);
                    this.I0.add(nVar2);
                    aVar.remove(c3);
                    aVar2.remove(c2);
                }
            }
        }
    }

    public Transition d(View view) {
        if (view != null) {
            this.t0.remove(view);
        }
        return this;
    }

    public n d(View view, boolean z) {
        TransitionSet transitionSet = this.F0;
        if (transitionSet != null) {
            return transitionSet.d(view, z);
        }
        return (z ? this.D0 : this.E0).f9682a.get(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
        this.M0--;
        if (this.M0 == 0) {
            ArrayList<f> arrayList = this.P0;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.P0.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((f) arrayList2.get(i)).b(this);
                }
            }
            for (int i2 = 0; i2 < this.D0.f9684c.e(); i2++) {
                View c2 = this.D0.f9684c.c(i2);
                if (n.f(c2)) {
                    n.b(c2, false);
                }
            }
            for (int i3 = 0; i3 < this.E0.f9684c.e(); i3++) {
                View c3 = this.E0.f9684c.c(i3);
                if (n.f(c3)) {
                    n.b(c3, false);
                }
            }
            this.O0 = true;
        }
    }

    private void a(b.b.a<View, n> aVar, b.b.a<View, n> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View valueAt = sparseArray.valueAt(i);
            if (valueAt != null && b(valueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && b(view)) {
                n nVar = aVar.get(valueAt);
                n nVar2 = aVar2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.H0.add(nVar);
                    this.I0.add(nVar2);
                    aVar.remove(valueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    public boolean c() {
        return this.K0;
    }

    public void e(View view) {
        if (this.N0) {
            if (!this.O0) {
                b.b.a<Animator, c> A = A();
                int size = A.size();
                Object e2 = n.e(view);
                for (int i = size - 1; i >= 0; i--) {
                    c d2 = A.d(i);
                    if (!(d2.f9648a == null || e2 == null || !e2.equals(d2.f9651d))) {
                        com.transitionseverywhere.utils.a.c(A.b(i));
                    }
                }
                ArrayList<f> arrayList = this.P0;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.P0.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((f) arrayList2.get(i2)).e(this);
                    }
                }
            }
            this.N0 = false;
        }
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

    public Transition b(String str) {
        ArrayList<String> arrayList;
        if (!(str == null || (arrayList = this.u0) == null)) {
            arrayList.remove(str);
        }
        return this;
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Transition);
        long j = obtainStyledAttributes.getInt(R.styleable.Transition_duration, -1);
        if (j >= 0) {
            a(j);
        } else {
            long j2 = obtainStyledAttributes.getInt(R.styleable.Transition_android_duration, -1);
            if (j2 >= 0) {
                a(j2);
            }
        }
        long j3 = obtainStyledAttributes.getInt(R.styleable.Transition_startDelay, -1);
        if (j3 > 0) {
            b(j3);
        }
        int resourceId = obtainStyledAttributes.getResourceId(R.styleable.Transition_interpolator, 0);
        if (resourceId > 0) {
            a(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            int resourceId2 = obtainStyledAttributes.getResourceId(R.styleable.Transition_android_interpolator, 0);
            if (resourceId2 > 0) {
                a(AnimationUtils.loadInterpolator(context, resourceId2));
            }
        }
        String string = obtainStyledAttributes.getString(R.styleable.Transition_matchOrder);
        if (string != null) {
            a(d(string));
        }
        obtainStyledAttributes.recycle();
    }

    public Transition b(int i) {
        if (i > 0) {
            this.s0.remove(Integer.valueOf(i));
        }
        return this;
    }

    public Transition b(int i, boolean z) {
        if (i >= 0) {
            this.w0 = a(this.w0, Integer.valueOf(i), z);
        }
        return this;
    }

    public Transition b(View view, boolean z) {
        this.x0 = a(this.x0, view, z);
        return this;
    }

    public Transition b(Class cls, boolean z) {
        this.y0 = a(this.y0, cls, z);
        return this;
    }

    public Transition b(Class cls) {
        if (cls != null) {
            this.v0.remove(cls);
        }
        return this;
    }

    public Transition b(f fVar) {
        ArrayList<f> arrayList = this.P0;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.P0.size() == 0) {
            this.P0 = null;
        }
        return this;
    }

    private void a(b.b.a<View, n> aVar, b.b.a<View, n> aVar2, b.b.a<String, View> aVar3, b.b.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View d2 = aVar3.d(i);
            if (d2 != null && b(d2) && (view = aVar4.get(aVar3.b(i))) != null && b(view)) {
                n nVar = aVar.get(d2);
                n nVar2 = aVar2.get(view);
                if (!(nVar == null || nVar2 == null)) {
                    this.H0.add(nVar);
                    this.I0.add(nVar2);
                    aVar.remove(d2);
                    aVar2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(n nVar) {
        String[] a2;
        if (this.R0 != null && !nVar.f9680b.isEmpty() && (a2 = this.R0.a()) != null) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= a2.length) {
                    z = true;
                    break;
                } else if (!nVar.f9680b.containsKey(a2[i])) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.R0.a(nVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Transition b(ViewGroup viewGroup) {
        this.J0 = viewGroup;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        this.K0 = z;
    }

    private void a(b.b.a<View, n> aVar, b.b.a<View, n> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            this.H0.add(aVar.d(i));
            this.I0.add(null);
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            this.I0.add(aVar2.d(i2));
            this.H0.add(null);
        }
    }

    private void a(o oVar, o oVar2) {
        b.b.a<View, n> aVar = new b.b.a<>(oVar.f9682a);
        b.b.a<View, n> aVar2 = new b.b.a<>(oVar2.f9682a);
        int i = 0;
        while (true) {
            int[] iArr = this.G0;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 == 1) {
                    b(aVar, aVar2);
                } else if (i2 == 2) {
                    a(aVar, aVar2, oVar.f9685d, oVar2.f9685d);
                } else if (i2 == 3) {
                    a(aVar, aVar2, oVar.f9683b, oVar2.f9683b);
                } else if (i2 == 4) {
                    a(aVar, aVar2, oVar.f9684c, oVar2.f9684c);
                }
                i++;
            } else {
                a(aVar, aVar2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(ViewGroup viewGroup, o oVar, o oVar2, ArrayList<n> arrayList, ArrayList<n> arrayList2) {
        Animator a2;
        View view;
        Animator animator;
        n nVar;
        b.b.a<Animator, c> A = A();
        this.Q0.size();
        SparseArray sparseArray = new SparseArray();
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        int i = 0;
        while (i < size) {
            n nVar2 = arrayList.get(i);
            n nVar3 = arrayList2.get(i);
            if (nVar2 != null && !nVar2.f9681c.contains(this)) {
                nVar2 = null;
            }
            if (nVar3 != null && !nVar3.f9681c.contains(this)) {
                nVar3 = null;
            }
            if (!(nVar2 == null && nVar3 == null)) {
                if ((nVar2 == null || nVar3 == null || a(nVar2, nVar3)) && (a2 = a(viewGroup, nVar2, nVar3)) != null) {
                    if (nVar3 != null) {
                        view = nVar3.f9679a;
                        String[] s = s();
                        if (view == null || s == null || s.length <= 0) {
                            size = size;
                            i = i;
                            animator = a2;
                            nVar = null;
                        } else {
                            nVar = new n();
                            nVar.f9679a = view;
                            animator = a2;
                            size = size;
                            n nVar4 = oVar2.f9682a.get(view);
                            if (nVar4 != null) {
                                int i2 = 0;
                                while (i2 < s.length) {
                                    nVar.f9680b.put(s[i2], nVar4.f9680b.get(s[i2]));
                                    i2++;
                                    i = i;
                                    nVar4 = nVar4;
                                }
                            }
                            synchronized (j1) {
                                int size2 = A.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= size2) {
                                        break;
                                    }
                                    c cVar = A.get(A.b(i3));
                                    if (cVar.f9650c != null && cVar.f9648a == view && (((cVar.f9649b == null && i() == null) || (cVar.f9649b != null && cVar.f9649b.equals(i()))) && cVar.f9650c.equals(nVar))) {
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
                        view = nVar2.f9679a;
                        animator = a2;
                        nVar = null;
                    }
                    if (animator != null) {
                        l lVar = this.R0;
                        if (lVar != null) {
                            long a3 = lVar.a(viewGroup, this, nVar2, nVar3);
                            sparseArray.put(this.Q0.size(), Long.valueOf(a3));
                            j = Math.min(a3, j);
                        }
                        A.put(animator, new c(view, i(), this, n.e(viewGroup), nVar));
                        this.Q0.add(animator);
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
                Animator animator2 = this.Q0.get(sparseArray.keyAt(i4));
                animator2.setStartDelay((((Long) sparseArray.valueAt(i4)).longValue() - j) + animator2.getStartDelay());
            }
        }
    }

    private void a(Animator animator, b.b.a<Animator, c> aVar) {
        if (animator != null) {
            animator.addListener(new a(aVar));
            a(animator);
        }
    }

    public Transition a(int i) {
        if (i > 0) {
            this.s0.add(Integer.valueOf(i));
        }
        return this;
    }

    public Transition a(String str) {
        if (str != null) {
            if (this.u0 == null) {
                this.u0 = new ArrayList<>();
            }
            this.u0.add(str);
        }
        return this;
    }

    public Transition a(Class cls) {
        if (cls != null) {
            if (this.v0 == null) {
                this.v0 = new ArrayList<>();
            }
            this.v0.add(cls);
        }
        return this;
    }

    public Transition a(String str, boolean z) {
        this.z0 = a(this.z0, str, z);
        return this;
    }

    public Transition a(int i, boolean z) {
        if (i >= 0) {
            this.A0 = a(this.A0, Integer.valueOf(i), z);
        }
        return this;
    }

    public Transition a(View view, boolean z) {
        this.B0 = a(this.B0, view, z);
        return this;
    }

    private static <T> ArrayList<T> a(ArrayList<T> arrayList, T t, boolean z) {
        if (t == null) {
            return arrayList;
        }
        if (z) {
            return d.a(arrayList, t);
        }
        return d.b(arrayList, t);
    }

    public Transition a(Class cls, boolean z) {
        this.C0 = a(this.C0, cls, z);
        return this;
    }

    public Transition a(View view) {
        this.t0.add(view);
        return this;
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
                    n nVar = new n();
                    nVar.f9679a = findViewById;
                    if (z) {
                        c(nVar);
                    } else {
                        a(nVar);
                    }
                    nVar.f9681c.add(this);
                    b(nVar);
                    if (z) {
                        a(this.D0, findViewById, nVar);
                    } else {
                        a(this.E0, findViewById, nVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.t0.size(); i2++) {
                View view = this.t0.get(i2);
                n nVar2 = new n();
                nVar2.f9679a = view;
                if (z) {
                    c(nVar2);
                } else {
                    a(nVar2);
                }
                nVar2.f9681c.add(this);
                b(nVar2);
                if (z) {
                    a(this.D0, view, nVar2);
                } else {
                    a(this.E0, view, nVar2);
                }
            }
        } else {
            e(viewGroup, z);
        }
        if (!(z || (aVar = this.T0) == null)) {
            int size = aVar.size();
            ArrayList arrayList3 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList3.add(this.D0.f9685d.remove(this.T0.b(i3)));
            }
            for (int i4 = 0; i4 < size; i4++) {
                View view2 = (View) arrayList3.get(i4);
                if (view2 != null) {
                    this.D0.f9685d.put(this.T0.d(i4), view2);
                }
            }
        }
    }

    static void a(o oVar, View view, n nVar) {
        oVar.f9682a.put(view, nVar);
        int id = view.getId();
        if (id >= 0) {
            if (oVar.f9683b.indexOfKey(id) >= 0) {
                oVar.f9683b.put(id, null);
            } else {
                oVar.f9683b.put(id, view);
            }
        }
        String c2 = n.c(view);
        if (c2 != null) {
            if (oVar.f9685d.containsKey(c2)) {
                oVar.f9685d.put(c2, null);
            } else {
                oVar.f9685d.put(c2, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (oVar.f9684c.d(itemIdAtPosition) >= 0) {
                    View c3 = oVar.f9684c.c(itemIdAtPosition);
                    if (c3 != null) {
                        n.b(c3, false);
                        oVar.f9684c.c(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                n.b(view, true);
                oVar.f9684c.c(itemIdAtPosition, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        if (z) {
            this.D0.f9682a.clear();
            this.D0.f9683b.clear();
            this.D0.f9684c.c();
            this.D0.f9685d.clear();
            this.H0 = null;
            return;
        }
        this.E0.f9682a.clear();
        this.E0.f9683b.clear();
        this.E0.f9684c.c();
        this.E0.f9685d.clear();
        this.I0 = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ViewGroup viewGroup) {
        c cVar;
        this.H0 = new ArrayList<>();
        this.I0 = new ArrayList<>();
        a(this.D0, this.E0);
        b.b.a<Animator, c> A = A();
        synchronized (j1) {
            int size = A.size();
            Object e2 = n.e(viewGroup);
            for (int i = size - 1; i >= 0; i--) {
                Animator b2 = A.b(i);
                if (!(b2 == null || (cVar = A.get(b2)) == null || cVar.f9648a == null || cVar.f9651d != e2)) {
                    n nVar = cVar.f9650c;
                    View view = cVar.f9648a;
                    n d2 = d(view, true);
                    n c2 = c(view, true);
                    if (d2 == null && c2 == null) {
                        c2 = this.E0.f9682a.get(view);
                    }
                    if (!(d2 == null && c2 == null) && cVar.e.a(nVar, c2)) {
                        if (!b2.isRunning() && !com.transitionseverywhere.utils.a.a(b2)) {
                            A.remove(b2);
                        }
                        b2.cancel();
                    }
                }
            }
        }
        a(viewGroup, this.D0, this.E0, this.H0, this.I0);
        y();
    }

    public boolean a(n nVar, n nVar2) {
        if (nVar == null || nVar2 == null) {
            return false;
        }
        String[] s = s();
        if (s != null) {
            for (String str : s) {
                if (!a(nVar, nVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : nVar.f9680b.keySet()) {
            if (a(nVar, nVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    private static boolean a(n nVar, n nVar2, String str) {
        if (nVar.f9680b.containsKey(str) != nVar2.f9680b.containsKey(str)) {
            return false;
        }
        Object obj = nVar.f9680b.get(str);
        Object obj2 = nVar2.f9680b.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    protected void a(Animator animator) {
        if (animator == null) {
            d();
            return;
        }
        if (e() >= 0) {
            animator.setDuration(e());
        }
        if (m() >= 0) {
            animator.setStartDelay(m() + animator.getStartDelay());
        }
        if (h() != null) {
            animator.setInterpolator(h());
        }
        animator.addListener(new b());
        animator.start();
    }

    public Transition a(f fVar) {
        if (this.P0 == null) {
            this.P0 = new ArrayList<>();
        }
        this.P0.add(fVar);
        return this;
    }

    public Transition a(e eVar) {
        this.S0 = eVar;
        return this;
    }

    public Transition a(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.U0 = PathMotion.f9643a;
        } else {
            this.U0 = pathMotion;
        }
        return this;
    }

    public Transition a(l lVar) {
        this.R0 = lVar;
        return this;
    }

    public void a(b.b.a<String, String> aVar) {
        this.T0 = aVar;
    }
}
