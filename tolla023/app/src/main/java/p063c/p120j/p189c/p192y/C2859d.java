package p063c.p120j.p189c.p192y;

import com.taobao.sophix.PatchStatus;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p189c.AbstractC2797b;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2798c;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p191x.AbstractC2834a;
import p063c.p120j.p189c.p191x.AbstractC2837d;
import p063c.p120j.p189c.p191x.AbstractC2838e;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.d */
/* loaded from: classes.dex */
public final class C2859d implements AbstractC2833w, Cloneable {

    /* renamed from: a */
    public static final C2859d f12297a = new C2859d();

    /* renamed from: e */
    private boolean f12301e;

    /* renamed from: b */
    private double f12298b = -1.0d;

    /* renamed from: c */
    private int f12299c = PatchStatus.CODE_LOAD_LIB_INJECT;

    /* renamed from: d */
    private boolean f12300d = true;

    /* renamed from: f */
    private List<AbstractC2797b> f12302f = Collections.emptyList();

    /* renamed from: g */
    private List<AbstractC2797b> f12303g = Collections.emptyList();

    /* renamed from: c.j.c.y.d$a */
    /* loaded from: classes.dex */
    class C2860a extends AbstractC2831v<T> {

        /* renamed from: a */
        private AbstractC2831v<T> f12304a;

        /* renamed from: b */
        final /* synthetic */ boolean f12305b;

        /* renamed from: c */
        final /* synthetic */ boolean f12306c;

        /* renamed from: d */
        final /* synthetic */ C2807f f12307d;

        /* renamed from: e */
        final /* synthetic */ C2954a f12308e;

        C2860a(boolean z, boolean z2, C2807f c2807f, C2954a c2954a) {
            this.f12305b = z;
            this.f12306c = z2;
            this.f12307d = c2807f;
            this.f12308e = c2954a;
        }

        /* renamed from: g */
        private AbstractC2831v<T> m16951g() {
            AbstractC2831v<T> abstractC2831v = this.f12304a;
            if (abstractC2831v != 0) {
                return abstractC2831v;
            }
            AbstractC2831v<T> m17046m = this.f12307d.m17046m(C2859d.this, this.f12308e);
            this.f12304a = m17046m;
            return m17046m;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: d */
        public T mo16794d(C2792a c2792a) {
            if (this.f12305b) {
                c2792a.mo16894h0();
                return null;
            }
            return m16951g().mo16794d(c2792a);
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: f */
        public void mo16793f(C2795c c2795c, T t) {
            if (this.f12306c) {
                c2795c.mo16884M();
            } else {
                m16951g().mo16793f(c2795c, t);
            }
        }
    }

    /* renamed from: d */
    private boolean m16960d(Class<?> cls) {
        if (this.f12298b == -1.0d || m16952l((AbstractC2837d) cls.getAnnotation(AbstractC2837d.class), (AbstractC2838e) cls.getAnnotation(AbstractC2838e.class))) {
            return (!this.f12300d && m16956h(cls)) || m16957g(cls);
        }
        return true;
    }

    /* renamed from: e */
    private boolean m16959e(Class<?> cls, boolean z) {
        for (AbstractC2797b abstractC2797b : z ? this.f12302f : this.f12303g) {
            if (abstractC2797b.m17059b(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private boolean m16957g(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* renamed from: h */
    private boolean m16956h(Class<?> cls) {
        return cls.isMemberClass() && !m16955i(cls);
    }

    /* renamed from: i */
    private boolean m16955i(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: j */
    private boolean m16954j(AbstractC2837d abstractC2837d) {
        return abstractC2837d == null || abstractC2837d.value() <= this.f12298b;
    }

    /* renamed from: k */
    private boolean m16953k(AbstractC2838e abstractC2838e) {
        return abstractC2838e == null || abstractC2838e.value() > this.f12298b;
    }

    /* renamed from: l */
    private boolean m16952l(AbstractC2837d abstractC2837d, AbstractC2838e abstractC2838e) {
        return m16954j(abstractC2837d) && m16953k(abstractC2838e);
    }

    @Override // p063c.p120j.p189c.AbstractC2833w
    /* renamed from: a */
    public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
        Class<? super T> m16778c = c2954a.m16778c();
        boolean m16960d = m16960d(m16778c);
        boolean z = m16960d || m16959e(m16778c, true);
        boolean z2 = m16960d || m16959e(m16778c, false);
        if (z || z2) {
            return new C2860a(z2, z, c2807f, c2954a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C2859d clone() {
        try {
            return (C2859d) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: c */
    public boolean m16961c(Class<?> cls, boolean z) {
        return m16960d(cls) || m16959e(cls, z);
    }

    /* renamed from: f */
    public boolean m16958f(Field field, boolean z) {
        AbstractC2834a abstractC2834a;
        if ((this.f12299c & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f12298b != -1.0d && !m16952l((AbstractC2837d) field.getAnnotation(AbstractC2837d.class), (AbstractC2838e) field.getAnnotation(AbstractC2838e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f12301e && ((abstractC2834a = (AbstractC2834a) field.getAnnotation(AbstractC2834a.class)) == null || (!z ? !abstractC2834a.deserialize() : !abstractC2834a.serialize()))) {
            return true;
        }
        if ((!this.f12300d && m16956h(field.getType())) || m16957g(field.getType())) {
            return true;
        }
        List<AbstractC2797b> list = z ? this.f12302f : this.f12303g;
        if (list.isEmpty()) {
            return false;
        }
        C2798c c2798c = new C2798c(field);
        for (AbstractC2797b abstractC2797b : list) {
            if (abstractC2797b.m17060a(c2798c)) {
                return true;
            }
        }
        return false;
    }
}
