package a.l.a;

import a.l.a.p;
import a.l.a.s;
import a.n.d;
import a.n.p;
import a.n.q;
import a.n.r;
import a.n.t;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import com.junge.algorithmAide.db.DaoMaster;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class k extends a.l.a.j implements LayoutInflater.Factory2 {
    public static final Interpolator H = new DecelerateInterpolator(2.5f);
    public static final Interpolator I = new DecelerateInterpolator(1.5f);
    public ArrayList<Boolean> A;
    public ArrayList<Fragment> B;
    public ArrayList<j> E;
    public p F;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<h> f1022d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1023e;
    public ArrayList<a.l.a.a> i;
    public ArrayList<Fragment> j;
    public OnBackPressedDispatcher k;
    public ArrayList<a.l.a.a> m;
    public ArrayList<Integer> n;
    public a.l.a.i q;
    public a.l.a.f r;
    public Fragment s;
    public Fragment t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public ArrayList<a.l.a.a> z;

    /* renamed from: f  reason: collision with root package name */
    public int f1024f = 0;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList<Fragment> f1025g = new ArrayList<>();
    public final HashMap<String, Fragment> h = new HashMap<>();
    public final a.a.b l = new a(false);
    public final CopyOnWriteArrayList<f> o = new CopyOnWriteArrayList<>();
    public int p = 0;
    public Bundle C = null;
    public SparseArray<Parcelable> D = null;
    public Runnable G = new b();

    /* loaded from: classes.dex */
    public class a extends a.a.b {
        public a(boolean z) {
            super(z);
        }

        @Override // a.a.b
        public void a() {
            k kVar = k.this;
            kVar.S();
            if (kVar.l.f0a) {
                kVar.d();
            } else {
                kVar.k.b();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.S();
        }
    }

    /* loaded from: classes.dex */
    public class c extends a.l.a.h {
        public c() {
        }

        @Override // a.l.a.h
        public Fragment a(ClassLoader classLoader, String str) {
            a.l.a.i iVar = k.this.q;
            Context context = iVar.f1016c;
            iVar.getClass();
            Object obj = Fragment.U;
            try {
                return (Fragment) a.l.a.h.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e2) {
                throw new Fragment.b(b.a.a.a.a.f("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
            } catch (InstantiationException e3) {
                throw new Fragment.b(b.a.a.a.a.f("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
            } catch (NoSuchMethodException e4) {
                throw new Fragment.b(b.a.a.a.a.f("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e4);
            } catch (InvocationTargetException e5) {
                throw new Fragment.b(b.a.a.a.a.f("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e5);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final Animation f1029a;

        /* renamed from: b  reason: collision with root package name */
        public final Animator f1030b;

        public d(Animator animator) {
            this.f1029a = null;
            this.f1030b = animator;
        }

        public d(Animation animation) {
            this.f1029a = animation;
            this.f1030b = null;
        }
    }

    /* loaded from: classes.dex */
    public static class e extends AnimationSet implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final ViewGroup f1031b;

        /* renamed from: c  reason: collision with root package name */
        public final View f1032c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1033d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f1034e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f1035f = true;

        public e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f1031b = viewGroup;
            this.f1032c = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f1035f = true;
            if (this.f1033d) {
                return !this.f1034e;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f1033d = true;
                a.h.j.k.a(this.f1031b, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f2) {
            this.f1035f = true;
            if (this.f1033d) {
                return !this.f1034e;
            }
            if (!super.getTransformation(j, transformation, f2)) {
                this.f1033d = true;
                a.h.j.k.a(this.f1031b, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1033d || !this.f1035f) {
                this.f1031b.endViewTransition(this.f1032c);
                this.f1034e = true;
                return;
            }
            this.f1035f = false;
            this.f1031b.post(this);
        }
    }

    /* loaded from: classes.dex */
    public static final class f {
    }

    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public static final int[] f1036a = {16842755, 16842960, 16842961};
    }

    /* loaded from: classes.dex */
    public interface h {
        boolean a(ArrayList<a.l.a.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* loaded from: classes.dex */
    public class i implements h {

        /* renamed from: a  reason: collision with root package name */
        public final String f1037a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1038b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1039c;

        public i(String str, int i, int i2) {
            this.f1037a = str;
            this.f1038b = i;
            this.f1039c = i2;
        }

        @Override // a.l.a.k.h
        public boolean a(ArrayList<a.l.a.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = k.this.t;
            if (fragment == null || this.f1038b >= 0 || this.f1037a != null || !fragment.i().d()) {
                return k.this.h0(arrayList, arrayList2, this.f1037a, this.f1038b, this.f1039c);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class j implements Fragment.c {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f1041a;

        /* renamed from: b  reason: collision with root package name */
        public final a.l.a.a f1042b;

        /* renamed from: c  reason: collision with root package name */
        public int f1043c;

        public j(a.l.a.a aVar, boolean z) {
            this.f1041a = z;
            this.f1042b = aVar;
        }

        public void a() {
            boolean z = this.f1043c > 0;
            k kVar = this.f1042b.r;
            int size = kVar.f1025g.size();
            for (int i = 0; i < size; i++) {
                kVar.f1025g.get(i).Z(null);
            }
            a.l.a.a aVar = this.f1042b;
            aVar.r.l(aVar, this.f1041a, !z, true);
        }
    }

    public static d b0(float f2, float f3, float f4, float f5) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(H);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f4, f5);
        alphaAnimation.setInterpolator(I);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new d(animationSet);
    }

    public void A(Fragment fragment, Context context, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.A(fragment, context, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void B(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.B(fragment, bundle, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void C(Fragment fragment, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.C(fragment, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void D(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.D(fragment, bundle, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void E(Fragment fragment, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.E(fragment, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void F(Fragment fragment, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.F(fragment, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void G(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.G(fragment, view, bundle, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void H(Fragment fragment, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.H(fragment, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public boolean I(MenuItem menuItem) {
        if (this.p < 1) {
            return false;
        }
        for (int i2 = 0; i2 < this.f1025g.size(); i2++) {
            Fragment fragment = this.f1025g.get(i2);
            if (fragment != null) {
                if (!fragment.z && fragment.u.I(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void J(Menu menu) {
        if (this.p >= 1) {
            for (int i2 = 0; i2 < this.f1025g.size(); i2++) {
                Fragment fragment = this.f1025g.get(i2);
                if (fragment != null && !fragment.z) {
                    fragment.u.J(menu);
                }
            }
        }
    }

    public final void K(Fragment fragment) {
        if (fragment != null && this.h.get(fragment.f1757f) == fragment) {
            boolean Y = fragment.s.Y(fragment);
            Boolean bool = fragment.k;
            if (bool == null || bool.booleanValue() != Y) {
                fragment.k = Boolean.valueOf(Y);
                fragment.G(Y);
                k kVar = fragment.u;
                kVar.s0();
                kVar.K(kVar.t);
            }
        }
    }

    public void L(boolean z) {
        int size = this.f1025g.size();
        while (true) {
            size--;
            if (size >= 0) {
                Fragment fragment = this.f1025g.get(size);
                if (fragment != null) {
                    fragment.u.L(z);
                }
            } else {
                return;
            }
        }
    }

    public boolean M(Menu menu) {
        if (this.p < 1) {
            return false;
        }
        boolean z = false;
        for (int i2 = 0; i2 < this.f1025g.size(); i2++) {
            Fragment fragment = this.f1025g.get(i2);
            if (fragment != null && fragment.O(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Finally extract failed */
    public final void N(int i2) {
        try {
            this.f1023e = true;
            d0(i2, false);
            this.f1023e = false;
            S();
        } catch (Throwable th) {
            this.f1023e = false;
            throw th;
        }
    }

    public void O() {
        if (this.y) {
            this.y = false;
            q0();
        }
    }

    public void P(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        String str2;
        String e2 = b.a.a.a.a.e(str, "    ");
        if (!this.h.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (Fragment fragment : this.h.values()) {
                printWriter.print(str);
                printWriter.println(fragment);
                if (fragment != null) {
                    printWriter.print(e2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(fragment.w));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(fragment.x));
                    printWriter.print(" mTag=");
                    printWriter.println(fragment.y);
                    printWriter.print(e2);
                    printWriter.print("mState=");
                    printWriter.print(fragment.f1753b);
                    printWriter.print(" mWho=");
                    printWriter.print(fragment.f1757f);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(fragment.r);
                    printWriter.print(e2);
                    printWriter.print("mAdded=");
                    printWriter.print(fragment.l);
                    printWriter.print(" mRemoving=");
                    printWriter.print(fragment.m);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(fragment.n);
                    printWriter.print(" mInLayout=");
                    printWriter.println(fragment.o);
                    printWriter.print(e2);
                    printWriter.print("mHidden=");
                    printWriter.print(fragment.z);
                    printWriter.print(" mDetached=");
                    printWriter.print(fragment.A);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(fragment.C);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(e2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(fragment.B);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(fragment.I);
                    if (fragment.s != null) {
                        printWriter.print(e2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(fragment.s);
                    }
                    if (fragment.t != null) {
                        printWriter.print(e2);
                        printWriter.print("mHost=");
                        printWriter.println(fragment.t);
                    }
                    if (fragment.v != null) {
                        printWriter.print(e2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(fragment.v);
                    }
                    if (fragment.f1758g != null) {
                        printWriter.print(e2);
                        printWriter.print("mArguments=");
                        printWriter.println(fragment.f1758g);
                    }
                    if (fragment.f1754c != null) {
                        printWriter.print(e2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(fragment.f1754c);
                    }
                    if (fragment.f1755d != null) {
                        printWriter.print(e2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(fragment.f1755d);
                    }
                    Object obj = fragment.h;
                    if (obj == null) {
                        k kVar = fragment.s;
                        obj = (kVar == null || (str2 = fragment.i) == null) ? null : (Fragment) kVar.h.get(str2);
                    }
                    if (obj != null) {
                        printWriter.print(e2);
                        printWriter.print("mTarget=");
                        printWriter.print(obj);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(fragment.j);
                    }
                    if (fragment.n() != 0) {
                        printWriter.print(e2);
                        printWriter.print("mNextAnim=");
                        printWriter.println(fragment.n());
                    }
                    if (fragment.E != null) {
                        printWriter.print(e2);
                        printWriter.print("mContainer=");
                        printWriter.println(fragment.E);
                    }
                    if (fragment.F != null) {
                        printWriter.print(e2);
                        printWriter.print("mView=");
                        printWriter.println(fragment.F);
                    }
                    if (fragment.G != null) {
                        printWriter.print(e2);
                        printWriter.print("mInnerView=");
                        printWriter.println(fragment.F);
                    }
                    if (fragment.f() != null) {
                        printWriter.print(e2);
                        printWriter.print("mAnimatingAway=");
                        printWriter.println(fragment.f());
                        printWriter.print(e2);
                        printWriter.print("mStateAfterAnimating=");
                        printWriter.println(fragment.u());
                    }
                    if (fragment.j() != null) {
                        a.o.a.a.b(fragment).a(e2, fileDescriptor, printWriter, strArr);
                    }
                    printWriter.print(e2);
                    printWriter.println("Child " + fragment.u + ":");
                    fragment.u.P(b.a.a.a.a.e(e2, "  "), fileDescriptor, printWriter, strArr);
                }
            }
        }
        int size5 = this.f1025g.size();
        if (size5 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size5; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(this.f1025g.get(i2).toString());
            }
        }
        ArrayList<Fragment> arrayList = this.j;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size4; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(this.j.get(i3).toString());
            }
        }
        ArrayList<a.l.a.a> arrayList2 = this.i;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size3; i4++) {
                a.l.a.a aVar = this.i.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.h(e2, printWriter, true);
            }
        }
        synchronized (this) {
            ArrayList<a.l.a.a> arrayList3 = this.m;
            if (arrayList3 != null && (size2 = arrayList3.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i5 = 0; i5 < size2; i5++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println((a.l.a.a) this.m.get(i5));
                }
            }
            ArrayList<Integer> arrayList4 = this.n;
            if (arrayList4 != null && arrayList4.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.n.toArray()));
            }
        }
        ArrayList<h> arrayList5 = this.f1022d;
        if (arrayList5 != null && (size = arrayList5.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i6 = 0; i6 < size; i6++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println((h) this.f1022d.get(i6));
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.q);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.r);
        if (this.s != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.s);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.p);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.v);
        printWriter.print(" mStopped=");
        printWriter.print(this.w);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.x);
        if (this.u) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.u);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Q(a.l.a.k.h r2, boolean r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L_0x0005
            r1.j()
        L_0x0005:
            monitor-enter(r1)
            boolean r0 = r1.x     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x0024
            a.l.a.i r0 = r1.q     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x000f
            goto L_0x0024
        L_0x000f:
            java.util.ArrayList<a.l.a.k$h> r3 = r1.f1022d     // Catch: all -> 0x0030
            if (r3 != 0) goto L_0x001a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x0030
            r3.<init>()     // Catch: all -> 0x0030
            r1.f1022d = r3     // Catch: all -> 0x0030
        L_0x001a:
            java.util.ArrayList<a.l.a.k$h> r3 = r1.f1022d     // Catch: all -> 0x0030
            r3.add(r2)     // Catch: all -> 0x0030
            r1.n0()     // Catch: all -> 0x0030
            monitor-exit(r1)     // Catch: all -> 0x0030
            return
        L_0x0024:
            if (r3 == 0) goto L_0x0028
            monitor-exit(r1)     // Catch: all -> 0x0030
            return
        L_0x0028:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: all -> 0x0030
            java.lang.String r3 = "Activity has been destroyed"
            r2.<init>(r3)     // Catch: all -> 0x0030
            throw r2     // Catch: all -> 0x0030
        L_0x0030:
            r2 = move-exception
            monitor-exit(r1)     // Catch: all -> 0x0030
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: a.l.a.k.Q(a.l.a.k$h, boolean):void");
    }

    public final void R(boolean z) {
        if (this.f1023e) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.q == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        } else if (Looper.myLooper() == this.q.f1017d.getLooper()) {
            if (!z) {
                j();
            }
            if (this.z == null) {
                this.z = new ArrayList<>();
                this.A = new ArrayList<>();
            }
            this.f1023e = true;
            try {
                U(null, null);
            } finally {
                this.f1023e = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    /* JADX WARN: Finally extract failed */
    public boolean S() {
        boolean z;
        R(true);
        boolean z2 = false;
        while (true) {
            ArrayList<a.l.a.a> arrayList = this.z;
            ArrayList<Boolean> arrayList2 = this.A;
            synchronized (this) {
                ArrayList<h> arrayList3 = this.f1022d;
                if (!(arrayList3 == null || arrayList3.size() == 0)) {
                    int size = this.f1022d.size();
                    z = false;
                    for (int i2 = 0; i2 < size; i2++) {
                        z |= this.f1022d.get(i2).a(arrayList, arrayList2);
                    }
                    this.f1022d.clear();
                    this.q.f1017d.removeCallbacks(this.G);
                }
                z = false;
            }
            if (z) {
                this.f1023e = true;
                try {
                    j0(this.z, this.A);
                    k();
                    z2 = true;
                } catch (Throwable th) {
                    k();
                    throw th;
                }
            } else {
                s0();
                O();
                i();
                return z2;
            }
        }
    }

    public final void T(ArrayList<a.l.a.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        ArrayList<Boolean> arrayList3 = arrayList2;
        boolean z2 = arrayList.get(i2).q;
        ArrayList<Fragment> arrayList4 = this.B;
        if (arrayList4 == null) {
            this.B = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.B.addAll(this.f1025g);
        Fragment fragment = this.t;
        int i8 = i2;
        boolean z3 = false;
        while (true) {
            int i9 = 1;
            if (i8 < i3) {
                a.l.a.a aVar = arrayList.get(i8);
                int i10 = 3;
                if (!arrayList3.get(i8).booleanValue()) {
                    ArrayList<Fragment> arrayList5 = this.B;
                    int i11 = 0;
                    while (i11 < aVar.f1076a.size()) {
                        s.a aVar2 = aVar.f1076a.get(i11);
                        int i12 = aVar2.f1083a;
                        if (i12 != i9) {
                            if (i12 == 2) {
                                Fragment fragment2 = aVar2.f1084b;
                                int i13 = fragment2.x;
                                boolean z4 = false;
                                for (int size = arrayList5.size() - 1; size >= 0; size--) {
                                    Fragment fragment3 = arrayList5.get(size);
                                    if (fragment3.x != i13) {
                                        i13 = i13;
                                    } else if (fragment3 == fragment2) {
                                        i13 = i13;
                                        z4 = true;
                                    } else {
                                        if (fragment3 == fragment) {
                                            i13 = i13;
                                            aVar.f1076a.add(i11, new s.a(9, fragment3));
                                            i11++;
                                            fragment = null;
                                        } else {
                                            i13 = i13;
                                        }
                                        s.a aVar3 = new s.a(3, fragment3);
                                        aVar3.f1085c = aVar2.f1085c;
                                        aVar3.f1087e = aVar2.f1087e;
                                        aVar3.f1086d = aVar2.f1086d;
                                        aVar3.f1088f = aVar2.f1088f;
                                        aVar.f1076a.add(i11, aVar3);
                                        arrayList5.remove(fragment3);
                                        i11++;
                                    }
                                }
                                if (z4) {
                                    aVar.f1076a.remove(i11);
                                    i11--;
                                } else {
                                    i7 = 1;
                                    aVar2.f1083a = 1;
                                    arrayList5.add(fragment2);
                                    i11 += i7;
                                    i10 = 3;
                                    i9 = 1;
                                }
                            } else if (i12 == i10 || i12 == 6) {
                                arrayList5.remove(aVar2.f1084b);
                                Fragment fragment4 = aVar2.f1084b;
                                if (fragment4 == fragment) {
                                    aVar.f1076a.add(i11, new s.a(9, fragment4));
                                    i11++;
                                    fragment = null;
                                }
                            } else if (i12 != 7) {
                                if (i12 == 8) {
                                    aVar.f1076a.add(i11, new s.a(9, fragment));
                                    i11++;
                                    fragment = aVar2.f1084b;
                                }
                            }
                            i7 = 1;
                            i11 += i7;
                            i10 = 3;
                            i9 = 1;
                        }
                        i7 = 1;
                        arrayList5.add(aVar2.f1084b);
                        i11 += i7;
                        i10 = 3;
                        i9 = 1;
                    }
                } else {
                    int i14 = 1;
                    ArrayList<Fragment> arrayList6 = this.B;
                    int size2 = aVar.f1076a.size() - 1;
                    while (size2 >= 0) {
                        s.a aVar4 = aVar.f1076a.get(size2);
                        int i15 = aVar4.f1083a;
                        if (i15 != i14) {
                            if (i15 != 3) {
                                switch (i15) {
                                    case 8:
                                        fragment = null;
                                        break;
                                    case 9:
                                        fragment = aVar4.f1084b;
                                        break;
                                    case 10:
                                        aVar4.h = aVar4.f1089g;
                                        break;
                                }
                                size2--;
                                i14 = 1;
                            }
                            arrayList6.add(aVar4.f1084b);
                            size2--;
                            i14 = 1;
                        }
                        arrayList6.remove(aVar4.f1084b);
                        size2--;
                        i14 = 1;
                    }
                }
                z3 = z3 || aVar.h;
                i8++;
                arrayList3 = arrayList2;
            } else {
                this.B.clear();
                if (!z2) {
                    x.o(this, arrayList, arrayList2, i2, i3, false);
                }
                int i16 = i2;
                while (i16 < i3) {
                    a.l.a.a aVar5 = arrayList.get(i16);
                    if (arrayList2.get(i16).booleanValue()) {
                        aVar5.f(-1);
                        aVar5.j(i16 == i3 + (-1));
                    } else {
                        aVar5.f(1);
                        aVar5.i();
                    }
                    i16++;
                }
                if (z2) {
                    a.e.c<Fragment> cVar = new a.e.c<>();
                    e(cVar);
                    i4 = i2;
                    int i17 = i3;
                    for (int i18 = i3 - 1; i18 >= i4; i18--) {
                        a.l.a.a aVar6 = arrayList.get(i18);
                        boolean booleanValue = arrayList2.get(i18).booleanValue();
                        int i19 = 0;
                        while (true) {
                            if (i19 >= aVar6.f1076a.size()) {
                                z = false;
                            } else if (a.l.a.a.m(aVar6.f1076a.get(i19))) {
                                z = true;
                            } else {
                                i19++;
                            }
                        }
                        if (z && !aVar6.l(arrayList, i18 + 1, i3)) {
                            if (this.E == null) {
                                this.E = new ArrayList<>();
                            }
                            j jVar = new j(aVar6, booleanValue);
                            this.E.add(jVar);
                            for (int i20 = 0; i20 < aVar6.f1076a.size(); i20++) {
                                s.a aVar7 = aVar6.f1076a.get(i20);
                                if (a.l.a.a.m(aVar7)) {
                                    aVar7.f1084b.Z(jVar);
                                }
                            }
                            if (booleanValue) {
                                aVar6.i();
                            } else {
                                aVar6.j(false);
                            }
                            i17--;
                            if (i18 != i17) {
                                arrayList.remove(i18);
                                arrayList.add(i17, aVar6);
                            }
                            e(cVar);
                        }
                    }
                    int i21 = cVar.f564d;
                    for (int i22 = 0; i22 < i21; i22++) {
                        Fragment fragment5 = (Fragment) cVar.f563c[i22];
                        if (!fragment5.l) {
                            View S = fragment5.S();
                            fragment5.M = S.getAlpha();
                            S.setAlpha(0.0f);
                        }
                    }
                    i5 = i17;
                } else {
                    i4 = i2;
                    i5 = i3;
                }
                if (i5 != i4 && z2) {
                    x.o(this, arrayList, arrayList2, i2, i5, true);
                    d0(this.p, true);
                }
                while (i4 < i3) {
                    a.l.a.a aVar8 = arrayList.get(i4);
                    if (arrayList2.get(i4).booleanValue() && (i6 = aVar8.t) >= 0) {
                        synchronized (this) {
                            this.m.set(i6, null);
                            if (this.n == null) {
                                this.n = new ArrayList<>();
                            }
                            this.n.add(Integer.valueOf(i6));
                        }
                        aVar8.t = -1;
                    }
                    aVar8.getClass();
                    i4++;
                }
                return;
            }
        }
    }

    public final void U(ArrayList<a.l.a.a> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<j> arrayList3 = this.E;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            j jVar = this.E.get(i2);
            if (arrayList == null || jVar.f1041a || (indexOf2 = arrayList.indexOf(jVar.f1042b)) == -1 || !arrayList2.get(indexOf2).booleanValue()) {
                if ((jVar.f1043c == 0) || (arrayList != null && jVar.f1042b.l(arrayList, 0, arrayList.size()))) {
                    this.E.remove(i2);
                    i2--;
                    size--;
                    if (arrayList == null || jVar.f1041a || (indexOf = arrayList.indexOf(jVar.f1042b)) == -1 || !arrayList2.get(indexOf).booleanValue()) {
                        jVar.a();
                    }
                }
                i2++;
            } else {
                this.E.remove(i2);
                i2--;
                size--;
            }
            a.l.a.a aVar = jVar.f1042b;
            aVar.r.l(aVar, jVar.f1041a, false, false);
            i2++;
        }
    }

    public Fragment V(int i2) {
        for (int size = this.f1025g.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f1025g.get(size);
            if (fragment != null && fragment.w == i2) {
                return fragment;
            }
        }
        for (Fragment fragment2 : this.h.values()) {
            if (fragment2 != null && fragment2.w == i2) {
                return fragment2;
            }
        }
        return null;
    }

    public Fragment W(String str) {
        for (Fragment fragment : this.h.values()) {
            if (fragment != null) {
                if (!str.equals(fragment.f1757f)) {
                    fragment = fragment.u.W(str);
                }
                if (fragment != null) {
                    return fragment;
                }
            }
        }
        return null;
    }

    public final boolean X(Fragment fragment) {
        k kVar = fragment.u;
        boolean z = false;
        for (Fragment fragment2 : kVar.h.values()) {
            if (fragment2 != null) {
                z = kVar.X(fragment2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public boolean Y(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        k kVar = fragment.s;
        return fragment == kVar.t && Y(kVar.s);
    }

    public d Z(Fragment fragment, int i2, boolean z, int i3) {
        int n = fragment.n();
        boolean z2 = false;
        fragment.Y(0);
        ViewGroup viewGroup = fragment.E;
        if (viewGroup != null && viewGroup.getLayoutTransition() != null) {
            return null;
        }
        char c2 = 1;
        if (n != 0) {
            boolean equals = "anim".equals(this.q.f1016c.getResources().getResourceTypeName(n));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(this.q.f1016c, n);
                    if (loadAnimation != null) {
                        return new d(loadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e2) {
                    throw e2;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(this.q.f1016c, n);
                    if (loadAnimator != null) {
                        return new d(loadAnimator);
                    }
                } catch (RuntimeException e3) {
                    if (!equals) {
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(this.q.f1016c, n);
                        if (loadAnimation2 != null) {
                            return new d(loadAnimation2);
                        }
                    } else {
                        throw e3;
                    }
                }
            }
        }
        if (i2 == 0) {
            return null;
        }
        if (i2 != 4097) {
            c2 = i2 != 4099 ? i2 != 8194 ? (char) 65535 : z ? (char) 3 : (char) 4 : z ? (char) 5 : (char) 6;
        } else if (!z) {
            c2 = 2;
        }
        if (c2 < 0) {
            return null;
        }
        switch (c2) {
            case DaoMaster.SCHEMA_VERSION /* 1 */:
                return b0(1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return b0(1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return b0(0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return b0(1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setInterpolator(I);
                alphaAnimation.setDuration(220L);
                return new d(alphaAnimation);
            case 6:
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation2.setInterpolator(I);
                alphaAnimation2.setDuration(220L);
                return new d(alphaAnimation2);
            default:
                if (i3 == 0 && this.q.l()) {
                    this.q.k();
                }
                return null;
        }
    }

    @Override // a.l.a.j
    public Fragment a(String str) {
        if (str != null) {
            for (int size = this.f1025g.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f1025g.get(size);
                if (fragment != null && str.equals(fragment.y)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (Fragment fragment2 : this.h.values()) {
            if (fragment2 != null && str.equals(fragment2.y)) {
                return fragment2;
            }
        }
        return null;
    }

    public void a0(Fragment fragment) {
        if (this.h.get(fragment.f1757f) == null) {
            this.h.put(fragment.f1757f, fragment);
        }
    }

    @Override // a.l.a.j
    public a.l.a.h b() {
        if (this.f1021b == null) {
            this.f1021b = a.l.a.j.f1020c;
        }
        a.l.a.h hVar = this.f1021b;
        a.l.a.h hVar2 = a.l.a.j.f1020c;
        if (hVar == hVar2) {
            Fragment fragment = this.s;
            if (fragment != null) {
                return fragment.s.b();
            }
            this.f1021b = new c();
        }
        if (this.f1021b == null) {
            this.f1021b = hVar2;
        }
        return this.f1021b;
    }

    @Override // a.l.a.j
    public boolean c() {
        return this.v || this.w;
    }

    public void c0(Fragment fragment) {
        Animator animator;
        if (fragment != null && this.h.containsKey(fragment.f1757f)) {
            int i2 = this.p;
            if (fragment.m) {
                i2 = fragment.x() ? Math.min(i2, 1) : Math.min(i2, 0);
            }
            e0(fragment, i2, fragment.o(), fragment.p(), false);
            View view = fragment.F;
            if (view != null) {
                ViewGroup viewGroup = fragment.E;
                Fragment fragment2 = null;
                if (viewGroup != null && view != null) {
                    int indexOf = this.f1025g.indexOf(fragment);
                    while (true) {
                        indexOf--;
                        if (indexOf < 0) {
                            break;
                        }
                        Fragment fragment3 = this.f1025g.get(indexOf);
                        if (fragment3.E == viewGroup && fragment3.F != null) {
                            fragment2 = fragment3;
                            break;
                        }
                    }
                }
                if (fragment2 != null) {
                    View view2 = fragment2.F;
                    ViewGroup viewGroup2 = fragment.E;
                    int indexOfChild = viewGroup2.indexOfChild(view2);
                    int indexOfChild2 = viewGroup2.indexOfChild(fragment.F);
                    if (indexOfChild2 < indexOfChild) {
                        viewGroup2.removeViewAt(indexOfChild2);
                        viewGroup2.addView(fragment.F, indexOfChild);
                    }
                }
                if (fragment.K && fragment.E != null) {
                    float f2 = fragment.M;
                    if (f2 > 0.0f) {
                        fragment.F.setAlpha(f2);
                    }
                    fragment.M = 0.0f;
                    fragment.K = false;
                    d Z = Z(fragment, fragment.o(), true, fragment.p());
                    if (Z != null) {
                        Animation animation = Z.f1029a;
                        if (animation != null) {
                            fragment.F.startAnimation(animation);
                        } else {
                            Z.f1030b.setTarget(fragment.F);
                            Z.f1030b.start();
                        }
                    }
                }
            }
            if (fragment.L) {
                if (fragment.F != null) {
                    d Z2 = Z(fragment, fragment.o(), !fragment.z, fragment.p());
                    if (Z2 == null || (animator = Z2.f1030b) == null) {
                        if (Z2 != null) {
                            fragment.F.startAnimation(Z2.f1029a);
                            Z2.f1029a.start();
                        }
                        fragment.F.setVisibility((!fragment.z || fragment.w()) ? 0 : 8);
                        if (fragment.w()) {
                            fragment.W(false);
                        }
                    } else {
                        animator.setTarget(fragment.F);
                        if (!fragment.z) {
                            fragment.F.setVisibility(0);
                        } else if (fragment.w()) {
                            fragment.W(false);
                        } else {
                            ViewGroup viewGroup3 = fragment.E;
                            View view3 = fragment.F;
                            viewGroup3.startViewTransition(view3);
                            Z2.f1030b.addListener(new n(this, viewGroup3, view3, fragment));
                        }
                        Z2.f1030b.start();
                    }
                }
                if (fragment.l && X(fragment)) {
                    this.u = true;
                }
                fragment.L = false;
            }
        }
    }

    @Override // a.l.a.j
    public boolean d() {
        j();
        S();
        R(true);
        Fragment fragment = this.t;
        if (fragment != null && fragment.i().d()) {
            return true;
        }
        boolean h0 = h0(this.z, this.A, null, -1, 0);
        if (h0) {
            this.f1023e = true;
            try {
                j0(this.z, this.A);
            } finally {
                k();
            }
        }
        s0();
        O();
        i();
        return h0;
    }

    public void d0(int i2, boolean z) {
        a.l.a.i iVar;
        if (this.q == null && i2 != 0) {
            throw new IllegalStateException("No activity");
        } else if (z || i2 != this.p) {
            this.p = i2;
            int size = this.f1025g.size();
            for (int i3 = 0; i3 < size; i3++) {
                c0(this.f1025g.get(i3));
            }
            for (Fragment fragment : this.h.values()) {
                if (fragment != null && (fragment.m || fragment.A)) {
                    if (!fragment.K) {
                        c0(fragment);
                    }
                }
            }
            q0();
            if (this.u && (iVar = this.q) != null && this.p == 4) {
                iVar.o();
                this.u = false;
            }
        }
    }

    public final void e(a.e.c<Fragment> cVar) {
        int i2 = this.p;
        if (i2 >= 1) {
            int min = Math.min(i2, 3);
            int size = this.f1025g.size();
            for (int i3 = 0; i3 < size; i3++) {
                Fragment fragment = this.f1025g.get(i3);
                if (fragment.f1753b < min) {
                    e0(fragment, min, fragment.n(), fragment.o(), false);
                    if (fragment.F != null && !fragment.z && fragment.K) {
                        cVar.add(fragment);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
        if (r0 != 3) goto L_0x06fe;
     */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:350:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e0(androidx.fragment.app.Fragment r17, int r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.l.a.k.e0(androidx.fragment.app.Fragment, int, int, int, boolean):void");
    }

    public void f(Fragment fragment, boolean z) {
        a0(fragment);
        if (fragment.A) {
            return;
        }
        if (!this.f1025g.contains(fragment)) {
            synchronized (this.f1025g) {
                this.f1025g.add(fragment);
            }
            fragment.l = true;
            fragment.m = false;
            if (fragment.F == null) {
                fragment.L = false;
            }
            if (X(fragment)) {
                this.u = true;
            }
            if (z) {
                e0(fragment, this.p, 0, 0, false);
                return;
            }
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    public void f0() {
        this.v = false;
        this.w = false;
        int size = this.f1025g.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f1025g.get(i2);
            if (fragment != null) {
                fragment.u.f0();
            }
        }
    }

    public void g(a.l.a.i iVar, a.l.a.f fVar, Fragment fragment) {
        if (this.q == null) {
            this.q = iVar;
            this.r = fVar;
            this.s = fragment;
            if (fragment != null) {
                s0();
            }
            if (iVar instanceof a.a.c) {
                a.a.c cVar = (a.a.c) iVar;
                OnBackPressedDispatcher c2 = cVar.c();
                this.k = c2;
                a.n.g gVar = cVar;
                if (fragment != null) {
                    gVar = fragment;
                }
                c2.a(gVar, this.l);
            }
            if (fragment != null) {
                p pVar = fragment.s.F;
                p pVar2 = pVar.f1062c.get(fragment.f1757f);
                if (pVar2 == null) {
                    pVar2 = new p(pVar.f1064e);
                    pVar.f1062c.put(fragment.f1757f, pVar2);
                }
                this.F = pVar2;
            } else if (iVar instanceof t) {
                a.n.s h2 = ((t) iVar).h();
                q qVar = p.f1060g;
                String canonicalName = p.class.getCanonicalName();
                if (canonicalName != null) {
                    String e2 = b.a.a.a.a.e("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
                    p pVar3 = h2.f1164a.get(e2);
                    if (!p.class.isInstance(pVar3)) {
                        pVar3 = qVar instanceof r ? ((r) qVar).a(e2, p.class) : ((p.a) qVar).a(p.class);
                        a.n.p put = h2.f1164a.put(e2, pVar3);
                        if (put != null) {
                            put.a();
                        }
                    }
                    this.F = (p) pVar3;
                    return;
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            } else {
                this.F = new p(false);
            }
        } else {
            throw new IllegalStateException("Already attached");
        }
    }

    public void g0(Fragment fragment) {
        if (!fragment.H) {
            return;
        }
        if (this.f1023e) {
            this.y = true;
            return;
        }
        fragment.H = false;
        e0(fragment, this.p, 0, 0, false);
    }

    public void h(Fragment fragment) {
        if (fragment.A) {
            fragment.A = false;
            if (fragment.l) {
                return;
            }
            if (!this.f1025g.contains(fragment)) {
                synchronized (this.f1025g) {
                    this.f1025g.add(fragment);
                }
                fragment.l = true;
                if (X(fragment)) {
                    this.u = true;
                    return;
                }
                return;
            }
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
    }

    public boolean h0(ArrayList<a.l.a.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        Boolean bool = Boolean.TRUE;
        ArrayList<a.l.a.a> arrayList3 = this.i;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i2 < 0 && (i3 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.i.remove(size));
            arrayList2.add(bool);
        } else {
            int i4 = -1;
            if (str != null || i2 >= 0) {
                i4 = arrayList3.size() - 1;
                while (i4 >= 0) {
                    a.l.a.a aVar = this.i.get(i4);
                    if ((str != null && str.equals(aVar.j)) || (i2 >= 0 && i2 == aVar.t)) {
                        break;
                    }
                    i4--;
                }
                if (i4 < 0) {
                    return false;
                }
                if ((i3 & 1) != 0) {
                    while (true) {
                        i4--;
                        if (i4 < 0) {
                            break;
                        }
                        a.l.a.a aVar2 = this.i.get(i4);
                        if (str == null || !str.equals(aVar2.j)) {
                            if (i2 < 0 || i2 != aVar2.t) {
                                break;
                            }
                        }
                    }
                }
            }
            if (i4 == this.i.size() - 1) {
                return false;
            }
            for (int size2 = this.i.size() - 1; size2 > i4; size2--) {
                arrayList.add(this.i.remove(size2));
                arrayList2.add(bool);
            }
        }
        return true;
    }

    public final void i() {
        this.h.values().removeAll(Collections.singleton(null));
    }

    public void i0(Fragment fragment) {
        boolean z = !fragment.x();
        if (!fragment.A || z) {
            synchronized (this.f1025g) {
                this.f1025g.remove(fragment);
            }
            if (X(fragment)) {
                this.u = true;
            }
            fragment.l = false;
            fragment.m = true;
        }
    }

    public final void j() {
        if (c()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    public final void j0(ArrayList<a.l.a.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                throw new IllegalStateException("Internal error with the back stack records");
            }
            U(arrayList, arrayList2);
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i2 < size) {
                if (!arrayList.get(i2).q) {
                    if (i3 != i2) {
                        T(arrayList, arrayList2, i3, i2);
                    }
                    i3 = i2 + 1;
                    if (arrayList2.get(i2).booleanValue()) {
                        while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).q) {
                            i3++;
                        }
                    }
                    T(arrayList, arrayList2, i2, i3);
                    i2 = i3 - 1;
                }
                i2++;
            }
            if (i3 != size) {
                T(arrayList, arrayList2, i3, size);
            }
        }
    }

    public final void k() {
        this.f1023e = false;
        this.A.clear();
        this.z.clear();
    }

    public void k0(Parcelable parcelable) {
        Bundle bundle;
        Fragment fragment;
        r rVar;
        if (parcelable != null) {
            o oVar = (o) parcelable;
            if (oVar.f1055b != null) {
                for (Fragment fragment2 : this.F.f1061b) {
                    Iterator<r> it = oVar.f1055b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            rVar = null;
                            break;
                        }
                        rVar = it.next();
                        if (rVar.f1071c.equals(fragment2.f1757f)) {
                            break;
                        }
                    }
                    if (rVar == null) {
                        e0(fragment2, 1, 0, 0, false);
                        fragment2.m = true;
                        e0(fragment2, 0, 0, 0, false);
                    } else {
                        rVar.o = fragment2;
                        fragment2.f1755d = null;
                        fragment2.r = 0;
                        fragment2.o = false;
                        fragment2.l = false;
                        Fragment fragment3 = fragment2.h;
                        fragment2.i = fragment3 != null ? fragment3.f1757f : null;
                        fragment2.h = null;
                        Bundle bundle2 = rVar.n;
                        if (bundle2 != null) {
                            bundle2.setClassLoader(this.q.f1016c.getClassLoader());
                            fragment2.f1755d = rVar.n.getSparseParcelableArray("android:view_state");
                            fragment2.f1754c = rVar.n;
                        }
                    }
                }
                this.h.clear();
                Iterator<r> it2 = oVar.f1055b.iterator();
                while (it2.hasNext()) {
                    r next = it2.next();
                    if (next != null) {
                        ClassLoader classLoader = this.q.f1016c.getClassLoader();
                        a.l.a.h b2 = b();
                        if (next.o == null) {
                            Bundle bundle3 = next.k;
                            if (bundle3 != null) {
                                bundle3.setClassLoader(classLoader);
                            }
                            Fragment a2 = b2.a(classLoader, next.f1070b);
                            next.o = a2;
                            a2.V(next.k);
                            Bundle bundle4 = next.n;
                            if (bundle4 != null) {
                                bundle4.setClassLoader(classLoader);
                                fragment = next.o;
                                bundle = next.n;
                            } else {
                                fragment = next.o;
                                bundle = new Bundle();
                            }
                            fragment.f1754c = bundle;
                            Fragment fragment4 = next.o;
                            fragment4.f1757f = next.f1071c;
                            fragment4.n = next.f1072d;
                            fragment4.p = true;
                            fragment4.w = next.f1073e;
                            fragment4.x = next.f1074f;
                            fragment4.y = next.f1075g;
                            fragment4.B = next.h;
                            fragment4.m = next.i;
                            fragment4.A = next.j;
                            fragment4.z = next.l;
                            fragment4.P = d.b.values()[next.m];
                        }
                        Fragment fragment5 = next.o;
                        fragment5.s = this;
                        this.h.put(fragment5.f1757f, fragment5);
                        next.o = null;
                    }
                }
                this.f1025g.clear();
                ArrayList<String> arrayList = oVar.f1056c;
                if (arrayList != null) {
                    Iterator<String> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        String next2 = it3.next();
                        Fragment fragment6 = this.h.get(next2);
                        if (fragment6 != null) {
                            fragment6.l = true;
                            if (!this.f1025g.contains(fragment6)) {
                                synchronized (this.f1025g) {
                                    this.f1025g.add(fragment6);
                                }
                            } else {
                                throw new IllegalStateException("Already added " + fragment6);
                            }
                        } else {
                            r0(new IllegalStateException(b.a.a.a.a.f("No instantiated fragment for (", next2, ")")));
                            throw null;
                        }
                    }
                }
                if (oVar.f1057d != null) {
                    this.i = new ArrayList<>(oVar.f1057d.length);
                    int i2 = 0;
                    while (true) {
                        a.l.a.b[] bVarArr = oVar.f1057d;
                        if (i2 >= bVarArr.length) {
                            break;
                        }
                        a.l.a.b bVar = bVarArr[i2];
                        bVar.getClass();
                        a.l.a.a aVar = new a.l.a.a(this);
                        int i3 = 0;
                        int i4 = 0;
                        while (true) {
                            int[] iArr = bVar.f1000b;
                            if (i3 >= iArr.length) {
                                break;
                            }
                            s.a aVar2 = new s.a();
                            int i5 = i3 + 1;
                            aVar2.f1083a = iArr[i3];
                            String str = bVar.f1001c.get(i4);
                            aVar2.f1084b = str != null ? this.h.get(str) : null;
                            aVar2.f1089g = d.b.values()[bVar.f1002d[i4]];
                            aVar2.h = d.b.values()[bVar.f1003e[i4]];
                            int[] iArr2 = bVar.f1000b;
                            int i6 = i5 + 1;
                            int i7 = iArr2[i5];
                            aVar2.f1085c = i7;
                            int i8 = i6 + 1;
                            int i9 = iArr2[i6];
                            aVar2.f1086d = i9;
                            int i10 = i8 + 1;
                            int i11 = iArr2[i8];
                            aVar2.f1087e = i11;
                            i3 = i10 + 1;
                            int i12 = iArr2[i10];
                            aVar2.f1088f = i12;
                            aVar.f1077b = i7;
                            aVar.f1078c = i9;
                            aVar.f1079d = i11;
                            aVar.f1080e = i12;
                            aVar.b(aVar2);
                            i4++;
                        }
                        aVar.f1081f = bVar.f1004f;
                        aVar.f1082g = bVar.f1005g;
                        aVar.j = bVar.h;
                        aVar.t = bVar.i;
                        aVar.h = true;
                        aVar.k = bVar.j;
                        aVar.l = bVar.k;
                        aVar.m = bVar.l;
                        aVar.n = bVar.m;
                        aVar.o = bVar.n;
                        aVar.p = bVar.o;
                        aVar.q = bVar.p;
                        aVar.f(1);
                        this.i.add(aVar);
                        int i13 = aVar.t;
                        if (i13 >= 0) {
                            synchronized (this) {
                                if (this.m == null) {
                                    this.m = new ArrayList<>();
                                }
                                int size = this.m.size();
                                if (i13 < size) {
                                    this.m.set(i13, aVar);
                                } else {
                                    while (size < i13) {
                                        this.m.add(null);
                                        if (this.n == null) {
                                            this.n = new ArrayList<>();
                                        }
                                        this.n.add(Integer.valueOf(size));
                                        size++;
                                    }
                                    this.m.add(aVar);
                                }
                            }
                        }
                        i2++;
                    }
                } else {
                    this.i = null;
                }
                String str2 = oVar.f1058e;
                if (str2 != null) {
                    Fragment fragment7 = this.h.get(str2);
                    this.t = fragment7;
                    K(fragment7);
                }
                this.f1024f = oVar.f1059f;
            }
        }
    }

    public void l(a.l.a.a aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.j(z3);
        } else {
            aVar.i();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            x.o(this, arrayList, arrayList2, 0, 1, true);
        }
        if (z3) {
            d0(this.p, true);
        }
        for (Fragment fragment : this.h.values()) {
            if (fragment != null && fragment.F != null && fragment.K && aVar.k(fragment.x)) {
                float f2 = fragment.M;
                if (f2 > 0.0f) {
                    fragment.F.setAlpha(f2);
                }
                if (z3) {
                    fragment.M = 0.0f;
                } else {
                    fragment.M = -1.0f;
                    fragment.K = false;
                }
            }
        }
    }

    public Parcelable l0() {
        a.l.a.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        Bundle bundle;
        if (this.E != null) {
            while (!this.E.isEmpty()) {
                this.E.remove(0).a();
            }
        }
        Iterator<Fragment> it = this.h.values().iterator();
        while (true) {
            bVarArr = null;
            if (!it.hasNext()) {
                break;
            }
            Fragment next = it.next();
            if (next != null) {
                if (next.f() != null) {
                    int u = next.u();
                    View f2 = next.f();
                    Animation animation = f2.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        f2.clearAnimation();
                    }
                    next.T(null);
                    e0(next, u, 0, 0, false);
                } else if (next.g() != null) {
                    next.g().end();
                }
            }
        }
        S();
        this.v = true;
        if (this.h.isEmpty()) {
            return null;
        }
        ArrayList<r> arrayList2 = new ArrayList<>(this.h.size());
        boolean z = false;
        for (Fragment fragment : this.h.values()) {
            if (fragment != null) {
                if (fragment.s == this) {
                    r rVar = new r(fragment);
                    arrayList2.add(rVar);
                    if (fragment.f1753b <= 0 || rVar.n != null) {
                        rVar.n = fragment.f1754c;
                    } else {
                        if (this.C == null) {
                            this.C = new Bundle();
                        }
                        Bundle bundle2 = this.C;
                        fragment.I(bundle2);
                        fragment.T.b(bundle2);
                        Parcelable l0 = fragment.u.l0();
                        if (l0 != null) {
                            bundle2.putParcelable("android:support:fragments", l0);
                        }
                        D(fragment, this.C, false);
                        if (!this.C.isEmpty()) {
                            bundle = this.C;
                            this.C = null;
                        } else {
                            bundle = null;
                        }
                        if (fragment.F != null) {
                            m0(fragment);
                        }
                        if (fragment.f1755d != null) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putSparseParcelableArray("android:view_state", fragment.f1755d);
                        }
                        if (!fragment.I) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putBoolean("android:user_visible_hint", fragment.I);
                        }
                        rVar.n = bundle;
                        String str = fragment.i;
                        if (str != null) {
                            Fragment fragment2 = this.h.get(str);
                            if (fragment2 != null) {
                                if (rVar.n == null) {
                                    rVar.n = new Bundle();
                                }
                                Bundle bundle3 = rVar.n;
                                if (fragment2.s == this) {
                                    bundle3.putString("android:target_state", fragment2.f1757f);
                                    int i2 = fragment.j;
                                    if (i2 != 0) {
                                        rVar.n.putInt("android:target_req_state", i2);
                                    }
                                } else {
                                    r0(new IllegalStateException(b.a.a.a.a.d("Fragment ", fragment2, " is not currently in the FragmentManager")));
                                    throw null;
                                }
                            } else {
                                r0(new IllegalStateException("Failure saving state: " + fragment + " has target not in fragment manager: " + fragment.i));
                                throw null;
                            }
                        }
                    }
                    z = true;
                } else {
                    r0(new IllegalStateException(b.a.a.a.a.d("Failure saving state: active ", fragment, " was removed from the FragmentManager")));
                    throw null;
                }
            }
        }
        if (!z) {
            return null;
        }
        int size2 = this.f1025g.size();
        if (size2 > 0) {
            arrayList = new ArrayList<>(size2);
            Iterator<Fragment> it2 = this.f1025g.iterator();
            while (it2.hasNext()) {
                Fragment next2 = it2.next();
                arrayList.add(next2.f1757f);
                if (next2.s != this) {
                    r0(new IllegalStateException(b.a.a.a.a.d("Failure saving state: active ", next2, " was removed from the FragmentManager")));
                    throw null;
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList<a.l.a.a> arrayList3 = this.i;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new a.l.a.b[size];
            for (int i3 = 0; i3 < size; i3++) {
                bVarArr[i3] = new a.l.a.b(this.i.get(i3));
            }
        }
        o oVar = new o();
        oVar.f1055b = arrayList2;
        oVar.f1056c = arrayList;
        oVar.f1057d = bVarArr;
        Fragment fragment3 = this.t;
        if (fragment3 != null) {
            oVar.f1058e = fragment3.f1757f;
        }
        oVar.f1059f = this.f1024f;
        return oVar;
    }

    public void m(Fragment fragment) {
        if (!fragment.A) {
            fragment.A = true;
            if (fragment.l) {
                synchronized (this.f1025g) {
                    this.f1025g.remove(fragment);
                }
                if (X(fragment)) {
                    this.u = true;
                }
                fragment.l = false;
            }
        }
    }

    public void m0(Fragment fragment) {
        if (fragment.G != null) {
            SparseArray<Parcelable> sparseArray = this.D;
            if (sparseArray == null) {
                this.D = new SparseArray<>();
            } else {
                sparseArray.clear();
            }
            fragment.G.saveHierarchyState(this.D);
            if (this.D.size() > 0) {
                fragment.f1755d = this.D;
                this.D = null;
            }
        }
    }

    public void n(Configuration configuration) {
        for (int i2 = 0; i2 < this.f1025g.size(); i2++) {
            Fragment fragment = this.f1025g.get(i2);
            if (fragment != null) {
                fragment.D = true;
                fragment.u.n(configuration);
            }
        }
    }

    public void n0() {
        synchronized (this) {
            ArrayList<j> arrayList = this.E;
            boolean z = false;
            boolean z2 = arrayList != null && !arrayList.isEmpty();
            ArrayList<h> arrayList2 = this.f1022d;
            if (arrayList2 != null && arrayList2.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.q.f1017d.removeCallbacks(this.G);
                this.q.f1017d.post(this.G);
                s0();
            }
        }
    }

    public boolean o(MenuItem menuItem) {
        if (this.p < 1) {
            return false;
        }
        for (int i2 = 0; i2 < this.f1025g.size(); i2++) {
            Fragment fragment = this.f1025g.get(i2);
            if (fragment != null) {
                if (!fragment.z && fragment.u.o(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void o0(Fragment fragment, d.b bVar) {
        if (this.h.get(fragment.f1757f) == fragment && (fragment.t == null || fragment.s == this)) {
            fragment.P = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        Fragment fragment = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f1036a);
        int i2 = 0;
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            ClassLoader classLoader = context.getClassLoader();
            a.e.h<String, Class<?>> hVar = a.l.a.h.f1014a;
            try {
                z = Fragment.class.isAssignableFrom(a.l.a.h.b(classLoader, attributeValue));
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (z) {
                if (view != null) {
                    i2 = view.getId();
                }
                if (i2 == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                if (resourceId != -1) {
                    fragment = V(resourceId);
                }
                if (fragment == null && string != null) {
                    fragment = a(string);
                }
                if (fragment == null && i2 != -1) {
                    fragment = V(i2);
                }
                if (fragment == null) {
                    fragment = b().a(context.getClassLoader(), attributeValue);
                    fragment.n = true;
                    fragment.w = resourceId != 0 ? resourceId : i2;
                    fragment.x = i2;
                    fragment.y = string;
                    fragment.o = true;
                    fragment.s = this;
                    a.l.a.i iVar = this.q;
                    fragment.t = iVar;
                    fragment.F(iVar.f1016c, attributeSet, fragment.f1754c);
                    f(fragment, true);
                } else if (!fragment.o) {
                    fragment.o = true;
                    a.l.a.i iVar2 = this.q;
                    fragment.t = iVar2;
                    fragment.F(iVar2.f1016c, attributeSet, fragment.f1754c);
                } else {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
                }
                int i3 = this.p;
                if (i3 >= 1 || !fragment.n) {
                    e0(fragment, i3, 0, 0, false);
                } else {
                    e0(fragment, 1, 0, 0, false);
                }
                View view2 = fragment.F;
                if (view2 != null) {
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragment.F.getTag() == null) {
                        fragment.F.setTag(string);
                    }
                    return fragment.F;
                }
                throw new IllegalStateException(b.a.a.a.a.f("Fragment ", attributeValue, " did not create a view."));
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public void p() {
        this.v = false;
        this.w = false;
        N(1);
    }

    public void p0(Fragment fragment) {
        if (fragment == null || (this.h.get(fragment.f1757f) == fragment && (fragment.t == null || fragment.s == this))) {
            Fragment fragment2 = this.t;
            this.t = fragment;
            K(fragment2);
            K(this.t);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public boolean q(Menu menu, MenuInflater menuInflater) {
        if (this.p < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (int i2 = 0; i2 < this.f1025g.size(); i2++) {
            Fragment fragment = this.f1025g.get(i2);
            if (fragment != null) {
                if (!fragment.z ? fragment.u.q(menu, menuInflater) | false : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(fragment);
                    z = true;
                }
            }
        }
        if (this.j != null) {
            for (int i3 = 0; i3 < this.j.size(); i3++) {
                Fragment fragment2 = this.j.get(i3);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.getClass();
                }
            }
        }
        this.j = arrayList;
        return z;
    }

    public void q0() {
        for (Fragment fragment : this.h.values()) {
            if (fragment != null) {
                g0(fragment);
            }
        }
    }

    public void r() {
        this.x = true;
        S();
        N(0);
        this.q = null;
        this.r = null;
        this.s = null;
        if (this.k != null) {
            this.l.b();
            this.k = null;
        }
    }

    public final void r0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new a.h.i.a("FragmentManager"));
        a.l.a.i iVar = this.q;
        try {
            if (iVar != null) {
                iVar.g("  ", null, printWriter, new String[0]);
            } else {
                P("  ", null, printWriter, new String[0]);
            }
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
        }
        throw runtimeException;
    }

    public void s() {
        for (int i2 = 0; i2 < this.f1025g.size(); i2++) {
            Fragment fragment = this.f1025g.get(i2);
            if (fragment != null) {
                fragment.N();
            }
        }
    }

    public final void s0() {
        ArrayList<h> arrayList = this.f1022d;
        boolean z = true;
        if (arrayList == null || arrayList.isEmpty()) {
            a.a.b bVar = this.l;
            ArrayList<a.l.a.a> arrayList2 = this.i;
            if ((arrayList2 != null ? arrayList2.size() : 0) <= 0 || !Y(this.s)) {
                z = false;
            }
            bVar.f0a = z;
            return;
        }
        this.l.f0a = true;
    }

    public void t(boolean z) {
        int size = this.f1025g.size();
        while (true) {
            size--;
            if (size >= 0) {
                Fragment fragment = this.f1025g.get(size);
                if (fragment != null) {
                    fragment.u.t(z);
                }
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Object obj = this.s;
        if (obj == null) {
            obj = this.q;
        }
        a.h.b.g.c(obj, sb);
        sb.append("}}");
        return sb.toString();
    }

    public void u(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.u(fragment, bundle, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void v(Fragment fragment, Context context, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.v(fragment, context, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void w(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.w(fragment, bundle, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void x(Fragment fragment, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.x(fragment, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void y(Fragment fragment, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.y(fragment, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }

    public void z(Fragment fragment, boolean z) {
        Fragment fragment2 = this.s;
        if (fragment2 != null) {
            k kVar = fragment2.s;
            if (kVar instanceof k) {
                kVar.z(fragment, true);
            }
        }
        Iterator<f> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z) {
                throw null;
            }
        }
    }
}
