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
import androidx.core.p032h.DebugUtils;
import androidx.core.p032h.LogWriter;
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
    static final Interpolator f6471J = new DecelerateInterpolator(2.5f);

    /* renamed from: K */
    static final Interpolator f6472K = new DecelerateInterpolator(1.5f);

    /* renamed from: L */
    static final int f6473L = 220;

    /* renamed from: M */
    public static final int f6474M = 1;

    /* renamed from: N */
    public static final int f6475N = 2;

    /* renamed from: O */
    public static final int f6476O = 3;

    /* renamed from: P */
    public static final int f6477P = 4;

    /* renamed from: Q */
    public static final int f6478Q = 5;

    /* renamed from: R */
    public static final int f6479R = 6;

    /* renamed from: c */
    static boolean f6480c = false;

    /* renamed from: d */
    static final String f6481d = "FragmentManager";

    /* renamed from: e */
    static final String f6482e = "android:target_req_state";

    /* renamed from: f */
    static final String f6483f = "android:target_state";

    /* renamed from: g */
    static final String f6484g = "android:view_state";

    /* renamed from: h */
    static final String f6485h = "android:user_visible_hint";

    /* renamed from: A */
    boolean f6486A;

    /* renamed from: B */
    boolean f6487B;

    /* renamed from: C */
    ArrayList<BackStackRecord> f6488C;

    /* renamed from: D */
    ArrayList<Boolean> f6489D;

    /* renamed from: E */
    ArrayList<Fragment> f6490E;

    /* renamed from: H */
    ArrayList<C0727g> f6493H;

    /* renamed from: S */
    private OnBackPressedDispatcher f6495S;

    /* renamed from: V */
    private FragmentManagerViewModel f6498V;

    /* renamed from: i */
    ArrayList<AbstractC0725e> f6499i;

    /* renamed from: j */
    boolean f6500j;

    /* renamed from: n */
    ArrayList<BackStackRecord> f6504n;

    /* renamed from: o */
    ArrayList<Fragment> f6505o;

    /* renamed from: p */
    ArrayList<BackStackRecord> f6506p;

    /* renamed from: q */
    ArrayList<Integer> f6507q;

    /* renamed from: r */
    ArrayList<FragmentManager.AbstractC0713c> f6508r;

    /* renamed from: t */
    FragmentHostCallback f6510t;

    /* renamed from: u */
    FragmentContainer f6511u;

    /* renamed from: v */
    Fragment f6512v;
    @Nullable

    /* renamed from: w */
    Fragment f6513w;

    /* renamed from: x */
    boolean f6514x;

    /* renamed from: y */
    boolean f6515y;

    /* renamed from: z */
    boolean f6516z;

    /* renamed from: k */
    int f6501k = 0;

    /* renamed from: l */
    final ArrayList<Fragment> f6502l = new ArrayList<>();

    /* renamed from: m */
    final HashMap<String, Fragment> f6503m = new HashMap<>();

    /* renamed from: T */
    private final OnBackPressedCallback f6496T = new OnBackPressedCallback(false) { // from class: androidx.fragment.app.h.1
        @Override // androidx.activity.OnBackPressedCallback
        /* renamed from: c */
        public void mo37557c() {
            FragmentManagerImpl.this.m37585l();
        }
    };

    /* renamed from: U */
    private final CopyOnWriteArrayList<C0723c> f6497U = new CopyOnWriteArrayList<>();

    /* renamed from: s */
    int f6509s = 0;

    /* renamed from: F */
    Bundle f6491F = null;

    /* renamed from: G */
    SparseArray<Parcelable> f6492G = null;

    /* renamed from: I */
    Runnable f6494I = new Runnable() { // from class: androidx.fragment.app.h.2
        @Override // java.lang.Runnable
        public void run() {
            FragmentManagerImpl.this.m37575q();
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$e */
    /* loaded from: classes.dex */
    public interface AbstractC0725e {
        /* renamed from: a */
        boolean mo37555a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* renamed from: b */
    public static int m37634b(int i, boolean z) {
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
    public static int m37604e(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i == 4099) {
            return FragmentTransaction.f6586N;
        }
        if (i != 8194) {
            return 0;
        }
        return FragmentTransaction.f6584L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public LayoutInflater.Factory2 m37684H() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$c */
    /* loaded from: classes.dex */
    public static final class C0723c {

        /* renamed from: a */
        final FragmentManager.AbstractC0712b f6539a;

        /* renamed from: b */
        final boolean f6540b;

        C0723c(FragmentManager.AbstractC0712b bVar, boolean z) {
            this.f6539a = bVar;
            this.f6540b = z;
        }
    }

    /* renamed from: a */
    private void m37645a(RuntimeException runtimeException) {
        Log.e(f6481d, runtimeException.getMessage());
        Log.e(f6481d, "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter(f6481d));
        FragmentHostCallback fVar = this.f6510t;
        if (fVar != null) {
            try {
                fVar.mo37711a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e(f6481d, "Failed dumping state", e);
            }
        } else {
            try {
                mo37641a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e(f6481d, "Failed dumping state", e2);
            }
        }
        throw runtimeException;
    }

    @Override // androidx.fragment.app.FragmentManager
    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo37677a() {
        return new BackStackRecord(this);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: c */
    public boolean mo37618c() {
        boolean q = m37575q();
        m37680L();
        return q;
    }

    /* renamed from: I */
    private void m37683I() {
        ArrayList<AbstractC0725e> arrayList = this.f6499i;
        boolean z = true;
        if (arrayList == null || arrayList.isEmpty()) {
            OnBackPressedCallback bVar = this.f6496T;
            if (mo37601f() <= 0 || !m37630b(this.f6512v)) {
                z = false;
            }
            bVar.m43842a(z);
            return;
        }
        this.f6496T.m43842a(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m37630b(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManagerImpl hVar = fragment.mFragmentManager;
        return fragment == hVar.mo37591i() && m37630b(hVar.f6512v);
    }

    /* renamed from: l */
    void m37585l() {
        m37575q();
        if (this.f6496T.m43844a()) {
            mo37605e();
        } else {
            this.f6495S.m43847b();
        }
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: d */
    public void mo37611d() {
        m37646a((AbstractC0725e) new C0726f(null, -1, 0), false);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: e */
    public boolean mo37605e() {
        m37682J();
        return m37642a((String) null, -1, 0);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo37643a(@Nullable String str, int i) {
        m37646a((AbstractC0725e) new C0726f(str, -1, i), false);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: b */
    public boolean mo37622b(@Nullable String str, int i) {
        m37682J();
        return m37642a(str, -1, i);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo37673a(int i, int i2) {
        if (i >= 0) {
            m37646a((AbstractC0725e) new C0726f(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: b */
    public boolean mo37635b(int i, int i2) {
        m37682J();
        m37575q();
        if (i >= 0) {
            return m37642a((String) null, i, i2);
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* renamed from: a */
    private boolean m37642a(String str, int i, int i2) {
        m37575q();
        m37606d(true);
        Fragment fragment = this.f6513w;
        if (fragment != null && i < 0 && str == null && fragment.getChildFragmentManager().mo37605e()) {
            return true;
        }
        boolean a = m37637a(this.f6488C, this.f6489D, str, i, i2);
        if (a) {
            this.f6500j = true;
            try {
                m37621b(this.f6488C, this.f6489D);
            } finally {
                m37681K();
            }
        }
        m37683I();
        m37573r();
        m37678N();
        return a;
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: f */
    public int mo37601f() {
        ArrayList<BackStackRecord> arrayList = this.f6504n;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: b */
    public FragmentManager.AbstractC0711a mo37636b(int i) {
        return this.f6504n.get(i);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo37647a(FragmentManager.AbstractC0713c cVar) {
        if (this.f6508r == null) {
            this.f6508r = new ArrayList<>();
        }
        this.f6508r.add(cVar);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: b */
    public void mo37625b(FragmentManager.AbstractC0713c cVar) {
        ArrayList<FragmentManager.AbstractC0713c> arrayList = this.f6508r;
        if (arrayList != null) {
            arrayList.remove(cVar);
        }
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo37668a(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            m37645a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: a */
    public Fragment mo37669a(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragment = this.f6503m.get(string);
        if (fragment == null) {
            m37645a(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: g */
    public List<Fragment> mo37597g() {
        List<Fragment> list;
        if (this.f6502l.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f6502l) {
            list = (List) this.f6502l.clone();
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: c */
    public ViewModelStore m37616c(@NonNull Fragment fragment) {
        return this.f6498V.m37536e(fragment);
    }

    @NonNull
    /* renamed from: d */
    FragmentManagerViewModel m37609d(@NonNull Fragment fragment) {
        return this.f6498V.m37537d(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m37603e(@NonNull Fragment fragment) {
        if (mo37587k()) {
            if (f6480c) {
                Log.v(f6481d, "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (this.f6498V.m37545a(fragment) && f6480c) {
            Log.v(f6481d, "Updating retained Fragments: Added " + fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m37599f(@NonNull Fragment fragment) {
        if (mo37587k()) {
            if (f6480c) {
                Log.v(f6481d, "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.f6498V.m37539c(fragment) && f6480c) {
            Log.v(f6481d, "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: m */
    public List<Fragment> m37583m() {
        return new ArrayList(this.f6503m.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public int m37581n() {
        return this.f6503m.size();
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: a */
    public Fragment.SavedState mo37661a(@NonNull Fragment fragment) {
        Bundle t;
        if (fragment.mFragmentManager != this) {
            m37645a(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        if (fragment.mState <= 0 || (t = m37568t(fragment)) == null) {
            return null;
        }
        return new Fragment.SavedState(t);
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: h */
    public boolean mo37594h() {
        return this.f6486A;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f6512v;
        if (fragment != null) {
            DebugUtils.m39349a(fragment, sb);
        } else {
            DebugUtils.m39349a(this.f6510t, sb);
        }
        sb.append("}}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo37641a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        String str2 = str + "    ";
        if (!this.f6503m.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (Fragment fragment : this.f6503m.values()) {
                printWriter.print(str);
                printWriter.println(fragment);
                if (fragment != null) {
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
        int size5 = this.f6502l.size();
        if (size5 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size5; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.f6502l.get(i).toString());
            }
        }
        ArrayList<Fragment> arrayList = this.f6505o;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size4; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(this.f6505o.get(i2).toString());
            }
        }
        ArrayList<BackStackRecord> arrayList2 = this.f6504n;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                BackStackRecord aVar = this.f6504n.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.m37777a(str2, printWriter);
            }
        }
        synchronized (this) {
            if (this.f6506p != null && (size2 = this.f6506p.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i4 = 0; i4 < size2; i4++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println((BackStackRecord) this.f6506p.get(i4));
                }
            }
            if (this.f6507q != null && this.f6507q.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f6507q.toArray()));
            }
        }
        ArrayList<AbstractC0725e> arrayList3 = this.f6499i;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i5 = 0; i5 < size; i5++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println((AbstractC0725e) this.f6499i.get(i5));
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f6510t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f6511u);
        if (this.f6512v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f6512v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f6509s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f6515y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f6516z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f6486A);
        if (this.f6514x) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f6514x);
        }
    }

    /* renamed from: a */
    static C0721a m37675a(float f, float f2, float f3, float f4) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(f6471J);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(f6472K);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new C0721a(animationSet);
    }

    /* renamed from: a */
    static C0721a m37676a(float f, float f2) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setInterpolator(f6472K);
        alphaAnimation.setDuration(220L);
        return new C0721a(alphaAnimation);
    }

    /* renamed from: a */
    C0721a m37659a(Fragment fragment, int i, boolean z, int i2) {
        int b;
        int nextAnim = fragment.getNextAnim();
        boolean z2 = false;
        fragment.setNextAnim(0);
        if (fragment.mContainer != null && fragment.mContainer.getLayoutTransition() != null) {
            return null;
        }
        Animation onCreateAnimation = fragment.onCreateAnimation(i, z, nextAnim);
        if (onCreateAnimation != null) {
            return new C0721a(onCreateAnimation);
        }
        Animator onCreateAnimator = fragment.onCreateAnimator(i, z, nextAnim);
        if (onCreateAnimator != null) {
            return new C0721a(onCreateAnimator);
        }
        if (nextAnim != 0) {
            boolean equals = "anim".equals(this.f6510t.m37703i().getResources().getResourceTypeName(nextAnim));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(this.f6510t.m37703i(), nextAnim);
                    if (loadAnimation != null) {
                        return new C0721a(loadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(this.f6510t.m37703i(), nextAnim);
                    if (loadAnimator != null) {
                        return new C0721a(loadAnimator);
                    }
                } catch (RuntimeException e2) {
                    if (!equals) {
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(this.f6510t.m37703i(), nextAnim);
                        if (loadAnimation2 != null) {
                            return new C0721a(loadAnimation2);
                        }
                    } else {
                        throw e2;
                    }
                }
            }
        }
        if (i == 0 || (b = m37634b(i, z)) < 0) {
            return null;
        }
        switch (b) {
            case 1:
                return m37675a(1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return m37675a(1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return m37675a(0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return m37675a(1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                return m37676a(0.0f, 1.0f);
            case 6:
                return m37676a(1.0f, 0.0f);
            default:
                if (i2 == 0 && this.f6510t.mo37707e()) {
                    i2 = this.f6510t.mo37706f();
                }
                return i2 == 0 ? null : null;
        }
    }

    /* renamed from: g */
    public void m37596g(Fragment fragment) {
        if (!fragment.mDeferStart) {
            return;
        }
        if (this.f6500j) {
            this.f6487B = true;
            return;
        }
        fragment.mDeferStart = false;
        m37660a(fragment, this.f6509s, 0, 0, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m37617c(int i) {
        return this.f6509s >= i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37660a(Fragment fragment, int i, int i2, int i3, boolean z) {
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
                            if (f6480c) {
                                Log.v(f6481d, "movefrom RESUMED: " + fragment);
                            }
                            fragment.performPause();
                            m37607d(fragment, false);
                        }
                    case 3:
                        if (i5 < 3) {
                            if (f6480c) {
                                Log.v(f6481d, "movefrom STARTED: " + fragment);
                            }
                            fragment.performStop();
                            m37602e(fragment, false);
                        }
                    case 2:
                        if (i5 < 2) {
                            if (f6480c) {
                                Log.v(f6481d, "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.mView != null && this.f6510t.mo37717a(fragment) && fragment.mSavedViewState == null) {
                                m37570s(fragment);
                            }
                            fragment.performDestroyView();
                            m37598f(fragment, false);
                            if (!(fragment.mView == null || fragment.mContainer == null)) {
                                fragment.mContainer.endViewTransition(fragment.mView);
                                fragment.mView.clearAnimation();
                                if (fragment.getParentFragment() == null || !fragment.getParentFragment().mRemoving) {
                                    C0721a a = (this.f6509s <= 0 || this.f6486A || fragment.mView.getVisibility() != 0 || fragment.mPostponedAlpha < 0.0f) ? null : m37659a(fragment, i2, false, i3);
                                    fragment.mPostponedAlpha = 0.0f;
                                    if (a != null) {
                                        m37655a(fragment, a, i5);
                                    }
                                    fragment.mContainer.removeView(fragment.mView);
                                }
                            }
                            fragment.mContainer = null;
                            fragment.mView = null;
                            fragment.mViewLifecycleOwner = null;
                            fragment.mViewLifecycleOwnerLiveData.mo37086b((MutableLiveData<LifecycleOwner>) null);
                            fragment.mInnerView = null;
                            fragment.mInLayout = false;
                        }
                        break;
                    case 1:
                        if (i5 < 1) {
                            if (this.f6486A) {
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
                                if (f6480c) {
                                    Log.v(f6481d, "movefrom CREATED: " + fragment);
                                }
                                boolean z4 = fragment.mRemoving && !fragment.isInBackStack();
                                if (z4 || this.f6498V.m37541b(fragment)) {
                                    FragmentHostCallback fVar = this.f6510t;
                                    if (fVar instanceof ViewModelStoreOwner) {
                                        z3 = this.f6498V.m37542b();
                                    } else if (fVar.m37703i() instanceof Activity) {
                                        z3 = true ^ ((Activity) this.f6510t.m37703i()).isChangingConfigurations();
                                    }
                                    if (z4 || z3) {
                                        this.f6498V.m37535f(fragment);
                                    }
                                    fragment.performDestroy();
                                    m37595g(fragment, false);
                                } else {
                                    fragment.mState = 0;
                                }
                                fragment.performDetach();
                                m37592h(fragment, false);
                                if (!z) {
                                    if (z4 || this.f6498V.m37541b(fragment)) {
                                        m37582m(fragment);
                                    } else {
                                        fragment.mHost = null;
                                        fragment.mParentFragment = null;
                                        fragment.mFragmentManager = null;
                                        if (!(fragment.mTargetWho == null || (fragment2 = this.f6503m.get(fragment.mTargetWho)) == null || !fragment2.getRetainInstance())) {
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
                m37660a(fragment, fragment.getStateAfterAnimating(), 0, 0, true);
            }
            switch (fragment.mState) {
                case 0:
                    if (i5 > 0) {
                        if (f6480c) {
                            Log.v(f6481d, "moveto CREATED: " + fragment);
                        }
                        if (fragment.mSavedFragmentState != null) {
                            fragment.mSavedFragmentState.setClassLoader(this.f6510t.m37703i().getClassLoader());
                            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray(f6484g);
                            Fragment a2 = mo37669a(fragment.mSavedFragmentState, f6483f);
                            fragment.mTargetWho = a2 != null ? a2.mWho : null;
                            if (fragment.mTargetWho != null) {
                                fragment.mTargetRequestCode = fragment.mSavedFragmentState.getInt(f6482e, 0);
                            }
                            if (fragment.mSavedUserVisibleHint != null) {
                                fragment.mUserVisibleHint = fragment.mSavedUserVisibleHint.booleanValue();
                                fragment.mSavedUserVisibleHint = null;
                            } else {
                                fragment.mUserVisibleHint = fragment.mSavedFragmentState.getBoolean(f6485h, true);
                            }
                            if (!fragment.mUserVisibleHint) {
                                fragment.mDeferStart = true;
                                if (i5 > 2) {
                                    i5 = 2;
                                }
                            }
                        }
                        FragmentHostCallback fVar2 = this.f6510t;
                        fragment.mHost = fVar2;
                        Fragment fragment3 = this.f6512v;
                        fragment.mParentFragment = fragment3;
                        fragment.mFragmentManager = fragment3 != null ? fragment3.mChildFragmentManager : fVar2.f6464b;
                        if (fragment.mTarget != null) {
                            if (this.f6503m.get(fragment.mTarget.mWho) == fragment.mTarget) {
                                if (fragment.mTarget.mState < 1) {
                                    m37660a(fragment.mTarget, 1, 0, 0, true);
                                }
                                fragment.mTargetWho = fragment.mTarget.mWho;
                                fragment.mTarget = null;
                            } else {
                                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
                            }
                        }
                        if (fragment.mTargetWho != null) {
                            Fragment fragment4 = this.f6503m.get(fragment.mTargetWho);
                            if (fragment4 == null) {
                                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTargetWho + " that does not belong to this FragmentManager!");
                            } else if (fragment4.mState < 1) {
                                m37660a(fragment4, 1, 0, 0, true);
                            }
                        }
                        m37658a(fragment, this.f6510t.m37703i(), false);
                        fragment.performAttach();
                        if (fragment.mParentFragment == null) {
                            this.f6510t.mo37709b(fragment);
                        } else {
                            fragment.mParentFragment.onAttachFragment(fragment);
                        }
                        m37629b(fragment, this.f6510t.m37703i(), false);
                        if (!fragment.mIsCreated) {
                            m37657a(fragment, fragment.mSavedFragmentState, false);
                            fragment.performCreate(fragment.mSavedFragmentState);
                            m37628b(fragment, fragment.mSavedFragmentState, false);
                        } else {
                            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
                            fragment.mState = 1;
                        }
                    }
                case 1:
                    if (i5 > 0) {
                        m37590i(fragment);
                    }
                    if (i5 > 1) {
                        if (f6480c) {
                            Log.v(f6481d, "moveto ACTIVITY_CREATED: " + fragment);
                        }
                        if (!fragment.mFromLayout) {
                            if (fragment.mContainerId != 0) {
                                if (fragment.mContainerId == -1) {
                                    m37645a(new IllegalArgumentException("Cannot create fragment " + fragment + " for a container view with no id"));
                                }
                                viewGroup = (ViewGroup) this.f6511u.mo37718a(fragment.mContainerId);
                                if (viewGroup == null && !fragment.mRestored) {
                                    try {
                                        str = fragment.getResources().getResourceName(fragment.mContainerId);
                                    } catch (Resources.NotFoundException unused) {
                                        str = "unknown";
                                    }
                                    m37645a(new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + str + ") for fragment " + fragment));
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
                                m37656a(fragment, fragment.mView, fragment.mSavedFragmentState, false);
                                if (fragment.mView.getVisibility() != 0 || fragment.mContainer == null) {
                                    z2 = false;
                                }
                                fragment.mIsNewlyAdded = z2;
                            } else {
                                fragment.mInnerView = null;
                            }
                        }
                        fragment.performActivityCreated(fragment.mSavedFragmentState);
                        m37615c(fragment, fragment.mSavedFragmentState, false);
                        if (fragment.mView != null) {
                            fragment.restoreViewState(fragment.mSavedFragmentState);
                        }
                        fragment.mSavedFragmentState = null;
                    }
                    break;
                case 2:
                    if (i5 > 2) {
                        if (f6480c) {
                            Log.v(f6481d, "moveto STARTED: " + fragment);
                        }
                        fragment.performStart();
                        m37627b(fragment, false);
                    }
                case 3:
                    if (i5 > 3) {
                        if (f6480c) {
                            Log.v(f6481d, "moveto RESUMED: " + fragment);
                        }
                        fragment.performResume();
                        m37614c(fragment, false);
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
            Log.w(f6481d, "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + i6 + " found " + fragment.mState);
            fragment.mState = i6;
        }
    }

    /* renamed from: a */
    private void m37655a(@NonNull final Fragment fragment, @NonNull C0721a aVar, int i) {
        final View view = fragment.mView;
        final ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        fragment.setStateAfterAnimating(i);
        if (aVar.f6532a != null) {
            RunnableC0722b bVar = new RunnableC0722b(aVar.f6532a, viewGroup, view);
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
                                FragmentManagerImpl.this.m37660a(fragment, fragment.getStateAfterAnimating(), 0, 0, false);
                            }
                        }
                    });
                }
            });
            fragment.mView.startAnimation(bVar);
            return;
        }
        Animator animator = aVar.f6533b;
        fragment.setAnimator(aVar.f6533b);
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.h.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                viewGroup.endViewTransition(view);
                Animator animator3 = fragment.getAnimator();
                fragment.setAnimator(null);
                if (animator3 != null && viewGroup.indexOfChild(view) < 0) {
                    FragmentManagerImpl hVar = FragmentManagerImpl.this;
                    Fragment fragment2 = fragment;
                    hVar.m37660a(fragment2, fragment2.getStateAfterAnimating(), 0, 0, false);
                }
            }
        });
        animator.setTarget(fragment.mView);
        animator.start();
    }

    /* renamed from: h */
    void m37593h(Fragment fragment) {
        m37660a(fragment, this.f6509s, 0, 0, false);
    }

    /* renamed from: i */
    void m37590i(Fragment fragment) {
        if (fragment.mFromLayout && !fragment.mPerformedCreateView) {
            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), null, fragment.mSavedFragmentState);
            if (fragment.mView != null) {
                fragment.mInnerView = fragment.mView;
                fragment.mView.setSaveFromParentEnabled(false);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.onViewCreated(fragment.mView, fragment.mSavedFragmentState);
                m37656a(fragment, fragment.mView, fragment.mSavedFragmentState, false);
                return;
            }
            fragment.mInnerView = null;
        }
    }

    /* renamed from: j */
    void m37588j(final Fragment fragment) {
        if (fragment.mView != null) {
            C0721a a = m37659a(fragment, fragment.getNextTransition(), !fragment.mHidden, fragment.getNextTransitionStyle());
            if (a == null || a.f6533b == null) {
                if (a != null) {
                    fragment.mView.startAnimation(a.f6532a);
                    a.f6532a.start();
                }
                fragment.mView.setVisibility((!fragment.mHidden || fragment.isHideReplaced()) ? 0 : 8);
                if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                }
            } else {
                a.f6533b.setTarget(fragment.mView);
                if (!fragment.mHidden) {
                    fragment.mView.setVisibility(0);
                } else if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                } else {
                    final ViewGroup viewGroup = fragment.mContainer;
                    final View view = fragment.mView;
                    viewGroup.startViewTransition(view);
                    a.f6533b.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.h.5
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
                a.f6533b.start();
            }
        }
        if (fragment.mAdded && m37560x(fragment)) {
            this.f6514x = true;
        }
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m37586k(Fragment fragment) {
        int i;
        if (fragment != null) {
            if (this.f6503m.containsKey(fragment.mWho)) {
                int i2 = this.f6509s;
                if (!fragment.mRemoving) {
                    i = i2;
                } else if (fragment.isInBackStack()) {
                    i = Math.min(i2, 1);
                } else {
                    i = Math.min(i2, 0);
                }
                m37660a(fragment, i, fragment.getNextTransition(), fragment.getNextTransitionStyle(), false);
                if (fragment.mView != null) {
                    Fragment v = m37564v(fragment);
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
                        C0721a a = m37659a(fragment, fragment.getNextTransition(), true, fragment.getNextTransitionStyle());
                        if (a != null) {
                            if (a.f6532a != null) {
                                fragment.mView.startAnimation(a.f6532a);
                            } else {
                                a.f6533b.setTarget(fragment.mView);
                                a.f6533b.start();
                            }
                        }
                    }
                }
                if (fragment.mHiddenChanged) {
                    m37588j(fragment);
                }
            } else if (f6480c) {
                Log.v(f6481d, "Ignoring moving " + fragment + " to state " + this.f6509s + "since it is not added to " + this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37671a(int i, boolean z) {
        FragmentHostCallback fVar;
        if (this.f6510t == null && i != 0) {
            throw new IllegalStateException("No activity");
        } else if (z || i != this.f6509s) {
            this.f6509s = i;
            int size = this.f6502l.size();
            for (int i2 = 0; i2 < size; i2++) {
                m37586k(this.f6502l.get(i2));
            }
            for (Fragment fragment : this.f6503m.values()) {
                if (fragment != null && (fragment.mRemoving || fragment.mDetached)) {
                    if (!fragment.mIsNewlyAdded) {
                        m37586k(fragment);
                    }
                }
            }
            m37579o();
            if (this.f6514x && (fVar = this.f6510t) != null && this.f6509s == 4) {
                fVar.mo37708d();
                this.f6514x = false;
            }
        }
    }

    /* renamed from: o */
    void m37579o() {
        for (Fragment fragment : this.f6503m.values()) {
            if (fragment != null) {
                m37596g(fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m37584l(Fragment fragment) {
        if (this.f6503m.get(fragment.mWho) == null) {
            this.f6503m.put(fragment.mWho, fragment);
            if (fragment.mRetainInstanceChangedWhileDetached) {
                if (fragment.mRetainInstance) {
                    m37603e(fragment);
                } else {
                    m37599f(fragment);
                }
                fragment.mRetainInstanceChangedWhileDetached = false;
            }
            if (f6480c) {
                Log.v(f6481d, "Added fragment to active set " + fragment);
            }
        }
    }

    /* renamed from: m */
    void m37582m(Fragment fragment) {
        if (this.f6503m.get(fragment.mWho) != null) {
            if (f6480c) {
                Log.v(f6481d, "Removed fragment from active set " + fragment);
            }
            for (Fragment fragment2 : this.f6503m.values()) {
                if (fragment2 != null && fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
            this.f6503m.put(fragment.mWho, null);
            m37599f(fragment);
            if (fragment.mTargetWho != null) {
                fragment.mTarget = this.f6503m.get(fragment.mTargetWho);
            }
            fragment.initState();
        }
    }

    /* renamed from: a */
    public void m37653a(Fragment fragment, boolean z) {
        if (f6480c) {
            Log.v(f6481d, "add: " + fragment);
        }
        m37584l(fragment);
        if (fragment.mDetached) {
            return;
        }
        if (!this.f6502l.contains(fragment)) {
            synchronized (this.f6502l) {
                this.f6502l.add(fragment);
            }
            fragment.mAdded = true;
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (m37560x(fragment)) {
                this.f6514x = true;
            }
            if (z) {
                m37593h(fragment);
                return;
            }
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    /* renamed from: n */
    public void m37580n(Fragment fragment) {
        if (f6480c) {
            Log.v(f6481d, "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            synchronized (this.f6502l) {
                this.f6502l.remove(fragment);
            }
            if (m37560x(fragment)) {
                this.f6514x = true;
            }
            fragment.mAdded = false;
            fragment.mRemoving = true;
        }
    }

    /* renamed from: o */
    public void m37578o(Fragment fragment) {
        if (f6480c) {
            Log.v(f6481d, "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        }
    }

    /* renamed from: p */
    public void m37576p(Fragment fragment) {
        if (f6480c) {
            Log.v(f6481d, "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* renamed from: q */
    public void m37574q(Fragment fragment) {
        if (f6480c) {
            Log.v(f6481d, "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (f6480c) {
                    Log.v(f6481d, "remove from detach: " + fragment);
                }
                synchronized (this.f6502l) {
                    this.f6502l.remove(fragment);
                }
                if (m37560x(fragment)) {
                    this.f6514x = true;
                }
                fragment.mAdded = false;
            }
        }
    }

    /* renamed from: r */
    public void m37572r(Fragment fragment) {
        if (f6480c) {
            Log.v(f6481d, "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            if (!this.f6502l.contains(fragment)) {
                if (f6480c) {
                    Log.v(f6481d, "add from attach: " + fragment);
                }
                synchronized (this.f6502l) {
                    this.f6502l.add(fragment);
                }
                fragment.mAdded = true;
                if (m37560x(fragment)) {
                    this.f6514x = true;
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
    public Fragment mo37674a(int i) {
        for (int size = this.f6502l.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f6502l.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (Fragment fragment2 : this.f6503m.values()) {
            if (fragment2 != null && fragment2.mFragmentId == i) {
                return fragment2;
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: a */
    public Fragment mo37644a(@Nullable String str) {
        if (str != null) {
            for (int size = this.f6502l.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f6502l.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (Fragment fragment2 : this.f6503m.values()) {
            if (fragment2 != null && str.equals(fragment2.mTag)) {
                return fragment2;
            }
        }
        return null;
    }

    /* renamed from: b */
    public Fragment m37623b(@NonNull String str) {
        Fragment findFragmentByWho;
        for (Fragment fragment : this.f6503m.values()) {
            if (!(fragment == null || (findFragmentByWho = fragment.findFragmentByWho(str)) == null)) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* renamed from: J */
    private void m37682J() {
        if (mo37587k()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: k */
    public boolean mo37587k() {
        return this.f6515y || this.f6516z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m37646a(androidx.fragment.app.FragmentManagerImpl.AbstractC0725e r2, boolean r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L_0x0005
            r1.m37682J()
        L_0x0005:
            monitor-enter(r1)
            boolean r0 = r1.f6486A     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x0024
            androidx.fragment.app.f r0 = r1.f6510t     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x000f
            goto L_0x0024
        L_0x000f:
            java.util.ArrayList<androidx.fragment.app.h$e> r3 = r1.f6499i     // Catch: all -> 0x0030
            if (r3 != 0) goto L_0x001a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x0030
            r3.<init>()     // Catch: all -> 0x0030
            r1.f6499i = r3     // Catch: all -> 0x0030
        L_0x001a:
            java.util.ArrayList<androidx.fragment.app.h$e> r3 = r1.f6499i     // Catch: all -> 0x0030
            r3.add(r2)     // Catch: all -> 0x0030
            r1.m37577p()     // Catch: all -> 0x0030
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManagerImpl.m37646a(androidx.fragment.app.h$e, boolean):void");
    }

    /* renamed from: p */
    void m37577p() {
        synchronized (this) {
            boolean z = false;
            boolean z2 = this.f6493H != null && !this.f6493H.isEmpty();
            if (this.f6499i != null && this.f6499i.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f6510t.m37702j().removeCallbacks(this.f6494I);
                this.f6510t.m37702j().post(this.f6494I);
                m37683I();
            }
        }
    }

    /* renamed from: a */
    public int m37652a(BackStackRecord aVar) {
        synchronized (this) {
            if (this.f6507q != null && this.f6507q.size() > 0) {
                int intValue = this.f6507q.remove(this.f6507q.size() - 1).intValue();
                if (f6480c) {
                    Log.v(f6481d, "Adding back stack index " + intValue + " with " + aVar);
                }
                this.f6506p.set(intValue, aVar);
                return intValue;
            }
            if (this.f6506p == null) {
                this.f6506p = new ArrayList<>();
            }
            int size = this.f6506p.size();
            if (f6480c) {
                Log.v(f6481d, "Setting back stack index " + size + " to " + aVar);
            }
            this.f6506p.add(aVar);
            return size;
        }
    }

    /* renamed from: a */
    public void m37672a(int i, BackStackRecord aVar) {
        synchronized (this) {
            if (this.f6506p == null) {
                this.f6506p = new ArrayList<>();
            }
            int size = this.f6506p.size();
            if (i < size) {
                if (f6480c) {
                    Log.v(f6481d, "Setting back stack index " + i + " to " + aVar);
                }
                this.f6506p.set(i, aVar);
            } else {
                while (size < i) {
                    this.f6506p.add(null);
                    if (this.f6507q == null) {
                        this.f6507q = new ArrayList<>();
                    }
                    if (f6480c) {
                        Log.v(f6481d, "Adding available back stack index " + size);
                    }
                    this.f6507q.add(Integer.valueOf(size));
                    size++;
                }
                if (f6480c) {
                    Log.v(f6481d, "Adding back stack index " + i + " with " + aVar);
                }
                this.f6506p.add(aVar);
            }
        }
    }

    /* renamed from: d */
    public void m37610d(int i) {
        synchronized (this) {
            this.f6506p.set(i, null);
            if (this.f6507q == null) {
                this.f6507q = new ArrayList<>();
            }
            if (f6480c) {
                Log.v(f6481d, "Freeing back stack index " + i);
            }
            this.f6507q.add(Integer.valueOf(i));
        }
    }

    /* renamed from: d */
    private void m37606d(boolean z) {
        if (this.f6500j) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f6510t == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        } else if (Looper.myLooper() == this.f6510t.m37702j().getLooper()) {
            if (!z) {
                m37682J();
            }
            if (this.f6488C == null) {
                this.f6488C = new ArrayList<>();
                this.f6489D = new ArrayList<>();
            }
            this.f6500j = true;
            try {
                m37640a((ArrayList<BackStackRecord>) null, (ArrayList<Boolean>) null);
            } finally {
                this.f6500j = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    /* renamed from: b */
    public void m37624b(AbstractC0725e eVar, boolean z) {
        if (!z || (this.f6510t != null && !this.f6486A)) {
            m37606d(z);
            if (eVar.mo37555a(this.f6488C, this.f6489D)) {
                this.f6500j = true;
                try {
                    m37621b(this.f6488C, this.f6489D);
                } finally {
                    m37681K();
                }
            }
            m37683I();
            m37573r();
            m37678N();
        }
    }

    /* renamed from: K */
    private void m37681K() {
        this.f6500j = false;
        this.f6489D.clear();
        this.f6488C.clear();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: q */
    public boolean m37575q() {
        m37606d(true);
        boolean z = false;
        while (m37613c(this.f6488C, this.f6489D)) {
            this.f6500j = true;
            try {
                m37621b(this.f6488C, this.f6489D);
                m37681K();
                z = true;
            } catch (Throwable th) {
                m37681K();
                throw th;
            }
        }
        m37683I();
        m37573r();
        m37678N();
        return z;
    }

    /* renamed from: a */
    private void m37640a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<C0727g> arrayList3 = this.f6493H;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C0727g gVar = this.f6493H.get(i);
            if (arrayList != null && !gVar.f6549a && (indexOf2 = arrayList.indexOf(gVar.f6550b)) != -1 && arrayList2.get(indexOf2).booleanValue()) {
                this.f6493H.remove(i);
                i--;
                size--;
                gVar.m37550e();
            } else if (gVar.m37552c() || (arrayList != null && gVar.f6550b.m37775a(arrayList, 0, arrayList.size()))) {
                this.f6493H.remove(i);
                i--;
                size--;
                if (arrayList == null || gVar.f6549a || (indexOf = arrayList.indexOf(gVar.f6550b)) == -1 || !arrayList2.get(indexOf).booleanValue()) {
                    gVar.m37551d();
                } else {
                    gVar.m37550e();
                }
            }
            i++;
        }
    }

    /* renamed from: b */
    private void m37621b(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                throw new IllegalStateException("Internal error with the back stack records");
            }
            m37640a(arrayList, arrayList2);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                if (!arrayList.get(i).f6603F) {
                    if (i2 != i) {
                        m37639a(arrayList, arrayList2, i2, i);
                    }
                    i2 = i + 1;
                    if (arrayList2.get(i).booleanValue()) {
                        while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f6603F) {
                            i2++;
                        }
                    }
                    m37639a(arrayList, arrayList2, i, i2);
                    i = i2 - 1;
                }
                i++;
            }
            if (i2 != size) {
                m37639a(arrayList, arrayList2, i2, size);
            }
        }
    }

    /* renamed from: a */
    private void m37639a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4 = i;
        boolean z = arrayList.get(i4).f6603F;
        ArrayList<Fragment> arrayList3 = this.f6490E;
        if (arrayList3 == null) {
            this.f6490E = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f6490E.addAll(this.f6502l);
        Fragment i5 = mo37591i();
        boolean z2 = false;
        for (int i6 = i4; i6 < i2; i6++) {
            BackStackRecord aVar = arrayList.get(i6);
            if (!arrayList2.get(i6).booleanValue()) {
                i5 = aVar.m37774a(this.f6490E, i5);
            } else {
                i5 = aVar.m37770b(this.f6490E, i5);
            }
            z2 = z2 || aVar.f6612w;
        }
        this.f6490E.clear();
        if (!z) {
            FragmentTransition.m37487a(this, arrayList, arrayList2, i, i2, false);
        }
        m37620b(arrayList, arrayList2, i, i2);
        if (z) {
            ArraySet<Fragment> bVar = new ArraySet<>();
            m37631b(bVar);
            int a = m37638a(arrayList, arrayList2, i, i2, bVar);
            m37662a(bVar);
            i3 = a;
        } else {
            i3 = i2;
        }
        if (i3 != i4 && z) {
            FragmentTransition.m37487a(this, arrayList, arrayList2, i, i3, true);
            m37671a(this.f6509s, true);
        }
        while (i4 < i2) {
            BackStackRecord aVar2 = arrayList.get(i4);
            if (arrayList2.get(i4).booleanValue() && aVar2.f6459d >= 0) {
                m37610d(aVar2.f6459d);
                aVar2.f6459d = -1;
            }
            aVar2.m37768f();
            i4++;
        }
        if (z2) {
            m37571s();
        }
    }

    /* renamed from: a */
    private void m37662a(ArraySet<Fragment> bVar) {
        int size = bVar.size();
        for (int i = 0; i < size; i++) {
            Fragment b = bVar.m42303b(i);
            if (!b.mAdded) {
                View requireView = b.requireView();
                b.mPostponedAlpha = requireView.getAlpha();
                requireView.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: a */
    private int m37638a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, ArraySet<Fragment> bVar) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            BackStackRecord aVar = arrayList.get(i4);
            boolean booleanValue = arrayList2.get(i4).booleanValue();
            if (aVar.m37766l() && !aVar.m37775a(arrayList, i4 + 1, i2)) {
                if (this.f6493H == null) {
                    this.f6493H = new ArrayList<>();
                }
                C0727g gVar = new C0727g(aVar, booleanValue);
                this.f6493H.add(gVar);
                aVar.m37778a(gVar);
                if (booleanValue) {
                    aVar.m37767k();
                } else {
                    aVar.m37769b(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, aVar);
                }
                m37631b(bVar);
            }
        }
        return i3;
    }

    /* renamed from: a */
    void m37651a(BackStackRecord aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.m37769b(z3);
        } else {
            aVar.m37767k();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            FragmentTransition.m37487a(this, (ArrayList<BackStackRecord>) arrayList, (ArrayList<Boolean>) arrayList2, 0, 1, true);
        }
        if (z3) {
            m37671a(this.f6509s, true);
        }
        for (Fragment fragment : this.f6503m.values()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && aVar.m37772b(fragment.mContainerId)) {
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
    private Fragment m37564v(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        View view = fragment.mView;
        if (viewGroup == null || view == null) {
            return null;
        }
        for (int indexOf = this.f6502l.indexOf(fragment) - 1; indexOf >= 0; indexOf--) {
            Fragment fragment2 = this.f6502l.get(indexOf);
            if (fragment2.mContainer == viewGroup && fragment2.mView != null) {
                return fragment2;
            }
        }
        return null;
    }

    /* renamed from: b */
    private static void m37620b(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            BackStackRecord aVar = arrayList.get(i);
            boolean z = true;
            if (arrayList2.get(i).booleanValue()) {
                aVar.m37779a(-1);
                if (i != i2 - 1) {
                    z = false;
                }
                aVar.m37769b(z);
            } else {
                aVar.m37779a(1);
                aVar.m37767k();
            }
            i++;
        }
    }

    /* renamed from: b */
    private void m37631b(ArraySet<Fragment> bVar) {
        int i = this.f6509s;
        if (i >= 1) {
            int min = Math.min(i, 3);
            int size = this.f6502l.size();
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = this.f6502l.get(i2);
                if (fragment.mState < min) {
                    m37660a(fragment, min, fragment.getNextAnim(), fragment.getNextTransition(), false);
                    if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                        bVar.add(fragment);
                    }
                }
            }
        }
    }

    /* renamed from: L */
    private void m37680L() {
        if (this.f6493H != null) {
            while (!this.f6493H.isEmpty()) {
                this.f6493H.remove(0).m37551d();
            }
        }
    }

    /* renamed from: M */
    private void m37679M() {
        for (Fragment fragment : this.f6503m.values()) {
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
                    m37660a(fragment, stateAfterAnimating, 0, 0, false);
                } else if (fragment.getAnimator() != null) {
                    fragment.getAnimator().end();
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m37613c(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this) {
            if (!(this.f6499i == null || this.f6499i.size() == 0)) {
                int size = this.f6499i.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    z |= this.f6499i.get(i).mo37555a(arrayList, arrayList2);
                }
                this.f6499i.clear();
                this.f6510t.m37702j().removeCallbacks(this.f6494I);
                return z;
            }
            return false;
        }
    }

    /* renamed from: r */
    void m37573r() {
        if (this.f6487B) {
            this.f6487B = false;
            m37579o();
        }
    }

    /* renamed from: s */
    void m37571s() {
        if (this.f6508r != null) {
            for (int i = 0; i < this.f6508r.size(); i++) {
                this.f6508r.get(i).m37692a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m37626b(BackStackRecord aVar) {
        if (this.f6504n == null) {
            this.f6504n = new ArrayList<>();
        }
        this.f6504n.add(aVar);
    }

    /* renamed from: a */
    boolean m37637a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int i3;
        ArrayList<BackStackRecord> arrayList3 = this.f6504n;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f6504n.remove(size));
            arrayList2.add(true);
        } else {
            if (str != null || i >= 0) {
                i3 = this.f6504n.size() - 1;
                while (i3 >= 0) {
                    BackStackRecord aVar = this.f6504n.get(i3);
                    if ((str != null && str.equals(aVar.mo37693m())) || (i >= 0 && i == aVar.f6459d)) {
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
                        BackStackRecord aVar2 = this.f6504n.get(i3);
                        if ((str == null || !str.equals(aVar2.mo37693m())) && (i < 0 || i != aVar2.f6459d)) {
                            break;
                        }
                        i3--;
                    }
                }
            } else {
                i3 = -1;
            }
            if (i3 == this.f6504n.size() - 1) {
                return false;
            }
            for (int size2 = this.f6504n.size() - 1; size2 > i3; size2--) {
                arrayList.add(this.f6504n.remove(size2));
                arrayList2.add(true);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: t */
    public FragmentManagerNonConfig m37569t() {
        if (this.f6510t instanceof ViewModelStoreOwner) {
            m37645a(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        }
        return this.f6498V.m37538d();
    }

    /* renamed from: s */
    void m37570s(Fragment fragment) {
        if (fragment.mInnerView != null) {
            SparseArray<Parcelable> sparseArray = this.f6492G;
            if (sparseArray == null) {
                this.f6492G = new SparseArray<>();
            } else {
                sparseArray.clear();
            }
            fragment.mInnerView.saveHierarchyState(this.f6492G);
            if (this.f6492G.size() > 0) {
                fragment.mSavedViewState = this.f6492G;
                this.f6492G = null;
            }
        }
    }

    /* renamed from: t */
    Bundle m37568t(Fragment fragment) {
        Bundle bundle;
        if (this.f6491F == null) {
            this.f6491F = new Bundle();
        }
        fragment.performSaveInstanceState(this.f6491F);
        m37608d(fragment, this.f6491F, false);
        if (!this.f6491F.isEmpty()) {
            bundle = this.f6491F;
            this.f6491F = null;
        } else {
            bundle = null;
        }
        if (fragment.mView != null) {
            m37570s(fragment);
        }
        if (fragment.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray(f6484g, fragment.mSavedViewState);
        }
        if (!fragment.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean(f6485h, fragment.mUserVisibleHint);
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public Parcelable m37567u() {
        ArrayList<String> arrayList;
        int size;
        m37680L();
        m37679M();
        m37575q();
        this.f6515y = true;
        BackStackState[] backStackStateArr = null;
        if (this.f6503m.isEmpty()) {
            return null;
        }
        ArrayList<FragmentState> arrayList2 = new ArrayList<>(this.f6503m.size());
        boolean z = false;
        for (Fragment fragment : this.f6503m.values()) {
            if (fragment != null) {
                if (fragment.mFragmentManager != this) {
                    m37645a(new IllegalStateException("Failure saving state: active " + fragment + " was removed from the FragmentManager"));
                }
                FragmentState fragmentState = new FragmentState(fragment);
                arrayList2.add(fragmentState);
                if (fragment.mState <= 0 || fragmentState.f6440m != null) {
                    fragmentState.f6440m = fragment.mSavedFragmentState;
                } else {
                    fragmentState.f6440m = m37568t(fragment);
                    if (fragment.mTargetWho != null) {
                        Fragment fragment2 = this.f6503m.get(fragment.mTargetWho);
                        if (fragment2 == null) {
                            m37645a(new IllegalStateException("Failure saving state: " + fragment + " has target not in fragment manager: " + fragment.mTargetWho));
                        }
                        if (fragmentState.f6440m == null) {
                            fragmentState.f6440m = new Bundle();
                        }
                        mo37668a(fragmentState.f6440m, f6483f, fragment2);
                        if (fragment.mTargetRequestCode != 0) {
                            fragmentState.f6440m.putInt(f6482e, fragment.mTargetRequestCode);
                        }
                    }
                }
                if (f6480c) {
                    Log.v(f6481d, "Saved state of " + fragment + ": " + fragmentState.f6440m);
                }
                z = true;
            }
        }
        if (!z) {
            if (f6480c) {
                Log.v(f6481d, "saveAllState: no fragments!");
            }
            return null;
        }
        int size2 = this.f6502l.size();
        if (size2 > 0) {
            arrayList = new ArrayList<>(size2);
            Iterator<Fragment> it = this.f6502l.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.mWho);
                if (next.mFragmentManager != this) {
                    m37645a(new IllegalStateException("Failure saving state: active " + next + " was removed from the FragmentManager"));
                }
                if (f6480c) {
                    Log.v(f6481d, "saveAllState: adding fragment (" + next.mWho + "): " + next);
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList<BackStackRecord> arrayList3 = this.f6504n;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i = 0; i < size; i++) {
                backStackStateArr[i] = new BackStackState(this.f6504n.get(i));
                if (f6480c) {
                    Log.v(f6481d, "saveAllState: adding back stack #" + i + ": " + this.f6504n.get(i));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f6423a = arrayList2;
        fragmentManagerState.f6424b = arrayList;
        fragmentManagerState.f6425c = backStackStateArr;
        Fragment fragment3 = this.f6513w;
        if (fragment3 != null) {
            fragmentManagerState.f6426d = fragment3.mWho;
        }
        fragmentManagerState.f6427e = this.f6501k;
        return fragmentManagerState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37666a(Parcelable parcelable, FragmentManagerNonConfig iVar) {
        if (this.f6510t instanceof ViewModelStoreOwner) {
            m37645a(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        }
        this.f6498V.m37544a(iVar);
        m37667a(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37667a(Parcelable parcelable) {
        FragmentState fragmentState;
        if (parcelable != null) {
            FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
            if (fragmentManagerState.f6423a != null) {
                for (Fragment fragment : this.f6498V.m37540c()) {
                    if (f6480c) {
                        Log.v(f6481d, "restoreSaveState: re-attaching retained " + fragment);
                    }
                    Iterator<FragmentState> it = fragmentManagerState.f6423a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            fragmentState = null;
                            break;
                        }
                        fragmentState = it.next();
                        if (fragmentState.f6429b.equals(fragment.mWho)) {
                            break;
                        }
                    }
                    if (fragmentState == null) {
                        if (f6480c) {
                            Log.v(f6481d, "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f6423a);
                        }
                        m37660a(fragment, 1, 0, 0, false);
                        fragment.mRemoving = true;
                        m37660a(fragment, 0, 0, 0, false);
                    } else {
                        fragmentState.f6441n = fragment;
                        fragment.mSavedViewState = null;
                        fragment.mBackStackNesting = 0;
                        fragment.mInLayout = false;
                        fragment.mAdded = false;
                        fragment.mTargetWho = fragment.mTarget != null ? fragment.mTarget.mWho : null;
                        fragment.mTarget = null;
                        if (fragmentState.f6440m != null) {
                            fragmentState.f6440m.setClassLoader(this.f6510t.m37703i().getClassLoader());
                            fragment.mSavedViewState = fragmentState.f6440m.getSparseParcelableArray(f6484g);
                            fragment.mSavedFragmentState = fragmentState.f6440m;
                        }
                    }
                }
                this.f6503m.clear();
                Iterator<FragmentState> it2 = fragmentManagerState.f6423a.iterator();
                while (it2.hasNext()) {
                    FragmentState next = it2.next();
                    if (next != null) {
                        Fragment a = next.m37792a(this.f6510t.m37703i().getClassLoader(), mo37589j());
                        a.mFragmentManager = this;
                        if (f6480c) {
                            Log.v(f6481d, "restoreSaveState: active (" + a.mWho + "): " + a);
                        }
                        this.f6503m.put(a.mWho, a);
                        next.f6441n = null;
                    }
                }
                this.f6502l.clear();
                if (fragmentManagerState.f6424b != null) {
                    Iterator<String> it3 = fragmentManagerState.f6424b.iterator();
                    while (it3.hasNext()) {
                        String next2 = it3.next();
                        Fragment fragment2 = this.f6503m.get(next2);
                        if (fragment2 == null) {
                            m37645a(new IllegalStateException("No instantiated fragment for (" + next2 + ")"));
                        }
                        fragment2.mAdded = true;
                        if (f6480c) {
                            Log.v(f6481d, "restoreSaveState: added (" + next2 + "): " + fragment2);
                        }
                        if (!this.f6502l.contains(fragment2)) {
                            synchronized (this.f6502l) {
                                this.f6502l.add(fragment2);
                            }
                        } else {
                            throw new IllegalStateException("Already added " + fragment2);
                        }
                    }
                }
                if (fragmentManagerState.f6425c != null) {
                    this.f6504n = new ArrayList<>(fragmentManagerState.f6425c.length);
                    for (int i = 0; i < fragmentManagerState.f6425c.length; i++) {
                        BackStackRecord a2 = fragmentManagerState.f6425c[i].m37801a(this);
                        if (f6480c) {
                            Log.v(f6481d, "restoreAllState: back stack #" + i + " (index " + a2.f6459d + "): " + a2);
                            PrintWriter printWriter = new PrintWriter(new LogWriter(f6481d));
                            a2.m37776a("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f6504n.add(a2);
                        if (a2.f6459d >= 0) {
                            m37672a(a2.f6459d, a2);
                        }
                    }
                } else {
                    this.f6504n = null;
                }
                if (fragmentManagerState.f6426d != null) {
                    this.f6513w = this.f6503m.get(fragmentManagerState.f6426d);
                    m37562w(this.f6513w);
                }
                this.f6501k = fragmentManagerState.f6427e;
            }
        }
    }

    /* renamed from: N */
    private void m37678N() {
        this.f6503m.values().removeAll(Collections.singleton(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m37650a(@NonNull FragmentHostCallback fVar, @NonNull FragmentContainer cVar, @Nullable Fragment fragment) {
        if (this.f6510t == null) {
            this.f6510t = fVar;
            this.f6511u = cVar;
            this.f6512v = fragment;
            if (this.f6512v != null) {
                m37683I();
            }
            if (fVar instanceof OnBackPressedDispatcherOwner) {
                OnBackPressedDispatcherOwner cVar2 = (OnBackPressedDispatcherOwner) fVar;
                this.f6495S = cVar2.getOnBackPressedDispatcher();
                Fragment fragment2 = cVar2;
                if (fragment != null) {
                    fragment2 = fragment;
                }
                this.f6495S.m43848a(fragment2, this.f6496T);
            }
            if (fragment != null) {
                this.f6498V = fragment.mFragmentManager.m37609d(fragment);
            } else if (fVar instanceof ViewModelStoreOwner) {
                this.f6498V = FragmentManagerViewModel.m37543a(((ViewModelStoreOwner) fVar).getViewModelStore());
            } else {
                this.f6498V = new FragmentManagerViewModel(false);
            }
        } else {
            throw new IllegalStateException("Already attached");
        }
    }

    /* renamed from: v */
    public void m37565v() {
        this.f6515y = false;
        this.f6516z = false;
        int size = this.f6502l.size();
        for (int i = 0; i < size; i++) {
            Fragment fragment = this.f6502l.get(i);
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* renamed from: w */
    public void m37563w() {
        this.f6515y = false;
        this.f6516z = false;
        m37600f(1);
    }

    /* renamed from: x */
    public void m37561x() {
        this.f6515y = false;
        this.f6516z = false;
        m37600f(2);
    }

    /* renamed from: y */
    public void m37559y() {
        this.f6515y = false;
        this.f6516z = false;
        m37600f(3);
    }

    /* renamed from: z */
    public void m37558z() {
        this.f6515y = false;
        this.f6516z = false;
        m37600f(4);
    }

    /* renamed from: A */
    public void m37691A() {
        m37600f(3);
    }

    /* renamed from: B */
    public void m37690B() {
        this.f6516z = true;
        m37600f(2);
    }

    /* renamed from: C */
    public void m37689C() {
        m37600f(1);
    }

    /* renamed from: D */
    public void m37688D() {
        this.f6486A = true;
        m37575q();
        m37600f(0);
        this.f6510t = null;
        this.f6511u = null;
        this.f6512v = null;
        if (this.f6495S != null) {
            this.f6496T.m43841b();
            this.f6495S = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: f */
    private void m37600f(int i) {
        try {
            this.f6500j = true;
            m37671a(i, false);
            this.f6500j = false;
            m37575q();
        } catch (Throwable th) {
            this.f6500j = false;
            throw th;
        }
    }

    /* renamed from: b */
    public void m37619b(boolean z) {
        for (int size = this.f6502l.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f6502l.get(size);
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
            }
        }
    }

    /* renamed from: c */
    public void m37612c(boolean z) {
        for (int size = this.f6502l.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f6502l.get(size);
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
            }
        }
    }

    /* renamed from: a */
    public void m37670a(@NonNull Configuration configuration) {
        for (int i = 0; i < this.f6502l.size(); i++) {
            Fragment fragment = this.f6502l.get(i);
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    /* renamed from: E */
    public void m37687E() {
        for (int i = 0; i < this.f6502l.size(); i++) {
            Fragment fragment = this.f6502l.get(i);
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    /* renamed from: a */
    public boolean m37664a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f6509s < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (int i = 0; i < this.f6502l.size(); i++) {
            Fragment fragment = this.f6502l.get(i);
            if (fragment != null && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f6505o != null) {
            for (int i2 = 0; i2 < this.f6505o.size(); i2++) {
                Fragment fragment2 = this.f6505o.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f6505o = arrayList;
        return z;
    }

    /* renamed from: a */
    public boolean m37665a(@NonNull Menu menu) {
        if (this.f6509s < 1) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < this.f6502l.size(); i++) {
            Fragment fragment = this.f6502l.get(i);
            if (fragment != null && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    public boolean m37663a(@NonNull MenuItem menuItem) {
        if (this.f6509s < 1) {
            return false;
        }
        for (int i = 0; i < this.f6502l.size(); i++) {
            Fragment fragment = this.f6502l.get(i);
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m37632b(@NonNull MenuItem menuItem) {
        if (this.f6509s < 1) {
            return false;
        }
        for (int i = 0; i < this.f6502l.size(); i++) {
            Fragment fragment = this.f6502l.get(i);
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m37633b(@NonNull Menu menu) {
        if (this.f6509s >= 1) {
            for (int i = 0; i < this.f6502l.size(); i++) {
                Fragment fragment = this.f6502l.get(i);
                if (fragment != null) {
                    fragment.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    /* renamed from: u */
    public void m37566u(Fragment fragment) {
        if (fragment == null || (this.f6503m.get(fragment.mWho) == fragment && (fragment.mHost == null || fragment.getFragmentManager() == this))) {
            Fragment fragment2 = this.f6513w;
            this.f6513w = fragment;
            m37562w(fragment2);
            m37562w(this.f6513w);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: w */
    private void m37562w(@Nullable Fragment fragment) {
        if (fragment != null && this.f6503m.get(fragment.mWho) == fragment) {
            fragment.performPrimaryNavigationFragmentChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public void m37686F() {
        m37683I();
        m37562w(this.f6513w);
    }

    @Override // androidx.fragment.app.FragmentManager
    @Nullable
    /* renamed from: i */
    public Fragment mo37591i() {
        return this.f6513w;
    }

    /* renamed from: a */
    public void m37654a(Fragment fragment, Lifecycle.State state) {
        if (this.f6503m.get(fragment.mWho) == fragment && (fragment.mHost == null || fragment.getFragmentManager() == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    @Override // androidx.fragment.app.FragmentManager
    @NonNull
    /* renamed from: j */
    public FragmentFactory mo37589j() {
        if (super.mo37589j() == f6468a) {
            Fragment fragment = this.f6512v;
            if (fragment != null) {
                return fragment.mFragmentManager.mo37589j();
            }
            m37701a(new FragmentFactory() { // from class: androidx.fragment.app.h.6
                @Override // androidx.fragment.app.FragmentFactory
                @NonNull
                /* renamed from: c */
                public Fragment mo37556c(@NonNull ClassLoader classLoader, @NonNull String str) {
                    return FragmentManagerImpl.this.f6510t.m37765a(FragmentManagerImpl.this.f6510t.m37703i(), str, (Bundle) null);
                }
            });
        }
        return super.mo37589j();
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo37648a(@NonNull FragmentManager.AbstractC0712b bVar, boolean z) {
        this.f6497U.add(new C0723c(bVar, z));
    }

    @Override // androidx.fragment.app.FragmentManager
    /* renamed from: a */
    public void mo37649a(@NonNull FragmentManager.AbstractC0712b bVar) {
        synchronized (this.f6497U) {
            int i = 0;
            int size = this.f6497U.size();
            while (true) {
                if (i >= size) {
                    break;
                } else if (this.f6497U.get(i).f6539a == bVar) {
                    this.f6497U.remove(i);
                    break;
                } else {
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    void m37658a(@NonNull Fragment fragment, @NonNull Context context, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37658a(fragment, context, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentPreAttached(this, fragment, context);
            }
        }
    }

    /* renamed from: b */
    void m37629b(@NonNull Fragment fragment, @NonNull Context context, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37629b(fragment, context, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentAttached(this, fragment, context);
            }
        }
    }

    /* renamed from: a */
    void m37657a(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37657a(fragment, bundle, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentPreCreated(this, fragment, bundle);
            }
        }
    }

    /* renamed from: b */
    void m37628b(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37628b(fragment, bundle, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentCreated(this, fragment, bundle);
            }
        }
    }

    /* renamed from: c */
    void m37615c(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37615c(fragment, bundle, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentActivityCreated(this, fragment, bundle);
            }
        }
    }

    /* renamed from: a */
    void m37656a(@NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37656a(fragment, view, bundle, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentViewCreated(this, fragment, view, bundle);
            }
        }
    }

    /* renamed from: b */
    void m37627b(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37627b(fragment, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentStarted(this, fragment);
            }
        }
    }

    /* renamed from: c */
    void m37614c(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37614c(fragment, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentResumed(this, fragment);
            }
        }
    }

    /* renamed from: d */
    void m37607d(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37607d(fragment, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentPaused(this, fragment);
            }
        }
    }

    /* renamed from: e */
    void m37602e(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37602e(fragment, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentStopped(this, fragment);
            }
        }
    }

    /* renamed from: d */
    void m37608d(@NonNull Fragment fragment, @NonNull Bundle bundle, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37608d(fragment, bundle, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentSaveInstanceState(this, fragment, bundle);
            }
        }
    }

    /* renamed from: f */
    void m37598f(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37598f(fragment, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentViewDestroyed(this, fragment);
            }
        }
    }

    /* renamed from: g */
    void m37595g(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37595g(fragment, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentDestroyed(this, fragment);
            }
        }
    }

    /* renamed from: h */
    void m37592h(@NonNull Fragment fragment, boolean z) {
        Fragment fragment2 = this.f6512v;
        if (fragment2 != null) {
            FragmentManager fragmentManager = fragment2.getFragmentManager();
            if (fragmentManager instanceof FragmentManagerImpl) {
                ((FragmentManagerImpl) fragmentManager).m37592h(fragment, true);
            }
        }
        Iterator<C0723c> it = this.f6497U.iterator();
        while (it.hasNext()) {
            C0723c next = it.next();
            if (!z || next.f6540b) {
                next.f6539a.onFragmentDetached(this, fragment);
            }
        }
    }

    /* renamed from: G */
    boolean m37685G() {
        boolean z = false;
        for (Fragment fragment : this.f6503m.values()) {
            if (fragment != null) {
                z = m37560x(fragment);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    private boolean m37560x(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.m37685G();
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0724d.f6541a);
        int i = 0;
        String string = attributeValue == null ? obtainStyledAttributes.getString(0) : attributeValue;
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string2 = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (string == null || !FragmentFactory.m37722a(context.getClassLoader(), string)) {
            return null;
        }
        if (view != null) {
            i = view.getId();
        }
        if (i == -1 && resourceId == -1 && string2 == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + string);
        }
        if (resourceId != -1) {
            fragment2 = mo37674a(resourceId);
        }
        if (fragment2 == null && string2 != null) {
            fragment2 = mo37644a(string2);
        }
        if (fragment2 == null && i != -1) {
            fragment2 = mo37674a(i);
        }
        if (f6480c) {
            Log.v(f6481d, "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + string + " existing=" + fragment2);
        }
        if (fragment2 == null) {
            Fragment c = mo37589j().mo37556c(context.getClassLoader(), string);
            c.mFromLayout = true;
            c.mFragmentId = resourceId != 0 ? resourceId : i;
            c.mContainerId = i;
            c.mTag = string2;
            c.mInLayout = true;
            c.mFragmentManager = this;
            FragmentHostCallback fVar = this.f6510t;
            c.mHost = fVar;
            c.onInflate(fVar.m37703i(), attributeSet, c.mSavedFragmentState);
            m37653a(c, true);
            fragment = c;
        } else if (!fragment2.mInLayout) {
            fragment2.mInLayout = true;
            FragmentHostCallback fVar2 = this.f6510t;
            fragment2.mHost = fVar2;
            fragment2.onInflate(fVar2.m37703i(), attributeSet, fragment2.mSavedFragmentState);
            fragment = fragment2;
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(i) + " with another fragment for " + string);
        }
        if (this.f6509s >= 1 || !fragment.mFromLayout) {
            m37593h(fragment);
        } else {
            m37660a(fragment, 1, 0, 0, false);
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
    public static class C0724d {

        /* renamed from: a */
        public static final int[] f6541a = {16842755, 16842960, 16842961};

        /* renamed from: b */
        public static final int f6542b = 1;

        /* renamed from: c */
        public static final int f6543c = 0;

        /* renamed from: d */
        public static final int f6544d = 2;

        private C0724d() {
        }
    }

    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$f */
    /* loaded from: classes.dex */
    private class C0726f implements AbstractC0725e {

        /* renamed from: a */
        final String f6545a;

        /* renamed from: b */
        final int f6546b;

        /* renamed from: c */
        final int f6547c;

        C0726f(String str, int i, int i2) {
            this.f6545a = str;
            this.f6546b = i;
            this.f6547c = i2;
        }

        @Override // androidx.fragment.app.FragmentManagerImpl.AbstractC0725e
        /* renamed from: a */
        public boolean mo37555a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            if (FragmentManagerImpl.this.f6513w == null || this.f6546b >= 0 || this.f6545a != null || !FragmentManagerImpl.this.f6513w.getChildFragmentManager().mo37605e()) {
                return FragmentManagerImpl.this.m37637a(arrayList, arrayList2, this.f6545a, this.f6546b, this.f6547c);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$g */
    /* loaded from: classes.dex */
    public static class C0727g implements Fragment.AbstractC0703b {

        /* renamed from: a */
        final boolean f6549a;

        /* renamed from: b */
        final BackStackRecord f6550b;

        /* renamed from: c */
        private int f6551c;

        C0727g(BackStackRecord aVar, boolean z) {
            this.f6549a = z;
            this.f6550b = aVar;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0703b
        /* renamed from: a */
        public void mo37554a() {
            this.f6551c--;
            if (this.f6551c == 0) {
                this.f6550b.f6457b.m37577p();
            }
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0703b
        /* renamed from: b */
        public void mo37553b() {
            this.f6551c++;
        }

        /* renamed from: c */
        public boolean m37552c() {
            return this.f6551c == 0;
        }

        /* renamed from: d */
        public void m37551d() {
            boolean z = this.f6551c > 0;
            FragmentManagerImpl hVar = this.f6550b.f6457b;
            int size = hVar.f6502l.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = hVar.f6502l.get(i);
                fragment.setOnStartEnterTransitionListener(null);
                if (z && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            this.f6550b.f6457b.m37651a(this.f6550b, this.f6549a, !z, true);
        }

        /* renamed from: e */
        public void m37550e() {
            this.f6550b.f6457b.m37651a(this.f6550b, this.f6549a, false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$a */
    /* loaded from: classes.dex */
    public static class C0721a {

        /* renamed from: a */
        public final Animation f6532a;

        /* renamed from: b */
        public final Animator f6533b;

        C0721a(Animation animation) {
            this.f6532a = animation;
            this.f6533b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        C0721a(Animator animator) {
            this.f6532a = null;
            this.f6533b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManagerImpl.java */
    /* renamed from: androidx.fragment.app.h$b */
    /* loaded from: classes.dex */
    public static class RunnableC0722b extends AnimationSet implements Runnable {

        /* renamed from: a */
        private final ViewGroup f6534a;

        /* renamed from: b */
        private final View f6535b;

        /* renamed from: c */
        private boolean f6536c;

        /* renamed from: d */
        private boolean f6537d;

        /* renamed from: e */
        private boolean f6538e = true;

        RunnableC0722b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f6534a = viewGroup;
            this.f6535b = view;
            addAnimation(animation);
            this.f6534a.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f6538e = true;
            if (this.f6536c) {
                return !this.f6537d;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f6536c = true;
                OneShotPreDrawListener.m38317a(this.f6534a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.f6538e = true;
            if (this.f6536c) {
                return !this.f6537d;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f6536c = true;
                OneShotPreDrawListener.m38317a(this.f6534a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f6536c || !this.f6538e) {
                this.f6534a.endViewTransition(this.f6535b);
                this.f6537d = true;
                return;
            }
            this.f6538e = false;
            this.f6534a.post(this);
        }
    }
}
