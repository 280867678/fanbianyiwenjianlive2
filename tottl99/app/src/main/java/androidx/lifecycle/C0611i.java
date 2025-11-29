package androidx.lifecycle;

import androidx.lifecycle.AbstractC0605e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0895a;
import p006b.p015b.p016a.p018b.C0896b;

/* renamed from: androidx.lifecycle.i */
/* loaded from: classes.dex */
public class C0611i extends AbstractC0605e {

    /* renamed from: d */
    private final WeakReference<AbstractC0610h> f3328d;

    /* renamed from: b */
    private C0895a<AbstractC0609g, C0613b> f3326b = new C0895a<>();

    /* renamed from: e */
    private int f3329e = 0;

    /* renamed from: f */
    private boolean f3330f = false;

    /* renamed from: g */
    private boolean f3331g = false;

    /* renamed from: h */
    private ArrayList<AbstractC0605e.EnumC0607b> f3332h = new ArrayList<>();

    /* renamed from: c */
    private AbstractC0605e.EnumC0607b f3327c = AbstractC0605e.EnumC0607b.INITIALIZED;

    /* renamed from: androidx.lifecycle.i$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0612a {

        /* renamed from: a */
        static final /* synthetic */ int[] f3333a;

        /* renamed from: b */
        static final /* synthetic */ int[] f3334b;

