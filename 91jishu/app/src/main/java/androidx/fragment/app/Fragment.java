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
import androidx.core.app.AbstractC0458l;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;
import androidx.lifecycle.AbstractC0647v;
import androidx.lifecycle.C0624i;
import androidx.lifecycle.C0630m;
import androidx.lifecycle.C0638r;
import androidx.lifecycle.C0640t;
import androidx.lifecycle.C0646u;
import androidx.lifecycle.LiveData;
import androidx.savedstate.AbstractC0786b;
import androidx.savedstate.C0785a;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p006b.p028g.p038l.C1134g;
import p006b.p053n.p054a.AbstractC1229a;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, AbstractC0623h, AbstractC0647v, AbstractC0786b {
    static final int ACTIVITY_CREATED = 2;
    static final int ATTACHED = 0;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 4;
    static final int STARTED = 3;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    boolean mAdded;
    C0529d mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    private boolean mCalled;
    AbstractC0557j mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    private C0640t.AbstractC0642b mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    AbstractC0557j mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC0553g<?> mHost;
    boolean mInLayout;
    boolean mIsCreated;
    boolean mIsNewlyAdded;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    C0624i mLifecycleRegistry;
    AbstractC0618e.EnumC0620b mMaxState;
    boolean mMenuVisible;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    float mPostponedAlpha;
    Runnable mPostponedDurationRunnable;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;

    /* renamed from: mRetainInstanceChangedWhileDetached */
    boolean f2983xe2089496;
    Bundle mSavedFragmentState;
    C0785a mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mUserVisibleHint;
    View mView;
    C0600v mViewLifecycleOwner;
    C0630m<AbstractC0623h> mViewLifecycleOwnerLiveData;
    String mWho;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.Fragment$a */
    /* loaded from: classes.dex */
    public class RunnableC0526a implements Runnable {
        RunnableC0526a() {
            Fragment.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.startPostponedEnterTransition();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$b */
    /* loaded from: classes.dex */
    public class RunnableC0527b implements Runnable {
        RunnableC0527b() {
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
    public class C0528c extends AbstractC0550d {
        C0528c() {
            Fragment.this = r1;
        }

        @Override // androidx.fragment.app.AbstractC0550d
        /* renamed from: b */
        public View mo24263b(int i) {
            View view = Fragment.this.mView;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment " + this + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC0550d
        /* renamed from: c */
        public boolean mo24262c() {
            return Fragment.this.mView != null;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$d */
    /* loaded from: classes.dex */
    public static class C0529d {

        /* renamed from: a */
        View f2988a;

        /* renamed from: b */
        Animator f2989b;

        /* renamed from: c */
        int f2990c;

        /* renamed from: d */
        int f2991d;

        /* renamed from: e */
        int f2992e;

        /* renamed from: g */
        Object f2994g;

        /* renamed from: i */
        Object f2996i;

        /* renamed from: k */
        Object f2998k;

        /* renamed from: l */
        Boolean f2999l;

        /* renamed from: m */
        Boolean f3000m;

        /* renamed from: n */
        AbstractC0458l f3001n;

        /* renamed from: o */
        AbstractC0458l f3002o;

        /* renamed from: p */
        boolean f3003p;

        /* renamed from: q */
        AbstractC0531f f3004q;

        /* renamed from: r */
        boolean f3005r;

        /* renamed from: f */
        Object f2993f = null;

        /* renamed from: h */
        Object f2995h = null;

        /* renamed from: j */
        Object f2997j = null;

        C0529d() {
            Object obj = Fragment.USE_DEFAULT_TRANSITION;
            this.f2994g = obj;
            this.f2996i = obj;
            this.f2998k = obj;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$e */
    /* loaded from: classes.dex */
    public static class C0530e extends RuntimeException {
        public C0530e(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$f */
    /* loaded from: classes.dex */
    public interface AbstractC0531f {
        /* renamed from: a */
        void mo24123a();

        /* renamed from: b */
        void mo24122b();
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.fragment.app.Fragment$g */
    /* loaded from: classes.dex */
    public static class C0532g implements Parcelable {
        public static final Parcelable.Creator<C0532g> CREATOR = new C0533a();

        /* renamed from: a */
        final Bundle f3006a;

        /* renamed from: androidx.fragment.app.Fragment$g$a */
        /* loaded from: classes.dex */
        static class C0533a implements Parcelable.ClassLoaderCreator<C0532g> {
            C0533a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0532g createFromParcel(Parcel parcel) {
                return new C0532g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0532g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0532g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0532g[] newArray(int i) {
                return new C0532g[i];
            }
        }

        public C0532g(Bundle bundle) {
            this.f3006a = bundle;
        }

        C0532g(Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.f3006a = readBundle;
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
            parcel.writeBundle(this.f3006a);
        }
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new C0568k();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new RunnableC0526a();
        this.mMaxState = AbstractC0618e.EnumC0620b.RESUMED;
        this.mViewLifecycleOwnerLiveData = new C0630m<>();
        initLifecycle();
    }

    public Fragment(int i) {
        this();
        this.mContentLayoutId = i;
    }

    private C0529d ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new C0529d();
        }
        return this.mAnimationInfo;
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new C0624i(this);
        this.mSavedStateRegistryController = C0785a.m23038a(this);
        if (Build.VERSION.SDK_INT >= 19) {
            this.mLifecycleRegistry.mo23962a(new AbstractC0621f() { // from class: androidx.fragment.app.Fragment.2
                {
                    Fragment.this = this;
                }

                @Override // androidx.lifecycle.AbstractC0621f
                /* renamed from: c */
                public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
                    View view;
                    if (enumC0619a != AbstractC0618e.EnumC0619a.ON_STOP || (view = Fragment.this.mView) == null) {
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
            Fragment newInstance = C0552f.m24264d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(newInstance.getClass().getClassLoader());
                newInstance.setArguments(bundle);
            }
            return newInstance;
        } catch (IllegalAccessException e) {
            throw new C0530e("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw new C0530e("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw new C0530e("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw new C0530e("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e4);
        }
    }

    void callStartTransitionListener() {
        C0529d c0529d = this.mAnimationInfo;
        AbstractC0531f abstractC0531f = null;
        if (c0529d != null) {
            c0529d.f3003p = false;
            AbstractC0531f abstractC0531f2 = c0529d.f3004q;
            c0529d.f3004q = null;
            abstractC0531f = abstractC0531f2;
        }
        if (abstractC0531f != null) {
            abstractC0531f.mo24122b();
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
            AbstractC1229a.m21219b(this).mo21218a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        AbstractC0557j abstractC0557j = this.mChildFragmentManager;
        abstractC0557j.m24210M(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.m24184Z(str);
    }

    public final FragmentActivity getActivity() {
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g == null) {
            return null;
        }
        return (FragmentActivity) abstractC0553g.m24261e();
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null || (bool = c0529d.f3000m) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: getAllowReturnTransitionOverlap */
    public boolean m24354x754b36cf() {
        Boolean bool;
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null || (bool = c0529d.f2999l) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        return c0529d.f2988a;
    }

    public Animator getAnimator() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        return c0529d.f2989b;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final AbstractC0557j getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public Context getContext() {
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g == null) {
            return null;
        }
        return abstractC0553g.m24260f();
    }

    /* renamed from: getDefaultViewModelProviderFactory */
    public C0640t.AbstractC0642b m24353xff1f76e0() {
        if (this.mFragmentManager != null) {
            if (this.mDefaultFactory == null) {
                this.mDefaultFactory = new C0638r(requireActivity().getApplication(), this, getArguments());
            }
            return this.mDefaultFactory;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public Object getEnterTransition() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        return c0529d.f2993f;
    }

    public AbstractC0458l getEnterTransitionCallback() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        return c0529d.f3001n;
    }

    public Object getExitTransition() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        return c0529d.f2995h;
    }

    public AbstractC0458l getExitTransitionCallback() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        return c0529d.f3002o;
    }

    @Deprecated
    public final AbstractC0557j getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g == null) {
            return null;
        }
        return abstractC0553g.mo24256j();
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
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g != null) {
            LayoutInflater mo24255k = abstractC0553g.mo24255k();
            C1134g.m21653b(mo24255k, this.mChildFragmentManager.m24162i0());
            return mo24255k;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Override // androidx.lifecycle.AbstractC0623h
    public AbstractC0618e getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public AbstractC1229a getLoaderManager() {
        return AbstractC1229a.m21219b(this);
    }

    public int getNextAnim() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return 0;
        }
        return c0529d.f2991d;
    }

    public int getNextTransition() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return 0;
        }
        return c0529d.f2992e;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final AbstractC0557j getParentFragmentManager() {
        AbstractC0557j abstractC0557j = this.mFragmentManager;
        if (abstractC0557j != null) {
            return abstractC0557j;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public Object getReenterTransition() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        Object obj = c0529d.f2996i;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    public final boolean getRetainInstance() {
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        Object obj = c0529d.f2994g;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // androidx.savedstate.AbstractC0786b
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.mSavedStateRegistryController.m23037b();
    }

    /* renamed from: getSharedElementEnterTransition */
    public Object m24352x6eee98ec() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        return c0529d.f2997j;
    }

    /* renamed from: getSharedElementReturnTransition */
    public Object m24351xbb7ca7e6() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return null;
        }
        Object obj = c0529d.f2998k;
        return obj == USE_DEFAULT_TRANSITION ? m24352x6eee98ec() : obj;
    }

    public int getStateAfterAnimating() {
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return 0;
        }
        return c0529d.f2990c;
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
        AbstractC0557j abstractC0557j = this.mFragmentManager;
        if (abstractC0557j != null && (str = this.mTargetWho) != null) {
            return abstractC0557j.m24190W(str);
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

    public AbstractC0623h getViewLifecycleOwner() {
        C0600v c0600v = this.mViewLifecycleOwner;
        if (c0600v != null) {
            return c0600v;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public LiveData<AbstractC0623h> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.AbstractC0647v
    public C0646u getViewModelStore() {
        AbstractC0557j abstractC0557j = this.mFragmentManager;
        if (abstractC0557j != null) {
            return abstractC0557j.m24152n0(this);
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
        this.mChildFragmentManager = new C0568k();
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
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return false;
        }
        return c0529d.f3005r;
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
        C0529d c0529d = this.mAnimationInfo;
        if (c0529d == null) {
            return false;
        }
        return c0529d.f3003p;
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
        AbstractC0557j abstractC0557j = this.mFragmentManager;
        if (abstractC0557j == null) {
            return false;
        }
        return abstractC0557j.m24136v0();
    }

    public final boolean isVisible() {
        View view;
        return isAdded() && !isHidden() && (view = this.mView) != null && view.getWindowToken() != null && this.mView.getVisibility() == 0;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.m24227D0();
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
        AbstractC0553g<?> abstractC0553g = this.mHost;
        Activity m24261e = abstractC0553g == null ? null : abstractC0553g.m24261e();
        if (m24261e != null) {
            this.mCalled = false;
            onAttach(m24261e);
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
        if (!this.mChildFragmentManager.m24138u0(1)) {
            this.mChildFragmentManager.m24139u();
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
        AbstractC0553g<?> abstractC0553g = this.mHost;
        Activity m24261e = abstractC0553g == null ? null : abstractC0553g.m24261e();
        if (m24261e != null) {
            this.mCalled = false;
            onInflate(m24261e, attributeSet, bundle);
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
    public void m24350x61422fad(boolean z) {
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
        this.mChildFragmentManager.m24227D0();
        this.mState = 2;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            this.mChildFragmentManager.m24145r();
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onActivityCreated()");
    }

    public void performAttach() {
        this.mChildFragmentManager.m24167g(this.mHost, new C0528c(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.m24260f());
        if (this.mCalled) {
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onAttach()");
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
        this.mChildFragmentManager.m24143s(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (!this.mHidden) {
            return onContextItemSelected(menuItem) || this.mChildFragmentManager.m24141t(menuItem);
        }
        return false;
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.m24227D0();
        this.mState = 1;
        this.mCalled = false;
        this.mSavedStateRegistryController.m23036c(bundle);
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.m23954i(AbstractC0618e.EnumC0619a.ON_CREATE);
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onCreate()");
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                z = true;
                onCreateOptionsMenu(menu, menuInflater);
            }
            return z | this.mChildFragmentManager.m24137v(menu, menuInflater);
        }
        return false;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.m24227D0();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C0600v();
        View onCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = onCreateView;
        if (onCreateView != null) {
            this.mViewLifecycleOwner.m24000b();
            this.mViewLifecycleOwnerLiveData.mo21213l(this.mViewLifecycleOwner);
        } else if (this.mViewLifecycleOwner.m23999c()) {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        } else {
            this.mViewLifecycleOwner = null;
        }
    }

    public void performDestroy() {
        this.mChildFragmentManager.m24135w();
        this.mLifecycleRegistry.m23954i(AbstractC0618e.EnumC0619a.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public void performDestroyView() {
        this.mChildFragmentManager.m24133x();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m24001a(AbstractC0618e.EnumC0619a.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            AbstractC1229a.m21219b(this).mo21217c();
            this.mPerformedCreateView = false;
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onDestroyView()");
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled) {
            if (this.mChildFragmentManager.m24146q0()) {
                return;
            }
            this.mChildFragmentManager.m24135w();
            this.mChildFragmentManager = new C0568k();
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onDetach()");
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = onGetLayoutInflater;
        return onGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
        this.mChildFragmentManager.m24131y();
    }

    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
        this.mChildFragmentManager.m24129z(z);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (!this.mHidden) {
            return (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) || this.mChildFragmentManager.m24234A(menuItem);
        }
        return false;
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                onOptionsMenuClosed(menu);
            }
            this.mChildFragmentManager.m24232B(menu);
        }
    }

    public void performPause() {
        this.mChildFragmentManager.m24228D();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m24001a(AbstractC0618e.EnumC0619a.ON_PAUSE);
        }
        this.mLifecycleRegistry.m23954i(AbstractC0618e.EnumC0619a.ON_PAUSE);
        this.mState = 3;
        this.mCalled = false;
        onPause();
        if (this.mCalled) {
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onPause()");
    }

    /* renamed from: performPictureInPictureModeChanged */
    public void m24349xe1d54fb5(boolean z) {
        onPictureInPictureModeChanged(z);
        this.mChildFragmentManager.m24226E(z);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                z = true;
                onPrepareOptionsMenu(menu);
            }
            return z | this.mChildFragmentManager.m24224F(menu);
        }
        return false;
    }

    /* renamed from: performPrimaryNavigationFragmentChanged */
    public void m24348x9ab5812f() {
        boolean m24140t0 = this.mFragmentManager.m24140t0(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != m24140t0) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(m24140t0);
            m24350x61422fad(m24140t0);
            this.mChildFragmentManager.m24222G();
        }
    }

    public void performResume() {
        this.mChildFragmentManager.m24227D0();
        this.mChildFragmentManager.m24202Q(true);
        this.mState = 4;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new C0601w("Fragment " + this + " did not call through to super.onResume()");
        }
        C0624i c0624i = this.mLifecycleRegistry;
        AbstractC0618e.EnumC0619a enumC0619a = AbstractC0618e.EnumC0619a.ON_RESUME;
        c0624i.m23954i(enumC0619a);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m24001a(enumC0619a);
        }
        this.mChildFragmentManager.m24220H();
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.m23035d(bundle);
        Parcelable m24197S0 = this.mChildFragmentManager.m24197S0();
        if (m24197S0 != null) {
            bundle.putParcelable("android:support:fragments", m24197S0);
        }
    }

    public void performStart() {
        this.mChildFragmentManager.m24227D0();
        this.mChildFragmentManager.m24202Q(true);
        this.mState = 3;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new C0601w("Fragment " + this + " did not call through to super.onStart()");
        }
        C0624i c0624i = this.mLifecycleRegistry;
        AbstractC0618e.EnumC0619a enumC0619a = AbstractC0618e.EnumC0619a.ON_START;
        c0624i.m23954i(enumC0619a);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m24001a(enumC0619a);
        }
        this.mChildFragmentManager.m24218I();
    }

    public void performStop() {
        this.mChildFragmentManager.m24214K();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m24001a(AbstractC0618e.EnumC0619a.ON_STOP);
        }
        this.mLifecycleRegistry.m23954i(AbstractC0618e.EnumC0619a.ON_STOP);
        this.mState = 2;
        this.mCalled = false;
        onStop();
        if (this.mCalled) {
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onStop()");
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f3003p = true;
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        ensureAnimationInfo().f3003p = true;
        AbstractC0557j abstractC0557j = this.mFragmentManager;
        Handler m24259g = abstractC0557j != null ? abstractC0557j.f3114p.m24259g() : new Handler(Looper.getMainLooper());
        m24259g.removeCallbacks(this.mPostponedDurationRunnable);
        m24259g.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public final void requestPermissions(String[] strArr, int i) {
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g != null) {
            abstractC0553g.mo24254l(this, strArr, i);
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
    public final AbstractC0557j requireFragmentManager() {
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
        this.mChildFragmentManager.m24201Q0(parcelable);
        this.mChildFragmentManager.m24139u();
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
            this.mViewLifecycleOwner.m24001a(AbstractC0618e.EnumC0619a.ON_CREATE);
            return;
        }
        throw new C0601w("Fragment " + this + " did not call through to super.onViewStateRestored()");
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        ensureAnimationInfo().f3000m = Boolean.valueOf(z);
    }

    /* renamed from: setAllowReturnTransitionOverlap */
    public void m24347x703499db(boolean z) {
        ensureAnimationInfo().f2999l = Boolean.valueOf(z);
    }

    public void setAnimatingAway(View view) {
        ensureAnimationInfo().f2988a = view;
    }

    public void setAnimator(Animator animator) {
        ensureAnimationInfo().f2989b = animator;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager == null || !isStateSaved()) {
            this.mArguments = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    public void setEnterSharedElementCallback(AbstractC0458l abstractC0458l) {
        ensureAnimationInfo().f3001n = abstractC0458l;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().f2993f = obj;
    }

    public void setExitSharedElementCallback(AbstractC0458l abstractC0458l) {
        ensureAnimationInfo().f3002o = abstractC0458l;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().f2995h = obj;
    }

    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.mo24249q();
        }
    }

    public void setHideReplaced(boolean z) {
        ensureAnimationInfo().f3005r = z;
    }

    public void setInitialSavedState(C0532g c0532g) {
        Bundle bundle;
        if (this.mFragmentManager == null) {
            if (c0532g == null || (bundle = c0532g.f3006a) == null) {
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
            this.mHost.mo24249q();
        }
    }

    public void setNextAnim(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        ensureAnimationInfo().f2991d = i;
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo == null && i == 0) {
            return;
        }
        ensureAnimationInfo();
        this.mAnimationInfo.f2992e = i;
    }

    /* renamed from: setOnStartEnterTransitionListener */
    public void m24346x490a11e0(AbstractC0531f abstractC0531f) {
        ensureAnimationInfo();
        C0529d c0529d = this.mAnimationInfo;
        AbstractC0531f abstractC0531f2 = c0529d.f3004q;
        if (abstractC0531f == abstractC0531f2) {
            return;
        }
        if (abstractC0531f != null && abstractC0531f2 != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        if (c0529d.f3003p) {
            c0529d.f3004q = abstractC0531f;
        }
        if (abstractC0531f == null) {
            return;
        }
        abstractC0531f.mo24123a();
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().f2996i = obj;
    }

    public void setRetainInstance(boolean z) {
        this.mRetainInstance = z;
        AbstractC0557j abstractC0557j = this.mFragmentManager;
        if (abstractC0557j == null) {
            this.f2983xe2089496 = true;
        } else if (z) {
            abstractC0557j.m24171e(this);
        } else {
            abstractC0557j.m24205O0(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().f2994g = obj;
    }

    /* renamed from: setSharedElementEnterTransition */
    public void m24345x69d7fbf8(Object obj) {
        ensureAnimationInfo().f2997j = obj;
    }

    /* renamed from: setSharedElementReturnTransition */
    public void m24344x1dbfa65a(Object obj) {
        ensureAnimationInfo().f2998k = obj;
    }

    public void setStateAfterAnimating(int i) {
        ensureAnimationInfo().f2990c = i;
    }

    public void setTargetFragment(Fragment fragment, int i) {
        AbstractC0557j abstractC0557j = this.mFragmentManager;
        AbstractC0557j abstractC0557j2 = fragment != null ? fragment.mFragmentManager : null;
        if (abstractC0557j != null && abstractC0557j2 != null && abstractC0557j != abstractC0557j2) {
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
            this.mFragmentManager.m24225E0(this);
        }
        this.mUserVisibleHint = z;
        this.mDeferStart = this.mState < 3 && !z;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    /* renamed from: shouldShowRequestPermissionRationale */
    public boolean m24343xc35d0049(String str) {
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g != null) {
            return abstractC0553g.mo24252n(str);
        }
        return false;
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent) {
        startActivity(intent, null);
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g != null) {
            abstractC0553g.mo24251o(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }

    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g != null) {
            abstractC0553g.mo24251o(this, intent, i, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        AbstractC0553g<?> abstractC0553g = this.mHost;
        if (abstractC0553g != null) {
            abstractC0553g.mo24250p(this, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startPostponedEnterTransition() {
        AbstractC0557j abstractC0557j = this.mFragmentManager;
        if (abstractC0557j == null || abstractC0557j.f3114p == null) {
            ensureAnimationInfo().f3003p = false;
        } else if (Looper.myLooper() != this.mFragmentManager.f3114p.m24259g().getLooper()) {
            this.mFragmentManager.f3114p.m24259g().postAtFrontOfQueue(new RunnableC0527b());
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
