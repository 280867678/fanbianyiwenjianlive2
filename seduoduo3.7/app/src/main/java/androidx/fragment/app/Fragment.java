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
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.UiThread;
import androidx.arch.core.util.Function;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.SharedElementCallback;
import androidx.core.view.LayoutInflaterCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.loader.app.LoaderManager;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ActivityResultCaller {

    /* renamed from: a */
    public static final Object f4186a = new Object();

    /* renamed from: A */
    public boolean f4187A;

    /* renamed from: B */
    public boolean f4188B;

    /* renamed from: C */
    public boolean f4189C;

    /* renamed from: D */
    public boolean f4190D;

    /* renamed from: E */
    public boolean f4191E;

    /* renamed from: G */
    public boolean f4193G;

    /* renamed from: H */
    public ViewGroup f4194H;

    /* renamed from: I */
    public View f4195I;

    /* renamed from: J */
    public boolean f4196J;

    /* renamed from: L */
    public AnimationInfo f4198L;

    /* renamed from: N */
    public boolean f4200N;

    /* renamed from: O */
    public boolean f4201O;

    /* renamed from: P */
    public float f4202P;

    /* renamed from: Q */
    public LayoutInflater f4203Q;

    /* renamed from: R */
    public boolean f4204R;

    /* renamed from: T */
    public LifecycleRegistry f4206T;
    @Nullable

    /* renamed from: U */
    public FragmentViewLifecycleOwner f4207U;

    /* renamed from: W */
    public ViewModelProvider.Factory f4209W;

    /* renamed from: X */
    public SavedStateRegistryController f4210X;
    @LayoutRes

    /* renamed from: Y */
    public int f4211Y;

    /* renamed from: c */
    public Bundle f4215c;

    /* renamed from: d */
    public SparseArray<Parcelable> f4216d;

    /* renamed from: e */
    public Bundle f4217e;
    @Nullable

    /* renamed from: f */
    public Boolean f4218f;

    /* renamed from: h */
    public Bundle f4220h;

    /* renamed from: i */
    public Fragment f4221i;

    /* renamed from: k */
    public int f4223k;

    /* renamed from: m */
    public boolean f4225m;

    /* renamed from: n */
    public boolean f4226n;

    /* renamed from: o */
    public boolean f4227o;

    /* renamed from: p */
    public boolean f4228p;

    /* renamed from: q */
    public boolean f4229q;

    /* renamed from: r */
    public boolean f4230r;

    /* renamed from: s */
    public int f4231s;

    /* renamed from: t */
    public FragmentManager f4232t;

    /* renamed from: u */
    public FragmentHostCallback<?> f4233u;

    /* renamed from: w */
    public Fragment f4235w;

    /* renamed from: x */
    public int f4236x;

    /* renamed from: y */
    public int f4237y;

    /* renamed from: z */
    public String f4238z;

    /* renamed from: b */
    public int f4214b = -1;
    @NonNull

    /* renamed from: g */
    public String f4219g = UUID.randomUUID().toString();

    /* renamed from: j */
    public String f4222j = null;

    /* renamed from: l */
    public Boolean f4224l = null;
    @NonNull

    /* renamed from: v */
    public FragmentManager f4234v = new FragmentManagerImpl();

    /* renamed from: F */
    public boolean f4192F = true;

    /* renamed from: K */
    public boolean f4197K = true;

    /* renamed from: M */
    public Runnable f4199M = new Runnable() { // from class: androidx.fragment.app.Fragment.1
        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.m38804Ha();
        }
    };

    /* renamed from: S */
    public Lifecycle.State f4205S = Lifecycle.State.RESUMED;

    /* renamed from: V */
    public MutableLiveData<LifecycleOwner> f4208V = new MutableLiveData<>();

    /* renamed from: Z */
    public final AtomicInteger f4212Z = new AtomicInteger();

    /* renamed from: aa */
    public final ArrayList<OnPreAttachedListener> f4213aa = new ArrayList<>();

    /* renamed from: androidx.fragment.app.Fragment$6 */
    /* loaded from: classes.dex */
    public class C03806 implements Function<Void, ActivityResultRegistry> {
        public final /* synthetic */ Fragment this$0;

        /* renamed from: a */
        public ActivityResultRegistry apply(Void r3) {
            Fragment fragment = this.this$0;
            FragmentHostCallback<?> fragmentHostCallback = fragment.f4233u;
            if (fragmentHostCallback instanceof ActivityResultRegistryOwner) {
                return ((ActivityResultRegistryOwner) fragmentHostCallback).getActivityResultRegistry();
            }
            return fragment.m38814Ca().getActivityResultRegistry();
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$7 */
    /* loaded from: classes.dex */
    public class C03817 implements Function<Void, ActivityResultRegistry> {

        /* renamed from: a */
        public final /* synthetic */ ActivityResultRegistry f4240a;

        /* renamed from: a */
        public ActivityResultRegistry apply(Void r1) {
            return this.f4240a;
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$8 */
    /* loaded from: classes.dex */
    public class C03828 extends OnPreAttachedListener {

        /* renamed from: a */
        public final /* synthetic */ Function f4241a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f4242b;

        /* renamed from: c */
        public final /* synthetic */ ActivityResultContract f4243c;

        /* renamed from: d */
        public final /* synthetic */ ActivityResultCallback f4244d;
        public final /* synthetic */ Fragment this$0;

        @Override // androidx.fragment.app.Fragment.OnPreAttachedListener
        /* renamed from: a */
        public void mo38676a() {
            this.f4242b.set(((ActivityResultRegistry) this.f4241a.apply(null)).m42764a(this.this$0.m38740d(), this.this$0, this.f4243c, this.f4244d));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AnimationInfo {

        /* renamed from: a */
        public View f4246a;

        /* renamed from: b */
        public Animator f4247b;

        /* renamed from: c */
        public boolean f4248c;

        /* renamed from: d */
        public int f4249d;

        /* renamed from: e */
        public int f4250e;

        /* renamed from: f */
        public int f4251f;

        /* renamed from: g */
        public int f4252g;

        /* renamed from: h */
        public int f4253h;

        /* renamed from: i */
        public ArrayList<String> f4254i;

        /* renamed from: j */
        public ArrayList<String> f4255j;

        /* renamed from: l */
        public Object f4257l;

        /* renamed from: n */
        public Object f4259n;

        /* renamed from: p */
        public Object f4261p;

        /* renamed from: q */
        public Boolean f4262q;

        /* renamed from: r */
        public Boolean f4263r;

        /* renamed from: w */
        public boolean f4268w;

        /* renamed from: x */
        public OnStartEnterTransitionListener f4269x;

        /* renamed from: y */
        public boolean f4270y;

        /* renamed from: k */
        public Object f4256k = null;

        /* renamed from: m */
        public Object f4258m = null;

        /* renamed from: o */
        public Object f4260o = null;

        /* renamed from: s */
        public SharedElementCallback f4264s = null;

        /* renamed from: t */
        public SharedElementCallback f4265t = null;

        /* renamed from: u */
        public float f4266u = 1.0f;

        /* renamed from: v */
        public View f4267v = null;

        public AnimationInfo() {
            Object obj = Fragment.f4186a;
            this.f4257l = obj;
            this.f4259n = obj;
            this.f4261p = obj;
        }
    }

    /* loaded from: classes.dex */
    public static class InstantiationException extends RuntimeException {
        public InstantiationException(@NonNull String str, @Nullable Exception exc) {
            super(str, exc);
        }
    }

    /* loaded from: classes.dex */
    private static abstract class OnPreAttachedListener {
        /* renamed from: a */
        public abstract void mo38676a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface OnStartEnterTransitionListener {
        /* renamed from: a */
        void mo38456a();

        /* renamed from: b */
        void mo38455b();
    }

    public Fragment() {
        m38792T();
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public static Fragment m38778a(@NonNull Context context, @NonNull String str) {
        return m38777a(context, str, (Bundle) null);
    }

    @NonNull
    /* renamed from: A */
    public final FragmentManager m38819A() {
        FragmentManager fragmentManager = this.f4232t;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    /* renamed from: Aa */
    public void m38818Aa() {
        this.f4234v.m38499q();
        if (this.f4195I != null) {
            this.f4207U.m38319a(Lifecycle.Event.ON_STOP);
        }
        this.f4206T.m38245a(Lifecycle.Event.ON_STOP);
        this.f4214b = 4;
        this.f4193G = false;
        mo19477qa();
        if (!this.f4193G) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStop()");
        }
    }

    /* renamed from: B */
    public boolean m38817B() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return false;
        }
        return animationInfo.f4248c;
    }

    /* renamed from: Ba */
    public void m38816Ba() {
        mo9235a(this.f4195I, this.f4215c);
        this.f4234v.m38497r();
    }

    /* renamed from: C */
    public int m38815C() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f4251f;
    }

    @NonNull
    /* renamed from: Ca */
    public final FragmentActivity m38814Ca() {
        FragmentActivity e = m38733e();
        if (e != null) {
            return e;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    /* renamed from: D */
    public int m38813D() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f4252g;
    }

    @NonNull
    /* renamed from: Da */
    public final Bundle m38812Da() {
        Bundle j = m38714j();
        if (j != null) {
            return j;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    /* renamed from: E */
    public float m38811E() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return 1.0f;
        }
        return animationInfo.f4266u;
    }

    @NonNull
    /* renamed from: Ea */
    public final Context m38810Ea() {
        Context l = m38707l();
        if (l != null) {
            return l;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Nullable
    /* renamed from: F */
    public Object m38809F() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        Object obj = animationInfo.f4259n;
        return obj == f4186a ? m38699q() : obj;
    }

    @NonNull
    /* renamed from: Fa */
    public final View m38808Fa() {
        View R = m38794R();
        if (R != null) {
            return R;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    @NonNull
    /* renamed from: G */
    public final Resources m38807G() {
        return m38810Ea().getResources();
    }

    /* renamed from: Ga */
    public final void m38806Ga() {
        if (FragmentManager.m38535c(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f4195I != null) {
            m38706l(this.f4215c);
        }
        this.f4215c = null;
    }

    @Deprecated
    /* renamed from: H */
    public final boolean m38805H() {
        return this.f4189C;
    }

    /* renamed from: Ha */
    public void m38804Ha() {
        if (this.f4198L != null && m38747c().f4268w) {
            if (this.f4233u == null) {
                m38747c().f4268w = false;
            } else if (Looper.myLooper() != this.f4233u.m38627d().getLooper()) {
                this.f4233u.m38627d().postAtFrontOfQueue(new Runnable() { // from class: androidx.fragment.app.Fragment.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Fragment.this.m38762a(false);
                    }
                });
            } else {
                m38762a(true);
            }
        }
    }

    @Nullable
    /* renamed from: I */
    public Object m38803I() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        Object obj = animationInfo.f4257l;
        return obj == f4186a ? m38702n() : obj;
    }

    @Nullable
    /* renamed from: J */
    public Object m38802J() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f4260o;
    }

    @Nullable
    /* renamed from: K */
    public Object m38801K() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        Object obj = animationInfo.f4261p;
        return obj == f4186a ? m38802J() : obj;
    }

    @NonNull
    /* renamed from: L */
    public ArrayList<String> m38800L() {
        ArrayList<String> arrayList;
        AnimationInfo animationInfo = this.f4198L;
        return (animationInfo == null || (arrayList = animationInfo.f4254i) == null) ? new ArrayList<>() : arrayList;
    }

    @NonNull
    /* renamed from: M */
    public ArrayList<String> m38799M() {
        ArrayList<String> arrayList;
        AnimationInfo animationInfo = this.f4198L;
        return (animationInfo == null || (arrayList = animationInfo.f4255j) == null) ? new ArrayList<>() : arrayList;
    }

    @Nullable
    /* renamed from: N */
    public final String m38798N() {
        return this.f4238z;
    }

    @Nullable
    @Deprecated
    /* renamed from: O */
    public final Fragment m38797O() {
        String str;
        Fragment fragment = this.f4221i;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.f4232t;
        if (fragmentManager == null || (str = this.f4222j) == null) {
            return null;
        }
        return fragmentManager.m38540b(str);
    }

    @Deprecated
    /* renamed from: P */
    public final int m38796P() {
        return this.f4223k;
    }

    @Deprecated
    /* renamed from: Q */
    public boolean m38795Q() {
        return this.f4197K;
    }

    @Nullable
    /* renamed from: R */
    public View m38794R() {
        return this.f4195I;
    }

    @NonNull
    /* renamed from: S */
    public LiveData<LifecycleOwner> m38793S() {
        return this.f4208V;
    }

    /* renamed from: T */
    public final void m38792T() {
        this.f4206T = new LifecycleRegistry(this);
        this.f4210X = SavedStateRegistryController.m36795a(this);
        this.f4209W = null;
    }

    /* renamed from: U */
    public void m38791U() {
        m38792T();
        this.f4219g = UUID.randomUUID().toString();
        this.f4225m = false;
        this.f4226n = false;
        this.f4227o = false;
        this.f4228p = false;
        this.f4229q = false;
        this.f4231s = 0;
        this.f4232t = null;
        this.f4234v = new FragmentManagerImpl();
        this.f4233u = null;
        this.f4236x = 0;
        this.f4237y = 0;
        this.f4238z = null;
        this.f4187A = false;
        this.f4188B = false;
    }

    /* renamed from: V */
    public final boolean m38790V() {
        return this.f4233u != null && this.f4225m;
    }

    /* renamed from: W */
    public final boolean m38789W() {
        return this.f4188B;
    }

    /* renamed from: X */
    public final boolean m38788X() {
        return this.f4187A;
    }

    /* renamed from: Y */
    public boolean m38787Y() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return false;
        }
        return animationInfo.f4270y;
    }

    /* renamed from: Z */
    public final boolean m38786Z() {
        return this.f4231s > 0;
    }

    @Nullable
    @MainThread
    /* renamed from: a */
    public Animation m38783a(int i, boolean z, int i2) {
        return null;
    }

    @Deprecated
    /* renamed from: a */
    public void m38782a(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    @MainThread
    /* renamed from: a */
    public void m38770a(@NonNull Menu menu) {
    }

    @MainThread
    /* renamed from: a */
    public void m38769a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
    }

    @MainThread
    /* renamed from: a */
    public void mo9235a(@NonNull View view, @Nullable Bundle bundle) {
    }

    @MainThread
    @Deprecated
    /* renamed from: a */
    public void m38764a(@NonNull Fragment fragment) {
    }

    @MainThread
    /* renamed from: a */
    public boolean m38768a(@NonNull MenuItem menuItem) {
        return false;
    }

    /* renamed from: aa */
    public final boolean m38761aa() {
        return this.f4228p;
    }

    @Nullable
    @MainThread
    /* renamed from: b */
    public Animator m38758b(int i, boolean z, int i2) {
        return null;
    }

    @NonNull
    /* renamed from: b */
    public final String m38759b(@StringRes int i) {
        return m38807G().getString(i);
    }

    @MainThread
    /* renamed from: b */
    public void m38754b(@NonNull Menu menu) {
    }

    @MainThread
    /* renamed from: b */
    public void m38749b(boolean z) {
    }

    @MainThread
    /* renamed from: b */
    public boolean m38752b(@NonNull MenuItem menuItem) {
        return false;
    }

    /* renamed from: ba */
    public final boolean m38748ba() {
        FragmentManager fragmentManager;
        return this.f4192F && ((fragmentManager = this.f4232t) == null || fragmentManager.m38498q(this.f4235w));
    }

    @CallSuper
    @MainThread
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        this.f4193G = true;
        m38710k(bundle);
        if (!this.f4234v.m38528d(1)) {
            this.f4234v.m38515i();
        }
    }

    /* renamed from: c */
    public void m38742c(boolean z) {
    }

    /* renamed from: ca */
    public boolean m38741ca() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return false;
        }
        return animationInfo.f4268w;
    }

    @NonNull
    /* renamed from: d */
    public LayoutInflater mo38739d(@Nullable Bundle bundle) {
        return m38771a(bundle);
    }

    /* renamed from: d */
    public void m38735d(boolean z) {
    }

    /* renamed from: da */
    public final boolean m38734da() {
        return this.f4226n;
    }

    @Nullable
    /* renamed from: e */
    public final FragmentActivity m38733e() {
        FragmentHostCallback<?> fragmentHostCallback = this.f4233u;
        if (fragmentHostCallback == null) {
            return null;
        }
        return (FragmentActivity) fragmentHostCallback.m38629b();
    }

    @MainThread
    /* renamed from: e */
    public void mo14763e(@NonNull Bundle bundle) {
    }

    @MainThread
    /* renamed from: e */
    public void m38732e(boolean z) {
    }

    /* renamed from: ea */
    public final boolean m38731ea() {
        Fragment z = m38682z();
        return z != null && (z.m38734da() || z.m38731ea());
    }

    public final boolean equals(@Nullable Object obj) {
        return super.equals(obj);
    }

    @CallSuper
    @MainThread
    /* renamed from: f */
    public void mo38729f(@Nullable Bundle bundle) {
        this.f4193G = true;
    }

    /* renamed from: fa */
    public final boolean m38727fa() {
        return this.f4214b >= 7;
    }

    /* renamed from: g */
    public boolean m38726g() {
        Boolean bool;
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null || (bool = animationInfo.f4262q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: ga */
    public final boolean m38723ga() {
        FragmentManager fragmentManager = this.f4232t;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.m38598J();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f4206T;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    @NonNull
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.f4210X.m36797a();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    @NonNull
    public ViewModelStore getViewModelStore() {
        if (this.f4232t == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        } else if (m38686x() != Lifecycle.State.INITIALIZED.ordinal()) {
            return this.f4232t.m38506m(this);
        } else {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
    }

    /* renamed from: h */
    public void m38720h(boolean z) {
        if (this.f4191E != z) {
            this.f4191E = z;
            if (m38790V() && !m38788X()) {
                this.f4233u.mo38624g();
            }
        }
    }

    /* renamed from: ha */
    public final boolean m38719ha() {
        View view;
        return m38790V() && !m38788X() && (view = this.f4195I) != null && view.getWindowToken() != null && this.f4195I.getVisibility() == 0;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @NonNull
    /* renamed from: i */
    public LayoutInflater m38717i(@Nullable Bundle bundle) {
        this.f4203Q = mo38739d(bundle);
        return this.f4203Q;
    }

    /* renamed from: ia */
    public void m38715ia() {
        this.f4234v.m38597K();
    }

    @Nullable
    /* renamed from: j */
    public final Bundle m38714j() {
        return this.f4220h;
    }

    @CallSuper
    @MainThread
    /* renamed from: ja */
    public void mo10742ja() {
        this.f4193G = true;
    }

    @NonNull
    /* renamed from: k */
    public final FragmentManager m38711k() {
        if (this.f4233u != null) {
            return this.f4234v;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    @MainThread
    /* renamed from: ka */
    public void m38708ka() {
    }

    /* renamed from: l */
    public final void m38706l(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f4216d;
        if (sparseArray != null) {
            this.f4195I.restoreHierarchyState(sparseArray);
            this.f4216d = null;
        }
        if (this.f4195I != null) {
            this.f4207U.m38320a(this.f4217e);
            this.f4217e = null;
        }
        this.f4193G = false;
        mo38729f(bundle);
        if (!this.f4193G) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onViewStateRestored()");
        } else if (this.f4195I != null) {
            this.f4207U.m38319a(Lifecycle.Event.ON_CREATE);
        }
    }

    @CallSuper
    @MainThread
    /* renamed from: la */
    public void mo9833la() {
        this.f4193G = true;
    }

    /* renamed from: m */
    public void m38703m(@Nullable Bundle bundle) {
        if (this.f4232t == null || !m38723ga()) {
            this.f4220h = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    @CallSuper
    @MainThread
    /* renamed from: ma */
    public void mo9091ma() {
        this.f4193G = true;
    }

    @Nullable
    /* renamed from: n */
    public Object m38702n() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f4256k;
    }

    @CallSuper
    @MainThread
    /* renamed from: na */
    public void mo361na() {
        this.f4193G = true;
    }

    /* renamed from: o */
    public SharedElementCallback m38701o() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f4264s;
    }

    @CallSuper
    @MainThread
    /* renamed from: oa */
    public void mo360oa() {
        this.f4193G = true;
    }

    @Override // android.content.ComponentCallbacks
    @CallSuper
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        this.f4193G = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    @MainThread
    public void onCreateContextMenu(@NonNull ContextMenu contextMenu, @NonNull View view, @Nullable ContextMenu.ContextMenuInfo contextMenuInfo) {
        m38814Ca().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    @CallSuper
    @MainThread
    public void onLowMemory() {
        this.f4193G = true;
    }

    /* renamed from: p */
    public int m38700p() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f4250e;
    }

    @CallSuper
    @MainThread
    /* renamed from: pa */
    public void mo20962pa() {
        this.f4193G = true;
    }

    @Nullable
    /* renamed from: q */
    public Object m38699q() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f4258m;
    }

    @CallSuper
    @MainThread
    /* renamed from: qa */
    public void mo19477qa() {
        this.f4193G = true;
    }

    /* renamed from: r */
    public SharedElementCallback m38698r() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f4265t;
    }

    /* renamed from: ra */
    public void m38697ra() {
        Iterator<OnPreAttachedListener> it = this.f4213aa.iterator();
        while (it.hasNext()) {
            it.next().mo38676a();
        }
        this.f4213aa.clear();
        this.f4234v.m38566a(this.f4233u, mo38760b(), this);
        this.f4214b = 0;
        this.f4193G = false;
        mo9105a(this.f4233u.m38628c());
        if (this.f4193G) {
            this.f4232t.m38514i(this);
            this.f4234v.m38517h();
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onAttach()");
    }

    /* renamed from: s */
    public View m38696s() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f4267v;
    }

    /* renamed from: sa */
    public void m38695sa() {
        this.f4234v.m38513j();
        this.f4206T.m38245a(Lifecycle.Event.ON_DESTROY);
        this.f4214b = 0;
        this.f4193G = false;
        this.f4204R = false;
        mo10742ja();
        if (!this.f4193G) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroy()");
        }
    }

    @Nullable
    @Deprecated
    /* renamed from: t */
    public final FragmentManager m38694t() {
        return this.f4232t;
    }

    /* renamed from: ta */
    public void m38693ta() {
        this.f4234v.m38511k();
        if (this.f4195I != null && this.f4207U.getLifecycle().mo38246a().m38247a(Lifecycle.State.CREATED)) {
            this.f4207U.m38319a(Lifecycle.Event.ON_DESTROY);
        }
        this.f4214b = 1;
        this.f4193G = false;
        mo9833la();
        if (this.f4193G) {
            LoaderManager.m38170a(this).mo38167a();
            this.f4230r = false;
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDestroyView()");
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f4219g);
        if (this.f4236x != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f4236x));
        }
        if (this.f4238z != null) {
            sb.append(" tag=");
            sb.append(this.f4238z);
        }
        sb.append(")");
        return sb.toString();
    }

    @Nullable
    /* renamed from: u */
    public final Object m38692u() {
        FragmentHostCallback<?> fragmentHostCallback = this.f4233u;
        if (fragmentHostCallback == null) {
            return null;
        }
        return fragmentHostCallback.mo38626e();
    }

    /* renamed from: ua */
    public void m38691ua() {
        this.f4214b = -1;
        this.f4193G = false;
        mo9091ma();
        this.f4203Q = null;
        if (!this.f4193G) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onDetach()");
        } else if (!this.f4234v.m38599I()) {
            this.f4234v.m38513j();
            this.f4234v = new FragmentManagerImpl();
        }
    }

    /* renamed from: v */
    public final int m38690v() {
        return this.f4236x;
    }

    /* renamed from: va */
    public void m38689va() {
        onLowMemory();
        this.f4234v.m38509l();
    }

    @NonNull
    /* renamed from: w */
    public final LayoutInflater m38688w() {
        LayoutInflater layoutInflater = this.f4203Q;
        return layoutInflater == null ? m38717i((Bundle) null) : layoutInflater;
    }

    /* renamed from: wa */
    public void m38687wa() {
        this.f4234v.m38507m();
        if (this.f4195I != null) {
            this.f4207U.m38319a(Lifecycle.Event.ON_PAUSE);
        }
        this.f4206T.m38245a(Lifecycle.Event.ON_PAUSE);
        this.f4214b = 6;
        this.f4193G = false;
        mo361na();
        if (!this.f4193G) {
            throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onPause()");
        }
    }

    /* renamed from: x */
    public final int m38686x() {
        Lifecycle.State state = this.f4205S;
        if (state == Lifecycle.State.INITIALIZED || this.f4235w == null) {
            return this.f4205S.ordinal();
        }
        return Math.min(state.ordinal(), this.f4235w.m38686x());
    }

    /* renamed from: xa */
    public void m38685xa() {
        boolean r = this.f4232t.m38496r(this);
        Boolean bool = this.f4224l;
        if (bool == null || bool.booleanValue() != r) {
            this.f4224l = Boolean.valueOf(r);
            m38732e(r);
            this.f4234v.m38505n();
        }
    }

    /* renamed from: y */
    public int m38684y() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f4253h;
    }

    /* renamed from: ya */
    public void m38683ya() {
        this.f4234v.m38597K();
        this.f4234v.m38525d(true);
        this.f4214b = 7;
        this.f4193G = false;
        mo360oa();
        if (this.f4193G) {
            this.f4206T.m38245a(Lifecycle.Event.ON_RESUME);
            if (this.f4195I != null) {
                this.f4207U.m38319a(Lifecycle.Event.ON_RESUME);
            }
            this.f4234v.m38503o();
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onResume()");
    }

    @Nullable
    /* renamed from: z */
    public final Fragment m38682z() {
        return this.f4235w;
    }

    /* renamed from: za */
    public void m38681za() {
        this.f4234v.m38597K();
        this.f4234v.m38525d(true);
        this.f4214b = 5;
        this.f4193G = false;
        mo20962pa();
        if (this.f4193G) {
            this.f4206T.m38245a(Lifecycle.Event.ON_START);
            if (this.f4195I != null) {
                this.f4207U.m38319a(Lifecycle.Event.ON_START);
            }
            this.f4234v.m38501p();
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onStart()");
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.fragment.app.Fragment.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        };

        /* renamed from: a */
        public final Bundle f4271a;

        public SavedState(Bundle bundle) {
            this.f4271a = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeBundle(this.f4271a);
        }

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            Bundle bundle;
            this.f4271a = parcel.readBundle();
            if (classLoader != null && (bundle = this.f4271a) != null) {
                bundle.setClassLoader(classLoader);
            }
        }
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public static Fragment m38777a(@NonNull Context context, @NonNull String str, @Nullable Bundle bundle) {
        try {
            Fragment newInstance = FragmentFactory.m38636d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(newInstance.getClass().getClassLoader());
                newInstance.m38703m(bundle);
            }
            return newInstance;
        } catch (IllegalAccessException e) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw new InstantiationException("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e4);
        }
    }

    /* renamed from: b */
    public void m38757b(@SuppressLint({"UnknownNullness"}) Intent intent) {
        m38774a(intent, (Bundle) null);
    }

    /* renamed from: d */
    public void m38736d(@NonNull View view) {
        view.setOnCreateContextMenuListener(null);
    }

    /* renamed from: f */
    public boolean m38730f() {
        Boolean bool;
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null || (bool = animationInfo.f4263r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: j */
    public void m38712j(boolean z) {
        if (this.f4192F != z) {
            this.f4192F = z;
            if (this.f4191E && m38790V() && !m38788X()) {
                this.f4233u.mo38624g();
            }
        }
    }

    /* renamed from: androidx.fragment.app.Fragment$9 */
    /* loaded from: classes.dex */
    public class C03839 extends ActivityResultLauncher<I> {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f4245a;

        @Override // androidx.activity.result.ActivityResultLauncher
        /* renamed from: a */
        public void mo38677a(I i, @Nullable ActivityOptionsCompat activityOptionsCompat) {
            ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) this.f4245a.get();
            if (activityResultLauncher != null) {
                activityResultLauncher.mo38677a(i, activityOptionsCompat);
                return;
            }
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }

        @Override // androidx.activity.result.ActivityResultLauncher
        /* renamed from: a */
        public void mo38678a() {
            ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) this.f4245a.getAndSet(null);
            if (activityResultLauncher != null) {
                activityResultLauncher.mo38678a();
            }
        }
    }

    @CallSuper
    @MainThread
    @Deprecated
    /* renamed from: b */
    public void m38756b(@Nullable Bundle bundle) {
        this.f4193G = true;
    }

    /* renamed from: d */
    public boolean m38738d(@NonNull Menu menu) {
        boolean z = false;
        if (this.f4187A) {
            return false;
        }
        if (this.f4191E && this.f4192F) {
            z = true;
            m38754b(menu);
        }
        return z | this.f4234v.m38547b(menu);
    }

    /* renamed from: g */
    public void m38725g(Bundle bundle) {
        this.f4234v.m38597K();
        this.f4214b = 3;
        this.f4193G = false;
        m38756b(bundle);
        if (this.f4193G) {
            m38806Ga();
            this.f4234v.m38519g();
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onActivityCreated()");
    }

    /* renamed from: i */
    public Animator m38718i() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f4247b;
    }

    @Nullable
    /* renamed from: b */
    public Fragment m38750b(@NonNull String str) {
        return str.equals(this.f4219g) ? this : this.f4234v.m38526d(str);
    }

    /* renamed from: f */
    public void m38728f(boolean z) {
        m38742c(z);
        this.f4234v.m38550a(z);
    }

    /* renamed from: k */
    public void m38710k(@Nullable Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.f4234v.m38582a(parcelable);
            this.f4234v.m38515i();
        }
    }

    @Deprecated
    /* renamed from: m */
    public void mo14969m(boolean z) {
        if (!this.f4197K && z && this.f4214b < 5 && this.f4232t != null && m38790V() && this.f4204R) {
            FragmentManager fragmentManager = this.f4232t;
            fragmentManager.m38560a(fragmentManager.m38520f(this));
        }
        this.f4197K = z;
        this.f4196J = this.f4214b < 5 && !z;
        if (this.f4215c != null) {
            this.f4218f = Boolean.valueOf(z);
        }
    }

    /* renamed from: c */
    public boolean m38744c(@NonNull MenuItem menuItem) {
        if (this.f4187A) {
            return false;
        }
        if (m38768a(menuItem)) {
            return true;
        }
        return this.f4234v.m38579a(menuItem);
    }

    /* renamed from: h */
    public void m38721h(Bundle bundle) {
        this.f4234v.m38597K();
        this.f4214b = 1;
        this.f4193G = false;
        if (Build.VERSION.SDK_INT >= 19) {
            this.f4206T.mo38242a(new LifecycleEventObserver() { // from class: androidx.fragment.app.Fragment.5
                @Override // androidx.lifecycle.LifecycleEventObserver
                /* renamed from: a */
                public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                    View view;
                    if (event == Lifecycle.Event.ON_STOP && (view = Fragment.this.f4195I) != null) {
                        view.cancelPendingInputEvents();
                    }
                }
            });
        }
        this.f4210X.m36796a(bundle);
        mo362c(bundle);
        this.f4204R = true;
        if (this.f4193G) {
            this.f4206T.m38245a(Lifecycle.Event.ON_CREATE);
            return;
        }
        throw new SuperNotCalledException("Fragment " + this + " did not call through to super.onCreate()");
    }

    /* renamed from: i */
    public void m38716i(boolean z) {
        m38747c().f4270y = z;
    }

    @NonNull
    /* renamed from: b */
    public FragmentContainer mo38760b() {
        return new FragmentContainer() { // from class: androidx.fragment.app.Fragment.4
            @Override // androidx.fragment.app.FragmentContainer
            @Nullable
            /* renamed from: a */
            public View mo38634a(int i) {
                View view = Fragment.this.f4195I;
                if (view != null) {
                    return view.findViewById(i);
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
            }

            @Override // androidx.fragment.app.FragmentContainer
            /* renamed from: a */
            public boolean mo38635a() {
                return Fragment.this.f4195I != null;
            }
        };
    }

    /* renamed from: j */
    public void m38713j(Bundle bundle) {
        mo14763e(bundle);
        this.f4210X.m36794b(bundle);
        Parcelable O = this.f4234v.m38593O();
        if (O != null) {
            bundle.putParcelable("android:support:fragments", O);
        }
    }

    /* renamed from: b */
    public void mo38755b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f4234v.m38597K();
        this.f4230r = true;
        this.f4207U = new FragmentViewLifecycleOwner(this, getViewModelStore());
        this.f4195I = mo9145a(layoutInflater, viewGroup, bundle);
        if (this.f4195I != null) {
            this.f4207U.m38321a();
            ViewTreeLifecycleOwner.m38172a(this.f4195I, this.f4207U);
            ViewTreeViewModelStoreOwner.m38171a(this.f4195I, this.f4207U);
            ViewTreeSavedStateRegistryOwner.m36793a(this.f4195I, this.f4207U);
            this.f4208V.mo38162b((MutableLiveData<LifecycleOwner>) this.f4207U);
        } else if (!this.f4207U.m38317b()) {
            this.f4207U = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    /* renamed from: d */
    public boolean m38737d(@NonNull MenuItem menuItem) {
        if (this.f4187A) {
            return false;
        }
        if (!this.f4191E || !this.f4192F || !m38752b(menuItem)) {
            return this.f4234v.m38546b(menuItem);
        }
        return true;
    }

    /* renamed from: k */
    public void m38709k(boolean z) {
        if (this.f4198L != null) {
            m38747c().f4248c = z;
        }
    }

    /* renamed from: c */
    public void m38745c(@NonNull Menu menu) {
        if (!this.f4187A) {
            if (this.f4191E && this.f4192F) {
                m38770a(menu);
            }
            this.f4234v.m38581a(menu);
        }
    }

    /* renamed from: a */
    public void m38765a(@Nullable SavedState savedState) {
        Bundle bundle;
        if (this.f4232t == null) {
            if (savedState == null || (bundle = savedState.f4271a) == null) {
                bundle = null;
            }
            this.f4215c = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added");
    }

    @NonNull
    /* renamed from: d */
    public String m38740d() {
        return "fragment_" + this.f4219g + "_rq#" + this.f4212Z.getAndIncrement();
    }

    /* renamed from: g */
    public void m38724g(boolean z) {
        m38735d(z);
        this.f4234v.m38537b(z);
    }

    /* renamed from: c */
    public final AnimationInfo m38747c() {
        if (this.f4198L == null) {
            this.f4198L = new AnimationInfo();
        }
        return this.f4198L;
    }

    @Nullable
    /* renamed from: l */
    public Context m38707l() {
        FragmentHostCallback<?> fragmentHostCallback = this.f4233u;
        if (fragmentHostCallback == null) {
            return null;
        }
        return fragmentHostCallback.m38628c();
    }

    /* renamed from: m */
    public int m38704m() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return 0;
        }
        return animationInfo.f4249d;
    }

    @Deprecated
    /* renamed from: l */
    public void m38705l(boolean z) {
        this.f4189C = z;
        FragmentManager fragmentManager = this.f4232t;
        if (fragmentManager == null) {
            this.f4190D = true;
        } else if (z) {
            fragmentManager.m38544b(this);
        } else {
            fragmentManager.m38488v(this);
        }
    }

    /* renamed from: a */
    public void m38774a(@SuppressLint({"UnknownNullness"}) Intent intent, @Nullable Bundle bundle) {
        FragmentHostCallback<?> fragmentHostCallback = this.f4233u;
        if (fragmentHostCallback != null) {
            fragmentHostCallback.m38632a(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* renamed from: c */
    public void m38746c(int i) {
        if (this.f4198L != null || i != 0) {
            m38747c();
            this.f4198L.f4253h = i;
        }
    }

    /* renamed from: h */
    public View m38722h() {
        AnimationInfo animationInfo = this.f4198L;
        if (animationInfo == null) {
            return null;
        }
        return animationInfo.f4246a;
    }

    @Deprecated
    /* renamed from: a */
    public void m38776a(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        m38775a(intent, i, (Bundle) null);
    }

    /* renamed from: c */
    public void m38743c(View view) {
        m38747c().f4267v = view;
    }

    @Deprecated
    /* renamed from: a */
    public void m38775a(@SuppressLint({"UnknownNullness"}) Intent intent, int i, @Nullable Bundle bundle) {
        if (this.f4233u != null) {
            m38819A().m38572a(this, intent, i, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* renamed from: b */
    public boolean m38753b(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        boolean z = false;
        if (this.f4187A) {
            return false;
        }
        if (this.f4191E && this.f4192F) {
            z = true;
            m38769a(menu, menuInflater);
        }
        return z | this.f4234v.m38580a(menu, menuInflater);
    }

    @Deprecated
    /* renamed from: a */
    public void m38773a(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @Nullable Intent intent, int i2, int i3, int i4, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (this.f4233u != null) {
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle);
            }
            m38819A().m38571a(this, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* renamed from: b */
    public void m38751b(View view) {
        m38747c().f4246a = view;
    }

    @Deprecated
    /* renamed from: a */
    public void mo24938a(int i, int i2, @Nullable Intent intent) {
        if (FragmentManager.m38535c(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    @NonNull
    @Deprecated
    /* renamed from: a */
    public LayoutInflater m38771a(@Nullable Bundle bundle) {
        FragmentHostCallback<?> fragmentHostCallback = this.f4233u;
        if (fragmentHostCallback != null) {
            LayoutInflater f = fragmentHostCallback.mo38625f();
            LayoutInflaterCompat.m39725b(f, this.f4234v.m38605C());
            return f;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @CallSuper
    @UiThread
    /* renamed from: a */
    public void m38779a(@NonNull Context context, @NonNull AttributeSet attributeSet, @Nullable Bundle bundle) {
        this.f4193G = true;
        FragmentHostCallback<?> fragmentHostCallback = this.f4233u;
        Activity b = fragmentHostCallback == null ? null : fragmentHostCallback.m38629b();
        if (b != null) {
            this.f4193G = false;
            m38780a(b, attributeSet, bundle);
        }
    }

    @CallSuper
    @UiThread
    @Deprecated
    /* renamed from: a */
    public void m38780a(@NonNull Activity activity, @NonNull AttributeSet attributeSet, @Nullable Bundle bundle) {
        this.f4193G = true;
    }

    @CallSuper
    @MainThread
    /* renamed from: a */
    public void mo9105a(@NonNull Context context) {
        this.f4193G = true;
        FragmentHostCallback<?> fragmentHostCallback = this.f4233u;
        Activity b = fragmentHostCallback == null ? null : fragmentHostCallback.m38629b();
        if (b != null) {
            this.f4193G = false;
            mo14958a(b);
        }
    }

    @CallSuper
    @MainThread
    @Deprecated
    /* renamed from: a */
    public void mo14958a(@NonNull Activity activity) {
        this.f4193G = true;
    }

    @Nullable
    @MainThread
    /* renamed from: a */
    public View mo9145a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        int i = this.f4211Y;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    /* renamed from: a */
    public void m38767a(@NonNull View view) {
        view.setOnCreateContextMenuListener(this);
    }

    /* renamed from: a */
    public void m38762a(boolean z) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        AnimationInfo animationInfo = this.f4198L;
        OnStartEnterTransitionListener onStartEnterTransitionListener = null;
        if (animationInfo != null) {
            animationInfo.f4268w = false;
            OnStartEnterTransitionListener onStartEnterTransitionListener2 = animationInfo.f4269x;
            animationInfo.f4269x = null;
            onStartEnterTransitionListener = onStartEnterTransitionListener2;
        }
        if (onStartEnterTransitionListener != null) {
            onStartEnterTransitionListener.mo38455b();
        } else if (FragmentManager.f4312b && this.f4195I != null && (viewGroup = this.f4194H) != null && (fragmentManager = this.f4232t) != null) {
            final SpecialEffectsController a = SpecialEffectsController.m38309a(viewGroup, fragmentManager);
            a.m38294e();
            if (z) {
                this.f4233u.m38627d().post(new Runnable() { // from class: androidx.fragment.app.Fragment.3
                    @Override // java.lang.Runnable
                    public void run() {
                        a.m38310a();
                    }
                });
            } else {
                a.m38310a();
            }
        }
    }

    /* renamed from: a */
    public void mo24936a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f4236x));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f4237y));
        printWriter.print(" mTag=");
        printWriter.println(this.f4238z);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f4214b);
        printWriter.print(" mWho=");
        printWriter.print(this.f4219g);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f4231s);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f4225m);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f4226n);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f4227o);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f4228p);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f4187A);
        printWriter.print(" mDetached=");
        printWriter.print(this.f4188B);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f4192F);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f4191E);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f4189C);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f4197K);
        if (this.f4232t != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f4232t);
        }
        if (this.f4233u != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f4233u);
        }
        if (this.f4235w != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f4235w);
        }
        if (this.f4220h != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f4220h);
        }
        if (this.f4215c != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f4215c);
        }
        if (this.f4216d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f4216d);
        }
        if (this.f4217e != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f4217e);
        }
        Fragment O = m38797O();
        if (O != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(O);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f4223k);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(m38817B());
        if (m38704m() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m38704m());
        }
        if (m38700p() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(m38700p());
        }
        if (m38815C() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(m38815C());
        }
        if (m38813D() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(m38813D());
        }
        if (this.f4194H != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f4194H);
        }
        if (this.f4195I != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f4195I);
        }
        if (m38722h() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m38722h());
        }
        if (m38707l() != null) {
            LoaderManager.m38170a(this).mo38166a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f4234v + ":");
        FragmentManager fragmentManager = this.f4234v;
        fragmentManager.m38556a(str + "  ", fileDescriptor, printWriter, strArr);
    }

    /* renamed from: a */
    public void m38772a(@NonNull Configuration configuration) {
        onConfigurationChanged(configuration);
        this.f4234v.m38585a(configuration);
    }

    /* renamed from: a */
    public void m38766a(OnStartEnterTransitionListener onStartEnterTransitionListener) {
        m38747c();
        OnStartEnterTransitionListener onStartEnterTransitionListener2 = this.f4198L.f4269x;
        if (onStartEnterTransitionListener != onStartEnterTransitionListener2) {
            if (onStartEnterTransitionListener == null || onStartEnterTransitionListener2 == null) {
                AnimationInfo animationInfo = this.f4198L;
                if (animationInfo.f4268w) {
                    animationInfo.f4269x = onStartEnterTransitionListener;
                }
                if (onStartEnterTransitionListener != null) {
                    onStartEnterTransitionListener.mo38456a();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
    }

    /* renamed from: a */
    public void m38784a(int i, int i2, int i3, int i4) {
        if (this.f4198L != null || i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
            m38747c().f4249d = i;
            m38747c().f4250e = i2;
            m38747c().f4251f = i3;
            m38747c().f4252g = i4;
        }
    }

    /* renamed from: a */
    public void m38763a(@Nullable ArrayList<String> arrayList, @Nullable ArrayList<String> arrayList2) {
        m38747c();
        AnimationInfo animationInfo = this.f4198L;
        animationInfo.f4254i = arrayList;
        animationInfo.f4255j = arrayList2;
    }

    /* renamed from: a */
    public void m38781a(Animator animator) {
        m38747c().f4247b = animator;
    }

    /* renamed from: a */
    public void m38785a(float f) {
        m38747c().f4266u = f;
    }
}
