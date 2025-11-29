package tencent.p768y0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p052b1.AbstractC0987r;
import tencent.p052b1.C0988s;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.ViewModel;
import tencent.p052b1.ViewModelProvider;
import tencent.p052b1.ViewModelStore;
import tencent.p052b1.ViewModelStoreOwner;
import tencent.p146e.Cancellable;
import tencent.p146e.OnBackPressedCallback;
import tencent.p146e.OnBackPressedDispatcherOwner;
import tencent.p209g.ActivityResult;
import tencent.p209g.ActivityResultCallback;
import tencent.p209g.ActivityResultLauncher;
import tencent.p209g.ActivityResultRegistry;
import tencent.p209g.ActivityResultRegistryOwner;
import tencent.p209g.IntentSenderRequest;
import tencent.p240h.ActivityResultContract;
import tencent.p240h.ActivityResultContracts;
import tencent.p240h.C2218c;
import tencent.p334k0.CancellationSignal;
import tencent.p583s1.outline;

/* renamed from: tencent.y0.b0 */
/* loaded from: classes.dex */
public abstract class FragmentManager {

    /* renamed from: A */
    public boolean f25831A;

    /* renamed from: B */
    public boolean f25832B;

    /* renamed from: C */
    public boolean f25833C;

    /* renamed from: D */
    public boolean f25834D;

    /* renamed from: E */
    public boolean f25835E;

    /* renamed from: F */
    public ArrayList<BackStackRecord> f25836F;

    /* renamed from: G */
    public ArrayList<Boolean> f25837G;

    /* renamed from: H */
    public ArrayList<Fragment> f25838H;

    /* renamed from: I */
    public ArrayList<C6867o> f25839I;

    /* renamed from: J */
    public FragmentManagerViewModel f25840J;

    /* renamed from: b */
    public boolean f25843b;

    /* renamed from: d */
    public ArrayList<BackStackRecord> f25845d;

    /* renamed from: e */
    public ArrayList<Fragment> f25846e;

    /* renamed from: g */
    public OnBackPressedDispatcher f25848g;

    /* renamed from: q */
    public FragmentHostCallback<?> f25858q;

    /* renamed from: r */
    public FragmentContainer f25859r;

    /* renamed from: s */
    public Fragment f25860s;

    /* renamed from: t */
    public Fragment f25861t;

    /* renamed from: w */
    public ActivityResultLauncher<Intent> f25864w;

    /* renamed from: x */
    public ActivityResultLauncher<IntentSenderRequest> f25865x;

    /* renamed from: y */
    public ActivityResultLauncher<String[]> f25866y;

    /* renamed from: a */
    public final ArrayList<AbstractC6865m> f25842a = new ArrayList<>();

    /* renamed from: c */
    public final FragmentStore f25844c = new FragmentStore();

    /* renamed from: f */
    public final FragmentLayoutInflaterFactory f25847f = new FragmentLayoutInflaterFactory(this);

    /* renamed from: h */
    public final OnBackPressedCallback f25849h = new C6854c(false);

    /* renamed from: i */
    public final AtomicInteger f25850i = new AtomicInteger();

    /* renamed from: j */
    public final Map<String, Bundle> f25851j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k */
    public final Map<String, Object> f25852k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l */
    public Map<Fragment, HashSet<CancellationSignal>> f25853l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m */
    public final C6906q0.AbstractC6907a f25854m = new C6855d();

    /* renamed from: n */
    public final FragmentLifecycleCallbacksDispatcher f25855n = new FragmentLifecycleCallbacksDispatcher(this);

    /* renamed from: o */
    public final CopyOnWriteArrayList<FragmentOnAttachListener> f25856o = new CopyOnWriteArrayList<>();

    /* renamed from: p */
    public int f25857p = -1;

    /* renamed from: u */
    public FragmentFactory f25862u = new C6856e();

    /* renamed from: v */
    public SpecialEffectsControllerFactory f25863v = new C6857f(this);

    /* renamed from: z */
    public ArrayDeque<C6863l> f25867z = new ArrayDeque<>();

    /* renamed from: K */
    public Runnable f25841K = new RunnableC6858g();

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$a */
    /* loaded from: classes.dex */
    public class C6852a implements ActivityResultCallback<ActivityResult> {
        public C6852a() {
        }

