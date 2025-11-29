package android.support.p025v4.app;

import android.animation.Animator;
import android.app.Activity;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.LifecycleRegistry;
import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.ViewModelStore;
import android.arch.lifecycle.ViewModelStoreOwner;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.p033f.DebugUtils;
import android.support.p025v4.p033f.SimpleArrayMap;
import android.support.p025v4.view.LayoutInflaterCompat;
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
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;

/* renamed from: android.support.v4.app.f */
/* loaded from: classes.dex */
public class Fragment implements LifecycleOwner, ViewModelStoreOwner, ComponentCallbacks, View.OnCreateContextMenuListener {
    static final int ACTIVITY_CREATED = 2;
    static final int CREATED = 1;
    static final int INITIALIZING = 0;
    static final int RESUMED = 4;
    static final int STARTED = 3;
    boolean mAdded;
    C0257a mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mCalled;
    LayoutInflater$Factory2C0264k mChildFragmentManager;
    FragmentManagerNonConfig mChildNonConfig;
    ViewGroup mContainer;
    int mContainerId;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    LayoutInflater$Factory2C0264k mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    FragmentHostCallback mHost;
    boolean mInLayout;
    View mInnerView;
    boolean mIsCreated;
    boolean mIsNewlyAdded;
    LayoutInflater mLayoutInflater;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    float mPostponedAlpha;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetaining;
    Bundle mSavedFragmentState;
    Boolean mSavedUserVisibleHint;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    View mView;
    LifecycleOwner mViewLifecycleOwner;
    LifecycleRegistry mViewLifecycleRegistry;
    ViewModelStore mViewModelStore;
    String mWho;
    private static final SimpleArrayMap<String, Class<?>> sClassMap = new SimpleArrayMap<>();
    static final Object USE_DEFAULT_TRANSITION = new Object();
    int mState = 0;
    int mIndex = -1;
    int mTargetIndex = -1;
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    LifecycleRegistry mLifecycleRegistry = new LifecycleRegistry(this);
    MutableLiveData<LifecycleOwner> mViewLifecycleOwnerLiveData = new MutableLiveData<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Fragment.java */
    /* renamed from: android.support.v4.app.f$c */
    /* loaded from: classes.dex */
    public interface AbstractC0259c {
        /* renamed from: a */
        void mo24618a();

        /* renamed from: b */
        void mo24617b();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onAttachFragment(Fragment fVar) {
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void onDestroyOptionsMenu() {
    }

    public void onHiddenChanged(boolean z) {
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    @Override // android.arch.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public LifecycleOwner getViewLifecycleOwner() {
        LifecycleOwner eVar = this.mViewLifecycleOwner;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public LiveData<LifecycleOwner> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // android.arch.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        if (getContext() != null) {
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new ViewModelStore();
            }
            return this.mViewModelStore;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    /* compiled from: Fragment.java */
    /* renamed from: android.support.v4.app.f$d */
    /* loaded from: classes.dex */
    public static class C0260d implements Parcelable {
        public static final Parcelable.Creator<C0260d> CREATOR = new Parcelable.ClassLoaderCreator<C0260d>() { // from class: android.support.v4.app.f.d.1
            /* renamed from: a */
            public C0260d createFromParcel(Parcel parcel) {
                return new C0260d(parcel, null);
            }

            /* renamed from: a */
            public C0260d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0260d(parcel, classLoader);
            }

            /* renamed from: a */
            public C0260d[] newArray(int i) {
                return new C0260d[i];
            }
        };

        /* renamed from: a */
        final Bundle f1663a;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0260d(Bundle bundle) {
            this.f1663a = bundle;
        }

        C0260d(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle;
            this.f1663a = parcel.readBundle();
            if (classLoader != null && (bundle = this.f1663a) != null) {
                bundle.setClassLoader(classLoader);
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.f1663a);
        }
    }

