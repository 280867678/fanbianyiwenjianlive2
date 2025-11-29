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
    public static final int f5133H = 4096;

    /* renamed from: I */
    public static final int f5134I = 8192;

    /* renamed from: J */
    public static final int f5135J = -1;

    /* renamed from: K */
    public static final int f5136K = 0;

    /* renamed from: L */
    public static final int f5137L = 4097;

    /* renamed from: M */
    public static final int f5138M = 8194;

    /* renamed from: N */
    public static final int f5139N = 4099;

    /* renamed from: e */
    static final int f5140e = 0;

    /* renamed from: f */
    static final int f5141f = 1;

    /* renamed from: g */
    static final int f5142g = 2;

    /* renamed from: h */
    static final int f5143h = 3;

    /* renamed from: i */
    static final int f5144i = 4;

    /* renamed from: j */
    static final int f5145j = 5;

    /* renamed from: k */
    static final int f5146k = 6;

    /* renamed from: l */
    static final int f5147l = 7;

    /* renamed from: m */
    static final int f5148m = 8;

    /* renamed from: n */
    static final int f5149n = 9;

    /* renamed from: o */
    static final int f5150o = 10;

    /* renamed from: A */
    CharSequence f5151A;

    /* renamed from: B */
    int f5152B;

    /* renamed from: C */
    CharSequence f5153C;

    /* renamed from: D */
    ArrayList<String> f5154D;

    /* renamed from: E */
    ArrayList<String> f5155E;

    /* renamed from: G */
    ArrayList<Runnable> f5157G;

    /* renamed from: q */
    int f5159q;

    /* renamed from: r */
    int f5160r;

    /* renamed from: s */
    int f5161s;

    /* renamed from: t */
    int f5162t;

    /* renamed from: u */
    int f5163u;

    /* renamed from: v */
    int f5164v;

    /* renamed from: w */
    boolean f5165w;
    @Nullable

    /* renamed from: y */
    String f5167y;

    /* renamed from: z */
    int f5168z;

    /* renamed from: p */
    ArrayList<C0594a> f5158p = new ArrayList<>();

    /* renamed from: x */
    boolean f5166x = true;

    /* renamed from: F */
    boolean f5156F = false;

    /* renamed from: g */
    public abstract int mo33826g();

    /* renamed from: h */
    public abstract int mo33825h();

    /* renamed from: i */
    public abstract void mo33824i();

    /* renamed from: j */
    public abstract void mo33823j();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransaction.java */
    /* renamed from: androidx.fragment.app.m$a */
    /* loaded from: classes.dex */
    public static final class C0594a {

        /* renamed from: a */
        int f5169a;

        /* renamed from: b */
        Fragment f5170b;

        /* renamed from: c */
        int f5171c;

        /* renamed from: d */
        int f5172d;

        /* renamed from: e */
        int f5173e;

        /* renamed from: f */
        int f5174f;

        /* renamed from: g */
        Lifecycle.State f5175g;

        /* renamed from: h */
        Lifecycle.State f5176h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0594a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0594a(int i, Fragment fragment) {
            this.f5169a = i;
            this.f5170b = fragment;
            this.f5175g = Lifecycle.State.RESUMED;
            this.f5176h = Lifecycle.State.RESUMED;
        }

        C0594a(int i, @NonNull Fragment fragment, Lifecycle.State state) {
            this.f5169a = i;
            this.f5170b = fragment;
            this.f5175g = fragment.mMaxState;
            this.f5176h = state;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33844a(C0594a aVar) {
        this.f5158p.add(aVar);
        aVar.f5171c = this.f5159q;
        aVar.f5172d = this.f5160r;
        aVar.f5173e = this.f5161s;
        aVar.f5174f = this.f5162t;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33845a(@NonNull Fragment fragment, @Nullable String str) {
        mo33849a(0, fragment, str, 1);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33851a(@IdRes int i, @NonNull Fragment fragment) {
        mo33849a(i, fragment, (String) null, 1);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33850a(@IdRes int i, @NonNull Fragment fragment, @Nullable String str) {
        mo33849a(i, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo33849a(int i, Fragment fragment, @Nullable String str, int i2) {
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
        m33844a(new C0594a(i2, fragment));
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m33840b(@IdRes int i, @NonNull Fragment fragment) {
        return m33839b(i, fragment, null);
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m33839b(@IdRes int i, @NonNull Fragment fragment, @Nullable String str) {
        if (i != 0) {
            mo33849a(i, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo33847a(@NonNull Fragment fragment) {
        m33844a(new C0594a(3, fragment));
        return this;
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction mo33838b(@NonNull Fragment fragment) {
        m33844a(new C0594a(4, fragment));
        return this;
    }

    @NonNull
    /* renamed from: c */
    public FragmentTransaction mo33835c(@NonNull Fragment fragment) {
        m33844a(new C0594a(5, fragment));
        return this;
    }

    @NonNull
    /* renamed from: d */
    public FragmentTransaction mo33832d(@NonNull Fragment fragment) {
        m33844a(new C0594a(6, fragment));
        return this;
    }

    @NonNull
    /* renamed from: f */
    public FragmentTransaction m33827f(@NonNull Fragment fragment) {
        m33844a(new C0594a(7, fragment));
        return this;
    }

    @NonNull
    /* renamed from: e */
    public FragmentTransaction mo33829e(@Nullable Fragment fragment) {
        m33844a(new C0594a(8, fragment));
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo33846a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        m33844a(new C0594a(10, fragment, state));
        return this;
    }

    /* renamed from: n */
    public boolean mo33822n() {
        return this.f5158p.isEmpty();
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33853a(@AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2) {
        return m33852a(i, i2, 0, 0);
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33852a(@AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        this.f5159q = i;
        this.f5160r = i2;
        this.f5161s = i3;
        this.f5162t = i4;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33848a(@NonNull View view, @NonNull String str) {
        if (FragmentTransition.m33819a()) {
            String R = ViewCompat.m35332R(view);
            if (R != null) {
                if (this.f5154D == null) {
                    this.f5154D = new ArrayList<>();
                    this.f5155E = new ArrayList<>();
                } else if (this.f5155E.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                } else if (this.f5154D.contains(R)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + R + "' has already been added to the transaction.");
                }
                this.f5154D.add(R);
                this.f5155E.add(str);
            } else {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: c */
    public FragmentTransaction m33836c(int i) {
        this.f5163u = i;
        return this;
    }

    @NonNull
    /* renamed from: d */
    public FragmentTransaction m33833d(@StyleRes int i) {
        this.f5164v = i;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33841a(@Nullable String str) {
        if (this.f5166x) {
            this.f5165w = true;
            this.f5167y = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    /* renamed from: o */
    public boolean m33821o() {
        return this.f5166x;
    }

    @NonNull
    /* renamed from: p */
    public FragmentTransaction m33820p() {
        if (!this.f5165w) {
            this.f5166x = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    @NonNull
    /* renamed from: e */
    public FragmentTransaction m33830e(@StringRes int i) {
        this.f5168z = i;
        this.f5151A = null;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33843a(@Nullable CharSequence charSequence) {
        this.f5168z = 0;
        this.f5151A = charSequence;
        return this;
    }

    @NonNull
    /* renamed from: f */
    public FragmentTransaction m33828f(@StringRes int i) {
        this.f5152B = i;
        this.f5153C = null;
        return this;
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m33837b(@Nullable CharSequence charSequence) {
        this.f5152B = 0;
        this.f5153C = charSequence;
        return this;
    }

    @NonNull
    /* renamed from: c */
    public FragmentTransaction m33834c(boolean z) {
        this.f5156F = z;
        return this;
    }

    @NonNull
    @Deprecated
    /* renamed from: d */
    public FragmentTransaction m33831d(boolean z) {
        return m33834c(z);
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m33842a(@NonNull Runnable runnable) {
        m33820p();
        if (this.f5157G == null) {
            this.f5157G = new ArrayList<>();
        }
        this.f5157G.add(runnable);
        return this;
    }
}
