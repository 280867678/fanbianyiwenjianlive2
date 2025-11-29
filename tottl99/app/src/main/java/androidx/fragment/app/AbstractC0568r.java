package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0605e;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.r */
/* loaded from: classes.dex */
public abstract class AbstractC0568r {

    /* renamed from: a */
    private final C0541f f3177a;

    /* renamed from: b */
    private final ClassLoader f3178b;

    /* renamed from: d */
    int f3180d;

    /* renamed from: e */
    int f3181e;

    /* renamed from: f */
    int f3182f;

    /* renamed from: g */
    int f3183g;

    /* renamed from: h */
    int f3184h;

    /* renamed from: i */
    boolean f3185i;

    /* renamed from: k */
    String f3187k;

    /* renamed from: l */
    int f3188l;

    /* renamed from: m */
    CharSequence f3189m;

    /* renamed from: n */
    int f3190n;

    /* renamed from: o */
    CharSequence f3191o;

    /* renamed from: p */
    ArrayList<String> f3192p;

    /* renamed from: q */
    ArrayList<String> f3193q;

    /* renamed from: s */
    ArrayList<Runnable> f3195s;

    /* renamed from: c */
    ArrayList<C0569a> f3179c = new ArrayList<>();

    /* renamed from: j */
    boolean f3186j = true;

    /* renamed from: r */
    boolean f3194r = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.r$a */
    /* loaded from: classes.dex */
    public static final class C0569a {

        /* renamed from: a */
        int f3196a;

        /* renamed from: b */
        Fragment f3197b;

        /* renamed from: c */
        int f3198c;

        /* renamed from: d */
        int f3199d;

        /* renamed from: e */
        int f3200e;

        /* renamed from: f */
        int f3201f;

        /* renamed from: g */
        AbstractC0605e.EnumC0607b f3202g;

        /* renamed from: h */
        AbstractC0605e.EnumC0607b f3203h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0569a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0569a(int i, Fragment fragment) {
            this.f3196a = i;
            this.f3197b = fragment;
            AbstractC0605e.EnumC0607b enumC0607b = AbstractC0605e.EnumC0607b.RESUMED;
            this.f3202g = enumC0607b;
            this.f3203h = enumC0607b;
        }

        C0569a(int i, Fragment fragment, AbstractC0605e.EnumC0607b enumC0607b) {
            this.f3196a = i;
            this.f3197b = fragment;
            this.f3202g = fragment.mMaxState;
            this.f3203h = enumC0607b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0568r(C0541f c0541f, ClassLoader classLoader) {
        this.f3177a = c0541f;
        this.f3178b = classLoader;
    }

    /* renamed from: b */
    public AbstractC0568r mo3469b(int i, Fragment fragment) {
        mo3238n(i, fragment, null, 1);
        return this;
    }

    /* renamed from: c */
    public AbstractC0568r mo3470c(int i, Fragment fragment, String str) {
        mo3238n(i, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public AbstractC0568r mo3471d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return mo3470c(viewGroup.getId(), fragment, str);
    }

    /* renamed from: e */
    public AbstractC0568r mo3472e(Fragment fragment, String str) {
        mo3238n(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo3473f(C0569a c0569a) {
        this.f3179c.add(c0569a);
        c0569a.f3198c = this.f3180d;
        c0569a.f3199d = this.f3181e;
        c0569a.f3200e = this.f3182f;
        c0569a.f3201f = this.f3183g;
    }

    /* renamed from: g */
    public AbstractC0568r mo3474g(Fragment fragment) {
        mo3473f(new C0569a(7, fragment));
        return this;
    }

    /* renamed from: h */
    public abstract int mo3233h();

    /* renamed from: i */
    public abstract int mo3234i();

    /* renamed from: j */
    public abstract void mo3235j();

    /* renamed from: k */
    public abstract void mo3236k();

    /* renamed from: l */
    public AbstractC0568r mo3237l(Fragment fragment) {
        mo3473f(new C0569a(6, fragment));
        return this;
    }

    /* renamed from: m */
    public AbstractC0568r mo3475m() {
        if (!this.f3185i) {
            this.f3186j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void mo3238n(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.mFragmentId;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        mo3473f(new C0569a(i2, fragment));
    }

    /* renamed from: o */
    public AbstractC0568r mo3239o(Fragment fragment) {
        mo3473f(new C0569a(4, fragment));
        return this;
    }

    /* renamed from: p */
    public AbstractC0568r mo3240p(Fragment fragment) {
        mo3473f(new C0569a(3, fragment));
        return this;
    }

    /* renamed from: q */
    public AbstractC0568r mo3476q(int i, Fragment fragment) {
        return mo3477r(i, fragment, null);
    }

    /* renamed from: r */
    public AbstractC0568r mo3477r(int i, Fragment fragment, String str) {
        if (i != 0) {
            mo3238n(i, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    /* renamed from: s */
    public AbstractC0568r mo3241s(Fragment fragment, AbstractC0605e.EnumC0607b enumC0607b) {
        mo3473f(new C0569a(10, fragment, enumC0607b));
        return this;
    }

    /* renamed from: t */
    public AbstractC0568r mo3478t(boolean z) {
        this.f3194r = z;
        return this;
    }

    /* renamed from: u */
    public AbstractC0568r mo3243u(Fragment fragment) {
        mo3473f(new C0569a(5, fragment));
        return this;
    }
}
