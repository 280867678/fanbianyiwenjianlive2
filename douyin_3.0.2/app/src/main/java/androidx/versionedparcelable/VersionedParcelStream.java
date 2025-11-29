package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.p013b.ArrayMap;
import androidx.versionedparcelable.VersionedParcel;
import com.google.android.exoplayer2.C2061C;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.versionedparcelable.d */
/* loaded from: classes.dex */
class VersionedParcelStream extends VersionedParcel {

    /* renamed from: f */
    private static final Charset f7747f = Charset.forName(C2061C.f13151k);

    /* renamed from: g */
    private static final int f7748g = 0;

    /* renamed from: h */
    private static final int f7749h = 1;

    /* renamed from: i */
    private static final int f7750i = 2;

    /* renamed from: j */
    private static final int f7751j = 3;

    /* renamed from: k */
    private static final int f7752k = 4;

    /* renamed from: l */
    private static final int f7753l = 5;

    /* renamed from: m */
    private static final int f7754m = 6;

    /* renamed from: n */
    private static final int f7755n = 7;

    /* renamed from: o */
    private static final int f7756o = 8;

    /* renamed from: p */
    private static final int f7757p = 9;

    /* renamed from: q */
    private static final int f7758q = 10;

    /* renamed from: r */
    private static final int f7759r = 11;

    /* renamed from: s */
    private static final int f7760s = 12;

    /* renamed from: t */
    private static final int f7761t = 13;

    /* renamed from: u */
    private static final int f7762u = 14;

    /* renamed from: A */
    private boolean f7763A;

    /* renamed from: B */
    private int f7764B;

    /* renamed from: d */
    int f7765d;

    /* renamed from: e */
    int f7766e;

    /* renamed from: v */
    private final DataInputStream f7767v;

    /* renamed from: w */
    private final DataOutputStream f7768w;

    /* renamed from: x */
    private DataInputStream f7769x;

    /* renamed from: y */
    private DataOutputStream f7770y;

    /* renamed from: z */
    private C1068a f7771z;

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public boolean mo31199a() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public IBinder mo31173i() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: k */
    protected CharSequence mo31171k() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: l */
    public <T extends Parcelable> T mo31170l() {
        return null;
    }

