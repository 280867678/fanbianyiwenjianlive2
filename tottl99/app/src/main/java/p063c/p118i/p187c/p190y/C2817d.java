package p063c.p118i.p187c.p190y;

import com.taobao.sophix.PatchStatus;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p187c.AbstractC2755b;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2756c;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p189x.AbstractC2792a;
import p063c.p118i.p187c.p189x.AbstractC2795d;
import p063c.p118i.p187c.p189x.AbstractC2796e;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.d */
/* loaded from: classes.dex */
public final class C2817d implements AbstractC2791w, Cloneable {

    /* renamed from: a */
    public static final C2817d f12263a = new C2817d();

    /* renamed from: e */
    private boolean f12267e;

    /* renamed from: b */
    private double f12264b = -1.0d;

    /* renamed from: c */
    private int f12265c = PatchStatus.CODE_LOAD_LIB_INJECT;

    /* renamed from: d */
    private boolean f12266d = true;

    /* renamed from: f */
    private List<AbstractC2755b> f12268f = Collections.emptyList();

    /* renamed from: g */
    private List<AbstractC2755b> f12269g = Collections.emptyList();

    /* renamed from: c.i.c.y.d$a */
    /* loaded from: classes.dex */
    class C2818a extends AbstractC2789v<T> {

        /* renamed from: a */
        private AbstractC2789v<T> f12270a;

        /* renamed from: b */
        final /* synthetic */ boolean f12271b;

        /* renamed from: c */
        final /* synthetic */ boolean f12272c;

        /* renamed from: d */
        final /* synthetic */ C2765f f12273d;

        /* renamed from: e */
        final /* synthetic */ C2912a f12274e;

        C2818a(boolean z, boolean z2, C2765f c2765f, C2912a c2912a) {
            this.f12271b = z;
            this.f12272c = z2;
            this.f12273d = c2765f;
            this.f12274e = c2912a;
        }

        /* renamed from: g */
        private AbstractC2789v<T> m13657g() {
            AbstractC2789v<T> abstractC2789v = this.f12270a;
            if (abstractC2789v != 0) {
                return abstractC2789v;
            }
            AbstractC2789v<T> mo9872m = this.f12273d.mo9872m(C2817d.this, this.f12274e);
            this.f12270a = mo9872m;
            return mo9872m;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: d */
        public T mo9816d(C2750a c2750a) {
            if (this.f12271b) {
                c2750a.mo9840f0();
                return null;
            }
            return m13657g().mo9816d(c2750a);
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: f */
        public void mo9817f(C2753c c2753c, T t) {
            if (this.f12272c) {
                c2753c.mo9850K();
            } else {
                m13657g().mo9817f(c2753c, t);
            }
        }
    }

    /* renamed from: d */
    private boolean m13645d(Class<?> cls) {
        if (this.f12264b == -1.0d || m13652m((AbstractC2795d) cls.getAnnotation(AbstractC2795d.class), (AbstractC2796e) cls.getAnnotation(AbstractC2796e.class))) {
            return (!this.f12266d && m13648h(cls)) || m13647g(cls);
        }
        return true;
    }

    /* renamed from: e */
    private boolean m13646e(Class<?> cls, boolean z) {
        for (AbstractC2755b abstractC2755b : z ? this.f12268f : this.f12269g) {
            if (abstractC2755b.mo9864b(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private boolean m13647g(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* renamed from: h */
    private boolean m13648h(Class<?> cls) {
        return cls.isMemberClass() && !m13649i(cls);
    }

    /* renamed from: i */
    private boolean m13649i(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: j */
    private boolean m13650j(AbstractC2795d abstractC2795d) {
        return abstractC2795d == null || abstractC2795d.value() <= this.f12264b;
    }

    /* renamed from: k */
    private boolean m13651k(AbstractC2796e abstractC2796e) {
        return abstractC2796e == null || abstractC2796e.value() > this.f12264b;
    }

    /* renamed from: m */
    private boolean m13652m(AbstractC2795d abstractC2795d, AbstractC2796e abstractC2796e) {
        return m13650j(abstractC2795d) && m13651k(abstractC2796e);
    }

    @Override // p063c.p118i.p187c.AbstractC2791w
    /* renamed from: a */
    public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
        Class<? super T> mo10110c = c2912a.mo10110c();
        boolean m13645d = m13645d(mo10110c);
        boolean z = m13645d || m13646e(mo10110c, true);
        boolean z2 = m13645d || m13646e(mo10110c, false);
        if (z || z2) {
            return new C2818a(z2, z, c2765f, c2912a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C2817d clone() {
        try {
            return (C2817d) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: c */
    public boolean mo9965c(Class<?> cls, boolean z) {
        return m13645d(cls) || m13646e(cls, z);
    }

    /* renamed from: f */
    public boolean mo9967f(Field field, boolean z) {
        AbstractC2792a abstractC2792a;
        if ((this.f12265c & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f12264b != -1.0d && !m13652m((AbstractC2795d) field.getAnnotation(AbstractC2795d.class), (AbstractC2796e) field.getAnnotation(AbstractC2796e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f12267e && ((abstractC2792a = (AbstractC2792a) field.getAnnotation(AbstractC2792a.class)) == null || (!z ? !abstractC2792a.deserialize() : !abstractC2792a.serialize()))) {
            return true;
        }
        if ((!this.f12266d && m13648h(field.getType())) || m13647g(field.getType())) {
            return true;
        }
        List<AbstractC2755b> list = z ? this.f12268f : this.f12269g;
        if (list.isEmpty()) {
            return false;
        }
        C2756c c2756c = new C2756c(field);
        for (AbstractC2755b abstractC2755b : list) {
            if (abstractC2755b.mo9863a(c2756c)) {
                return true;
            }
        }
        return false;
    }
}
