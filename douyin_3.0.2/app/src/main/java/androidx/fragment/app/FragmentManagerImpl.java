package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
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
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p029h.DebugUtils;
import androidx.core.p029h.LogWriter;
import androidx.core.view.OneShotPreDrawListener;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.p013b.ArraySet;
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
/* renamed from: androidx.fragment.app.h */
/* loaded from: classes.dex */
public final class FragmentManagerImpl extends FragmentManager implements LayoutInflater.Factory2 {

    /* renamed from: J */
    static final Interpolator f5024J = new DecelerateInterpolator(2.5f);

    /* renamed from: K */
    static final Interpolator f5025K = new DecelerateInterpolator(1.5f);

    /* renamed from: L */
    static final int f5026L = 220;

    /* renamed from: M */
    public static final int f5027M = 1;

    /* renamed from: N */
    public static final int f5028N = 2;

    /* renamed from: O */
    public static final int f5029O = 3;

    /* renamed from: P */
    public static final int f5030P = 4;

    /* renamed from: Q */
    public static final int f5031Q = 5;

    /* renamed from: R */
    public static final int f5032R = 6;

    /* renamed from: c */
    static boolean f5033c = false;

    /* renamed from: d */
    static final String f5034d = "FragmentManager";

    /* renamed from: e */
    static final String f5035e = "android:target_req_state";

    /* renamed from: f */
    static final String f5036f = "android:target_state";

    /* renamed from: g */
    static final String f5037g = "android:view_state";

    /* renamed from: h */
    static final String f5038h = "android:user_visible_hint";

    /* renamed from: A */
    boolean f5039A;

    /* renamed from: B */
    boolean f5040B;

    /* renamed from: C */
    ArrayList<BackStackRecord> f5041C;

    /* renamed from: D */
    ArrayList<Boolean> f5042D;

    /* renamed from: E */
    ArrayList<Fragment> f5043E;

    /* renamed from: H */
    ArrayList<C0592g> f5046H;

    /* renamed from: S */
    private OnBackPressedDispatcher f5048S;

    /* renamed from: V */
    private FragmentManagerViewModel f5051V;

    /* renamed from: i */
    ArrayList<AbstractC0590e> f5052i;

    /* renamed from: j */
    boolean f5053j;

    /* renamed from: n */
    ArrayList<BackStackRecord> f5057n;

    /* renamed from: o */
    ArrayList<Fragment> f5058o;

    /* renamed from: p */
    ArrayList<BackStackRecord> f5059p;

    /* renamed from: q */
    ArrayList<Integer> f5060q;

    /* renamed from: r */
    ArrayList<FragmentManager.AbstractC0578c> f5061r;

    /* renamed from: t */
    FragmentHostCallback f5063t;

    /* renamed from: u */
    FragmentContainer f5064u;

    /* renamed from: v */
    Fragment f5065v;
    @Nullable

    /* renamed from: w */
    Fragment f5066w;

    /* renamed from: x */
    boolean f5067x;

    /* renamed from: y */
    boolean f5068y;

    /* renamed from: z */
    boolean f5069z;

    /* renamed from: k */
    int f5054k = 0;

    /* renamed from: l */
    final ArrayList<Fragment> f5055l = new ArrayList<>();

    /* renamed from: m */
    final HashMap<String, Fragment> f5056m = new HashMap<>();

    /* renamed from: T */
    private final OnBackPressedCallback f5049T = new OnBackPressedCallback(false) { // from class: androidx.fragment.app.h.1
        @Override // androidx.activity.OnBackPressedCallback
        /* renamed from: c */
        public void mo33879c() {
            FragmentManagerImpl.this.m33907l();
        }
    };

    /* renamed from: U */
    private final CopyOnWriteArrayList<C0588c> f5050U = new CopyOnWriteArrayList<>();

    /* renamed from: s */
    int f5062s = 0;

    /* renamed from: F */
    Bundle f5044F = null;

    /* renamed from: G */
    SparseArray<Parcelable> f5045G = null;

