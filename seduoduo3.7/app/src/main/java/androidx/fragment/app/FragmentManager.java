package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArraySet;
import androidx.core.p007os.CancellationSignal;
import androidx.fragment.C0351R;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentTransition;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class FragmentManager implements FragmentResultOwner {

    /* renamed from: a */
    public static boolean f4311a = false;

    /* renamed from: b */
    public static boolean f4312b = true;

    /* renamed from: B */
    public ActivityResultLauncher<Intent> f4314B;

    /* renamed from: C */
    public ActivityResultLauncher<IntentSenderRequest> f4315C;

    /* renamed from: D */
    public ActivityResultLauncher<String[]> f4316D;

    /* renamed from: F */
    public boolean f4318F;

    /* renamed from: G */
    public boolean f4319G;

    /* renamed from: H */
    public boolean f4320H;

    /* renamed from: I */
    public boolean f4321I;

    /* renamed from: J */
    public boolean f4322J;

    /* renamed from: K */
    public ArrayList<BackStackRecord> f4323K;

    /* renamed from: L */
    public ArrayList<Boolean> f4324L;

    /* renamed from: M */
    public ArrayList<Fragment> f4325M;

    /* renamed from: N */
    public ArrayList<StartEnterTransitionListener> f4326N;

    /* renamed from: O */
    public FragmentManagerViewModel f4327O;

    /* renamed from: d */
    public boolean f4330d;

    /* renamed from: f */
    public ArrayList<BackStackRecord> f4332f;

    /* renamed from: g */
    public ArrayList<Fragment> f4333g;

    /* renamed from: i */
    public OnBackPressedDispatcher f4335i;

    /* renamed from: n */
    public ArrayList<OnBackStackChangedListener> f4340n;

    /* renamed from: t */
    public FragmentHostCallback<?> f4346t;

    /* renamed from: u */
    public FragmentContainer f4347u;

    /* renamed from: v */
    public Fragment f4348v;
    @Nullable

    /* renamed from: w */
    public Fragment f4349w;

    /* renamed from: c */
    public final ArrayList<OpGenerator> f4329c = new ArrayList<>();

    /* renamed from: e */
    public final FragmentStore f4331e = new FragmentStore();

    /* renamed from: h */
    public final FragmentLayoutInflaterFactory f4334h = new FragmentLayoutInflaterFactory(this);

    /* renamed from: j */
    public final OnBackPressedCallback f4336j = new OnBackPressedCallback(false) { // from class: androidx.fragment.app.FragmentManager.1
        @Override // androidx.activity.OnBackPressedCallback
        /* renamed from: a */
        public void mo38479a() {
            FragmentManager.this.m38600H();
        }
    };

    /* renamed from: k */
    public final AtomicInteger f4337k = new AtomicInteger();

    /* renamed from: l */
    public final Map<String, Bundle> f4338l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m */
    public final Map<String, LifecycleAwareResultListener> f4339m = Collections.synchronizedMap(new HashMap());

    /* renamed from: o */
    public Map<Fragment, HashSet<CancellationSignal>> f4341o = Collections.synchronizedMap(new HashMap());

    /* renamed from: p */
    public final FragmentTransition.Callback f4342p = new FragmentTransition.Callback() { // from class: androidx.fragment.app.FragmentManager.2
        @Override // androidx.fragment.app.FragmentTransition.Callback
        /* renamed from: a */
        public void mo38336a(@NonNull Fragment fragment, @NonNull CancellationSignal cancellationSignal) {
            if (!cancellationSignal.m39895c()) {
                FragmentManager.this.m38543b(fragment, cancellationSignal);
            }
        }

        @Override // androidx.fragment.app.FragmentTransition.Callback
        /* renamed from: b */
        public void mo38335b(@NonNull Fragment fragment, @NonNull CancellationSignal cancellationSignal) {
            FragmentManager.this.m38570a(fragment, cancellationSignal);
        }
    };

    /* renamed from: q */
    public final FragmentLifecycleCallbacksDispatcher f4343q = new FragmentLifecycleCallbacksDispatcher(this);

    /* renamed from: r */
    public final CopyOnWriteArrayList<FragmentOnAttachListener> f4344r = new CopyOnWriteArrayList<>();

    /* renamed from: s */
    public int f4345s = -1;

    /* renamed from: x */
    public FragmentFactory f4350x = null;

    /* renamed from: y */
    public FragmentFactory f4351y = new FragmentFactory() { // from class: androidx.fragment.app.FragmentManager.3
        @Override // androidx.fragment.app.FragmentFactory
        @NonNull
        /* renamed from: a */
        public Fragment mo38476a(@NonNull ClassLoader classLoader, @NonNull String str) {
            return FragmentManager.this.m38606B().m38664a(FragmentManager.this.m38606B().m38628c(), str, null);
        }
    };

    /* renamed from: z */
    public SpecialEffectsControllerFactory f4352z = null;

    /* renamed from: A */
    public SpecialEffectsControllerFactory f4313A = new SpecialEffectsControllerFactory() { // from class: androidx.fragment.app.FragmentManager.4
        @Override // androidx.fragment.app.SpecialEffectsControllerFactory
        @NonNull
        /* renamed from: a */
        public SpecialEffectsController mo38277a(@NonNull ViewGroup viewGroup) {
            return new DefaultSpecialEffectsController(viewGroup);
        }
    };

    /* renamed from: E */
    public ArrayDeque<LaunchedFragmentInfo> f4317E = new ArrayDeque<>();

    /* renamed from: P */
    public Runnable f4328P = new Runnable() { // from class: androidx.fragment.app.FragmentManager.5
        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.m38525d(true);
        }
    };

    /* renamed from: androidx.fragment.app.FragmentManager$6 */
    /* loaded from: classes.dex */
    public class C03996 implements LifecycleEventObserver {

        /* renamed from: a */
        public final /* synthetic */ String f4353a;

        /* renamed from: b */
        public final /* synthetic */ FragmentResultListener f4354b;

        /* renamed from: c */
        public final /* synthetic */ Lifecycle f4355c;
        public final /* synthetic */ FragmentManager this$0;

        @Override // androidx.lifecycle.LifecycleEventObserver
        /* renamed from: a */
        public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
            Bundle bundle;
            if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) this.this$0.f4338l.get(this.f4353a)) != null) {
                this.f4354b.mo38436a(this.f4353a, bundle);
                this.this$0.m38558a(this.f4353a);
            }
            if (event == Lifecycle.Event.ON_DESTROY) {
                this.f4355c.mo38237b(this);
                this.this$0.f4339m.remove(this.f4353a);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface BackStackEntry {
    }

    /* loaded from: classes.dex */
    public static abstract class FragmentLifecycleCallbacks {
        /* renamed from: a */
        public void m38470a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        /* renamed from: a */
        public void m38469a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        @Deprecated
        /* renamed from: a */
        public void m38468a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        /* renamed from: a */
        public void mo36201a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        }

        /* renamed from: b */
        public void m38467b(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        /* renamed from: b */
        public void m38466b(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        /* renamed from: b */
        public void m38465b(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        /* renamed from: c */
        public void m38464c(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        /* renamed from: c */
        public void m38463c(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        /* renamed from: d */
        public void m38462d(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        /* renamed from: d */
        public void m38461d(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        /* renamed from: e */
        public void m38460e(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        /* renamed from: f */
        public void m38459f(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        /* renamed from: g */
        public void m38458g(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }
    }

    /* loaded from: classes.dex */
    private static class LifecycleAwareResultListener implements FragmentResultListener {

        /* renamed from: a */
        public final FragmentResultListener f4362a;

        @Override // androidx.fragment.app.FragmentResultListener
        /* renamed from: a */
        public void mo38436a(@NonNull String str, @NonNull Bundle bundle) {
            this.f4362a.mo38436a(str, bundle);
        }
    }

    /* loaded from: classes.dex */
    public interface OnBackStackChangedListener {
        @MainThread
        void onBackStackChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface OpGenerator {
        /* renamed from: a */
        boolean mo38457a(@NonNull ArrayList<BackStackRecord> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    /* loaded from: classes.dex */
    private class PopBackStackState implements OpGenerator {

        /* renamed from: a */
        public final String f4363a;

        /* renamed from: b */
        public final int f4364b;

        /* renamed from: c */
        public final int f4365c;

        public PopBackStackState(@Nullable String str, int i, int i2) {
            this.f4363a = str;
            this.f4364b = i;
            this.f4365c = i2;
        }

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        /* renamed from: a */
        public boolean mo38457a(@NonNull ArrayList<BackStackRecord> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f4349w;
            if (fragment == null || this.f4364b >= 0 || this.f4363a != null || !fragment.m38711k().m38595M()) {
                return FragmentManager.this.m38551a(arrayList, arrayList2, this.f4363a, this.f4364b, this.f4365c);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class StartEnterTransitionListener implements Fragment.OnStartEnterTransitionListener {

        /* renamed from: a */
        public final boolean f4366a;

        /* renamed from: b */
        public final BackStackRecord f4367b;

        /* renamed from: c */
        public int f4368c;

        public StartEnterTransitionListener(@NonNull BackStackRecord backStackRecord, boolean z) {
            this.f4366a = z;
            this.f4367b = backStackRecord;
        }

        @Override // androidx.fragment.app.Fragment.OnStartEnterTransitionListener
        /* renamed from: a */
        public void mo38456a() {
            this.f4368c++;
        }

        @Override // androidx.fragment.app.Fragment.OnStartEnterTransitionListener
        /* renamed from: b */
        public void mo38455b() {
            this.f4368c--;
            if (this.f4368c == 0) {
                this.f4367b.f4120t.m38592P();
            }
        }

        /* renamed from: c */
        public void m38454c() {
            BackStackRecord backStackRecord = this.f4367b;
            backStackRecord.f4120t.m38575a(backStackRecord, this.f4366a, false, false);
        }

        /* renamed from: d */
        public void m38453d() {
            boolean z = this.f4368c > 0;
            for (Fragment fragment : this.f4367b.f4120t.m38607A()) {
                fragment.m38766a((Fragment.OnStartEnterTransitionListener) null);
                if (z && fragment.m38741ca()) {
                    fragment.m38804Ha();
                }
            }
            BackStackRecord backStackRecord = this.f4367b;
            backStackRecord.f4120t.m38575a(backStackRecord, this.f4366a, !z, true);
        }

        /* renamed from: e */
        public boolean m38452e() {
            return this.f4368c == 0;
        }
    }

    /* renamed from: e */
    public static int m38523e(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i != 4099) {
            return i != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    @NonNull
    /* renamed from: A */
    public List<Fragment> m38607A() {
        return this.f4331e.m38396d();
    }

    @NonNull
    /* renamed from: B */
    public FragmentHostCallback<?> m38606B() {
        return this.f4346t;
    }

    @NonNull
    /* renamed from: C */
    public LayoutInflater.Factory2 m38605C() {
        return this.f4334h;
    }

    @NonNull
    /* renamed from: D */
    public FragmentLifecycleCallbacksDispatcher m38604D() {
        return this.f4343q;
    }

    @Nullable
    /* renamed from: E */
    public Fragment m38603E() {
        return this.f4348v;
    }

    @Nullable
    /* renamed from: F */
    public Fragment m38602F() {
        return this.f4349w;
    }

    @NonNull
    /* renamed from: G */
    public SpecialEffectsControllerFactory m38601G() {
        SpecialEffectsControllerFactory specialEffectsControllerFactory = this.f4352z;
        if (specialEffectsControllerFactory != null) {
            return specialEffectsControllerFactory;
        }
        Fragment fragment = this.f4348v;
        if (fragment != null) {
            return fragment.f4232t.m38601G();
        }
        return this.f4313A;
    }

    /* renamed from: H */
    public void m38600H() {
        m38525d(true);
        if (this.f4336j.m42788b()) {
            m38595M();
        } else {
            this.f4335i.m42785a();
        }
    }

    /* renamed from: I */
    public boolean m38599I() {
        return this.f4321I;
    }

    /* renamed from: J */
    public boolean m38598J() {
        return this.f4319G || this.f4320H;
    }

    /* renamed from: K */
    public void m38597K() {
        if (this.f4346t != null) {
            this.f4319G = false;
            this.f4320H = false;
            this.f4327O.m38449a(false);
            for (Fragment fragment : this.f4331e.m38396d()) {
                if (fragment != null) {
                    fragment.m38715ia();
                }
            }
        }
    }

    /* renamed from: L */
    public void m38596L() {
        m38563a((OpGenerator) new PopBackStackState(null, -1, 0), false);
    }

    /* renamed from: M */
    public boolean m38595M() {
        return m38557a((String) null, -1, 0);
    }

    /* renamed from: N */
    public final void m38594N() {
        if (this.f4340n != null) {
            for (int i = 0; i < this.f4340n.size(); i++) {
                this.f4340n.get(i).onBackStackChanged();
            }
        }
    }

    /* renamed from: O */
    public Parcelable m38593O() {
        int size;
        m38489v();
        m38493t();
        m38525d(true);
        this.f4319G = true;
        this.f4327O.m38449a(true);
        ArrayList<FragmentState> h = this.f4331e.m38390h();
        BackStackState[] backStackStateArr = null;
        if (h.isEmpty()) {
            if (m38535c(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> i = this.f4331e.m38389i();
        ArrayList<BackStackRecord> arrayList = this.f4332f;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i2 = 0; i2 < size; i2++) {
                backStackStateArr[i2] = new BackStackState(this.f4332f.get(i2));
                if (m38535c(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f4332f.get(i2));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f4369a = h;
        fragmentManagerState.f4370b = i;
        fragmentManagerState.f4371c = backStackStateArr;
        fragmentManagerState.f4372d = this.f4337k.get();
        Fragment fragment = this.f4349w;
        if (fragment != null) {
            fragmentManagerState.f4373e = fragment.f4219g;
        }
        fragmentManagerState.f4374f.addAll(this.f4338l.keySet());
        fragmentManagerState.f4375g.addAll(this.f4338l.values());
        fragmentManagerState.f4376h = new ArrayList<>(this.f4317E);
        return fragmentManagerState;
    }

    /* renamed from: P */
    public void m38592P() {
        synchronized (this.f4329c) {
            boolean z = false;
            boolean z2 = this.f4326N != null && !this.f4326N.isEmpty();
            if (this.f4329c.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f4346t.m38627d().removeCallbacks(this.f4328P);
                this.f4346t.m38627d().post(this.f4328P);
                m38590R();
            }
        }
    }

    /* renamed from: Q */
    public final void m38591Q() {
        for (FragmentStateManager fragmentStateManager : this.f4331e.m38404b()) {
            m38560a(fragmentStateManager);
        }
    }

    /* renamed from: R */
    public final void m38590R() {
        synchronized (this.f4329c) {
            boolean z = true;
            if (!this.f4329c.isEmpty()) {
                this.f4336j.m42789a(true);
                return;
            }
            OnBackPressedCallback onBackPressedCallback = this.f4336j;
            if (m38487w() <= 0 || !m38496r(this.f4348v)) {
                z = false;
            }
            onBackPressedCallback.m42789a(z);
        }
    }

    /* renamed from: d */
    public boolean m38528d(int i) {
        return this.f4345s >= i;
    }

    /* renamed from: e */
    public final void m38522e(@NonNull final Fragment fragment) {
        Animator animator;
        if (fragment.f4195I != null) {
            FragmentAnim.AnimationOrAnimator a = FragmentAnim.m38667a(this.f4346t.m38628c(), fragment, !fragment.f4187A, fragment.m38817B());
            if (a == null || (animator = a.f4288b) == null) {
                if (a != null) {
                    fragment.f4195I.startAnimation(a.f4287a);
                    a.f4287a.start();
                }
                fragment.f4195I.setVisibility((!fragment.f4187A || fragment.m38787Y()) ? 0 : 8);
                if (fragment.m38787Y()) {
                    fragment.m38716i(false);
                }
            } else {
                animator.setTarget(fragment.f4195I);
                if (!fragment.f4187A) {
                    fragment.f4195I.setVisibility(0);
                } else if (fragment.m38787Y()) {
                    fragment.m38716i(false);
                } else {
                    final ViewGroup viewGroup = fragment.f4194H;
                    final View view = fragment.f4195I;
                    viewGroup.startViewTransition(view);
                    a.f4288b.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.FragmentManager.7
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator2) {
                            viewGroup.endViewTransition(view);
                            animator2.removeListener(this);
                            Fragment fragment2 = fragment;
                            View view2 = fragment2.f4195I;
                            if (view2 != null && fragment2.f4187A) {
                                view2.setVisibility(8);
                            }
                        }
                    });
                }
                a.f4288b.start();
            }
        }
        m38502o(fragment);
        fragment.f4201O = false;
        fragment.m38749b(fragment.f4187A);
    }

    @NonNull
    /* renamed from: f */
    public FragmentStateManager m38520f(@NonNull Fragment fragment) {
        FragmentStateManager e = this.f4331e.m38393e(fragment.f4219g);
        if (e != null) {
            return e;
        }
        FragmentStateManager fragmentStateManager = new FragmentStateManager(this.f4343q, this.f4331e, fragment);
        fragmentStateManager.m38432a(this.f4346t.m38628c().getClassLoader());
        fragmentStateManager.m38434a(this.f4345s);
        return fragmentStateManager;
    }

    /* renamed from: g */
    public final void m38518g(@NonNull Fragment fragment) {
        fragment.m38693ta();
        this.f4343q.m38608i(fragment, false);
        fragment.f4194H = null;
        fragment.f4195I = null;
        fragment.f4207U = null;
        fragment.f4208V.mo38162b((MutableLiveData<LifecycleOwner>) null);
        fragment.f4228p = false;
    }

    /* renamed from: h */
    public void m38516h(@NonNull Fragment fragment) {
        if (m38535c(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.f4188B) {
            fragment.f4188B = true;
            if (fragment.f4225m) {
                if (m38535c(2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                this.f4331e.m38398c(fragment);
                if (m38500p(fragment)) {
                    this.f4318F = true;
                }
                m38482y(fragment);
            }
        }
    }

    /* renamed from: i */
    public void m38515i() {
        this.f4319G = false;
        this.f4320H = false;
        this.f4327O.m38449a(false);
        m38588a(1);
    }

    /* renamed from: j */
    public void m38513j() {
        this.f4321I = true;
        m38525d(true);
        m38493t();
        m38588a(-1);
        this.f4346t = null;
        this.f4347u = null;
        this.f4348v = null;
        if (this.f4335i != null) {
            this.f4336j.m42786c();
            this.f4335i = null;
        }
        ActivityResultLauncher<Intent> activityResultLauncher = this.f4314B;
        if (activityResultLauncher != null) {
            activityResultLauncher.mo38678a();
            this.f4315C.mo38678a();
            this.f4316D.mo38678a();
        }
    }

    @NonNull
    /* renamed from: k */
    public final FragmentManagerViewModel m38510k(@NonNull Fragment fragment) {
        return this.f4327O.m38445c(fragment);
    }

    /* renamed from: l */
    public final ViewGroup m38508l(@NonNull Fragment fragment) {
        ViewGroup viewGroup = fragment.f4194H;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.f4237y > 0 && this.f4347u.mo38635a()) {
            View a = this.f4347u.mo38634a(fragment.f4237y);
            if (a instanceof ViewGroup) {
                return (ViewGroup) a;
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: m */
    public ViewModelStore m38506m(@NonNull Fragment fragment) {
        return this.f4327O.m38443d(fragment);
    }

    /* renamed from: n */
    public void m38504n(@NonNull Fragment fragment) {
        if (m38535c(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.f4187A) {
            fragment.f4187A = true;
            fragment.f4201O = true ^ fragment.f4201O;
            m38482y(fragment);
        }
    }

    /* renamed from: o */
    public void m38503o() {
        this.f4319G = false;
        this.f4320H = false;
        this.f4327O.m38449a(false);
        m38588a(7);
    }

    /* renamed from: p */
    public void m38501p() {
        this.f4319G = false;
        this.f4320H = false;
        this.f4327O.m38449a(false);
        m38588a(5);
    }

    /* renamed from: q */
    public boolean m38498q(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.m38748ba();
    }

    /* renamed from: r */
    public boolean m38496r(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.f4232t;
        return fragment.equals(fragmentManager.m38602F()) && m38496r(fragmentManager.f4348v);
    }

    /* renamed from: s */
    public void m38494s(@NonNull Fragment fragment) {
        if (this.f4331e.m38407a(fragment.f4219g)) {
            m38492t(fragment);
            View view = fragment.f4195I;
            if (!(view == null || !fragment.f4200N || fragment.f4194H == null)) {
                float f = fragment.f4202P;
                if (f > 0.0f) {
                    view.setAlpha(f);
                }
                fragment.f4202P = 0.0f;
                fragment.f4200N = false;
                FragmentAnim.AnimationOrAnimator a = FragmentAnim.m38667a(this.f4346t.m38628c(), fragment, true, fragment.m38817B());
                if (a != null) {
                    Animation animation = a.f4287a;
                    if (animation != null) {
                        fragment.f4195I.startAnimation(animation);
                    } else {
                        a.f4288b.setTarget(fragment.f4195I);
                        a.f4288b.start();
                    }
                }
            }
            if (fragment.f4201O) {
                m38522e(fragment);
            }
        } else if (m38535c(3)) {
            Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f4345s + "since it is not added to " + this);
        }
    }

    /* renamed from: t */
    public void m38492t(@NonNull Fragment fragment) {
        m38573a(fragment, this.f4345s);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f4348v;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f4348v)));
            sb.append("}");
        } else {
            FragmentHostCallback<?> fragmentHostCallback = this.f4346t;
            if (fragmentHostCallback != null) {
                sb.append(fragmentHostCallback.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f4346t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u */
    public boolean m38491u() {
        boolean d = m38525d(true);
        m38489v();
        return d;
    }

    /* renamed from: v */
    public void m38488v(@NonNull Fragment fragment) {
        this.f4327O.m38442e(fragment);
    }

    /* renamed from: w */
    public int m38487w() {
        ArrayList<BackStackRecord> arrayList = this.f4332f;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @NonNull
    /* renamed from: x */
    public FragmentContainer m38485x() {
        return this.f4347u;
    }

    /* renamed from: y */
    public final void m38482y(@NonNull Fragment fragment) {
        ViewGroup l = m38508l(fragment);
        if (l != null && fragment.m38704m() + fragment.m38700p() + fragment.m38815C() + fragment.m38813D() > 0) {
            if (l.getTag(C0351R.C0355id.visible_removing_fragment_view_tag) == null) {
                l.setTag(C0351R.C0355id.visible_removing_fragment_view_tag, fragment);
            }
            ((Fragment) l.getTag(C0351R.C0355id.visible_removing_fragment_view_tag)).m38709k(fragment.m38817B());
        }
    }

    /* renamed from: z */
    public void m38480z(@NonNull Fragment fragment) {
        if (m38535c(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.f4187A) {
            fragment.f4187A = false;
            fragment.f4201O = !fragment.f4201O;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class FragmentIntentSenderContract extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Intent mo38471a(@NonNull Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent a = intentSenderRequest.m42759a();
            if (!(a == null || (bundleExtra = a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (a.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.Builder(intentSenderRequest.m42756l()).m42753a(null).m42754a(intentSenderRequest.m42757k(), intentSenderRequest.m42758b()).m42755a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.m38535c(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a */
        public ActivityResult mo38473a(int i, @Nullable Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    /* renamed from: c */
    public static boolean m38535c(int i) {
        return f4311a || Log.isLoggable("FragmentManager", i);
    }

    /* renamed from: a */
    public final void m38559a(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
        FragmentHostCallback<?> fragmentHostCallback = this.f4346t;
        if (fragmentHostCallback != null) {
            try {
                fragmentHostCallback.mo38630a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
            }
        } else {
            try {
                m38556a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        }
        throw runtimeException;
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m38549b() {
        return new BackStackRecord(this);
    }

    /* renamed from: d */
    public final void m38527d(@NonNull Fragment fragment) {
        HashSet<CancellationSignal> hashSet = this.f4341o.get(fragment);
        if (hashSet != null) {
            Iterator<CancellationSignal> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().m39898a();
            }
            hashSet.clear();
            m38518g(fragment);
            this.f4341o.remove(fragment);
        }
    }

    /* renamed from: k */
    public void m38511k() {
        m38588a(1);
    }

    /* renamed from: m */
    public void m38507m() {
        m38588a(5);
    }

    /* renamed from: q */
    public void m38499q() {
        this.f4320H = true;
        this.f4327O.m38449a(true);
        m38588a(4);
    }

    /* renamed from: t */
    public final void m38493t() {
        if (f4312b) {
            for (SpecialEffectsController specialEffectsController : m38521f()) {
                specialEffectsController.m38301b();
            }
        } else if (!this.f4341o.isEmpty()) {
            for (Fragment fragment : this.f4341o.keySet()) {
                m38527d(fragment);
                m38492t(fragment);
            }
        }
    }

    /* renamed from: v */
    public final void m38489v() {
        if (f4312b) {
            for (SpecialEffectsController specialEffectsController : m38521f()) {
                specialEffectsController.m38298c();
            }
        } else if (this.f4326N != null) {
            while (!this.f4326N.isEmpty()) {
                this.f4326N.remove(0).m38453d();
            }
        }
    }

    @Nullable
    /* renamed from: w */
    public Fragment.SavedState m38486w(@NonNull Fragment fragment) {
        FragmentStateManager e = this.f4331e.m38393e(fragment.f4219g);
        if (e != null && e.m38422k().equals(fragment)) {
            return e.m38417p();
        }
        m38559a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        throw null;
    }

    /* renamed from: x */
    public void m38484x(@Nullable Fragment fragment) {
        if (fragment == null || (fragment.equals(m38540b(fragment.f4219g)) && (fragment.f4233u == null || fragment.f4232t == this))) {
            Fragment fragment2 = this.f4349w;
            this.f4349w = fragment;
            m38512j(fragment2);
            m38512j(this.f4349w);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new Parcelable.Creator<LaunchedFragmentInfo>() { // from class: androidx.fragment.app.FragmentManager.LaunchedFragmentInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LaunchedFragmentInfo[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }
        };

        /* renamed from: a */
        public String f4360a;

        /* renamed from: b */
        public int f4361b;

        public LaunchedFragmentInfo(@NonNull String str, int i) {
            this.f4360a = str;
            this.f4361b = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f4360a);
            parcel.writeInt(this.f4361b);
        }

        public LaunchedFragmentInfo(@NonNull Parcel parcel) {
            this.f4360a = parcel.readString();
            this.f4361b = parcel.readInt();
        }
    }

    /* renamed from: b */
    public void m38543b(@NonNull Fragment fragment, @NonNull CancellationSignal cancellationSignal) {
        HashSet<CancellationSignal> hashSet = this.f4341o.get(fragment);
        if (hashSet != null && hashSet.remove(cancellationSignal) && hashSet.isEmpty()) {
            this.f4341o.remove(fragment);
            if (fragment.f4214b < 5) {
                m38518g(fragment);
                m38492t(fragment);
            }
        }
    }

    /* renamed from: c */
    public void m38534c(@NonNull Fragment fragment) {
        if (m38535c(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.f4188B) {
            fragment.f4188B = false;
            if (!fragment.f4225m) {
                this.f4331e.m38410a(fragment);
                if (m38535c(2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (m38500p(fragment)) {
                    this.f4318F = true;
                }
            }
        }
    }

    /* renamed from: u */
    public void m38490u(@NonNull Fragment fragment) {
        if (m38535c(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f4231s);
        }
        boolean z = !fragment.m38786Z();
        if (!fragment.f4188B || z) {
            this.f4331e.m38398c(fragment);
            if (m38500p(fragment)) {
                this.f4318F = true;
            }
            fragment.f4226n = true;
            m38482y(fragment);
        }
    }

    /* renamed from: f */
    public final Set<SpecialEffectsController> m38521f() {
        HashSet hashSet = new HashSet();
        for (FragmentStateManager fragmentStateManager : this.f4331e.m38404b()) {
            ViewGroup viewGroup = fragmentStateManager.m38422k().f4194H;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.m38308a(viewGroup, m38601G()));
            }
        }
        return hashSet;
    }

    /* renamed from: i */
    public void m38514i(@NonNull Fragment fragment) {
        Iterator<FragmentOnAttachListener> it = this.f4344r.iterator();
        while (it.hasNext()) {
            it.next().mo38440a(this, fragment);
        }
    }

    /* renamed from: o */
    public void m38502o(@NonNull Fragment fragment) {
        if (fragment.f4225m && m38500p(fragment)) {
            this.f4318F = true;
        }
    }

    /* renamed from: p */
    public final boolean m38500p(@NonNull Fragment fragment) {
        return (fragment.f4191E && fragment.f4192F) || fragment.f4234v.m38536c();
    }

    /* renamed from: r */
    public void m38497r() {
        m38588a(2);
    }

    @NonNull
    /* renamed from: z */
    public FragmentStore m38481z() {
        return this.f4331e;
    }

    /* renamed from: n */
    public void m38505n() {
        m38590R();
        m38512j(this.f4349w);
    }

    /* renamed from: l */
    public void m38509l() {
        for (Fragment fragment : this.f4331e.m38396d()) {
            if (fragment != null) {
                fragment.m38689va();
            }
        }
    }

    @NonNull
    /* renamed from: y */
    public FragmentFactory m38483y() {
        FragmentFactory fragmentFactory = this.f4350x;
        if (fragmentFactory != null) {
            return fragmentFactory;
        }
        Fragment fragment = this.f4348v;
        if (fragment != null) {
            return fragment.f4232t.m38483y();
        }
        return this.f4351y;
    }

    /* renamed from: d */
    public Fragment m38526d(@NonNull String str) {
        return this.f4331e.m38395d(str);
    }

    /* renamed from: g */
    public void m38519g() {
        this.f4319G = false;
        this.f4320H = false;
        this.f4327O.m38449a(false);
        m38588a(4);
    }

    /* renamed from: b */
    public void m38544b(@NonNull Fragment fragment) {
        this.f4327O.m38451a(fragment);
    }

    /* renamed from: d */
    public final void m38529d() {
        if (m38598J()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    @Nullable
    /* renamed from: b */
    public Fragment m38548b(@IdRes int i) {
        return this.f4331e.m38403b(i);
    }

    /* renamed from: h */
    public void m38517h() {
        this.f4319G = false;
        this.f4320H = false;
        this.f4327O.m38449a(false);
        m38588a(0);
    }

    @Nullable
    /* renamed from: b */
    public Fragment m38540b(@NonNull String str) {
        return this.f4331e.m38400b(str);
    }

    @Nullable
    /* renamed from: c */
    public Fragment m38532c(@Nullable String str) {
        return this.f4331e.m38397c(str);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: d */
    public boolean m38525d(boolean z) {
        m38530c(z);
        boolean z2 = false;
        while (m38539b(this.f4323K, this.f4324L)) {
            this.f4330d = true;
            try {
                m38531c(this.f4323K, this.f4324L);
                m38524e();
                z2 = true;
            } catch (Throwable th) {
                m38524e();
                throw th;
            }
        }
        m38590R();
        m38495s();
        this.f4331e.m38412a();
        return z2;
    }

    /* renamed from: a */
    public void m38587a(int i, int i2) {
        if (i >= 0) {
            m38563a((OpGenerator) new PopBackStackState(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* renamed from: b */
    public void m38542b(@NonNull OpGenerator opGenerator, boolean z) {
        if (!z || (this.f4346t != null && !this.f4321I)) {
            m38530c(z);
            if (opGenerator.mo38457a(this.f4323K, this.f4324L)) {
                this.f4330d = true;
                try {
                    m38531c(this.f4323K, this.f4324L);
                } finally {
                    m38524e();
                }
            }
            m38590R();
            m38495s();
            this.f4331e.m38412a();
        }
    }

    /* renamed from: c */
    public final void m38530c(boolean z) {
        if (this.f4330d) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f4346t == null) {
            if (this.f4321I) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() == this.f4346t.m38627d().getLooper()) {
            if (!z) {
                m38529d();
            }
            if (this.f4323K == null) {
                this.f4323K = new ArrayList<>();
                this.f4324L = new ArrayList<>();
            }
            this.f4330d = true;
            try {
                m38554a((ArrayList<BackStackRecord>) null, (ArrayList<Boolean>) null);
            } finally {
                this.f4330d = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    /* renamed from: a */
    public final boolean m38557a(@Nullable String str, int i, int i2) {
        m38525d(false);
        m38530c(true);
        Fragment fragment = this.f4349w;
        if (fragment != null && i < 0 && str == null && fragment.m38711k().m38595M()) {
            return true;
        }
        boolean a = m38551a(this.f4323K, this.f4324L, str, i, i2);
        if (a) {
            this.f4330d = true;
            try {
                m38531c(this.f4323K, this.f4324L);
            } finally {
                m38524e();
            }
        }
        m38590R();
        m38495s();
        this.f4331e.m38412a();
        return a;
    }

    /* renamed from: j */
    public final void m38512j(@Nullable Fragment fragment) {
        if (fragment != null && fragment.equals(m38540b(fragment.f4219g))) {
            fragment.m38685xa();
        }
    }

    /* renamed from: s */
    public final void m38495s() {
        if (this.f4322J) {
            this.f4322J = false;
            m38591Q();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01bf  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m38538b(@androidx.annotation.NonNull java.util.ArrayList<androidx.fragment.app.BackStackRecord> r18, @androidx.annotation.NonNull java.util.ArrayList<java.lang.Boolean> r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.m38538b(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    /* renamed from: e */
    public final void m38524e() {
        this.f4330d = false;
        this.f4324L.clear();
        this.f4323K.clear();
    }

    /* renamed from: a */
    public void m38570a(@NonNull Fragment fragment, @NonNull CancellationSignal cancellationSignal) {
        if (this.f4341o.get(fragment) == null) {
            this.f4341o.put(fragment, new HashSet<>());
        }
        this.f4341o.get(fragment).add(cancellationSignal);
    }

    /* renamed from: c */
    public final void m38531c(@NonNull ArrayList<BackStackRecord> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                m38554a(arrayList, arrayList2);
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!arrayList.get(i).f4450r) {
                        if (i2 != i) {
                            m38538b(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (arrayList2.get(i).booleanValue()) {
                            while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f4450r) {
                                i2++;
                            }
                        }
                        m38538b(arrayList, arrayList2, i, i2);
                        i = i2 - 1;
                    }
                    i++;
                }
                if (i2 != size) {
                    m38538b(arrayList, arrayList2, i2, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* renamed from: a */
    public final void m38558a(@NonNull String str) {
        this.f4338l.remove(str);
    }

    /* renamed from: a */
    public void m38583a(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment) {
        if (fragment.f4232t == this) {
            bundle.putString(str, fragment.f4219g);
            return;
        }
        m38559a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        throw null;
    }

    @Nullable
    /* renamed from: a */
    public Fragment m38584a(@NonNull Bundle bundle, @NonNull String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment b = m38540b(string);
        if (b != null) {
            return b;
        }
        m38559a(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        throw null;
    }

    @Nullable
    /* renamed from: a */
    public static Fragment m38578a(@NonNull View view) {
        Object tag = view.getTag(C0351R.C0355id.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* renamed from: a */
    public void m38567a(@NonNull FragmentContainerView fragmentContainerView) {
        View view;
        for (FragmentStateManager fragmentStateManager : this.f4331e.m38404b()) {
            Fragment k = fragmentStateManager.m38422k();
            if (k.f4237y == fragmentContainerView.getId() && (view = k.f4195I) != null && view.getParent() == null) {
                k.f4194H = fragmentContainerView;
                fragmentStateManager.m38431b();
            }
        }
    }

    /* renamed from: c */
    public boolean m38536c() {
        boolean z = false;
        for (Fragment fragment : this.f4331e.m38399c()) {
            if (fragment != null) {
                z = m38500p(fragment);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m38556a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f4331e.m38406a(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f4333g;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.f4333g.get(i).toString());
            }
        }
        ArrayList<BackStackRecord> arrayList2 = this.f4332f;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                BackStackRecord backStackRecord = this.f4332f.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(backStackRecord.toString());
                backStackRecord.m38865a(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f4337k.get());
        synchronized (this.f4329c) {
            int size3 = this.f4329c.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i3 = 0; i3 < size3; i3++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i3);
                    printWriter.print(": ");
                    printWriter.println(this.f4329c.get(i3));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f4346t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f4347u);
        if (this.f4348v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f4348v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f4345s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f4319G);
        printWriter.print(" mStopped=");
        printWriter.print(this.f4320H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f4321I);
        if (this.f4318F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f4318F);
        }
    }

    /* renamed from: b */
    public final void m38545b(@NonNull ArraySet<Fragment> arraySet) {
        int size = arraySet.size();
        for (int i = 0; i < size; i++) {
            Fragment g = arraySet.m41477g(i);
            if (!g.f4225m) {
                View Fa = g.m38808Fa();
                g.f4202P = Fa.getAlpha();
                Fa.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: b */
    public final boolean m38539b(@NonNull ArrayList<BackStackRecord> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        synchronized (this.f4329c) {
            if (this.f4329c.isEmpty()) {
                return false;
            }
            int size = this.f4329c.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                z |= this.f4329c.get(i).mo38457a(arrayList, arrayList2);
            }
            this.f4329c.clear();
            this.f4346t.m38627d().removeCallbacks(this.f4328P);
            return z;
        }
    }

    /* renamed from: b */
    public void m38537b(boolean z) {
        for (Fragment fragment : this.f4331e.m38396d()) {
            if (fragment != null) {
                fragment.m38724g(z);
            }
        }
    }

    /* renamed from: b */
    public boolean m38547b(@NonNull Menu menu) {
        boolean z = false;
        if (this.f4345s < 1) {
            return false;
        }
        for (Fragment fragment : this.f4331e.m38396d()) {
            if (fragment != null && m38498q(fragment) && fragment.m38738d(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: b */
    public boolean m38546b(@NonNull MenuItem menuItem) {
        if (this.f4345s < 1) {
            return false;
        }
        for (Fragment fragment : this.f4331e.m38396d()) {
            if (fragment != null && fragment.m38737d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m38560a(@NonNull FragmentStateManager fragmentStateManager) {
        Fragment k = fragmentStateManager.m38422k();
        if (!k.f4196J) {
            return;
        }
        if (this.f4330d) {
            this.f4322J = true;
            return;
        }
        k.f4196J = false;
        if (f4312b) {
            fragmentStateManager.m38421l();
        } else {
            m38492t(k);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        if (r2 != 5) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m38573a(@androidx.annotation.NonNull androidx.fragment.app.Fragment r11, int r12) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.m38573a(androidx.fragment.app.Fragment, int):void");
    }

    /* renamed from: a */
    public void m38568a(@NonNull Fragment fragment, boolean z) {
        ViewGroup l = m38508l(fragment);
        if (l != null && (l instanceof FragmentContainerView)) {
            ((FragmentContainerView) l).setDrawDisappearingViewsLast(!z);
        }
    }

    /* renamed from: a */
    public void m38586a(int i, boolean z) {
        FragmentHostCallback<?> fragmentHostCallback;
        if (this.f4346t == null && i != -1) {
            throw new IllegalStateException("No activity");
        } else if (z || i != this.f4345s) {
            this.f4345s = i;
            if (f4312b) {
                this.f4331e.m38392f();
            } else {
                for (Fragment fragment : this.f4331e.m38396d()) {
                    m38494s(fragment);
                }
                for (FragmentStateManager fragmentStateManager : this.f4331e.m38404b()) {
                    Fragment k = fragmentStateManager.m38422k();
                    if (!k.f4200N) {
                        m38494s(k);
                    }
                    if (k.f4226n && !k.m38786Z()) {
                        this.f4331e.m38401b(fragmentStateManager);
                    }
                }
            }
            m38591Q();
            if (this.f4318F && (fragmentHostCallback = this.f4346t) != null && this.f4345s == 7) {
                fragmentHostCallback.mo38624g();
                this.f4318F = false;
            }
        }
    }

    /* renamed from: a */
    public FragmentStateManager m38574a(@NonNull Fragment fragment) {
        if (m38535c(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        FragmentStateManager f = m38520f(fragment);
        fragment.f4232t = this;
        this.f4331e.m38408a(f);
        if (!fragment.f4188B) {
            this.f4331e.m38410a(fragment);
            fragment.f4226n = false;
            if (fragment.f4195I == null) {
                fragment.f4201O = false;
            }
            if (m38500p(fragment)) {
                this.f4318F = true;
            }
        }
        return f;
    }

    /* renamed from: a */
    public void m38563a(@NonNull OpGenerator opGenerator, boolean z) {
        if (!z) {
            if (this.f4346t != null) {
                m38529d();
            } else if (this.f4321I) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            } else {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
        }
        synchronized (this.f4329c) {
            if (this.f4346t != null) {
                this.f4329c.add(opGenerator);
                m38592P();
            } else if (!z) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    /* renamed from: a */
    public int m38589a() {
        return this.f4337k.getAndIncrement();
    }

    /* renamed from: a */
    public final void m38554a(@Nullable ArrayList<BackStackRecord> arrayList, @Nullable ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<StartEnterTransitionListener> arrayList3 = this.f4326N;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            StartEnterTransitionListener startEnterTransitionListener = this.f4326N.get(i);
            if (arrayList != null && !startEnterTransitionListener.f4366a && (indexOf2 = arrayList.indexOf(startEnterTransitionListener.f4367b)) != -1 && arrayList2 != null && arrayList2.get(indexOf2).booleanValue()) {
                this.f4326N.remove(i);
                i--;
                size--;
                startEnterTransitionListener.m38454c();
            } else if (startEnterTransitionListener.m38452e() || (arrayList != null && startEnterTransitionListener.f4367b.m38863a(arrayList, 0, arrayList.size()))) {
                this.f4326N.remove(i);
                i--;
                size--;
                if (arrayList == null || startEnterTransitionListener.f4366a || (indexOf = arrayList.indexOf(startEnterTransitionListener.f4367b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf).booleanValue()) {
                    startEnterTransitionListener.m38453d();
                } else {
                    startEnterTransitionListener.m38454c();
                }
            }
            i++;
        }
    }

    /* renamed from: a */
    public final Set<SpecialEffectsController> m38555a(@NonNull ArrayList<BackStackRecord> arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator<FragmentTransaction.C0410Op> it = arrayList.get(i).f4435c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f4453b;
                if (!(fragment == null || (viewGroup = fragment.f4194H) == null)) {
                    hashSet.add(SpecialEffectsController.m38309a(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    /* renamed from: a */
    public final int m38552a(@NonNull ArrayList<BackStackRecord> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i, int i2, @NonNull ArraySet<Fragment> arraySet) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            BackStackRecord backStackRecord = arrayList.get(i4);
            boolean booleanValue = arrayList2.get(i4).booleanValue();
            if (backStackRecord.m38854i() && !backStackRecord.m38863a(arrayList, i4 + 1, i2)) {
                if (this.f4326N == null) {
                    this.f4326N = new ArrayList<>();
                }
                StartEnterTransitionListener startEnterTransitionListener = new StartEnterTransitionListener(backStackRecord, booleanValue);
                this.f4326N.add(startEnterTransitionListener);
                backStackRecord.m38866a(startEnterTransitionListener);
                if (booleanValue) {
                    backStackRecord.m38856g();
                } else {
                    backStackRecord.m38857c(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, backStackRecord);
                }
                m38577a(arraySet);
            }
        }
        return i3;
    }

    /* renamed from: a */
    public void m38575a(@NonNull BackStackRecord backStackRecord, boolean z, boolean z2, boolean z3) {
        if (z) {
            backStackRecord.m38857c(z3);
        } else {
            backStackRecord.m38856g();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(backStackRecord);
        arrayList2.add(Boolean.valueOf(z));
        if (z2 && this.f4345s >= 1) {
            FragmentTransition.m38363a(this.f4346t.m38628c(), this.f4347u, arrayList, arrayList2, 0, 1, true, this.f4342p);
        }
        if (z3) {
            m38586a(this.f4345s, true);
        }
        for (Fragment fragment : this.f4331e.m38399c()) {
            if (fragment != null && fragment.f4195I != null && fragment.f4200N && backStackRecord.m38861b(fragment.f4237y)) {
                float f = fragment.f4202P;
                if (f > 0.0f) {
                    fragment.f4195I.setAlpha(f);
                }
                if (z3) {
                    fragment.f4202P = 0.0f;
                } else {
                    fragment.f4202P = -1.0f;
                    fragment.f4200N = false;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m38553a(@NonNull ArrayList<BackStackRecord> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            BackStackRecord backStackRecord = arrayList.get(i);
            boolean z = true;
            if (arrayList2.get(i).booleanValue()) {
                backStackRecord.m38867a(-1);
                if (i != i2 - 1) {
                    z = false;
                }
                backStackRecord.m38857c(z);
            } else {
                backStackRecord.m38867a(1);
                backStackRecord.m38856g();
            }
            i++;
        }
    }

    /* renamed from: a */
    public final void m38577a(@NonNull ArraySet<Fragment> arraySet) {
        int i = this.f4345s;
        if (i >= 1) {
            int min = Math.min(i, 5);
            for (Fragment fragment : this.f4331e.m38396d()) {
                if (fragment.f4214b < min) {
                    m38573a(fragment, min);
                    if (fragment.f4195I != null && !fragment.f4187A && fragment.f4200N) {
                        arraySet.add(fragment);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m38576a(BackStackRecord backStackRecord) {
        if (this.f4332f == null) {
            this.f4332f = new ArrayList<>();
        }
        this.f4332f.add(backStackRecord);
    }

    /* renamed from: a */
    public boolean m38551a(@NonNull ArrayList<BackStackRecord> arrayList, @NonNull ArrayList<Boolean> arrayList2, @Nullable String str, int i, int i2) {
        int i3;
        ArrayList<BackStackRecord> arrayList3 = this.f4332f;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f4332f.remove(size));
            arrayList2.add(true);
        } else {
            if (str != null || i >= 0) {
                i3 = this.f4332f.size() - 1;
                while (i3 >= 0) {
                    BackStackRecord backStackRecord = this.f4332f.get(i3);
                    if ((str != null && str.equals(backStackRecord.m38855h())) || (i >= 0 && i == backStackRecord.f4122v)) {
                        break;
                    }
                    i3--;
                }
                if (i3 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        i3--;
                        if (i3 < 0) {
                            break;
                        }
                        BackStackRecord backStackRecord2 = this.f4332f.get(i3);
                        if (str == null || !str.equals(backStackRecord2.m38855h())) {
                            if (i < 0 || i != backStackRecord2.f4122v) {
                                break;
                            }
                        }
                    }
                }
            } else {
                i3 = -1;
            }
            if (i3 == this.f4332f.size() - 1) {
                return false;
            }
            for (int size2 = this.f4332f.size() - 1; size2 > i3; size2--) {
                arrayList.add(this.f4332f.remove(size2));
                arrayList2.add(true);
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m38582a(@Nullable Parcelable parcelable) {
        FragmentStateManager fragmentStateManager;
        if (parcelable != null) {
            FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
            if (fragmentManagerState.f4369a != null) {
                this.f4331e.m38391g();
                Iterator<FragmentState> it = fragmentManagerState.f4369a.iterator();
                while (it.hasNext()) {
                    FragmentState next = it.next();
                    if (next != null) {
                        Fragment b = this.f4327O.m38447b(next.f4391b);
                        if (b != null) {
                            if (m38535c(2)) {
                                Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + b);
                            }
                            fragmentStateManager = new FragmentStateManager(this.f4343q, this.f4331e, b, next);
                        } else {
                            fragmentStateManager = new FragmentStateManager(this.f4343q, this.f4331e, this.f4346t.m38628c().getClassLoader(), m38483y(), next);
                        }
                        Fragment k = fragmentStateManager.m38422k();
                        k.f4232t = this;
                        if (m38535c(2)) {
                            Log.v("FragmentManager", "restoreSaveState: active (" + k.f4219g + "): " + k);
                        }
                        fragmentStateManager.m38432a(this.f4346t.m38628c().getClassLoader());
                        this.f4331e.m38408a(fragmentStateManager);
                        fragmentStateManager.m38434a(this.f4345s);
                    }
                }
                for (Fragment fragment : this.f4327O.m38446c()) {
                    if (!this.f4331e.m38407a(fragment.f4219g)) {
                        if (m38535c(2)) {
                            Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f4369a);
                        }
                        this.f4327O.m38442e(fragment);
                        fragment.f4232t = this;
                        FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.f4343q, this.f4331e, fragment);
                        fragmentStateManager2.m38434a(1);
                        fragmentStateManager2.m38421l();
                        fragment.f4226n = true;
                        fragmentStateManager2.m38421l();
                    }
                }
                this.f4331e.m38405a(fragmentManagerState.f4370b);
                BackStackState[] backStackStateArr = fragmentManagerState.f4371c;
                if (backStackStateArr != null) {
                    this.f4332f = new ArrayList<>(backStackStateArr.length);
                    int i = 0;
                    while (true) {
                        BackStackState[] backStackStateArr2 = fragmentManagerState.f4371c;
                        if (i >= backStackStateArr2.length) {
                            break;
                        }
                        BackStackRecord a = backStackStateArr2[i].m38852a(this);
                        if (m38535c(2)) {
                            Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + a.f4122v + "): " + a);
                            PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                            a.m38864a("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f4332f.add(a);
                        i++;
                    }
                } else {
                    this.f4332f = null;
                }
                this.f4337k.set(fragmentManagerState.f4372d);
                String str = fragmentManagerState.f4373e;
                if (str != null) {
                    this.f4349w = m38540b(str);
                    m38512j(this.f4349w);
                }
                ArrayList<String> arrayList = fragmentManagerState.f4374f;
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        Bundle bundle = fragmentManagerState.f4375g.get(i2);
                        bundle.setClassLoader(this.f4346t.m38628c().getClassLoader());
                        this.f4338l.put(arrayList.get(i2), bundle);
                    }
                }
                this.f4317E = new ArrayDeque<>(fragmentManagerState.f4376h);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    /* renamed from: a */
    public void m38566a(@NonNull FragmentHostCallback<?> fragmentHostCallback, @NonNull FragmentContainer fragmentContainer, @Nullable final Fragment fragment) {
        String str;
        if (this.f4346t == null) {
            this.f4346t = fragmentHostCallback;
            this.f4347u = fragmentContainer;
            this.f4348v = fragment;
            if (this.f4348v != null) {
                m38561a(new FragmentOnAttachListener() { // from class: androidx.fragment.app.FragmentManager.8
                    @Override // androidx.fragment.app.FragmentOnAttachListener
                    /* renamed from: a */
                    public void mo38440a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment2) {
                        fragment.m38764a(fragment2);
                    }
                });
            } else if (fragmentHostCallback instanceof FragmentOnAttachListener) {
                m38561a((FragmentOnAttachListener) fragmentHostCallback);
            }
            if (this.f4348v != null) {
                m38590R();
            }
            if (fragmentHostCallback instanceof OnBackPressedDispatcherOwner) {
                OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) fragmentHostCallback;
                this.f4335i = onBackPressedDispatcherOwner.getOnBackPressedDispatcher();
                Fragment fragment2 = onBackPressedDispatcherOwner;
                if (fragment != null) {
                    fragment2 = fragment;
                }
                this.f4335i.m42783a(fragment2, this.f4336j);
            }
            if (fragment != null) {
                this.f4327O = fragment.f4232t.m38510k(fragment);
            } else if (fragmentHostCallback instanceof ViewModelStoreOwner) {
                this.f4327O = FragmentManagerViewModel.m38450a(((ViewModelStoreOwner) fragmentHostCallback).getViewModelStore());
            } else {
                this.f4327O = new FragmentManagerViewModel(false);
            }
            this.f4327O.m38449a(m38598J());
            this.f4331e.m38409a(this.f4327O);
            FragmentHostCallback<?> fragmentHostCallback2 = this.f4346t;
            if (fragmentHostCallback2 instanceof ActivityResultRegistryOwner) {
                ActivityResultRegistry activityResultRegistry = ((ActivityResultRegistryOwner) fragmentHostCallback2).getActivityResultRegistry();
                if (fragment != null) {
                    str = fragment.f4219g + ":";
                } else {
                    str = "";
                }
                String str2 = "FragmentManager:" + str;
                this.f4314B = activityResultRegistry.m42765a(str2 + "StartActivityForResult", new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.9
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo38474a(ActivityResult activityResult) {
                        LaunchedFragmentInfo pollFirst = FragmentManager.this.f4317E.pollFirst();
                        if (pollFirst == null) {
                            Log.w("FragmentManager", "No Activities were started for result for " + this);
                            return;
                        }
                        String str3 = pollFirst.f4360a;
                        int i = pollFirst.f4361b;
                        Fragment d = FragmentManager.this.f4331e.m38395d(str3);
                        if (d == null) {
                            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str3);
                            return;
                        }
                        d.mo24938a(i, activityResult.m42775b(), activityResult.m42777a());
                    }
                });
                this.f4315C = activityResultRegistry.m42765a(str2 + "StartIntentSenderForResult", new FragmentIntentSenderContract(), new ActivityResultCallback<ActivityResult>() { // from class: androidx.fragment.app.FragmentManager.10
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo38474a(ActivityResult activityResult) {
                        LaunchedFragmentInfo pollFirst = FragmentManager.this.f4317E.pollFirst();
                        if (pollFirst == null) {
                            Log.w("FragmentManager", "No IntentSenders were started for " + this);
                            return;
                        }
                        String str3 = pollFirst.f4360a;
                        int i = pollFirst.f4361b;
                        Fragment d = FragmentManager.this.f4331e.m38395d(str3);
                        if (d == null) {
                            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                            return;
                        }
                        d.mo24938a(i, activityResult.m42775b(), activityResult.m42777a());
                    }
                });
                this.f4316D = activityResultRegistry.m42765a(str2 + "RequestPermissions", new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback<Map<String, Boolean>>() { // from class: androidx.fragment.app.FragmentManager.11
                    @SuppressLint({"SyntheticAccessor"})
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo38474a(Map<String, Boolean> map) {
                        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                        ArrayList arrayList = new ArrayList(map.values());
                        int[] iArr = new int[arrayList.size()];
                        for (int i = 0; i < arrayList.size(); i++) {
                            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                        }
                        LaunchedFragmentInfo pollFirst = FragmentManager.this.f4317E.pollFirst();
                        if (pollFirst == null) {
                            Log.w("FragmentManager", "No permissions were requested for " + this);
                            return;
                        }
                        String str3 = pollFirst.f4360a;
                        int i2 = pollFirst.f4361b;
                        Fragment d = FragmentManager.this.f4331e.m38395d(str3);
                        if (d == null) {
                            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str3);
                            return;
                        }
                        d.m38782a(i2, strArr, iArr);
                    }
                });
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    /* renamed from: a */
    public void m38572a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, @Nullable Bundle bundle) {
        if (this.f4314B != null) {
            this.f4317E.addLast(new LaunchedFragmentInfo(fragment.f4219g, i));
            if (!(intent == null || bundle == null)) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.f4314B.m42774a(intent);
            return;
        }
        this.f4346t.m38632a(fragment, intent, i, bundle);
    }

    /* renamed from: a */
    public void m38571a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @Nullable Intent intent, int i2, int i3, int i4, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent2;
        if (this.f4315C != null) {
            if (bundle != null) {
                if (intent == null) {
                    intent2 = new Intent();
                    intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                } else {
                    intent2 = intent;
                }
                if (m38535c(2)) {
                    Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
                }
                intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            } else {
                intent2 = intent;
            }
            IntentSenderRequest a = new IntentSenderRequest.Builder(intentSender).m42753a(intent2).m42754a(i3, i2).m42755a();
            this.f4317E.addLast(new LaunchedFragmentInfo(fragment.f4219g, i));
            if (m38535c(2)) {
                Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
            }
            this.f4315C.m42774a(a);
            return;
        }
        this.f4346t.m38631a(fragment, intentSender, i, intent, i2, i3, i4, bundle);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public final void m38588a(int i) {
        try {
            this.f4330d = true;
            this.f4331e.m38411a(i);
            m38586a(i, false);
            if (f4312b) {
                for (SpecialEffectsController specialEffectsController : m38521f()) {
                    specialEffectsController.m38301b();
                }
            }
            this.f4330d = false;
            m38525d(true);
        } catch (Throwable th) {
            this.f4330d = false;
            throw th;
        }
    }

    /* renamed from: a */
    public void m38550a(boolean z) {
        for (Fragment fragment : this.f4331e.m38396d()) {
            if (fragment != null) {
                fragment.m38728f(z);
            }
        }
    }

    /* renamed from: a */
    public void m38585a(@NonNull Configuration configuration) {
        for (Fragment fragment : this.f4331e.m38396d()) {
            if (fragment != null) {
                fragment.m38772a(configuration);
            }
        }
    }

    /* renamed from: a */
    public boolean m38580a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f4345s < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.f4331e.m38396d()) {
            if (fragment != null && m38498q(fragment) && fragment.m38753b(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f4333g != null) {
            for (int i = 0; i < this.f4333g.size(); i++) {
                Fragment fragment2 = this.f4333g.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.m38708ka();
                }
            }
        }
        this.f4333g = arrayList;
        return z;
    }

    /* renamed from: a */
    public boolean m38579a(@NonNull MenuItem menuItem) {
        if (this.f4345s < 1) {
            return false;
        }
        for (Fragment fragment : this.f4331e.m38396d()) {
            if (fragment != null && fragment.m38744c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m38581a(@NonNull Menu menu) {
        if (this.f4345s >= 1) {
            for (Fragment fragment : this.f4331e.m38396d()) {
                if (fragment != null) {
                    fragment.m38745c(menu);
                }
            }
        }
    }

    /* renamed from: a */
    public void m38569a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (!fragment.equals(m38540b(fragment.f4219g)) || !(fragment.f4233u == null || fragment.f4232t == this)) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        fragment.f4205S = state;
    }

    /* renamed from: a */
    public void m38564a(@NonNull FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z) {
        this.f4343q.m38619a(fragmentLifecycleCallbacks, z);
    }

    /* renamed from: a */
    public void m38565a(@NonNull FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        this.f4343q.m38620a(fragmentLifecycleCallbacks);
    }

    /* renamed from: a */
    public void m38561a(@NonNull FragmentOnAttachListener fragmentOnAttachListener) {
        this.f4344r.add(fragmentOnAttachListener);
    }
}
