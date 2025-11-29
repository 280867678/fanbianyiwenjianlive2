package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;
import com.google.android.exoplayer2.C;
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

/* compiled from: VersionedParcelStream.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
class d extends VersionedParcel {
    private static final Charset C = Charset.forName(C.k);
    private static final int D = 0;
    private static final int E = 1;
    private static final int F = 2;
    private static final int G = 3;
    private static final int H = 4;
    private static final int I = 5;
    private static final int J = 6;
    private static final int K = 7;
    private static final int L = 8;
    private static final int M = 9;
    private static final int N = 10;
    private static final int O = 11;
    private static final int P = 12;
    private static final int Q = 13;
    private static final int R = 14;
    private int A;
    int B;
    private final DataInputStream t;
    private final DataOutputStream u;
    private DataInputStream v;
    private DataOutputStream w;
    private b x;
    private boolean y;
    int z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VersionedParcelStream.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final ByteArrayOutputStream f2119a = new ByteArrayOutputStream();

        /* renamed from: b  reason: collision with root package name */
        final DataOutputStream f2120b = new DataOutputStream(this.f2119a);

        /* renamed from: c  reason: collision with root package name */
        private final int f2121c;

        /* renamed from: d  reason: collision with root package name */
        private final DataOutputStream f2122d;

        b(int i, DataOutputStream dataOutputStream) {
            this.f2121c = i;
            this.f2122d = dataOutputStream;
        }

        void a() throws IOException {
            this.f2120b.flush();
            int size = this.f2119a.size();
            this.f2122d.writeInt((this.f2121c << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.f2122d.writeInt(size);
            }
            this.f2119a.writeTo(this.f2122d);
        }
    }

    public d(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, new b.b.a(), new b.b.a(), new b.b.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(boolean z, boolean z2) {
        if (z) {
            this.y = z2;
            return;
        }
        throw new RuntimeException("Serialization of this object is not allowed");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        return new d(this.v, this.w, this.f2115a, this.f2116b, this.f2117c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void c(int i) {
        try {
            this.w.writeInt(i);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean c() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean d() {
        try {
            return this.v.readBoolean();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public Bundle f() {
        int m = m();
        if (m < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i = 0; i < m; i++) {
            a(m(), s(), bundle);
        }
        return bundle;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] g() {
        try {
            int readInt = this.v.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.v.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence h() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public double i() {
        try {
            return this.v.readDouble();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public float k() {
        try {
            return this.v.readFloat();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int m() {
        try {
            return this.v.readInt();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public long o() {
        try {
            return this.v.readLong();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T q() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        try {
            int readInt = this.v.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.v.readFully(bArr);
            return new String(bArr, C);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public IBinder t() {
        return null;
    }

    private d(InputStream inputStream, OutputStream outputStream, b.b.a<String, Method> aVar, b.b.a<String, Method> aVar2, b.b.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.z = 0;
        this.A = -1;
        this.B = -1;
        DataOutputStream dataOutputStream = null;
        this.t = inputStream != null ? new DataInputStream(new a(inputStream)) : null;
        this.u = outputStream != null ? new DataOutputStream(outputStream) : dataOutputStream;
        this.v = this.t;
        this.w = this.u;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void b(int i) {
        a();
        this.x = new b(i, this.u);
        this.w = this.x.f2120b;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        b bVar = this.x;
        if (bVar != null) {
            try {
                if (bVar.f2119a.size() != 0) {
                    this.x.a();
                }
                this.x = null;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
    }

    /* compiled from: VersionedParcelStream.java */
    /* loaded from: classes.dex */
    class a extends FilterInputStream {
        a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            d dVar = d.this;
            int i = dVar.B;
            if (i == -1 || dVar.z < i) {
                int read = super.read();
                d.this.z++;
                return read;
            }
            throw new IOException();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) throws IOException {
            d dVar = d.this;
            int i = dVar.B;
            if (i == -1 || dVar.z < i) {
                long skip = super.skip(j);
                if (skip > 0) {
                    d.this.z += (int) skip;
                }
                return skip;
            }
            throw new IOException();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            d dVar = d.this;
            int i3 = dVar.B;
            if (i3 == -1 || dVar.z < i3) {
                int read = super.read(bArr, i, i2);
                if (read > 0) {
                    d.this.z += read;
                }
                return read;
            }
            throw new IOException();
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean a(int i) {
        while (this.A != i) {
            try {
                if (String.valueOf(this.A).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                if (this.z < this.B) {
                    this.t.skip(this.B - this.z);
                }
                this.B = -1;
                int readInt = this.t.readInt();
                this.z = 0;
                int i2 = readInt & 65535;
                if (i2 == 65535) {
                    i2 = this.t.readInt();
                }
                this.A = (readInt >> 16) & 65535;
                this.B = i2;
            } catch (IOException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(byte[] bArr) {
        try {
            if (bArr != null) {
                this.w.writeInt(bArr.length);
                this.w.write(bArr);
                return;
            }
            this.w.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(byte[] bArr, int i, int i2) {
        try {
            if (bArr != null) {
                this.w.writeInt(i2);
                this.w.write(bArr, i, i2);
                return;
            }
            this.w.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void a(CharSequence charSequence) {
        if (!this.y) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(long j) {
        try {
            this.w.writeLong(j);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(float f) {
        try {
            this.w.writeFloat(f);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(double d2) {
        try {
            this.w.writeDouble(d2);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(C);
                this.w.writeInt(bytes.length);
                this.w.write(bytes);
                return;
            }
            this.w.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(boolean z) {
        try {
            this.w.writeBoolean(z);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(IBinder iBinder) {
        if (!this.y) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(Parcelable parcelable) {
        if (!this.y) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(IInterface iInterface) {
        if (!this.y) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a(Bundle bundle) {
        try {
            if (bundle != null) {
                Set<String> keySet = bundle.keySet();
                this.w.writeInt(keySet.size());
                for (String str : keySet) {
                    a(str);
                    a(bundle.get(str));
                }
                return;
            }
            this.w.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    private void a(Object obj) {
        if (obj == null) {
            c(0);
        } else if (obj instanceof Bundle) {
            c(1);
            a((Bundle) obj);
        } else if (obj instanceof String) {
            c(3);
            a((String) obj);
        } else if (obj instanceof String[]) {
            c(4);
            b((String[]) obj);
        } else if (obj instanceof Boolean) {
            c(5);
            a(((Boolean) obj).booleanValue());
        } else if (obj instanceof boolean[]) {
            c(6);
            a((boolean[]) obj);
        } else if (obj instanceof Double) {
            c(7);
            a(((Double) obj).doubleValue());
        } else if (obj instanceof double[]) {
            c(8);
            a((double[]) obj);
        } else if (obj instanceof Integer) {
            c(9);
            c(((Integer) obj).intValue());
        } else if (obj instanceof int[]) {
            c(10);
            a((int[]) obj);
        } else if (obj instanceof Long) {
            c(11);
            a(((Long) obj).longValue());
        } else if (obj instanceof long[]) {
            c(12);
            a((long[]) obj);
        } else if (obj instanceof Float) {
            c(13);
            a(((Float) obj).floatValue());
        } else if (obj instanceof float[]) {
            c(14);
            a((float[]) obj);
        } else {
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    private void a(int i, String str, Bundle bundle) {
        switch (i) {
            case 0:
                bundle.putParcelable(str, null);
                return;
            case 1:
                bundle.putBundle(str, f());
                return;
            case 2:
                bundle.putBundle(str, f());
                return;
            case 3:
                bundle.putString(str, s());
                return;
            case 4:
                bundle.putStringArray(str, (String[]) a((Object[]) new String[0]));
                return;
            case 5:
                bundle.putBoolean(str, d());
                return;
            case 6:
                bundle.putBooleanArray(str, e());
                return;
            case 7:
                bundle.putDouble(str, i());
                return;
            case 8:
                bundle.putDoubleArray(str, j());
                return;
            case 9:
                bundle.putInt(str, m());
                return;
            case 10:
                bundle.putIntArray(str, n());
                return;
            case 11:
                bundle.putLong(str, o());
                return;
            case 12:
                bundle.putLongArray(str, p());
                return;
            case 13:
                bundle.putFloat(str, k());
                return;
            case 14:
                bundle.putFloatArray(str, l());
                return;
            default:
                throw new RuntimeException("Unknown type " + i);
        }
    }
}
