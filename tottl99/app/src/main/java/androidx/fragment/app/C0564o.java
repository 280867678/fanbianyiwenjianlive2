package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0634v;
import p006b.p028g.p038l.C1132w;
import p006b.p049l.C1205b;

/* renamed from: androidx.fragment.app.o */
/* loaded from: classes.dex */
public class C0564o {

    /* renamed from: a */
    private final C0544i f3164a;

    /* renamed from: b */
    private final Fragment f3165b;

    /* renamed from: c */
    private int f3166c = -1;

    /* renamed from: androidx.fragment.app.o$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0565a {

        /* renamed from: a */
        static final /* synthetic */ int[] f3167a;

        static {
            int[] iArr = new int[AbstractC0605e.EnumC0607b.values().length];
            f3167a = iArr;
            try {
                iArr[AbstractC0605e.EnumC0607b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3167a[AbstractC0605e.EnumC0607b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3167a[AbstractC0605e.EnumC0607b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C0564o(C0544i c0544i, Fragment fragment) {
        this.f3164a = c0544i;
        this.f3165b = fragment;
    }

    public C0564o(C0544i c0544i, Fragment fragment, C0562n c0562n) {
        this.f3164a = c0544i;
        this.f3165b = fragment;
        fragment.mSavedViewState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = c0562n.f3163m;
        fragment.mSavedFragmentState = bundle == null ? new Bundle() : bundle;
    }

    public C0564o(C0544i c0544i, ClassLoader classLoader, C0541f c0541f, C0562n c0562n) {
        this.f3164a = c0544i;
        Fragment mo3290a = c0541f.mo3290a(classLoader, c0562n.f3151a);
        this.f3165b = mo3290a;
        Bundle bundle = c0562n.f3160j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        mo3290a.setArguments(c0562n.f3160j);
        mo3290a.mWho = c0562n.f3152b;
        mo3290a.mFromLayout = c0562n.f3153c;
        mo3290a.mRestored = true;
        mo3290a.mFragmentId = c0562n.f3154d;
        mo3290a.mContainerId = c0562n.f3155e;
        mo3290a.mTag = c0562n.f3156f;
        mo3290a.mRetainInstance = c0562n.f3157g;
        mo3290a.mRemoving = c0562n.f3158h;
        mo3290a.mDetached = c0562n.f3159i;
        mo3290a.mHidden = c0562n.f3161k;
        mo3290a.mMaxState = AbstractC0605e.EnumC0607b.values()[c0562n.f3162l];
        Bundle bundle2 = c0562n.f3163m;
        mo3290a.mSavedFragmentState = bundle2 == null ? new Bundle() : bundle2;
        if (AbstractC0546j.m2962r0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + mo3290a);
        }
    }

    /* renamed from: n */
    private Bundle m3069n() {
        Bundle bundle = new Bundle();
        this.f3165b.performSaveInstanceState(bundle);
        this.f3164a.mo3305j(this.f3165b, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f3165b.mView != null) {
            mo3436q();
        }
        if (this.f3165b.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f3165b.mSavedViewState);
        }
        if (!this.f3165b.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f3165b.mUserVisibleHint);
        }
        return bundle;
    }

    /* renamed from: a */
    public void mo3421a() {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f3165b);
        }
        Fragment fragment = this.f3165b;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        C0544i c0544i = this.f3164a;
        Fragment fragment2 = this.f3165b;
        c0544i.mo3296a(fragment2, fragment2.mSavedFragmentState, false);
    }

    /* renamed from: b */
    public void mo3422b(AbstractC0542g<?> abstractC0542g, AbstractC0546j abstractC0546j, Fragment fragment) {
        Fragment fragment2 = this.f3165b;
        fragment2.mHost = abstractC0542g;
        fragment2.mParentFragment = fragment;
        fragment2.mFragmentManager = abstractC0546j;
        this.f3164a.mo3302g(fragment2, abstractC0542g.mo3292f(), false);
        this.f3165b.performAttach();
        Fragment fragment3 = this.f3165b;
        Fragment fragment4 = fragment3.mParentFragment;
        if (fragment4 == null) {
            abstractC0542g.mo3179h(fragment3);
        } else {
            fragment4.onAttachFragment(fragment3);
        }
        this.f3164a.mo3297b(this.f3165b, abstractC0542g.mo3292f(), false);
    }

