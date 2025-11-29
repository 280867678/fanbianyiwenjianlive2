package androidx.versionedparcelable;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.NetworkOnMainThreadException;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.RestrictTo;
import android.support.p019v4.util.ArraySet;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseBooleanArray;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes2.dex */
public abstract class VersionedParcel {

    /* renamed from: a */
    private static final String f2758a = "VersionedParcel";

    /* renamed from: b */
    private static final int f2759b = -1;

    /* renamed from: c */
    private static final int f2760c = -2;

    /* renamed from: d */
    private static final int f2761d = -3;

    /* renamed from: e */
    private static final int f2762e = -4;

    /* renamed from: f */
    private static final int f2763f = -5;

    /* renamed from: g */
    private static final int f2764g = -6;

    /* renamed from: h */
    private static final int f2765h = -7;

    /* renamed from: i */
    private static final int f2766i = -9;

    /* renamed from: j */
    private static final int f2767j = 1;

    /* renamed from: k */
    private static final int f2768k = 2;

    /* renamed from: l */
    private static final int f2769l = 3;

    /* renamed from: m */
    private static final int f2770m = 4;

    /* renamed from: n */
    private static final int f2771n = 5;

    /* renamed from: a */
    protected abstract void mo70431a(double d);

    /* renamed from: a */
    protected abstract void mo70430a(float f);

    /* renamed from: a */
    protected abstract void mo70429a(int i);

    /* renamed from: a */
    protected abstract void mo70427a(long j);

    /* renamed from: a */
    protected abstract void mo70426a(Bundle bundle);

    /* renamed from: a */
    protected abstract void mo70425a(IBinder iBinder);

    /* renamed from: a */
    protected abstract void mo70424a(IInterface iInterface);

    /* renamed from: a */
    protected abstract void mo70423a(Parcelable parcelable);

    /* renamed from: a */
    protected abstract void mo70421a(String str);

    /* renamed from: a */
    protected abstract void mo70420a(boolean z);

    /* renamed from: a */
    public void mo70419a(boolean z, boolean z2) {
    }

    /* renamed from: a */
    protected abstract void mo70418a(byte[] bArr);

    /* renamed from: a */
    protected abstract void mo70417a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public boolean mo70432a() {
        return false;
    }

    /* renamed from: b */
    protected abstract void mo70416b();

    /* renamed from: b */
    protected abstract boolean mo70415b(int i);

    /* renamed from: c */
    protected abstract VersionedParcel mo70414c();

    /* renamed from: c */
    protected abstract void mo70413c(int i);

    /* renamed from: d */
    protected abstract int mo70412d();

    /* renamed from: e */
    protected abstract long mo70411e();

    /* renamed from: f */
    protected abstract float mo70410f();

    /* renamed from: g */
    protected abstract double mo70409g();

    /* renamed from: h */
    protected abstract String mo70408h();

    /* renamed from: i */
    protected abstract IBinder mo70407i();

    /* renamed from: j */
    protected abstract byte[] mo70406j();

    /* renamed from: k */
    protected abstract <T extends Parcelable> T mo70405k();

    /* renamed from: l */
    protected abstract Bundle mo70404l();

    /* renamed from: m */
    protected abstract boolean mo70403m();

    /* renamed from: a */
    public void m70511a(IInterface iInterface, int i) {
        mo70413c(i);
        mo70424a(iInterface);
    }

    /* renamed from: a */
    public void m70513a(Bundle bundle, int i) {
        mo70413c(i);
        mo70426a(bundle);
    }

    /* renamed from: a */
    public void m70492a(boolean z, int i) {
        mo70413c(i);
        mo70420a(z);
    }

    /* renamed from: a */
    public void m70491a(byte[] bArr, int i) {
        mo70413c(i);
        mo70418a(bArr);
    }

