package androidx.fragment.app;

import android.view.View;
import androidx.annotation.AnimRes;
import androidx.annotation.AnimatorRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.m */
/* loaded from: classes.dex */
public abstract class FragmentTransaction {

    /* renamed from: H */
    public static final int f6580H = 4096;

    /* renamed from: I */
    public static final int f6581I = 8192;

    /* renamed from: J */
    public static final int f6582J = -1;

    /* renamed from: K */
    public static final int f6583K = 0;

    /* renamed from: L */
    public static final int f6584L = 4097;

    /* renamed from: M */
    public static final int f6585M = 8194;

    /* renamed from: N */
    public static final int f6586N = 4099;

    /* renamed from: e */
    static final int f6587e = 0;

    /* renamed from: f */
    static final int f6588f = 1;

    /* renamed from: g */
    static final int f6589g = 2;

    /* renamed from: h */
    static final int f6590h = 3;

    /* renamed from: i */
    static final int f6591i = 4;

    /* renamed from: j */
    static final int f6592j = 5;

    /* renamed from: k */
    static final int f6593k = 6;

    /* renamed from: l */
    static final int f6594l = 7;

    /* renamed from: m */
    static final int f6595m = 8;

    /* renamed from: n */
    static final int f6596n = 9;

    /* renamed from: o */
    static final int f6597o = 10;

    /* renamed from: A */
    CharSequence f6598A;

    /* renamed from: B */
    int f6599B;

    /* renamed from: C */
    CharSequence f6600C;

    /* renamed from: D */
    ArrayList<String> f6601D;

    /* renamed from: E */
    ArrayList<String> f6602E;

    /* renamed from: G */
    ArrayList<Runnable> f6604G;

    /* renamed from: q */
    int f6606q;

    /* renamed from: r */
    int f6607r;

    /* renamed from: s */
    int f6608s;

    /* renamed from: t */
    int f6609t;

    /* renamed from: u */
    int f6610u;

    /* renamed from: v */
    int f6611v;

    /* renamed from: w */
    boolean f6612w;
    @Nullable

    /* renamed from: y */
    String f6614y;

    /* renamed from: z */
    int f6615z;

    /* renamed from: p */
    ArrayList<C0729a> f6605p = new ArrayList<>();

    /* renamed from: x */
    boolean f6613x = true;

    /* renamed from: F */
    boolean f6603F = false;

    /* renamed from: g */
    public abstract int mo37504g();

    /* renamed from: h */
    public abstract int mo37503h();

    /* renamed from: i */
    public abstract void mo37502i();

    /* renamed from: j */
    public abstract void mo37501j();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransaction.java */
    /* renamed from: androidx.fragment.app.m$a */
    /* loaded from: classes.dex */
    public static final class C0729a {

        /* renamed from: a */
        int f6616a;

        /* renamed from: b */
        Fragment f6617b;

        /* renamed from: c */
        int f6618c;

        /* renamed from: d */
        int f6619d;

        /* renamed from: e */
        int f6620e;

        /* renamed from: f */
        int f6621f;

        /* renamed from: g */
        Lifecycle.State f6622g;

        /* renamed from: h */
        Lifecycle.State f6623h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0729a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0729a(int i, Fragment fragment) {
            this.f6616a = i;
            this.f6617b = fragment;
            this.f6622g = Lifecycle.State.RESUMED;
            this.f6623h = Lifecycle.State.RESUMED;
        }

