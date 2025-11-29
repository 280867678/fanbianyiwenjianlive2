package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p006b.p020d.C0908a;

/* renamed from: androidx.versionedparcelable.b */
/* loaded from: classes.dex */
public abstract class AbstractC0795b {

    /* renamed from: a */
    protected final C0908a<String, Method> f4011a;

    /* renamed from: b */
    protected final C0908a<String, Method> f4012b;

    /* renamed from: c */
    protected final C0908a<String, Class> f4013c;

    public AbstractC0795b(C0908a<String, Method> c0908a, C0908a<String, Method> c0908a2, C0908a<String, Class> c0908a3) {
        this.f4011a = c0908a;
        this.f4012b = c0908a2;
        this.f4013c = c0908a3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    private void m4590N(AbstractC0797d abstractC0797d) {
        try {
            mo4788I(m4591c(abstractC0797d.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(abstractC0797d.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: c */
    private Class m4591c(Class<? extends AbstractC0797d> cls) {
        Class cls2 = this.f4013c.get(cls.getName());
        if (cls2 == null) {
            Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
            this.f4013c.put(cls.getName(), cls3);
            return cls3;
        }
        return cls2;
    }

    /* renamed from: d */
    private Method m4592d(String str) {
        Method method = this.f4011a.get(str);
        if (method == null) {
            System.currentTimeMillis();
            Method declaredMethod = Class.forName(str, true, AbstractC0795b.class.getClassLoader()).getDeclaredMethod("read", AbstractC0795b.class);
            this.f4011a.put(str, declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* renamed from: e */
    private Method m4593e(Class cls) {
        Method method = this.f4012b.get(cls.getName());
        if (method == null) {
            Class m4591c = m4591c(cls);
            System.currentTimeMillis();
            Method declaredMethod = m4591c.getDeclaredMethod("write", cls, AbstractC0795b.class);
            this.f4012b.put(cls.getName(), declaredMethod);
            return declaredMethod;
        }
        return method;
    }

    /* renamed from: A */
    protected abstract void mo4780A(byte[] bArr);

    /* renamed from: B */
    public void mo4781B(byte[] bArr, int i) {
        mo4812w(i);
        mo4780A(bArr);
    }

    /* renamed from: C */
    protected abstract void mo4782C(CharSequence charSequence);

    /* renamed from: D */
    public void mo4783D(CharSequence charSequence, int i) {
        mo4812w(i);
        mo4782C(charSequence);
    }

    /* renamed from: E */
    protected abstract void mo4784E(int i);

    /* renamed from: F */
    public void mo4785F(int i, int i2) {
        mo4812w(i2);
        mo4784E(i);
    }

    /* renamed from: G */
    protected abstract void mo4786G(Parcelable parcelable);

    /* renamed from: H */
    public void mo4787H(Parcelable parcelable, int i) {
        mo4812w(i);
        mo4786G(parcelable);
    }

    /* renamed from: I */
    protected abstract void mo4788I(String str);

    /* renamed from: J */
    public void mo4789J(String str, int i) {
        mo4812w(i);
        mo4788I(str);
    }

    /* renamed from: K */
    protected <T extends AbstractC0797d> void mo4790K(T t, AbstractC0795b abstractC0795b) {
        try {
            m4593e(t.getClass()).invoke(null, t, abstractC0795b);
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
    public void mo4791L(AbstractC0797d abstractC0797d) {
        if (abstractC0797d == null) {
            mo4788I(null);
            return;
        }
        m4590N(abstractC0797d);
        AbstractC0795b mo4794b = mo4794b();
        mo4790K(abstractC0797d, mo4794b);
        mo4794b.mo4793a();
    }

    /* renamed from: M */
    public void mo4792M(AbstractC0797d abstractC0797d, int i) {
        mo4812w(i);
        mo4791L(abstractC0797d);
    }

    /* renamed from: a */
    protected abstract void mo4793a();

    /* renamed from: b */
    protected abstract AbstractC0795b mo4794b();

    /* renamed from: f */
    public boolean mo4795f() {
        return false;
    }

    /* renamed from: g */
    protected abstract boolean mo4796g();

    /* renamed from: h */
    public boolean mo4797h(boolean z, int i) {
        return !mo4802m(i) ? z : mo4796g();
    }

    /* renamed from: i */
    protected abstract byte[] mo4798i();

    /* renamed from: j */
    public byte[] mo4799j(byte[] bArr, int i) {
        return !mo4802m(i) ? bArr : mo4798i();
    }

    /* renamed from: k */
    protected abstract CharSequence mo4800k();

    /* renamed from: l */
    public CharSequence mo4801l(CharSequence charSequence, int i) {
        return !mo4802m(i) ? charSequence : mo4800k();
    }

    /* renamed from: m */
    protected abstract boolean mo4802m(int i);

    /* renamed from: n */
    protected <T extends AbstractC0797d> T mo4803n(String str, AbstractC0795b abstractC0795b) {
        try {
            return (T) m4592d(str).invoke(null, abstractC0795b);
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
    protected abstract int mo4804o();

    /* renamed from: p */
    public int mo4805p(int i, int i2) {
        return !mo4802m(i2) ? i : mo4804o();
    }

    /* renamed from: q */
    protected abstract <T extends Parcelable> T mo4806q();

    /* renamed from: r */
    public <T extends Parcelable> T mo4807r(T t, int i) {
        return !mo4802m(i) ? t : (T) mo4806q();
    }

    /* renamed from: s */
    protected abstract String mo4808s();

    /* renamed from: t */
    public String mo4809t(String str, int i) {
        return !mo4802m(i) ? str : mo4808s();
    }

    /* renamed from: u */
    public <T extends AbstractC0797d> T mo4810u() {
        String mo4808s = mo4808s();
        if (mo4808s == null) {
            return null;
        }
        return (T) mo4803n(mo4808s, mo4794b());
    }

    /* renamed from: v */
    public <T extends AbstractC0797d> T mo4811v(T t, int i) {
        return !mo4802m(i) ? t : (T) mo4810u();
    }

    /* renamed from: w */
    protected abstract void mo4812w(int i);

    /* renamed from: x */
    public void mo4813x(boolean z, boolean z2) {
    }

    /* renamed from: y */
    protected abstract void mo4814y(boolean z);

    /* renamed from: z */
    public void mo4815z(boolean z, int i) {
        mo4812w(i);
        mo4814y(z);
    }
}