    /* renamed from: a */
    public void m70490a(byte[] bArr, int i, int i2, int i3) {
        mo70413c(i3);
        mo70417a(bArr, i, i2);
    }

    /* renamed from: a */
    public void m70517a(int i, int i2) {
        mo70413c(i2);
        mo70429a(i);
    }

    /* renamed from: a */
    public void m70514a(long j, int i) {
        mo70413c(i);
        mo70427a(j);
    }

    /* renamed from: a */
    public void m70518a(float f, int i) {
        mo70413c(i);
        mo70430a(f);
    }

    /* renamed from: a */
    public void m70519a(double d, int i) {
        mo70413c(i);
        mo70431a(d);
    }

    /* renamed from: a */
    public void m70498a(String str, int i) {
        mo70413c(i);
        mo70421a(str);
    }

    /* renamed from: a */
    public void m70512a(IBinder iBinder, int i) {
        mo70413c(i);
        mo70425a(iBinder);
    }

    /* renamed from: a */
    public void m70510a(Parcelable parcelable, int i) {
        mo70413c(i);
        mo70423a(parcelable);
    }

    /* renamed from: b */
    public boolean m70458b(boolean z, int i) {
        return !mo70415b(i) ? z : mo70403m();
    }

    /* renamed from: b */
    public int m70473b(int i, int i2) {
        return !mo70415b(i2) ? i : mo70412d();
    }

    /* renamed from: b */
    public long m70471b(long j, int i) {
        return !mo70415b(i) ? j : mo70411e();
    }

    /* renamed from: b */
    public float m70474b(float f, int i) {
        return !mo70415b(i) ? f : mo70410f();
    }

    /* renamed from: b */
    public double m70475b(double d, int i) {
        return !mo70415b(i) ? d : mo70409g();
    }

    /* renamed from: b */
    public String m70461b(String str, int i) {
        return !mo70415b(i) ? str : mo70408h();
    }

    /* renamed from: b */
    public IBinder m70469b(IBinder iBinder, int i) {
        return !mo70415b(i) ? iBinder : mo70407i();
    }

    /* renamed from: b */
    public byte[] m70457b(byte[] bArr, int i) {
        return !mo70415b(i) ? bArr : mo70406j();
    }

    /* renamed from: b */
    public <T extends Parcelable> T m70468b(T t, int i) {
        return !mo70415b(i) ? t : (T) mo70405k();
    }

    /* renamed from: b */
    public Bundle m70470b(Bundle bundle, int i) {
        return !mo70415b(i) ? bundle : mo70404l();
    }

    /* renamed from: a */
    public void m70520a(byte b, int i) {
        mo70413c(i);
        mo70429a((int) b);
    }

    @AbstractC0213ak(m72228b = 21)
    /* renamed from: a */
    public void m70509a(Size size, int i) {
        mo70413c(i);
        mo70420a(size != null);
        if (size != null) {
            mo70429a(size.getWidth());
            mo70429a(size.getHeight());
        }
    }

    @AbstractC0213ak(m72228b = 21)
    /* renamed from: a */
    public void m70508a(SizeF sizeF, int i) {
        mo70413c(i);
        mo70420a(sizeF != null);
        if (sizeF != null) {
            mo70430a(sizeF.getWidth());
            mo70430a(sizeF.getHeight());
        }
    }

    /* renamed from: a */
    public void m70507a(SparseBooleanArray sparseBooleanArray, int i) {
        mo70413c(i);
        if (sparseBooleanArray == null) {
            mo70429a(-1);
            return;
        }
        int size = sparseBooleanArray.size();
        mo70429a(size);
        for (int i2 = 0; i2 < size; i2++) {
            mo70429a(sparseBooleanArray.keyAt(i2));
            mo70420a(sparseBooleanArray.valueAt(i2));
        }
    }