        C0729a(int i, @NonNull Fragment fragment, Lifecycle.State state) {
            this.f6616a = i;
            this.f6617b = fragment;
            this.f6622g = fragment.mMaxState;
            this.f6623h = state;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37522a(C0729a aVar) {
        this.f6605p.add(aVar);
        aVar.f6618c = this.f6606q;
        aVar.f6619d = this.f6607r;
        aVar.f6620e = this.f6608s;
        aVar.f6621f = this.f6609t;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37523a(@NonNull Fragment fragment, @Nullable String str) {
        mo37527a(0, fragment, str, 1);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37529a(@IdRes int i, @NonNull Fragment fragment) {
        mo37527a(i, fragment, (String) null, 1);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37528a(@IdRes int i, @NonNull Fragment fragment, @Nullable String str) {
        mo37527a(i, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo37527a(int i, Fragment fragment, @Nullable String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            if (fragment.mTag == null || str.equals(fragment.mTag)) {
                fragment.mTag = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            } else if (fragment.mFragmentId == 0 || fragment.mFragmentId == i) {
                fragment.mFragmentId = i;
                fragment.mContainerId = i;
            } else {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
            }
        }
        m37522a(new C0729a(i2, fragment));
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m37518b(@IdRes int i, @NonNull Fragment fragment) {
        return m37517b(i, fragment, null);
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m37517b(@IdRes int i, @NonNull Fragment fragment, @Nullable String str) {
        if (i != 0) {
            mo37527a(i, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo37525a(@NonNull Fragment fragment) {
        m37522a(new C0729a(3, fragment));
        return this;
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction mo37516b(@NonNull Fragment fragment) {
        m37522a(new C0729a(4, fragment));
        return this;
    }

    @NonNull
    /* renamed from: c */
    public FragmentTransaction mo37513c(@NonNull Fragment fragment) {
        m37522a(new C0729a(5, fragment));
        return this;
    }

    @NonNull
    /* renamed from: d */
    public FragmentTransaction mo37510d(@NonNull Fragment fragment) {
        m37522a(new C0729a(6, fragment));
        return this;
    }

    @NonNull
    /* renamed from: f */
    public FragmentTransaction m37505f(@NonNull Fragment fragment) {
        m37522a(new C0729a(7, fragment));
        return this;
    }

    @NonNull
    /* renamed from: e */
    public FragmentTransaction mo37507e(@Nullable Fragment fragment) {
        m37522a(new C0729a(8, fragment));
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo37524a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        m37522a(new C0729a(10, fragment, state));
        return this;
    }

    /* renamed from: n */
    public boolean mo37500n() {
        return this.f6605p.isEmpty();
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37531a(@AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2) {
        return m37530a(i, i2, 0, 0);
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37530a(@AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        this.f6606q = i;
        this.f6607r = i2;
        this.f6608s = i3;
        this.f6609t = i4;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37526a(@NonNull View view, @NonNull String str) {
        if (FragmentTransition.m37497a()) {
            String R = ViewCompat.m39100R(view);
            if (R != null) {
                if (this.f6601D == null) {
                    this.f6601D = new ArrayList<>();
                    this.f6602E = new ArrayList<>();
                } else if (this.f6602E.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                } else if (this.f6601D.contains(R)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + R + "' has already been added to the transaction.");
                }
                this.f6601D.add(R);
                this.f6602E.add(str);
            } else {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: c */
    public FragmentTransaction m37514c(int i) {
        this.f6610u = i;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public FragmentTransaction m37511d(@StyleRes int i) {
        this.f6611v = i;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37519a(@Nullable String str) {
        if (this.f6613x) {
            this.f6612w = true;
            this.f6614y = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    /* renamed from: o */
    public boolean m37499o() {
        return this.f6613x;
    }

    @NonNull
    /* renamed from: p */
    public FragmentTransaction m37498p() {
        if (!this.f6612w) {
            this.f6613x = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    @NonNull
    /* renamed from: e */
    public FragmentTransaction m37508e(@StringRes int i) {
        this.f6615z = i;
        this.f6598A = null;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37521a(@Nullable CharSequence charSequence) {
        this.f6615z = 0;
        this.f6598A = charSequence;
        return this;
    }

    @NonNull
    /* renamed from: f */
    public FragmentTransaction m37506f(@StringRes int i) {
        this.f6599B = i;
        this.f6600C = null;
        return this;
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m37515b(@Nullable CharSequence charSequence) {
        this.f6599B = 0;
        this.f6600C = charSequence;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public FragmentTransaction m37512c(boolean z) {
        this.f6603F = z;
        return this;
    }

    @NonNull
    @Deprecated
    /* renamed from: d */
    public FragmentTransaction m37509d(boolean z) {
        return m37512c(z);
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m37520a(@NonNull Runnable runnable) {
        m37498p();
        if (this.f6604G == null) {
            this.f6604G = new ArrayList<>();
        }
        this.f6604G.add(runnable);
        return this;
    }
}