    /* renamed from: c */
    public int mo3423c() {
        int i = this.f3166c;
        Fragment fragment = this.f3165b;
        if (fragment.mFromLayout) {
            i = fragment.mInLayout ? Math.max(i, 1) : i < 2 ? Math.min(i, fragment.mState) : Math.min(i, 1);
        }
        if (!this.f3165b.mAdded) {
            i = Math.min(i, 1);
        }
        Fragment fragment2 = this.f3165b;
        if (fragment2.mRemoving) {
            i = fragment2.isInBackStack() ? Math.min(i, 1) : Math.min(i, -1);
        }
        Fragment fragment3 = this.f3165b;
        if (fragment3.mDeferStart && fragment3.mState < 3) {
            i = Math.min(i, 2);
        }
        int i2 = C0565a.f3167a[this.f3165b.mMaxState.ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? Math.min(i, -1) : Math.min(i, 1) : Math.min(i, 3) : i;
    }

    /* renamed from: d */
    public void mo3424d() {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f3165b);
        }
        Fragment fragment = this.f3165b;
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            this.f3165b.mState = 1;
            return;
        }
        this.f3164a.mo3303h(fragment, fragment.mSavedFragmentState, false);
        Fragment fragment2 = this.f3165b;
        fragment2.performCreate(fragment2.mSavedFragmentState);
        C0544i c0544i = this.f3164a;
        Fragment fragment3 = this.f3165b;
        c0544i.mo3298c(fragment3, fragment3.mSavedFragmentState, false);
    }

    /* renamed from: e */
    public void mo3425e(AbstractC0539d abstractC0539d) {
        String str;
        if (this.f3165b.mFromLayout) {
            return;
        }
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f3165b);
        }
        ViewGroup viewGroup = null;
        Fragment fragment = this.f3165b;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = fragment.mContainerId;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f3165b + " for a container view with no id");
                }
                viewGroup = (ViewGroup) abstractC0539d.mo3142b(i);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f3165b;
                    if (!fragment2.mRestored) {
                        try {
                            str = fragment2.getResources().getResourceName(this.f3165b.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f3165b.mContainerId) + " (" + str + ") for fragment " + this.f3165b);
                    }
                }
            }
        }
        Fragment fragment3 = this.f3165b;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(fragment3.performGetLayoutInflater(fragment3.mSavedFragmentState), viewGroup, this.f3165b.mSavedFragmentState);
        View view = this.f3165b.mView;
        if (view == null) {
            return;
        }
        boolean z = false;
        view.setSaveFromParentEnabled(false);
        Fragment fragment4 = this.f3165b;
        fragment4.mView.setTag(C1205b.f6014a, fragment4);
        if (viewGroup != null) {
            viewGroup.addView(this.f3165b.mView);
        }
        Fragment fragment5 = this.f3165b;
        if (fragment5.mHidden) {
            fragment5.mView.setVisibility(8);
        }
        C1132w.m6313k0(this.f3165b.mView);
        Fragment fragment6 = this.f3165b;
        fragment6.onViewCreated(fragment6.mView, fragment6.mSavedFragmentState);
        C0544i c0544i = this.f3164a;
        Fragment fragment7 = this.f3165b;
        c0544i.mo3308m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
        Fragment fragment8 = this.f3165b;
        if (fragment8.mView.getVisibility() == 0 && this.f3165b.mContainer != null) {
            z = true;
        }
        fragment8.mIsNewlyAdded = z;
    }

    /* renamed from: f */
    public void mo3426f(AbstractC0542g<?> abstractC0542g, C0560m c0560m) {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f3165b);
        }
        Fragment fragment = this.f3165b;
        boolean z = true;
        boolean z2 = fragment.mRemoving && !fragment.isInBackStack();
        if (!(z2 || c0560m.mo3411o(this.f3165b))) {
            this.f3165b.mState = 0;
            return;
        }
        if (abstractC0542g instanceof AbstractC0634v) {
            z = c0560m.mo3409m();
        } else if (abstractC0542g.mo3292f() instanceof Activity) {
            z = true ^ ((Activity) abstractC0542g.mo3292f()).isChangingConfigurations();
        }
        if (z2 || z) {
            c0560m.mo3403g(this.f3165b);
        }
        this.f3165b.performDestroy();
        this.f3164a.mo3299d(this.f3165b, false);
    }

    /* renamed from: g */
    public void mo3427g(C0560m c0560m) {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f3165b);
        }
        this.f3165b.performDetach();
        boolean z = false;
        this.f3164a.mo3300e(this.f3165b, false);
        Fragment fragment = this.f3165b;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z = true;
        }
        if (z || c0560m.mo3411o(this.f3165b)) {
            if (AbstractC0546j.m2962r0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f3165b);
            }
            this.f3165b.initState();
        }
    }

    /* renamed from: h */
    public void mo3428h() {
        Fragment fragment = this.f3165b;
        if (!fragment.mFromLayout || !fragment.mInLayout || fragment.mPerformedCreateView) {
            return;
        }
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f3165b);
        }
        Fragment fragment2 = this.f3165b;
        fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.f3165b.mSavedFragmentState);
        View view = this.f3165b.mView;
        if (view == null) {
            return;
        }
        view.setSaveFromParentEnabled(false);
        Fragment fragment3 = this.f3165b;
        fragment3.mView.setTag(C1205b.f6014a, fragment3);
        Fragment fragment4 = this.f3165b;
        if (fragment4.mHidden) {
            fragment4.mView.setVisibility(8);
        }
        Fragment fragment5 = this.f3165b;
        fragment5.onViewCreated(fragment5.mView, fragment5.mSavedFragmentState);
        C0544i c0544i = this.f3164a;
        Fragment fragment6 = this.f3165b;
        c0544i.mo3308m(fragment6, fragment6.mView, fragment6.mSavedFragmentState, false);
    }

    /* renamed from: i */
    public Fragment mo3429i() {
        return this.f3165b;
    }

    /* renamed from: j */
    public void mo3430j() {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f3165b);
        }
        this.f3165b.performPause();
        this.f3164a.mo3301f(this.f3165b, false);
    }

    /* renamed from: k */
    public void mo3431k(ClassLoader classLoader) {
        Bundle bundle = this.f3165b.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f3165b;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f3165b;
        fragment2.mTargetWho = fragment2.mSavedFragmentState.getString("android:target_state");
        Fragment fragment3 = this.f3165b;
        if (fragment3.mTargetWho != null) {
            fragment3.mTargetRequestCode = fragment3.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment4 = this.f3165b;
        Boolean bool = fragment4.mSavedUserVisibleHint;
        if (bool != null) {
            fragment4.mUserVisibleHint = bool.booleanValue();
            this.f3165b.mSavedUserVisibleHint = null;
        } else {
            fragment4.mUserVisibleHint = fragment4.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment5 = this.f3165b;
        if (fragment5.mUserVisibleHint) {
            return;
        }
        fragment5.mDeferStart = true;
    }

    /* renamed from: l */
    public void mo3432l() {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this.f3165b);
        }
        Fragment fragment = this.f3165b;
        if (fragment.mView != null) {
            fragment.restoreViewState(fragment.mSavedFragmentState);
        }
        this.f3165b.mSavedFragmentState = null;
    }

    /* renamed from: m */
    public void mo3433m() {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f3165b);
        }
        this.f3165b.performResume();
        this.f3164a.mo3304i(this.f3165b, false);
        Fragment fragment = this.f3165b;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
    }

    /* renamed from: o */
    public Fragment.C0521g mo3434o() {
        Bundle m3069n;
        if (this.f3165b.mState <= -1 || (m3069n = m3069n()) == null) {
            return null;
        }
        return new Fragment.C0521g(m3069n);
    }

    /* renamed from: p */
    public C0562n mo3435p() {
        C0562n c0562n = new C0562n(this.f3165b);
        Fragment fragment = this.f3165b;
        if (fragment.mState <= -1 || c0562n.f3163m != null) {
            c0562n.f3163m = fragment.mSavedFragmentState;
        } else {
            Bundle m3069n = m3069n();
            c0562n.f3163m = m3069n;
            if (this.f3165b.mTargetWho != null) {
                if (m3069n == null) {
                    c0562n.f3163m = new Bundle();
                }
                c0562n.f3163m.putString("android:target_state", this.f3165b.mTargetWho);
                int i = this.f3165b.mTargetRequestCode;
                if (i != 0) {
                    c0562n.f3163m.putInt("android:target_req_state", i);
                }
            }
        }
        return c0562n;
    }

    /* renamed from: q */
    public void mo3436q() {
        if (this.f3165b.mView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f3165b.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() <= 0) {
            return;
        }
        this.f3165b.mSavedViewState = sparseArray;
    }

    /* renamed from: r */
    public void mo3437r(int i) {
        this.f3166c = i;
    }

    /* renamed from: s */
    public void mo3438s() {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f3165b);
        }
        this.f3165b.performStart();
        this.f3164a.mo3306k(this.f3165b, false);
    }

    /* renamed from: t */
    public void mo3439t() {
        if (AbstractC0546j.m2962r0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f3165b);
        }
        this.f3165b.performStop();
        this.f3164a.mo3307l(this.f3165b, false);
    }
}
