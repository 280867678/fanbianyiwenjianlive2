package p063c.p118i.p187c.p190y;

import com.taobao.sophix.PatchStatus;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p187c.AbstractC2773b;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2774c;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p189x.AbstractC2810a;
import p063c.p118i.p187c.p189x.AbstractC2813d;
import p063c.p118i.p187c.p189x.AbstractC2814e;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.d */
/* loaded from: classes.dex */
public final class C2835d implements AbstractC2809w, Cloneable {

    /* renamed from: a */
    public static final C2835d f12269a = new C2835d();

    /* renamed from: e */
    private boolean f12273e;

    /* renamed from: b */
    private double f12270b = -1.0d;

    /* renamed from: c */
    private int f12271c = PatchStatus.CODE_LOAD_LIB_INJECT;

    /* renamed from: d */
    private boolean f12272d = true;

    /* renamed from: f */
    private List<AbstractC2773b> f12274f = Collections.emptyList();

    /* renamed from: g */
    private List<AbstractC2773b> f12275g = Collections.emptyList();

    /* renamed from: c.i.c.y.d$a */
    /* loaded from: classes.dex */
    class C2836a extends AbstractC2807v<T> {

        /* renamed from: a */
        private AbstractC2807v<T> f12276a;

        /* renamed from: b */
        final /* synthetic */ boolean f12277b;

        /* renamed from: c */
        final /* synthetic */ boolean f12278c;

        /* renamed from: d */
        final /* synthetic */ C2783f f12279d;

        /* renamed from: e */
        final /* synthetic */ C2930a f12280e;

        C2836a(boolean z, boolean z2, C2783f c2783f, C2930a c2930a) {
            this.f12277b = z;
            this.f12278c = z2;
            this.f12279d = c2783f;
            this.f12280e = c2930a;
        }

        /* renamed from: g */
        private AbstractC2807v<T> m15944g() {
            AbstractC2807v<T> abstractC2807v = this.f12276a;
            if (abstractC2807v != 0) {
                return abstractC2807v;
            }
            AbstractC2807v<T> m16039m = this.f12279d.m16039m(C2835d.this, this.f12280e);
            this.f12276a = m16039m;
            return m16039m;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: d */
        public T mo15787d(C2768a c2768a) {
            if (this.f12277b) {
                c2768a.mo15887f0();
                return null;
            }
            return m15944g().mo15787d(c2768a);
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: f */
        public void mo15786f(C2771c c2771c, T t) {
            if (this.f12278c) {
                c2771c.mo15877K();
            } else {
                m15944g().mo15786f(c2771c, t);
            }
        }
    }

    /* renamed from: d */
    private boolean m15953d(Class<?> cls) {
        if (this.f12270b == -1.0d || m15945m((AbstractC2813d) cls.getAnnotation(AbstractC2813d.class), (AbstractC2814e) cls.getAnnotation(AbstractC2814e.class))) {
            return (!this.f12272d && m15949h(cls)) || m15950g(cls);
        }
        return true;
    }

    /* renamed from: e */
    private boolean m15952e(Class<?> cls, boolean z) {
        for (AbstractC2773b abstractC2773b : z ? this.f12274f : this.f12275g) {
            if (abstractC2773b.m16052b(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private boolean m15950g(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* renamed from: h */
    private boolean m15949h(Class<?> cls) {
        return cls.isMemberClass() && !m15948i(cls);
    }

    /* renamed from: i */
    private boolean m15948i(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: j */
    private boolean m15947j(AbstractC2813d abstractC2813d) {
        return abstractC2813d == null || abstractC2813d.value() <= this.f12270b;
    }

    /* renamed from: k */
    private boolean m15946k(AbstractC2814e abstractC2814e) {
        return abstractC2814e == null || abstractC2814e.value() > this.f12270b;
    }

    /* renamed from: m */
    private boolean m15945m(AbstractC2813d abstractC2813d, AbstractC2814e abstractC2814e) {
        return m15947j(abstractC2813d) && m15946k(abstractC2814e);
    }

    @Override // p063c.p118i.p187c.AbstractC2809w
    /* renamed from: a */
    public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
        Class<? super T> m15771c = c2930a.m15771c();
        boolean m15953d = m15953d(m15771c);
        boolean z = m15953d || m15952e(m15771c, true);
        boolean z2 = m15953d || m15952e(m15771c, false);
        if (z || z2) {
            return new C2836a(z2, z, c2783f, c2930a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C2835d clone() {
        try {
            return (C2835d) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: c */
    public boolean m15954c(Class<?> cls, boolean z) {
        return m15953d(cls) || m15952e(cls, z);
    }

    /* renamed from: f */
    public boolean m15951f(Field field, boolean z) {
        AbstractC2810a abstractC2810a;
        if ((this.f12271c & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f12270b != -1.0d && !m15945m((AbstractC2813d) field.getAnnotation(AbstractC2813d.class), (AbstractC2814e) field.getAnnotation(AbstractC2814e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f12273e && ((abstractC2810a = (AbstractC2810a) field.getAnnotation(AbstractC2810a.class)) == null || (!z ? !abstractC2810a.deserialize() : !abstractC2810a.serialize()))) {
            return true;
        }
        if ((!this.f12272d && m15949h(field.getType())) || m15950g(field.getType())) {
            return true;
        }
        List<AbstractC2773b> list = z ? this.f12274f : this.f12275g;
        if (list.isEmpty()) {
            return false;
        }
        C2774c c2774c = new C2774c(field);
        for (AbstractC2773b abstractC2773b : list) {
            if (abstractC2773b.m16053a(c2774c)) {
                return true;
            }
        }
        return false;
    }
}
