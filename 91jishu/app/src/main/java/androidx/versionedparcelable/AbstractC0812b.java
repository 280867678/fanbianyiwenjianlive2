package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p006b.p020d.C0926a;

/* renamed from: androidx.versionedparcelable.b */
/* loaded from: classes.dex */
public abstract class AbstractC0812b {

    /* renamed from: a */
    protected final C0926a<String, Method> f4017a;

    /* renamed from: b */
    protected final C0926a<String, Method> f4018b;

    /* renamed from: c */
    protected final C0926a<String, Class> f4019c;

    public AbstractC0812b(C0926a<String, Method> c0926a, C0926a<String, Method> c0926a2, C0926a<String, Class> c0926a3) {
        this.f4017a = c0926a;
        this.f4018b = c0926a2;
        this.f4019c = c0926a3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    private void m22927N(AbstractC0814d abstractC0814d) {
        try {
            mo22907I(m22926c(abstractC0814d.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(abstractC0814d.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: c */
    private Class m22926c(Class<? extends AbstractC0814d> cls) {
        Class cls2 = this.f4019c.get(cls.getName());
        if (cls2 == null) {
            Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
            this.f4019c.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    /* renamed from: d */
    private Method m22925d(String str) {
        Method method = this.f4017a.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, AbstractC0812b.class.getClassLoader()).getDeclaredMethod("read", AbstractC0812b.class);
            this.f4017a.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* renamed from: e */
    private Method m22924e(Class cls) {
        Method method = this.f4018b.get(cls.getName());
        if (method == null) {
            Class m22926c = m22926c(cls);
            System.currentTimeMillis();
            Method declaredMethod = m22926c.getDeclaredMethod("write", cls, AbstractC0812b.class);
            this.f4018b.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* renamed from: A */
    protected abstract void mo22911A(byte[] bArr);

    /* renamed from: B */
    public void m22935B(byte[] bArr, int i) {
        mo22897w(i);
        mo22911A(bArr);
    }

    /* renamed from: C */
    protected abstract void mo22910C(CharSequence charSequence);

    /* renamed from: D */
    public void m22934D(CharSequence charSequence, int i) {
        mo22897w(i);
        mo22910C(charSequence);
    }

    /* renamed from: E */
    protected abstract void mo22909E(int i);

    /* renamed from: F */
    public void m22933F(int i, int i2) {
        mo22897w(i2);
        mo22909E(i);
    }

    /* renamed from: G */
    protected abstract void mo22908G(Parcelable parcelable);

    /* renamed from: H */
    public void m22932H(Parcelable parcelable, int i) {
        mo22897w(i);
        mo22908G(parcelable);
    }

    /* renamed from: I */
    protected abstract void mo22907I(String str);

    /* renamed from: J */
    public void m22931J(String str, int i) {
        mo22897w(i);
        mo22907I(str);
    }

    /* renamed from: K */
    protected <T extends AbstractC0814d> void m22930K(T t, AbstractC0812b abstractC0812b) {
        try {
            m22924e(t.getClass()).invoke(null, t, abstractC0812b);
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
    public void m22929L(AbstractC0814d abstractC0814d) {
        if (abstractC0814d == null) {
            mo22907I(null);
            return;
        }
        m22927N(abstractC0814d);
        AbstractC0812b mo22905b = mo22905b();
        m22930K(abstractC0814d, mo22905b);
        mo22905b.mo22906a();
    }

    /* renamed from: M */
    public void m22928M(AbstractC0814d abstractC0814d, int i) {
        mo22897w(i);
        m22929L(abstractC0814d);
    }

    /* renamed from: a */
    protected abstract void mo22906a();

    /* renamed from: b */
    protected abstract AbstractC0812b mo22905b();

    /* renamed from: f */
    public boolean m22923f() {
        return false;
    }

    /* renamed from: g */
    protected abstract boolean mo22904g();

    /* renamed from: h */
    public boolean m22922h(boolean z, int i) {
        return !mo22901m(i) ? z : mo22904g();
    }

    /* renamed from: i */
    protected abstract byte[] mo22903i();

    /* renamed from: j */
    public byte[] m22921j(byte[] bArr, int i) {
        return !mo22901m(i) ? bArr : mo22903i();
    }

    /* renamed from: k */
    protected abstract CharSequence mo22902k();

    /* renamed from: l */
    public CharSequence m22920l(CharSequence charSequence, int i) {
        return !mo22901m(i) ? charSequence : mo22902k();
    }

    /* renamed from: m */
    protected abstract boolean mo22901m(int i);

    /* renamed from: n */
    protected <T extends AbstractC0814d> T m22919n(String str, AbstractC0812b abstractC0812b) {
        try {
            return (T) m22925d(str).invoke(null, abstractC0812b);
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
    protected abstract int mo22900o();

    /* renamed from: p */
    public int m22918p(int i, int i2) {
        return !mo22901m(i2) ? i : mo22900o();
    }

    /* renamed from: q */
    protected abstract <T extends Parcelable> T mo22899q();

    /* renamed from: r */
    public <T extends Parcelable> T m22917r(T t, int i) {
        return !mo22901m(i) ? t : (T) mo22899q();
    }

    /* renamed from: s */
    protected abstract String mo22898s();

    /* renamed from: t */
    public String m22916t(String str, int i) {
        return !mo22901m(i) ? str : mo22898s();
    }

    /* renamed from: u */
    public <T extends AbstractC0814d> T m22915u() {
        String mo22898s = mo22898s();
        if (mo22898s == null) {
            return null;
        }
        return (T) m22919n(mo22898s, mo22905b());
    }

    /* renamed from: v */
    public <T extends AbstractC0814d> T m22914v(T t, int i) {
        return !mo22901m(i) ? t : (T) m22915u();
    }

    /* renamed from: w */
    protected abstract void mo22897w(int i);

    /* renamed from: x */
    public void m22913x(boolean z, boolean z2) {
    }

    /* renamed from: y */
    protected abstract void mo22896y(boolean z);

    /* renamed from: z */
    public void m22912z(boolean z, int i) {
        mo22897w(i);
        mo22896y(z);
    }
}
