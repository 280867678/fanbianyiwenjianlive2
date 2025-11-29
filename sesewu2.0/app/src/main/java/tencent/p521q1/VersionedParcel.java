package tencent.p521q1;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import tencent.p643u.ArrayMap;

/* renamed from: tencent.q1.a */
/* loaded from: classes.dex */
public abstract class VersionedParcel {

    /* renamed from: a */
    public final ArrayMap<String, Method> f17543a;

    /* renamed from: b */
    public final ArrayMap<String, Method> f17544b;

    /* renamed from: c */
    public final ArrayMap<String, Class> f17545c;

    public VersionedParcel(ArrayMap<String, Method> aVar, ArrayMap<String, Method> aVar2, ArrayMap<String, Class> aVar3) {
        this.f17543a = aVar;
        this.f17544b = aVar2;
        this.f17545c = aVar3;
    }

    /* renamed from: a */
    public abstract void mo4799a();

    /* renamed from: b */
    public abstract VersionedParcel mo4798b();

    /* renamed from: c */
    public final Class m4806c(Class<? extends VersionedParcelable> cls) {
        Class orDefault = this.f17545c.getOrDefault(cls.getName(), null);
        if (orDefault != null) {
            return orDefault;
        }
        Class<?> cls2 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f17545c.put(cls.getName(), cls2);
        return cls2;
    }

    /* renamed from: d */
    public final Method m4805d(String str) {
        Method orDefault = this.f17543a.getOrDefault(str, null);
        if (orDefault != null) {
            return orDefault;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        this.f17543a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: e */
    public final Method m4804e(Class cls) {
        Method orDefault = this.f17544b.getOrDefault(cls.getName(), null);
        if (orDefault != null) {
            return orDefault;
        }
        Class c = m4806c(cls);
        System.currentTimeMillis();
        Method declaredMethod = c.getDeclaredMethod("write", cls, VersionedParcel.class);
        this.f17544b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: f */
    public abstract boolean mo4797f();

    /* renamed from: g */
    public abstract byte[] mo4796g();

    /* renamed from: h */
    public abstract CharSequence mo4795h();

    /* renamed from: i */
    public abstract boolean mo4794i(int i);

    /* renamed from: j */
    public abstract int mo4793j();

    /* renamed from: k */
    public int m4803k(int i, int i2) {
        return !mo4794i(i2) ? i : mo4793j();
    }

    /* renamed from: l */
    public abstract <T extends Parcelable> T mo4792l();

    /* renamed from: m */
    public <T extends Parcelable> T m4802m(T t, int i) {
        return !mo4794i(i) ? t : (T) mo4792l();
    }

    /* renamed from: n */
    public abstract String mo4791n();

    /* renamed from: o */
    public <T extends VersionedParcelable> T m4801o() {
        String n = mo4791n();
        if (n == null) {
            return null;
        }
        try {
            return (T) m4805d(n).invoke(null, mo4798b());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    /* renamed from: p */
    public abstract void mo4790p(int i);

    /* renamed from: q */
    public abstract void mo4789q(boolean z);

    /* renamed from: r */
    public abstract void mo4788r(byte[] bArr);

    /* renamed from: s */
    public abstract void mo4787s(CharSequence charSequence);

    /* renamed from: t */
    public abstract void mo4786t(int i);

    /* renamed from: u */
    public abstract void mo4785u(Parcelable parcelable);

    /* renamed from: v */
    public abstract void mo4784v(String str);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public void m4800w(VersionedParcelable cVar) {
        if (cVar == null) {
            mo4784v(null);
            return;
        }
        try {
            mo4784v(m4806c(cVar.getClass()).getName());
            VersionedParcel b = mo4798b();
            try {
                m4804e(cVar.getClass()).invoke(null, cVar, b);
                b.mo4799a();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(cVar.getClass().getSimpleName() + " does not have a Parcelizer", e5);
        }
    }
}
