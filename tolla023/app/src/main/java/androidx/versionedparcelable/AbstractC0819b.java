package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p006b.p020d.C0934a;

/* renamed from: androidx.versionedparcelable.b */
/* loaded from: classes.dex */
public abstract class AbstractC0819b {

    /* renamed from: a */
    protected final C0934a<String, Method> f4062a;

    /* renamed from: b */
    protected final C0934a<String, Method> f4063b;

    /* renamed from: c */
    protected final C0934a<String, Class> f4064c;

    public AbstractC0819b(C0934a<String, Method> c0934a, C0934a<String, Method> c0934a2, C0934a<String, Class> c0934a3) {
        this.f4062a = c0934a;
        this.f4063b = c0934a2;
        this.f4064c = c0934a3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    private void m23930N(AbstractC0821d abstractC0821d) {
        try {
            mo23910I(m23929c(abstractC0821d.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(abstractC0821d.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: c */
    private Class m23929c(Class<? extends AbstractC0821d> cls) {
        Class cls2 = this.f4064c.get(cls.getName());
        if (cls2 == null) {
            Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
            this.f4064c.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    /* renamed from: d */
    private Method m23928d(String str) {
        Method method = this.f4062a.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, AbstractC0819b.class.getClassLoader()).getDeclaredMethod("read", AbstractC0819b.class);
            this.f4062a.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* renamed from: e */
    private Method m23927e(Class cls) {
        Method method = this.f4063b.get(cls.getName());
        if (method == null) {
            Class m23929c = m23929c(cls);
            System.currentTimeMillis();
            Method declaredMethod = m23929c.getDeclaredMethod("write", cls, AbstractC0819b.class);
            this.f4063b.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* renamed from: A */
    protected abstract void mo23914A(byte[] bArr);

    /* renamed from: B */
    public void m23938B(byte[] bArr, int i) {
        mo23900w(i);
        mo23914A(bArr);
    }

    /* renamed from: C */
    protected abstract void mo23913C(CharSequence charSequence);

    /* renamed from: D */
    public void m23937D(CharSequence charSequence, int i) {
        mo23900w(i);
        mo23913C(charSequence);
    }

    /* renamed from: E */
    protected abstract void mo23912E(int i);

    /* renamed from: F */
    public void m23936F(int i, int i2) {
        mo23900w(i2);
        mo23912E(i);
    }

    /* renamed from: G */
    protected abstract void mo23911G(Parcelable parcelable);

    /* renamed from: H */
    public void m23935H(Parcelable parcelable, int i) {
        mo23900w(i);
        mo23911G(parcelable);
    }

    /* renamed from: I */
    protected abstract void mo23910I(String str);

    /* renamed from: J */
    public void m23934J(String str, int i) {
        mo23900w(i);
        mo23910I(str);
    }

    /* renamed from: K */
    protected <T extends AbstractC0821d> void m23933K(T t, AbstractC0819b abstractC0819b) {
        try {
            m23927e(t.getClass()).invoke(null, t, abstractC0819b);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    /* renamed from: L */
    public void m23932L(AbstractC0821d abstractC0821d) {
        if (abstractC0821d == null) {
            mo23910I(null);
            return;
        }
        m23930N(abstractC0821d);
        AbstractC0819b mo23908b = mo23908b();
        m23933K(abstractC0821d, mo23908b);
        mo23908b.mo23909a();
    }

    /* renamed from: M */
    public void m23931M(AbstractC0821d abstractC0821d, int i) {
        mo23900w(i);
        m23932L(abstractC0821d);
    }

    /* renamed from: a */
    protected abstract void mo23909a();

    /* renamed from: b */
    protected abstract AbstractC0819b mo23908b();

    /* renamed from: f */
    public boolean m23926f() {
        return false;
    }

    /* renamed from: g */
    protected abstract boolean mo23907g();

    /* renamed from: h */
    public boolean m23925h(boolean z, int i) {
        return !mo23904m(i) ? z : mo23907g();
    }

    /* renamed from: i */
    protected abstract byte[] mo23906i();

    /* renamed from: j */
    public byte[] m23924j(byte[] bArr, int i) {
        return !mo23904m(i) ? bArr : mo23906i();
    }

    /* renamed from: k */
    protected abstract CharSequence mo23905k();

    /* renamed from: l */
    public CharSequence m23923l(CharSequence charSequence, int i) {
        return !mo23904m(i) ? charSequence : mo23905k();
    }

    /* renamed from: m */
    protected abstract boolean mo23904m(int i);

    /* renamed from: n */
    protected <T extends AbstractC0821d> T m23922n(String str, AbstractC0819b abstractC0819b) {
        try {
            return (T) m23928d(str).invoke(null, abstractC0819b);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    /* renamed from: o */
    protected abstract int mo23903o();

    /* renamed from: p */
    public int m23921p(int i, int i2) {
        return !mo23904m(i2) ? i : mo23903o();
    }

    /* renamed from: q */
    protected abstract <T extends Parcelable> T mo23902q();

    /* renamed from: r */
    public <T extends Parcelable> T m23920r(T t, int i) {
        return !mo23904m(i) ? t : (T) mo23902q();
    }

    /* renamed from: s */
    protected abstract String mo23901s();

    /* renamed from: t */
    public String m23919t(String str, int i) {
        return !mo23904m(i) ? str : mo23901s();
    }

    /* renamed from: u */
    public <T extends AbstractC0821d> T m23918u() {
        String mo23901s = mo23901s();
        if (mo23901s == null) {
            return null;
        }
        return (T) m23922n(mo23901s, mo23908b());
    }

    /* renamed from: v */
    public <T extends AbstractC0821d> T m23917v(T t, int i) {
        return !mo23904m(i) ? t : (T) m23918u();
    }

    /* renamed from: w */
    protected abstract void mo23900w(int i);

    /* renamed from: x */
    public void m23916x(boolean z, boolean z2) {
    }

    /* renamed from: y */
    protected abstract void mo23899y(boolean z);

    /* renamed from: z */
    public void m23915z(boolean z, int i) {
        mo23900w(i);
        mo23899y(z);
    }
}