        @Override // tencent.p209g.ActivityResultCallback
        /* renamed from: a */
        public void mo1024a(ActivityResult aVar) {
            ActivityResult aVar2 = aVar;
            C6863l pollFirst = FragmentManager.this.f25867z.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = pollFirst.f25869a;
            int i = pollFirst.f25870b;
            Fragment e = FragmentManager.this.f25844c.m986e(str);
            if (e == null) {
                Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                return;
            }
            e.mo921a0(i, aVar2.f9466a, aVar2.f9467b);
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$b */
    /* loaded from: classes.dex */
    public class C6853b implements ActivityResultCallback<Map<String, Boolean>> {
        public C6853b() {
        }

        @Override // tencent.p209g.ActivityResultCallback
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: a */
        public void mo1024a(Map<String, Boolean> map) {
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            C6863l pollFirst = FragmentManager.this.f25867z.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = pollFirst.f25869a;
            Fragment e = FragmentManager.this.f25844c.m986e(str);
            if (e == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                return;
            }
            e.m897y0();
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$c */
    /* loaded from: classes.dex */
    public class C6854c extends OnBackPressedCallback {
        public C6854c(boolean z) {
            super(z);
        }

        @Override // tencent.p146e.OnBackPressedCallback
        /* renamed from: a */
        public void mo1027a() {
            FragmentManager b0Var = FragmentManager.this;
            b0Var.m1089C(true);
            if (b0Var.f25849h.f8108a) {
                b0Var.m1068X();
            } else {
                b0Var.f25848g.m12547a();
            }
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$d */
    /* loaded from: classes.dex */
    public class C6855d implements C6906q0.AbstractC6907a {
        public C6855d() {
        }

        /* renamed from: a */
        public void m1026a(Fragment mVar, CancellationSignal aVar) {
            boolean z;
            synchronized (aVar) {
                z = aVar.f12329a;
            }
            if (!z) {
                FragmentManager b0Var = FragmentManager.this;
                HashSet<CancellationSignal> hashSet = b0Var.f25853l.get(mVar);
                if (hashSet != null && hashSet.remove(aVar) && hashSet.isEmpty()) {
                    b0Var.f25853l.remove(mVar);
                    if (mVar.f26005a < 5) {
                        b0Var.m1049i(mVar);
                        b0Var.m1070V(mVar, b0Var.f25857p);
                    }
                }
            }
        }

        /* renamed from: b */
        public void m1025b(Fragment mVar, CancellationSignal aVar) {
            FragmentManager b0Var = FragmentManager.this;
            if (b0Var.f25853l.get(mVar) == null) {
                b0Var.f25853l.put(mVar, new HashSet<>());
            }
            b0Var.f25853l.get(mVar).add(aVar);
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$e */
    /* loaded from: classes.dex */
    public class C6856e extends FragmentFactory {
        public C6856e() {
        }

        @Override // tencent.p768y0.FragmentFactory
        /* renamed from: a */
        public Fragment mo834a(ClassLoader classLoader, String str) {
            FragmentHostCallback<?> yVar = FragmentManager.this.f25858q;
            Context context = yVar.f26165b;
            Objects.requireNonNull(yVar);
            Object obj = Fragment.f25988d0;
            try {
                return FragmentFactory.m832c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e) {
                throw new Fragment.C6894c(outline.m3661E("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
            } catch (InstantiationException e2) {
                throw new Fragment.C6894c(outline.m3661E("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
            } catch (NoSuchMethodException e3) {
                throw new Fragment.C6894c(outline.m3661E("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
            } catch (InvocationTargetException e4) {
                throw new Fragment.C6894c(outline.m3661E("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
            }
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$f */
    /* loaded from: classes.dex */
    public class C6857f implements SpecialEffectsControllerFactory {
        public C6857f(FragmentManager b0Var) {
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$g */
    /* loaded from: classes.dex */
    public class RunnableC6858g implements Runnable {
        public RunnableC6858g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.m1089C(true);
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$h */
    /* loaded from: classes.dex */
    public class C6859h implements FragmentOnAttachListener {

        /* renamed from: a */
        public final /* synthetic */ Fragment f25868a;

        public C6859h(FragmentManager b0Var, Fragment mVar) {
            this.f25868a = mVar;
        }

        @Override // tencent.p768y0.FragmentOnAttachListener
        /* renamed from: a */
        public void mo888a(FragmentManager b0Var, Fragment mVar) {
            this.f25868a.m918d0();
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$i */
    /* loaded from: classes.dex */
    public class C6860i implements ActivityResultCallback<ActivityResult> {
        public C6860i() {
        }

        @Override // tencent.p209g.ActivityResultCallback
        /* renamed from: a */
        public void mo1024a(ActivityResult aVar) {
            ActivityResult aVar2 = aVar;
            C6863l pollFirst = FragmentManager.this.f25867z.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = pollFirst.f25869a;
            int i = pollFirst.f25870b;
            Fragment e = FragmentManager.this.f25844c.m986e(str);
            if (e == null) {
                Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
                return;
            }
            e.mo921a0(i, aVar2.f9466a, aVar2.f9467b);
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$j */
    /* loaded from: classes.dex */
    public static class C6861j extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
        @Override // tencent.p240h.ActivityResultContract
        /* renamed from: a */
        public Intent mo1023a(Context context, IntentSenderRequest fVar) {
            Bundle bundleExtra;
            IntentSenderRequest fVar2 = fVar;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = fVar2.f9482b;
            if (!(intent2 == null || (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) == null)) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    fVar2 = new IntentSenderRequest(fVar2.f9481a, null, fVar2.f9483c, fVar2.f9484d);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", fVar2);
            if (FragmentManager.m1076P(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // tencent.p240h.ActivityResultContract
        /* renamed from: c */
        public ActivityResult mo1022c(int i, Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$k */
    /* loaded from: classes.dex */
    public static abstract class AbstractC6862k {
        @Deprecated
        public void onFragmentActivityCreated(FragmentManager b0Var, Fragment mVar, Bundle bundle) {
        }

        public void onFragmentAttached(FragmentManager b0Var, Fragment mVar, Context context) {
        }

        public void onFragmentCreated(FragmentManager b0Var, Fragment mVar, Bundle bundle) {
        }

        public void onFragmentDestroyed(FragmentManager b0Var, Fragment mVar) {
        }

        public void onFragmentDetached(FragmentManager b0Var, Fragment mVar) {
        }

        public void onFragmentPaused(FragmentManager b0Var, Fragment mVar) {
        }

        public void onFragmentPreAttached(FragmentManager b0Var, Fragment mVar, Context context) {
        }

        public void onFragmentPreCreated(FragmentManager b0Var, Fragment mVar, Bundle bundle) {
        }

        public void onFragmentResumed(FragmentManager b0Var, Fragment mVar) {
        }

        public void onFragmentSaveInstanceState(FragmentManager b0Var, Fragment mVar, Bundle bundle) {
        }

        public void onFragmentStarted(FragmentManager b0Var, Fragment mVar) {
        }

        public void onFragmentStopped(FragmentManager b0Var, Fragment mVar) {
        }

        public abstract void onFragmentViewCreated(FragmentManager b0Var, Fragment mVar, View view, Bundle bundle);

        public void onFragmentViewDestroyed(FragmentManager b0Var, Fragment mVar) {
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$m */
    /* loaded from: classes.dex */
    public interface AbstractC6865m {
        /* renamed from: a */
        boolean mo1021a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$n */
    /* loaded from: classes.dex */
    public class C6866n implements AbstractC6865m {

        /* renamed from: a */
        public final int f25871a;

        /* renamed from: b */
        public final int f25872b;

        public C6866n(String str, int i, int i2) {
            this.f25871a = i;
            this.f25872b = i2;
        }

        @Override // tencent.p768y0.FragmentManager.AbstractC6865m
        /* renamed from: a */
        public boolean mo1021a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment mVar = FragmentManager.this.f25861t;
            if (mVar == null || this.f25871a >= 0 || !mVar.m970A().m1068X()) {
                return FragmentManager.this.m1067Y(arrayList, arrayList2, null, this.f25871a, this.f25872b);
            }
            return false;
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: tencent.y0.b0$o */
    /* loaded from: classes.dex */
    public static class C6867o implements Fragment.AbstractC6896e {

        /* renamed from: a */
        public final boolean f25873a;

        /* renamed from: b */
        public final BackStackRecord f25874b;

        /* renamed from: c */
        public int f25875c;

        /* renamed from: a */
        public void m1020a() {
            boolean z = this.f25875c > 0;
            for (Fragment mVar : this.f25874b.f25810p.m1079M()) {
                mVar.m930U0(null);
                if (z && mVar.m925X()) {
                    mVar.m924X0();
                }
            }
            BackStackRecord aVar = this.f25874b;
            aVar.f25810p.m1053g(aVar, this.f25873a, !z, true);
        }
    }

    /* renamed from: P */
    public static boolean m1076P(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    /* renamed from: A */
    public void m1091A(AbstractC6865m mVar, boolean z) {
        if (!z) {
            if (this.f25858q == null) {
                if (this.f25834D) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (m1072T()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f25842a) {
            if (this.f25858q != null) {
                this.f25842a.add(mVar);
                m1058d0();
            } else if (!z) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    /* renamed from: B */
    public final void m1090B(boolean z) {
        if (this.f25843b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f25858q == null) {
            if (this.f25834D) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() != this.f25858q.f26166c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        } else if (z || !m1072T()) {
            if (this.f25836F == null) {
                this.f25836F = new ArrayList<>();
                this.f25837G = new ArrayList<>();
            }
            this.f25843b = true;
            try {
                m1086F(null, null);
            } finally {
                this.f25843b = false;
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: C */
    public boolean m1089C(boolean z) {
        boolean z2;
        m1090B(z);
        boolean z3 = false;
        while (true) {
            ArrayList<BackStackRecord> arrayList = this.f25836F;
            ArrayList<Boolean> arrayList2 = this.f25837G;
            synchronized (this.f25842a) {
                if (this.f25842a.isEmpty()) {
                    z2 = false;
                } else {
                    int size = this.f25842a.size();
                    z2 = false;
                    for (int i = 0; i < size; i++) {
                        z2 |= this.f25842a.get(i).mo1021a(arrayList, arrayList2);
                    }
                    this.f25842a.clear();
                    this.f25858q.f26166c.removeCallbacks(this.f25841K);
                }
            }
            if (z2) {
                this.f25843b = true;
                try {
                    m1064a0(this.f25836F, this.f25837G);
                    m1057e();
                    z3 = true;
                } catch (Throwable th) {
                    m1057e();
                    throw th;
                }
            } else {
                m1042l0();
                m1030x();
                this.f25844c.m989b();
                return z3;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: D */
    public void m1088D(AbstractC6865m mVar, boolean z) {
        if (!z || (this.f25858q != null && !this.f25834D)) {
            m1090B(z);
            ((BackStackRecord) mVar).mo1021a(this.f25836F, this.f25837G);
            this.f25843b = true;
            try {
                m1064a0(this.f25836F, this.f25837G);
                m1057e();
                m1042l0();
                m1030x();
                this.f25844c.m989b();
            } catch (Throwable th) {
                m1057e();
                throw th;
            }
        }
    }

    /* renamed from: E */
    public final void m1087E(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        ViewGroup viewGroup;
        int i3;
        int i4;
        ArrayList<Boolean> arrayList3 = arrayList2;
        boolean z = arrayList.get(i).f25957o;
        ArrayList<Fragment> arrayList4 = this.f25838H;
        if (arrayList4 == null) {
            this.f25838H = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.f25838H.addAll(this.f25844c.m982i());
        Fragment mVar = this.f25861t;
        int i5 = i;
        boolean z2 = false;
        while (true) {
            int i6 = 1;
            if (i5 < i2) {
                BackStackRecord aVar = arrayList.get(i5);
                int i7 = 3;
                if (!arrayList3.get(i5).booleanValue()) {
                    ArrayList<Fragment> arrayList5 = this.f25838H;
                    int i8 = 0;
                    while (i8 < aVar.f25943a.size()) {
                        FragmentTransaction.C6884a aVar2 = aVar.f25943a.get(i8);
                        int i9 = aVar2.f25958a;
                        if (i9 == i6) {
                            i3 = i6;
                        } else if (i9 != 2) {
                            if (i9 == i7 || i9 == 6) {
                                arrayList5.remove(aVar2.f25959b);
                                Fragment mVar2 = aVar2.f25959b;
                                if (mVar2 == mVar) {
                                    aVar.f25943a.add(i8, new FragmentTransaction.C6884a(9, mVar2));
                                    i8++;
                                    i3 = 1;
                                    mVar = null;
                                    i8 += i3;
                                    i6 = i3;
                                    i7 = 3;
                                }
                            } else if (i9 == 7) {
                                i3 = 1;
                            } else if (i9 == 8) {
                                aVar.f25943a.add(i8, new FragmentTransaction.C6884a(9, mVar));
                                i8++;
                                mVar = aVar2.f25959b;
                            }
                            i3 = 1;
                            i8 += i3;
                            i6 = i3;
                            i7 = 3;
                        } else {
                            Fragment mVar3 = aVar2.f25959b;
                            int i10 = mVar3.f26030w;
                            int size = arrayList5.size() - 1;
                            boolean z3 = false;
                            while (size >= 0) {
                                Fragment mVar4 = arrayList5.get(size);
                                if (mVar4.f26030w != i10) {
                                    i4 = i10;
                                } else if (mVar4 == mVar3) {
                                    i4 = i10;
                                    z3 = true;
                                } else {
                                    if (mVar4 == mVar) {
                                        i4 = i10;
                                        aVar.f25943a.add(i8, new FragmentTransaction.C6884a(9, mVar4));
                                        i8++;
                                        mVar = null;
                                    } else {
                                        i4 = i10;
                                    }
                                    FragmentTransaction.C6884a aVar3 = new FragmentTransaction.C6884a(3, mVar4);
                                    aVar3.f25960c = aVar2.f25960c;
                                    aVar3.f25962e = aVar2.f25962e;
                                    aVar3.f25961d = aVar2.f25961d;
                                    aVar3.f25963f = aVar2.f25963f;
                                    aVar.f25943a.add(i8, aVar3);
                                    arrayList5.remove(mVar4);
                                    i8++;
                                }
                                size--;
                                i10 = i4;
                            }
                            if (z3) {
                                aVar.f25943a.remove(i8);
                                i8--;
                                i3 = 1;
                                i8 += i3;
                                i6 = i3;
                                i7 = 3;
                            } else {
                                i3 = 1;
                                aVar2.f25958a = 1;
                                arrayList5.add(mVar3);
                                i8 += i3;
                                i6 = i3;
                                i7 = 3;
                            }
                        }
                        arrayList5.add(aVar2.f25959b);
                        i8 += i3;
                        i6 = i3;
                        i7 = 3;
                    }
                } else {
                    int i11 = 1;
                    ArrayList<Fragment> arrayList6 = this.f25838H;
                    int size2 = aVar.f25943a.size() - 1;
                    while (size2 >= 0) {
                        FragmentTransaction.C6884a aVar4 = aVar.f25943a.get(size2);
                        int i12 = aVar4.f25958a;
                        if (i12 != i11) {
                            if (i12 != 3) {
                                switch (i12) {
                                    case 8:
                                        mVar = null;
                                        break;
                                    case 9:
                                        mVar = aVar4.f25959b;
                                        break;
                                    case 10:
                                        aVar4.f25965h = aVar4.f25964g;
                                        break;
                                }
                                size2--;
                                i11 = 1;
                            }
                            arrayList6.add(aVar4.f25959b);
                            size2--;
                            i11 = 1;
                        }
                        arrayList6.remove(aVar4.f25959b);
                        size2--;
                        i11 = 1;
                    }
                }
                z2 = z2 || aVar.f25949g;
                i5++;
                arrayList3 = arrayList2;
            } else {
                this.f25838H.clear();
                if (!z && this.f25857p >= 1) {
                    for (int i13 = i; i13 < i2; i13++) {
                        Iterator<FragmentTransaction.C6884a> it = arrayList.get(i13).f25943a.iterator();
                        while (it.hasNext()) {
                            Fragment mVar5 = it.next().f25959b;
                            if (!(mVar5 == null || mVar5.f26025r == null)) {
                                this.f25844c.m981j(m1051h(mVar5));
                            }
                        }
                    }
                }
                int i14 = i;
                while (i14 < i2) {
                    BackStackRecord aVar5 = arrayList.get(i14);
                    if (arrayList2.get(i14).booleanValue()) {
                        aVar5.m1115e(-1);
                        aVar5.m1110j(i14 == i2 + (-1));
                    } else {
                        aVar5.m1115e(1);
                        aVar5.m1111i();
                    }
                    i14++;
                }
                boolean booleanValue = arrayList2.get(i2 - 1).booleanValue();
                for (int i15 = i; i15 < i2; i15++) {
                    BackStackRecord aVar6 = arrayList.get(i15);
                    if (booleanValue) {
                        for (int size3 = aVar6.f25943a.size() - 1; size3 >= 0; size3--) {
                            Fragment mVar6 = aVar6.f25943a.get(size3).f25959b;
                            if (mVar6 != null) {
                                m1051h(mVar6).m998k();
                            }
                        }
                    } else {
                        Iterator<FragmentTransaction.C6884a> it2 = aVar6.f25943a.iterator();
                        while (it2.hasNext()) {
                            Fragment mVar7 = it2.next().f25959b;
                            if (mVar7 != null) {
                                m1051h(mVar7).m998k();
                            }
                        }
                    }
                }
                m1071U(this.f25857p, true);
                HashSet hashSet = new HashSet();
                for (int i16 = i; i16 < i2; i16++) {
                    Iterator<FragmentTransaction.C6884a> it3 = arrayList.get(i16).f25943a.iterator();
                    while (it3.hasNext()) {
                        Fragment mVar8 = it3.next().f25959b;
                        if (!(mVar8 == null || (viewGroup = mVar8.f25993O) == null)) {
                            hashSet.add(SpecialEffectsController.m825g(viewGroup, m1078N()));
                        }
                    }
                }
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    SpecialEffectsController x0Var = (SpecialEffectsController) it4.next();
                    x0Var.f26143d = booleanValue;
                    x0Var.m824h();
                    x0Var.m829c();
                }
                for (int i17 = i; i17 < i2; i17++) {
                    BackStackRecord aVar7 = arrayList.get(i17);
                    if (arrayList2.get(i17).booleanValue() && aVar7.f25812r >= 0) {
                        aVar7.f25812r = -1;
                    }
                    Objects.requireNonNull(aVar7);
                }
                return;
            }
        }
    }

    /* renamed from: F */
    public final void m1086F(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<C6867o> arrayList3 = this.f25839I;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C6867o oVar = this.f25839I.get(i);
            if (arrayList == null || oVar.f25873a || (indexOf2 = arrayList.indexOf(oVar.f25874b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf2).booleanValue()) {
                if ((oVar.f25875c == 0) || (arrayList != null && oVar.f25874b.m1108l(arrayList, 0, arrayList.size()))) {
                    this.f25839I.remove(i);
                    i--;
                    size--;
                    if (arrayList == null || oVar.f25873a || (indexOf = arrayList.indexOf(oVar.f25874b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf).booleanValue()) {
                        oVar.m1020a();
                    } else {
                        BackStackRecord aVar = oVar.f25874b;
                        aVar.f25810p.m1053g(aVar, oVar.f25873a, false, false);
                    }
                }
            } else {
                this.f25839I.remove(i);
                i--;
                size--;
                BackStackRecord aVar2 = oVar.f25874b;
                aVar2.f25810p.m1053g(aVar2, oVar.f25873a, false, false);
            }
            i++;
        }
    }

    /* renamed from: G */
    public Fragment m1085G(String str) {
        return this.f25844c.m987d(str);
    }

    /* renamed from: H */
    public Fragment m1084H(int i) {
        FragmentStore i0Var = this.f25844c;
        int size = i0Var.f25939a.size();
        while (true) {
            size--;
            if (size >= 0) {
                Fragment mVar = i0Var.f25939a.get(size);
                if (mVar != null && mVar.f26029v == i) {
                    return mVar;
                }
            } else {
                for (FragmentStateManager h0Var : i0Var.f25940b.values()) {
                    if (h0Var != null) {
                        Fragment mVar2 = h0Var.f25932c;
                        if (mVar2.f26029v == i) {
                            return mVar2;
                        }
                    }
                }
                return null;
            }
        }
    }

    /* renamed from: I */
    public Fragment m1083I(String str) {
        FragmentStore i0Var = this.f25844c;
        Objects.requireNonNull(i0Var);
        int size = i0Var.f25939a.size();
        while (true) {
            size--;
            if (size >= 0) {
                Fragment mVar = i0Var.f25939a.get(size);
                if (mVar != null && str.equals(mVar.f26031x)) {
                    return mVar;
                }
            } else {
                for (FragmentStateManager h0Var : i0Var.f25940b.values()) {
                    if (h0Var != null) {
                        Fragment mVar2 = h0Var.f25932c;
                        if (str.equals(mVar2.f26031x)) {
                            return mVar2;
                        }
                    }
                }
                return null;
            }
        }
    }

    /* renamed from: J */
    public final void m1082J() {
        Iterator it = ((HashSet) m1055f()).iterator();
        while (it.hasNext()) {
            SpecialEffectsController x0Var = (SpecialEffectsController) it.next();
            if (x0Var.f26144e) {
                x0Var.f26144e = false;
                x0Var.m829c();
            }
        }
    }

    /* renamed from: K */
    public final ViewGroup m1081K(Fragment mVar) {
        ViewGroup viewGroup = mVar.f25993O;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (mVar.f26030w > 0 && this.f25859r.mo842c()) {
            View b = this.f25859r.mo843b(mVar.f26030w);
            if (b instanceof ViewGroup) {
                return (ViewGroup) b;
            }
        }
        return null;
    }

    /* renamed from: L */
    public FragmentFactory m1080L() {
        Fragment mVar = this.f25860s;
        if (mVar != null) {
            return mVar.f26025r.m1080L();
        }
        return this.f25862u;
    }

    /* renamed from: M */
    public List<Fragment> m1079M() {
        return this.f25844c.m982i();
    }

    /* renamed from: N */
    public SpecialEffectsControllerFactory m1078N() {
        Fragment mVar = this.f25860s;
        if (mVar != null) {
            return mVar.f26025r.m1078N();
        }
        return this.f25863v;
    }

    /* renamed from: O */
    public void m1077O(Fragment mVar) {
        if (m1076P(2)) {
            Log.v("FragmentManager", "hide: " + mVar);
        }
        if (!mVar.f26032y) {
            mVar.f26032y = true;
            mVar.f25998T = true ^ mVar.f25998T;
            m1050h0(mVar);
        }
    }

    /* renamed from: Q */
    public final boolean m1075Q(Fragment mVar) {
        boolean z;
        if (mVar.f25990B && mVar.f25991C) {
            return true;
        }
        FragmentManager b0Var = mVar.f26027t;
        Iterator it = ((ArrayList) b0Var.f25844c.m984g()).iterator();
        boolean z2 = false;
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Fragment mVar2 = (Fragment) it.next();
            if (mVar2 != null) {
                z2 = b0Var.m1075Q(mVar2);
                continue;
            }
            if (z2) {
                z = true;
                break;
            }
        }
        return z;
    }

    /* renamed from: R */
    public boolean m1074R(Fragment mVar) {
        FragmentManager b0Var;
        if (mVar == null) {
            return true;
        }
        return mVar.f25991C && ((b0Var = mVar.f26025r) == null || b0Var.m1074R(mVar.f26028u));
    }

    /* renamed from: S */
    public boolean m1073S(Fragment mVar) {
        if (mVar == null) {
            return true;
        }
        FragmentManager b0Var = mVar.f26025r;
        return mVar.equals(b0Var.f25861t) && m1073S(b0Var.f25860s);
    }

    /* renamed from: T */
    public boolean m1072T() {
        return this.f25832B || this.f25833C;
    }

    /* renamed from: U */
    public void m1071U(int i, boolean z) {
        FragmentHostCallback<?> yVar;
        if (this.f25858q == null && i != -1) {
            throw new IllegalStateException("No activity");
        } else if (z || i != this.f25857p) {
            this.f25857p = i;
            FragmentStore i0Var = this.f25844c;
            Iterator<Fragment> it = i0Var.f25939a.iterator();
            while (it.hasNext()) {
                FragmentStateManager h0Var = i0Var.f25940b.get(it.next().f26012e);
                if (h0Var != null) {
                    h0Var.m998k();
                }
            }
            Iterator<FragmentStateManager> it2 = i0Var.f25940b.values().iterator();
            while (true) {
                boolean z2 = false;
                if (!it2.hasNext()) {
                    break;
                }
                FragmentStateManager next = it2.next();
                if (next != null) {
                    next.m998k();
                    Fragment mVar = next.f25932c;
                    if (mVar.f26019l && !mVar.m927W()) {
                        z2 = true;
                    }
                    if (z2) {
                        i0Var.m980k(next);
                    }
                }
            }
            m1046j0();
            if (this.f25831A && (yVar = this.f25858q) != null && this.f25857p == 7) {
                yVar.mo810l();
                this.f25831A = false;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
        if (r1 != 5) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a8  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1070V(tencent.p768y0.Fragment r17, int r18) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p768y0.FragmentManager.m1070V(tencent.y0.m, int):void");
    }

    /* renamed from: W */
    public void m1069W() {
        if (this.f25858q != null) {
            this.f25832B = false;
            this.f25833C = false;
            this.f25840J.f25906g = false;
            for (Fragment mVar : this.f25844c.m982i()) {
                if (mVar != null) {
                    mVar.f26027t.m1069W();
                }
            }
        }
    }

    /* renamed from: X */
    public boolean m1068X() {
        m1089C(false);
        m1090B(true);
        Fragment mVar = this.f25861t;
        if (mVar != null && mVar.m970A().m1068X()) {
            return true;
        }
        boolean Y = m1067Y(this.f25836F, this.f25837G, null, -1, 0);
        if (Y) {
            this.f25843b = true;
            try {
                m1064a0(this.f25836F, this.f25837G);
            } finally {
                m1057e();
            }
        }
        m1042l0();
        m1030x();
        this.f25844c.m989b();
        return Y;
    }

    /* renamed from: Y */
    public boolean m1067Y(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        ArrayList<BackStackRecord> arrayList3 = this.f25845d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f25845d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            int i3 = -1;
            if (str != null || i >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    BackStackRecord aVar = this.f25845d.get(size2);
                    if ((str != null && str.equals(aVar.f25950h)) || (i >= 0 && i == aVar.f25812r)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        BackStackRecord aVar2 = this.f25845d.get(size2);
                        if (str == null || !str.equals(aVar2.f25950h)) {
                            if (i < 0 || i != aVar2.f25812r) {
                                break;
                            }
                        }
                    }
                }
                i3 = size2;
            }
            if (i3 == this.f25845d.size() - 1) {
                return false;
            }
            for (int size3 = this.f25845d.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.f25845d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    /* renamed from: Z */
    public void m1066Z(Fragment mVar) {
        if (m1076P(2)) {
            Log.v("FragmentManager", "remove: " + mVar + " nesting=" + mVar.f26024q);
        }
        boolean z = !mVar.m927W();
        if (!mVar.f26033z || z) {
            this.f25844c.m979l(mVar);
            if (m1075Q(mVar)) {
                this.f25831A = true;
            }
            mVar.f26019l = true;
            m1050h0(mVar);
        }
    }

    /* renamed from: a */
    public FragmentStateManager m1065a(Fragment mVar) {
        if (m1076P(2)) {
            Log.v("FragmentManager", "add: " + mVar);
        }
        FragmentStateManager h = m1051h(mVar);
        mVar.f26025r = this;
        this.f25844c.m981j(h);
        if (!mVar.f26033z) {
            this.f25844c.m990a(mVar);
            mVar.f26019l = false;
            if (mVar.f25994P == null) {
                mVar.f25998T = false;
            }
            if (m1075Q(mVar)) {
                this.f25831A = true;
            }
        }
        return h;
    }

    /* renamed from: a0 */
    public final void m1064a0(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                m1086F(arrayList, arrayList2);
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!arrayList.get(i).f25957o) {
                        if (i2 != i) {
                            m1087E(arrayList, arrayList2, i2, i);
                        }
                        i2 = i + 1;
                        if (arrayList2.get(i).booleanValue()) {
                            while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f25957o) {
                                i2++;
                            }
                        }
                        m1087E(arrayList, arrayList2, i, i2);
                        i = i2 - 1;
                    }
                    i++;
                }
                if (i2 != size) {
                    m1087E(arrayList, arrayList2, i2, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    /* renamed from: b */
    public void m1063b(FragmentHostCallback<?> yVar, FragmentContainer vVar, Fragment mVar) {
        if (this.f25858q == null) {
            this.f25858q = yVar;
            this.f25859r = vVar;
            this.f25860s = mVar;
            if (mVar != null) {
                this.f25856o.add(new C6859h(this, mVar));
            } else if (yVar instanceof FragmentOnAttachListener) {
                this.f25856o.add((FragmentOnAttachListener) yVar);
            }
            if (this.f25860s != null) {
                m1042l0();
            }
            if (yVar instanceof OnBackPressedDispatcherOwner) {
                OnBackPressedDispatcherOwner eVar = (OnBackPressedDispatcherOwner) yVar;
                OnBackPressedDispatcher g = eVar.mo887g();
                this.f25848g = g;
                Fragment mVar2 = eVar;
                if (mVar != null) {
                    mVar2 = mVar;
                }
                OnBackPressedCallback dVar = this.f25849h;
                Objects.requireNonNull(g);
                Lifecycle e = mVar2.mo839e();
                if (((LifecycleRegistry) e).f5703b != Lifecycle.EnumC0984b.DESTROYED) {
                    dVar.f8109b.add(new OnBackPressedDispatcher.LifecycleOnBackPressedCancellable(e, dVar));
                }
            }
            if (mVar != null) {
                FragmentManagerViewModel e0Var = mVar.f26025r.f25840J;
                FragmentManagerViewModel e0Var2 = e0Var.f25902c.get(mVar.f26012e);
                if (e0Var2 == null) {
                    e0Var2 = new FragmentManagerViewModel(e0Var.f25904e);
                    e0Var.f25902c.put(mVar.f26012e, e0Var2);
                }
                this.f25840J = e0Var2;
            } else if (yVar instanceof ViewModelStoreOwner) {
                ViewModelStore s = ((ViewModelStoreOwner) yVar).mo837s();
                ViewModelProvider qVar = FragmentManagerViewModel.f25900h;
                String canonicalName = FragmentManagerViewModel.class.getCanonicalName();
                if (canonicalName != null) {
                    String D = outline.m3662D("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
                    ViewModel pVar = s.f5715a.get(D);
                    if (!FragmentManagerViewModel.class.isInstance(pVar)) {
                        pVar = qVar instanceof AbstractC0987r ? ((AbstractC0987r) qVar).m9796a(D, FragmentManagerViewModel.class) : ((FragmentManagerViewModel.C6875a) qVar).m1009a(FragmentManagerViewModel.class);
                        ViewModel put = s.f5715a.put(D, pVar);
                        if (put != null) {
                            put.mo1012a();
                        }
                    } else if (qVar instanceof C0988s) {
                        C0988s sVar = (C0988s) qVar;
                    }
                    this.f25840J = (FragmentManagerViewModel) pVar;
                } else {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
            } else {
                this.f25840J = new FragmentManagerViewModel(false);
            }
            this.f25840J.f25906g = m1072T();
            this.f25844c.f25941c = this.f25840J;
            FragmentHostCallback<?> yVar2 = this.f25858q;
            if (yVar2 instanceof ActivityResultRegistryOwner) {
                ActivityResultRegistry i = ((ActivityResultRegistryOwner) yVar2).mo886i();
                String D2 = outline.m3662D("FragmentManager:", mVar != null ? outline.m3653M(new StringBuilder(), mVar.f26012e, ":") : "");
                this.f25864w = i.m8526b(outline.m3662D(D2, "StartActivityForResult"), new C2218c(), new C6860i());
                this.f25865x = i.m8526b(outline.m3662D(D2, "StartIntentSenderForResult"), new C6861j(), new C6852a());
                this.f25866y = i.m8526b(outline.m3662D(D2, "RequestPermissions"), new ActivityResultContracts(), new C6853b());
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    /* renamed from: b0 */
    public void m1062b0(Parcelable parcelable) {
        FragmentStateManager h0Var;
        if (parcelable != null) {
            FragmentManagerState d0Var = (FragmentManagerState) parcelable;
            if (d0Var.f25891a != null) {
                this.f25844c.f25940b.clear();
                Iterator<FragmentState> it = d0Var.f25891a.iterator();
                while (it.hasNext()) {
                    FragmentState next = it.next();
                    if (next != null) {
                        Fragment mVar = this.f25840J.f25901b.get(next.f25914b);
                        if (mVar != null) {
                            if (m1076P(2)) {
                                Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + mVar);
                            }
                            h0Var = new FragmentStateManager(this.f25855n, this.f25844c, mVar, next);
                        } else {
                            h0Var = new FragmentStateManager(this.f25855n, this.f25844c, this.f25858q.f26165b.getClassLoader(), m1080L(), next);
                        }
                        Fragment mVar2 = h0Var.f25932c;
                        mVar2.f26025r = this;
                        if (m1076P(2)) {
                            StringBuilder T = outline.m3646T("restoreSaveState: active (");
                            T.append(mVar2.f26012e);
                            T.append("): ");
                            T.append(mVar2);
                            Log.v("FragmentManager", T.toString());
                        }
                        h0Var.m996m(this.f25858q.f26165b.getClassLoader());
                        this.f25844c.m981j(h0Var);
                        h0Var.f25934e = this.f25857p;
                    }
                }
                FragmentManagerViewModel e0Var = this.f25840J;
                Objects.requireNonNull(e0Var);
                Iterator it2 = new ArrayList(e0Var.f25901b.values()).iterator();
                while (it2.hasNext()) {
                    Fragment mVar3 = (Fragment) it2.next();
                    if (!this.f25844c.m988c(mVar3.f26012e)) {
                        if (m1076P(2)) {
                            Log.v("FragmentManager", "Discarding retained Fragment " + mVar3 + " that was not found in the set of active Fragments " + d0Var.f25891a);
                        }
                        this.f25840J.m1011b(mVar3);
                        mVar3.f26025r = this;
                        FragmentStateManager h0Var2 = new FragmentStateManager(this.f25855n, this.f25844c, mVar3);
                        h0Var2.f25934e = 1;
                        h0Var2.m998k();
                        mVar3.f26019l = true;
                        h0Var2.m998k();
                    }
                }
                FragmentStore i0Var = this.f25844c;
                ArrayList<String> arrayList = d0Var.f25892b;
                i0Var.f25939a.clear();
                if (arrayList != null) {
                    for (String str : arrayList) {
                        Fragment d = i0Var.m987d(str);
                        if (d != null) {
                            if (m1076P(2)) {
                                Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + d);
                            }
                            i0Var.m990a(d);
                        } else {
                            throw new IllegalStateException(outline.m3661E("No instantiated fragment for (", str, ")"));
                        }
                    }
                }
                Fragment mVar4 = null;
                if (d0Var.f25893c != null) {
                    this.f25845d = new ArrayList<>(d0Var.f25893c.length);
                    int i = 0;
                    while (true) {
                        BackStackState[] bVarArr = d0Var.f25893c;
                        if (i >= bVarArr.length) {
                            break;
                        }
                        BackStackState bVar = bVarArr[i];
                        Objects.requireNonNull(bVar);
                        BackStackRecord aVar = new BackStackRecord(this);
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            int[] iArr = bVar.f25817a;
                            if (i2 >= iArr.length) {
                                break;
                            }
                            FragmentTransaction.C6884a aVar2 = new FragmentTransaction.C6884a();
                            int i4 = i2 + 1;
                            aVar2.f25958a = iArr[i2];
                            if (m1076P(2)) {
                                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i3 + " base fragment #" + bVar.f25817a[i4]);
                            }
                            String str2 = bVar.f25818b.get(i3);
                            if (str2 != null) {
                                aVar2.f25959b = this.f25844c.m987d(str2);
                            } else {
                                aVar2.f25959b = mVar4;
                            }
                            aVar2.f25964g = Lifecycle.EnumC0984b.values()[bVar.f25819c[i3]];
                            aVar2.f25965h = Lifecycle.EnumC0984b.values()[bVar.f25820d[i3]];
                            int[] iArr2 = bVar.f25817a;
                            int i5 = i4 + 1;
                            int i6 = iArr2[i4];
                            aVar2.f25960c = i6;
                            int i7 = i5 + 1;
                            int i8 = iArr2[i5];
                            aVar2.f25961d = i8;
                            int i9 = i7 + 1;
                            int i10 = iArr2[i7];
                            aVar2.f25962e = i10;
                            i2 = i9 + 1;
                            int i11 = iArr2[i9];
                            aVar2.f25963f = i11;
                            aVar.f25944b = i6;
                            aVar.f25945c = i8;
                            aVar.f25946d = i10;
                            aVar.f25947e = i11;
                            aVar.m978b(aVar2);
                            i3++;
                            mVar4 = null;
                        }
                        aVar.f25948f = bVar.f25821e;
                        aVar.f25950h = bVar.f25822f;
                        aVar.f25812r = bVar.f25823g;
                        aVar.f25949g = true;
                        aVar.f25951i = bVar.f25824h;
                        aVar.f25952j = bVar.f25825i;
                        aVar.f25953k = bVar.f25826j;
                        aVar.f25954l = bVar.f25827k;
                        aVar.f25955m = bVar.f25828l;
                        aVar.f25956n = bVar.f25829m;
                        aVar.f25957o = bVar.f25830n;
                        aVar.m1115e(1);
                        if (m1076P(2)) {
                            StringBuilder U = outline.m3645U("restoreAllState: back stack #", i, " (index ");
                            U.append(aVar.f25812r);
                            U.append("): ");
                            U.append(aVar);
                            Log.v("FragmentManager", U.toString());
                            PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                            aVar.m1112h("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f25845d.add(aVar);
                        i++;
                        mVar4 = null;
                    }
                } else {
                    this.f25845d = null;
                }
                this.f25850i.set(d0Var.f25894d);
                String str3 = d0Var.f25895e;
                if (str3 != null) {
                    Fragment G = m1085G(str3);
                    this.f25861t = G;
                    m1034t(G);
                }
                ArrayList<String> arrayList2 = d0Var.f25896f;
                if (arrayList2 != null) {
                    for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                        Bundle bundle = d0Var.f25897g.get(i12);
                        bundle.setClassLoader(this.f25858q.f26165b.getClassLoader());
                        this.f25851j.put(arrayList2.get(i12), bundle);
                    }
                }
                this.f25867z = new ArrayDeque<>(d0Var.f25898h);
            }
        }
    }

    /* renamed from: c */
    public void m1061c(Fragment mVar) {
        if (m1076P(2)) {
            Log.v("FragmentManager", "attach: " + mVar);
        }
        if (mVar.f26033z) {
            mVar.f26033z = false;
            if (!mVar.f26018k) {
                this.f25844c.m990a(mVar);
                if (m1076P(2)) {
                    Log.v("FragmentManager", "add from attach: " + mVar);
                }
                if (m1075Q(mVar)) {
                    this.f25831A = true;
                }
            }
        }
    }

    /* renamed from: c0 */
    public Parcelable m1060c0() {
        ArrayList<String> arrayList;
        int size;
        m1082J();
        m1028z();
        m1089C(true);
        this.f25832B = true;
        this.f25840J.f25906g = true;
        FragmentStore i0Var = this.f25844c;
        Objects.requireNonNull(i0Var);
        ArrayList<FragmentState> arrayList2 = new ArrayList<>(i0Var.f25940b.size());
        for (FragmentStateManager h0Var : i0Var.f25940b.values()) {
            if (h0Var != null) {
                Fragment mVar = h0Var.f25932c;
                FragmentState g0Var = new FragmentState(mVar);
                Fragment mVar2 = h0Var.f25932c;
                if (mVar2.f26005a <= -1 || g0Var.f25925m != null) {
                    g0Var.f25925m = mVar2.f26007b;
                } else {
                    Bundle o = h0Var.m994o();
                    g0Var.f25925m = o;
                    if (h0Var.f25932c.f26015h != null) {
                        if (o == null) {
                            g0Var.f25925m = new Bundle();
                        }
                        g0Var.f25925m.putString("android:target_state", h0Var.f25932c.f26015h);
                        int i = h0Var.f25932c.f26016i;
                        if (i != 0) {
                            g0Var.f25925m.putInt("android:target_req_state", i);
                        }
                    }
                }
                arrayList2.add(g0Var);
                if (m1076P(2)) {
                    Log.v("FragmentManager", "Saved state of " + mVar + ": " + g0Var.f25925m);
                }
            }
        }
        BackStackState[] bVarArr = null;
        if (arrayList2.isEmpty()) {
            if (m1076P(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        FragmentStore i0Var2 = this.f25844c;
        synchronized (i0Var2.f25939a) {
            if (i0Var2.f25939a.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(i0Var2.f25939a.size());
                Iterator<Fragment> it = i0Var2.f25939a.iterator();
                while (it.hasNext()) {
                    Fragment next = it.next();
                    arrayList.add(next.f26012e);
                    if (m1076P(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + next.f26012e + "): " + next);
                    }
                }
            }
        }
        ArrayList<BackStackRecord> arrayList3 = this.f25845d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new BackStackState[size];
            for (int i2 = 0; i2 < size; i2++) {
                bVarArr[i2] = new BackStackState(this.f25845d.get(i2));
                if (m1076P(2)) {
                    StringBuilder U = outline.m3645U("saveAllState: adding back stack #", i2, ": ");
                    U.append(this.f25845d.get(i2));
                    Log.v("FragmentManager", U.toString());
                }
            }
        }
        FragmentManagerState d0Var = new FragmentManagerState();
        d0Var.f25891a = arrayList2;
        d0Var.f25892b = arrayList;
        d0Var.f25893c = bVarArr;
        d0Var.f25894d = this.f25850i.get();
        Fragment mVar3 = this.f25861t;
        if (mVar3 != null) {
            d0Var.f25895e = mVar3.f26012e;
        }
        d0Var.f25896f.addAll(this.f25851j.keySet());
        d0Var.f25897g.addAll(this.f25851j.values());
        d0Var.f25898h = new ArrayList<>(this.f25867z);
        return d0Var;
    }

    /* renamed from: d */
    public final void m1059d(Fragment mVar) {
        HashSet<CancellationSignal> hashSet = this.f25853l.get(mVar);
        if (hashSet != null) {
            Iterator<CancellationSignal> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().m7560a();
            }
            hashSet.clear();
            m1049i(mVar);
            this.f25853l.remove(mVar);
        }
    }

    /* renamed from: d0 */
    public void m1058d0() {
        synchronized (this.f25842a) {
            ArrayList<C6867o> arrayList = this.f25839I;
            boolean z = false;
            boolean z2 = arrayList != null && !arrayList.isEmpty();
            if (this.f25842a.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f25858q.f26166c.removeCallbacks(this.f25841K);
                this.f25858q.f26166c.post(this.f25841K);
                m1042l0();
            }
        }
    }

    /* renamed from: e */
    public final void m1057e() {
        this.f25843b = false;
        this.f25837G.clear();
        this.f25836F.clear();
    }

    /* renamed from: e0 */
    public void m1056e0(Fragment mVar, boolean z) {
        ViewGroup K = m1081K(mVar);
        if (K != null && (K instanceof FragmentContainerView)) {
            ((FragmentContainerView) K).setDrawDisappearingViewsLast(!z);
        }
    }

    /* renamed from: f */
    public final Set<SpecialEffectsController> m1055f() {
        HashSet hashSet = new HashSet();
        Iterator it = ((ArrayList) this.f25844c.m985f()).iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((FragmentStateManager) it.next()).f25932c.f25993O;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.m825g(viewGroup, m1078N()));
            }
        }
        return hashSet;
    }

    /* renamed from: f0 */
    public void m1054f0(Fragment mVar, Lifecycle.EnumC0984b bVar) {
        if (!mVar.equals(m1085G(mVar.f26012e)) || !(mVar.f26026s == null || mVar.f26025r == this)) {
            throw new IllegalArgumentException("Fragment " + mVar + " is not an active fragment of FragmentManager " + this);
        }
        mVar.f26002X = bVar;
    }

    /* renamed from: g */
    public void m1053g(BackStackRecord aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.m1110j(z3);
        } else {
            aVar.m1111i();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2 && this.f25857p >= 1) {
            C6906q0.m870p(this.f25858q.f26165b, this.f25859r, arrayList, arrayList2, 0, 1, true, this.f25854m);
        }
        if (z3) {
            m1071U(this.f25857p, true);
        }
        Iterator it = ((ArrayList) this.f25844c.m984g()).iterator();
        while (it.hasNext()) {
            Fragment mVar = (Fragment) it.next();
            if (mVar != null) {
                View view = mVar.f25994P;
            }
        }
    }

    /* renamed from: g0 */
    public void m1052g0(Fragment mVar) {
        if (mVar == null || (mVar.equals(m1085G(mVar.f26012e)) && (mVar.f26026s == null || mVar.f26025r == this))) {
            Fragment mVar2 = this.f25861t;
            this.f25861t = mVar;
            m1034t(mVar2);
            m1034t(this.f25861t);
            return;
        }
        throw new IllegalArgumentException("Fragment " + mVar + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: h */
    public FragmentStateManager m1051h(Fragment mVar) {
        FragmentStateManager h = this.f25844c.m983h(mVar.f26012e);
        if (h != null) {
            return h;
        }
        FragmentStateManager h0Var = new FragmentStateManager(this.f25855n, this.f25844c, mVar);
        h0Var.m996m(this.f25858q.f26165b.getClassLoader());
        h0Var.f25934e = this.f25857p;
        return h0Var;
    }

    /* renamed from: h0 */
    public final void m1050h0(Fragment mVar) {
        ViewGroup K = m1081K(mVar);
        if (K != null) {
            if (mVar.m943O() + mVar.m945N() + mVar.m961F() + mVar.m966C() > 0) {
                if (K.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    K.setTag(R.id.visible_removing_fragment_view_tag, mVar);
                }
                ((Fragment) K.getTag(R.id.visible_removing_fragment_view_tag)).m928V0(mVar.m947M());
            }
        }
    }

    /* renamed from: i */
    public final void m1049i(Fragment mVar) {
        mVar.m958G0();
        this.f25855n.m1092n(mVar, false);
        mVar.f25993O = null;
        mVar.f25994P = null;
        mVar.f26004Z = null;
        mVar.f26006a0.mo9555g(null);
        mVar.f26021n = false;
    }

    /* renamed from: i0 */
    public void m1048i0(Fragment mVar) {
        if (m1076P(2)) {
            Log.v("FragmentManager", "show: " + mVar);
        }
        if (mVar.f26032y) {
            mVar.f26032y = false;
            mVar.f25998T = !mVar.f25998T;
        }
    }

    /* renamed from: j */
    public void m1047j(Fragment mVar) {
        if (m1076P(2)) {
            Log.v("FragmentManager", "detach: " + mVar);
        }
        if (!mVar.f26033z) {
            mVar.f26033z = true;
            if (mVar.f26018k) {
                if (m1076P(2)) {
                    Log.v("FragmentManager", "remove from detach: " + mVar);
                }
                this.f25844c.m979l(mVar);
                if (m1075Q(mVar)) {
                    this.f25831A = true;
                }
                m1050h0(mVar);
            }
        }
    }

    /* renamed from: j0 */
    public final void m1046j0() {
        Iterator it = ((ArrayList) this.f25844c.m985f()).iterator();
        while (it.hasNext()) {
            FragmentStateManager h0Var = (FragmentStateManager) it.next();
            Fragment mVar = h0Var.f25932c;
            if (mVar.f25995Q) {
                if (this.f25843b) {
                    this.f25835E = true;
                } else {
                    mVar.f25995Q = false;
                    h0Var.m998k();
                }
            }
        }
    }

    /* renamed from: k */
    public void m1045k(Configuration configuration) {
        for (Fragment mVar : this.f25844c.m982i()) {
            if (mVar != null) {
                mVar.onConfigurationChanged(configuration);
                mVar.f26027t.m1045k(configuration);
            }
        }
    }

    /* renamed from: k0 */
    public final void m1044k0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
        FragmentHostCallback<?> yVar = this.f25858q;
        if (yVar != null) {
            try {
                yVar.mo814d("  ", null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
            }
        } else {
            try {
                m1029y("  ", null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        }
        throw runtimeException;
    }

    /* renamed from: l */
    public boolean m1043l(MenuItem menuItem) {
        boolean z;
        if (this.f25857p < 1) {
            return false;
        }
        for (Fragment mVar : this.f25844c.m982i()) {
            if (mVar != null) {
                if (!mVar.f26032y) {
                    z = mVar.m917e0() ? true : mVar.f26027t.m1043l(menuItem);
                } else {
                    z = false;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: l0 */
    public final void m1042l0() {
        synchronized (this.f25842a) {
            boolean z = true;
            if (!this.f25842a.isEmpty()) {
                this.f25849h.f8108a = true;
                return;
            }
            OnBackPressedCallback dVar = this.f25849h;
            ArrayList<BackStackRecord> arrayList = this.f25845d;
            if ((arrayList != null ? arrayList.size() : 0) <= 0 || !m1073S(this.f25860s)) {
                z = false;
            }
            dVar.f8108a = z;
        }
    }

    /* renamed from: m */
    public void m1041m() {
        this.f25832B = false;
        this.f25833C = false;
        this.f25840J.f25906g = false;
        m1031w(1);
    }

    /* renamed from: n */
    public boolean m1040n(Menu menu, MenuInflater menuInflater) {
        boolean z;
        boolean z2;
        if (this.f25857p < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z3 = false;
        for (Fragment mVar : this.f25844c.m982i()) {
            if (mVar != null && m1074R(mVar)) {
                if (!mVar.f26032y) {
                    if (!mVar.f25990B || !mVar.f25991C) {
                        z2 = false;
                    } else {
                        mVar.m914i0();
                        z2 = true;
                    }
                    z = z2 | mVar.f26027t.m1040n(menu, menuInflater);
                } else {
                    z = false;
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(mVar);
                    z3 = true;
                }
            }
        }
        if (this.f25846e != null) {
            for (int i = 0; i < this.f25846e.size(); i++) {
                Fragment mVar2 = this.f25846e.get(i);
                if (arrayList == null || !arrayList.contains(mVar2)) {
                    Objects.requireNonNull(mVar2);
                }
            }
        }
        this.f25846e = arrayList;
        return z3;
    }

    /* renamed from: o */
    public void m1039o() {
        this.f25834D = true;
        m1089C(true);
        m1028z();
        m1031w(-1);
        this.f25858q = null;
        this.f25859r = null;
        this.f25860s = null;
        if (this.f25848g != null) {
            Iterator<Cancellable> it = this.f25849h.f8109b.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.f25848g = null;
        }
        ActivityResultLauncher<Intent> cVar = this.f25864w;
        if (cVar != null) {
            cVar.mo8524a();
            this.f25865x.mo8524a();
            this.f25866y.mo8524a();
        }
    }

    /* renamed from: p */
    public void m1038p() {
        for (Fragment mVar : this.f25844c.m982i()) {
            if (mVar != null) {
                mVar.m954I0();
            }
        }
    }

    /* renamed from: q */
    public void m1037q(boolean z) {
        for (Fragment mVar : this.f25844c.m982i()) {
            if (mVar != null) {
                mVar.m907r0();
                mVar.f26027t.m1037q(z);
            }
        }
    }

    /* renamed from: r */
    public boolean m1036r(MenuItem menuItem) {
        boolean z;
        if (this.f25857p < 1) {
            return false;
        }
        for (Fragment mVar : this.f25844c.m982i()) {
            if (mVar != null) {
                if (!mVar.f26032y) {
                    z = (!mVar.f25990B || !mVar.f25991C || !mVar.m906s0()) ? mVar.f26027t.m1036r(menuItem) : true;
                } else {
                    z = false;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: s */
    public void m1035s(Menu menu) {
        if (this.f25857p >= 1) {
            for (Fragment mVar : this.f25844c.m982i()) {
                if (mVar != null && !mVar.f26032y) {
                    if (mVar.f25990B && mVar.f25991C) {
                        mVar.m905t0();
                    }
                    mVar.f26027t.m1035s(menu);
                }
            }
        }
    }

    /* renamed from: t */
    public final void m1034t(Fragment mVar) {
        if (mVar != null && mVar.equals(m1085G(mVar.f26012e))) {
            boolean S = mVar.f26025r.m1073S(mVar);
            Boolean bool = mVar.f26017j;
            if (bool == null || bool.booleanValue() != S) {
                mVar.f26017j = Boolean.valueOf(S);
                mVar.m899x0();
                FragmentManager b0Var = mVar.f26027t;
                b0Var.m1042l0();
                b0Var.m1034t(b0Var.f25861t);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment mVar = this.f25860s;
        if (mVar != null) {
            sb.append(mVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f25860s)));
            sb.append("}");
        } else {
            FragmentHostCallback<?> yVar = this.f25858q;
            if (yVar != null) {
                sb.append(yVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f25858q)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u */
    public void m1033u(boolean z) {
        for (Fragment mVar : this.f25844c.m982i()) {
            if (mVar != null) {
                mVar.m903v0();
                mVar.f26027t.m1033u(z);
            }
        }
    }

    /* renamed from: v */
    public boolean m1032v(Menu menu) {
        boolean z = false;
        if (this.f25857p < 1) {
            return false;
        }
        for (Fragment mVar : this.f25844c.m982i()) {
            if (mVar != null && m1074R(mVar) && mVar.m952J0(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: w */
    public final void m1031w(int i) {
        try {
            this.f25843b = true;
            for (FragmentStateManager h0Var : this.f25844c.f25940b.values()) {
                if (h0Var != null) {
                    h0Var.f25934e = i;
                }
            }
            m1071U(i, false);
            Iterator it = ((HashSet) m1055f()).iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).m827e();
            }
            this.f25843b = false;
            m1089C(true);
        } catch (Throwable th) {
            this.f25843b = false;
            throw th;
        }
    }

    /* renamed from: x */
    public final void m1030x() {
        if (this.f25835E) {
            this.f25835E = false;
            m1046j0();
        }
    }

    /* renamed from: y */
    public void m1029y(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String D = outline.m3662D(str, "    ");
        FragmentStore i0Var = this.f25844c;
        Objects.requireNonNull(i0Var);
        String str2 = str + "    ";
        if (!i0Var.f25940b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager h0Var : i0Var.f25940b.values()) {
                printWriter.print(str);
                if (h0Var != null) {
                    Fragment mVar = h0Var.f25932c;
                    printWriter.println(mVar);
                    mVar.m902w(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = i0Var.f25939a.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(i0Var.f25939a.get(i).toString());
            }
        }
        ArrayList<Fragment> arrayList = this.f25846e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(this.f25846e.get(i2).toString());
            }
        }
        ArrayList<BackStackRecord> arrayList2 = this.f25845d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                BackStackRecord aVar = this.f25845d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.m1112h(D, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f25850i.get());
        synchronized (this.f25842a) {
            int size4 = this.f25842a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println((AbstractC6865m) this.f25842a.get(i4));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f25858q);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f25859r);
        if (this.f25860s != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f25860s);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f25857p);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f25832B);
        printWriter.print(" mStopped=");
        printWriter.print(this.f25833C);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f25834D);
        if (this.f25831A) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f25831A);
        }
    }

    /* renamed from: z */
    public final void m1028z() {
        Iterator it = ((HashSet) m1055f()).iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).m827e();
        }
    }

    /* compiled from: FragmentManager.java */
    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: tencent.y0.b0$l */
    /* loaded from: classes.dex */
    public static class C6863l implements Parcelable {
        public static final Parcelable.Creator<C6863l> CREATOR = new C6864a();

        /* renamed from: a */
        public String f25869a;

        /* renamed from: b */
        public int f25870b;

        /* compiled from: FragmentManager.java */
        /* renamed from: tencent.y0.b0$l$a */
        /* loaded from: classes.dex */
        public class C6864a implements Parcelable.Creator<C6863l> {
            @Override // android.os.Parcelable.Creator
            public C6863l createFromParcel(Parcel parcel) {
                return new C6863l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C6863l[] newArray(int i) {
                return new C6863l[i];
            }
        }

        public C6863l(String str, int i) {
            this.f25869a = str;
            this.f25870b = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f25869a);
            parcel.writeInt(this.f25870b);
        }

        public C6863l(Parcel parcel) {
            this.f25869a = parcel.readString();
            this.f25870b = parcel.readInt();
        }
    }
}
