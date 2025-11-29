package androidx.lifecycle;

import androidx.lifecycle.AbstractC0618e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0921a;
import p006b.p015b.p016a.p018b.C0922b;

/* renamed from: androidx.lifecycle.i */
/* loaded from: classes.dex */
public class C0624i extends AbstractC0618e {

    /* renamed from: d */
    private final WeakReference<AbstractC0623h> f3329d;

    /* renamed from: b */
    private C0921a<AbstractC0622g, C0626b> f3327b = new C0921a<>();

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
            this.f3337b = C0628k.m24973f(abstractC0622g);
            this.f3336a = enumC0620b;
        }

        /* renamed from: a */
        void m24979a(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
            AbstractC0618e.EnumC0620b m24990h = C0624i.m24990h(enumC0619a);
            this.f3336a = C0624i.m24986l(this.f3336a, m24990h);
            this.f3337b.mo23871c(abstractC0623h, enumC0619a);
            this.f3336a = m24990h;
        }
    }

    public C0624i(AbstractC0623h abstractC0623h) {
        this.f3329d = new WeakReference<>(abstractC0623h);
    }

    /* renamed from: d */
    private void m24994d(AbstractC0623h abstractC0623h) {
        Iterator<Map.Entry<AbstractC0622g, C0626b>> descendingIterator = this.f3327b.descendingIterator();
        while (descendingIterator.hasNext() && !this.f3332g) {
            Map.Entry<AbstractC0622g, C0626b> next = descendingIterator.next();
            C0626b value = next.getValue();
            while (value.f3336a.compareTo(this.f3328c) > 0 && !this.f3332g && this.f3327b.contains(next.getKey())) {
                AbstractC0618e.EnumC0619a m24992f = m24992f(value.f3336a);
                m24983o(m24990h(m24992f));
                value.m24979a(abstractC0623h, m24992f);
                m24984n();
            }
        }
    }

    /* renamed from: e */
    private AbstractC0618e.EnumC0620b m24993e(AbstractC0622g abstractC0622g) {
        Map.Entry<AbstractC0622g, C0626b> m23651i = this.f3327b.m23651i(abstractC0622g);
        AbstractC0618e.EnumC0620b enumC0620b = null;
        AbstractC0618e.EnumC0620b enumC0620b2 = m23651i != null ? m23651i.getValue().f3336a : null;
        if (!this.f3333h.isEmpty()) {
            ArrayList<AbstractC0618e.EnumC0620b> arrayList = this.f3333h;
            enumC0620b = arrayList.get(arrayList.size() - 1);
        }
        return m24986l(m24986l(this.f3328c, enumC0620b2), enumC0620b);
    }

    /* renamed from: f */
    private static AbstractC0618e.EnumC0619a m24992f(AbstractC0618e.EnumC0620b enumC0620b) {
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
    private void m24991g(AbstractC0623h abstractC0623h) {
        C0922b<AbstractC0622g, C0626b>.C0926d m23648d = this.f3327b.m23648d();
        while (m23648d.hasNext() && !this.f3332g) {
            Map.Entry next = m23648d.next();
            C0626b c0626b = (C0626b) next.getValue();
            while (c0626b.f3336a.compareTo(this.f3328c) < 0 && !this.f3332g && this.f3327b.contains(next.getKey())) {
                m24983o(c0626b.f3336a);
                c0626b.m24979a(abstractC0623h, m24980r(c0626b.f3336a));
                m24984n();
            }
        }
    }

    /* renamed from: h */
    static AbstractC0618e.EnumC0620b m24990h(AbstractC0618e.EnumC0619a enumC0619a) {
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
    private boolean m24988j() {
        if (this.f3327b.size() == 0) {
            return true;
        }
        AbstractC0618e.EnumC0620b enumC0620b = this.f3327b.m23650b().getValue().f3336a;
        AbstractC0618e.EnumC0620b enumC0620b2 = this.f3327b.m23647e().getValue().f3336a;
        return enumC0620b == enumC0620b2 && this.f3328c == enumC0620b2;
    }

    /* renamed from: l */
    static AbstractC0618e.EnumC0620b m24986l(AbstractC0618e.EnumC0620b enumC0620b, AbstractC0618e.EnumC0620b enumC0620b2) {
        return (enumC0620b2 == null || enumC0620b2.compareTo(enumC0620b) >= 0) ? enumC0620b : enumC0620b2;
    }

    /* renamed from: m */
    private void m24985m(AbstractC0618e.EnumC0620b enumC0620b) {
        if (this.f3328c == enumC0620b) {
            return;
        }
        this.f3328c = enumC0620b;
        if (this.f3331f || this.f3330e != 0) {
            this.f3332g = true;
            return;
        }
        this.f3331f = true;
        m24981q();
        this.f3331f = false;
    }

    /* renamed from: n */
    private void m24984n() {
        ArrayList<AbstractC0618e.EnumC0620b> arrayList = this.f3333h;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: o */
    private void m24983o(AbstractC0618e.EnumC0620b enumC0620b) {
        this.f3333h.add(enumC0620b);
    }

    /* renamed from: q */
    private void m24981q() {
        AbstractC0623h abstractC0623h = this.f3329d.get();
        if (abstractC0623h != null) {
            while (true) {
                boolean m24988j = m24988j();
                this.f3332g = false;
                if (m24988j) {
                    return;
                }
                if (this.f3328c.compareTo(this.f3327b.m23650b().getValue().f3336a) < 0) {
                    m24994d(abstractC0623h);
                }
                Map.Entry<AbstractC0622g, C0626b> m23647e = this.f3327b.m23647e();
                if (!this.f3332g && m23647e != null && this.f3328c.compareTo(m23647e.getValue().f3336a) > 0) {
                    m24991g(abstractC0623h);
                }
            }
        } else {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
    }

    /* renamed from: r */
    private static AbstractC0618e.EnumC0619a m24980r(AbstractC0618e.EnumC0620b enumC0620b) {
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
    public void mo24997a(AbstractC0622g abstractC0622g) {
        AbstractC0623h abstractC0623h;
        AbstractC0618e.EnumC0620b enumC0620b = this.f3328c;
        AbstractC0618e.EnumC0620b enumC0620b2 = AbstractC0618e.EnumC0620b.DESTROYED;
        if (enumC0620b != enumC0620b2) {
            enumC0620b2 = AbstractC0618e.EnumC0620b.INITIALIZED;
        }
        C0626b c0626b = new C0626b(abstractC0622g, enumC0620b2);
        if (this.f3327b.mo23645g(abstractC0622g, c0626b) == null && (abstractC0623h = this.f3329d.get()) != null) {
            boolean z = this.f3330e != 0 || this.f3331f;
            AbstractC0618e.EnumC0620b m24993e = m24993e(abstractC0622g);
            this.f3330e++;
            while (c0626b.f3336a.compareTo(m24993e) < 0 && this.f3327b.contains(abstractC0622g)) {
                m24983o(c0626b.f3336a);
                c0626b.m24979a(abstractC0623h, m24980r(c0626b.f3336a));
                m24984n();
                m24993e = m24993e(abstractC0622g);
            }
            if (!z) {
                m24981q();
            }
            this.f3330e--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0618e
    /* renamed from: b */
    public AbstractC0618e.EnumC0620b mo24996b() {
        return this.f3328c;
    }

    @Override // androidx.lifecycle.AbstractC0618e
    /* renamed from: c */
    public void mo24995c(AbstractC0622g abstractC0622g) {
        this.f3327b.mo23644h(abstractC0622g);
    }

    /* renamed from: i */
    public void m24989i(AbstractC0618e.EnumC0619a enumC0619a) {
        m24985m(m24990h(enumC0619a));
    }

    @Deprecated
    /* renamed from: k */
    public void m24987k(AbstractC0618e.EnumC0620b enumC0620b) {
        m24982p(enumC0620b);
    }

    /* renamed from: p */
    public void m24982p(AbstractC0618e.EnumC0620b enumC0620b) {
        m24985m(enumC0620b);
    }
}