    public VersionedParcelStream(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private VersionedParcelStream(InputStream inputStream, OutputStream outputStream, ArrayMap<String, Method> aVar, ArrayMap<String, Method> aVar2, ArrayMap<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f7765d = 0;
        this.f7764B = -1;
        this.f7766e = -1;
        DataOutputStream dataOutputStream = null;
        this.f7767v = inputStream != null ? new DataInputStream(new FilterInputStream(inputStream) { // from class: androidx.versionedparcelable.d.1
            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (VersionedParcelStream.this.f7766e == -1 || VersionedParcelStream.this.f7765d < VersionedParcelStream.this.f7766e) {
                    int read = super.read();
                    VersionedParcelStream.this.f7765d++;
                    return read;
                }
                throw new IOException();
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (VersionedParcelStream.this.f7766e == -1 || VersionedParcelStream.this.f7765d < VersionedParcelStream.this.f7766e) {
                    int read = super.read(bArr, i, i2);
                    if (read > 0) {
                        VersionedParcelStream.this.f7765d += read;
                    }
                    return read;
                }
                throw new IOException();
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) throws IOException {
                if (VersionedParcelStream.this.f7766e == -1 || VersionedParcelStream.this.f7765d < VersionedParcelStream.this.f7766e) {
                    long skip = super.skip(j);
                    if (skip > 0) {
                        VersionedParcelStream.this.f7765d += (int) skip;
                    }
                    return skip;
                }
                throw new IOException();
            }
        }) : null;
        this.f7768w = outputStream != null ? new DataOutputStream(outputStream) : dataOutputStream;
        this.f7769x = this.f7767v;
        this.f7770y = this.f7768w;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31185a(boolean z, boolean z2) {
        if (z) {
            this.f7763A = z2;
            return;
        }
        throw new RuntimeException("Serialization of this object is not allowed");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo31182b() {
        C1068a aVar = this.f7771z;
        if (aVar != null) {
            try {
                if (aVar.f7773a.size() != 0) {
                    this.f7771z.m31167a();
                }
                this.f7771z = null;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    protected VersionedParcel mo31180c() {
        return new VersionedParcelStream(this.f7769x, this.f7770y, this.f7732a, this.f7733b, this.f7734c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public boolean mo31181b(int i) {
        while (this.f7764B != i) {
            try {
                if (String.valueOf(this.f7764B).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                if (this.f7765d < this.f7766e) {
                    this.f7767v.skip(this.f7766e - this.f7765d);
                }
                this.f7766e = -1;
                int readInt = this.f7767v.readInt();
                this.f7765d = 0;
                int i2 = readInt & 65535;
                if (i2 == 65535) {
                    i2 = this.f7767v.readInt();
                }
                this.f7764B = (readInt >> 16) & 65535;
                this.f7766e = i2;
            } catch (IOException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo31179c(int i) {
        mo31182b();
        this.f7771z = new C1068a(i, this.f7768w);
        this.f7770y = this.f7771z.f7774b;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31184a(byte[] bArr) {
        try {
            if (bArr != null) {
                this.f7770y.writeInt(bArr.length);
                this.f7770y.write(bArr);
                return;
            }
            this.f7770y.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31183a(byte[] bArr, int i, int i2) {
        try {
            if (bArr != null) {
                this.f7770y.writeInt(i2);
                this.f7770y.write(bArr, i, i2);
                return;
            }
            this.f7770y.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    protected void mo31189a(CharSequence charSequence) {
        if (!this.f7763A) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31196a(int i) {
        try {
            this.f7770y.writeInt(i);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31194a(long j) {
        try {
            this.f7770y.writeLong(j);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31197a(float f) {
        try {
            this.f7770y.writeFloat(f);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31198a(double d) {
        try {
            this.f7770y.writeDouble(d);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31187a(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(f7747f);
                this.f7770y.writeInt(bytes.length);
                this.f7770y.write(bytes);
                return;
            }
            this.f7770y.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31186a(boolean z) {
        try {
            this.f7770y.writeBoolean(z);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31192a(IBinder iBinder) {
        if (!this.f7763A) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31190a(Parcelable parcelable) {
        if (!this.f7763A) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31191a(IInterface iInterface) {
        if (!this.f7763A) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public int mo31178d() {
        try {
            return this.f7769x.readInt();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public long mo31177e() {
        try {
            return this.f7769x.readLong();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public float mo31176f() {
        try {
            return this.f7769x.readFloat();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public double mo31175g() {
        try {
            return this.f7769x.readDouble();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: h */
    public String mo31174h() {
        try {
            int readInt = this.f7769x.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f7769x.readFully(bArr);
            return new String(bArr, f7747f);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: j */
    public byte[] mo31172j() {
        try {
            int readInt = this.f7769x.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f7769x.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: n */
    public boolean mo31168n() {
        try {
            return this.f7769x.readBoolean();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo31193a(Bundle bundle) {
        try {
            if (bundle != null) {
                Set<String> keySet = bundle.keySet();
                this.f7770y.writeInt(keySet.size());
                for (String str : keySet) {
                    mo31187a(str);
                    m31188a(bundle.get(str));
                }
                return;
            }
            this.f7770y.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: m */
    public Bundle mo31169m() {
        int d = mo31178d();
        if (d < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i = 0; i < d; i++) {
            m31195a(mo31178d(), mo31174h(), bundle);
        }
        return bundle;
    }

    /* renamed from: a */
    private void m31188a(Object obj) {
        if (obj == null) {
            mo31196a(0);
        } else if (obj instanceof Bundle) {
            mo31196a(1);
            mo31193a((Bundle) obj);
        } else if (obj instanceof String) {
            mo31196a(3);
            mo31187a((String) obj);
        } else if (obj instanceof String[]) {
            mo31196a(4);
            m31253a((Object[]) ((String[]) obj));
        } else if (obj instanceof Boolean) {
            mo31196a(5);
            mo31186a(((Boolean) obj).booleanValue());
        } else if (obj instanceof boolean[]) {
            mo31196a(6);
            m31251a((boolean[]) obj);
        } else if (obj instanceof Double) {
            mo31196a(7);
            mo31198a(((Double) obj).doubleValue());
        } else if (obj instanceof double[]) {
            mo31196a(8);
            m31261a((double[]) obj);
        } else if (obj instanceof Integer) {
            mo31196a(9);
            mo31196a(((Integer) obj).intValue());
        } else if (obj instanceof int[]) {
            mo31196a(10);
            m31257a((int[]) obj);
        } else if (obj instanceof Long) {
            mo31196a(11);
            mo31194a(((Long) obj).longValue());
        } else if (obj instanceof long[]) {
            mo31196a(12);
            m31255a((long[]) obj);
        } else if (obj instanceof Float) {
            mo31196a(13);
            mo31197a(((Float) obj).floatValue());
        } else if (obj instanceof float[]) {
            mo31196a(14);
            m31259a((float[]) obj);
        } else {
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    /* renamed from: a */
    private void m31195a(int i, String str, Bundle bundle) {
        switch (i) {
            case 0:
                bundle.putParcelable(str, null);
                return;
            case 1:
                bundle.putBundle(str, mo31169m());
                return;
            case 2:
                bundle.putBundle(str, mo31169m());
                return;
            case 3:
                bundle.putString(str, mo31174h());
                return;
            case 4:
                bundle.putStringArray(str, (String[]) m31219b(new String[0]));
                return;
            case 5:
                bundle.putBoolean(str, mo31168n());
                return;
            case 6:
                bundle.putBooleanArray(str, m31216o());
                return;
            case 7:
                bundle.putDouble(str, mo31175g());
                return;
            case 8:
                bundle.putDoubleArray(str, m31212s());
                return;
            case 9:
                bundle.putInt(str, mo31178d());
                return;
            case 10:
                bundle.putIntArray(str, m31215p());
                return;
            case 11:
                bundle.putLong(str, mo31177e());
                return;
            case 12:
                bundle.putLongArray(str, m31214q());
                return;
            case 13:
                bundle.putFloat(str, mo31176f());
                return;
            case 14:
                bundle.putFloatArray(str, m31213r());
                return;
            default:
                throw new RuntimeException("Unknown type " + i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VersionedParcelStream.java */
    /* renamed from: androidx.versionedparcelable.d$a */
    /* loaded from: classes.dex */
    public static class C1068a {

        /* renamed from: a */
        final ByteArrayOutputStream f7773a = new ByteArrayOutputStream();

        /* renamed from: b */
        final DataOutputStream f7774b = new DataOutputStream(this.f7773a);

        /* renamed from: c */
        private final int f7775c;

        /* renamed from: d */
        private final DataOutputStream f7776d;

        C1068a(int i, DataOutputStream dataOutputStream) {
            this.f7775c = i;
            this.f7776d = dataOutputStream;
        }

        /* renamed from: a */
        void m31167a() throws IOException {
            this.f7774b.flush();
            int size = this.f7773a.size();
            this.f7776d.writeInt((this.f7775c << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.f7776d.writeInt(size);
            }
            this.f7773a.writeTo(this.f7776d);
        }
    }
}