    /* renamed from: I */
    Runnable f5047I = new Runnable() { // from class: androidx.fragment.app.h.2
        @Override // java.lang.Runnable
        public void run() {
            FragmentManagerImpl.this.m33897q();
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$e */
    /* loaded from: classes.dex */
    public interface AbstractC0590e {
        /* renamed from: a */
        boolean mo33877a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* renamed from: b */
    public static int m33956b(int i, boolean z) {
        if (i == 4097) {
            return z ? 1 : 2;
        }
        if (i == 4099) {
            return z ? 5 : 6;
        }
        if (i != 8194) {
            return -1;
        }
        return z ? 3 : 4;
    }

    /* renamed from: e */
    public static int m33926e(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i == 4099) {
            return FragmentTransaction.f5139N;
        }
        if (i != 8194) {
            return 0;
        }
        return FragmentTransaction.f5137L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public LayoutInflater.Factory2 m34006H() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$c */
    /* loaded from: classes.dex */
    public static final class C0588c {

        /* renamed from: a */
        final FragmentManager.AbstractC0577b f5092a;

        /* renamed from: b */
        final boolean f5093b;

        C0588c(FragmentManager.AbstractC0577b bVar, boolean z) {
            this.f5092a = bVar;
            this.f5093b = z;
        }
    }

    /* renamed from: a */
    private void m33967a(RuntimeException runtimeException) {
        Log.e(f5034d, runtimeException.getMessage());
        Log.e(f5034d, "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter(f5034d));
        FragmentHostCallback fVar = this.f5063t;
        if (fVar != null) {
            try {
                fVar.mo34033a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e(f5034d, "Failed dumping state", e);
            }
        } else {
            try {
                mo33963a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e(f5034d, "Failed dumping state", e2);
            }
        }
        throw runtimeException;
    }

    @Override // androidx.fragment.app.FragmentManager
    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo33999a() {
        return new BackStackRecord(this);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: c */
    public boolean mo33940c() {
        boolean q = m33897q();
        m34002L();
        return q;
    }

    /* renamed from: I */
    private void m34005I() {
        ArrayList<AbstractC0590e> arrayList = this.f5052i;
        boolean z = true;
        if (arrayList == null || arrayList.isEmpty()) {
            OnBackPressedCallback bVar = this.f5049T;
            if (mo33923f() <= 0 || !m33952b(this.f5065v)) {
                z = false;
            }
            bVar.m38909a(z);
            return;
        }
        this.f5049T.m38909a(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m33952b(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManagerImpl hVar = fragment.mFragmentManager;
        return fragment == hVar.mo33913i() && m33952b(hVar.f5065v);
    }

    /* renamed from: l */
    void m33907l() {
        m33897q();
        if (this.f5049T.m38911a()) {
            mo33927e();
        } else {
            this.f5048S.m38914b();
        }
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: d */
    public void mo33933d() {
        m33968a((AbstractC0590e) new C0591f(null, -1, 0), false);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: e */
    public boolean mo33927e() {
        m34004J();
        return m33964a((String) null, -1, 0);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo33965a(@Nullable String str, int i) {
        m33968a((AbstractC0590e) new C0591f(str, -1, i), false);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: b */
    public boolean mo33944b(@Nullable String str, int i) {
        m34004J();
        return m33964a(str, -1, i);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo33995a(int i, int i2) {
        if (i >= 0) {
            m33968a((AbstractC0590e) new C0591f(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: b */
    public boolean mo33957b(int i, int i2) {
        m34004J();
        m33897q();
        if (i >= 0) {
            return m33964a((String) null, i, i2);
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* renamed from: a */
    private boolean m33964a(String str, int i, int i2) {
        m33897q();
        m33928d(true);
        Fragment fragment = this.f5066w;
        if (fragment != null && i < 0 && str == null && fragment.getChildFragmentManager().mo33927e()) {
            return true;
        }
        boolean a = m33959a(this.f5041C, this.f5042D, str, i, i2);
        if (a) {
            this.f5053j = true;
            try {
                m33943b(this.f5041C, this.f5042D);
            } finally {
                m34003K();
            }
        }
        m34005I();
        m33895r();
        m34000N();
        return a;
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: f */
    public int mo33923f() {
        ArrayList<BackStackRecord> arrayList = this.f5057n;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: b */
    public FragmentManager.AbstractC0576a mo33958b(int i) {
        return this.f5057n.get(i);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo33969a(FragmentManager.AbstractC0578c cVar) {
        if (this.f5061r == null) {
            this.f5061r = new ArrayList<>();
        }
        this.f5061r.add(cVar);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: b */
    public void mo33947b(FragmentManager.AbstractC0578c cVar) {
        ArrayList<FragmentManager.AbstractC0578c> arrayList = this.f5061r;
        if (arrayList != null) {
            arrayList.remove(cVar);
        }
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo33990a(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            m33967a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: a */
    public Fragment mo33991a(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragment = this.f5056m.get(string);
        if (fragment == null) {
            m33967a(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: g */
    public List<Fragment> mo33919g() {
        List<Fragment> list;
        if (this.f5055l.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f5055l) {
            list = (List) this.f5055l.clone();
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: c */
    public ViewModelStore m33938c(@NonNull Fragment fragment) {
        return this.f5051V.m33858e(fragment);
    }

    @NonNull
    /* renamed from: d */
    FragmentManagerViewModel m33931d(@NonNull Fragment fragment) {
        return this.f5051V.m33859d(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m33925e(@NonNull Fragment fragment) {
        if (mo33909k()) {
            if (f5033c) {
                Log.v(f5034d, "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (this.f5051V.m33867a(fragment) && f5033c) {
            Log.v(f5034d, "Updating retained Fragments: Added " + fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m33921f(@NonNull Fragment fragment) {
        if (mo33909k()) {
            if (f5033c) {
                Log.v(f5034d, "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.f5051V.m33861c(fragment) && f5033c) {
            Log.v(f5034d, "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: m */
    public List<Fragment> m33905m() {
        return new ArrayList(this.f5056m.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public int m33903n() {
        return this.f5056m.size();
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: a */
    public Fragment.SavedState mo33983a(@NonNull Fragment fragment) {
        Bundle t;
        if (fragment.mFragmentManager != this) {
            m33967a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        if (fragment.mState <= 0 || (t = m33890t(fragment)) == null) {
            return null;
        }
        return new Fragment.SavedState(t);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: h */
    public boolean mo33916h() {
        return this.f5039A;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f5065v;
        if (fragment != null) {
            DebugUtils.m35574a(fragment, sb);
        } else {
            DebugUtils.m35574a(this.f5063t, sb);
        }
        sb.append("}}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo33963a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        String str2 = str + "    ";
        if (!this.f5056m.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (Fragment fragment : this.f5056m.values()) {
                printWriter.print(str);
                printWriter.println(fragment);
                if (fragment != null) {
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
        int size5 = this.f5055l.size();
        if (size5 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size5; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.f5055l.get(i).toString());
            }
        }
        ArrayList<Fragment> arrayList = this.f5058o;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size4; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(this.f5058o.get(i2).toString());
            }
        }
        ArrayList<BackStackRecord> arrayList2 = this.f5057n;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                BackStackRecord aVar = this.f5057n.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.m34099a(str2, printWriter);
            }
        }
        synchronized (this) {
            if (this.f5059p != null && (size2 = this.f5059p.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i4 = 0; i4 < size2; i4++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println((BackStackRecord) this.f5059p.get(i4));
                }
            }
            if (this.f5060q != null && this.f5060q.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f5060q.toArray()));
            }
        }
        ArrayList<AbstractC0590e> arrayList3 = this.f5052i;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i5 = 0; i5 < size; i5++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println((AbstractC0590e) this.f5052i.get(i5));
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f5063t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f5064u);
        if (this.f5065v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f5065v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f5062s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f5068y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f5069z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f5039A);
        if (this.f5067x) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f5067x);
        }
    }

    /* renamed from: a */
    static C0586a m33997a(float f, float f2, float f3, float f4) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(f5024J);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(f5025K);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new C0586a(animationSet);
    }

    /* renamed from: a */
    static C0586a m33998a(float f, float f2) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setInterpolator(f5025K);
        alphaAnimation.setDuration(220L);
        return new C0586a(alphaAnimation);
    }

    /* renamed from: a */
    C0586a m33981a(Fragment fragment, int i, boolean z, int i2) {
        int b;
        int nextAnim = fragment.getNextAnim();
        boolean z2 = false;
        fragment.setNextAnim(0);
        if (fragment.mContainer != null && fragment.mContainer.getLayoutTransition() != null) {
            return null;
        }
        Animation onCreateAnimation = fragment.onCreateAnimation(i, z, nextAnim);
        if (onCreateAnimation != null) {
            return new C0586a(onCreateAnimation);
        }
        Animator onCreateAnimator = fragment.onCreateAnimator(i, z, nextAnim);
        if (onCreateAnimator != null) {
            return new C0586a(onCreateAnimator);
        }
        if (nextAnim != 0) {
            boolean equals = "anim".equals(this.f5063t.m34025i().getResources().getResourceTypeName(nextAnim));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(this.f5063t.m34025i(), nextAnim);
                    if (loadAnimation != null) {
                        return new C0586a(loadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(this.f5063t.m34025i(), nextAnim);
                    if (loadAnimator != null) {
                        return new C0586a(loadAnimator);
                    }
                } catch (RuntimeException e2) {
                    if (!equals) {
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(this.f5063t.m34025i(), nextAnim);
                        if (loadAnimation2 != null) {
                            return new C0586a(loadAnimation2);
                        }
                    } else {
                        throw e2;
                    }
                }
            }
        }
        if (i == 0 || (b = m33956b(i, z)) < 0) {
            return null;
        }
        switch (b) {
            case 1:
                return m33997a(1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return m33997a(1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return m33997a(0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return m33997a(1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                return m33998a(0.0f, 1.0f);
            case 6:
                return m33998a(1.0f, 0.0f);
            default:
                if (i2 == 0 && this.f5063t.mo34029e()) {
                    i2 = this.f5063t.mo34028f();
                }
                return i2 == 0 ? null : null;
        }
    }

    /* renamed from: g */
    public void m33918g(Fragment fragment) {
        if (!fragment.mDeferStart) {
            return;
        }
        if (this.f5053j) {
            this.f5040B = true;
            return;
        }
        fragment.mDeferStart = false;
        m33982a(fragment, this.f5062s, 0, 0, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m33939c(int i) {
        return this.f5062s >= i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33982a(Fragment fragment, int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        Fragment fragment2;
        ViewGroup viewGroup;
        String str;
        int i6 = 1;
        boolean z2 = true;
        boolean z3 = true;
        if (!fragment.mAdded || fragment.mDetached) {
            i4 = i;
            if (i4 > 1) {
                i4 = 1;
            }
        } else {
            i4 = i;
        }
        if (fragment.mRemoving && i4 > fragment.mState) {
            i4 = (fragment.mState != 0 || !fragment.isInBackStack()) ? fragment.mState : 1;
        }
        if (fragment.mDeferStart && fragment.mState < 3 && i4 > 2) {
            i4 = 2;
        }
        if (fragment.mMaxState == Lifecycle.State.CREATED) {
            i5 = Math.min(i4, 1);
        } else {
            i5 = Math.min(i4, fragment.mMaxState.ordinal());
        }
        if (fragment.mState > i5) {
            if (fragment.mState > i5) {
                switch (fragment.mState) {
                    case 4:
                        if (i5 < 4) {
                            if (f5033c) {
                                Log.v(f5034d, "movefrom RESUMED: " + fragment);
                            }
                            fragment.performPause();
                            m33929d(fragment, false);
                        }
                    case 3:
                        if (i5 < 3) {
                            if (f5033c) {
                                Log.v(f5034d, "movefrom STARTED: " + fragment);
                            }
                            fragment.performStop();
                            m33924e(fragment, false);
                        }
                    case 2:
                        if (i5 < 2) {
                            if (f5033c) {
                                Log.v(f5034d, "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.mView != null && this.f5063t.mo34039a(fragment) && fragment.mSavedViewState == null) {
                                m33892s(fragment);
                            }
                            fragment.performDestroyView();
                            m33920f(fragment, false);
                            if (!(fragment.mView == null || fragment.mContainer == null)) {
                                fragment.mContainer.endViewTransition(fragment.mView);
                                fragment.mView.clearAnimation();
                                if (fragment.getParentFragment() == null || !fragment.getParentFragment().mRemoving) {
                                    C0586a a = (this.f5062s <= 0 || this.f5039A || fragment.mView.getVisibility() != 0 || fragment.mPostponedAlpha < 0.0f) ? null : m33981a(fragment, i2, false, i3);
                                    fragment.mPostponedAlpha = 0.0f;
                                    if (a != null) {
                                        m33977a(fragment, a, i5);
                                    }
                                    fragment.mContainer.removeView(fragment.mView);
                                }
                            }
                            fragment.mContainer = null;
                            fragment.mView = null;
                            fragment.mViewLifecycleOwner = null;
                            fragment.mViewLifecycleOwnerLiveData.mo33388b((MutableLiveData<LifecycleOwner>) null);
                            fragment.mInnerView = null;
                            fragment.mInLayout = false;
                        }
                        break;
                    case 1:
                        if (i5 < 1) {
                            if (this.f5039A) {
                                if (fragment.getAnimatingAway() != null) {
                                    View animatingAway = fragment.getAnimatingAway();
                                    fragment.setAnimatingAway(null);
                                    animatingAway.clearAnimation();
                                } else if (fragment.getAnimator() != null) {
                                    Animator animator = fragment.getAnimator();
                                    fragment.setAnimator(null);
                                    animator.cancel();
                                }
                            }
                            if (fragment.getAnimatingAway() != null || fragment.getAnimator() != null) {
                                fragment.setStateAfterAnimating(i5);
                                break;
                            } else {
                                if (f5033c) {
                                    Log.v(f5034d, "movefrom CREATED: " + fragment);
                                }
                                boolean z4 = fragment.mRemoving && !fragment.isInBackStack();
                                if (z4 || this.f5051V.m33863b(fragment)) {
                                    FragmentHostCallback fVar = this.f5063t;
                                    if (fVar instanceof ViewModelStoreOwner) {
                                        z3 = this.f5051V.m33864b();
                                    } else if (fVar.m34025i() instanceof Activity) {
                                        z3 = true ^ ((Activity) this.f5063t.m34025i()).isChangingConfigurations();
                                    }
                                    if (z4 || z3) {
                                        this.f5051V.m33857f(fragment);
                                    }
                                    fragment.performDestroy();
                                    m33917g(fragment, false);
                                } else {
                                    fragment.mState = 0;
                                }
                                fragment.performDetach();
                                m33914h(fragment, false);
                                if (!z) {
                                    if (z4 || this.f5051V.m33863b(fragment)) {
                                        m33904m(fragment);
                                    } else {
                                        fragment.mHost = null;
                                        fragment.mParentFragment = null;
                                        fragment.mFragmentManager = null;
                                        if (!(fragment.mTargetWho == null || (fragment2 = this.f5056m.get(fragment.mTargetWho)) == null || !fragment2.getRetainInstance())) {
                                            fragment.mTarget = fragment2;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        i6 = i5;
                        break;
                }
            }
            i6 = i5;
        } else if (!fragment.mFromLayout || fragment.mInLayout) {
            if (!(fragment.getAnimatingAway() == null && fragment.getAnimator() == null)) {
                fragment.setAnimatingAway(null);
                fragment.setAnimator(null);
                m33982a(fragment, fragment.getStateAfterAnimating(), 0, 0, true);
            }
            switch (fragment.mState) {
                case 0:
                    if (i5 > 0) {
                        if (f5033c) {
                            Log.v(f5034d, "moveto CREATED: " + fragment);
                        }
                        if (fragment.mSavedFragmentState != null) {
                            fragment.mSavedFragmentState.setClassLoader(this.f5063t.m34025i().getClassLoader());
                            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray(f5037g);
                            Fragment a2 = mo33991a(fragment.mSavedFragmentState, f5036f);
                            fragment.mTargetWho = a2 != null ? a2.mWho : null;
                            if (fragment.mTargetWho != null) {
                                fragment.mTargetRequestCode = fragment.mSavedFragmentState.getInt(f5035e, 0);
                            }
                            if (fragment.mSavedUserVisibleHint != null) {
                                fragment.mUserVisibleHint = fragment.mSavedUserVisibleHint.booleanValue();
                                fragment.mSavedUserVisibleHint = null;
                            } else {
                                fragment.mUserVisibleHint = fragment.mSavedFragmentState.getBoolean(f5038h, true);
                            }
                            if (!fragment.mUserVisibleHint) {
                                fragment.mDeferStart = true;
                                if (i5 > 2) {
                                    i5 = 2;
                                }
                            }
                        }
                        FragmentHostCallback fVar2 = this.f5063t;
                        fragment.mHost = fVar2;
                        Fragment fragment3 = this.f5065v;
                        fragment.mParentFragment = fragment3;
                        fragment.mFragmentManager = fragment3 != null ? fragment3.mChildFragmentManager : fVar2.f5017b;
                        if (fragment.mTarget != null) {
                            if (this.f5056m.get(fragment.mTarget.mWho) == fragment.mTarget) {
                                if (fragment.mTarget.mState < 1) {
                                    m33982a(fragment.mTarget, 1, 0, 0, true);
                                }
                                fragment.mTargetWho = fragment.mTarget.mWho;
                                fragment.mTarget = null;
                            } else {
                                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
                            }
                        }
                        if (fragment.mTargetWho != null) {
                            Fragment fragment4 = this.f5056m.get(fragment.mTargetWho);
                            if (fragment4 == null) {
                                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTargetWho + " that does not belong to this FragmentManager!");
                            } else if (fragment4.mState < 1) {
                                m33982a(fragment4, 1, 0, 0, true);
                            }
                        }
                        m33980a(fragment, this.f5063t.m34025i(), false);
                        fragment.performAttach();
                        if (fragment.mParentFragment == null) {
                            this.f5063t.mo34031b(fragment);
                        } else {
                            fragment.mParentFragment.onAttachFragment(fragment);
                        }
                        m33951b(fragment, this.f5063t.m34025i(), false);
                        if (!fragment.mIsCreated) {
                            m33979a(fragment, fragment.mSavedFragmentState, false);
                            fragment.performCreate(fragment.mSavedFragmentState);
                            m33950b(fragment, fragment.mSavedFragmentState, false);
                        } else {
                            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
                            fragment.mState = 1;
                        }
                    }
                case 1:
                    if (i5 > 0) {
                        m33912i(fragment);
                    }
                    if (i5 > 1) {
                        if (f5033c) {
                            Log.v(f5034d, "moveto ACTIVITY_CREATED: " + fragment);
                        }
                        if (!fragment.mFromLayout) {
                            if (fragment.mContainerId != 0) {
                                if (fragment.mContainerId == -1) {
                                    m33967a(new IllegalArgumentException("Cannot create fragment " + fragment + " for a container view with no id"));
                                }
                                viewGroup = (ViewGroup) this.f5064u.mo34040a(fragment.mContainerId);
                                if (viewGroup == null && !fragment.mRestored) {
                                    try {
                                        str = fragment.getResources().getResourceName(fragment.mContainerId);
                                    } catch (Resources.NotFoundException unused) {
                                        str = "unknown";
                                    }
                                    m33967a(new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + str + ") for fragment " + fragment));
                                }
                            } else {
                                viewGroup = null;
                            }
                            fragment.mContainer = viewGroup;
                            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), viewGroup, fragment.mSavedFragmentState);
                            if (fragment.mView != null) {
                                fragment.mInnerView = fragment.mView;
                                fragment.mView.setSaveFromParentEnabled(false);
                                if (viewGroup != null) {
                                    viewGroup.addView(fragment.mView);
                                }
                                if (fragment.mHidden) {
                                    fragment.mView.setVisibility(8);
                                }
                                fragment.onViewCreated(fragment.mView, fragment.mSavedFragmentState);
                                m33978a(fragment, fragment.mView, fragment.mSavedFragmentState, false);
                                if (fragment.mView.getVisibility() != 0 || fragment.mContainer == null) {
                                    z2 = false;
                                }
                                fragment.mIsNewlyAdded = z2;
                            } else {
                                fragment.mInnerView = null;
                            }
                        }
                        fragment.performActivityCreated(fragment.mSavedFragmentState);
                        m33937c(fragment, fragment.mSavedFragmentState, false);
                        if (fragment.mView != null) {
                            fragment.restoreViewState(fragment.mSavedFragmentState);
                        }
                        fragment.mSavedFragmentState = null;
                    }
                    break;
                case 2:
                    if (i5 > 2) {
                        if (f5033c) {
                            Log.v(f5034d, "moveto STARTED: " + fragment);
                        }
                        fragment.performStart();
                        m33949b(fragment, false);
                    }
                case 3:
                    if (i5 > 3) {
                        if (f5033c) {
                            Log.v(f5034d, "moveto RESUMED: " + fragment);
                        }
                        fragment.performResume();
                        m33936c(fragment, false);
                        fragment.mSavedFragmentState = null;
                        fragment.mSavedViewState = null;
                    }
                    i6 = i5;
                    break;
                default:
                    i6 = i5;
                    break;
            }
        } else {
            return;
        }
        if (fragment.mState != i6) {
            Log.w(f5034d, "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + i6 + " found " + fragment.mState);
            fragment.mState = i6;
        }
    }

    /* renamed from: a */
    private void m33977a(@NonNull final Fragment fragment, @NonNull C0586a aVar, int i) {
        final View view = fragment.mView;
        final ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        fragment.setStateAfterAnimating(i);
        if (aVar.f5085a != null) {
            RunnableC0587b bVar = new RunnableC0587b(aVar.f5085a, viewGroup, view);
            fragment.setAnimatingAway(fragment.mView);
            bVar.setAnimationListener(new Animation.AnimationListener() { // from class: androidx.fragment.app.h.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    viewGroup.post(new Runnable() { // from class: androidx.fragment.app.h.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (fragment.getAnimatingAway() != null) {
                                fragment.setAnimatingAway(null);
                                FragmentManagerImpl.this.m33982a(fragment, fragment.getStateAfterAnimating(), 0, 0, false);
                            }
                        }
                    });
                }
            });
            fragment.mView.startAnimation(bVar);
            return;
        }
        Animator animator = aVar.f5086b;
        fragment.setAnimator(aVar.f5086b);
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.h.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                viewGroup.endViewTransition(view);
                Animator animator3 = fragment.getAnimator();
                fragment.setAnimator(null);
                if (animator3 != null && viewGroup.indexOfChild(view) < 0) {
                    FragmentManagerImpl hVar = FragmentManagerImpl.this;
                    Fragment fragment2 = fragment;
                    hVar.m33982a(fragment2, fragment2.getStateAfterAnimating(), 0, 0, false);
                }
            }
        });
        animator.setTarget(fragment.mView);
        animator.start();
    }

    /* renamed from: h */
    void m33915h(Fragment fragment) {
        m33982a(fragment, this.f5062s, 0, 0, false);
    }

    /* renamed from: i */
    void m33912i(Fragment fragment) {
        if (fragment.mFromLayout && !fragment.mPerformedCreateView) {
            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), null, fragment.mSavedFragmentState);
            if (fragment.mView != null) {
                fragment.mInnerView = fragment.mView;
                fragment.mView.setSaveFromParentEnabled(false);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.onViewCreated(fragment.mView, fragment.mSavedFragmentState);
                m33978a(fragment, fragment.mView, fragment.mSavedFragmentState, false);
                return;
            }
            fragment.mInnerView = null;
        }
    }

    /* renamed from: j */
    void m33910j(final Fragment fragment) {
        if (fragment.mView != null) {
            C0586a a = m33981a(fragment, fragment.getNextTransition(), !fragment.mHidden, fragment.getNextTransitionStyle());
            if (a == null || a.f5086b == null) {
                if (a != null) {
                    fragment.mView.startAnimation(a.f5085a);
                    a.f5085a.start();
                }
                fragment.mView.setVisibility((!fragment.mHidden || fragment.isHideReplaced()) ? 0 : 8);
                if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                }
            } else {
                a.f5086b.setTarget(fragment.mView);
                if (!fragment.mHidden) {
                    fragment.mView.setVisibility(0);
                } else if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                } else {
                    final ViewGroup viewGroup = fragment.mContainer;
                    final View view = fragment.mView;
                    viewGroup.startViewTransition(view);
                    a.f5086b.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.h.5
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            viewGroup.endViewTransition(view);
                            animator.removeListener(this);
                            if (fragment.mView != null && fragment.mHidden) {
                                fragment.mView.setVisibility(8);
                            }
                        }
                    });
                }
                a.f5086b.start();
            }
        }
        if (fragment.mAdded && m33882x(fragment)) {
            this.f5067x = true;
        }
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m33908k(Fragment fragment) {
        int i;
        if (fragment != null) {
            if (this.f5056m.containsKey(fragment.mWho)) {
                int i2 = this.f5062s;
                if (!fragment.mRemoving) {
                    i = i2;
                } else if (fragment.isInBackStack()) {
                    i = Math.min(i2, 1);
                } else {
                    i = Math.min(i2, 0);
                }
                m33982a(fragment, i, fragment.getNextTransition(), fragment.getNextTransitionStyle(), false);
                if (fragment.mView != null) {
                    Fragment v = m33886v(fragment);
                    if (v != null) {
                        View view = v.mView;
                        ViewGroup viewGroup = fragment.mContainer;
                        int indexOfChild = viewGroup.indexOfChild(view);
                        int indexOfChild2 = viewGroup.indexOfChild(fragment.mView);
                        if (indexOfChild2 < indexOfChild) {
                            viewGroup.removeViewAt(indexOfChild2);
                            viewGroup.addView(fragment.mView, indexOfChild);
                        }
                    }
                    if (fragment.mIsNewlyAdded && fragment.mContainer != null) {
                        if (fragment.mPostponedAlpha > 0.0f) {
                            fragment.mView.setAlpha(fragment.mPostponedAlpha);
                        }
                        fragment.mPostponedAlpha = 0.0f;
                        fragment.mIsNewlyAdded = false;
                        C0586a a = m33981a(fragment, fragment.getNextTransition(), true, fragment.getNextTransitionStyle());
                        if (a != null) {
                            if (a.f5085a != null) {
                                fragment.mView.startAnimation(a.f5085a);
                            } else {
                                a.f5086b.setTarget(fragment.mView);
                                a.f5086b.start();
                            }
                        }
                    }
                }
                if (fragment.mHiddenChanged) {
                    m33910j(fragment);
                }
            } else if (f5033c) {
                Log.v(f5034d, "Ignoring moving " + fragment + " to state " + this.f5062s + "since it is not added to " + this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33993a(int i, boolean z) {
        FragmentHostCallback fVar;
        if (this.f5063t == null && i != 0) {
            throw new IllegalStateException("No activity");
        } else if (z || i != this.f5062s) {
            this.f5062s = i;
            int size = this.f5055l.size();
            for (int i2 = 0; i2 < size; i2++) {
                m33908k(this.f5055l.get(i2));
            }
            for (Fragment fragment : this.f5056m.values()) {
                if (fragment != null && (fragment.mRemoving || fragment.mDetached)) {
                    if (!fragment.mIsNewlyAdded) {
                        m33908k(fragment);
                    }
                }
            }
            m33901o();
            if (this.f5067x && (fVar = this.f5063t) != null && this.f5062s == 4) {
                fVar.mo34030d();
                this.f5067x = false;
            }
        }
    }

    /* renamed from: o */
    void m33901o() {
        for (Fragment fragment : this.f5056m.values()) {
            if (fragment != null) {
                m33918g(fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m33906l(Fragment fragment) {
        if (this.f5056m.get(fragment.mWho) == null) {
            this.f5056m.put(fragment.mWho, fragment);
            if (fragment.mRetainInstanceChangedWhileDetached) {
                if (fragment.mRetainInstance) {
                    m33925e(fragment);
                } else {
                    m33921f(fragment);
                }
                fragment.mRetainInstanceChangedWhileDetached = false;
            }
            if (f5033c) {
                Log.v(f5034d, "Added fragment to active set " + fragment);
            }
        }
    }

    /* renamed from: m */
    void m33904m(Fragment fragment) {
        if (this.f5056m.get(fragment.mWho) != null) {
            if (f5033c) {
                Log.v(f5034d, "Removed fragment from active set " + fragment);
            }
            for (Fragment fragment2 : this.f5056m.values()) {
                if (fragment2 != null && fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
            this.f5056m.put(fragment.mWho, null);
            m33921f(fragment);
            if (fragment.mTargetWho != null) {
                fragment.mTarget = this.f5056m.get(fragment.mTargetWho);
            }
            fragment.initState();
        }
    }

    /* renamed from: a */
    public void m33975a(Fragment fragment, boolean z) {
        if (f5033c) {
            Log.v(f5034d, "add: " + fragment);
        }
        m33906l(fragment);
        if (fragment.mDetached) {
            return;
        }
        if (!this.f5055l.contains(fragment)) {
            synchronized (this.f5055l) {
                this.f5055l.add(fragment);
            }
            fragment.mAdded = true;
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (m33882x(fragment)) {
                this.f5067x = true;
            }
            if (z) {
                m33915h(fragment);
                return;
            }
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    /* renamed from: n */
    public void m33902n(Fragment fragment) {
        if (f5033c) {
            Log.v(f5034d, "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            synchronized (this.f5055l) {
                this.f5055l.remove(fragment);
            }
            if (m33882x(fragment)) {
                this.f5067x = true;
            }
            fragment.mAdded = false;
            fragment.mRemoving = true;
        }
    }

    /* renamed from: o */
    public void m33900o(Fragment fragment) {
        if (f5033c) {
            Log.v(f5034d, "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        }
    }

    /* renamed from: p */
    public void m33898p(Fragment fragment) {
        if (f5033c) {
            Log.v(f5034d, "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* renamed from: q */
    public void m33896q(Fragment fragment) {
        if (f5033c) {
            Log.v(f5034d, "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (f5033c) {
                    Log.v(f5034d, "remove from detach: " + fragment);
                }
                synchronized (this.f5055l) {
                    this.f5055l.remove(fragment);
                }
                if (m33882x(fragment)) {
                    this.f5067x = true;
                }
                fragment.mAdded = false;
            }
        }
    }

    /* renamed from: r */
    public void m33894r(Fragment fragment) {
        if (f5033c) {
            Log.v(f5034d, "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            if (!this.f5055l.contains(fragment)) {
                if (f5033c) {
                    Log.v(f5034d, "add from attach: " + fragment);
                }
                synchronized (this.f5055l) {
                    this.f5055l.add(fragment);
                }
                fragment.mAdded = true;
                if (m33882x(fragment)) {
                    this.f5067x = true;
                    return;
                }
                return;
            }
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: a */
    public Fragment mo33996a(int i) {
        for (int size = this.f5055l.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f5055l.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (Fragment fragment2 : this.f5056m.values()) {
            if (fragment2 != null && fragment2.mFragmentId == i) {
                return fragment2;
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: a */
    public Fragment mo33966a(@Nullable String str) {
        if (str != null) {
            for (int size = this.f5055l.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f5055l.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (Fragment fragment2 : this.f5056m.values()) {
            if (fragment2 != null && str.equals(fragment2.mTag)) {
                return fragment2;
            }
        }
        return null;
    }

    /* renamed from: b */
    public Fragment m33945b(@NonNull String str) {
        Fragment findFragmentByWho;
        for (Fragment fragment : this.f5056m.values()) {
            if (!(fragment == null || (findFragmentByWho = fragment.findFragmentByWho(str)) == null)) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* renamed from: J */
    private void m34004J() {
        if (mo33909k()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: k */
    public boolean mo33909k() {
        return this.f5068y || this.f5069z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m33968a(androidx.fragment.app.FragmentManagerImpl.AbstractC0590e r2, boolean r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L_0x0005
            r1.m34004J()
        L_0x0005:
            monitor-enter(r1)
            boolean r0 = r1.f5039A     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x0024
            androidx.fragment.app.f r0 = r1.f5063t     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x000f
            goto L_0x0024
        L_0x000f:
            java.util.ArrayList<androidx.fragment.app.h$e> r3 = r1.f5052i     // Catch: all -> 0x0030
            if (r3 != 0) goto L_0x001a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x0030
            r3.<init>()     // Catch: all -> 0x0030
            r1.f5052i = r3     // Catch: all -> 0x0030
        L_0x001a:
            java.util.ArrayList<androidx.fragment.app.h$e> r3 = r1.f5052i     // Catch: all -> 0x0030
            r3.add(r2)     // Catch: all -> 0x0030
            r1.m33899p()     // Catch: all -> 0x0030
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManagerImpl.m33968a(androidx.fragment.app.h$e, boolean):void");
    }

    /* renamed from: p */
    void m33899p() {
        synchronized (this) {
            boolean z = false;
            boolean z2 = this.f5046H != null && !this.f5046H.isEmpty();
            if (this.f5052i != null && this.f5052i.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f5063t.m34024j().removeCallbacks(this.f5047I);
                this.f5063t.m34024j().post(this.f5047I);
                m34005I();
            }
        }
    }

    /* renamed from: a */
    public int m33974a(BackStackRecord aVar) {
        synchronized (this) {
            if (this.f5060q != null && this.f5060q.size() > 0) {
                int intValue = this.f5060q.remove(this.f5060q.size() - 1).intValue();
                if (f5033c) {
                    Log.v(f5034d, "Adding back stack index " + intValue + " with " + aVar);
                }
                this.f5059p.set(intValue, aVar);
                return intValue;
            }
            if (this.f5059p == null) {
                this.f5059p = new ArrayList<>();
            }
            int size = this.f5059p.size();
            if (f5033c) {
                Log.v(f5034d, "Setting back stack index " + size + " to " + aVar);
            }
            this.f5059p.add(aVar);
            return size;
        }
    }

    /* renamed from: a */
    public void m33994a(int i, BackStackRecord aVar) {
        synchronized (this) {
            if (this.f5059p == null) {
                this.f5059p = new ArrayList<>();
            }
            int size = this.f5059p.size();
            if (i < size) {
                if (f5033c) {
                    Log.v(f5034d, "Setting back stack index " + i + " to " + aVar);
                }
                this.f5059p.set(i, aVar);
            } else {
                while (size < i) {
                    this.f5059p.add(null);
                    if (this.f5060q == null) {
                        this.f5060q = new ArrayList<>();
                    }
                    if (f5033c) {
                        Log.v(f5034d, "Adding available back stack index " + size);
                    }
                    this.f5060q.add(Integer.valueOf(size));
                    size++;
                }
                if (f5033c) {
                    Log.v(f5034d, "Adding back stack index " + i + " with " + aVar);
                }
                this.f5059p.add(aVar);
            }
        }
    }

    /* renamed from: d */
    public void m33932d(int i) {
        synchronized (this) {
            this.f5059p.set(i, null);
            if (this.f5060q == null) {
                this.f5060q = new ArrayList<>();
            }
            if (f5033c) {
                Log.v(f5034d, "Freeing back stack index " + i);
            }
            this.f5060q.add(Integer.valueOf(i));
        }
    }

    /* renamed from: d */
    private void m33928d(boolean z) {
        if (this.f5053j) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f5063t == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        } else if (Looper.myLooper() == this.f5063t.m34024j().getLooper()) {
            if (!z) {
                m34004J();
            }
            if (this.f5041C == null) {
                this.f5041C = new ArrayList<>();
                this.f5042D = new ArrayList<>();
            }
            this.f5053j = true;
            try {
                m33962a((ArrayList<BackStackRecord>) null, (ArrayList<Boolean>) null);
            } finally {
                this.f5053j = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    /* renamed from: b */
    public void m33946b(AbstractC0590e eVar, boolean z) {
        if (!z || (this.f5063t != null && !this.f5039A)) {
            m33928d(z);
            if (eVar.mo33877a(this.f5041C, this.f5042D)) {
                this.f5053j = true;
                try {
                    m33943b(this.f5041C, this.f5042D);
                } finally {
                    m34003K();
                }
            }
            m34005I();
            m33895r();
            m34000N();
        }
    }

    /* renamed from: K */
    private void m34003K() {
        this.f5053j = false;
        this.f5042D.clear();
        this.f5041C.clear();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: q */
    public boolean m33897q() {
        m33928d(true);
        boolean z = false;
        while (m33935c(this.f5041C, this.f5042D)) {
            this.f5053j = true;
            try {
                m33943b(this.f5041C, this.f5042D);
                m34003K();
                z = true;
            } catch (Throwable th) {
                m34003K();
                throw th;
            }
        }
        m34005I();
        m33895r();
        m34000N();
        return z;
    }

    /* renamed from: a */
    private void m33962a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<C0592g> arrayList3 = this.f5046H;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C0592g gVar = this.f5046H.get(i);
            if (arrayList != null && !gVar.f5102a && (indexOf2 = arrayList.indexOf(gVar.f5103b)) != -1 && arrayList2.get(indexOf2).booleanValue()) {
                this.f5046H.remove(i);
                i--;
                size--;
                gVar.m33872e();
            } else if (gVar.m33874c() || (arrayList != null && gVar.f5103b.m34097a(arrayList, 0, arrayList.size()))) {
                this.f5046H.remove(i);
                i--;
                size--;
                if (arrayList == null || gVar.f5102a || (indexOf = arrayList.indexOf(gVar.f5103b)) == -1 || !arrayList2.get(indexOf).booleanValue()) {
                    gVar.m33873d();
                } else {
                    gVar.m33872e();
                }
            }
            i++;
        }
    }

    /* renamed from: b */
    private void m33943b(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                throw new IllegalStateException("Internal error with the back stack records");
            }
            m33962a(arrayList, arrayList2);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                if (!arrayList.get(i).f5156F) {
                    if (i2 != i) {
                        m33961a(arrayList, arrayList2, i2, i);
                    }
                    i2 = i + 1;
                    if (arrayList2.get(i).booleanValue()) {
                        while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f5156F) {
                            i2++;
                        }
                    }
                    m33961a(arrayList, arrayList2, i, i2);
                    i = i2 - 1;
                }
                i++;
            }
            if (i2 != size) {
                m33961a(arrayList, arrayList2, i2, size);
            }
        }
    }

    /* renamed from: a */
    private void m33961a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4 = i;
        boolean z = arrayList.get(i4).f5156F;
        ArrayList<Fragment> arrayList3 = this.f5043E;
        if (arrayList3 == null) {
            this.f5043E = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f5043E.addAll(this.f5055l);
        Fragment i5 = mo33913i();
        boolean z2 = false;
        for (int i6 = i4; i6 < i2; i6++) {
            BackStackRecord aVar = arrayList.get(i6);
            if (!arrayList2.get(i6).booleanValue()) {
                i5 = aVar.m34096a(this.f5043E, i5);
            } else {
                i5 = aVar.m34092b(this.f5043E, i5);
            }
            z2 = z2 || aVar.f5165w;
        }
        this.f5043E.clear();
        if (!z) {
            FragmentTransition.m33809a(this, arrayList, arrayList2, i, i2, false);
        }
        m33942b(arrayList, arrayList2, i, i2);
        if (z) {
            ArraySet<Fragment> bVar = new ArraySet<>();
            m33953b(bVar);
            int a = m33960a(arrayList, arrayList2, i, i2, bVar);
            m33984a(bVar);
            i3 = a;
        } else {
            i3 = i2;
        }
        if (i3 != i4 && z) {
            FragmentTransition.m33809a(this, arrayList, arrayList2, i, i3, true);
            m33993a(this.f5062s, true);
        }
        while (i4 < i2) {
            BackStackRecord aVar2 = arrayList.get(i4);
            if (arrayList2.get(i4).booleanValue() && aVar2.f5012d >= 0) {
                m33932d(aVar2.f5012d);
                aVar2.f5012d = -1;
            }
            aVar2.m34090f();
            i4++;
        }
        if (z2) {
            m33893s();
        }
    }

    /* renamed from: a */
    private void m33984a(ArraySet<Fragment> bVar) {
        int size = bVar.size();
        for (int i = 0; i < size; i++) {
            Fragment b = bVar.m37381b(i);
            if (!b.mAdded) {
                View requireView = b.requireView();
                b.mPostponedAlpha = requireView.getAlpha();
                requireView.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: a */
    private int m33960a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, ArraySet<Fragment> bVar) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            BackStackRecord aVar = arrayList.get(i4);
            boolean booleanValue = arrayList2.get(i4).booleanValue();
            if (aVar.m34088l() && !aVar.m34097a(arrayList, i4 + 1, i2)) {
                if (this.f5046H == null) {
                    this.f5046H = new ArrayList<>();
                }
                C0592g gVar = new C0592g(aVar, booleanValue);
                this.f5046H.add(gVar);
                aVar.m34100a(gVar);
                if (booleanValue) {
                    aVar.m34089k();
                } else {
                    aVar.m34091b(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, aVar);
                }
                m33953b(bVar);
            }
        }
        return i3;
    }

    /* renamed from: a */
    void m33973a(BackStackRecord aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.m34091b(z3);
        } else {
            aVar.m34089k();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            FragmentTransition.m33809a(this, (ArrayList<BackStackRecord>) arrayList, (ArrayList<Boolean>) arrayList2, 0, 1, true);
        }
        if (z3) {
            m33993a(this.f5062s, true);
        }
        for (Fragment fragment : this.f5056m.values()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && aVar.m34094b(fragment.mContainerId)) {
                if (fragment.mPostponedAlpha > 0.0f) {
                    fragment.mView.setAlpha(fragment.mPostponedAlpha);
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

    /* renamed from: v */
    private Fragment m33886v(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        View view = fragment.mView;
        if (viewGroup == null || view == null) {
            return null;
        }
        for (int indexOf = this.f5055l.indexOf(fragment) - 1; indexOf >= 0; indexOf--) {
            Fragment fragment2 = this.f5055l.get(indexOf);
            if (fragment2.mContainer == viewGroup && fragment2.mView != null) {
                return fragment2;
            }
        }
        return null;
    }

    /* renamed from: b */
    private static void m33942b(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            BackStackRecord aVar = arrayList.get(i);
            boolean z = true;
            if (arrayList2.get(i).booleanValue()) {
                aVar.m34101a(-1);
                if (i != i2 - 1) {
                    z = false;
                }
                aVar.m34091b(z);
            } else {
                aVar.m34101a(1);
                aVar.m34089k();
            }
            i++;
        }
    }

    /* renamed from: b */
    private void m33953b(ArraySet<Fragment> bVar) {
        int i = this.f5062s;
        if (i >= 1) {
            int min = Math.min(i, 3);
            int size = this.f5055l.size();
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = this.f5055l.get(i2);
                if (fragment.mState < min) {
                    m33982a(fragment, min, fragment.getNextAnim(), fragment.getNextTransition(), false);
                    if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                        bVar.add(fragment);
                    }
                }
            }
        }
    }

    /* renamed from: L */
    private void m34002L() {
        if (this.f5046H != null) {
            while (!this.f5046H.isEmpty()) {
                this.f5046H.remove(0).m33873d();
            }
        }
    }

    /* renamed from: M */
    private void m34001M() {
        for (Fragment fragment : this.f5056m.values()) {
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
                    m33982a(fragment, stateAfterAnimating, 0, 0, false);
                } else if (fragment.getAnimator() != null) {
                    fragment.getAnimator().end();
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m33935c(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this) {
            if (!(this.f5052i == null || this.f5052i.size() == 0)) {
                int size = this.f5052i.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    z |= this.f5052i.get(i).mo33877a(arrayList, arrayList2);
                }
                this.f5052i.clear();
                this.f5063t.m34024j().removeCallbacks(this.f5047I);
                return z;
            }
            return false;
        }
    }

    /* renamed from: r */
    void m33895r() {
        if (this.f5040B) {
            this.f5040B = false;
            m33901o();
        }
    }

    /* renamed from: s */
    void m33893s() {
        if (this.f5061r != null) {
            for (int i = 0; i < this.f5061r.size(); i++) {
                this.f5061r.get(i).m34014a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m33948b(BackStackRecord aVar) {
        if (this.f5057n == null) {
            this.f5057n = new ArrayList<>();
        }
        this.f5057n.add(aVar);
    }

    /* renamed from: a */
    boolean m33959a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int i3;
        ArrayList<BackStackRecord> arrayList3 = this.f5057n;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f5057n.remove(size));
            arrayList2.add(true);
        } else {
            if (str != null || i >= 0) {
                i3 = this.f5057n.size() - 1;
                while (i3 >= 0) {
                    BackStackRecord aVar = this.f5057n.get(i3);
                    if ((str != null && str.equals(aVar.mo34015m())) || (i >= 0 && i == aVar.f5012d)) {
                        break;
                    }
                    i3--;
                }
                if (i3 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    i3--;
                    while (i3 >= 0) {
                        BackStackRecord aVar2 = this.f5057n.get(i3);
                        if ((str == null || !str.equals(aVar2.mo34015m())) && (i < 0 || i != aVar2.f5012d)) {
                            break;
                        }
                        i3--;
                    }
                }
            } else {
                i3 = -1;
            }
            if (i3 == this.f5057n.size() - 1) {
                return false;
            }
            for (int size2 = this.f5057n.size() - 1; size2 > i3; size2--) {
                arrayList.add(this.f5057n.remove(size2));
                arrayList2.add(true);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: t */
    public FragmentManagerNonConfig m33891t() {
        if (this.f5063t instanceof ViewModelStoreOwner) {
            m33967a(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        }
        return this.f5051V.m33860d();
    }

    /* renamed from: s */
    void m33892s(Fragment fragment) {
        if (fragment.mInnerView != null) {
            SparseArray<Parcelable> sparseArray = this.f5045G;
            if (sparseArray == null) {
                this.f5045G = new SparseArray<>();
            } else {
                sparseArray.clear();
            }
            fragment.mInnerView.saveHierarchyState(this.f5045G);
            if (this.f5045G.size() > 0) {
                fragment.mSavedViewState = this.f5045G;
                this.f5045G = null;
            }
        }
    }

    /* renamed from: t */
    Bundle m33890t(Fragment fragment) {
        Bundle bundle;
        if (this.f5044F == null) {
            this.f5044F = new Bundle();
        }
        fragment.performSaveInstanceState(this.f5044F);
        m33930d(fragment, this.f5044F, false);
        if (!this.f5044F.isEmpty()) {
            bundle = this.f5044F;
            this.f5044F = null;
        } else {
            bundle = null;
        }
        if (fragment.mView != null) {
            m33892s(fragment);
        }
        if (fragment.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray(f5037g, fragment.mSavedViewState);
        }
        if (!fragment.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean(f5038h, fragment.mUserVisibleHint);
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public Parcelable m33889u() {
        ArrayList<String> arrayList;
        int size;
        m34002L();
        m34001M();
        m33897q();
        this.f5068y = true;
        BackStackState[] backStackStateArr = null;
        if (this.f5056m.isEmpty()) {
            return null;
        }
        ArrayList<FragmentState> arrayList2 = new ArrayList<>(this.f5056m.size());
        boolean z = false;
        for (Fragment fragment : this.f5056m.values()) {
            if (fragment != null) {
                if (fragment.mFragmentManager != this) {
                    m33967a(new IllegalStateException("Failure saving state: active " + fragment + " was removed from the FragmentManager"));
                }
                FragmentState fragmentState = new FragmentState(fragment);
                arrayList2.add(fragmentState);
                if (fragment.mState <= 0 || fragmentState.f4993m != null) {
                    fragmentState.f4993m = fragment.mSavedFragmentState;
                } else {
                    fragmentState.f4993m = m33890t(fragment);
                    if (fragment.mTargetWho != null) {
                        Fragment fragment2 = this.f5056m.get(fragment.mTargetWho);
                        if (fragment2 == null) {
                            m33967a(new IllegalStateException("Failure saving state: " + fragment + " has target not in fragment manager: " + fragment.mTargetWho));
                        }
                        if (fragmentState.f4993m == null) {
                            fragmentState.f4993m = new Bundle();
                        }
                        mo33990a(fragmentState.f4993m, f5036f, fragment2);
                        if (fragment.mTargetRequestCode != 0) {
                            fragmentState.f4993m.putInt(f5035e, fragment.mTargetRequestCode);
                        }
                    }
                }
                if (f5033c) {
                    Log.v(f5034d, "Saved state of " + fragment + ": " + fragmentState.f4993m);
                }
                z = true;
            }
        }
        if (!z) {
            if (f5033c) {
                Log.v(f5034d, "saveAllState: no fragments!");
            }
            return null;
        }
        int size2 = this.f5055l.size();
        if (size2 > 0) {
            arrayList = new ArrayList<>(size2);
            Iterator<Fragment> it = this.f5055l.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.mWho);
                if (next.mFragmentManager != this) {
                    m33967a(new IllegalStateException("Failure saving state: active " + next + " was removed from the FragmentManager"));
                }
                if (f5033c) {
                    Log.v(f5034d, "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList<BackStackRecord> arrayList3 = this.f5057n;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i = 0; i < size; i++) {
                backStackStateArr[i] = new BackStackState(this.f5057n.get(i));
                if (f5033c) {
                    Log.v(f5034d, "saveAllState: adding back stack #" + i + ": " + this.f5057n.get(i));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f4976a = arrayList2;
        fragmentManagerState.f4977b = arrayList;
        fragmentManagerState.f4978c = backStackStateArr;
        Fragment fragment3 = this.f5066w;
        if (fragment3 != null) {
            fragmentManagerState.f4979d = fragment3.mWho;
        }
        fragmentManagerState.f4980e = this.f5054k;
        return fragmentManagerState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33988a(Parcelable parcelable, FragmentManagerNonConfig iVar) {
        if (this.f5063t instanceof ViewModelStoreOwner) {
            m33967a(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        }
        this.f5051V.m33866a(iVar);
        m33989a(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33989a(Parcelable parcelable) {
        FragmentState fragmentState;
        if (parcelable != null) {
            FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
            if (fragmentManagerState.f4976a != null) {
                for (Fragment fragment : this.f5051V.m33862c()) {
                    if (f5033c) {
                        Log.v(f5034d, "restoreSaveState: re-attaching retained " + fragment);
                    }
                    Iterator<FragmentState> it = fragmentManagerState.f4976a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            fragmentState = null;
                            break;
                        }
                        fragmentState = it.next();
                        if (fragmentState.f4982b.equals(fragment.mWho)) {
                            break;
                        }
                    }
                    if (fragmentState == null) {
                        if (f5033c) {
                            Log.v(f5034d, "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f4976a);
                        }
                        m33982a(fragment, 1, 0, 0, false);
                        fragment.mRemoving = true;
                        m33982a(fragment, 0, 0, 0, false);
                    } else {
                        fragmentState.f4994n = fragment;
                        fragment.mSavedViewState = null;
                        fragment.mBackStackNesting = 0;
                        fragment.mInLayout = false;
                        fragment.mAdded = false;
                        fragment.mTargetWho = fragment.mTarget != null ? fragment.mTarget.mWho : null;
                        fragment.mTarget = null;
                        if (fragmentState.f4993m != null) {
                            fragmentState.f4993m.setClassLoader(this.f5063t.m34025i().getClassLoader());
                            fragment.mSavedViewState = fragmentState.f4993m.getSparseParcelableArray(f5037g);
                            fragment.mSavedFragmentState = fragmentState.f4993m;
                        }
                    }
                }
                this.f5056m.clear();
                Iterator<FragmentState> it2 = fragmentManagerState.f4976a.iterator();
                while (it2.hasNext()) {
                    FragmentState next = it2.next();
                    if (next != null) {
                        Fragment a = next.m34114a(this.f5063t.m34025i().getClassLoader(), mo33911j());
                        a.mFragmentManager = this;
                        if (f5033c) {
                            Log.v(f5034d, "restoreSaveState: active (" + a.mWho + "): " + a);
                        }
                        this.f5056m.put(a.mWho, a);
                        next.f4994n = null;
                    }
                }
                this.f5055l.clear();
                if (fragmentManagerState.f4977b != null) {
                    Iterator<String> it3 = fragmentManagerState.f4977b.iterator();
                    while (it3.hasNext()) {
                        String next2 = it3.next();
                        Fragment fragment2 = this.f5056m.get(next2);
                        if (fragment2 == null) {
                            m33967a(new IllegalStateException("No instantiated fragment for (" + next2 + ")"));
                        }
                        fragment2.mAdded = true;
                        if (f5033c) {
                            Log.v(f5034d, "restoreSaveState: added (" + next2 + "): " + fragment2);
                        }
                        if (!this.f5055l.contains(fragment2)) {
                            synchronized (this.f5055l) {
                                this.f5055l.add(fragment2);
                            }
                        } else {
                            throw new IllegalStateException("Already added " + fragment2);
                        }
                    }
                }
                if (fragmentManagerState.f4978c != null) {
                    this.f5057n = new ArrayList<>(fragmentManagerState.f4978c.length);
                    for (int i = 0; i < fragmentManagerState.f4978c.length; i++) {
                        BackStackRecord a2 = fragmentManagerState.f4978c[i].m34123a(this);
                        if (f5033c) {
                            Log.v(f5034d, "restoreAllState: back stack #" + i + " (index " + a2.f5012d + "): " + a2);
                            PrintWriter printWriter = new PrintWriter(new LogWriter(f5034d));
                            a2.m34098a("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f5057n.add(a2);
                        if (a2.f5012d >= 0) {
                            m33994a(a2.f5012d, a2);
                        }
                    }
                } else {
                    this.f5057n = null;
                }
                if (fragmentManagerState.f4979d != null) {
                    this.f5066w = this.f5056m.get(fragmentManagerState.f4979d);
                    m33884w(this.f5066w);
                }
                this.f5054k = fragmentManagerState.f4980e;
            }
        }
    }

    /* renamed from: N */
    private void m34000N() {
        this.f5056m.values().removeAll(Collections.singleton(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m33972a(@NonNull FragmentHostCallback fVar, @NonNull FragmentContainer cVar, @Nullable Fragment fragment) {
        if (this.f5063t == null) {
            this.f5063t = fVar;
            this.f5064u = cVar;
            this.f5065v = fragment;
            if (this.f5065v != null) {
                m34005I();
            }
            if (fVar instanceof OnBackPressedDispatcherOwner) {
                OnBackPressedDispatcherOwner cVar2 = (OnBackPressedDispatcherOwner) fVar;
                this.f5048S = cVar2.getOnBackPressedDispatcher();
                Fragment fragment2 = cVar2;
                if (fragment != null) {
                    fragment2 = fragment;
                }
                this.f5048S.m38915a(fragment2, this.f5049T);
            }
            if (fragment != null) {
                this.f5051V = fragment.mFragmentManager.m33931d(fragment);
            } else if (fVar instanceof ViewModelStoreOwner) {
                this.f5051V = FragmentManagerViewModel.m33865a(((ViewModelStoreOwner) fVar).getViewModelStore());
            } else {
                this.f5051V = new FragmentManagerViewModel(false);
            }
        } else {
            throw new IllegalStateException("Already attached");
        }
    }

    /* renamed from: v */
    public void m33887v() {
        this.f5068y = false;
        this.f5069z = false;
        int size = this.f5055l.size();
        for (int i = 0; i < size; i++) {
            Fragment fragment = this.f5055l.get(i);
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* renamed from: w */
    public void m33885w() {
        this.f5068y = false;
        this.f5069z = false;
        m33922f(1);
    }

    /* renamed from: x */
    public void m33883x() {
        this.f5068y = false;
        this.f5069z = false;
        m33922f(2);
    }

    /* renamed from: y */
    public void m33881y() {
        this.f5068y = false;
        this.f5069z = false;
        m33922f(3);
    }

    /* renamed from: z */
    public void m33880z() {
        this.f5068y = false;
        this.f5069z = false;
        m33922f(4);
    }

    /* renamed from: A */
    public void m34013A() {
        m33922f(3);
    }

    /* renamed from: B */
    public void m34012B() {
        this.f5069z = true;
        m33922f(2);
    }

    /* renamed from: C */
    public void m34011C() {
        m33922f(1);
    }

    /* renamed from: D */
    public void m34010D() {
        this.f5039A = true;
        m33897q();
        m33922f(0);
        this.f5063t = null;
        this.f5064u = null;
        this.f5065v = null;
        if (this.f5048S != null) {
            this.f5049T.m38908b();
            this.f5048S = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: f */
    private void m33922f(int i) {
        try {
            this.f5053j = true;
            m33993a(i, false);
            this.f5053j = false;
            m33897q();
        } catch (Throwable th) {
            this.f5053j = false;
            throw th;
        }
    }

    /* renamed from: b */
    public void m33941b(boolean z) {
        for (int size = this.f5055l.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f5055l.get(size);
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
            }
        }
    }

    /* renamed from: c */
    public void m33934c(boolean z) {
        for (int size = this.f5055l.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f5055l.get(size);
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
            }
        }
    }

    /* renamed from: a */
    public void m33992a(@NonNull Configuration configuration) {
        for (int i = 0; i < this.f5055l.size(); i++) {
            Fragment fragment = this.f5055l.get(i);
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    /* renamed from: E */
    public void m34009E() {
        for (int i = 0; i < this.f5055l.size(); i++) {
            Fragment fragment = this.f5055l.get(i);
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    /* renamed from: a */
    public boolean m33986a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f5062s < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (int i = 0; i < this.f5055l.size(); i++) {
            Fragment fragment = this.f5055l.get(i);
            if (fragment != null && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f5058o != null) {
            for (int i2 = 0; i2 < this.f5058o.size(); i2++) {
                Fragment fragment2 = this.f5058o.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f5058o = arrayList;
        return z;
    }

    /* renamed from: a */
    public boolean m33987a(@NonNull Menu menu) {
        if (this.f5062s < 1) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < this.f5055l.size(); i++) {
            Fragment fragment = this.f5055l.get(i);
            if (fragment != null && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    public boolean m33985a(@NonNull MenuItem menuItem) {
        if (this.f5062s < 1) {
            return false;
        }
        for (int i = 0; i < this.f5055l.size(); i++) {
            Fragment fragment = this.f5055l.get(i);
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m33954b(@NonNull MenuItem menuItem) {
        if (this.f5062s < 1) {
            return false;
        }
        for (int i = 0; i < this.f5055l.size(); i++) {
            Fragment fragment = this.f5055l.get(i);
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m33955b(@NonNull Menu menu) {
        if (this.f5062s >= 1) {
            for (int i = 0; i < this.f5055l.size(); i++) {
                Fragment fragment = this.f5055l.get(i);
                if (fragment != null) {
                    fragment.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    /* renamed from: u */
    public void m33888u(Fragment fragment) {
        if (fragment == null || (this.f5056m.get(fragment.mWho) == fragment && (fragment.mHost == null || fragment.getFragmentManager() == this))) {
            Fragment fragment2 = this.f5066w;
            this.f5066w = fragment;
            m33884w(fragment2);
            m33884w(this.f5066w);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: w */
    private void m33884w(@Nullable Fragment fragment) {
        if (fragment != null && this.f5056m.get(fragment.mWho) == fragment) {
            fragment.performPrimaryNavigationFragmentChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public void m34008F() {
        m34005I();
        m33884w(this.f5066w);
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: i */
    public Fragment mo33913i() {
        return this.f5066w;
    }

    /* renamed from: a */
    public void m33976a(Fragment fragment, Lifecycle.State state) {
        if (this.f5056m.get(fragment.mWho) == fragment && (fragment.mHost == null || fragment.getFragmentManager() == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    @Override // androidx.fragment.app.FragmentManager
    @NonNull
    /* renamed from: j */
    public FragmentFactory mo33911j() {
        if (super.mo33911j() == f5021a) {
            Fragment fragment = this.f5065v;
            if (fragment != null) {
                return fragment.mFragmentManager.mo33911j();
            }
            m34023a(new FragmentFactory() { // from class: androidx.fragment.app.h.6
                @Override // androidx.fragment.app.FragmentFactory
                @NonNull
                /* renamed from: c */
                public Fragment mo33878c(@NonNull ClassLoader classLoader, @NonNull String str) {
                    return FragmentManagerImpl.this.f5063t.m34087a(FragmentManagerImpl.this.f5063t.m34025i(), str, (Bundle) null);
                }
            });
        }
        return super.mo33911j();
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo33970a(@NonNull FragmentManager.AbstractC0577b bVar, boolean z) {
        this.f5050U.add(new C0588c(bVar, z));
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo33971a(@NonNull FragmentManager.AbstractC0577b bVar) {
        synchronized (this.f5050U) {
            int i = 0;
            int size = this.f5050U.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (this.f5050U.get(i).f5092a == bVar) {
                    this.f5050U.remove(i);
                    break;
                } else {
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    void m33980a(@NonNull Fragment fragment, @NonNull Context context, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33980a(fragment, context, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentPreAttached(this, fragment, context);
            }
        }
    }

    /* renamed from: b */
    void m33951b(@NonNull Fragment fragment, @NonNull Context context, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33951b(fragment, context, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentAttached(this, fragment, context);
            }
        }
    }

    /* renamed from: a */
    void m33979a(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33979a(fragment, bundle, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentPreCreated(this, fragment, bundle);
            }
        }
    }

    /* renamed from: b */
    void m33950b(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33950b(fragment, bundle, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentCreated(this, fragment, bundle);
            }
        }
    }

    /* renamed from: c */
    void m33937c(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33937c(fragment, bundle, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentActivityCreated(this, fragment, bundle);
            }
        }
    }

    /* renamed from: a */
    void m33978a(@NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33978a(fragment, view, bundle, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentViewCreated(this, fragment, view, bundle);
            }
        }
    }

    /* renamed from: b */
    void m33949b(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33949b(fragment, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentStarted(this, fragment);
            }
        }
    }

    /* renamed from: c */
    void m33936c(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33936c(fragment, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentResumed(this, fragment);
            }
        }
    }

    /* renamed from: d */
    void m33929d(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33929d(fragment, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentPaused(this, fragment);
            }
        }
    }

    /* renamed from: e */
    void m33924e(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33924e(fragment, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentStopped(this, fragment);
            }
        }
    }

    /* renamed from: d */
    void m33930d(@NonNull Fragment fragment, @NonNull Bundle bundle, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33930d(fragment, bundle, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentSaveInstanceState(this, fragment, bundle);
            }
        }
    }

    /* renamed from: f */
    void m33920f(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33920f(fragment, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentViewDestroyed(this, fragment);
            }
        }
    }

    /* renamed from: g */
    void m33917g(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33917g(fragment, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentDestroyed(this, fragment);
            }
        }
    }

    /* renamed from: h */
    void m33914h(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f5065v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m33914h(fragment, true);
            }
        }
        Iterator<C0588c> it = this.f5050U.iterator();
        while (it.hasNext()) {
            C0588c next = it.next();
            if (!z || next.f5093b) {
                next.f5092a.onFragmentDetached(this, fragment);
            }
        }
    }

    /* renamed from: G */
    boolean m34007G() {
        boolean z = false;
        for (Fragment fragment : this.f5056m.values()) {
            if (fragment != null) {
                z = m33882x(fragment);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    private boolean m33882x(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.m34007G();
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0589d.f5094a);
        int i = 0;
        String string = attributeValue == null ? obtainStyledAttributes.getString(0) : attributeValue;
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string2 = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (string == null || !FragmentFactory.m34044a(context.getClassLoader(), string)) {
            return null;
        }
        if (view != null) {
            i = view.getId();
        }
        if (i == -1 && resourceId == -1 && string2 == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + string);
        }
        if (resourceId != -1) {
            fragment2 = mo33996a(resourceId);
        }
        if (fragment2 == null && string2 != null) {
            fragment2 = mo33966a(string2);
        }
        if (fragment2 == null && i != -1) {
            fragment2 = mo33996a(i);
        }
        if (f5033c) {
            Log.v(f5034d, "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + string + " existing=" + fragment2);
        }
        if (fragment2 == null) {
            Fragment c = mo33911j().mo33878c(context.getClassLoader(), string);
            c.mFromLayout = true;
            c.mFragmentId = resourceId != 0 ? resourceId : i;
            c.mContainerId = i;
            c.mTag = string2;
            c.mInLayout = true;
            c.mFragmentManager = this;
            FragmentHostCallback fVar = this.f5063t;
            c.mHost = fVar;
            c.onInflate(fVar.m34025i(), attributeSet, c.mSavedFragmentState);
            m33975a(c, true);
            fragment = c;
        } else if (!fragment2.mInLayout) {
            fragment2.mInLayout = true;
            FragmentHostCallback fVar2 = this.f5063t;
            fragment2.mHost = fVar2;
            fragment2.onInflate(fVar2.m34025i(), attributeSet, fragment2.mSavedFragmentState);
            fragment = fragment2;
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(i) + " with another fragment for " + string);
        }
        if (this.f5062s >= 1 || !fragment.mFromLayout) {
            m33915h(fragment);
        } else {
            m33982a(fragment, 1, 0, 0, false);
        }
        if (fragment.mView != null) {
            if (resourceId != 0) {
                fragment.mView.setId(resourceId);
            }
            if (fragment.mView.getTag() == null) {
                fragment.mView.setTag(string2);
            }
            return fragment.mView;
        }
        throw new IllegalStateException("Fragment " + string + " did not create a view.");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$d */
    /* loaded from: classes.dex */
    public static class C0589d {

        /* renamed from: a */
        public static final int[] f5094a = {16842755, 16842960, 16842961};

        /* renamed from: b */
        public static final int f5095b = 1;

        /* renamed from: c */
        public static final int f5096c = 0;

        /* renamed from: d */
        public static final int f5097d = 2;

        private C0589d() {
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$f */
    /* loaded from: classes.dex */
    private class C0591f implements AbstractC0590e {

        /* renamed from: a */
        final String f5098a;

        /* renamed from: b */
        final int f5099b;

        /* renamed from: c */
        final int f5100c;

        C0591f(String str, int i, int i2) {
            this.f5098a = str;
            this.f5099b = i;
            this.f5100c = i2;
        }

        @Override // androidx.fragment.app.FragmentManagerImpl.AbstractC0590e
        /* renamed from: a */
        public boolean mo33877a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            if (FragmentManagerImpl.this.f5066w == null || this.f5099b >= 0 || this.f5098a != null || !FragmentManagerImpl.this.f5066w.getChildFragmentManager().mo33927e()) {
                return FragmentManagerImpl.this.m33959a(arrayList, arrayList2, this.f5098a, this.f5099b, this.f5100c);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$g */
    /* loaded from: classes.dex */
    public static class C0592g implements Fragment.AbstractC0568b {

        /* renamed from: a */
        final boolean f5102a;

        /* renamed from: b */
        final BackStackRecord f5103b;

        /* renamed from: c */
        private int f5104c;

        C0592g(BackStackRecord aVar, boolean z) {
            this.f5102a = z;
            this.f5103b = aVar;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0568b
        /* renamed from: a */
        public void mo33876a() {
            this.f5104c--;
            if (this.f5104c == 0) {
                this.f5103b.f5010b.m33899p();
            }
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0568b
        /* renamed from: b */
        public void mo33875b() {
            this.f5104c++;
        }

        /* renamed from: c */
        public boolean m33874c() {
            return this.f5104c == 0;
        }

        /* renamed from: d */
        public void m33873d() {
            boolean z = this.f5104c > 0;
            FragmentManagerImpl hVar = this.f5103b.f5010b;
            int size = hVar.f5055l.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = hVar.f5055l.get(i);
                fragment.setOnStartEnterTransitionListener(null);
                if (z && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            this.f5103b.f5010b.m33973a(this.f5103b, this.f5102a, !z, true);
        }

        /* renamed from: e */
        public void m33872e() {
            this.f5103b.f5010b.m33973a(this.f5103b, this.f5102a, false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$a */
    /* loaded from: classes.dex */
    public static class C0586a {

        /* renamed from: a */
        public final Animation f5085a;

        /* renamed from: b */
        public final Animator f5086b;

        C0586a(Animation animation) {
            this.f5085a = animation;
            this.f5086b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        C0586a(Animator animator) {
            this.f5085a = null;
            this.f5086b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$b */
    /* loaded from: classes.dex */
    public static class RunnableC0587b extends AnimationSet implements Runnable {

        /* renamed from: a */
        private final ViewGroup f5087a;

        /* renamed from: b */
        private final View f5088b;

        /* renamed from: c */
        private boolean f5089c;

        /* renamed from: d */
        private boolean f5090d;

        /* renamed from: e */
        private boolean f5091e = true;

        RunnableC0587b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f5087a = viewGroup;
            this.f5088b = view;
            addAnimation(animation);
            this.f5087a.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f5091e = true;
            if (this.f5089c) {
                return !this.f5090d;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f5089c = true;
                OneShotPreDrawListener.m34613a(this.f5087a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.f5091e = true;
            if (this.f5089c) {
                return !this.f5090d;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f5089c = true;
                OneShotPreDrawListener.m34613a(this.f5087a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5089c || !this.f5091e) {
                this.f5087a.endViewTransition(this.f5088b);
                this.f5090d = true;
                return;
            }
            this.f5091e = false;
            this.f5087a.post(this);
        }
    }
}
