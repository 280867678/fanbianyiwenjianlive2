package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.app.AbstractC0447l;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0608f;
import androidx.lifecycle.AbstractC0610h;
import androidx.lifecycle.AbstractC0634v;
import androidx.lifecycle.C0611i;
import androidx.lifecycle.C0617m;
import androidx.lifecycle.C0625r;
import androidx.lifecycle.C0627t;
import androidx.lifecycle.C0633u;
import androidx.lifecycle.LiveData;
import androidx.savedstate.AbstractC0769b;
import androidx.savedstate.C0768a;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p006b.p028g.p038l.C1116g;
import p006b.p053n.p054a.AbstractC1211a;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, AbstractC0610h, AbstractC0634v, AbstractC0769b {
    static final int ACTIVITY_CREATED = 2;
    static final int ATTACHED = 0;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 4;
    static final int STARTED = 3;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    boolean mAdded;
    C0518d mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    private boolean mCalled;
    AbstractC0546j mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    private C0627t.AbstractC0629b mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    AbstractC0546j mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC0542g<?> mHost;
    boolean mInLayout;
    boolean mIsCreated;
    boolean mIsNewlyAdded;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    C0611i mLifecycleRegistry;
    AbstractC0605e.EnumC0607b mMaxState;
    boolean mMenuVisible;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    float mPostponedAlpha;
    Runnable mPostponedDurationRunnable;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;

    /* renamed from: mRetainInstanceChangedWhileDetached */
    boolean f28094xe2089496;
    Bundle mSavedFragmentState;
    C0768a mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mUserVisibleHint;
    View mView;
    C0589v mViewLifecycleOwner;
    C0617m<AbstractC0610h> mViewLifecycleOwnerLiveData;
    String mWho;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.Fragment$a */
    /* loaded from: classes.dex */
    public class RunnableC0515a implements Runnable {
        RunnableC0515a() {
            Fragment.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.startPostponedEnterTransition();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$b */
    /* loaded from: classes.dex */
    public class RunnableC0516b implements Runnable {
        RunnableC0516b() {
            Fragment.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.callStartTransitionListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.Fragment$c */
    /* loaded from: classes.dex */
    public class C0517c extends AbstractC0539d {
        C0517c() {
            Fragment.this = r1;
        }

        @Override // androidx.fragment.app.AbstractC0539d
        /* renamed from: b */
        public View mo3142b(int i) {
            View view = Fragment.this.mView;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment " + this + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC0539d
        /* renamed from: c */
        public boolean mo3143c() {
            return Fragment.this.mView != null;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$d */
    /* loaded from: classes.dex */
    public static class C0518d {

        /* renamed from: a */
        View f2987a;

        /* renamed from: b */
        Animator f2988b;

        /* renamed from: c */
        int f2989c;

        /* renamed from: d */
        int f2990d;

        /* renamed from: e */
        int f2991e;

        /* renamed from: g */
        Object f2993g;

        /* renamed from: i */
        Object f2995i;

        /* renamed from: k */
        Object f2997k;

        /* renamed from: l */
        Boolean f2998l;

        /* renamed from: m */
        Boolean f2999m;

        /* renamed from: n */
        AbstractC0447l f3000n;

        /* renamed from: o */
        AbstractC0447l f3001o;

        /* renamed from: p */
        boolean f3002p;

        /* renamed from: q */
        AbstractC0520f f3003q;

        /* renamed from: r */
        boolean f3004r;

        /* renamed from: f */
        Object f2992f = null;

        /* renamed from: h */
        Object f2994h = null;

        /* renamed from: j */
        Object f2996j = null;

        C0518d() {
            Object obj = Fragment.USE_DEFAULT_TRANSITION;
            this.f2993g = obj;
            this.f2995i = obj;
            this.f2997k = obj;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$e */
    /* loaded from: classes.dex */
    public static class C0519e extends RuntimeException {
        public C0519e(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$f */
    /* loaded from: classes.dex */
    public interface AbstractC0520f {
        /* renamed from: a */
        void mo3144a();

        /* renamed from: b */
        void mo3145b();
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.fragment.app.Fragment$g */
    /* loaded from: classes.dex */
    public static class C0521g implements Parcelable {
        public static final Parcelable.Creator<C0521g> CREATOR = new C0522a();

        /* renamed from: a */
        final Bundle f3005a;

        /* renamed from: androidx.fragment.app.Fragment$g$a */
        /* loaded from: classes.dex */
        static class C0522a implements Parcelable.ClassLoaderCreator<C0521g> {
            C0522a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0521g createFromParcel(Parcel parcel) {
                return new C0521g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0521g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0521g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0521g[] newArray(int i) {
                return new C0521g[i];
            }
        }

        public C0521g(Bundle bundle) {
            this.f3005a = bundle;
        }

        C0521g(Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.f3005a = readBundle;
            if (classLoader == null || readBundle == null) {
                return;
            }
            readBundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.f3005a);
        }
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new C0557k();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new RunnableC0515a();
        this.mMaxState = AbstractC0605e.EnumC0607b.RESUMED;
        this.mViewLifecycleOwnerLiveData = new C0617m<>();
        initLifecycle();
    }

    public Fragment(int i) {
        this();
        this.mContentLayoutId = i;
    }

    private C0518d ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new C0518d();
        }
        return this.mAnimationInfo;
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new C0611i(this);
        this.mSavedStateRegistryController = C0768a.m4477a(this);
        if (Build.VERSION.SDK_INT >= 19) {
            this.mLifecycleRegistry.mo3578a(new AbstractC0608f() { // from class: androidx.fragment.app.Fragment.2
                {
                    Fragment.this = this;
                }

                @Override // androidx.lifecycle.AbstractC0608f
                /* renamed from: c */
                public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
                    View view;
                    if (enumC0606a != AbstractC0605e.EnumC0606a.ON_STOP || (view = Fragment.this.mView) == null) {
                        return;
                    }
                    view.cancelPendingInputEvents();
                }
            });
        }
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment newInstance = C0541f.m2903d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(newInstance.getClass().getClassLoader());
                newInstance.setArguments(bundle);
            }
            return newInstance;
        } catch (IllegalAccessException e) {
            throw new C0519e("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw new C0519e("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw new C0519e("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw new C0519e("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e4);
        }
    }

    void callStartTransitionListener() {
        C0518d c0518d = this.mAnimationInfo;
        AbstractC0520f abstractC0520f = null;
        if (c0518d != null) {
            c0518d.f3002p = false;
            AbstractC0520f abstractC0520f2 = c0518d.f3003q;
            c0518d.f3003q = null;
            abstractC0520f = abstractC0520f2;
        }
        if (abstractC0520f != null) {
            abstractC0520f.mo3145b();
        }
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        Fragment targetFragment = getTargetFragment();
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        if (getNextAnim() != 0) {
            printWriter.print(str);
            printWriter.print("mNextAnim=");
            printWriter.println(getNextAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
            printWriter.print(str);
            printWriter.print("mStateAfterAnimating=");
            printWriter.println(getStateAfterAnimating());
        }
        if (getContext() != null) {
            AbstractC1211a.m6698b(this).mo6293a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        AbstractC0546j abstractC0546j = this.mChildFragmentManager;
        abstractC0546j.mo3329M(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.mo3346Z(str);
    }

    public final FragmentActivity getActivity() {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g == null) {
            return null;
        }
        return (FragmentActivity) abstractC0542g.mo3291e();
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null || (bool = c0518d.f2999m) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: getAllowReturnTransitionOverlap */
    public boolean m33009x754b36cf() {
        Boolean bool;
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null || (bool = c0518d.f2998l) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        return c0518d.f2987a;
    }

    public Animator getAnimator() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        return c0518d.f2988b;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final AbstractC0546j getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public Context getContext() {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g == null) {
            return null;
        }
        return abstractC0542g.mo3292f();
    }

    /* renamed from: getDefaultViewModelProviderFactory */
    public C0627t.AbstractC0629b m33008xff1f76e0() {
        if (this.mFragmentManager != null) {
            if (this.mDefaultFactory == null) {
                this.mDefaultFactory = new C0625r(requireActivity().getApplication(), this, getArguments());
            }
            return this.mDefaultFactory;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public Object getEnterTransition() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        return c0518d.f2992f;
    }

    public AbstractC0447l getEnterTransitionCallback() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        return c0518d.f3000n;
    }

    public Object getExitTransition() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        return c0518d.f2994h;
    }

    public AbstractC0447l getExitTransitionCallback() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        return c0518d.f3001o;
    }

    @Deprecated
    public final AbstractC0546j getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g == null) {
            return null;
        }
        return abstractC0542g.mo3181j();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g != null) {
            LayoutInflater mo3182k = abstractC0542g.mo3182k();
            C1116g.m6194b(mo3182k, this.mChildFragmentManager.mo3360i0());
            return mo3182k;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Override // androidx.lifecycle.AbstractC0610h
    public AbstractC0605e getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public AbstractC1211a getLoaderManager() {
        return AbstractC1211a.m6698b(this);
    }

    public int getNextAnim() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return 0;
        }
        return c0518d.f2990d;
    }

    public int getNextTransition() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return 0;
        }
        return c0518d.f2991e;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final AbstractC0546j getParentFragmentManager() {
        AbstractC0546j abstractC0546j = this.mFragmentManager;
        if (abstractC0546j != null) {
            return abstractC0546j;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public Object getReenterTransition() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        Object obj = c0518d.f2995i;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    public final boolean getRetainInstance() {
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        Object obj = c0518d.f2993g;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // androidx.savedstate.AbstractC0769b
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.mSavedStateRegistryController.mo4608b();
    }

    /* renamed from: getSharedElementEnterTransition */
    public Object m33007x6eee98ec() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        return c0518d.f2996j;
    }

    /* renamed from: getSharedElementReturnTransition */
    public Object m33006xbb7ca7e6() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return null;
        }
        Object obj = c0518d.f2997k;
        return obj == USE_DEFAULT_TRANSITION ? m33007x6eee98ec() : obj;
    }

    public int getStateAfterAnimating() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return 0;
        }
        return c0518d.f2989c;
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public final String getTag() {
        return this.mTag;
    }

    public final Fragment getTargetFragment() {
        String str;
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        AbstractC0546j abstractC0546j = this.mFragmentManager;
        if (abstractC0546j != null && (str = this.mTargetWho) != null) {
            return abstractC0546j.mo3341W(str);
        }
        return null;
    }

    public final int getTargetRequestCode() {
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i) {
        return getResources().getText(i);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public AbstractC0610h getViewLifecycleOwner() {
        C0589v c0589v = this.mViewLifecycleOwner;
        if (c0589v != null) {
            return c0589v;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public LiveData<AbstractC0610h> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.AbstractC0634v
    public C0633u getViewModelStore() {
        AbstractC0546j abstractC0546j = this.mFragmentManager;
        if (abstractC0546j != null) {
            return abstractC0546j.mo3366n0(this);
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        initLifecycle();
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new C0557k();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        return this.mHidden;
    }

    public boolean isHideReplaced() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return false;
        }
        return c0518d.f3004r;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        return this.mMenuVisible;
    }

    public boolean isPostponed() {
        C0518d c0518d = this.mAnimationInfo;
        if (c0518d == null) {
            return false;
        }
        return c0518d.f3002p;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isRemovingParent() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null && (parentFragment.isRemoving() || parentFragment.isRemovingParent());
    }

    public final boolean isResumed() {
        return this.mState >= 4;
    }

    public final boolean isStateSaved() {
        AbstractC0546j abstractC0546j = this.mFragmentManager;
        if (abstractC0546j == null) {
            return false;
        }
        return abstractC0546j.mo3379v0();
    }

    public final boolean isVisible() {
        View view;
        return isAdded() && !isHidden() && (view = this.mView) != null && view.getWindowToken() != null && this.mView.getVisibility() == 0;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.mo3316D0();
    }

    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        AbstractC0542g<?> abstractC0542g = this.mHost;
        Activity mo3291e = abstractC0542g == null ? null : abstractC0542g.mo3291e();
        if (mo3291e != null) {
            this.mCalled = false;
            onAttach(mo3291e);
        }
    }

    public void onAttachFragment(Fragment fragment) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState(bundle);
        if (!this.mChildFragmentManager.mo3377u0(1)) {
            this.mChildFragmentManager.mo3376u();
        }
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.mContentLayoutId;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z) {
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        AbstractC0542g<?> abstractC0542g = this.mHost;
        Activity mo3291e = abstractC0542g == null ? null : abstractC0542g.mo3291e();
        if (mo3291e != null) {
            this.mCalled = false;
            onInflate(mo3291e, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    public void onPrepareOptionsMenu(Menu menu) {
    }

    /* renamed from: onPrimaryNavigationFragmentChanged */
    public void m33005x61422fad(boolean z) {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.mo3316D0();
        this.mState = 2;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            this.mChildFragmentManager.mo3371r();
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onActivityCreated()");
    }

    public void performAttach() {
        this.mChildFragmentManager.mo3355g(this.mHost, new C0517c(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.mo3292f());
        if (this.mCalled) {
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onAttach()");
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
        this.mChildFragmentManager.mo3372s(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (!this.mHidden) {
            return onContextItemSelected(menuItem) || this.mChildFragmentManager.mo3373t(menuItem);
        }
        return false;
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.mo3316D0();
        this.mState = 1;
        this.mCalled = false;
        this.mSavedStateRegistryController.mo4609c(bundle);
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.mo3582i(AbstractC0605e.EnumC0606a.ON_CREATE);
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onCreate()");
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                z = true;
                onCreateOptionsMenu(menu, menuInflater);
            }
            return z | this.mChildFragmentManager.mo3378v(menu, menuInflater);
        }
        return false;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.mo3316D0();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C0589v();
        View onCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = onCreateView;
        if (onCreateView != null) {
            this.mViewLifecycleOwner.mo3530b();
            this.mViewLifecycleOwnerLiveData.mo3555l(this.mViewLifecycleOwner);
        } else if (this.mViewLifecycleOwner.mo3531c()) {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        } else {
            this.mViewLifecycleOwner = null;
        }
    }

    public void performDestroy() {
        this.mChildFragmentManager.mo3380w();
        this.mLifecycleRegistry.mo3582i(AbstractC0605e.EnumC0606a.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public void performDestroyView() {
        this.mChildFragmentManager.mo3382x();
        if (this.mView != null) {
            this.mViewLifecycleOwner.mo3529a(AbstractC0605e.EnumC0606a.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            AbstractC1211a.m6698b(this).mo6294c();
            this.mPerformedCreateView = false;
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onDestroyView()");
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled) {
            if (this.mChildFragmentManager.mo3370q0()) {
                return;
            }
            this.mChildFragmentManager.mo3380w();
            this.mChildFragmentManager = new C0557k();
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onDetach()");
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = onGetLayoutInflater;
        return onGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
        this.mChildFragmentManager.mo3383y();
    }

    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
        this.mChildFragmentManager.mo3384z(z);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (!this.mHidden) {
            return (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) || this.mChildFragmentManager.mo3310A(menuItem);
        }
        return false;
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                onOptionsMenuClosed(menu);
            }
            this.mChildFragmentManager.mo3312B(menu);
        }
    }

    public void performPause() {
        this.mChildFragmentManager.mo3315D();
        if (this.mView != null) {
            this.mViewLifecycleOwner.mo3529a(AbstractC0605e.EnumC0606a.ON_PAUSE);
        }
        this.mLifecycleRegistry.mo3582i(AbstractC0605e.EnumC0606a.ON_PAUSE);
        this.mState = 3;
        this.mCalled = false;
        onPause();
        if (this.mCalled) {
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onPause()");
    }

    /* renamed from: performPictureInPictureModeChanged */
    public void m33004xe1d54fb5(boolean z) {
        onPictureInPictureModeChanged(z);
        this.mChildFragmentManager.mo3317E(z);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                z = true;
                onPrepareOptionsMenu(menu);
            }
            return z | this.mChildFragmentManager.mo3319F(menu);
        }
        return false;
    }

    /* renamed from: performPrimaryNavigationFragmentChanged */
    public void m33003x9ab5812f() {
        boolean mo3374t0 = this.mFragmentManager.mo3374t0(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != mo3374t0) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(mo3374t0);
            m33005x61422fad(mo3374t0);
            this.mChildFragmentManager.mo3321G();
        }
    }

    public void performResume() {
        this.mChildFragmentManager.mo3316D0();
        this.mChildFragmentManager.mo3333Q(true);
        this.mState = 4;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new C0590w("Fragment " + this + " did not call through to super.onResume()");
        }
        C0611i c0611i = this.mLifecycleRegistry;
        AbstractC0605e.EnumC0606a enumC0606a = AbstractC0605e.EnumC0606a.ON_RESUME;
        c0611i.mo3582i(enumC0606a);
        if (this.mView != null) {
            this.mViewLifecycleOwner.mo3529a(enumC0606a);
        }
        this.mChildFragmentManager.mo3323H();
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.mo4610d(bundle);
        Parcelable mo3336S0 = this.mChildFragmentManager.mo3336S0();
        if (mo3336S0 != null) {
            bundle.putParcelable("android:support:fragments", mo3336S0);
        }
    }

    public void performStart() {
        this.mChildFragmentManager.mo3316D0();
        this.mChildFragmentManager.mo3333Q(true);
        this.mState = 3;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new C0590w("Fragment " + this + " did not call through to super.onStart()");
        }
        C0611i c0611i = this.mLifecycleRegistry;
        AbstractC0605e.EnumC0606a enumC0606a = AbstractC0605e.EnumC0606a.ON_START;
        c0611i.mo3582i(enumC0606a);
        if (this.mView != null) {
            this.mViewLifecycleOwner.mo3529a(enumC0606a);
        }
        this.mChildFragmentManager.mo3324I();
    }

    public void performStop() {
        this.mChildFragmentManager.mo3326K();
        if (this.mView != null) {
            this.mViewLifecycleOwner.mo3529a(AbstractC0605e.EnumC0606a.ON_STOP);
        }
        this.mLifecycleRegistry.mo3582i(AbstractC0605e.EnumC0606a.ON_STOP);
        this.mState = 2;
        this.mCalled = false;
        onStop();
        if (this.mCalled) {
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onStop()");
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f3002p = true;
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        ensureAnimationInfo().f3002p = true;
        AbstractC0546j abstractC0546j = this.mFragmentManager;
        Handler mo3293g = abstractC0546j != null ? abstractC0546j.f3113p.mo3293g() : new Handler(Looper.getMainLooper());
        mo3293g.removeCallbacks(this.mPostponedDurationRunnable);
        mo3293g.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public final void requestPermissions(String[] strArr, int i) {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g != null) {
            abstractC0542g.mo3183l(this, strArr, i);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Deprecated
    public final AbstractC0546j requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a host.");
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            if (getContext() == null) {
                throw new IllegalStateException("Fragment " + this + " is not attached to any Fragment or host");
            }
            throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
        }
        return parentFragment;
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public void restoreChildFragmentState(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.mChildFragmentManager.mo3334Q0(parcelable);
        this.mChildFragmentManager.mo3376u();
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (this.mCalled) {
            if (this.mView == null) {
                return;
            }
            this.mViewLifecycleOwner.mo3529a(AbstractC0605e.EnumC0606a.ON_CREATE);
            return;
        }
        throw new C0590w("Fragment " + this + " did not call through to super.onViewStateRestored()");
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        ensureAnimationInfo().f2999m = Boolean.valueOf(z);
    }

    /* renamed from: setAllowReturnTransitionOverlap */
    public void m33002x703499db(boolean z) {
        ensureAnimationInfo().f2998l = Boolean.valueOf(z);
    }

    public void setAnimatingAway(View view) {
        ensureAnimationInfo().f2987a = view;
    }

    public void setAnimator(Animator animator) {
        ensureAnimationInfo().f2988b = animator;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager == null || !isStateSaved()) {
            this.mArguments = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    public void setEnterSharedElementCallback(AbstractC0447l abstractC0447l) {
        ensureAnimationInfo().f3000n = abstractC0447l;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().f2992f = obj;
    }

    public void setExitSharedElementCallback(AbstractC0447l abstractC0447l) {
        ensureAnimationInfo().f3001o = abstractC0447l;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().f2994h = obj;
    }

    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.mo3188q();
        }
    }

    public void setHideReplaced(boolean z) {
        ensureAnimationInfo().f3004r = z;
    }

    public void setInitialSavedState(C0521g c0521g) {
        Bundle bundle;
        if (this.mFragmentManager == null) {
            if (c0521g == null || (bundle = c0521g.f3005a) == null) {
                bundle = null;
            }
            this.mSavedFragmentState = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added");
    }

    public void setMenuVisibility(boolean z) {
        if (this.mMenuVisible != z) {
            this.mMenuVisible = z;
            if (!this.mHasMenu || !isAdded() || isHidden()) {
                return;
            }
            this.mHost.mo3188q();
        }
    }

    public void setNextAnim(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        ensureAnimationInfo().f2990d = i;
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.f2991e = i;
    }

    /* renamed from: setOnStartEnterTransitionListener */
    public void m33001x490a11e0(AbstractC0520f abstractC0520f) {
        ensureAnimationInfo();
        C0518d c0518d = this.mAnimationInfo;
        AbstractC0520f abstractC0520f2 = c0518d.f3003q;
        if (abstractC0520f == abstractC0520f2) {
            return;
        }
        if (abstractC0520f != null && abstractC0520f2 != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        if (c0518d.f3002p) {
            c0518d.f3003q = abstractC0520f;
        }
        if (abstractC0520f == null) {
            return;
        }
        abstractC0520f.mo3144a();
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().f2995i = obj;
    }

    public void setRetainInstance(boolean z) {
        this.mRetainInstance = z;
        AbstractC0546j abstractC0546j = this.mFragmentManager;
        if (abstractC0546j == null) {
            this.f28094xe2089496 = true;
        } else if (z) {
            abstractC0546j.mo3352e(this);
        } else {
            abstractC0546j.mo3332O0(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().f2993g = obj;
    }

    /* renamed from: setSharedElementEnterTransition */
    public void m33000x69d7fbf8(Object obj) {
        ensureAnimationInfo().f2996j = obj;
    }

    /* renamed from: setSharedElementReturnTransition */
    public void m32999x1dbfa65a(Object obj) {
        ensureAnimationInfo().f2997k = obj;
    }

    public void setStateAfterAnimating(int i) {
        ensureAnimationInfo().f2989c = i;
    }

    public void setTargetFragment(Fragment fragment, int i) {
        AbstractC0546j abstractC0546j = this.mFragmentManager;
        AbstractC0546j abstractC0546j2 = fragment != null ? fragment.mFragmentManager : null;
        if (abstractC0546j != null && abstractC0546j2 != null && abstractC0546j != abstractC0546j2) {
            throw new IllegalArgumentException("Fragment " + fragment + " must share the same FragmentManager to be set as a target fragment");
        }
        for (Fragment fragment2 = fragment; fragment2 != null; fragment2 = fragment2.getTargetFragment()) {
            if (fragment2 == this) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
            this.mTargetRequestCode = i;
        } else {
            this.mTargetWho = fragment.mWho;
        }
        this.mTarget = null;
        this.mTargetRequestCode = i;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z) {
        if (!this.mUserVisibleHint && z && this.mState < 3 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            this.mFragmentManager.mo3318E0(this);
        }
        this.mUserVisibleHint = z;
        this.mDeferStart = this.mState < 3 && !z;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    /* renamed from: shouldShowRequestPermissionRationale */
    public boolean m32998xc35d0049(String str) {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g != null) {
            return abstractC0542g.mo3185n(str);
        }
        return false;
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent) {
        startActivity(intent, null);
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g != null) {
            abstractC0542g.mo3186o(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }

    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g != null) {
            abstractC0542g.mo3186o(this, intent, i, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        AbstractC0542g<?> abstractC0542g = this.mHost;
        if (abstractC0542g != null) {
            abstractC0542g.mo3187p(this, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startPostponedEnterTransition() {
        AbstractC0546j abstractC0546j = this.mFragmentManager;
        if (abstractC0546j == null || abstractC0546j.f3113p == null) {
            ensureAnimationInfo().f3002p = false;
        } else if (Looper.myLooper() != this.mFragmentManager.f3113p.mo3293g().getLooper()) {
            this.mFragmentManager.f3113p.mo3293g().postAtFrontOfQueue(new RunnableC0516b());
        } else {
            callStartTransitionListener();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.mWho);
        sb.append(")");
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" ");
            sb.append(this.mTag);
        }
        sb.append('}');
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }
}
