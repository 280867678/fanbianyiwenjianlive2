package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.collection.ArrayMap;
import androidx.versionedparcelable.VersionedParcel;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class VersionedParcelStream extends VersionedParcel {

    /* renamed from: d */
    public static final Charset f6312d = Charset.forName("UTF-16");

    /* renamed from: e */
    public final DataInputStream f6313e;

    /* renamed from: f */
    public final DataOutputStream f6314f;

    /* renamed from: g */
    public DataInputStream f6315g;

    /* renamed from: h */
    public DataOutputStream f6316h;

    /* renamed from: i */
    public FieldBuffer f6317i;

    /* renamed from: j */
    public boolean f6318j;

    /* renamed from: k */
    public int f6319k = 0;

    /* renamed from: l */
    public int f6320l = -1;

    /* renamed from: m */
    public int f6321m = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class FieldBuffer {

        /* renamed from: a */
        public final ByteArrayOutputStream f6322a = new ByteArrayOutputStream();

        /* renamed from: b */
        public final DataOutputStream f6323b = new DataOutputStream(this.f6322a);

        /* renamed from: c */
        public final int f6324c;

        /* renamed from: d */
        public final DataOutputStream f6325d;

        public FieldBuffer(int i, DataOutputStream dataOutputStream) {
            this.f6324c = i;
            this.f6325d = dataOutputStream;
        }

        /* renamed from: a */
        public void m36284a() throws IOException {
            this.f6323b.flush();
            int size = this.f6322a.size();
            this.f6325d.writeInt((this.f6324c << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.f6325d.writeInt(size);
            }
            this.f6322a.writeTo(this.f6325d);
        }
    }

    public VersionedParcelStream(InputStream inputStream, OutputStream outputStream, ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        DataOutputStream dataOutputStream = null;
        this.f6313e = inputStream != null ? new DataInputStream(new FilterInputStream(inputStream) { // from class: androidx.versionedparcelable.VersionedParcelStream.1
            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i = versionedParcelStream.f6321m;
                if (i == -1 || versionedParcelStream.f6319k < i) {
                    int read = super.read();
                    VersionedParcelStream.this.f6319k++;
                    return read;
                }
                throw new IOException();
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i = versionedParcelStream.f6321m;
                if (i == -1 || versionedParcelStream.f6319k < i) {
                    long skip = super.skip(j);
                    if (skip > 0) {
                        VersionedParcelStream.this.f6319k += (int) skip;
                    }
                    return skip;
                }
                throw new IOException();
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i3 = versionedParcelStream.f6321m;
                if (i3 == -1 || versionedParcelStream.f6319k < i3) {
                    int read = super.read(bArr, i, i2);
                    if (read > 0) {
                        VersionedParcelStream.this.f6319k += read;
                    }
                    return read;
                }
                throw new IOException();
            }
        }) : null;
        this.f6314f = outputStream != null ? new DataOutputStream(outputStream) : dataOutputStream;
        this.f6315g = this.f6313e;
        this.f6316h = this.f6314f;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36297a(boolean z, boolean z2) {
        if (z) {
            this.f6318j = z2;
            return;
        }
        throw new RuntimeException("Serialization of this object is not allowed");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public VersionedParcel mo36295b() {
        return new VersionedParcelStream(this.f6315g, this.f6316h, this.f6301a, this.f6302b, this.f6303c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo36291c(int i) {
        try {
            this.f6316h.writeInt(i);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public boolean mo36292c() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public boolean mo36290d() {
        try {
            return this.f6315g.readBoolean();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public byte[] mo36289e() {
        try {
            int readInt = this.f6315g.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f6315g.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public CharSequence mo36288f() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public int mo36287g() {
        try {
            return this.f6315g.readInt();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: h */
    public <T extends Parcelable> T mo36286h() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public String mo36285i() {
        try {
            int readInt = this.f6315g.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f6315g.readFully(bArr);
            return new String(bArr, f6312d);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo36294b(int i) {
        mo36302a();
        this.f6317i = new FieldBuffer(i, this.f6314f);
        this.f6316h = this.f6317i.f6323b;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36302a() {
        FieldBuffer fieldBuffer = this.f6317i;
        if (fieldBuffer != null) {
            try {
                if (fieldBuffer.f6322a.size() != 0) {
                    this.f6317i.m36284a();
                }
                this.f6317i = null;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo36293b(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(f6312d);
                this.f6316h.writeInt(bytes.length);
                this.f6316h.write(bytes);
                return;
            }
            this.f6316h.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public boolean mo36301a(int i) {
        while (this.f6320l != i) {
            try {
                if (String.valueOf(this.f6320l).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                if (this.f6319k < this.f6321m) {
                    this.f6313e.skip(this.f6321m - this.f6319k);
                }
                this.f6321m = -1;
                int readInt = this.f6313e.readInt();
                this.f6319k = 0;
                int i2 = readInt & 65535;
                if (i2 == 65535) {
                    i2 = this.f6313e.readInt();
                }
                this.f6320l = (readInt >> 16) & 65535;
                this.f6321m = i2;
            } catch (IOException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36296a(byte[] bArr) {
        try {
            if (bArr != null) {
                this.f6316h.writeInt(bArr.length);
                this.f6316h.write(bArr);
                return;
            }
            this.f6316h.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36299a(CharSequence charSequence) {
        if (!this.f6318j) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36298a(boolean z) {
        try {
            this.f6316h.writeBoolean(z);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo36300a(Parcelable parcelable) {
        if (!this.f6318j) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }
}
