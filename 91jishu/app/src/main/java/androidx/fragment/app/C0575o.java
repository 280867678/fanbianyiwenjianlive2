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
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0647v;
import p006b.p028g.p038l.C1150w;
import p006b.p049l.C1223b;

/* renamed from: androidx.fragment.app.o */
/* loaded from: classes.dex */
public class C0575o {

    /* renamed from: a */
    private final C0555i f3165a;

    /* renamed from: b */
    private final Fragment f3166b;

    /* renamed from: c */
    private int f3167c = -1;

    /* renamed from: androidx.fragment.app.o$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0576a {

        /* renamed from: a */
        static final /* synthetic */ int[] f3168a;

        static {
            int[] iArr = new int[AbstractC0618e.EnumC0620b.values().length];
            f3168a = iArr;
            try {
                iArr[AbstractC0618e.EnumC0620b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3168a[AbstractC0618e.EnumC0620b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3168a[AbstractC0618e.EnumC0620b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C0575o(C0555i c0555i, Fragment fragment) {
        this.f3165a = c0555i;
        this.f3166b = fragment;
    }

    public C0575o(C0555i c0555i, Fragment fragment, C0573n c0573n) {
        this.f3165a = c0555i;
        this.f3166b = fragment;
        fragment.mSavedViewState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = c0573n.f3164m;
        fragment.mSavedFragmentState = bundle == null ? new Bundle() : bundle;
    }

    public C0575o(C0555i c0555i, ClassLoader classLoader, C0552f c0552f, C0573n c0573n) {
        this.f3165a = c0555i;
        Fragment mo24126a = c0552f.mo24126a(classLoader, c0573n.f3152a);
        this.f3166b = mo24126a;
        Bundle bundle = c0573n.f3161j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        mo24126a.setArguments(c0573n.f3161j);
        mo24126a.mWho = c0573n.f3153b;
        mo24126a.mFromLayout = c0573n.f3154c;
        mo24126a.mRestored = true;
        mo24126a.mFragmentId = c0573n.f3155d;
        mo24126a.mContainerId = c0573n.f3156e;
        mo24126a.mTag = c0573n.f3157f;
        mo24126a.mRetainInstance = c0573n.f3158g;
        mo24126a.mRemoving = c0573n.f3159h;
        mo24126a.mDetached = c0573n.f3160i;
        mo24126a.mHidden = c0573n.f3162k;
        mo24126a.mMaxState = AbstractC0618e.EnumC0620b.values()[c0573n.f3163l];
        Bundle bundle2 = c0573n.f3164m;
        mo24126a.mSavedFragmentState = bundle2 == null ? new Bundle() : bundle2;
        if (AbstractC0557j.m24144r0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + mo24126a);
        }
    }

    /* renamed from: n */
    private Bundle m24091n() {
        Bundle bundle = new Bundle();
        this.f3166b.performSaveInstanceState(bundle);
        this.f3165a.m24239j(this.f3166b, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f3166b.mView != null) {
            m24088q();
        }
        if (this.f3166b.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f3166b.mSavedViewState);
        }
        if (!this.f3166b.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f3166b.mUserVisibleHint);
        }
        return bundle;
    }

    /* renamed from: a */
    public void m24104a() {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f3166b);
        }
        Fragment fragment = this.f3166b;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        C0555i c0555i = this.f3165a;
        Fragment fragment2 = this.f3166b;
        c0555i.m24248a(fragment2, fragment2.mSavedFragmentState, false);
    }

    /* renamed from: b */
    public void m24103b(AbstractC0553g<?> abstractC0553g, AbstractC0557j abstractC0557j, Fragment fragment) {
        Fragment fragment2 = this.f3166b;
        fragment2.mHost = abstractC0553g;
        fragment2.mParentFragment = fragment;
        fragment2.mFragmentManager = abstractC0557j;
        this.f3165a.m24242g(fragment2, abstractC0553g.m24260f(), false);
        this.f3166b.performAttach();
        Fragment fragment3 = this.f3166b;
        Fragment fragment4 = fragment3.mParentFragment;
        if (fragment4 == null) {
            abstractC0553g.mo24258h(fragment3);
        } else {
            fragment4.onAttachFragment(fragment3);
        }
        this.f3165a.m24247b(this.f3166b, abstractC0553g.m24260f(), false);
    }

