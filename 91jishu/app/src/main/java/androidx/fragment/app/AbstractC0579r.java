package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0618e;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.r */
/* loaded from: classes.dex */
public abstract class AbstractC0579r {

    /* renamed from: a */
    private final C0552f f3178a;

    /* renamed from: b */
    private final ClassLoader f3179b;

    /* renamed from: d */
    int f3181d;

    /* renamed from: e */
    int f3182e;

    /* renamed from: f */
    int f3183f;

    /* renamed from: g */
    int f3184g;

    /* renamed from: h */
    int f3185h;

    /* renamed from: i */
    boolean f3186i;

    /* renamed from: k */
    String f3188k;

    /* renamed from: l */
    int f3189l;

    /* renamed from: m */
    CharSequence f3190m;

    /* renamed from: n */
    int f3191n;

    /* renamed from: o */
    CharSequence f3192o;

    /* renamed from: p */
    ArrayList<String> f3193p;

    /* renamed from: q */
    ArrayList<String> f3194q;

    /* renamed from: s */
    ArrayList<Runnable> f3196s;

    /* renamed from: c */
    ArrayList<C0580a> f3180c = new ArrayList<>();

    /* renamed from: j */
    boolean f3187j = true;

    /* renamed from: r */
    boolean f3195r = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.r$a */
    /* loaded from: classes.dex */
    public static final class C0580a {

        /* renamed from: a */
        int f3197a;

        /* renamed from: b */
        Fragment f3198b;

        /* renamed from: c */
        int f3199c;

        /* renamed from: d */
        int f3200d;

        /* renamed from: e */
        int f3201e;

        /* renamed from: f */
        int f3202f;

        /* renamed from: g */
        AbstractC0618e.EnumC0620b f3203g;

        /* renamed from: h */
        AbstractC0618e.EnumC0620b f3204h;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0580a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0580a(int i, Fragment fragment) {
            this.f3197a = i;
            this.f3198b = fragment;
            AbstractC0618e.EnumC0620b enumC0620b = AbstractC0618e.EnumC0620b.RESUMED;
            this.f3203g = enumC0620b;
            this.f3204h = enumC0620b;
        }

        C0580a(int i, Fragment fragment, AbstractC0618e.EnumC0620b enumC0620b) {
            this.f3197a = i;
            this.f3198b = fragment;
            this.f3203g = fragment.mMaxState;
            this.f3204h = enumC0620b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0579r(C0552f c0552f, ClassLoader classLoader) {
        this.f3178a = c0552f;
        this.f3179b = classLoader;
    }

    /* renamed from: b */
    public AbstractC0579r m24064b(int i, Fragment fragment) {
        mo24052n(i, fragment, null, 1);
        return this;
    }

    /* renamed from: c */
    public AbstractC0579r m24063c(int i, Fragment fragment, String str) {
        mo24052n(i, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public AbstractC0579r m24062d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return m24063c(viewGroup.getId(), fragment, str);
    }

    /* renamed from: e */
    public AbstractC0579r m24061e(Fragment fragment, String str) {
        mo24052n(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m24060f(C0580a c0580a) {
        this.f3180c.add(c0580a);
        c0580a.f3199c = this.f3181d;
        c0580a.f3200d = this.f3182e;
        c0580a.f3201e = this.f3183f;
        c0580a.f3202f = this.f3184g;
    }

    /* renamed from: g */
    public AbstractC0579r m24059g(Fragment fragment) {
        m24060f(new C0580a(7, fragment));
        return this;
    }

    /* renamed from: h */
    public abstract int mo24058h();

    /* renamed from: i */
    public abstract int mo24057i();

    /* renamed from: j */
    public abstract void mo24056j();

    /* renamed from: k */
    public abstract void mo24055k();

    /* renamed from: l */
    public AbstractC0579r mo24054l(Fragment fragment) {
        m24060f(new C0580a(6, fragment));
        return this;
    }

    /* renamed from: m */
    public AbstractC0579r m24053m() {
        if (!this.f3186i) {
            this.f3187j = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void mo24052n(int i, Fragment fragment, String str, int i2) {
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
        m24060f(new C0580a(i2, fragment));
    }

    /* renamed from: o */
    public AbstractC0579r mo24051o(Fragment fragment) {
        m24060f(new C0580a(4, fragment));
        return this;
    }

    /* renamed from: p */
    public AbstractC0579r mo24050p(Fragment fragment) {
        m24060f(new C0580a(3, fragment));
        return this;
    }

    /* renamed from: q */
    public AbstractC0579r m24049q(int i, Fragment fragment) {
        return m24048r(i, fragment, null);
    }

    /* renamed from: r */
    public AbstractC0579r m24048r(int i, Fragment fragment, String str) {
        if (i != 0) {
            mo24052n(i, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    /* renamed from: s */
    public AbstractC0579r mo24047s(Fragment fragment, AbstractC0618e.EnumC0620b enumC0620b) {
        m24060f(new C0580a(10, fragment, enumC0620b));
        return this;
    }

    /* renamed from: t */
    public AbstractC0579r m24046t(boolean z) {
        this.f3195r = z;
        return this;
    }

    /* renamed from: u */
    public AbstractC0579r mo24045u(Fragment fragment) {
        m24060f(new C0580a(5, fragment));
        return this;
    }
}
