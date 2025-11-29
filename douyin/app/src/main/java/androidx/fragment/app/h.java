package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentManagerImpl.java */
/* loaded from: classes.dex */
public final class h extends androidx.fragment.app.g implements LayoutInflater.Factory2 {
    static boolean W0 = false;
    static final String X0 = "FragmentManager";
    static final String Y0 = "android:target_req_state";
    static final String Z0 = "android:target_state";
    static final String a1 = "android:view_state";
    static final String b1 = "android:user_visible_hint";
    static final Interpolator c1 = new DecelerateInterpolator(2.5f);
    static final Interpolator d1 = new DecelerateInterpolator(1.5f);
    static final int e1 = 220;
    public static final int f1 = 1;
    public static final int g1 = 2;
    public static final int h1 = 3;
    public static final int i1 = 4;
    public static final int j1 = 5;
    public static final int k1 = 6;
    ArrayList<androidx.fragment.app.a> A0;
    ArrayList<Integer> B0;
    ArrayList<g.c> C0;
    androidx.fragment.app.f F0;
    androidx.fragment.app.c G0;
    Fragment H0;
    @Nullable
    Fragment I0;
    boolean J0;
    boolean K0;
    boolean L0;
    boolean M0;
    boolean N0;
    ArrayList<androidx.fragment.app.a> O0;
    ArrayList<Boolean> P0;
    ArrayList<Fragment> Q0;
    ArrayList<m> T0;
    private androidx.fragment.app.j U0;
    ArrayList<k> r0;
    boolean s0;
    ArrayList<androidx.fragment.app.a> w0;
    ArrayList<Fragment> x0;
    private OnBackPressedDispatcher y0;
    int t0 = 0;
    final ArrayList<Fragment> u0 = new ArrayList<>();
    final HashMap<String, Fragment> v0 = new HashMap<>();
    private final androidx.activity.b z0 = new a(false);
    private final CopyOnWriteArrayList<i> D0 = new CopyOnWriteArrayList<>();
    int E0 = 0;
    Bundle R0 = null;
    SparseArray<Parcelable> S0 = null;
    Runnable V0 = new b();

    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    class a extends androidx.activity.b {
        a(boolean z) {
            super(z);
        }

        @Override // androidx.activity.b
        public void a() {
            h.this.B();
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public class c implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ViewGroup f1278a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Fragment f1279b;

        /* compiled from: FragmentManagerImpl.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f1279b.getAnimatingAway() != null) {
                    c.this.f1279b.setAnimatingAway(null);
                    c cVar = c.this;
                    h hVar = h.this;
                    Fragment fragment = cVar.f1279b;
                    hVar.a(fragment, fragment.getStateAfterAnimating(), 0, 0, false);
                }
            }
        }

        c(ViewGroup viewGroup, Fragment fragment) {
            this.f1278a = viewGroup;
            this.f1279b = fragment;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f1278a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup o0;
        final /* synthetic */ View p0;
        final /* synthetic */ Fragment q0;

        d(ViewGroup viewGroup, View view, Fragment fragment) {
            this.o0 = viewGroup;
            this.p0 = view;
            this.q0 = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.o0.endViewTransition(this.p0);
            Animator animator2 = this.q0.getAnimator();
            this.q0.setAnimator(null);
            if (animator2 != null && this.o0.indexOfChild(this.p0) < 0) {
                h hVar = h.this;
                Fragment fragment = this.q0;
                hVar.a(fragment, fragment.getStateAfterAnimating(), 0, 0, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup o0;
        final /* synthetic */ View p0;
        final /* synthetic */ Fragment q0;

        e(ViewGroup viewGroup, View view, Fragment fragment) {
            this.o0 = viewGroup;
            this.p0 = view;
            this.q0 = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.o0.endViewTransition(this.p0);
            animator.removeListener(this);
            Fragment fragment = this.q0;
            View view = fragment.mView;
            if (view != null && fragment.mHidden) {
                view.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public class f extends androidx.fragment.app.e {
        f() {
        }

        @Override // androidx.fragment.app.e
        @NonNull
        public Fragment a(@NonNull ClassLoader classLoader, @NonNull String str) {
            androidx.fragment.app.f fVar = h.this.F0;
            return fVar.a(fVar.c(), str, (Bundle) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        final g.b f1284a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f1285b;

        i(g.b bVar, boolean z) {
            this.f1284a = bVar;
            this.f1285b = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public static final int[] f1286a = {16842755, 16842960, 16842961};

        /* renamed from: b  reason: collision with root package name */
        public static final int f1287b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f1288c = 0;

        /* renamed from: d  reason: collision with root package name */
        public static final int f1289d = 2;

        private j() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public interface k {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    private class l implements k {

        /* renamed from: a  reason: collision with root package name */
        final String f1290a;

        /* renamed from: b  reason: collision with root package name */
        final int f1291b;

        /* renamed from: c  reason: collision with root package name */
        final int f1292c;

        l(String str, int i, int i2) {
            this.f1290a = str;
            this.f1291b = i;
            this.f1292c = i2;
        }

        @Override // androidx.fragment.app.h.k
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = h.this.I0;
            if (fragment == null || this.f1291b >= 0 || this.f1290a != null || !fragment.getChildFragmentManager().k()) {
                return h.this.a(arrayList, arrayList2, this.f1290a, this.f1291b, this.f1292c);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public static class m implements Fragment.e {

        /* renamed from: a  reason: collision with root package name */
        final boolean f1294a;

        /* renamed from: b  reason: collision with root package name */
        final androidx.fragment.app.a f1295b;

        /* renamed from: c  reason: collision with root package name */
        private int f1296c;

        m(androidx.fragment.app.a aVar, boolean z) {
            this.f1294a = z;
            this.f1295b = aVar;
        }

        @Override // androidx.fragment.app.Fragment.e
        public void a() {
            this.f1296c++;
        }

        @Override // androidx.fragment.app.Fragment.e
        public void b() {
            this.f1296c--;
            if (this.f1296c == 0) {
                this.f1295b.K.G();
            }
        }

        public void c() {
            androidx.fragment.app.a aVar = this.f1295b;
            aVar.K.a(aVar, this.f1294a, false, false);
        }

        public void d() {
            boolean z = this.f1296c > 0;
            h hVar = this.f1295b.K;
            int size = hVar.u0.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = hVar.u0.get(i);
                fragment.setOnStartEnterTransitionListener(null);
                if (z && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            androidx.fragment.app.a aVar = this.f1295b;
            aVar.K.a(aVar, this.f1294a, !z, true);
        }

        public boolean e() {
            return this.f1296c == 0;
        }
    }

    private void I() {
        this.v0.values().removeAll(Collections.singleton(null));
    }

    private void J() {
        if (h()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void K() {
        this.s0 = false;
        this.P0.clear();
        this.O0.clear();
    }

    private void L() {
        for (Fragment fragment : this.v0.values()) {
            if (fragment != null) {
                if (fragment.getAnimatingAway() != null) {
                    int stateAfterAnimating = fragment.getStateAfterAnimating();
                    View animatingAway = fragment.getAnimatingAway();
                    Animation animation = animatingAway.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        animatingAway.clearAnimation();
                    }
                    fragment.setAnimatingAway(null);
                    a(fragment, stateAfterAnimating, 0, 0, false);
                } else if (fragment.getAnimator() != null) {
                    fragment.getAnimator().end();
                }
            }
        }
    }

    private void M() {
        if (this.T0 != null) {
            while (!this.T0.isEmpty()) {
                this.T0.remove(0).d();
            }
        }
    }

    private void N() {
        ArrayList<k> arrayList = this.r0;
        boolean z = true;
        if (arrayList == null || arrayList.isEmpty()) {
            androidx.activity.b bVar = this.z0;
            if (c() <= 0 || !j(this.H0)) {
                z = false;
            }
            bVar.a(z);
            return;
        }
        this.z0.a(true);
    }

    private void a(RuntimeException runtimeException) {
        Log.e(X0, runtimeException.getMessage());
        Log.e(X0, "Activity state:");
        PrintWriter printWriter = new PrintWriter(new androidx.core.i.d(X0));
        androidx.fragment.app.f fVar = this.F0;
        if (fVar != null) {
            try {
                fVar.a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e(X0, "Failed dumping state", e2);
            }
        } else {
            try {
                a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e3) {
                Log.e(X0, "Failed dumping state", e3);
            }
        }
        throw runtimeException;
    }

    public static int b(int i2, boolean z) {
        if (i2 == 4097) {
            return z ? 1 : 2;
        }
        if (i2 == 4099) {
            return z ? 5 : 6;
        }
        if (i2 != 8194) {
            return -1;
        }
        return z ? 3 : 4;
    }

    public static int f(int i2) {
        if (i2 == 4097) {
            return 8194;
        }
        if (i2 == 4099) {
            return androidx.fragment.app.m.J;
        }
        if (i2 != 8194) {
            return 0;
        }
        return androidx.fragment.app.m.H;
    }

    private Fragment w(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        View view = fragment.mView;
        if (!(viewGroup == null || view == null)) {
            for (int indexOf = this.u0.indexOf(fragment) - 1; indexOf >= 0; indexOf--) {
                Fragment fragment2 = this.u0.get(indexOf);
                if (fragment2.mContainer == viewGroup && fragment2.mView != null) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayoutInflater.Factory2 A() {
        return this;
    }

    void B() {
        x();
        if (this.z0.b()) {
            k();
        } else {
            this.y0.b();
        }
    }

    public void C() {
        this.K0 = false;
        this.L0 = false;
        int size = this.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.u0.get(i2);
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    void D() {
        if (this.C0 != null) {
            for (int i2 = 0; i2 < this.C0.size(); i2++) {
                this.C0.get(i2).a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public androidx.fragment.app.i E() {
        if (this.F0 instanceof v) {
            a(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        }
        return this.U0.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Parcelable F() {
        ArrayList<String> arrayList;
        int size;
        M();
        L();
        x();
        this.K0 = true;
        BackStackState[] backStackStateArr = null;
        if (this.v0.isEmpty()) {
            return null;
        }
        ArrayList<FragmentState> arrayList2 = new ArrayList<>(this.v0.size());
        boolean z = false;
        for (Fragment fragment : this.v0.values()) {
            if (fragment != null) {
                if (fragment.mFragmentManager != this) {
                    a(new IllegalStateException("Failure saving state: active " + fragment + " was removed from the FragmentManager"));
                }
                FragmentState fragmentState = new FragmentState(fragment);
                arrayList2.add(fragmentState);
                if (fragment.mState <= 0 || fragmentState.A0 != null) {
                    fragmentState.A0 = fragment.mSavedFragmentState;
                } else {
                    fragmentState.A0 = r(fragment);
                    String str = fragment.mTargetWho;
                    if (str != null) {
                        Fragment fragment2 = this.v0.get(str);
                        if (fragment2 == null) {
                            a(new IllegalStateException("Failure saving state: " + fragment + " has target not in fragment manager: " + fragment.mTargetWho));
                        }
                        if (fragmentState.A0 == null) {
                            fragmentState.A0 = new Bundle();
                        }
                        a(fragmentState.A0, Z0, fragment2);
                        int i2 = fragment.mTargetRequestCode;
                        if (i2 != 0) {
                            fragmentState.A0.putInt(Y0, i2);
                        }
                    }
                }
                if (W0) {
                    Log.v(X0, "Saved state of " + fragment + ": " + fragmentState.A0);
                }
                z = true;
            }
        }
        if (!z) {
            if (W0) {
                Log.v(X0, "saveAllState: no fragments!");
            }
            return null;
        }
        int size2 = this.u0.size();
        if (size2 > 0) {
            arrayList = new ArrayList<>(size2);
            Iterator<Fragment> it = this.u0.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.mWho);
                if (next.mFragmentManager != this) {
                    a(new IllegalStateException("Failure saving state: active " + next + " was removed from the FragmentManager"));
                }
                if (W0) {
                    Log.v(X0, "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.w0;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i3 = 0; i3 < size; i3++) {
                backStackStateArr[i3] = new BackStackState(this.w0.get(i3));
                if (W0) {
                    Log.v(X0, "saveAllState: adding back stack #" + i3 + ": " + this.w0.get(i3));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.o0 = arrayList2;
        fragmentManagerState.p0 = arrayList;
        fragmentManagerState.q0 = backStackStateArr;
        Fragment fragment3 = this.I0;
        if (fragment3 != null) {
            fragmentManagerState.r0 = fragment3.mWho;
        }
        fragmentManagerState.s0 = this.t0;
        return fragmentManagerState;
    }

    void G() {
        synchronized (this) {
            boolean z = false;
            boolean z2 = this.T0 != null && !this.T0.isEmpty();
            if (this.r0 != null && this.r0.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.F0.d().removeCallbacks(this.V0);
                this.F0.d().post(this.V0);
                N();
            }
        }
    }

    void H() {
        for (Fragment fragment : this.v0.values()) {
            if (fragment != null) {
                o(fragment);
            }
        }
    }

    @Override // androidx.fragment.app.g
    public boolean b() {
        boolean x = x();
        M();
        return x;
    }

    @Override // androidx.fragment.app.g
    public int c() {
        ArrayList<androidx.fragment.app.a> arrayList = this.w0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(int i2) {
        return this.E0 >= i2;
    }

    @Override // androidx.fragment.app.g
    public List<Fragment> e() {
        List<Fragment> list;
        if (this.u0.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.u0) {
            list = (List) this.u0.clone();
        }
        return list;
    }

    void f(Fragment fragment) {
        if (fragment.mFromLayout && !fragment.mPerformedCreateView) {
            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), null, fragment.mSavedFragmentState);
            View view = fragment.mView;
            if (view != null) {
                fragment.mInnerView = view;
                view.setSaveFromParentEnabled(false);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.onViewCreated(fragment.mView, fragment.mSavedFragmentState);
                a(fragment, fragment.mView, fragment.mSavedFragmentState, false);
                return;
            }
            fragment.mInnerView = null;
        }
    }

    @NonNull
    androidx.fragment.app.j g(@NonNull Fragment fragment) {
        return this.U0.c(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public u h(@NonNull Fragment fragment) {
        return this.U0.d(fragment);
    }

    public void i(Fragment fragment) {
        if (W0) {
            Log.v(X0, "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        h hVar = fragment.mFragmentManager;
        return fragment == hVar.f() && j(hVar.H0);
    }

    @Override // androidx.fragment.app.g
    public boolean k() {
        J();
        return a((String) null, -1, 0);
    }

    void l(Fragment fragment) {
        if (this.v0.get(fragment.mWho) != null) {
            if (W0) {
                Log.v(X0, "Removed fragment from active set " + fragment);
            }
            for (Fragment fragment2 : this.v0.values()) {
                if (fragment2 != null && fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
            this.v0.put(fragment.mWho, null);
            q(fragment);
            String str = fragment.mTargetWho;
            if (str != null) {
                fragment.mTarget = this.v0.get(str);
            }
            fragment.initState();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(Fragment fragment) {
        if (fragment != null) {
            if (this.v0.containsKey(fragment.mWho)) {
                int i2 = this.E0;
                if (fragment.mRemoving) {
                    if (fragment.isInBackStack()) {
                        i2 = Math.min(i2, 1);
                    } else {
                        i2 = Math.min(i2, 0);
                    }
                }
                a(fragment, i2, fragment.getNextTransition(), fragment.getNextTransitionStyle(), false);
                if (fragment.mView != null) {
                    Fragment w = w(fragment);
                    if (w != null) {
                        View view = w.mView;
                        ViewGroup viewGroup = fragment.mContainer;
                        int indexOfChild = viewGroup.indexOfChild(view);
                        int indexOfChild2 = viewGroup.indexOfChild(fragment.mView);
                        if (indexOfChild2 < indexOfChild) {
                            viewGroup.removeViewAt(indexOfChild2);
                            viewGroup.addView(fragment.mView, indexOfChild);
                        }
                    }
                    if (fragment.mIsNewlyAdded && fragment.mContainer != null) {
                        float f2 = fragment.mPostponedAlpha;
                        if (f2 > 0.0f) {
                            fragment.mView.setAlpha(f2);
                        }
                        fragment.mPostponedAlpha = 0.0f;
                        fragment.mIsNewlyAdded = false;
                        g a2 = a(fragment, fragment.getNextTransition(), true, fragment.getNextTransitionStyle());
                        if (a2 != null) {
                            Animation animation = a2.f1282a;
                            if (animation != null) {
                                fragment.mView.startAnimation(animation);
                            } else {
                                a2.f1283b.setTarget(fragment.mView);
                                a2.f1283b.start();
                            }
                        }
                    }
                }
                if (fragment.mHiddenChanged) {
                    d(fragment);
                }
            } else if (W0) {
                Log.v(X0, "Ignoring moving " + fragment + " to state " + this.E0 + "since it is not added to " + this);
            }
        }
    }

    void n(Fragment fragment) {
        a(fragment, this.E0, 0, 0, false);
    }

    public void o(Fragment fragment) {
        if (!fragment.mDeferStart) {
            return;
        }
        if (this.s0) {
            this.N0 = true;
            return;
        }
        fragment.mDeferStart = false;
        a(fragment, this.E0, 0, 0, false);
    }

    @Override // android.view.LayoutInflater.Factory2
    @Nullable
    public View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        Fragment fragment;
        Fragment fragment2 = null;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f1286a);
        int i2 = 0;
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !androidx.fragment.app.e.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        if (view != null) {
            i2 = view.getId();
        }
        if (i2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        if (resourceId != -1) {
            fragment2 = a(resourceId);
        }
        if (fragment2 == null && string != null) {
            fragment2 = a(string);
        }
        if (fragment2 == null && i2 != -1) {
            fragment2 = a(i2);
        }
        if (W0) {
            Log.v(X0, "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + attributeValue + " existing=" + fragment2);
        }
        if (fragment2 == null) {
            Fragment a2 = d().a(context.getClassLoader(), attributeValue);
            a2.mFromLayout = true;
            a2.mFragmentId = resourceId != 0 ? resourceId : i2;
            a2.mContainerId = i2;
            a2.mTag = string;
            a2.mInLayout = true;
            a2.mFragmentManager = this;
            androidx.fragment.app.f fVar = this.F0;
            a2.mHost = fVar;
            a2.onInflate(fVar.c(), attributeSet, a2.mSavedFragmentState);
            a(a2, true);
            fragment = a2;
        } else if (!fragment2.mInLayout) {
            fragment2.mInLayout = true;
            androidx.fragment.app.f fVar2 = this.F0;
            fragment2.mHost = fVar2;
            fragment2.onInflate(fVar2.c(), attributeSet, fragment2.mSavedFragmentState);
            fragment = fragment2;
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i2) + " with another fragment for " + attributeValue);
        }
        if (this.E0 >= 1 || !fragment.mFromLayout) {
            n(fragment);
        } else {
            a(fragment, 1, 0, 0, false);
        }
        View view2 = fragment.mView;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (fragment.mView.getTag() == null) {
                fragment.mView.setTag(string);
            }
            return fragment.mView;
        }
        throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
    }

    public void p(Fragment fragment) {
        if (W0) {
            Log.v(X0, "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            synchronized (this.u0) {
                this.u0.remove(fragment);
            }
            if (x(fragment)) {
                this.J0 = true;
            }
            fragment.mAdded = false;
            fragment.mRemoving = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(@NonNull Fragment fragment) {
        if (h()) {
            if (W0) {
                Log.v(X0, "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.U0.e(fragment) && W0) {
            Log.v(X0, "Updating retained Fragments: Removed " + fragment);
        }
    }

    Bundle r(Fragment fragment) {
        Bundle bundle;
        if (this.R0 == null) {
            this.R0 = new Bundle();
        }
        fragment.performSaveInstanceState(this.R0);
        d(fragment, this.R0, false);
        if (!this.R0.isEmpty()) {
            bundle = this.R0;
            this.R0 = null;
        } else {
            bundle = null;
        }
        if (fragment.mView != null) {
            s(fragment);
        }
        if (fragment.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray(a1, fragment.mSavedViewState);
        }
        if (!fragment.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean(b1, fragment.mUserVisibleHint);
        }
        return bundle;
    }

    void s(Fragment fragment) {
        if (fragment.mInnerView != null) {
            SparseArray<Parcelable> sparseArray = this.S0;
            if (sparseArray == null) {
                this.S0 = new SparseArray<>();
            } else {
                sparseArray.clear();
            }
            fragment.mInnerView.saveHierarchyState(this.S0);
            if (this.S0.size() > 0) {
                fragment.mSavedViewState = this.S0;
                this.S0 = null;
            }
        }
    }

    public void t() {
        this.K0 = false;
        this.L0 = false;
        e(4);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.H0;
        if (fragment != null) {
            androidx.core.i.c.a(fragment, sb);
        } else {
            androidx.core.i.c.a(this.F0, sb);
        }
        sb.append("}}");
        return sb.toString();
    }

    public void u(Fragment fragment) {
        if (W0) {
            Log.v(X0, "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public void v() {
        this.L0 = true;
        e(2);
    }

    /* JADX WARN: Finally extract failed */
    public boolean x() {
        d(true);
        boolean z = false;
        while (b(this.O0, this.P0)) {
            this.s0 = true;
            try {
                c(this.O0, this.P0);
                K();
                z = true;
            } catch (Throwable th) {
                K();
                throw th;
            }
        }
        N();
        w();
        I();
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int y() {
        return this.v0.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public List<Fragment> z() {
        return new ArrayList(this.v0.values());
    }

    public void c(Fragment fragment) {
        if (W0) {
            Log.v(X0, "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            if (!this.u0.contains(fragment)) {
                if (W0) {
                    Log.v(X0, "add from attach: " + fragment);
                }
                synchronized (this.u0) {
                    this.u0.add(fragment);
                }
                fragment.mAdded = true;
                if (x(fragment)) {
                    this.J0 = true;
                    return;
                }
                return;
            }
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
    }

    void d(Fragment fragment) {
        Animator animator;
        if (fragment.mView != null) {
            g a2 = a(fragment, fragment.getNextTransition(), !fragment.mHidden, fragment.getNextTransitionStyle());
            if (a2 == null || (animator = a2.f1283b) == null) {
                if (a2 != null) {
                    fragment.mView.startAnimation(a2.f1282a);
                    a2.f1282a.start();
                }
                fragment.mView.setVisibility((!fragment.mHidden || fragment.isHideReplaced()) ? 0 : 8);
                if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                }
            } else {
                animator.setTarget(fragment.mView);
                if (!fragment.mHidden) {
                    fragment.mView.setVisibility(0);
                } else if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                } else {
                    ViewGroup viewGroup = fragment.mContainer;
                    View view = fragment.mView;
                    viewGroup.startViewTransition(view);
                    a2.f1283b.addListener(new e(viewGroup, view, fragment));
                }
                a2.f1283b.start();
            }
        }
        if (fragment.mAdded && x(fragment)) {
            this.J0 = true;
        }
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    @Override // androidx.fragment.app.g
    public boolean g() {
        return this.M0;
    }

    @Override // androidx.fragment.app.g
    public boolean h() {
        return this.K0 || this.L0;
    }

    public void n() {
        this.K0 = false;
        this.L0 = false;
        e(1);
    }

    private void v(@Nullable Fragment fragment) {
        if (fragment != null && this.v0.get(fragment.mWho) == fragment) {
            fragment.performPrimaryNavigationFragmentChanged();
        }
    }

    @Override // androidx.fragment.app.g
    public boolean b(@Nullable String str, int i2) {
        J();
        return a(str, -1, i2);
    }

    void g(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).g(fragment, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentStopped(this, fragment);
            }
        }
    }

    void h(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).h(fragment, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentViewDestroyed(this, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(Fragment fragment) {
        if (this.v0.get(fragment.mWho) == null) {
            this.v0.put(fragment.mWho, fragment);
            if (fragment.mRetainInstanceChangedWhileDetached) {
                if (fragment.mRetainInstance) {
                    b(fragment);
                } else {
                    q(fragment);
                }
                fragment.mRetainInstanceChangedWhileDetached = false;
            }
            if (W0) {
                Log.v(X0, "Added fragment to active set " + fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public final Animation f1282a;

        /* renamed from: b  reason: collision with root package name */
        public final Animator f1283b;

        g(Animation animation) {
            this.f1282a = animation;
            this.f1283b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        g(Animator animator) {
            this.f1282a = null;
            this.f1283b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    public void t(Fragment fragment) {
        if (fragment == null || (this.v0.get(fragment.mWho) == fragment && (fragment.mHost == null || fragment.getFragmentManager() == this))) {
            Fragment fragment2 = this.I0;
            this.I0 = fragment;
            v(fragment2);
            v(this.I0);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    @Override // androidx.fragment.app.g
    public boolean b(int i2, int i3) {
        J();
        x();
        if (i2 >= 0) {
            return a((String) null, i2, i3);
        }
        throw new IllegalArgumentException("Bad id: " + i2);
    }

    @Override // androidx.fragment.app.g
    public void j() {
        a((k) new l(null, -1, 0), false);
    }

    public void u() {
        this.K0 = false;
        this.L0 = false;
        e(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class RunnableC0040h extends AnimationSet implements Runnable {
        private final ViewGroup o0;
        private final View p0;
        private boolean q0;
        private boolean r0;
        private boolean s0 = true;

        RunnableC0040h(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.o0 = viewGroup;
            this.p0 = view;
            addAnimation(animation);
            this.o0.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.s0 = true;
            if (this.q0) {
                return !this.r0;
            }
            if (!super.getTransformation(j, transformation)) {
                this.q0 = true;
                z.a(this.o0, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.q0 || !this.s0) {
                this.o0.endViewTransition(this.p0);
                this.r0 = true;
                return;
            }
            this.s0 = false;
            this.o0.post(this);
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.s0 = true;
            if (this.q0) {
                return !this.r0;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.q0 = true;
                z.a(this.o0, this);
            }
            return true;
        }
    }

    public void e(Fragment fragment) {
        if (W0) {
            Log.v(X0, "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (W0) {
                    Log.v(X0, "remove from detach: " + fragment);
                }
                synchronized (this.u0) {
                    this.u0.remove(fragment);
                }
                if (x(fragment)) {
                    this.J0 = true;
                }
                fragment.mAdded = false;
            }
        }
    }

    public void o() {
        this.M0 = true;
        x();
        e(0);
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        if (this.y0 != null) {
            this.z0.c();
            this.y0 = null;
        }
    }

    void w() {
        if (this.N0) {
            this.N0 = false;
            H();
        }
    }

    public void q() {
        for (int i2 = 0; i2 < this.u0.size(); i2++) {
            Fragment fragment = this.u0.get(i2);
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    @Override // androidx.fragment.app.g
    public g.a b(int i2) {
        return this.w0.get(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s() {
        N();
        v(this.I0);
    }

    private boolean x(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.l();
    }

    @Override // androidx.fragment.app.g
    public void b(g.c cVar) {
        ArrayList<g.c> arrayList = this.C0;
        if (arrayList != null) {
            arrayList.remove(cVar);
        }
    }

    @Override // androidx.fragment.app.g
    @Nullable
    public Fragment f() {
        return this.I0;
    }

    @Override // androidx.fragment.app.g
    @NonNull
    public androidx.fragment.app.m a() {
        return new androidx.fragment.app.a(this);
    }

    void f(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).f(fragment, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentStarted(this, fragment);
            }
        }
    }

    @Override // androidx.fragment.app.g
    public void a(@Nullable String str, int i2) {
        a((k) new l(str, -1, i2), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(@NonNull Fragment fragment) {
        if (h()) {
            if (W0) {
                Log.v(X0, "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (this.U0.a(fragment) && W0) {
            Log.v(X0, "Updating retained Fragments: Added " + fragment);
        }
    }

    boolean l() {
        boolean z = false;
        for (Fragment fragment : this.v0.values()) {
            if (fragment != null) {
                z = x(fragment);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public void p() {
        e(1);
    }

    @Override // androidx.fragment.app.g
    public void a(int i2, int i3) {
        if (i2 >= 0) {
            a((k) new l(null, i2, i3), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i2);
    }

    private boolean a(String str, int i2, int i3) {
        x();
        d(true);
        Fragment fragment = this.I0;
        if (fragment != null && i2 < 0 && str == null && fragment.getChildFragmentManager().k()) {
            return true;
        }
        boolean a2 = a(this.O0, this.P0, str, i2, i3);
        if (a2) {
            this.s0 = true;
            try {
                c(this.O0, this.P0);
            } finally {
                K();
            }
        }
        N();
        w();
        I();
        return a2;
    }

    public void c(int i2) {
        synchronized (this) {
            this.A0.set(i2, null);
            if (this.B0 == null) {
                this.B0 = new ArrayList<>();
            }
            if (W0) {
                Log.v(X0, "Freeing back stack index " + i2);
            }
            this.B0.add(Integer.valueOf(i2));
        }
    }

    public void r() {
        e(3);
    }

    /* JADX WARN: Finally extract failed */
    private void e(int i2) {
        try {
            this.s0 = true;
            a(i2, false);
            this.s0 = false;
            x();
        } catch (Throwable th) {
            this.s0 = false;
            throw th;
        }
    }

    public Fragment b(@NonNull String str) {
        Fragment findFragmentByWho;
        for (Fragment fragment : this.v0.values()) {
            if (!(fragment == null || (findFragmentByWho = fragment.findFragmentByWho(str)) == null)) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    public int b(androidx.fragment.app.a aVar) {
        synchronized (this) {
            if (this.B0 != null && this.B0.size() > 0) {
                int intValue = this.B0.remove(this.B0.size() - 1).intValue();
                if (W0) {
                    Log.v(X0, "Adding back stack index " + intValue + " with " + aVar);
                }
                this.A0.set(intValue, aVar);
                return intValue;
            }
            if (this.A0 == null) {
                this.A0 = new ArrayList<>();
            }
            int size = this.A0.size();
            if (W0) {
                Log.v(X0, "Setting back stack index " + size + " to " + aVar);
            }
            this.A0.add(aVar);
            return size;
        }
    }

    private void c(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                throw new IllegalStateException("Internal error with the back stack records");
            }
            a(arrayList, arrayList2);
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i2 < size) {
                if (!arrayList.get(i2).q) {
                    if (i3 != i2) {
                        b(arrayList, arrayList2, i3, i2);
                    }
                    i3 = i2 + 1;
                    if (arrayList2.get(i2).booleanValue()) {
                        while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).q) {
                            i3++;
                        }
                    }
                    b(arrayList, arrayList2, i2, i3);
                    i2 = i3 - 1;
                }
                i2++;
            }
            if (i3 != size) {
                b(arrayList, arrayList2, i3, size);
            }
        }
    }

    void e(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).e(fragment, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentResumed(this, fragment);
            }
        }
    }

    private void d(boolean z) {
        if (this.s0) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.F0 == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        } else if (Looper.myLooper() == this.F0.d().getLooper()) {
            if (!z) {
                J();
            }
            if (this.O0 == null) {
                this.O0 = new ArrayList<>();
                this.P0 = new ArrayList<>();
            }
            this.s0 = true;
            try {
                a((ArrayList<androidx.fragment.app.a>) null, (ArrayList<Boolean>) null);
            } finally {
                this.s0 = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    @Override // androidx.fragment.app.g
    public void a(g.c cVar) {
        if (this.C0 == null) {
            this.C0 = new ArrayList<>();
        }
        this.C0.add(cVar);
    }

    @Override // androidx.fragment.app.g
    public void a(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    public void m() {
        this.K0 = false;
        this.L0 = false;
        e(2);
    }

    public void b(k kVar, boolean z) {
        if (!z || (this.F0 != null && !this.M0)) {
            d(z);
            if (kVar.a(this.O0, this.P0)) {
                this.s0 = true;
                try {
                    c(this.O0, this.P0);
                } finally {
                    K();
                }
            }
            N();
            w();
            I();
        }
    }

    @Override // androidx.fragment.app.g
    @Nullable
    public Fragment a(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragment = this.v0.get(string);
        if (fragment == null) {
            a(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragment;
    }

    public void c(boolean z) {
        for (int size = this.u0.size() - 1; size >= 0; size--) {
            Fragment fragment = this.u0.get(size);
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
            }
        }
    }

    @Override // androidx.fragment.app.g
    @Nullable
    public Fragment.SavedState a(@NonNull Fragment fragment) {
        Bundle r;
        if (fragment.mFragmentManager != this) {
            a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        if (fragment.mState <= 0 || (r = r(fragment)) == null) {
            return null;
        }
        return new Fragment.SavedState(r);
    }

    void c(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).c(fragment, bundle, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentPreCreated(this, fragment, bundle);
            }
        }
    }

    @Override // androidx.fragment.app.g
    @NonNull
    public androidx.fragment.app.e d() {
        if (super.d() == androidx.fragment.app.g.p0) {
            Fragment fragment = this.H0;
            if (fragment != null) {
                return fragment.mFragmentManager.d();
            }
            a(new f());
        }
        return super.d();
    }

    @Override // androidx.fragment.app.g
    public void a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        String str2 = str + "    ";
        if (!this.v0.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (Fragment fragment : this.v0.values()) {
                printWriter.print(str);
                printWriter.println(fragment);
                if (fragment != null) {
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
        int size5 = this.u0.size();
        if (size5 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size5; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(this.u0.get(i2).toString());
            }
        }
        ArrayList<Fragment> arrayList = this.x0;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size4; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(this.x0.get(i3).toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.w0;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size3; i4++) {
                androidx.fragment.app.a aVar = this.w0.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.a(str2, printWriter);
            }
        }
        synchronized (this) {
            if (this.A0 != null && (size2 = this.A0.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i5 = 0; i5 < size2; i5++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println((androidx.fragment.app.a) this.A0.get(i5));
                }
            }
            if (this.B0 != null && this.B0.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.B0.toArray()));
            }
        }
        ArrayList<k> arrayList3 = this.r0;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i6 = 0; i6 < size; i6++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println((k) this.r0.get(i6));
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.F0);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.G0);
        if (this.H0 != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.H0);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.E0);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.K0);
        printWriter.print(" mStopped=");
        printWriter.print(this.L0);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.M0);
        if (this.J0) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.J0);
        }
    }

    private void b(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        int i4;
        int i5;
        int i6 = i2;
        boolean z = arrayList.get(i6).q;
        ArrayList<Fragment> arrayList3 = this.Q0;
        if (arrayList3 == null) {
            this.Q0 = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.Q0.addAll(this.u0);
        Fragment f2 = f();
        boolean z2 = false;
        for (int i7 = i6; i7 < i3; i7++) {
            androidx.fragment.app.a aVar = arrayList.get(i7);
            if (!arrayList2.get(i7).booleanValue()) {
                f2 = aVar.a(this.Q0, f2);
            } else {
                f2 = aVar.b(this.Q0, f2);
            }
            z2 = z2 || aVar.h;
        }
        this.Q0.clear();
        if (!z) {
            n.a(this, arrayList, arrayList2, i2, i3, false);
        }
        a(arrayList, arrayList2, i2, i3);
        if (z) {
            b.b.b<Fragment> bVar = new b.b.b<>();
            a(bVar);
            int a2 = a(arrayList, arrayList2, i2, i3, bVar);
            b(bVar);
            i4 = a2;
        } else {
            i4 = i3;
        }
        if (i4 != i6 && z) {
            n.a(this, arrayList, arrayList2, i2, i4, true);
            a(this.E0, true);
        }
        while (i6 < i3) {
            androidx.fragment.app.a aVar2 = arrayList.get(i6);
            if (arrayList2.get(i6).booleanValue() && (i5 = aVar2.M) >= 0) {
                c(i5);
                aVar2.M = -1;
            }
            aVar2.o();
            i6++;
        }
        if (z2) {
            D();
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    void c(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).c(fragment, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentDetached(this, fragment);
            }
        }
    }

    void d(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).d(fragment, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentPaused(this, fragment);
            }
        }
    }

    void d(@NonNull Fragment fragment, @NonNull Bundle bundle, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).d(fragment, bundle, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentSaveInstanceState(this, fragment, bundle);
            }
        }
    }

    private void b(b.b.b<Fragment> bVar) {
        int size = bVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment c2 = bVar.c(i2);
            if (!c2.mAdded) {
                View requireView = c2.requireView();
                c2.mPostponedAlpha = requireView.getAlpha();
                requireView.setAlpha(0.0f);
            }
        }
    }

    private boolean b(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this) {
            if (!(this.r0 == null || this.r0.size() == 0)) {
                int size = this.r0.size();
                boolean z = false;
                for (int i2 = 0; i2 < size; i2++) {
                    z |= this.r0.get(i2).a(arrayList, arrayList2);
                }
                this.r0.clear();
                this.F0.d().removeCallbacks(this.V0);
                return z;
            }
            return false;
        }
    }

    public void b(boolean z) {
        for (int size = this.u0.size() - 1; size >= 0; size--) {
            Fragment fragment = this.u0.get(size);
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
            }
        }
    }

    public boolean b(@NonNull Menu menu) {
        if (this.E0 < 1) {
            return false;
        }
        boolean z = false;
        for (int i2 = 0; i2 < this.u0.size(); i2++) {
            Fragment fragment = this.u0.get(i2);
            if (fragment != null && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public boolean b(@NonNull MenuItem menuItem) {
        if (this.E0 < 1) {
            return false;
        }
        for (int i2 = 0; i2 < this.u0.size(); i2++) {
            Fragment fragment = this.u0.get(i2);
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void b(@NonNull Fragment fragment, @NonNull Context context, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).b(fragment, context, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentPreAttached(this, fragment, context);
            }
        }
    }

    static g a(float f2, float f3, float f4, float f5) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f3, f2, f3, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(c1);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f4, f5);
        alphaAnimation.setInterpolator(d1);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new g(animationSet);
    }

    void b(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).b(fragment, bundle, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentCreated(this, fragment, bundle);
            }
        }
    }

    static g a(float f2, float f3) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f2, f3);
        alphaAnimation.setInterpolator(d1);
        alphaAnimation.setDuration(220L);
        return new g(alphaAnimation);
    }

    void b(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).b(fragment, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentDestroyed(this, fragment);
            }
        }
    }

    g a(Fragment fragment, int i2, boolean z, int i3) {
        int b2;
        int nextAnim = fragment.getNextAnim();
        boolean z2 = false;
        fragment.setNextAnim(0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getLayoutTransition() != null) {
            return null;
        }
        Animation onCreateAnimation = fragment.onCreateAnimation(i2, z, nextAnim);
        if (onCreateAnimation != null) {
            return new g(onCreateAnimation);
        }
        Animator onCreateAnimator = fragment.onCreateAnimator(i2, z, nextAnim);
        if (onCreateAnimator != null) {
            return new g(onCreateAnimator);
        }
        if (nextAnim != 0) {
            boolean equals = "anim".equals(this.F0.c().getResources().getResourceTypeName(nextAnim));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(this.F0.c(), nextAnim);
                    if (loadAnimation != null) {
                        return new g(loadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e2) {
                    throw e2;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(this.F0.c(), nextAnim);
                    if (loadAnimator != null) {
                        return new g(loadAnimator);
                    }
                } catch (RuntimeException e3) {
                    if (!equals) {
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(this.F0.c(), nextAnim);
                        if (loadAnimation2 != null) {
                            return new g(loadAnimation2);
                        }
                    } else {
                        throw e3;
                    }
                }
            }
        }
        if (i2 == 0 || (b2 = b(i2, z)) < 0) {
            return null;
        }
        switch (b2) {
            case 1:
                return a(1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return a(1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return a(0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return a(1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                return a(0.0f, 1.0f);
            case 6:
                return a(1.0f, 0.0f);
            default:
                if (i3 == 0 && this.F0.h()) {
                    i3 = this.F0.g();
                }
                if (i3 == 0) {
                }
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
        if (r0 != 3) goto L_0x04d6;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.fragment.app.Fragment r19, int r20, int r21, int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.h.a(androidx.fragment.app.Fragment, int, int, int, boolean):void");
    }

    private void a(@NonNull Fragment fragment, @NonNull g gVar, int i2) {
        View view = fragment.mView;
        ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        fragment.setStateAfterAnimating(i2);
        Animation animation = gVar.f1282a;
        if (animation != null) {
            RunnableC0040h hVar = new RunnableC0040h(animation, viewGroup, view);
            fragment.setAnimatingAway(fragment.mView);
            hVar.setAnimationListener(new c(viewGroup, fragment));
            fragment.mView.startAnimation(hVar);
            return;
        }
        Animator animator = gVar.f1283b;
        fragment.setAnimator(animator);
        animator.addListener(new d(viewGroup, view, fragment));
        animator.setTarget(fragment.mView);
        animator.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, boolean z) {
        androidx.fragment.app.f fVar;
        if (this.F0 == null && i2 != 0) {
            throw new IllegalStateException("No activity");
        } else if (z || i2 != this.E0) {
            this.E0 = i2;
            int size = this.u0.size();
            for (int i3 = 0; i3 < size; i3++) {
                m(this.u0.get(i3));
            }
            for (Fragment fragment : this.v0.values()) {
                if (fragment != null && (fragment.mRemoving || fragment.mDetached)) {
                    if (!fragment.mIsNewlyAdded) {
                        m(fragment);
                    }
                }
            }
            H();
            if (this.J0 && (fVar = this.F0) != null && this.E0 == 4) {
                fVar.i();
                this.J0 = false;
            }
        }
    }

    public void a(Fragment fragment, boolean z) {
        if (W0) {
            Log.v(X0, "add: " + fragment);
        }
        k(fragment);
        if (fragment.mDetached) {
            return;
        }
        if (!this.u0.contains(fragment)) {
            synchronized (this.u0) {
                this.u0.add(fragment);
            }
            fragment.mAdded = true;
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (x(fragment)) {
                this.J0 = true;
            }
            if (z) {
                n(fragment);
                return;
            }
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    @Override // androidx.fragment.app.g
    @Nullable
    public Fragment a(int i2) {
        for (int size = this.u0.size() - 1; size >= 0; size--) {
            Fragment fragment = this.u0.get(size);
            if (fragment != null && fragment.mFragmentId == i2) {
                return fragment;
            }
        }
        for (Fragment fragment2 : this.v0.values()) {
            if (fragment2 != null && fragment2.mFragmentId == i2) {
                return fragment2;
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.g
    @Nullable
    public Fragment a(@Nullable String str) {
        if (str != null) {
            for (int size = this.u0.size() - 1; size >= 0; size--) {
                Fragment fragment = this.u0.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (Fragment fragment2 : this.v0.values()) {
            if (fragment2 != null && str.equals(fragment2.mTag)) {
                return fragment2;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.fragment.app.h.k r2, boolean r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L_0x0005
            r1.J()
        L_0x0005:
            monitor-enter(r1)
            boolean r0 = r1.M0     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x0024
            androidx.fragment.app.f r0 = r1.F0     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x000f
            goto L_0x0024
        L_0x000f:
            java.util.ArrayList<androidx.fragment.app.h$k> r3 = r1.r0     // Catch: all -> 0x0030
            if (r3 != 0) goto L_0x001a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x0030
            r3.<init>()     // Catch: all -> 0x0030
            r1.r0 = r3     // Catch: all -> 0x0030
        L_0x001a:
            java.util.ArrayList<androidx.fragment.app.h$k> r3 = r1.r0     // Catch: all -> 0x0030
            r3.add(r2)     // Catch: all -> 0x0030
            r1.G()     // Catch: all -> 0x0030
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.h.a(androidx.fragment.app.h$k, boolean):void");
    }

    public void a(int i2, androidx.fragment.app.a aVar) {
        synchronized (this) {
            if (this.A0 == null) {
                this.A0 = new ArrayList<>();
            }
            int size = this.A0.size();
            if (i2 < size) {
                if (W0) {
                    Log.v(X0, "Setting back stack index " + i2 + " to " + aVar);
                }
                this.A0.set(i2, aVar);
            } else {
                while (size < i2) {
                    this.A0.add(null);
                    if (this.B0 == null) {
                        this.B0 = new ArrayList<>();
                    }
                    if (W0) {
                        Log.v(X0, "Adding available back stack index " + size);
                    }
                    this.B0.add(Integer.valueOf(size));
                    size++;
                }
                if (W0) {
                    Log.v(X0, "Adding back stack index " + i2 + " with " + aVar);
                }
                this.A0.add(aVar);
            }
        }
    }

    private void a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<m> arrayList3 = this.T0;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            m mVar = this.T0.get(i2);
            if (arrayList != null && !mVar.f1294a && (indexOf2 = arrayList.indexOf(mVar.f1295b)) != -1 && arrayList2.get(indexOf2).booleanValue()) {
                this.T0.remove(i2);
                i2--;
                size--;
                mVar.c();
            } else if (mVar.e() || (arrayList != null && mVar.f1295b.a(arrayList, 0, arrayList.size()))) {
                this.T0.remove(i2);
                i2--;
                size--;
                if (arrayList == null || mVar.f1294a || (indexOf = arrayList.indexOf(mVar.f1295b)) == -1 || !arrayList2.get(indexOf).booleanValue()) {
                    mVar.d();
                } else {
                    mVar.c();
                }
            }
            i2++;
        }
    }

    private int a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3, b.b.b<Fragment> bVar) {
        int i4 = i3;
        for (int i5 = i3 - 1; i5 >= i2; i5--) {
            androidx.fragment.app.a aVar = arrayList.get(i5);
            boolean booleanValue = arrayList2.get(i5).booleanValue();
            if (aVar.n() && !aVar.a(arrayList, i5 + 1, i3)) {
                if (this.T0 == null) {
                    this.T0 = new ArrayList<>();
                }
                m mVar = new m(aVar, booleanValue);
                this.T0.add(mVar);
                aVar.a(mVar);
                if (booleanValue) {
                    aVar.m();
                } else {
                    aVar.d(false);
                }
                i4--;
                if (i5 != i4) {
                    arrayList.remove(i5);
                    arrayList.add(i4, aVar);
                }
                a(bVar);
            }
        }
        return i4;
    }

    void a(androidx.fragment.app.a aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.d(z3);
        } else {
            aVar.m();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            n.a(this, (ArrayList<androidx.fragment.app.a>) arrayList, (ArrayList<Boolean>) arrayList2, 0, 1, true);
        }
        if (z3) {
            a(this.E0, true);
        }
        for (Fragment fragment : this.v0.values()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && aVar.f(fragment.mContainerId)) {
                float f2 = fragment.mPostponedAlpha;
                if (f2 > 0.0f) {
                    fragment.mView.setAlpha(f2);
                }
                if (z3) {
                    fragment.mPostponedAlpha = 0.0f;
                } else {
                    fragment.mPostponedAlpha = -1.0f;
                    fragment.mIsNewlyAdded = false;
                }
            }
        }
    }

    private static void a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        while (i2 < i3) {
            androidx.fragment.app.a aVar = arrayList.get(i2);
            boolean z = true;
            if (arrayList2.get(i2).booleanValue()) {
                aVar.e(-1);
                if (i2 != i3 - 1) {
                    z = false;
                }
                aVar.d(z);
            } else {
                aVar.e(1);
                aVar.m();
            }
            i2++;
        }
    }

    private void a(b.b.b<Fragment> bVar) {
        int i2 = this.E0;
        if (i2 >= 1) {
            int min = Math.min(i2, 3);
            int size = this.u0.size();
            for (int i3 = 0; i3 < size; i3++) {
                Fragment fragment = this.u0.get(i3);
                if (fragment.mState < min) {
                    a(fragment, min, fragment.getNextAnim(), fragment.getNextTransition(), false);
                    if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                        bVar.add(fragment);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(androidx.fragment.app.a aVar) {
        if (this.w0 == null) {
            this.w0 = new ArrayList<>();
        }
        this.w0.add(aVar);
    }

    boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        int i4;
        ArrayList<androidx.fragment.app.a> arrayList3 = this.w0;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i2 < 0 && (i3 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.w0.remove(size));
            arrayList2.add(true);
        } else {
            if (str != null || i2 >= 0) {
                i4 = this.w0.size() - 1;
                while (i4 >= 0) {
                    androidx.fragment.app.a aVar = this.w0.get(i4);
                    if ((str != null && str.equals(aVar.getName())) || (i2 >= 0 && i2 == aVar.M)) {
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
                        androidx.fragment.app.a aVar2 = this.w0.get(i4);
                        if (str == null || !str.equals(aVar2.getName())) {
                            if (i2 < 0 || i2 != aVar2.M) {
                                break;
                            }
                        }
                    }
                }
            } else {
                i4 = -1;
            }
            if (i4 == this.w0.size() - 1) {
                return false;
            }
            for (int size2 = this.w0.size() - 1; size2 > i4; size2--) {
                arrayList.add(this.w0.remove(size2));
                arrayList2.add(true);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Parcelable parcelable, androidx.fragment.app.i iVar) {
        if (this.F0 instanceof v) {
            a(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        }
        this.U0.a(iVar);
        a(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Parcelable parcelable) {
        FragmentState fragmentState;
        if (parcelable != null) {
            FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
            if (fragmentManagerState.o0 != null) {
                for (Fragment fragment : this.U0.c()) {
                    if (W0) {
                        Log.v(X0, "restoreSaveState: re-attaching retained " + fragment);
                    }
                    Iterator<FragmentState> it = fragmentManagerState.o0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            fragmentState = null;
                            break;
                        }
                        fragmentState = it.next();
                        if (fragmentState.p0.equals(fragment.mWho)) {
                            break;
                        }
                    }
                    if (fragmentState == null) {
                        if (W0) {
                            Log.v(X0, "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.o0);
                        }
                        a(fragment, 1, 0, 0, false);
                        fragment.mRemoving = true;
                        a(fragment, 0, 0, 0, false);
                    } else {
                        fragmentState.B0 = fragment;
                        fragment.mSavedViewState = null;
                        fragment.mBackStackNesting = 0;
                        fragment.mInLayout = false;
                        fragment.mAdded = false;
                        Fragment fragment2 = fragment.mTarget;
                        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
                        fragment.mTarget = null;
                        Bundle bundle = fragmentState.A0;
                        if (bundle != null) {
                            bundle.setClassLoader(this.F0.c().getClassLoader());
                            fragment.mSavedViewState = fragmentState.A0.getSparseParcelableArray(a1);
                            fragment.mSavedFragmentState = fragmentState.A0;
                        }
                    }
                }
                this.v0.clear();
                Iterator<FragmentState> it2 = fragmentManagerState.o0.iterator();
                while (it2.hasNext()) {
                    FragmentState next = it2.next();
                    if (next != null) {
                        Fragment a2 = next.a(this.F0.c().getClassLoader(), d());
                        a2.mFragmentManager = this;
                        if (W0) {
                            Log.v(X0, "restoreSaveState: active (" + a2.mWho + "): " + a2);
                        }
                        this.v0.put(a2.mWho, a2);
                        next.B0 = null;
                    }
                }
                this.u0.clear();
                ArrayList<String> arrayList = fragmentManagerState.p0;
                if (arrayList != null) {
                    Iterator<String> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        String next2 = it3.next();
                        Fragment fragment3 = this.v0.get(next2);
                        if (fragment3 == null) {
                            a(new IllegalStateException("No instantiated fragment for (" + next2 + ")"));
                        }
                        fragment3.mAdded = true;
                        if (W0) {
                            Log.v(X0, "restoreSaveState: added (" + next2 + "): " + fragment3);
                        }
                        if (!this.u0.contains(fragment3)) {
                            synchronized (this.u0) {
                                this.u0.add(fragment3);
                            }
                        } else {
                            throw new IllegalStateException("Already added " + fragment3);
                        }
                    }
                }
                BackStackState[] backStackStateArr = fragmentManagerState.q0;
                if (backStackStateArr != null) {
                    this.w0 = new ArrayList<>(backStackStateArr.length);
                    int i2 = 0;
                    while (true) {
                        BackStackState[] backStackStateArr2 = fragmentManagerState.q0;
                        if (i2 >= backStackStateArr2.length) {
                            break;
                        }
                        androidx.fragment.app.a a3 = backStackStateArr2[i2].a(this);
                        if (W0) {
                            Log.v(X0, "restoreAllState: back stack #" + i2 + " (index " + a3.M + "): " + a3);
                            PrintWriter printWriter = new PrintWriter(new androidx.core.i.d(X0));
                            a3.a("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.w0.add(a3);
                        int i3 = a3.M;
                        if (i3 >= 0) {
                            a(i3, a3);
                        }
                        i2++;
                    }
                } else {
                    this.w0 = null;
                }
                String str = fragmentManagerState.r0;
                if (str != null) {
                    this.I0 = this.v0.get(str);
                    v(this.I0);
                }
                this.t0 = fragmentManagerState.s0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@NonNull androidx.fragment.app.f fVar, @NonNull androidx.fragment.app.c cVar, @Nullable Fragment fragment) {
        if (this.F0 == null) {
            this.F0 = fVar;
            this.G0 = cVar;
            this.H0 = fragment;
            if (this.H0 != null) {
                N();
            }
            if (fVar instanceof androidx.activity.c) {
                androidx.activity.c cVar2 = (androidx.activity.c) fVar;
                this.y0 = cVar2.getOnBackPressedDispatcher();
                Fragment fragment2 = cVar2;
                if (fragment != null) {
                    fragment2 = fragment;
                }
                this.y0.a(fragment2, this.z0);
            }
            if (fragment != null) {
                this.U0 = fragment.mFragmentManager.g(fragment);
            } else if (fVar instanceof v) {
                this.U0 = androidx.fragment.app.j.a(((v) fVar).getViewModelStore());
            } else {
                this.U0 = new androidx.fragment.app.j(false);
            }
        } else {
            throw new IllegalStateException("Already attached");
        }
    }

    public void a(@NonNull Configuration configuration) {
        for (int i2 = 0; i2 < this.u0.size(); i2++) {
            Fragment fragment = this.u0.get(i2);
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    public boolean a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.E0 < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (int i2 = 0; i2 < this.u0.size(); i2++) {
            Fragment fragment = this.u0.get(i2);
            if (fragment != null && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.x0 != null) {
            for (int i3 = 0; i3 < this.x0.size(); i3++) {
                Fragment fragment2 = this.x0.get(i3);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.x0 = arrayList;
        return z;
    }

    public boolean a(@NonNull MenuItem menuItem) {
        if (this.E0 < 1) {
            return false;
        }
        for (int i2 = 0; i2 < this.u0.size(); i2++) {
            Fragment fragment = this.u0.get(i2);
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void a(@NonNull Menu menu) {
        if (this.E0 >= 1) {
            for (int i2 = 0; i2 < this.u0.size(); i2++) {
                Fragment fragment = this.u0.get(i2);
                if (fragment != null) {
                    fragment.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    public void a(Fragment fragment, Lifecycle.State state) {
        if (this.v0.get(fragment.mWho) == fragment && (fragment.mHost == null || fragment.getFragmentManager() == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    @Override // androidx.fragment.app.g
    public void a(@NonNull g.b bVar, boolean z) {
        this.D0.add(new i(bVar, z));
    }

    @Override // androidx.fragment.app.g
    public void a(@NonNull g.b bVar) {
        synchronized (this.D0) {
            int i2 = 0;
            int size = this.D0.size();
            while (true) {
                if (i2 >= size) {
                    break;
                } else if (this.D0.get(i2).f1284a == bVar) {
                    this.D0.remove(i2);
                    break;
                } else {
                    i2++;
                }
            }
        }
    }

    void a(@NonNull Fragment fragment, @NonNull Context context, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).a(fragment, context, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentAttached(this, fragment, context);
            }
        }
    }

    void a(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).a(fragment, bundle, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentActivityCreated(this, fragment, bundle);
            }
        }
    }

    void a(@NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.H0;
        if (fragment2 != null) {
            androidx.fragment.app.g fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof h) {
                ((h) fragmentManager).a(fragment, view, bundle, true);
            }
        }
        Iterator<i> it = this.D0.iterator();
        while (it.hasNext()) {
            i next = it.next();
            if (!z || next.f1285b) {
                next.f1284a.onFragmentViewCreated(this, fragment, view, bundle);
            }
        }
    }
}
