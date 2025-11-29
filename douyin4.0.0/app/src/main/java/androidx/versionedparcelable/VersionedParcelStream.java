package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.p013b.ArrayMap;
import androidx.versionedparcelable.VersionedParcel;
import com.google.android.exoplayer2.C2423C;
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
    private static final Charset f9133f = Charset.forName(C2423C.f15177k);

    /* renamed from: g */
    private static final int f9134g = 0;

    /* renamed from: h */
    private static final int f9135h = 1;

    /* renamed from: i */
    private static final int f9136i = 2;

    /* renamed from: j */
    private static final int f9137j = 3;

    /* renamed from: k */
    private static final int f9138k = 4;

    /* renamed from: l */
    private static final int f9139l = 5;

    /* renamed from: m */
    private static final int f9140m = 6;

    /* renamed from: n */
    private static final int f9141n = 7;

    /* renamed from: o */
    private static final int f9142o = 8;

    /* renamed from: p */
    private static final int f9143p = 9;

    /* renamed from: q */
    private static final int f9144q = 10;

    /* renamed from: r */
    private static final int f9145r = 11;

    /* renamed from: s */
    private static final int f9146s = 12;

    /* renamed from: t */
    private static final int f9147t = 13;

    /* renamed from: u */
    private static final int f9148u = 14;

    /* renamed from: A */
    private boolean f9149A;

    /* renamed from: B */
    private int f9150B;

    /* renamed from: d */
    int f9151d;

    /* renamed from: e */
    int f9152e;

    /* renamed from: v */
    private final DataInputStream f9153v;

    /* renamed from: w */
    private final DataOutputStream f9154w;

    /* renamed from: x */
    private DataInputStream f9155x;

    /* renamed from: y */
    private DataOutputStream f9156y;

    /* renamed from: z */
    private C1229a f9157z;

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public boolean mo35185a() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public IBinder mo35159i() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: k */
    protected CharSequence mo35157k() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: l */
    public <T extends Parcelable> T mo35156l() {
        return null;
    }

    public VersionedParcelStream(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private VersionedParcelStream(InputStream inputStream, OutputStream outputStream, ArrayMap<String, Method> aVar, ArrayMap<String, Method> aVar2, ArrayMap<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f9151d = 0;
        this.f9150B = -1;
        this.f9152e = -1;
        DataOutputStream dataOutputStream = null;
        this.f9153v = inputStream != null ? new DataInputStream(new FilterInputStream(inputStream) { // from class: androidx.versionedparcelable.d.1
            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (VersionedParcelStream.this.f9152e == -1 || VersionedParcelStream.this.f9151d < VersionedParcelStream.this.f9152e) {
                    int read = super.read();
                    VersionedParcelStream.this.f9151d++;
                    return read;
                }
                throw new IOException();
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (VersionedParcelStream.this.f9152e == -1 || VersionedParcelStream.this.f9151d < VersionedParcelStream.this.f9152e) {
                    int read = super.read(bArr, i, i2);
                    if (read > 0) {
                        VersionedParcelStream.this.f9151d += read;
                    }
                    return read;
                }
                throw new IOException();
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) throws IOException {
                if (VersionedParcelStream.this.f9152e == -1 || VersionedParcelStream.this.f9151d < VersionedParcelStream.this.f9152e) {
                    long skip = super.skip(j);
                    if (skip > 0) {
                        VersionedParcelStream.this.f9151d += (int) skip;
                    }
                    return skip;
                }
                throw new IOException();
            }
        }) : null;
        this.f9154w = outputStream != null ? new DataOutputStream(outputStream) : dataOutputStream;
        this.f9155x = this.f9153v;
        this.f9156y = this.f9154w;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35171a(boolean z, boolean z2) {
        if (z) {
            this.f9149A = z2;
            return;
        }
        throw new RuntimeException("Serialization of this object is not allowed");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo35168b() {
        C1229a aVar = this.f9157z;
        if (aVar != null) {
            try {
                if (aVar.f9159a.size() != 0) {
                    this.f9157z.m35153a();
                }
                this.f9157z = null;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    protected VersionedParcel mo35166c() {
        return new VersionedParcelStream(this.f9155x, this.f9156y, this.f9118a, this.f9119b, this.f9120c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public boolean mo35167b(int i) {
        while (this.f9150B != i) {
            try {
                if (String.valueOf(this.f9150B).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                if (this.f9151d < this.f9152e) {
                    this.f9153v.skip(this.f9152e - this.f9151d);
                }
                this.f9152e = -1;
                int readInt = this.f9153v.readInt();
                this.f9151d = 0;
                int i2 = readInt & 65535;
                if (i2 == 65535) {
                    i2 = this.f9153v.readInt();
                }
                this.f9150B = (readInt >> 16) & 65535;
                this.f9152e = i2;
            } catch (IOException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo35165c(int i) {
        mo35168b();
        this.f9157z = new C1229a(i, this.f9154w);
        this.f9156y = this.f9157z.f9160b;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35170a(byte[] bArr) {
        try {
            if (bArr != null) {
                this.f9156y.writeInt(bArr.length);
                this.f9156y.write(bArr);
                return;
            }
            this.f9156y.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35169a(byte[] bArr, int i, int i2) {
        try {
            if (bArr != null) {
                this.f9156y.writeInt(i2);
                this.f9156y.write(bArr, i, i2);
                return;
            }
            this.f9156y.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    protected void mo35175a(CharSequence charSequence) {
        if (!this.f9149A) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35182a(int i) {
        try {
            this.f9156y.writeInt(i);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35180a(long j) {
        try {
            this.f9156y.writeLong(j);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35183a(float f) {
        try {
            this.f9156y.writeFloat(f);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35184a(double d) {
        try {
            this.f9156y.writeDouble(d);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35173a(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(f9133f);
                this.f9156y.writeInt(bytes.length);
                this.f9156y.write(bytes);
                return;
            }
            this.f9156y.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35172a(boolean z) {
        try {
            this.f9156y.writeBoolean(z);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35178a(IBinder iBinder) {
        if (!this.f9149A) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35176a(Parcelable parcelable) {
        if (!this.f9149A) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35177a(IInterface iInterface) {
        if (!this.f9149A) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public int mo35164d() {
        try {
            return this.f9155x.readInt();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public long mo35163e() {
        try {
            return this.f9155x.readLong();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public float mo35162f() {
        try {
            return this.f9155x.readFloat();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public double mo35161g() {
        try {
            return this.f9155x.readDouble();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: h */
    public String mo35160h() {
        try {
            int readInt = this.f9155x.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f9155x.readFully(bArr);
            return new String(bArr, f9133f);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: j */
    public byte[] mo35158j() {
        try {
            int readInt = this.f9155x.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f9155x.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: n */
    public boolean mo35154n() {
        try {
            return this.f9155x.readBoolean();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo35179a(Bundle bundle) {
        try {
            if (bundle != null) {
                Set<String> keySet = bundle.keySet();
                this.f9156y.writeInt(keySet.size());
                for (String str : keySet) {
                    mo35173a(str);
                    m35174a(bundle.get(str));
                }
                return;
            }
            this.f9156y.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: m */
    public Bundle mo35155m() {
        int d = mo35164d();
        if (d < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i = 0; i < d; i++) {
            m35181a(mo35164d(), mo35160h(), bundle);
        }
        return bundle;
    }

    /* renamed from: a */
    private void m35174a(Object obj) {
        if (obj == null) {
            mo35182a(0);
        } else if (obj instanceof Bundle) {
            mo35182a(1);
            mo35179a((Bundle) obj);
        } else if (obj instanceof String) {
            mo35182a(3);
            mo35173a((String) obj);
        } else if (obj instanceof String[]) {
            mo35182a(4);
            m35239a((Object[]) ((String[]) obj));
        } else if (obj instanceof Boolean) {
            mo35182a(5);
            mo35172a(((Boolean) obj).booleanValue());
        } else if (obj instanceof boolean[]) {
            mo35182a(6);
            m35237a((boolean[]) obj);
        } else if (obj instanceof Double) {
            mo35182a(7);
            mo35184a(((Double) obj).doubleValue());
        } else if (obj instanceof double[]) {
            mo35182a(8);
            m35247a((double[]) obj);
        } else if (obj instanceof Integer) {
            mo35182a(9);
            mo35182a(((Integer) obj).intValue());
        } else if (obj instanceof int[]) {
            mo35182a(10);
            m35243a((int[]) obj);
        } else if (obj instanceof Long) {
            mo35182a(11);
            mo35180a(((Long) obj).longValue());
        } else if (obj instanceof long[]) {
            mo35182a(12);
            m35241a((long[]) obj);
        } else if (obj instanceof Float) {
            mo35182a(13);
            mo35183a(((Float) obj).floatValue());
        } else if (obj instanceof float[]) {
            mo35182a(14);
            m35245a((float[]) obj);
        } else {
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    /* renamed from: a */
    private void m35181a(int i, String str, Bundle bundle) {
        switch (i) {
            case 0:
                bundle.putParcelable(str, null);
                return;
            case 1:
                bundle.putBundle(str, mo35155m());
                return;
            case 2:
                bundle.putBundle(str, mo35155m());
                return;
            case 3:
                bundle.putString(str, mo35160h());
                return;
            case 4:
                bundle.putStringArray(str, (String[]) m35205b(new String[0]));
                return;
            case 5:
                bundle.putBoolean(str, mo35154n());
                return;
            case 6:
                bundle.putBooleanArray(str, m35202o());
                return;
            case 7:
                bundle.putDouble(str, mo35161g());
                return;
            case 8:
                bundle.putDoubleArray(str, m35198s());
                return;
            case 9:
                bundle.putInt(str, mo35164d());
                return;
            case 10:
                bundle.putIntArray(str, m35201p());
                return;
            case 11:
                bundle.putLong(str, mo35163e());
                return;
            case 12:
                bundle.putLongArray(str, m35200q());
                return;
            case 13:
                bundle.putFloat(str, mo35162f());
                return;
            case 14:
                bundle.putFloatArray(str, m35199r());
                return;
            default:
                throw new RuntimeException("Unknown type " + i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VersionedParcelStream.java */
    /* renamed from: androidx.versionedparcelable.d$a */
    /* loaded from: classes.dex */
    public static class C1229a {

        /* renamed from: a */
        final ByteArrayOutputStream f9159a = new ByteArrayOutputStream();

        /* renamed from: b */
        final DataOutputStream f9160b = new DataOutputStream(this.f9159a);

        /* renamed from: c */
        private final int f9161c;

        /* renamed from: d */
        private final DataOutputStream f9162d;

        C1229a(int i, DataOutputStream dataOutputStream) {
            this.f9161c = i;
            this.f9162d = dataOutputStream;
        }

        /* renamed from: a */
        void m35153a() throws IOException {
            this.f9160b.flush();
            int size = this.f9159a.size();
            this.f9162d.writeInt((this.f9161c << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.f9162d.writeInt(size);
            }
            this.f9159a.writeTo(this.f9162d);
        }
    }
}
