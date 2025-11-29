package androidx.versionedparcelable;

import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import p005b.p006a.VersionedParcelable;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class VersionedParcel {

    /* loaded from: classes.dex */
    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th) {
            super(th);
        }
    }

    /* renamed from: c */
    public static <T extends VersionedParcelable> Class m21560c(T t) throws ClassNotFoundException {
        return m21572a((Class<? extends VersionedParcelable>) t.getClass());
    }

    /* renamed from: a */
    public int m21577a(int i, int i2) {
        return !mo21557a(i2) ? i : mo21548e();
    }

    /* renamed from: a */
    public abstract void mo21558a();

    /* renamed from: a */
    public abstract void mo21556a(Parcelable parcelable);

    /* renamed from: a */
    public abstract void mo21555a(String str);

    /* renamed from: a */
    public void m21569a(boolean z, boolean z2) {
    }

    /* renamed from: a */
    public abstract void mo21554a(byte[] bArr);

    /* renamed from: a */
    public abstract boolean mo21557a(int i);

    /* renamed from: b */
    public abstract VersionedParcel mo21553b();

    /* renamed from: b */
    public abstract void mo21552b(int i);

    /* renamed from: b */
    public void m21562b(byte[] bArr, int i) {
        mo21552b(i);
        mo21554a(bArr);
    }

    /* renamed from: c */
    public abstract void mo21551c(int i);

    /* renamed from: c */
    public boolean m21561c() {
        return false;
    }

    /* renamed from: d */
    public abstract byte[] mo21550d();

    /* renamed from: e */
    public abstract int mo21548e();

    /* renamed from: f */
    public abstract <T extends Parcelable> T mo21547f();

    /* renamed from: g */
    public abstract String mo21546g();

    /* renamed from: h */
    public <T extends VersionedParcelable> T m21559h() {
        String g = mo21546g();
        if (g == null) {
            return null;
        }
        return (T) m21570a(g, mo21553b());
    }

    /* renamed from: a */
    public String m21571a(String str, int i) {
        return !mo21557a(i) ? str : mo21546g();
    }

    /* renamed from: b */
    public void m21567b(int i, int i2) {
        mo21552b(i2);
        mo21551c(i);
    }

    /* renamed from: a */
    public byte[] m21568a(byte[] bArr, int i) {
        return !mo21557a(i) ? bArr : mo21550d();
    }

    /* renamed from: b */
    public void m21563b(String str, int i) {
        mo21552b(i);
        mo21555a(str);
    }

    /* renamed from: a */
    public <T extends Parcelable> T m21576a(T t, int i) {
        return !mo21557a(i) ? t : (T) mo21547f();
    }

    /* renamed from: b */
    public void m21566b(Parcelable parcelable, int i) {
        mo21552b(i);
        mo21556a(parcelable);
    }

    /* renamed from: a */
    public void m21575a(VersionedParcelable bVar) {
        if (bVar == null) {
            mo21555a((String) null);
            return;
        }
        m21565b(bVar);
        VersionedParcel b = mo21553b();
        m21573a(bVar, b);
        b.mo21558a();
    }

    /* renamed from: b */
    public void m21564b(VersionedParcelable bVar, int i) {
        mo21552b(i);
        m21575a(bVar);
    }

    /* renamed from: b */
    public final void m21565b(VersionedParcelable bVar) {
        try {
            mo21555a(m21572a((Class<? extends VersionedParcelable>) bVar.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(bVar.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: a */
    public <T extends VersionedParcelable> T m21574a(T t, int i) {
        return !mo21557a(i) ? t : (T) m21559h();
    }

    /* renamed from: a */
    public static <T extends VersionedParcelable> T m21570a(String str, VersionedParcel versionedParcel) {
        try {
            return (T) ((VersionedParcelable) Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class).invoke(null, versionedParcel));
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
    public static <T extends VersionedParcelable> void m21573a(T t, VersionedParcel versionedParcel) {
        try {
            m21560c(t).getDeclaredMethod("write", t.getClass(), VersionedParcel.class).invoke(null, t, versionedParcel);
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
    public static Class m21572a(Class<? extends VersionedParcelable> cls) throws ClassNotFoundException {
        return Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
    }
}
