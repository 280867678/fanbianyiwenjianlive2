package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class FragmentTransaction {

    /* renamed from: a */
    public final FragmentFactory f4433a;

    /* renamed from: b */
    public final ClassLoader f4434b;

    /* renamed from: c */
    public ArrayList<C0410Op> f4435c;

    /* renamed from: d */
    public int f4436d;

    /* renamed from: e */
    public int f4437e;

    /* renamed from: f */
    public int f4438f;

    /* renamed from: g */
    public int f4439g;

    /* renamed from: h */
    public int f4440h;

    /* renamed from: i */
    public boolean f4441i;

    /* renamed from: j */
    public boolean f4442j;
    @Nullable

    /* renamed from: k */
    public String f4443k;

    /* renamed from: l */
    public int f4444l;

    /* renamed from: m */
    public CharSequence f4445m;

    /* renamed from: n */
    public int f4446n;

    /* renamed from: o */
    public CharSequence f4447o;

    /* renamed from: p */
    public ArrayList<String> f4448p;

    /* renamed from: q */
    public ArrayList<String> f4449q;

    /* renamed from: r */
    public boolean f4450r;

    /* renamed from: s */
    public ArrayList<Runnable> f4451s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentTransaction$Op */
    /* loaded from: classes.dex */
    public static final class C0410Op {

        /* renamed from: a */
        public int f4452a;

        /* renamed from: b */
        public Fragment f4453b;

        /* renamed from: c */
        public int f4454c;

        /* renamed from: d */
        public int f4455d;

        /* renamed from: e */
        public int f4456e;

        /* renamed from: f */
        public int f4457f;

        /* renamed from: g */
        public Lifecycle.State f4458g;

        /* renamed from: h */
        public Lifecycle.State f4459h;

        public C0410Op() {
        }

        public C0410Op(int i, Fragment fragment) {
            this.f4452a = i;
            this.f4453b = fragment;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f4458g = state;
            this.f4459h = state;
        }

        public C0410Op(int i, @NonNull Fragment fragment, Lifecycle.State state) {
            this.f4452a = i;
            this.f4453b = fragment;
            this.f4458g = fragment.f4205S;
            this.f4459h = state;
        }
    }

    @Deprecated
    public FragmentTransaction() {
        this.f4435c = new ArrayList<>();
        this.f4442j = true;
        this.f4450r = false;
        this.f4433a = null;
        this.f4434b = null;
    }

    /* renamed from: a */
    public abstract int mo38385a();

    /* renamed from: a */
    public void m38377a(C0410Op op) {
        this.f4435c.add(op);
        op.f4454c = this.f4436d;
        op.f4455d = this.f4437e;
        op.f4456e = this.f4438f;
        op.f4457f = this.f4439g;
    }

    /* renamed from: b */
    public abstract int mo38374b();

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m38373b(@IdRes int i, @NonNull Fragment fragment) {
        return m38372b(i, fragment, null);
    }

    @NonNull
    /* renamed from: c */
    public FragmentTransaction mo38369c(@NonNull Fragment fragment) {
        m38377a(new C0410Op(3, fragment));
        return this;
    }

    /* renamed from: c */
    public abstract void mo38370c();

    /* renamed from: d */
    public abstract void mo38368d();

    @NonNull
    /* renamed from: e */
    public FragmentTransaction m38367e() {
        if (!this.f4441i) {
            this.f4442j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* renamed from: f */
    public boolean mo38366f() {
        return this.f4435c.isEmpty();
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction m38372b(@IdRes int i, @NonNull Fragment fragment, @Nullable String str) {
        if (i != 0) {
            mo38382a(i, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @NonNull
    /* renamed from: b */
    public FragmentTransaction mo38371b(@NonNull Fragment fragment) {
        m38377a(new C0410Op(6, fragment));
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m38378a(@NonNull Fragment fragment, @Nullable String str) {
        mo38382a(0, fragment, str, 1);
        return this;
    }

    public FragmentTransaction(@NonNull FragmentFactory fragmentFactory, @Nullable ClassLoader classLoader) {
        this.f4435c = new ArrayList<>();
        this.f4442j = true;
        this.f4450r = false;
        this.f4433a = fragmentFactory;
        this.f4434b = classLoader;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m38384a(@IdRes int i, @NonNull Fragment fragment) {
        mo38382a(i, fragment, null, 1);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m38383a(@IdRes int i, @NonNull Fragment fragment, @Nullable String str) {
        mo38382a(i, fragment, str, 1);
        return this;
    }

    /* renamed from: a */
    public FragmentTransaction m38381a(@NonNull ViewGroup viewGroup, @NonNull Fragment fragment, @Nullable String str) {
        fragment.f4194H = viewGroup;
        return m38383a(viewGroup.getId(), fragment, str);
    }

    /* renamed from: a */
    public void mo38382a(int i, Fragment fragment, @Nullable String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.f4238z;
            if (str2 == null || str.equals(str2)) {
                fragment.f4238z = str;
            } else {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f4238z + " now " + str);
            }
        }
        if (i != 0) {
            if (i != -1) {
                int i3 = fragment.f4236x;
                if (i3 == 0 || i3 == i) {
                    fragment.f4236x = i;
                    fragment.f4237y = i;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f4236x + " now " + i);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        m38377a(new C0410Op(i2, fragment));
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m38380a(@NonNull Fragment fragment) {
        m38377a(new C0410Op(7, fragment));
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction mo38379a(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        m38377a(new C0410Op(10, fragment, state));
        return this;
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m38376a(@Nullable String str) {
        if (this.f4442j) {
            this.f4441i = true;
            this.f4443k = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    @NonNull
    /* renamed from: a */
    public FragmentTransaction m38375a(boolean z) {
        this.f4450r = z;
        return this;
    }
}
