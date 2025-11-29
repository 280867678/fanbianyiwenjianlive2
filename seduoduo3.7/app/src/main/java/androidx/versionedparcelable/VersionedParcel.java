package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.collection.ArrayMap;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class VersionedParcel {

    /* renamed from: a */
    public final ArrayMap<String, Method> f6301a;

    /* renamed from: b */
    public final ArrayMap<String, Method> f6302b;

    /* renamed from: c */
    public final ArrayMap<String, Class> f6303c;

    /* renamed from: androidx.versionedparcelable.VersionedParcel$1 */
    /* loaded from: classes.dex */
    public class C07001 extends ObjectInputStream {
        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, C07001.class.getClassLoader());
            return cls != null ? cls : super.resolveClass(objectStreamClass);
        }
    }

    /* loaded from: classes.dex */
    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th) {
            super(th);
        }
    }

    public VersionedParcel(ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        this.f6301a = arrayMap;
        this.f6302b = arrayMap2;
        this.f6303c = arrayMap3;
    }

    /* renamed from: a */
    public abstract void mo36302a();

    /* renamed from: a */
    public abstract void mo36300a(Parcelable parcelable);

    /* renamed from: a */
    public abstract void mo36299a(CharSequence charSequence);

    /* renamed from: a */
    public abstract void mo36298a(boolean z);

    /* renamed from: a */
    public void mo36297a(boolean z, boolean z2) {
    }

    /* renamed from: a */
    public abstract void mo36296a(byte[] bArr);

    /* renamed from: a */
    public abstract boolean mo36301a(int i);

    /* renamed from: a */
    public boolean m36314a(boolean z, int i) {
        return !mo36301a(i) ? z : mo36290d();
    }

    /* renamed from: b */
    public abstract VersionedParcel mo36295b();

    /* renamed from: b */
    public abstract void mo36294b(int i);

    /* renamed from: b */
    public abstract void mo36293b(String str);

    /* renamed from: b */
    public void m36305b(boolean z, int i) {
        mo36294b(i);
        mo36298a(z);
    }

    /* renamed from: c */
    public abstract void mo36291c(int i);

    /* renamed from: c */
    public boolean mo36292c() {
        return false;
    }

    /* renamed from: d */
    public abstract boolean mo36290d();

    /* renamed from: e */
    public abstract byte[] mo36289e();

    /* renamed from: f */
    public abstract CharSequence mo36288f();

    /* renamed from: g */
    public abstract int mo36287g();

    /* renamed from: h */
    public abstract <T extends Parcelable> T mo36286h();

    /* renamed from: i */
    public abstract String mo36285i();

    /* renamed from: j */
    public <T extends VersionedParcelable> T m36303j() {
        String i = mo36285i();
        if (i == null) {
            return null;
        }
        return (T) m36315a(i, mo36295b());
    }

    /* renamed from: a */
    public int m36324a(int i, int i2) {
        return !mo36301a(i2) ? i : mo36287g();
    }

    /* renamed from: b */
    public void m36304b(byte[] bArr, int i) {
        mo36294b(i);
        mo36296a(bArr);
    }

    /* renamed from: a */
    public String m36316a(String str, int i) {
        return !mo36301a(i) ? str : mo36285i();
    }

    /* renamed from: b */
    public void m36308b(CharSequence charSequence, int i) {
        mo36294b(i);
        mo36299a(charSequence);
    }

    /* renamed from: a */
    public byte[] m36313a(byte[] bArr, int i) {
        return !mo36301a(i) ? bArr : mo36289e();
    }

    /* renamed from: b */
    public void m36312b(int i, int i2) {
        mo36294b(i2);
        mo36291c(i);
    }

    /* renamed from: a */
    public <T extends Parcelable> T m36323a(T t, int i) {
        return !mo36301a(i) ? t : (T) mo36286h();
    }

    /* renamed from: b */
    public void m36306b(String str, int i) {
        mo36294b(i);
        mo36293b(str);
    }

    /* renamed from: a */
    public CharSequence m36319a(CharSequence charSequence, int i) {
        return !mo36301a(i) ? charSequence : mo36288f();
    }

    /* renamed from: b */
    public void m36311b(Parcelable parcelable, int i) {
        mo36294b(i);
        mo36300a(parcelable);
    }

    /* renamed from: a */
    public void m36322a(VersionedParcelable versionedParcelable) {
        if (versionedParcelable == null) {
            mo36293b((String) null);
            return;
        }
        m36310b(versionedParcelable);
        VersionedParcel b = mo36295b();
        m36320a((VersionedParcel) versionedParcelable, b);
        b.mo36302a();
    }

    /* renamed from: b */
    public void m36309b(VersionedParcelable versionedParcelable, int i) {
        mo36294b(i);
        m36322a(versionedParcelable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m36310b(VersionedParcelable versionedParcelable) {
        try {
            mo36293b(m36318a((Class<? extends VersionedParcelable>) versionedParcelable.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(versionedParcelable.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: a */
    public <T extends VersionedParcelable> T m36321a(T t, int i) {
        return !mo36301a(i) ? t : (T) m36303j();
    }

    /* renamed from: b */
    public final Method m36307b(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f6302b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class a = m36318a(cls);
        System.currentTimeMillis();
        Method declaredMethod = a.getDeclaredMethod("write", cls, VersionedParcel.class);
        this.f6302b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: a */
    public <T extends VersionedParcelable> T m36315a(String str, VersionedParcel versionedParcel) {
        try {
            return (T) m36317a(str).invoke(null, versionedParcel);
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
    public <T extends VersionedParcelable> void m36320a(T t, VersionedParcel versionedParcel) {
        try {
            m36307b(t.getClass()).invoke(null, t, versionedParcel);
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
    public final Method m36317a(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f6301a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        this.f6301a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: a */
    public final Class m36318a(Class<? extends VersionedParcelable> cls) throws ClassNotFoundException {
        Class cls2 = this.f6303c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f6303c.put(cls.getName(), cls3);
        return cls3;
    }
}
