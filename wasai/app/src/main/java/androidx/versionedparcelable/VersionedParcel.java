package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;

/* renamed from: androidx.versionedparcelable.a */
/* loaded from: classes.dex */
public abstract class VersionedParcel {
    /* renamed from: a */
    protected abstract void mo21667a(int i);

    /* renamed from: a */
    protected abstract void mo21666a(Parcelable parcelable);

    /* renamed from: a */
    protected abstract void mo21665a(String str);

    /* renamed from: a */
    public void m21677a(boolean z, boolean z2) {
    }

    /* renamed from: a */
    protected abstract void mo21664a(byte[] bArr);

    /* renamed from: a */
    public boolean m21686a() {
        return false;
    }

    /* renamed from: b */
    protected abstract void mo21663b();

    /* renamed from: b */
    protected abstract boolean mo21662b(int i);

    /* renamed from: c */
    protected abstract VersionedParcel mo21661c();

    /* renamed from: c */
    protected abstract void mo21660c(int i);

    /* renamed from: d */
    protected abstract int mo21659d();

    /* renamed from: e */
    protected abstract String mo21657e();

    /* renamed from: f */
    protected abstract byte[] mo21656f();

    /* renamed from: g */
    protected abstract <T extends Parcelable> T mo21655g();

    /* renamed from: a */
    public void m21676a(byte[] bArr, int i) {
        mo21660c(i);
        mo21664a(bArr);
    }

    /* renamed from: a */
    public void m21685a(int i, int i2) {
        mo21660c(i2);
        mo21667a(i);
    }

    /* renamed from: a */
    public void m21679a(String str, int i) {
        mo21660c(i);
        mo21665a(str);
    }

    /* renamed from: a */
    public void m21684a(Parcelable parcelable, int i) {
        mo21660c(i);
        mo21666a(parcelable);
    }

    /* renamed from: b */
    public int m21675b(int i, int i2) {
        return !mo21662b(i2) ? i : mo21659d();
    }

    /* renamed from: b */
    public String m21671b(String str, int i) {
        return !mo21662b(i) ? str : mo21657e();
    }

    /* renamed from: b */
    public byte[] m21670b(byte[] bArr, int i) {
        return !mo21662b(i) ? bArr : mo21656f();
    }

    /* renamed from: b */
    public <T extends Parcelable> T m21674b(T t, int i) {
        return !mo21662b(i) ? t : (T) mo21655g();
    }

    /* renamed from: a */
    public void m21682a(VersionedParcelable cVar, int i) {
        mo21660c(i);
        m21683a(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m21683a(VersionedParcelable cVar) {
        if (cVar == null) {
            mo21665a((String) null);
            return;
        }
        m21673b(cVar);
        VersionedParcel c = mo21661c();
        m21681a(cVar, c);
        c.mo21663b();
    }

    /* renamed from: b */
    private void m21673b(VersionedParcelable cVar) {
        try {
            mo21665a(m21680a((Class<? extends VersionedParcelable>) cVar.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(cVar.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: b */
    public <T extends VersionedParcelable> T m21672b(T t, int i) {
        return !mo21662b(i) ? t : (T) m21668h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public <T extends VersionedParcelable> T m21668h() {
        String e = mo21657e();
        if (e == null) {
            return null;
        }
        return (T) m21678a(e, mo21661c());
    }

    /* renamed from: a */
    protected static <T extends VersionedParcelable> T m21678a(String str, VersionedParcel aVar) {
        try {
            return (T) ((VersionedParcelable) Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class).invoke(null, aVar));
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

    /* renamed from: a */
    protected static <T extends VersionedParcelable> void m21681a(T t, VersionedParcel aVar) {
        try {
            m21669c(t).getDeclaredMethod("write", t.getClass(), VersionedParcel.class).invoke(null, t, aVar);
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

    /* renamed from: c */
    private static <T extends VersionedParcelable> Class m21669c(T t) throws ClassNotFoundException {
        return m21680a((Class<? extends VersionedParcelable>) t.getClass());
    }

    /* renamed from: a */
    private static Class m21680a(Class<? extends VersionedParcelable> cls) throws ClassNotFoundException {
        return Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
    }
}