    /* renamed from: c */
    public int m24102c() {
        int i = this.f3167c;
        Fragment fragment = this.f3166b;
        if (fragment.mFromLayout) {
            i = fragment.mInLayout ? Math.max(i, 1) : i < 2 ? Math.min(i, fragment.mState) : Math.min(i, 1);
        }
        if (!this.f3166b.mAdded) {
            i = Math.min(i, 1);
        }
        Fragment fragment2 = this.f3166b;
        if (fragment2.mRemoving) {
            i = fragment2.isInBackStack() ? Math.min(i, 1) : Math.min(i, -1);
        }
        Fragment fragment3 = this.f3166b;
        if (fragment3.mDeferStart && fragment3.mState < 3) {
            i = Math.min(i, 2);
        }
        int i2 = C0576a.f3168a[this.f3166b.mMaxState.ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? Math.min(i, -1) : Math.min(i, 1) : Math.min(i, 3) : i;
    }

    /* renamed from: d */
    public void m24101d() {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f3166b);
        }
        Fragment fragment = this.f3166b;
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            this.f3166b.mState = 1;
            return;
        }
        this.f3165a.m24241h(fragment, fragment.mSavedFragmentState, false);
        Fragment fragment2 = this.f3166b;
        fragment2.performCreate(fragment2.mSavedFragmentState);
        C0555i c0555i = this.f3165a;
        Fragment fragment3 = this.f3166b;
        c0555i.m24246c(fragment3, fragment3.mSavedFragmentState, false);
    }

    /* renamed from: e */
    public void m24100e(AbstractC0550d abstractC0550d) {
        String str;
        if (this.f3166b.mFromLayout) {
            return;
        }
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f3166b);
        }
        ViewGroup viewGroup = null;
        Fragment fragment = this.f3166b;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = fragment.mContainerId;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f3166b + " for a container view with no id");
                }
                viewGroup = (ViewGroup) abstractC0550d.mo24263b(i);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f3166b;
                    if (!fragment2.mRestored) {
                        try {
                            str = fragment2.getResources().getResourceName(this.f3166b.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f3166b.mContainerId) + " (" + str + ") for fragment " + this.f3166b);
                    }
                }
            }
        }
        Fragment fragment3 = this.f3166b;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(fragment3.performGetLayoutInflater(fragment3.mSavedFragmentState), viewGroup, this.f3166b.mSavedFragmentState);
        View view = this.f3166b.mView;
        if (view == null) {
            return;
        }
        boolean z = false;
        view.setSaveFromParentEnabled(false);
        Fragment fragment4 = this.f3166b;
        fragment4.mView.setTag(C1223b.f6020a, fragment4);
        if (viewGroup != null) {
            viewGroup.addView(this.f3166b.mView);
        }
        Fragment fragment5 = this.f3166b;
        if (fragment5.mHidden) {
            fragment5.mView.setVisibility(8);
        }
        C1150w.m21535k0(this.f3166b.mView);
        Fragment fragment6 = this.f3166b;
        fragment6.onViewCreated(fragment6.mView, fragment6.mSavedFragmentState);
        C0555i c0555i = this.f3165a;
        Fragment fragment7 = this.f3166b;
        c0555i.m24236m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
        Fragment fragment8 = this.f3166b;
        if (fragment8.mView.getVisibility() == 0 && this.f3166b.mContainer != null) {
            z = true;
        }
        fragment8.mIsNewlyAdded = z;
    }

    /* renamed from: f */
    public void m24099f(AbstractC0553g<?> abstractC0553g, C0571m c0571m) {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f3166b);
        }
        Fragment fragment = this.f3166b;
        boolean z = true;
        boolean z2 = fragment.mRemoving && !fragment.isInBackStack();
        if (!(z2 || c0571m.m24107o(this.f3166b))) {
            this.f3166b.mState = 0;
            return;
        }
        if (abstractC0553g instanceof AbstractC0647v) {
            z = c0571m.m24109m();
        } else if (abstractC0553g.m24260f() instanceof Activity) {
            z = true ^ ((Activity) abstractC0553g.m24260f()).isChangingConfigurations();
        }
        if (z2 || z) {
            c0571m.m24115g(this.f3166b);
        }
        this.f3166b.performDestroy();
        this.f3165a.m24245d(this.f3166b, false);
    }

    /* renamed from: g */
    public void m24098g(C0571m c0571m) {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f3166b);
        }
        this.f3166b.performDetach();
        boolean z = false;
        this.f3165a.m24244e(this.f3166b, false);
        Fragment fragment = this.f3166b;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z = true;
        }
        if (z || c0571m.m24107o(this.f3166b)) {
            if (AbstractC0557j.m24144r0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f3166b);
            }
            this.f3166b.initState();
        }
    }

    /* renamed from: h */
    public void m24097h() {
        Fragment fragment = this.f3166b;
        if (!fragment.mFromLayout || !fragment.mInLayout || fragment.mPerformedCreateView) {
            return;
        }
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f3166b);
        }
        Fragment fragment2 = this.f3166b;
        fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.f3166b.mSavedFragmentState);
        View view = this.f3166b.mView;
        if (view == null) {
            return;
        }
        view.setSaveFromParentEnabled(false);
        Fragment fragment3 = this.f3166b;
        fragment3.mView.setTag(C1223b.f6020a, fragment3);
        Fragment fragment4 = this.f3166b;
        if (fragment4.mHidden) {
            fragment4.mView.setVisibility(8);
        }
        Fragment fragment5 = this.f3166b;
        fragment5.onViewCreated(fragment5.mView, fragment5.mSavedFragmentState);
        C0555i c0555i = this.f3165a;
        Fragment fragment6 = this.f3166b;
        c0555i.m24236m(fragment6, fragment6.mView, fragment6.mSavedFragmentState, false);
    }

    /* renamed from: i */
    public Fragment m24096i() {
        return this.f3166b;
    }

    /* renamed from: j */
    public void m24095j() {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f3166b);
        }
        this.f3166b.performPause();
        this.f3165a.m24243f(this.f3166b, false);
    }

    /* renamed from: k */
    public void m24094k(ClassLoader classLoader) {
        Bundle bundle = this.f3166b.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f3166b;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f3166b;
        fragment2.mTargetWho = fragment2.mSavedFragmentState.getString("android:target_state");
        Fragment fragment3 = this.f3166b;
        if (fragment3.mTargetWho != null) {
            fragment3.mTargetRequestCode = fragment3.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment4 = this.f3166b;
        Boolean bool = fragment4.mSavedUserVisibleHint;
        if (bool != null) {
            fragment4.mUserVisibleHint = bool.booleanValue();
            this.f3166b.mSavedUserVisibleHint = null;
        } else {
            fragment4.mUserVisibleHint = fragment4.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment5 = this.f3166b;
        if (fragment5.mUserVisibleHint) {
            return;
        }
        fragment5.mDeferStart = true;
    }

    /* renamed from: l */
    public void m24093l() {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this.f3166b);
        }
        Fragment fragment = this.f3166b;
        if (fragment.mView != null) {
            fragment.restoreViewState(fragment.mSavedFragmentState);
        }
        this.f3166b.mSavedFragmentState = null;
    }

    /* renamed from: m */
    public void m24092m() {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f3166b);
        }
        this.f3166b.performResume();
        this.f3165a.m24240i(this.f3166b, false);
        Fragment fragment = this.f3166b;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
    }

    /* renamed from: o */
    public Fragment.C0532g m24090o() {
        Bundle m24091n;
        if (this.f3166b.mState <= -1 || (m24091n = m24091n()) == null) {
            return null;
        }
        return new Fragment.C0532g(m24091n);
    }

    /* renamed from: p */
    public C0573n m24089p() {
        C0573n c0573n = new C0573n(this.f3166b);
        Fragment fragment = this.f3166b;
        if (fragment.mState <= -1 || c0573n.f3164m != null) {
            c0573n.f3164m = fragment.mSavedFragmentState;
        } else {
            Bundle m24091n = m24091n();
            c0573n.f3164m = m24091n;
            if (this.f3166b.mTargetWho != null) {
                if (m24091n == null) {
                    c0573n.f3164m = new Bundle();
                }
                c0573n.f3164m.putString("android:target_state", this.f3166b.mTargetWho);
                int i = this.f3166b.mTargetRequestCode;
                if (i != 0) {
                    c0573n.f3164m.putInt("android:target_req_state", i);
                }
            }
        }
        return c0573n;
    }

    /* renamed from: q */
    public void m24088q() {
        if (this.f3166b.mView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f3166b.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() <= 0) {
            return;
        }
        this.f3166b.mSavedViewState = sparseArray;
    }

    /* renamed from: r */
    public void m24087r(int i) {
        this.f3167c = i;
    }

    /* renamed from: s */
    public void m24086s() {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f3166b);
        }
        this.f3166b.performStart();
        this.f3165a.m24238k(this.f3166b, false);
    }

    /* renamed from: t */
    public void m24085t() {
        if (AbstractC0557j.m24144r0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f3166b);
        }
        this.f3166b.performStop();
        this.f3165a.m24237l(this.f3166b, false);
    }
}
