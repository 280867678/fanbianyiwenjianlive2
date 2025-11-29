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

/* compiled from: FragmentTransaction.java */
/* loaded from: classes.dex */
public abstract class m {
    static final int A = 8;
    static final int B = 9;
    static final int C = 10;
    public static final int D = 4096;
    public static final int E = 8192;
    public static final int F = -1;
    public static final int G = 0;
    public static final int H = 4097;
    public static final int I = 8194;
    public static final int J = 4099;
    static final int s = 0;
    static final int t = 1;
    static final int u = 2;
    static final int v = 3;
    static final int w = 4;
    static final int x = 5;
    static final int y = 6;
    static final int z = 7;

    /* renamed from: b  reason: collision with root package name */
    int f1303b;

    /* renamed from: c  reason: collision with root package name */
    int f1304c;

    /* renamed from: d  reason: collision with root package name */
    int f1305d;
    int e;
    int f;
    int g;
    boolean h;
    @Nullable
    String j;
    int k;
    CharSequence l;
    int m;
    CharSequence n;
    ArrayList<String> o;
    ArrayList<String> p;
    ArrayList<Runnable> r;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<a> f1302a = new ArrayList<>();
    boolean i = true;
    boolean q = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentTransaction.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f1306a;

        /* renamed from: b  reason: collision with root package name */
        Fragment f1307b;

        /* renamed from: c  reason: collision with root package name */
        int f1308c;

        /* renamed from: d  reason: collision with root package name */
        int f1309d;
        int e;
        int f;
        Lifecycle.State g;
        Lifecycle.State h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i, Fragment fragment) {
            this.f1306a = i;
            this.f1307b = fragment;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.g = state;
            this.h = state;
        }

        a(int i, @NonNull Fragment fragment, Lifecycle.State state) {
            this.f1306a = i;
            this.f1307b = fragment;
            this.g = fragment.mMaxState;
            this.h = state;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a aVar) {
        this.f1302a.add(aVar);
        aVar.f1308c = this.f1303b;
        aVar.f1309d = this.f1304c;
        aVar.e = this.f1305d;
        aVar.f = this.e;
    }

    @NonNull
    public m b(@IdRes int i, @NonNull Fragment fragment) {
        return b(i, fragment, null);
    }

    @NonNull
    public m c(@NonNull Fragment fragment) {
        a(new a(4, fragment));
        return this;
    }

    @NonNull
    public m d(@NonNull Fragment fragment) {
        a(new a(3, fragment));
        return this;
    }

    @NonNull
    public m e(@Nullable Fragment fragment) {
        a(new a(8, fragment));
        return this;
    }

    public abstract int f();

    @NonNull
    public m f(@NonNull Fragment fragment) {
        a(new a(5, fragment));
        return this;
    }

    public abstract int g();

    public abstract void h();

    public abstract void i();

    @NonNull
    public m j() {
        if (!this.h) {
            this.i = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public boolean k() {
        return this.i;
    }

    public boolean l() {
        return this.f1302a.isEmpty();
    }

    @NonNull
    public m b(@IdRes int i, @NonNull Fragment fragment, @Nullable String str) {
        if (i != 0) {
            a(i, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @NonNull
    public m c(int i) {
        this.f = i;
        return this;
    }

    @NonNull
    public m d(@StyleRes int i) {
        this.g = i;
        return this;
    }

    @NonNull
    public m b(@NonNull Fragment fragment) {
        a(new a(6, fragment));
        return this;
    }

    @NonNull
    public m b(@StringRes int i) {
        this.k = i;
        this.l = null;
        return this;
    }

    @NonNull
    public m a(@NonNull Fragment fragment, @Nullable String str) {
        a(0, fragment, str, 1);
        return this;
    }

    @NonNull
    public m a(@IdRes int i, @NonNull Fragment fragment) {
        a(i, fragment, (String) null, 1);
        return this;
    }

    @NonNull
    public m b(@Nullable CharSequence charSequence) {
        this.k = 0;
        this.l = charSequence;
        return this;
    }

    @NonNull
    public m a(@IdRes int i, @NonNull Fragment fragment, @Nullable String str) {
        a(i, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, Fragment fragment, @Nullable String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 == null || str.equals(str2)) {
                fragment.mTag = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
        }
        if (i != 0) {
            if (i != -1) {
                int i3 = fragment.mFragmentId;
                if (i3 == 0 || i3 == i) {
                    fragment.mFragmentId = i;
                    fragment.mContainerId = i;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        a(new a(i2, fragment));
    }

    @NonNull
    public m b(boolean z2) {
        this.q = z2;
        return this;
    }

    @NonNull
    public m a(@NonNull Fragment fragment) {
        a(new a(7, fragment));
        return this;
    }

    @NonNull
    public m a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        a(new a(10, fragment, state));
        return this;
    }

    @NonNull
    public m a(@AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2) {
        return a(i, i2, 0, 0);
    }

    @NonNull
    public m a(@AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        this.f1303b = i;
        this.f1304c = i2;
        this.f1305d = i3;
        this.e = i4;
        return this;
    }

    @NonNull
    public m a(@NonNull View view, @NonNull String str) {
        if (n.b()) {
            String V = ViewCompat.V(view);
            if (V != null) {
                if (this.o == null) {
                    this.o = new ArrayList<>();
                    this.p = new ArrayList<>();
                } else if (this.p.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                } else if (this.o.contains(V)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + V + "' has already been added to the transaction.");
                }
                this.o.add(V);
                this.p.add(str);
            } else {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
        }
        return this;
    }

    @NonNull
    public m a(@Nullable String str) {
        if (this.i) {
            this.h = true;
            this.j = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    @NonNull
    public m a(@StringRes int i) {
        this.m = i;
        this.n = null;
        return this;
    }

    @NonNull
    public m a(@Nullable CharSequence charSequence) {
        this.m = 0;
        this.n = charSequence;
        return this;
    }

    @NonNull
    @Deprecated
    public m a(boolean z2) {
        return b(z2);
    }

    @NonNull
    public m a(@NonNull Runnable runnable) {
        j();
        if (this.r == null) {
            this.r = new ArrayList<>();
        }
        this.r.add(runnable);
        return this;
    }
}