        static {
            int[] iArr = new int[AbstractC0605e.EnumC0607b.values().length];
            f3334b = iArr;
            try {
                iArr[AbstractC0605e.EnumC0607b.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3334b[AbstractC0605e.EnumC0607b.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3334b[AbstractC0605e.EnumC0607b.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3334b[AbstractC0605e.EnumC0607b.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3334b[AbstractC0605e.EnumC0607b.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[AbstractC0605e.EnumC0606a.values().length];
            f3333a = iArr2;
            try {
                iArr2[AbstractC0605e.EnumC0606a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3333a[AbstractC0605e.EnumC0606a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3333a[AbstractC0605e.EnumC0606a.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3333a[AbstractC0605e.EnumC0606a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3333a[AbstractC0605e.EnumC0606a.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3333a[AbstractC0605e.EnumC0606a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3333a[AbstractC0605e.EnumC0606a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: androidx.lifecycle.i$b */
    /* loaded from: classes.dex */
    public static class C0613b {

        /* renamed from: a */
        AbstractC0605e.EnumC0607b f3335a;

        /* renamed from: b */
        AbstractC0608f f3336b;

        C0613b(AbstractC0609g abstractC0609g, AbstractC0605e.EnumC0607b enumC0607b) {
            this.f3336b = C0615k.m3298f(abstractC0609g);
            this.f3335a = enumC0607b;
        }

        /* renamed from: a */
        void mo3585a(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
            AbstractC0605e.EnumC0607b m3278h = C0611i.m3278h(enumC0606a);
            this.f3335a = C0611i.m3280l(this.f3335a, m3278h);
            this.f3336b.mo140c(abstractC0610h, enumC0606a);
            this.f3335a = m3278h;
        }
    }

    public C0611i(AbstractC0610h abstractC0610h) {
        this.f3328d = new WeakReference<>(abstractC0610h);
    }

    /* renamed from: d */
    private void m3274d(AbstractC0610h abstractC0610h) {
        Iterator<Map.Entry<AbstractC0609g, C0613b>> descendingIterator = this.f3326b.descendingIterator();
        while (descendingIterator.hasNext() && !this.f3331g) {
            Map.Entry<AbstractC0609g, C0613b> next = descendingIterator.next();
            C0613b value = next.getValue();
            while (value.f3335a.compareTo(this.f3327c) > 0 && !this.f3331g && this.f3326b.contains(next.getKey())) {
                AbstractC0605e.EnumC0606a m3276f = m3276f(value.f3335a);
                m3283o(m3278h(m3276f));
                value.mo3585a(abstractC0610h, m3276f);
                m3282n();
            }
        }
    }

    /* renamed from: e */
    private AbstractC0605e.EnumC0607b m3275e(AbstractC0609g abstractC0609g) {
        Map.Entry<AbstractC0609g, C0613b> mo5229i = this.f3326b.mo5229i(abstractC0609g);
        AbstractC0605e.EnumC0607b enumC0607b = null;
        AbstractC0605e.EnumC0607b enumC0607b2 = mo5229i != null ? mo5229i.getValue().f3335a : null;
        if (!this.f3332h.isEmpty()) {
            ArrayList<AbstractC0605e.EnumC0607b> arrayList = this.f3332h;
            enumC0607b = arrayList.get(arrayList.size() - 1);
        }
        return m3280l(m3280l(this.f3327c, enumC0607b2), enumC0607b);
    }

    /* renamed from: f */
    private static AbstractC0605e.EnumC0606a m3276f(AbstractC0605e.EnumC0607b enumC0607b) {
        int i = C0612a.f3334b[enumC0607b.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return AbstractC0605e.EnumC0606a.ON_DESTROY;
            }
            if (i == 3) {
                return AbstractC0605e.EnumC0606a.ON_STOP;
            }
            if (i == 4) {
                return AbstractC0605e.EnumC0606a.ON_PAUSE;
            }
            if (i == 5) {
                throw new IllegalArgumentException();
            }
            throw new IllegalArgumentException("Unexpected state value " + enumC0607b);
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    private void m3277g(AbstractC0610h abstractC0610h) {
        C0896b<AbstractC0609g, C0613b>.C0900d mo5231d = this.f3326b.mo5231d();
        while (mo5231d.hasNext() && !this.f3331g) {
            Map.Entry next = mo5231d.next();
            C0613b c0613b = (C0613b) next.getValue();
            while (c0613b.f3335a.compareTo(this.f3327c) < 0 && !this.f3331g && this.f3326b.contains(next.getKey())) {
                m3283o(c0613b.f3335a);
                c0613b.mo3585a(abstractC0610h, m3285r(c0613b.f3335a));
                m3282n();
            }
        }
    }

    /* renamed from: h */
    static AbstractC0605e.EnumC0607b m3278h(AbstractC0605e.EnumC0606a enumC0606a) {
        switch (C0612a.f3333a[enumC0606a.ordinal()]) {
            case 1:
            case 2:
                return AbstractC0605e.EnumC0607b.CREATED;
            case 3:
            case 4:
                return AbstractC0605e.EnumC0607b.STARTED;
            case 5:
                return AbstractC0605e.EnumC0607b.RESUMED;
            case 6:
                return AbstractC0605e.EnumC0607b.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + enumC0606a);
        }
    }

    /* renamed from: j */
    private boolean m3279j() {
        if (this.f3326b.size() == 0) {
            return true;
        }
        AbstractC0605e.EnumC0607b enumC0607b = this.f3326b.mo5230b().getValue().f3335a;
        AbstractC0605e.EnumC0607b enumC0607b2 = this.f3326b.mo5233e().getValue().f3335a;
        return enumC0607b == enumC0607b2 && this.f3327c == enumC0607b2;
    }

    /* renamed from: l */
    static AbstractC0605e.EnumC0607b m3280l(AbstractC0605e.EnumC0607b enumC0607b, AbstractC0605e.EnumC0607b enumC0607b2) {
        return (enumC0607b2 == null || enumC0607b2.compareTo(enumC0607b) >= 0) ? enumC0607b : enumC0607b2;
    }

    /* renamed from: m */
    private void m3281m(AbstractC0605e.EnumC0607b enumC0607b) {
        if (this.f3327c == enumC0607b) {
            return;
        }
        this.f3327c = enumC0607b;
        if (this.f3330f || this.f3329e != 0) {
            this.f3331g = true;
            return;
        }
        this.f3330f = true;
        m3284q();
        this.f3330f = false;
    }

    /* renamed from: n */
    private void m3282n() {
        ArrayList<AbstractC0605e.EnumC0607b> arrayList = this.f3332h;
        arrayList.remove(arrayList.size() - 1);
    }

    /* renamed from: o */
    private void m3283o(AbstractC0605e.EnumC0607b enumC0607b) {
        this.f3332h.add(enumC0607b);
    }

    /* renamed from: q */
    private void m3284q() {
        AbstractC0610h abstractC0610h = this.f3328d.get();
        if (abstractC0610h != null) {
            while (true) {
                boolean m3279j = m3279j();
                this.f3331g = false;
                if (m3279j) {
                    return;
                }
                if (this.f3327c.compareTo(this.f3326b.mo5230b().getValue().f3335a) < 0) {
                    m3274d(abstractC0610h);
                }
                Map.Entry<AbstractC0609g, C0613b> mo5233e = this.f3326b.mo5233e();
                if (!this.f3331g && mo5233e != null && this.f3327c.compareTo(mo5233e.getValue().f3335a) > 0) {
                    m3277g(abstractC0610h);
                }
            }
        } else {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
    }

    /* renamed from: r */
    private static AbstractC0605e.EnumC0606a m3285r(AbstractC0605e.EnumC0607b enumC0607b) {
        int i = C0612a.f3334b[enumC0607b.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return AbstractC0605e.EnumC0606a.ON_START;
            }
            if (i == 3) {
                return AbstractC0605e.EnumC0606a.ON_RESUME;
            }
            if (i == 4) {
                throw new IllegalArgumentException();
            }
            if (i != 5) {
                throw new IllegalArgumentException("Unexpected state value " + enumC0607b);
            }
        }
        return AbstractC0605e.EnumC0606a.ON_CREATE;
    }

    @Override // androidx.lifecycle.AbstractC0605e
    /* renamed from: a */
    public void mo3578a(AbstractC0609g abstractC0609g) {
        AbstractC0610h abstractC0610h;
        AbstractC0605e.EnumC0607b enumC0607b = this.f3327c;
        AbstractC0605e.EnumC0607b enumC0607b2 = AbstractC0605e.EnumC0607b.DESTROYED;
        if (enumC0607b != enumC0607b2) {
            enumC0607b2 = AbstractC0605e.EnumC0607b.INITIALIZED;
        }
        C0613b c0613b = new C0613b(abstractC0609g, enumC0607b2);
        if (this.f3326b.mo5227g(abstractC0609g, c0613b) == null && (abstractC0610h = this.f3328d.get()) != null) {
            boolean z = this.f3329e != 0 || this.f3330f;
            AbstractC0605e.EnumC0607b m3275e = m3275e(abstractC0609g);
            this.f3329e++;
            while (c0613b.f3335a.compareTo(m3275e) < 0 && this.f3326b.contains(abstractC0609g)) {
                m3283o(c0613b.f3335a);
                c0613b.mo3585a(abstractC0610h, m3285r(c0613b.f3335a));
                m3282n();
                m3275e = m3275e(abstractC0609g);
            }
            if (!z) {
                m3284q();
            }
            this.f3329e--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0605e
    /* renamed from: b */
    public AbstractC0605e.EnumC0607b mo3579b() {
        return this.f3327c;
    }

    @Override // androidx.lifecycle.AbstractC0605e
    /* renamed from: c */
    public void mo3580c(AbstractC0609g abstractC0609g) {
        this.f3326b.mo5228h(abstractC0609g);
    }

    /* renamed from: i */
    public void mo3582i(AbstractC0605e.EnumC0606a enumC0606a) {
        m3281m(m3278h(enumC0606a));
    }

    @Deprecated
    /* renamed from: k */
    public void mo3583k(AbstractC0605e.EnumC0607b enumC0607b) {
        mo3584p(enumC0607b);
    }

    /* renamed from: p */
    public void mo3584p(AbstractC0605e.EnumC0607b enumC0607b) {
        m3281m(enumC0607b);
    }
}