    /* renamed from: a */
    public void m70477a(boolean[] zArr, int i) {
        mo70413c(i);
        m70478a(zArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m70478a(boolean[] zArr) {
        if (zArr != null) {
            mo70429a(zArr.length);
            for (boolean z : zArr) {
                mo70429a(z ? 1 : 0);
            }
            return;
        }
        mo70429a(-1);
    }

    /* renamed from: b */
    public boolean[] m70449b(boolean[] zArr, int i) {
        return !mo70415b(i) ? zArr : m70447n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public boolean[] m70447n() {
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        boolean[] zArr = new boolean[d];
        for (int i = 0; i < d; i++) {
            zArr[i] = mo70412d() != 0;
        }
        return zArr;
    }

    /* renamed from: a */
    public void m70489a(char[] cArr, int i) {
        mo70413c(i);
        if (cArr != null) {
            mo70429a(cArr.length);
            for (char c : cArr) {
                mo70429a((int) c);
            }
            return;
        }
        mo70429a(-1);
    }

    /* renamed from: b */
    public char[] m70456b(char[] cArr, int i) {
        if (!mo70415b(i)) {
            return cArr;
        }
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        char[] cArr2 = new char[d];
        for (int i2 = 0; i2 < d; i2++) {
            cArr2[i2] = (char) mo70412d();
        }
        return cArr2;
    }

    /* renamed from: a */
    public void m70483a(int[] iArr, int i) {
        mo70413c(i);
        m70484a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m70484a(int[] iArr) {
        if (iArr != null) {
            mo70429a(iArr.length);
            for (int i : iArr) {
                mo70429a(i);
            }
            return;
        }
        mo70429a(-1);
    }

    /* renamed from: b */
    public int[] m70453b(int[] iArr, int i) {
        return !mo70415b(i) ? iArr : m70446o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public int[] m70446o() {
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        int[] iArr = new int[d];
        for (int i = 0; i < d; i++) {
            iArr[i] = mo70412d();
        }
        return iArr;
    }

    /* renamed from: a */
    public void m70481a(long[] jArr, int i) {
        mo70413c(i);
        m70482a(jArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m70482a(long[] jArr) {
        if (jArr != null) {
            mo70429a(jArr.length);
            for (long j : jArr) {
                mo70427a(j);
            }
            return;
        }
        mo70429a(-1);
    }

    /* renamed from: b */
    public long[] m70452b(long[] jArr, int i) {
        return !mo70415b(i) ? jArr : m70445p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public long[] m70445p() {
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        long[] jArr = new long[d];
        for (int i = 0; i < d; i++) {
            jArr[i] = mo70411e();
        }
        return jArr;
    }

    /* renamed from: a */
    public void m70485a(float[] fArr, int i) {
        mo70413c(i);
        m70486a(fArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m70486a(float[] fArr) {
        if (fArr != null) {
            mo70429a(fArr.length);
            for (float f : fArr) {
                mo70430a(f);
            }
            return;
        }
        mo70429a(-1);
    }

    /* renamed from: b */
    public float[] m70454b(float[] fArr, int i) {
        return !mo70415b(i) ? fArr : m70444q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public float[] m70444q() {
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        float[] fArr = new float[d];
        for (int i = 0; i < d; i++) {
            fArr[i] = mo70410f();
        }
        return fArr;
    }

    /* renamed from: a */
    public void m70487a(double[] dArr, int i) {
        mo70413c(i);
        m70488a(dArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m70488a(double[] dArr) {
        if (dArr != null) {
            mo70429a(dArr.length);
            for (double d : dArr) {
                mo70431a(d);
            }
            return;
        }
        mo70429a(-1);
    }

    /* renamed from: b */
    public double[] m70455b(double[] dArr, int i) {
        return !mo70415b(i) ? dArr : m70443r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public double[] m70443r() {
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        double[] dArr = new double[d];
        for (int i = 0; i < d; i++) {
            dArr[i] = mo70409g();
        }
        return dArr;
    }

    /* renamed from: a */
    public <T> void m70493a(Set<T> set, int i) {
        m70495a((Collection) set, i);
    }

    /* renamed from: a */
    public <T> void m70494a(List<T> list, int i) {
        m70495a((Collection) list, i);
    }

    /* renamed from: a */
    private <T> void m70495a(Collection<T> collection, int i) {
        mo70413c(i);
        if (collection == null) {
            mo70429a(-1);
            return;
        }
        int size = collection.size();
        mo70429a(size);
        if (size > 0) {
            int a = m70499a((VersionedParcel) collection.iterator().next());
            mo70429a(a);
            if (a == 1) {
                for (T t : collection) {
                    m70506a(t);
                }
            } else if (a == 2) {
                for (T t2 : collection) {
                    mo70423a(t2);
                }
            } else if (a == 3) {
                for (T t3 : collection) {
                    m70503a(t3);
                }
            } else if (a == 4) {
                for (T t4 : collection) {
                    mo70421a(t4);
                }
            } else if (a == 5) {
                for (T t5 : collection) {
                    mo70425a(t5);
                }
            }
        }
    }

    /* renamed from: a */
    public <T> void m70479a(T[] tArr, int i) {
        mo70413c(i);
        m70480a((Object[]) tArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public <T> void m70480a(T[] tArr) {
        if (tArr == null) {
            mo70429a(-1);
            return;
        }
        int length = tArr.length;
        mo70429a(length);
        if (length > 0) {
            int i = 0;
            int a = m70499a((VersionedParcel) tArr[0]);
            mo70429a(a);
            if (a == 1) {
                while (i < length) {
                    m70506a((AbstractC0998g) tArr[i]);
                    i++;
                }
            } else if (a == 2) {
                while (i < length) {
                    mo70423a((Parcelable) tArr[i]);
                    i++;
                }
            } else if (a == 3) {
                while (i < length) {
                    m70503a((Serializable) tArr[i]);
                    i++;
                }
            } else if (a == 4) {
                while (i < length) {
                    mo70421a((String) tArr[i]);
                    i++;
                }
            } else if (a == 5) {
                while (i < length) {
                    mo70425a((IBinder) tArr[i]);
                    i++;
                }
            }
        }
    }

    /* renamed from: a */
    private <T> int m70499a(T t) {
        if (t instanceof String) {
            return 4;
        }
        if (t instanceof Parcelable) {
            return 2;
        }
        if (t instanceof AbstractC0998g) {
            return 1;
        }
        if (t instanceof Serializable) {
            return 3;
        }
        if (t instanceof IBinder) {
            return 5;
        }
        throw new IllegalArgumentException(t.getClass().getName() + " cannot be VersionedParcelled");
    }

    /* renamed from: a */
    public void m70505a(AbstractC0998g gVar, int i) {
        mo70413c(i);
        m70506a(gVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m70506a(AbstractC0998g gVar) {
        if (gVar == null) {
            mo70421a((String) null);
            return;
        }
        m70464b(gVar);
        VersionedParcel c = mo70414c();
        m70504a(gVar, c);
        c.mo70416b();
    }

    /* renamed from: b */
    private void m70464b(AbstractC0998g gVar) {
        try {
            mo70421a(m70501a((Class<? extends AbstractC0998g>) gVar.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(gVar.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: a */
    public void m70502a(Serializable serializable, int i) {
        mo70413c(i);
        m70503a(serializable);
    }

    /* renamed from: a */
    private void m70503a(Serializable serializable) {
        if (serializable == null) {
            mo70421a((String) null);
            return;
        }
        String name = serializable.getClass().getName();
        mo70421a(name);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(serializable);
            objectOutputStream.close();
            mo70418a(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException("VersionedParcelable encountered IOException writing serializable object (name = " + name + ")", e);
        }
    }

    /* renamed from: a */
    public void m70500a(Exception exc, int i) {
        mo70413c(i);
        if (exc == null) {
            m70442s();
            return;
        }
        int i2 = 0;
        if ((exc instanceof Parcelable) && exc.getClass().getClassLoader() == Parcelable.class.getClassLoader()) {
            i2 = -9;
        } else if (exc instanceof SecurityException) {
            i2 = -1;
        } else if (exc instanceof BadParcelableException) {
            i2 = -2;
        } else if (exc instanceof IllegalArgumentException) {
            i2 = -3;
        } else if (exc instanceof NullPointerException) {
            i2 = -4;
        } else if (exc instanceof IllegalStateException) {
            i2 = -5;
        } else if (exc instanceof NetworkOnMainThreadException) {
            i2 = -6;
        } else if (exc instanceof UnsupportedOperationException) {
            i2 = -7;
        }
        mo70429a(i2);
        if (i2 != 0) {
            mo70421a(exc.getMessage());
            if (i2 == -9) {
                mo70423a((Parcelable) exc);
            }
        } else if (exc instanceof RuntimeException) {
            throw ((RuntimeException) exc);
        } else {
            throw new RuntimeException(exc);
        }
    }

    /* renamed from: s */
    protected void m70442s() {
        mo70429a(0);
    }

    /* renamed from: b */
    public Exception m70462b(Exception exc, int i) {
        int v;
        return (mo70415b(i) && (v = m70439v()) != 0) ? m70516a(v, mo70408h()) : exc;
    }

    /* renamed from: v */
    private int m70439v() {
        return mo70412d();
    }

    /* renamed from: a */
    private Exception m70516a(int i, String str) {
        return m70472b(i, str);
    }

    @AbstractC0208af
    /* renamed from: a */
    protected static Throwable m70496a(@AbstractC0208af Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    /* renamed from: b */
    private Exception m70472b(int i, String str) {
        switch (i) {
            case -9:
                return (Exception) mo70405k();
            case -8:
            default:
                return new RuntimeException("Unknown exception code: " + i + " msg " + str);
            case -7:
                return new UnsupportedOperationException(str);
            case -6:
                return new NetworkOnMainThreadException();
            case -5:
                return new IllegalStateException(str);
            case -4:
                return new NullPointerException(str);
            case -3:
                return new IllegalArgumentException(str);
            case -2:
                return new BadParcelableException(str);
            case -1:
                return new SecurityException(str);
        }
    }

    /* renamed from: b */
    public byte m70476b(byte b, int i) {
        return !mo70415b(i) ? b : (byte) (mo70412d() & 255);
    }

    @AbstractC0213ak(m72228b = 21)
    /* renamed from: b */
    public Size m70467b(Size size, int i) {
        if (!mo70415b(i)) {
            return size;
        }
        if (mo70403m()) {
            return new Size(mo70412d(), mo70412d());
        }
        return null;
    }

    @AbstractC0213ak(m72228b = 21)
    /* renamed from: b */
    public SizeF m70466b(SizeF sizeF, int i) {
        if (!mo70415b(i)) {
            return sizeF;
        }
        if (mo70403m()) {
            return new SizeF(mo70410f(), mo70410f());
        }
        return null;
    }

    /* renamed from: b */
    public SparseBooleanArray m70465b(SparseBooleanArray sparseBooleanArray, int i) {
        if (!mo70415b(i)) {
            return sparseBooleanArray;
        }
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray(d);
        for (int i2 = 0; i2 < d; i2++) {
            sparseBooleanArray2.put(mo70412d(), mo70403m());
        }
        return sparseBooleanArray2;
    }

    /* renamed from: b */
    public <T> Set<T> m70459b(Set<T> set, int i) {
        return !mo70415b(i) ? set : (Set) m70515a(i, (int) new ArraySet());
    }

    /* renamed from: b */
    public <T> List<T> m70460b(List<T> list, int i) {
        return !mo70415b(i) ? list : (List) m70515a(i, (int) new ArrayList());
    }

    /* renamed from: a */
    private <T, S extends Collection<T>> S m70515a(int i, S s) {
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        if (d != 0) {
            int d2 = mo70412d();
            if (d < 0) {
                return null;
            }
            if (d2 == 1) {
                while (d > 0) {
                    s.add(m70441t());
                    d--;
                }
            } else if (d2 == 2) {
                while (d > 0) {
                    s.add(mo70405k());
                    d--;
                }
            } else if (d2 == 3) {
                while (d > 0) {
                    s.add(m70440u());
                    d--;
                }
            } else if (d2 == 4) {
                while (d > 0) {
                    s.add(mo70408h());
                    d--;
                }
            } else if (d2 == 5) {
                while (d > 0) {
                    s.add(mo70407i());
                    d--;
                }
            }
        }
        return s;
    }

    /* renamed from: b */
    public <T> T[] m70450b(T[] tArr, int i) {
        return !mo70415b(i) ? tArr : (T[]) m70451b(tArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public <T> T[] m70451b(T[] tArr) {
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(d);
        if (d != 0) {
            int d2 = mo70412d();
            if (d < 0) {
                return null;
            }
            if (d2 == 1) {
                while (d > 0) {
                    arrayList.add(m70441t());
                    d--;
                }
            } else if (d2 == 2) {
                while (d > 0) {
                    arrayList.add(mo70405k());
                    d--;
                }
            } else if (d2 == 3) {
                while (d > 0) {
                    arrayList.add(m70440u());
                    d--;
                }
            } else if (d2 == 4) {
                while (d > 0) {
                    arrayList.add(mo70408h());
                    d--;
                }
            } else if (d2 == 5) {
                while (d > 0) {
                    arrayList.add(mo70407i());
                    d--;
                }
            }
        }
        return (T[]) arrayList.toArray(tArr);
    }

    /* renamed from: b */
    public <T extends AbstractC0998g> T m70463b(T t, int i) {
        return !mo70415b(i) ? t : (T) m70441t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public <T extends AbstractC0998g> T m70441t() {
        String h = mo70408h();
        if (h == null) {
            return null;
        }
        return (T) m70497a(h, mo70414c());
    }

    /* renamed from: u */
    protected Serializable m70440u() {
        String h = mo70408h();
        if (h == null) {
            return null;
        }
        try {
            return (Serializable) new ObjectInputStream(new ByteArrayInputStream(mo70406j())) { // from class: androidx.versionedparcelable.VersionedParcel.1
                @Override // java.io.ObjectInputStream
                protected Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
                    Class<?> cls = Class.forName(objectStreamClass.getName(), false, getClass().getClassLoader());
                    return cls != null ? cls : super.resolveClass(objectStreamClass);
                }
            }.readObject();
        } catch (IOException e) {
            throw new RuntimeException("VersionedParcelable encountered IOException reading a Serializable object (name = " + h + ")", e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = " + h + ")", e2);
        }
    }

    /* renamed from: a */
    protected static <T extends AbstractC0998g> T m70497a(String str, VersionedParcel versionedParcel) {
        try {
            return (T) Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class).invoke(null, versionedParcel);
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
    protected static <T extends AbstractC0998g> void m70504a(T t, VersionedParcel versionedParcel) {
        try {
            m70448c(t).getDeclaredMethod("write", t.getClass(), VersionedParcel.class).invoke(null, t, versionedParcel);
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
    private static <T extends AbstractC0998g> Class m70448c(T t) throws ClassNotFoundException {
        return m70501a((Class<? extends AbstractC0998g>) t.getClass());
    }

    /* renamed from: a */
    private static Class m70501a(Class<? extends AbstractC0998g> cls) throws ClassNotFoundException {
        return Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
    }

    /* loaded from: classes2.dex */
    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th) {
            super(th);
        }
    }
}
