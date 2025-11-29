package androidx.versionedparcelable;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.NetworkOnMainThreadException;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.p013b.ArrayMap;
import androidx.p013b.ArraySet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public abstract class VersionedParcel {

    /* renamed from: d */
    private static final String f7716d = "VersionedParcel";

    /* renamed from: e */
    private static final int f7717e = -1;

    /* renamed from: f */
    private static final int f7718f = -2;

    /* renamed from: g */
    private static final int f7719g = -3;

    /* renamed from: h */
    private static final int f7720h = -4;

    /* renamed from: i */
    private static final int f7721i = -5;

    /* renamed from: j */
    private static final int f7722j = -6;

    /* renamed from: k */
    private static final int f7723k = -7;

    /* renamed from: l */
    private static final int f7724l = -9;

    /* renamed from: m */
    private static final int f7725m = 1;

    /* renamed from: n */
    private static final int f7726n = 2;

    /* renamed from: o */
    private static final int f7727o = 3;

    /* renamed from: p */
    private static final int f7728p = 4;

    /* renamed from: q */
    private static final int f7729q = 5;

    /* renamed from: r */
    private static final int f7730r = 7;

    /* renamed from: s */
    private static final int f7731s = 8;

    /* renamed from: a */
    protected final ArrayMap<String, Method> f7732a;

    /* renamed from: b */
    protected final ArrayMap<String, Method> f7733b;

    /* renamed from: c */
    protected final ArrayMap<String, Class> f7734c;

    /* renamed from: a */
    protected abstract void mo31198a(double d);

    /* renamed from: a */
    protected abstract void mo31197a(float f);

    /* renamed from: a */
    protected abstract void mo31196a(int i);

    /* renamed from: a */
    protected abstract void mo31194a(long j);

    /* renamed from: a */
    protected abstract void mo31193a(Bundle bundle);

    /* renamed from: a */
    protected abstract void mo31192a(IBinder iBinder);

    /* renamed from: a */
    protected abstract void mo31191a(IInterface iInterface);

    /* renamed from: a */
    protected abstract void mo31190a(Parcelable parcelable);

    /* renamed from: a */
    protected abstract void mo31189a(CharSequence charSequence);

    /* renamed from: a */
    protected abstract void mo31187a(String str);

    /* renamed from: a */
    protected abstract void mo31186a(boolean z);

    /* renamed from: a */
    public void mo31185a(boolean z, boolean z2) {
    }

    /* renamed from: a */
    protected abstract void mo31184a(byte[] bArr);

    /* renamed from: a */
    protected abstract void mo31183a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public boolean mo31199a() {
        return false;
    }

    /* renamed from: b */
    protected abstract void mo31182b();

    /* renamed from: b */
    protected abstract boolean mo31181b(int i);

    /* renamed from: c */
    protected abstract VersionedParcel mo31180c();

    /* renamed from: c */
    protected abstract void mo31179c(int i);

    /* renamed from: d */
    protected abstract int mo31178d();

    /* renamed from: e */
    protected abstract long mo31177e();

    /* renamed from: f */
    protected abstract float mo31176f();

    /* renamed from: g */
    protected abstract double mo31175g();

    /* renamed from: h */
    protected abstract String mo31174h();

    /* renamed from: i */
    protected abstract IBinder mo31173i();

    /* renamed from: j */
    protected abstract byte[] mo31172j();

    /* renamed from: k */
    protected abstract CharSequence mo31171k();

    /* renamed from: l */
    protected abstract <T extends Parcelable> T mo31170l();

    /* renamed from: m */
    protected abstract Bundle mo31169m();

    /* renamed from: n */
    protected abstract boolean mo31168n();

    public VersionedParcel(ArrayMap<String, Method> aVar, ArrayMap<String, Method> aVar2, ArrayMap<String, Class> aVar3) {
        this.f7732a = aVar;
        this.f7733b = aVar2;
        this.f7734c = aVar3;
    }

    /* renamed from: a */
    public void m31287a(IInterface iInterface, int i) {
        mo31179c(i);
        mo31191a(iInterface);
    }

    /* renamed from: a */
    public void m31289a(Bundle bundle, int i) {
        mo31179c(i);
        mo31193a(bundle);
    }

    /* renamed from: a */
    public void m31265a(boolean z, int i) {
        mo31179c(i);
        mo31186a(z);
    }

    /* renamed from: a */
    public void m31264a(byte[] bArr, int i) {
        mo31179c(i);
        mo31184a(bArr);
    }

    /* renamed from: a */
    public void m31263a(byte[] bArr, int i, int i2, int i3) {
        mo31179c(i3);
        mo31183a(bArr, i, i2);
    }

    /* renamed from: a */
    public void m31277a(CharSequence charSequence, int i) {
        mo31179c(i);
        mo31189a(charSequence);
    }

    /* renamed from: a */
    public void m31292a(int i, int i2) {
        mo31179c(i2);
        mo31196a(i);
    }

    /* renamed from: a */
    public void m31290a(long j, int i) {
        mo31179c(i);
        mo31194a(j);
    }

    /* renamed from: a */
    public void m31293a(float f, int i) {
        mo31179c(i);
        mo31197a(f);
    }

    /* renamed from: a */
    public void m31294a(double d, int i) {
        mo31179c(i);
        mo31198a(d);
    }

    /* renamed from: a */
    public void m31273a(String str, int i) {
        mo31179c(i);
        mo31187a(str);
    }

    /* renamed from: a */
    public void m31288a(IBinder iBinder, int i) {
        mo31179c(i);
        mo31192a(iBinder);
    }

    /* renamed from: a */
    public void m31286a(Parcelable parcelable, int i) {
        mo31179c(i);
        mo31190a(parcelable);
    }

    /* renamed from: b */
    public boolean m31226b(boolean z, int i) {
        return !mo31181b(i) ? z : mo31168n();
    }

    /* renamed from: b */
    public int m31246b(int i, int i2) {
        return !mo31181b(i2) ? i : mo31178d();
    }

    /* renamed from: b */
    public long m31244b(long j, int i) {
        return !mo31181b(i) ? j : mo31177e();
    }

    /* renamed from: b */
    public float m31247b(float f, int i) {
        return !mo31181b(i) ? f : mo31176f();
    }

    /* renamed from: b */
    public double m31248b(double d, int i) {
        return !mo31181b(i) ? d : mo31175g();
    }

    /* renamed from: b */
    public String m31231b(String str, int i) {
        return !mo31181b(i) ? str : mo31174h();
    }

    /* renamed from: b */
    public IBinder m31242b(IBinder iBinder, int i) {
        return !mo31181b(i) ? iBinder : mo31173i();
    }

    /* renamed from: b */
    public byte[] m31225b(byte[] bArr, int i) {
        return !mo31181b(i) ? bArr : mo31172j();
    }

    /* renamed from: b */
    public <T extends Parcelable> T m31241b(T t, int i) {
        return !mo31181b(i) ? t : (T) mo31170l();
    }

    /* renamed from: b */
    public Bundle m31243b(Bundle bundle, int i) {
        return !mo31181b(i) ? bundle : mo31169m();
    }

    /* renamed from: a */
    public void m31295a(byte b, int i) {
        mo31179c(i);
        mo31196a((int) b);
    }

    @RequiresApi(api = 21)
    /* renamed from: a */
    public void m31285a(Size size, int i) {
        mo31179c(i);
        mo31186a(size != null);
        if (size != null) {
            mo31196a(size.getWidth());
            mo31196a(size.getHeight());
        }
    }

    @RequiresApi(api = 21)
    /* renamed from: a */
    public void m31284a(SizeF sizeF, int i) {
        mo31179c(i);
        mo31186a(sizeF != null);
        if (sizeF != null) {
            mo31197a(sizeF.getWidth());
            mo31197a(sizeF.getHeight());
        }
    }

    /* renamed from: a */
    public void m31283a(SparseBooleanArray sparseBooleanArray, int i) {
        mo31179c(i);
        if (sparseBooleanArray == null) {
            mo31196a(-1);
            return;
        }
        int size = sparseBooleanArray.size();
        mo31196a(size);
        for (int i2 = 0; i2 < size; i2++) {
            mo31196a(sparseBooleanArray.keyAt(i2));
            mo31186a(sparseBooleanArray.valueAt(i2));
        }
    }

    /* renamed from: a */
    public void m31250a(boolean[] zArr, int i) {
        mo31179c(i);
        m31251a(zArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m31251a(boolean[] zArr) {
        if (zArr != null) {
            mo31196a(zArr.length);
            for (boolean z : zArr) {
                mo31196a(z ? 1 : 0);
            }
            return;
        }
        mo31196a(-1);
    }

    /* renamed from: b */
    public boolean[] m31217b(boolean[] zArr, int i) {
        return !mo31181b(i) ? zArr : m31216o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public boolean[] m31216o() {
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        boolean[] zArr = new boolean[d];
        for (int i = 0; i < d; i++) {
            zArr[i] = mo31178d() != 0;
        }
        return zArr;
    }

    /* renamed from: a */
    public void m31262a(char[] cArr, int i) {
        mo31179c(i);
        if (cArr != null) {
            mo31196a(cArr.length);
            for (char c : cArr) {
                mo31196a((int) c);
            }
            return;
        }
        mo31196a(-1);
    }

    /* renamed from: b */
    public CharSequence m31235b(CharSequence charSequence, int i) {
        return !mo31181b(i) ? charSequence : mo31171k();
    }

    /* renamed from: b */
    public char[] m31224b(char[] cArr, int i) {
        if (!mo31181b(i)) {
            return cArr;
        }
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        char[] cArr2 = new char[d];
        for (int i2 = 0; i2 < d; i2++) {
            cArr2[i2] = (char) mo31178d();
        }
        return cArr2;
    }

    /* renamed from: a */
    public void m31256a(int[] iArr, int i) {
        mo31179c(i);
        m31257a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m31257a(int[] iArr) {
        if (iArr != null) {
            mo31196a(iArr.length);
            for (int i : iArr) {
                mo31196a(i);
            }
            return;
        }
        mo31196a(-1);
    }

    /* renamed from: b */
    public int[] m31221b(int[] iArr, int i) {
        return !mo31181b(i) ? iArr : m31215p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public int[] m31215p() {
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        int[] iArr = new int[d];
        for (int i = 0; i < d; i++) {
            iArr[i] = mo31178d();
        }
        return iArr;
    }

    /* renamed from: a */
    public void m31254a(long[] jArr, int i) {
        mo31179c(i);
        m31255a(jArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m31255a(long[] jArr) {
        if (jArr != null) {
            mo31196a(jArr.length);
            for (long j : jArr) {
                mo31194a(j);
            }
            return;
        }
        mo31196a(-1);
    }

    /* renamed from: b */
    public long[] m31220b(long[] jArr, int i) {
        return !mo31181b(i) ? jArr : m31214q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public long[] m31214q() {
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        long[] jArr = new long[d];
        for (int i = 0; i < d; i++) {
            jArr[i] = mo31177e();
        }
        return jArr;
    }

    /* renamed from: a */
    public void m31258a(float[] fArr, int i) {
        mo31179c(i);
        m31259a(fArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m31259a(float[] fArr) {
        if (fArr != null) {
            mo31196a(fArr.length);
            for (float f : fArr) {
                mo31197a(f);
            }
            return;
        }
        mo31196a(-1);
    }

    /* renamed from: b */
    public float[] m31222b(float[] fArr, int i) {
        return !mo31181b(i) ? fArr : m31213r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public float[] m31213r() {
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        float[] fArr = new float[d];
        for (int i = 0; i < d; i++) {
            fArr[i] = mo31176f();
        }
        return fArr;
    }

    /* renamed from: a */
    public void m31260a(double[] dArr, int i) {
        mo31179c(i);
        m31261a(dArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m31261a(double[] dArr) {
        if (dArr != null) {
            mo31196a(dArr.length);
            for (double d : dArr) {
                mo31198a(d);
            }
            return;
        }
        mo31196a(-1);
    }

    /* renamed from: b */
    public double[] m31223b(double[] dArr, int i) {
        return !mo31181b(i) ? dArr : m31212s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public double[] m31212s() {
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        double[] dArr = new double[d];
        for (int i = 0; i < d; i++) {
            dArr[i] = mo31175g();
        }
        return dArr;
    }

    /* renamed from: a */
    public <T> void m31266a(Set<T> set, int i) {
        m31269a((Collection) set, i);
    }

    /* renamed from: a */
    public <T> void m31268a(List<T> list, int i) {
        m31269a((Collection) list, i);
    }

    /* renamed from: a */
    public <K, V> void m31267a(Map<K, V> map, int i) {
        mo31179c(i);
        if (map == null) {
            mo31196a(-1);
            return;
        }
        int size = map.size();
        mo31196a(size);
        if (size != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                arrayList.add(entry.getKey());
                arrayList2.add(entry.getValue());
            }
            m31270a((Collection) arrayList);
            m31270a((Collection) arrayList2);
        }
    }

    /* renamed from: a */
    private <T> void m31269a(Collection<T> collection, int i) {
        mo31179c(i);
        m31270a((Collection) collection);
    }

    /* renamed from: a */
    private <T> void m31270a(Collection<T> collection) {
        if (collection == null) {
            mo31196a(-1);
            return;
        }
        int size = collection.size();
        mo31196a(size);
        if (size > 0) {
            int a = m31274a((VersionedParcel) collection.iterator().next());
            mo31196a(a);
            switch (a) {
                case 1:
                    for (T t : collection) {
                        m31282a(t);
                    }
                    return;
                case 2:
                    for (T t2 : collection) {
                        mo31190a(t2);
                    }
                    return;
                case 3:
                    for (T t3 : collection) {
                        m31279a(t3);
                    }
                    return;
                case 4:
                    for (T t4 : collection) {
                        mo31187a(t4);
                    }
                    return;
                case 5:
                    for (T t5 : collection) {
                        mo31192a(t5);
                    }
                    return;
                case 6:
                default:
                    return;
                case 7:
                    for (T t6 : collection) {
                        mo31196a(t6.intValue());
                    }
                    return;
                case 8:
                    for (T t7 : collection) {
                        mo31197a(t7.floatValue());
                    }
                    return;
            }
        }
    }

    /* renamed from: a */
    public <T> void m31252a(T[] tArr, int i) {
        mo31179c(i);
        m31253a((Object[]) tArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public <T> void m31253a(T[] tArr) {
        if (tArr == null) {
            mo31196a(-1);
            return;
        }
        int length = tArr.length;
        mo31196a(length);
        if (length > 0) {
            int i = 0;
            int a = m31274a((VersionedParcel) tArr[0]);
            mo31196a(a);
            switch (a) {
                case 1:
                    while (i < length) {
                        m31282a((VersionedParcelable) tArr[i]);
                        i++;
                    }
                    return;
                case 2:
                    while (i < length) {
                        mo31190a((Parcelable) tArr[i]);
                        i++;
                    }
                    return;
                case 3:
                    while (i < length) {
                        m31279a((Serializable) tArr[i]);
                        i++;
                    }
                    return;
                case 4:
                    while (i < length) {
                        mo31187a((String) tArr[i]);
                        i++;
                    }
                    return;
                case 5:
                    while (i < length) {
                        mo31192a((IBinder) tArr[i]);
                        i++;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: a */
    private <T> int m31274a(T t) {
        if (t instanceof String) {
            return 4;
        }
        if (t instanceof Parcelable) {
            return 2;
        }
        if (t instanceof VersionedParcelable) {
            return 1;
        }
        if (t instanceof Serializable) {
            return 3;
        }
        if (t instanceof IBinder) {
            return 5;
        }
        if (t instanceof Integer) {
            return 7;
        }
        if (t instanceof Float) {
            return 8;
        }
        throw new IllegalArgumentException(t.getClass().getName() + " cannot be VersionedParcelled");
    }

    /* renamed from: a */
    public void m31281a(VersionedParcelable eVar, int i) {
        mo31179c(i);
        m31282a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m31282a(VersionedParcelable eVar) {
        if (eVar == null) {
            mo31187a((String) null);
            return;
        }
        m31237b(eVar);
        VersionedParcel c = mo31180c();
        m31280a((VersionedParcel) eVar, c);
        c.mo31182b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m31237b(VersionedParcelable eVar) {
        try {
            mo31187a(m31234b((Class<? extends VersionedParcelable>) eVar.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(eVar.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: a */
    public void m31278a(Serializable serializable, int i) {
        mo31179c(i);
        m31279a(serializable);
    }

    /* renamed from: a */
    private void m31279a(Serializable serializable) {
        if (serializable == null) {
            mo31187a((String) null);
            return;
        }
        String name = serializable.getClass().getName();
        mo31187a(name);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(serializable);
            objectOutputStream.close();
            mo31184a(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException("VersionedParcelable encountered IOException writing serializable object (name = " + name + ")", e);
        }
    }

    /* renamed from: a */
    public void m31275a(Exception exc, int i) {
        mo31179c(i);
        if (exc == null) {
            m31211t();
            return;
        }
        int i2 = 0;
        if ((exc instanceof Parcelable) && exc.getClass().getClassLoader() == Parcelable.class.getClassLoader()) {
            i2 = f7724l;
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
            i2 = f7722j;
        } else if (exc instanceof UnsupportedOperationException) {
            i2 = f7723k;
        }
        mo31196a(i2);
        if (i2 != 0) {
            mo31187a(exc.getMessage());
            if (i2 == f7724l) {
                mo31190a((Parcelable) exc);
            }
        } else if (exc instanceof RuntimeException) {
            throw ((RuntimeException) exc);
        } else {
            throw new RuntimeException(exc);
        }
    }

    /* renamed from: t */
    protected void m31211t() {
        mo31196a(0);
    }

    /* renamed from: b */
    public Exception m31233b(Exception exc, int i) {
        int w;
        return (mo31181b(i) && (w = m31208w()) != 0) ? m31291a(w, mo31174h()) : exc;
    }

    /* renamed from: w */
    private int m31208w() {
        return mo31178d();
    }

    /* renamed from: a */
    private Exception m31291a(int i, String str) {
        return m31245b(i, str);
    }

    @NonNull
    /* renamed from: a */
    protected static Throwable m31271a(@NonNull Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    /* renamed from: b */
    private Exception m31245b(int i, String str) {
        switch (i) {
            case f7724l /* -9 */:
                return (Exception) mo31170l();
            case -8:
            default:
                return new RuntimeException("Unknown exception code: " + i + " msg " + str);
            case f7723k /* -7 */:
                return new UnsupportedOperationException(str);
            case f7722j /* -6 */:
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
    public byte m31249b(byte b, int i) {
        return !mo31181b(i) ? b : (byte) (mo31178d() & 255);
    }

    @RequiresApi(api = 21)
    /* renamed from: b */
    public Size m31240b(Size size, int i) {
        if (!mo31181b(i)) {
            return size;
        }
        if (mo31168n()) {
            return new Size(mo31178d(), mo31178d());
        }
        return null;
    }

    @RequiresApi(api = 21)
    /* renamed from: b */
    public SizeF m31239b(SizeF sizeF, int i) {
        if (!mo31181b(i)) {
            return sizeF;
        }
        if (mo31168n()) {
            return new SizeF(mo31176f(), mo31176f());
        }
        return null;
    }

    /* renamed from: b */
    public SparseBooleanArray m31238b(SparseBooleanArray sparseBooleanArray, int i) {
        if (!mo31181b(i)) {
            return sparseBooleanArray;
        }
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray(d);
        for (int i2 = 0; i2 < d; i2++) {
            sparseBooleanArray2.put(mo31178d(), mo31168n());
        }
        return sparseBooleanArray2;
    }

    /* renamed from: b */
    public <T> Set<T> m31227b(Set<T> set, int i) {
        return !mo31181b(i) ? set : (Set) m31230b((VersionedParcel) new ArraySet());
    }

    /* renamed from: b */
    public <T> List<T> m31229b(List<T> list, int i) {
        return !mo31181b(i) ? list : (List) m31230b((VersionedParcel) new ArrayList());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private <T, S extends Collection<T>> S m31230b(S s) {
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        if (d != 0) {
            int d2 = mo31178d();
            if (d >= 0) {
                switch (d2) {
                    case 1:
                        while (d > 0) {
                            s.add(m31210u());
                            d--;
                        }
                        break;
                    case 2:
                        while (d > 0) {
                            s.add(mo31170l());
                            d--;
                        }
                        break;
                    case 3:
                        while (d > 0) {
                            s.add(m31209v());
                            d--;
                        }
                        break;
                    case 4:
                        while (d > 0) {
                            s.add(mo31174h());
                            d--;
                        }
                        break;
                    case 5:
                        while (d > 0) {
                            s.add(mo31173i());
                            d--;
                        }
                        break;
                }
            } else {
                return null;
            }
        }
        return s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public <K, V> Map<K, V> m31228b(Map<K, V> map, int i) {
        if (!mo31181b(i)) {
            return map;
        }
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        ArrayMap aVar = new ArrayMap();
        if (d == 0) {
            return aVar;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m31230b((VersionedParcel) arrayList);
        m31230b((VersionedParcel) arrayList2);
        for (int i2 = 0; i2 < d; i2++) {
            aVar.put(arrayList.get(i2), arrayList2.get(i2));
        }
        return aVar;
    }

    /* renamed from: b */
    public <T> T[] m31218b(T[] tArr, int i) {
        return !mo31181b(i) ? tArr : (T[]) m31219b(tArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public <T> T[] m31219b(T[] tArr) {
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(d);
        if (d != 0) {
            int d2 = mo31178d();
            if (d >= 0) {
                switch (d2) {
                    case 1:
                        while (d > 0) {
                            arrayList.add(m31210u());
                            d--;
                        }
                        break;
                    case 2:
                        while (d > 0) {
                            arrayList.add(mo31170l());
                            d--;
                        }
                        break;
                    case 3:
                        while (d > 0) {
                            arrayList.add(m31209v());
                            d--;
                        }
                        break;
                    case 4:
                        while (d > 0) {
                            arrayList.add(mo31174h());
                            d--;
                        }
                        break;
                    case 5:
                        while (d > 0) {
                            arrayList.add(mo31173i());
                            d--;
                        }
                        break;
                }
            } else {
                return null;
            }
        }
        return (T[]) arrayList.toArray(tArr);
    }

    /* renamed from: b */
    public <T extends VersionedParcelable> T m31236b(T t, int i) {
        return !mo31181b(i) ? t : (T) m31210u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public <T extends VersionedParcelable> T m31210u() {
        String h = mo31174h();
        if (h == null) {
            return null;
        }
        return (T) m31272a(h, mo31180c());
    }

    /* renamed from: v */
    protected Serializable m31209v() {
        String h = mo31174h();
        if (h == null) {
            return null;
        }
        try {
            return (Serializable) new ObjectInputStream(new ByteArrayInputStream(mo31172j())) { // from class: androidx.versionedparcelable.VersionedParcel.1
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
    protected <T extends VersionedParcelable> T m31272a(String str, VersionedParcel versionedParcel) {
        try {
            return (T) ((VersionedParcelable) m31232b(str).invoke(null, versionedParcel));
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
    protected <T extends VersionedParcelable> void m31280a(T t, VersionedParcel versionedParcel) {
        try {
            m31276a((Class) t.getClass()).invoke(null, t, versionedParcel);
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

    /* renamed from: b */
    private Method m31232b(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f7732a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        this.f7732a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: a */
    private Method m31276a(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f7733b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class b = m31234b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, VersionedParcel.class);
        this.f7733b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: b */
    private Class m31234b(Class<? extends VersionedParcelable> cls) throws ClassNotFoundException {
        Class cls2 = this.f7734c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f7734c.put(cls.getName(), cls3);
        return cls3;
    }

    /* loaded from: classes.dex */
    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th) {
            super(th);
        }
    }
}
