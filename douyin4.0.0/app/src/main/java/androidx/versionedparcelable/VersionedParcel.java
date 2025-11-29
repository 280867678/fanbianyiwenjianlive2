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
    private static final String f9102d = "VersionedParcel";

    /* renamed from: e */
    private static final int f9103e = -1;

    /* renamed from: f */
    private static final int f9104f = -2;

    /* renamed from: g */
    private static final int f9105g = -3;

    /* renamed from: h */
    private static final int f9106h = -4;

    /* renamed from: i */
    private static final int f9107i = -5;

    /* renamed from: j */
    private static final int f9108j = -6;

    /* renamed from: k */
    private static final int f9109k = -7;

    /* renamed from: l */
    private static final int f9110l = -9;

    /* renamed from: m */
    private static final int f9111m = 1;

    /* renamed from: n */
    private static final int f9112n = 2;

    /* renamed from: o */
    private static final int f9113o = 3;

    /* renamed from: p */
    private static final int f9114p = 4;

    /* renamed from: q */
    private static final int f9115q = 5;

    /* renamed from: r */
    private static final int f9116r = 7;

    /* renamed from: s */
    private static final int f9117s = 8;

    /* renamed from: a */
    protected final ArrayMap<String, Method> f9118a;

    /* renamed from: b */
    protected final ArrayMap<String, Method> f9119b;

    /* renamed from: c */
    protected final ArrayMap<String, Class> f9120c;

    /* renamed from: a */
    protected abstract void mo35184a(double d);

    /* renamed from: a */
    protected abstract void mo35183a(float f);

    /* renamed from: a */
    protected abstract void mo35182a(int i);

    /* renamed from: a */
    protected abstract void mo35180a(long j);

    /* renamed from: a */
    protected abstract void mo35179a(Bundle bundle);

    /* renamed from: a */
    protected abstract void mo35178a(IBinder iBinder);

    /* renamed from: a */
    protected abstract void mo35177a(IInterface iInterface);

    /* renamed from: a */
    protected abstract void mo35176a(Parcelable parcelable);

    /* renamed from: a */
    protected abstract void mo35175a(CharSequence charSequence);

    /* renamed from: a */
    protected abstract void mo35173a(String str);

    /* renamed from: a */
    protected abstract void mo35172a(boolean z);

    /* renamed from: a */
    public void mo35171a(boolean z, boolean z2) {
    }

    /* renamed from: a */
    protected abstract void mo35170a(byte[] bArr);

    /* renamed from: a */
    protected abstract void mo35169a(byte[] bArr, int i, int i2);

    /* renamed from: a */
    public boolean mo35185a() {
        return false;
    }

    /* renamed from: b */
    protected abstract void mo35168b();

    /* renamed from: b */
    protected abstract boolean mo35167b(int i);

    /* renamed from: c */
    protected abstract VersionedParcel mo35166c();

    /* renamed from: c */
    protected abstract void mo35165c(int i);

    /* renamed from: d */
    protected abstract int mo35164d();

    /* renamed from: e */
    protected abstract long mo35163e();

    /* renamed from: f */
    protected abstract float mo35162f();

    /* renamed from: g */
    protected abstract double mo35161g();

    /* renamed from: h */
    protected abstract String mo35160h();

    /* renamed from: i */
    protected abstract IBinder mo35159i();

    /* renamed from: j */
    protected abstract byte[] mo35158j();

    /* renamed from: k */
    protected abstract CharSequence mo35157k();

    /* renamed from: l */
    protected abstract <T extends Parcelable> T mo35156l();

    /* renamed from: m */
    protected abstract Bundle mo35155m();

    /* renamed from: n */
    protected abstract boolean mo35154n();

    public VersionedParcel(ArrayMap<String, Method> aVar, ArrayMap<String, Method> aVar2, ArrayMap<String, Class> aVar3) {
        this.f9118a = aVar;
        this.f9119b = aVar2;
        this.f9120c = aVar3;
    }

    /* renamed from: a */
    public void m35273a(IInterface iInterface, int i) {
        mo35165c(i);
        mo35177a(iInterface);
    }

    /* renamed from: a */
    public void m35275a(Bundle bundle, int i) {
        mo35165c(i);
        mo35179a(bundle);
    }

    /* renamed from: a */
    public void m35251a(boolean z, int i) {
        mo35165c(i);
        mo35172a(z);
    }

    /* renamed from: a */
    public void m35250a(byte[] bArr, int i) {
        mo35165c(i);
        mo35170a(bArr);
    }

    /* renamed from: a */
    public void m35249a(byte[] bArr, int i, int i2, int i3) {
        mo35165c(i3);
        mo35169a(bArr, i, i2);
    }

    /* renamed from: a */
    public void m35263a(CharSequence charSequence, int i) {
        mo35165c(i);
        mo35175a(charSequence);
    }

    /* renamed from: a */
    public void m35278a(int i, int i2) {
        mo35165c(i2);
        mo35182a(i);
    }

    /* renamed from: a */
    public void m35276a(long j, int i) {
        mo35165c(i);
        mo35180a(j);
    }

    /* renamed from: a */
    public void m35279a(float f, int i) {
        mo35165c(i);
        mo35183a(f);
    }

    /* renamed from: a */
    public void m35280a(double d, int i) {
        mo35165c(i);
        mo35184a(d);
    }

    /* renamed from: a */
    public void m35259a(String str, int i) {
        mo35165c(i);
        mo35173a(str);
    }

    /* renamed from: a */
    public void m35274a(IBinder iBinder, int i) {
        mo35165c(i);
        mo35178a(iBinder);
    }

    /* renamed from: a */
    public void m35272a(Parcelable parcelable, int i) {
        mo35165c(i);
        mo35176a(parcelable);
    }

    /* renamed from: b */
    public boolean m35212b(boolean z, int i) {
        return !mo35167b(i) ? z : mo35154n();
    }

    /* renamed from: b */
    public int m35232b(int i, int i2) {
        return !mo35167b(i2) ? i : mo35164d();
    }

    /* renamed from: b */
    public long m35230b(long j, int i) {
        return !mo35167b(i) ? j : mo35163e();
    }

    /* renamed from: b */
    public float m35233b(float f, int i) {
        return !mo35167b(i) ? f : mo35162f();
    }

    /* renamed from: b */
    public double m35234b(double d, int i) {
        return !mo35167b(i) ? d : mo35161g();
    }

    /* renamed from: b */
    public String m35217b(String str, int i) {
        return !mo35167b(i) ? str : mo35160h();
    }

    /* renamed from: b */
    public IBinder m35228b(IBinder iBinder, int i) {
        return !mo35167b(i) ? iBinder : mo35159i();
    }

    /* renamed from: b */
    public byte[] m35211b(byte[] bArr, int i) {
        return !mo35167b(i) ? bArr : mo35158j();
    }

    /* renamed from: b */
    public <T extends Parcelable> T m35227b(T t, int i) {
        return !mo35167b(i) ? t : (T) mo35156l();
    }

    /* renamed from: b */
    public Bundle m35229b(Bundle bundle, int i) {
        return !mo35167b(i) ? bundle : mo35155m();
    }

    /* renamed from: a */
    public void m35281a(byte b, int i) {
        mo35165c(i);
        mo35182a((int) b);
    }

    @RequiresApi(api = 21)
    /* renamed from: a */
    public void m35271a(Size size, int i) {
        mo35165c(i);
        mo35172a(size != null);
        if (size != null) {
            mo35182a(size.getWidth());
            mo35182a(size.getHeight());
        }
    }

    @RequiresApi(api = 21)
    /* renamed from: a */
    public void m35270a(SizeF sizeF, int i) {
        mo35165c(i);
        mo35172a(sizeF != null);
        if (sizeF != null) {
            mo35183a(sizeF.getWidth());
            mo35183a(sizeF.getHeight());
        }
    }

    /* renamed from: a */
    public void m35269a(SparseBooleanArray sparseBooleanArray, int i) {
        mo35165c(i);
        if (sparseBooleanArray == null) {
            mo35182a(-1);
            return;
        }
        int size = sparseBooleanArray.size();
        mo35182a(size);
        for (int i2 = 0; i2 < size; i2++) {
            mo35182a(sparseBooleanArray.keyAt(i2));
            mo35172a(sparseBooleanArray.valueAt(i2));
        }
    }

    /* renamed from: a */
    public void m35236a(boolean[] zArr, int i) {
        mo35165c(i);
        m35237a(zArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m35237a(boolean[] zArr) {
        if (zArr != null) {
            mo35182a(zArr.length);
            for (boolean z : zArr) {
                mo35182a(z ? 1 : 0);
            }
            return;
        }
        mo35182a(-1);
    }

    /* renamed from: b */
    public boolean[] m35203b(boolean[] zArr, int i) {
        return !mo35167b(i) ? zArr : m35202o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public boolean[] m35202o() {
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        boolean[] zArr = new boolean[d];
        for (int i = 0; i < d; i++) {
            zArr[i] = mo35164d() != 0;
        }
        return zArr;
    }

    /* renamed from: a */
    public void m35248a(char[] cArr, int i) {
        mo35165c(i);
        if (cArr != null) {
            mo35182a(cArr.length);
            for (char c : cArr) {
                mo35182a((int) c);
            }
            return;
        }
        mo35182a(-1);
    }

    /* renamed from: b */
    public CharSequence m35221b(CharSequence charSequence, int i) {
        return !mo35167b(i) ? charSequence : mo35157k();
    }

    /* renamed from: b */
    public char[] m35210b(char[] cArr, int i) {
        if (!mo35167b(i)) {
            return cArr;
        }
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        char[] cArr2 = new char[d];
        for (int i2 = 0; i2 < d; i2++) {
            cArr2[i2] = (char) mo35164d();
        }
        return cArr2;
    }

    /* renamed from: a */
    public void m35242a(int[] iArr, int i) {
        mo35165c(i);
        m35243a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m35243a(int[] iArr) {
        if (iArr != null) {
            mo35182a(iArr.length);
            for (int i : iArr) {
                mo35182a(i);
            }
            return;
        }
        mo35182a(-1);
    }

    /* renamed from: b */
    public int[] m35207b(int[] iArr, int i) {
        return !mo35167b(i) ? iArr : m35201p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public int[] m35201p() {
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        int[] iArr = new int[d];
        for (int i = 0; i < d; i++) {
            iArr[i] = mo35164d();
        }
        return iArr;
    }

    /* renamed from: a */
    public void m35240a(long[] jArr, int i) {
        mo35165c(i);
        m35241a(jArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m35241a(long[] jArr) {
        if (jArr != null) {
            mo35182a(jArr.length);
            for (long j : jArr) {
                mo35180a(j);
            }
            return;
        }
        mo35182a(-1);
    }

    /* renamed from: b */
    public long[] m35206b(long[] jArr, int i) {
        return !mo35167b(i) ? jArr : m35200q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public long[] m35200q() {
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        long[] jArr = new long[d];
        for (int i = 0; i < d; i++) {
            jArr[i] = mo35163e();
        }
        return jArr;
    }

    /* renamed from: a */
    public void m35244a(float[] fArr, int i) {
        mo35165c(i);
        m35245a(fArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m35245a(float[] fArr) {
        if (fArr != null) {
            mo35182a(fArr.length);
            for (float f : fArr) {
                mo35183a(f);
            }
            return;
        }
        mo35182a(-1);
    }

    /* renamed from: b */
    public float[] m35208b(float[] fArr, int i) {
        return !mo35167b(i) ? fArr : m35199r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public float[] m35199r() {
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        float[] fArr = new float[d];
        for (int i = 0; i < d; i++) {
            fArr[i] = mo35162f();
        }
        return fArr;
    }

    /* renamed from: a */
    public void m35246a(double[] dArr, int i) {
        mo35165c(i);
        m35247a(dArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m35247a(double[] dArr) {
        if (dArr != null) {
            mo35182a(dArr.length);
            for (double d : dArr) {
                mo35184a(d);
            }
            return;
        }
        mo35182a(-1);
    }

    /* renamed from: b */
    public double[] m35209b(double[] dArr, int i) {
        return !mo35167b(i) ? dArr : m35198s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public double[] m35198s() {
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        double[] dArr = new double[d];
        for (int i = 0; i < d; i++) {
            dArr[i] = mo35161g();
        }
        return dArr;
    }

    /* renamed from: a */
    public <T> void m35252a(Set<T> set, int i) {
        m35255a((Collection) set, i);
    }

    /* renamed from: a */
    public <T> void m35254a(List<T> list, int i) {
        m35255a((Collection) list, i);
    }

    /* renamed from: a */
    public <K, V> void m35253a(Map<K, V> map, int i) {
        mo35165c(i);
        if (map == null) {
            mo35182a(-1);
            return;
        }
        int size = map.size();
        mo35182a(size);
        if (size != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                arrayList.add(entry.getKey());
                arrayList2.add(entry.getValue());
            }
            m35256a((Collection) arrayList);
            m35256a((Collection) arrayList2);
        }
    }

    /* renamed from: a */
    private <T> void m35255a(Collection<T> collection, int i) {
        mo35165c(i);
        m35256a((Collection) collection);
    }

    /* renamed from: a */
    private <T> void m35256a(Collection<T> collection) {
        if (collection == null) {
            mo35182a(-1);
            return;
        }
        int size = collection.size();
        mo35182a(size);
        if (size > 0) {
            int a = m35260a((VersionedParcel) collection.iterator().next());
            mo35182a(a);
            switch (a) {
                case 1:
                    for (T t : collection) {
                        m35268a(t);
                    }
                    return;
                case 2:
                    for (T t2 : collection) {
                        mo35176a(t2);
                    }
                    return;
                case 3:
                    for (T t3 : collection) {
                        m35265a(t3);
                    }
                    return;
                case 4:
                    for (T t4 : collection) {
                        mo35173a(t4);
                    }
                    return;
                case 5:
                    for (T t5 : collection) {
                        mo35178a(t5);
                    }
                    return;
                case 6:
                default:
                    return;
                case 7:
                    for (T t6 : collection) {
                        mo35182a(t6.intValue());
                    }
                    return;
                case 8:
                    for (T t7 : collection) {
                        mo35183a(t7.floatValue());
                    }
                    return;
            }
        }
    }

    /* renamed from: a */
    public <T> void m35238a(T[] tArr, int i) {
        mo35165c(i);
        m35239a((Object[]) tArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public <T> void m35239a(T[] tArr) {
        if (tArr == null) {
            mo35182a(-1);
            return;
        }
        int length = tArr.length;
        mo35182a(length);
        if (length > 0) {
            int i = 0;
            int a = m35260a((VersionedParcel) tArr[0]);
            mo35182a(a);
            switch (a) {
                case 1:
                    while (i < length) {
                        m35268a((VersionedParcelable) tArr[i]);
                        i++;
                    }
                    return;
                case 2:
                    while (i < length) {
                        mo35176a((Parcelable) tArr[i]);
                        i++;
                    }
                    return;
                case 3:
                    while (i < length) {
                        m35265a((Serializable) tArr[i]);
                        i++;
                    }
                    return;
                case 4:
                    while (i < length) {
                        mo35173a((String) tArr[i]);
                        i++;
                    }
                    return;
                case 5:
                    while (i < length) {
                        mo35178a((IBinder) tArr[i]);
                        i++;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: a */
    private <T> int m35260a(T t) {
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
    public void m35267a(VersionedParcelable eVar, int i) {
        mo35165c(i);
        m35268a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m35268a(VersionedParcelable eVar) {
        if (eVar == null) {
            mo35173a((String) null);
            return;
        }
        m35223b(eVar);
        VersionedParcel c = mo35166c();
        m35266a((VersionedParcel) eVar, c);
        c.mo35168b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m35223b(VersionedParcelable eVar) {
        try {
            mo35173a(m35220b((Class<? extends VersionedParcelable>) eVar.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(eVar.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    /* renamed from: a */
    public void m35264a(Serializable serializable, int i) {
        mo35165c(i);
        m35265a(serializable);
    }

    /* renamed from: a */
    private void m35265a(Serializable serializable) {
        if (serializable == null) {
            mo35173a((String) null);
            return;
        }
        String name = serializable.getClass().getName();
        mo35173a(name);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(serializable);
            objectOutputStream.close();
            mo35170a(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException("VersionedParcelable encountered IOException writing serializable object (name = " + name + ")", e);
        }
    }

    /* renamed from: a */
    public void m35261a(Exception exc, int i) {
        mo35165c(i);
        if (exc == null) {
            m35197t();
            return;
        }
        int i2 = 0;
        if ((exc instanceof Parcelable) && exc.getClass().getClassLoader() == Parcelable.class.getClassLoader()) {
            i2 = f9110l;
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
            i2 = f9108j;
        } else if (exc instanceof UnsupportedOperationException) {
            i2 = f9109k;
        }
        mo35182a(i2);
        if (i2 != 0) {
            mo35173a(exc.getMessage());
            if (i2 == f9110l) {
                mo35176a((Parcelable) exc);
            }
        } else if (exc instanceof RuntimeException) {
            throw ((RuntimeException) exc);
        } else {
            throw new RuntimeException(exc);
        }
    }

    /* renamed from: t */
    protected void m35197t() {
        mo35182a(0);
    }

    /* renamed from: b */
    public Exception m35219b(Exception exc, int i) {
        int w;
        return (mo35167b(i) && (w = m35194w()) != 0) ? m35277a(w, mo35160h()) : exc;
    }

    /* renamed from: w */
    private int m35194w() {
        return mo35164d();
    }

    /* renamed from: a */
    private Exception m35277a(int i, String str) {
        return m35231b(i, str);
    }

    @NonNull
    /* renamed from: a */
    protected static Throwable m35257a(@NonNull Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    /* renamed from: b */
    private Exception m35231b(int i, String str) {
        switch (i) {
            case f9110l /* -9 */:
                return (Exception) mo35156l();
            case -8:
            default:
                return new RuntimeException("Unknown exception code: " + i + " msg " + str);
            case f9109k /* -7 */:
                return new UnsupportedOperationException(str);
            case f9108j /* -6 */:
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
    public byte m35235b(byte b, int i) {
        return !mo35167b(i) ? b : (byte) (mo35164d() & 255);
    }

    @RequiresApi(api = 21)
    /* renamed from: b */
    public Size m35226b(Size size, int i) {
        if (!mo35167b(i)) {
            return size;
        }
        if (mo35154n()) {
            return new Size(mo35164d(), mo35164d());
        }
        return null;
    }

    @RequiresApi(api = 21)
    /* renamed from: b */
    public SizeF m35225b(SizeF sizeF, int i) {
        if (!mo35167b(i)) {
            return sizeF;
        }
        if (mo35154n()) {
            return new SizeF(mo35162f(), mo35162f());
        }
        return null;
    }

    /* renamed from: b */
    public SparseBooleanArray m35224b(SparseBooleanArray sparseBooleanArray, int i) {
        if (!mo35167b(i)) {
            return sparseBooleanArray;
        }
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray(d);
        for (int i2 = 0; i2 < d; i2++) {
            sparseBooleanArray2.put(mo35164d(), mo35154n());
        }
        return sparseBooleanArray2;
    }

    /* renamed from: b */
    public <T> Set<T> m35213b(Set<T> set, int i) {
        return !mo35167b(i) ? set : (Set) m35216b((VersionedParcel) new ArraySet());
    }

    /* renamed from: b */
    public <T> List<T> m35215b(List<T> list, int i) {
        return !mo35167b(i) ? list : (List) m35216b((VersionedParcel) new ArrayList());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private <T, S extends Collection<T>> S m35216b(S s) {
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        if (d != 0) {
            int d2 = mo35164d();
            if (d >= 0) {
                switch (d2) {
                    case 1:
                        while (d > 0) {
                            s.add(m35196u());
                            d--;
                        }
                        break;
                    case 2:
                        while (d > 0) {
                            s.add(mo35156l());
                            d--;
                        }
                        break;
                    case 3:
                        while (d > 0) {
                            s.add(m35195v());
                            d--;
                        }
                        break;
                    case 4:
                        while (d > 0) {
                            s.add(mo35160h());
                            d--;
                        }
                        break;
                    case 5:
                        while (d > 0) {
                            s.add(mo35159i());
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
    public <K, V> Map<K, V> m35214b(Map<K, V> map, int i) {
        if (!mo35167b(i)) {
            return map;
        }
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        ArrayMap aVar = new ArrayMap();
        if (d == 0) {
            return aVar;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m35216b((VersionedParcel) arrayList);
        m35216b((VersionedParcel) arrayList2);
        for (int i2 = 0; i2 < d; i2++) {
            aVar.put(arrayList.get(i2), arrayList2.get(i2));
        }
        return aVar;
    }

    /* renamed from: b */
    public <T> T[] m35204b(T[] tArr, int i) {
        return !mo35167b(i) ? tArr : (T[]) m35205b(tArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public <T> T[] m35205b(T[] tArr) {
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(d);
        if (d != 0) {
            int d2 = mo35164d();
            if (d >= 0) {
                switch (d2) {
                    case 1:
                        while (d > 0) {
                            arrayList.add(m35196u());
                            d--;
                        }
                        break;
                    case 2:
                        while (d > 0) {
                            arrayList.add(mo35156l());
                            d--;
                        }
                        break;
                    case 3:
                        while (d > 0) {
                            arrayList.add(m35195v());
                            d--;
                        }
                        break;
                    case 4:
                        while (d > 0) {
                            arrayList.add(mo35160h());
                            d--;
                        }
                        break;
                    case 5:
                        while (d > 0) {
                            arrayList.add(mo35159i());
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
    public <T extends VersionedParcelable> T m35222b(T t, int i) {
        return !mo35167b(i) ? t : (T) m35196u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public <T extends VersionedParcelable> T m35196u() {
        String h = mo35160h();
        if (h == null) {
            return null;
        }
        return (T) m35258a(h, mo35166c());
    }

    /* renamed from: v */
    protected Serializable m35195v() {
        String h = mo35160h();
        if (h == null) {
            return null;
        }
        try {
            return (Serializable) new ObjectInputStream(new ByteArrayInputStream(mo35158j())) { // from class: androidx.versionedparcelable.VersionedParcel.1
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
    protected <T extends VersionedParcelable> T m35258a(String str, VersionedParcel versionedParcel) {
        try {
            return (T) ((VersionedParcelable) m35218b(str).invoke(null, versionedParcel));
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
    protected <T extends VersionedParcelable> void m35266a(T t, VersionedParcel versionedParcel) {
        try {
            m35262a((Class) t.getClass()).invoke(null, t, versionedParcel);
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
    private Method m35218b(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f9118a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        this.f9118a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: a */
    private Method m35262a(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f9119b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class b = m35220b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, VersionedParcel.class);
        this.f9119b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: b */
    private Class m35220b(Class<? extends VersionedParcelable> cls) throws ClassNotFoundException {
        Class cls2 = this.f9120c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f9120c.put(cls.getName(), cls3);
        return cls3;
    }

    /* loaded from: classes.dex */
    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th) {
            super(th);
        }
    }
}
