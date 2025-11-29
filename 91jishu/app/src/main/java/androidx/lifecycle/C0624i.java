package androidx.lifecycle;

import androidx.lifecycle.AbstractC0618e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0913a;
import p006b.p015b.p016a.p018b.C0914b;

/* renamed from: androidx.lifecycle.i */
/* loaded from: classes.dex */
public class C0624i extends AbstractC0618e {

    /* renamed from: d */
    private final WeakReference<AbstractC0623h> f3329d;

    /* renamed from: b */
    private C0913a<AbstractC0622g, C0626b> f3327b = new C0913a<>();

    /* renamed from: e */
    private int f3330e = 0;

    /* renamed from: f */
    private boolean f3331f = false;

    /* renamed from: g */
    private boolean f3332g = false;

    /* renamed from: h */
    private ArrayList<AbstractC0618e.EnumC0620b> f3333h = new ArrayList<>();

    /* renamed from: c */
    private AbstractC0618e.EnumC0620b f3328c = AbstractC0618e.EnumC0620b.INITIALIZED;

    /* renamed from: androidx.lifecycle.i$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0625a {

        /* renamed from: a */
        static final /* synthetic */ int[] f3334a;

        /* renamed from: b */
        static final /* synthetic */ int[] f3335b;

        static {
            int[] iArr = new int[AbstractC0618e.EnumC0620b.values().length];
            f3335b = iArr;
            try {
                iArr[AbstractC0618e.EnumC0620b.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3335b[AbstractC0618e.EnumC0620b.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3335b[AbstractC0618e.EnumC0620b.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3335b[AbstractC0618e.EnumC0620b.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3335b[AbstractC0618e.EnumC0620b.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[AbstractC0618e.EnumC0619a.values().length];
            f3334a = iArr2;
            try {
                iArr2[AbstractC0618e.EnumC0619a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3334a[AbstractC0618e.EnumC0619a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3334a[AbstractC0618e.EnumC0619a.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3334a[AbstractC0618e.EnumC0619a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3334a[AbstractC0618e.EnumC0619a.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3334a[AbstractC0618e.EnumC0619a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3334a[AbstractC0618e.EnumC0619a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: androidx.lifecycle.i$b */
    /* loaded from: classes.dex */
    public static class C0626b {

        /* renamed from: a */
        AbstractC0618e.EnumC0620b f3336a;

        /* renamed from: b */
        AbstractC0621f f3337b;

        C0626b(AbstractC0622g abstractC0622g, AbstractC0618e.EnumC0620b enumC0620b) {
            this.f3337b = C0628k.m23938f(abstractC0622g);
            this.f3336a = enumC0620b;
        }

        /* renamed from: a */
        void m23944a(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
            AbstractC0618e.EnumC0620b m23955h = C0624i.m23955h(enumC0619a);
            this.f3336a = C0624i.m23951l(this.f3336a, m23955h);
            this.f3337b.mo22826c(abstractC0623h, enumC0619a);
            this.f3336a = m23955h;
        }
    }

    public C0624i(AbstractC0623h abstractC0623h) {
        this.f3329d = new WeakReference<>(abstractC0623h);
    }

    /* renamed from: d */
    private void m23959d(AbstractC0623h abstractC0623h) {
        Iterator<Map.Entry<AbstractC0622g, C0626b>> descendingIterator = this.f3327b.descendingIterator();
        while (descendingIterator.hasNext() && !this.f3332g) {
            Map.Entry<AbstractC0622g, C0626b> next = descendingIterator.next();
            C0626b value = next.getValue();
            while (value.f3336a.compareTo(this.f3328c) > 0 && !this.f3332g && this.f3327b.contains(next.getKey())) {
                AbstractC0618e.EnumC0619a m23957f = m23957f(value.f3336a);
                m23948o(m23955h(m23957f));
                value.m23944a(abstractC0623h, m23957f);
                m23949n();
            }
        }
    }

    /* renamed from: e */
    private AbstractC0618e.EnumC0620b m23958e(AbstractC0622g abstractC0622g) {
        Map.Entry<AbstractC0622g, C0626b> m22606i = this.f3327b.m22606i(abstractC0622g);
        AbstractC0618e.EnumC0620b enumC0620b = null;
        AbstractC0618e.EnumC0620b enumC0620b2 = m22606i != null ? m22606i.getValue().f3336a : null;
        if (!this.f3333h.isEmpty()) {
            ArrayList<AbstractC0618e.EnumC0620b> arrayList = this.f3333h;
            enumC0620b = arrayList.get(arrayList.size() - 1);
        }
        return m23951l(m23951l(this.f3328c, enumC0620b2), enumC0620b);
    }

    /* renamed from: f */
    private static AbstractC0618e.EnumC0619a m23957f(AbstractC0618e.EnumC0620b enumC0620b) {
        int i = C0625a.f3335b[enumC0620b.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return AbstractC0618e.EnumC0619a.ON_DESTROY;
            }
            if (i == 3) {
                return AbstractC0618e.EnumC0619a.ON_STOP;
            }
            if (i == 4) {
                return AbstractC0618e.EnumC0619a.ON_PAUSE;
            }
            if (i == 5) {
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException("Unexpected state value " + enumC0620b);
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    private void m23956g(AbstractC0623h abstractC0623h) {
        C0914b<AbstractC0622g, C0626b>.C0918d m22603d = this.f3327b.m22603d();
        while (m22603d.hasNext() && !this.f3332g) {
            Map.Entry next = m22603d.next();
            C0626b c0626b = (C0626b) next.getValue();
            while (c0626b.f3336a.compareTo(this.f3328c) < 0 && !this.f3332g && this.f3327b.contains(next.getKey())) {
                m23948o(c0626b.f3336a);
                c0626b.m23944a(abstractC0623h, m23945r(c0626b.f3336a));
                m23949n();
            }
        }
    }

    /* renamed from: h */
    static AbstractC0618e.EnumC0620b m23955h(AbstractC0618e.EnumC0619a enumC0619a) {
        switch (C0625a.f3334a[enumC0619a.ordinal()]) {
            case 1:
            case 2:
                return AbstractC0618e.EnumC0620b.CREATED;
            case 3:
            case 4:
                return AbstractC0618e.EnumC0620b.STARTED;
            case 5:
                return AbstractC0618e.EnumC0620b.RESUMED;
            case 6:
                return AbstractC0618e.EnumC0620b.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + enumC0619a);
        }
    }

    /* renamed from: j */
    private boolean m23953j() {
        if (this.f3327b.size() == 0) {
            return true;
        }
        AbstractC0618e.EnumC0620b enumC0620b = this.f3327b.m22605b().getValue().f3336a;
        AbstractC0618e.EnumC0620b enumC0620b2 = this.f3327b.m22602e().getValue().f3336a;
        return enumC0620b == enumC0620b2 && this.f3328c == enumC0620b2;
    }

    /* renamed from: l */
    static AbstractC0618e.EnumC0620b m23951l(AbstractC0618e.EnumC0620b enumC0620b, AbstractC0618e.EnumC0620b enumC0620b2) {
        return (enumC0620b2 == null || enumC0620b2.compareTo(enumC0620b) >= 0) ? enumC0620b : enumC0620b2;
    }

    /* renamed from: m */
    private void m23950m(AbstractC0618e.EnumC0620b enumC0620b) {
        if (this.f3328c == enumC0620b) {
            return;
        }
        this.f3328c = enumC0620b;
        if (this.f3331f || this.f3330e != 0) {
            this.f3332g = true;
            return;
        }
        this.f3331f = true;
        m23946q();
        this.f3331f = false;
    }

    /* renamed from: n */
    private void m23949n() {
        ArrayList<AbstractC0618e.EnumC0620b> arrayList = this.f3333h;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: o */
    private void m23948o(AbstractC0618e.EnumC0620b enumC0620b) {
        this.f3333h.add(enumC0620b);
    }

    /* renamed from: q */
    private void m23946q() {
        AbstractC0623h abstractC0623h = this.f3329d.get();
        if (abstractC0623h != null) {
            while (true) {
                boolean m23953j = m23953j();
                this.f3332g = false;
                if (m23953j) {
                    return;
                }
                if (this.f3328c.compareTo(this.f3327b.m22605b().getValue().f3336a) < 0) {
                    m23959d(abstractC0623h);
                }
                Map.Entry<AbstractC0622g, C0626b> m22602e = this.f3327b.m22602e();
                if (!this.f3332g && m22602e != null && this.f3328c.compareTo(m22602e.getValue().f3336a) > 0) {
                    m23956g(abstractC0623h);
                }
            }
        } else {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
    }

    /* renamed from: r */
    private static AbstractC0618e.EnumC0619a m23945r(AbstractC0618e.EnumC0620b enumC0620b) {
        int i = C0625a.f3335b[enumC0620b.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return AbstractC0618e.EnumC0619a.ON_START;
            }
            if (i == 3) {
                return AbstractC0618e.EnumC0619a.ON_RESUME;
            }
            if (i == 4) {
                throw new IllegalArgumentException();
            }
            if (i != 5) {
                throw new IllegalArgumentException("Unexpected state value " + enumC0620b);
            }
        }
        return AbstractC0618e.EnumC0619a.ON_CREATE;
    }

    @Override // androidx.lifecycle.AbstractC0618e
    /* renamed from: a */
    public void mo23962a(AbstractC0622g abstractC0622g) {
        AbstractC0623h abstractC0623h;
        AbstractC0618e.EnumC0620b enumC0620b = this.f3328c;
        AbstractC0618e.EnumC0620b enumC0620b2 = AbstractC0618e.EnumC0620b.DESTROYED;
        if (enumC0620b != enumC0620b2) {
            enumC0620b2 = AbstractC0618e.EnumC0620b.INITIALIZED;
        }
        C0626b c0626b = new C0626b(abstractC0622g, enumC0620b2);
        if (this.f3327b.mo22600g(abstractC0622g, c0626b) == null && (abstractC0623h = this.f3329d.get()) != null) {
            boolean z = this.f3330e != 0 || this.f3331f;
            AbstractC0618e.EnumC0620b m23958e = m23958e(abstractC0622g);
            this.f3330e++;
            while (c0626b.f3336a.compareTo(m23958e) < 0 && this.f3327b.contains(abstractC0622g)) {
                m23948o(c0626b.f3336a);
                c0626b.m23944a(abstractC0623h, m23945r(c0626b.f3336a));
                m23949n();
                m23958e = m23958e(abstractC0622g);
            }
            if (!z) {
                m23946q();
            }
            this.f3330e--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0618e
    /* renamed from: b */
    public AbstractC0618e.EnumC0620b mo23961b() {
        return this.f3328c;
    }

    @Override // androidx.lifecycle.AbstractC0618e
    /* renamed from: c */
    public void mo23960c(AbstractC0622g abstractC0622g) {
        this.f3327b.mo22599h(abstractC0622g);
    }

    /* renamed from: i */
    public void m23954i(AbstractC0618e.EnumC0619a enumC0619a) {
        m23950m(m23955h(enumC0619a));
    }

    @Deprecated
    /* renamed from: k */
    public void m23952k(AbstractC0618e.EnumC0620b enumC0620b) {
        m23947p(enumC0620b);
    }

    /* renamed from: p */
    public void m23947p(AbstractC0618e.EnumC0620b enumC0620b) {
        m23950m(enumC0620b);
    }
}