    /* compiled from: Fragment.java */
    /* renamed from: android.support.v4.app.f$b */
    /* loaded from: classes.dex */
    public static class C0258b extends RuntimeException {
        public C0258b(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Class<?> cls = sClassMap.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                sClassMap.put(str, cls);
            }
            Fragment fVar = (Fragment) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(fVar.getClass().getClassLoader());
                fVar.setArguments(bundle);
            }
            return fVar;
        } catch (ClassNotFoundException e) {
            throw new C0258b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (IllegalAccessException e2) {
            throw new C0258b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (InstantiationException e3) {
            throw new C0258b("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e3);
        } catch (NoSuchMethodException e4) {
            throw new C0258b("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e4);
        } catch (InvocationTargetException e5) {
            throw new C0258b("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e5);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isSupportFragmentClass(Context context, String str) {
        try {
            Class<?> cls = sClassMap.get(str);
            if (cls == null) {
                cls = context.getClassLoader().loadClass(str);
                sClassMap.put(str, cls);
            }
            return Fragment.class.isAssignableFrom(cls);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mInnerView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onViewStateRestored()");
        } else if (this.mView != null) {
            this.mViewLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_CREATE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void setIndex(int i, Fragment fVar) {
        this.mIndex = i;
        if (fVar != null) {
            this.mWho = fVar.mWho + ":" + this.mIndex;
            return;
        }
        this.mWho = "android:fragment:" + this.mIndex;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        DebugUtils.m24311a(this, sb);
        if (this.mIndex >= 0) {
            sb.append(" #");
            sb.append(this.mIndex);
        }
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

    public final int getId() {
        return this.mFragmentId;
    }

    public final String getTag() {
        return this.mTag;
    }

    public void setArguments(Bundle bundle) {
        if (this.mIndex < 0 || !isStateSaved()) {
            this.mArguments = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already active and state has been saved");
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final boolean isStateSaved() {
        LayoutInflater$Factory2C0264k kVar = this.mFragmentManager;
        if (kVar == null) {
            return false;
        }
        return kVar.mo24659e();
    }

    public void setInitialSavedState(C0260d dVar) {
        if (this.mIndex < 0) {
            this.mSavedFragmentState = (dVar == null || dVar.f1663a == null) ? null : dVar.f1663a;
            return;
        }
        throw new IllegalStateException("Fragment already active");
    }

    public void setTargetFragment(Fragment fVar, int i) {
        FragmentManager fragmentManager = getFragmentManager();
        FragmentManager fragmentManager2 = fVar != null ? fVar.getFragmentManager() : null;
        if (fragmentManager == null || fragmentManager2 == null || fragmentManager == fragmentManager2) {
            for (Fragment fVar2 = fVar; fVar2 != null; fVar2 = fVar2.getTargetFragment()) {
                if (fVar2 == this) {
                    throw new IllegalArgumentException("Setting " + fVar + " as the target of " + this + " would create a target cycle");
                }
            }
            this.mTarget = fVar;
            this.mTargetRequestCode = i;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fVar + " must share the same FragmentManager to be set as a target fragment");
    }

    public final Fragment getTargetFragment() {
        return this.mTarget;
    }

    public final int getTargetRequestCode() {
        return this.mTargetRequestCode;
    }

    public Context getContext() {
        FragmentHostCallback iVar = this.mHost;
        if (iVar == null) {
            return null;
        }
        return iVar.m24751i();
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final FragmentActivity getActivity() {
        FragmentHostCallback iVar = this.mHost;
        if (iVar == null) {
            return null;
        }
        return (FragmentActivity) iVar.m24752h();
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Object getHost() {
        FragmentHostCallback iVar = this.mHost;
        if (iVar == null) {
            return null;
        }
        return iVar.mo24753g();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a host.");
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    public final CharSequence getText(int i) {
        return getResources().getText(i);
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public final FragmentManager getFragmentManager() {
        return this.mFragmentManager;
    }

    public final FragmentManager requireFragmentManager() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final FragmentManager getChildFragmentManager() {
        if (this.mChildFragmentManager == null) {
            instantiateChildFragmentManager();
            int i = this.mState;
            if (i >= 4) {
                this.mChildFragmentManager.m24628r();
            } else if (i >= 3) {
                this.mChildFragmentManager.m24630q();
            } else if (i >= 2) {
                this.mChildFragmentManager.m24632p();
            } else if (i >= 1) {
                this.mChildFragmentManager.m24634o();
            }
        }
        return this.mChildFragmentManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentManager peekChildFragmentManager() {
        return this.mChildFragmentManager;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isResumed() {
        return this.mState >= 4;
    }

    public final boolean isVisible() {
        View view;
        return isAdded() && !isHidden() && (view = this.mView) != null && view.getWindowToken() != null && this.mView.getVisibility() == 0;
    }

    public final boolean isHidden() {
        return this.mHidden;
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final boolean isMenuVisible() {
        return this.mMenuVisible;
    }

    public void setRetainInstance(boolean z) {
        this.mRetainInstance = z;
    }

    public final boolean getRetainInstance() {
        return this.mRetainInstance;
    }

    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (isAdded() && !isHidden()) {
                this.mHost.mo24756d();
            }
        }
    }

    public void setMenuVisibility(boolean z) {
        if (this.mMenuVisible != z) {
            this.mMenuVisible = z;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.mo24756d();
            }
        }
    }

    public void setUserVisibleHint(boolean z) {
        if (!this.mUserVisibleHint && z && this.mState < 3 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            this.mFragmentManager.m24684b(this);
        }
        this.mUserVisibleHint = z;
        this.mDeferStart = this.mState < 3 && !z;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    @Deprecated
    public LoaderManager getLoaderManager() {
        return LoaderManager.m24533a(this);
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        FragmentHostCallback iVar = this.mHost;
        if (iVar != null) {
            iVar.mo24763a(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, null);
    }

    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        FragmentHostCallback iVar = this.mHost;
        if (iVar != null) {
            iVar.mo24763a(this, intent, i, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        FragmentHostCallback iVar = this.mHost;
        if (iVar != null) {
            iVar.mo24762a(this, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final void requestPermissions(String[] strArr, int i) {
        FragmentHostCallback iVar = this.mHost;
        if (iVar != null) {
            iVar.mo24761a(this, strArr, i);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        FragmentHostCallback iVar = this.mHost;
        if (iVar != null) {
            return iVar.mo24760a(str);
        }
        return false;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        this.mLayoutInflater = onGetLayoutInflater(bundle);
        return this.mLayoutInflater;
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        FragmentHostCallback iVar = this.mHost;
        if (iVar != null) {
            LayoutInflater b = iVar.mo24758b();
            getChildFragmentManager();
            LayoutInflaterCompat.m23745a(b, this.mChildFragmentManager.m24621y());
            return b;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        FragmentHostCallback iVar = this.mHost;
        Activity h = iVar == null ? null : iVar.m24752h();
        if (h != null) {
            this.mCalled = false;
            onInflate(h, attributeSet, bundle);
        }
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        FragmentHostCallback iVar = this.mHost;
        Activity h = iVar == null ? null : iVar.m24752h();
        if (h != null) {
            this.mCalled = false;
            onAttach(h);
        }
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState(bundle);
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null && !kVar.m24687b(1)) {
            this.mChildFragmentManager.m24634o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void restoreChildFragmentState(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            if (this.mChildFragmentManager == null) {
                instantiateChildFragmentManager();
            }
            this.mChildFragmentManager.m24718a(parcelable, this.mChildNonConfig);
            this.mChildNonConfig = null;
            this.mChildFragmentManager.m24634o();
        }
    }

    public View getView() {
        return this.mView;
    }

    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDestroy() {
        boolean z = true;
        this.mCalled = true;
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            z = false;
        }
        ViewModelStore oVar = this.mViewModelStore;
        if (oVar != null && !z) {
            oVar.m26189a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initState() {
        this.mIndex = -1;
        this.mWho = null;
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = null;
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
        this.mRetaining = false;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        getActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    public void setEnterSharedElementCallback(SharedElementCallback adVar) {
        ensureAnimationInfo().f1658o = adVar;
    }

    public void setExitSharedElementCallback(SharedElementCallback adVar) {
        ensureAnimationInfo().f1659p = adVar;
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().f1650g = obj;
    }

    public Object getEnterTransition() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1650g;
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().f1651h = obj;
    }

    public Object getReturnTransition() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1651h == USE_DEFAULT_TRANSITION ? getEnterTransition() : this.mAnimationInfo.f1651h;
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().f1652i = obj;
    }

    public Object getExitTransition() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1652i;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().f1653j = obj;
    }

    public Object getReenterTransition() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1653j == USE_DEFAULT_TRANSITION ? getExitTransition() : this.mAnimationInfo.f1653j;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().f1654k = obj;
    }

    public Object getSharedElementEnterTransition() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1654k;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().f1655l = obj;
    }

    public Object getSharedElementReturnTransition() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1655l == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : this.mAnimationInfo.f1655l;
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        ensureAnimationInfo().f1657n = Boolean.valueOf(z);
    }

    public boolean getAllowEnterTransitionOverlap() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null || aVar.f1657n == null) {
            return true;
        }
        return this.mAnimationInfo.f1657n.booleanValue();
    }

    public void setAllowReturnTransitionOverlap(boolean z) {
        ensureAnimationInfo().f1656m = Boolean.valueOf(z);
    }

    public boolean getAllowReturnTransitionOverlap() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null || aVar.f1656m == null) {
            return true;
        }
        return this.mAnimationInfo.f1656m.booleanValue();
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().f1660q = true;
    }

    public void startPostponedEnterTransition() {
        LayoutInflater$Factory2C0264k kVar = this.mFragmentManager;
        if (kVar == null || kVar.f1693m == null) {
            ensureAnimationInfo().f1660q = false;
        } else if (Looper.myLooper() != this.mFragmentManager.f1693m.m24750j().getLooper()) {
            this.mFragmentManager.f1693m.m24750j().postAtFrontOfQueue(new Runnable() { // from class: android.support.v4.app.f.1
                @Override // java.lang.Runnable
                public void run() {
                    Fragment.this.callStartTransitionListener();
                }
            });
        } else {
            callStartTransitionListener();
        }
    }

    void callStartTransitionListener() {
        AbstractC0259c cVar;
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            cVar = null;
        } else {
            aVar.f1660q = false;
            cVar = aVar.f1661r;
            this.mAnimationInfo.f1661r = null;
        }
        if (cVar != null) {
            cVar.mo24618a();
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
        printWriter.print(" mIndex=");
        printWriter.print(this.mIndex);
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
        printWriter.print(" mRetaining=");
        printWriter.print(this.mRetaining);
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
        if (this.mTarget != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(this.mTarget);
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
        if (this.mInnerView != null) {
            printWriter.print(str);
            printWriter.print("mInnerView=");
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
            LoaderManager.m24533a(this).mo24532a(str, fileDescriptor, printWriter, strArr);
        }
        if (this.mChildFragmentManager != null) {
            printWriter.print(str);
            printWriter.println("Child " + this.mChildFragmentManager + ":");
            LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
            kVar.mo24694a(str + "  ", fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment findFragmentByWho(String str) {
        if (str.equals(this.mWho)) {
            return this;
        }
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            return kVar.m24675b(str);
        }
        return null;
    }

    void instantiateChildFragmentManager() {
        if (this.mHost != null) {
            this.mChildFragmentManager = new LayoutInflater$Factory2C0264k();
            this.mChildFragmentManager.m24707a(this.mHost, new FragmentContainer() { // from class: android.support.v4.app.f.2
                @Override // android.support.p025v4.app.FragmentContainer
                /* renamed from: a */
                public View mo24765a(int i) {
                    if (Fragment.this.mView != null) {
                        return Fragment.this.mView.findViewById(i);
                    }
                    throw new IllegalStateException("Fragment does not have a view");
                }

                @Override // android.support.p025v4.app.FragmentContainer
                /* renamed from: a */
                public boolean mo24766a() {
                    return Fragment.this.mView != null;
                }

                @Override // android.support.p025v4.app.FragmentContainer
                /* renamed from: a */
                public Fragment mo24793a(Context context, String str, Bundle bundle) {
                    return Fragment.this.mHost.mo24793a(context, str, bundle);
                }
            }, this);
            return;
        }
        throw new IllegalStateException("Fragment has not been attached yet.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performCreate(Bundle bundle) {
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24636n();
        }
        this.mState = 1;
        this.mCalled = false;
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_CREATE);
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onCreate()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24636n();
        }
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new LifecycleOwner() { // from class: android.support.v4.app.f.3
            @Override // android.arch.lifecycle.LifecycleOwner
            public Lifecycle getLifecycle() {
                if (Fragment.this.mViewLifecycleRegistry == null) {
                    Fragment fVar = Fragment.this;
                    fVar.mViewLifecycleRegistry = new LifecycleRegistry(fVar.mViewLifecycleOwner);
                }
                return Fragment.this.mViewLifecycleRegistry;
            }
        };
        this.mViewLifecycleRegistry = null;
        this.mView = onCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null) {
            this.mViewLifecycleOwner.getLifecycle();
            this.mViewLifecycleOwnerLiveData.mo24871b((MutableLiveData<LifecycleOwner>) this.mViewLifecycleOwner);
        } else if (this.mViewLifecycleRegistry == null) {
            this.mViewLifecycleOwner = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performActivityCreated(Bundle bundle) {
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24636n();
        }
        this.mState = 2;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            LayoutInflater$Factory2C0264k kVar2 = this.mChildFragmentManager;
            if (kVar2 != null) {
                kVar2.m24632p();
                return;
            }
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onActivityCreated()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performStart() {
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24636n();
            this.mChildFragmentManager.m24649h();
        }
        this.mState = 3;
        this.mCalled = false;
        onStart();
        if (this.mCalled) {
            LayoutInflater$Factory2C0264k kVar2 = this.mChildFragmentManager;
            if (kVar2 != null) {
                kVar2.m24630q();
            }
            this.mLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_START);
            if (this.mView != null) {
                this.mViewLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_START);
                return;
            }
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStart()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performResume() {
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24636n();
            this.mChildFragmentManager.m24649h();
        }
        this.mState = 4;
        this.mCalled = false;
        onResume();
        if (this.mCalled) {
            LayoutInflater$Factory2C0264k kVar2 = this.mChildFragmentManager;
            if (kVar2 != null) {
                kVar2.m24628r();
                this.mChildFragmentManager.m24649h();
            }
            this.mLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_RESUME);
            if (this.mView != null) {
                this.mViewLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_RESUME);
                return;
            }
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onResume()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void noteStateNotSaved() {
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24636n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24689a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performPictureInPictureModeChanged(boolean z) {
        onPictureInPictureModeChanged(z);
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24672b(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24721a(configuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performLowMemory() {
        onLowMemory();
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24623w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z = true;
        }
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        return kVar != null ? z | kVar.m24701a(menu, menuInflater) : z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z = true;
        }
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        return kVar != null ? z | kVar.m24702a(menu) : z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        return kVar != null && kVar.m24700a(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        return kVar != null && kVar.m24677b(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performOptionsMenuClosed(Menu menu) {
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                onOptionsMenuClosed(menu);
            }
            LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
            if (kVar != null) {
                kVar.m24678b(menu);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performSaveInstanceState(Bundle bundle) {
        Parcelable m;
        onSaveInstanceState(bundle);
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null && (m = kVar.m24638m()) != null) {
            bundle.putParcelable("android:support:fragments", m);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performPause() {
        if (this.mView != null) {
            this.mViewLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_PAUSE);
        }
        this.mLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_PAUSE);
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24627s();
        }
        this.mState = 3;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onPause()");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performStop() {
        if (this.mView != null) {
            this.mViewLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_STOP);
        }
        this.mLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_STOP);
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24626t();
        }
        this.mState = 2;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStop()");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performDestroyView() {
        if (this.mView != null) {
            this.mViewLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_DESTROY);
        }
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24625u();
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            LoaderManager.m24533a(this).mo24536a();
            this.mPerformedCreateView = false;
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroyView()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performDestroy() {
        this.mLifecycleRegistry.m26218a(Lifecycle.EnumC0015a.ON_DESTROY);
        LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
        if (kVar != null) {
            kVar.m24624v();
        }
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            this.mChildFragmentManager = null;
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroy()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performDetach() {
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled) {
            LayoutInflater$Factory2C0264k kVar = this.mChildFragmentManager;
            if (kVar == null) {
                return;
            }
            if (this.mRetaining) {
                kVar.m24624v();
                this.mChildFragmentManager = null;
                return;
            }
            throw new IllegalStateException("Child FragmentManager of " + this + " was not  destroyed and this fragment is not retaining instance");
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDetach()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnStartEnterTransitionListener(AbstractC0259c cVar) {
        ensureAnimationInfo();
        if (cVar != this.mAnimationInfo.f1661r) {
            if (cVar == null || this.mAnimationInfo.f1661r == null) {
                if (this.mAnimationInfo.f1660q) {
                    this.mAnimationInfo.f1661r = cVar;
                }
                if (cVar != null) {
                    cVar.mo24617b();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
    }

    private C0257a ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new C0257a();
        }
        return this.mAnimationInfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNextAnim() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return 0;
        }
        return aVar.f1647d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNextAnim(int i) {
        if (this.mAnimationInfo != null || i != 0) {
            ensureAnimationInfo().f1647d = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNextTransition() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return 0;
        }
        return aVar.f1648e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNextTransition(int i, int i2) {
        if (this.mAnimationInfo != null || i != 0 || i2 != 0) {
            ensureAnimationInfo();
            C0257a aVar = this.mAnimationInfo;
            aVar.f1648e = i;
            aVar.f1649f = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNextTransitionStyle() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return 0;
        }
        return aVar.f1649f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SharedElementCallback getEnterTransitionCallback() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1658o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SharedElementCallback getExitTransitionCallback() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1659p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View getAnimatingAway() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1644a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setAnimatingAway(View view) {
        ensureAnimationInfo().f1644a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setAnimator(Animator animator) {
        ensureAnimationInfo().f1645b = animator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Animator getAnimator() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return null;
        }
        return aVar.f1645b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getStateAfterAnimating() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return 0;
        }
        return aVar.f1646c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setStateAfterAnimating(int i) {
        ensureAnimationInfo().f1646c = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isPostponed() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return false;
        }
        return aVar.f1660q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isHideReplaced() {
        C0257a aVar = this.mAnimationInfo;
        if (aVar == null) {
            return false;
        }
        return aVar.f1662s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setHideReplaced(boolean z) {
        ensureAnimationInfo().f1662s = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Fragment.java */
    /* renamed from: android.support.v4.app.f$a */
    /* loaded from: classes.dex */
    public static class C0257a {

        /* renamed from: a */
        View f1644a;

        /* renamed from: b */
        Animator f1645b;

        /* renamed from: c */
        int f1646c;

        /* renamed from: d */
        int f1647d;

        /* renamed from: e */
        int f1648e;

        /* renamed from: f */
        int f1649f;

        /* renamed from: m */
        Boolean f1656m;

        /* renamed from: n */
        Boolean f1657n;

        /* renamed from: q */
        boolean f1660q;

        /* renamed from: r */
        AbstractC0259c f1661r;

        /* renamed from: s */
        boolean f1662s;

        /* renamed from: g */
        Object f1650g = null;

        /* renamed from: h */
        Object f1651h = Fragment.USE_DEFAULT_TRANSITION;

        /* renamed from: i */
        Object f1652i = null;

        /* renamed from: j */
        Object f1653j = Fragment.USE_DEFAULT_TRANSITION;

        /* renamed from: k */
        Object f1654k = null;

        /* renamed from: l */
        Object f1655l = Fragment.USE_DEFAULT_TRANSITION;

        /* renamed from: o */
        SharedElementCallback f1658o = null;

        /* renamed from: p */
        SharedElementCallback f1659p = null;

        C0257a() {
        }
    }
}
