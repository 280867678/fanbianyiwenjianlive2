package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.CipherLiteInputStream */
/* loaded from: classes2.dex */
public class CipherLiteInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private static final int f8474a = 1000;

    /* renamed from: b */
    private static final int f8475b = 512;

    /* renamed from: c */
    private static final int f8476c = 255;

    /* renamed from: d */
    private CipherLite f8477d;

    /* renamed from: e */
    private final boolean f8478e;

    /* renamed from: f */
    private final boolean f8479f;

    /* renamed from: g */
    private boolean f8480g;

    /* renamed from: h */
    private final byte[] f8481h;

    /* renamed from: i */
    private byte[] f8482i;

    /* renamed from: j */
    private int f8483j;

    /* renamed from: k */
    private int f8484k;

    public CipherLiteInputStream(InputStream inputStream, CipherLite cipherLite) {
        this(inputStream, cipherLite, 512, false, false);
    }

    public CipherLiteInputStream(InputStream inputStream, CipherLite cipherLite, int i) {
        this(inputStream, cipherLite, i, false, false);
    }

    public CipherLiteInputStream(InputStream inputStream, CipherLite cipherLite, int i, boolean z, boolean z2) {
        super(inputStream);
        this.f8480g = false;
        this.f8483j = 0;
        this.f8484k = 0;
        if (!z2 || z) {
            this.f8478e = z;
            this.f8479f = z2;
            this.f8477d = cipherLite;
            if (i <= 0 || i % 512 != 0) {
                throw new IllegalArgumentException("buffsize (" + i + ") must be a positive multiple of 512");
            }
            this.f8481h = new byte[i];
            return;
        }
        throw new IllegalArgumentException("lastMultiPart can only be true if multipart is true");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CipherLiteInputStream(InputStream inputStream) {
        this(inputStream, CipherLite.f8469a, 512, false, false);
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.f8483j >= this.f8484k) {
            if (this.f8480g) {
                return -1;
            }
            int i = 0;
            while (i <= 1000) {
                int c = m63204c();
                i++;
                if (c != 0) {
                    if (c == -1) {
                        return -1;
                    }
                }
            }
            throw new IOException("exceeded maximum number of attempts to read next chunk of data");
        }
        byte[] bArr = this.f8482i;
        int i2 = this.f8483j;
        this.f8483j = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f8483j >= this.f8484k) {
            if (this.f8480g) {
                return -1;
            }
            int i3 = 0;
            while (i3 <= 1000) {
                int c = m63204c();
                i3++;
                if (c != 0) {
                    if (c == -1) {
                        return -1;
                    }
                }
            }
            throw new IOException("exceeded maximum number of attempts to read next chunk of data");
        }
        if (i2 <= 0) {
            return 0;
        }
        int i4 = this.f8484k - this.f8483j;
        if (i2 >= i4) {
            i2 = i4;
        }
        System.arraycopy(this.f8482i, this.f8483j, bArr, i, i2);
        this.f8483j += i2;
        return i2;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        m65899f();
        long j2 = this.f8484k - this.f8483j;
        if (j > j2) {
            j = j2;
        }
        if (j < 0) {
            return 0L;
        }
        this.f8483j = (int) (this.f8483j + j);
        return j;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() {
        m65899f();
        return this.f8484k - this.f8483j;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
        if (!this.f8478e && !S3CryptoScheme.m63013a(this.f8477d.m63216d())) {
            try {
                this.f8477d.mo63091c();
            } catch (BadPaddingException | IllegalBlockSizeException unused) {
            }
        }
        this.f8483j = 0;
        this.f8484k = 0;
        m65899f();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        m65899f();
        return this.in.markSupported() && this.f8477d.mo63089l();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        m65899f();
        this.in.mark(i);
        this.f8477d.mo63088m();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        m65899f();
        this.in.reset();
        this.f8477d.mo63087n();
        m63206a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m63206a() {
        if (markSupported()) {
            this.f8483j = 0;
            this.f8484k = 0;
            this.f8480g = false;
        }
    }

    /* renamed from: c */
    private int m63204c() throws IOException {
        m65899f();
        if (this.f8480g) {
            return -1;
        }
        this.f8482i = null;
        int read = this.in.read(this.f8481h);
        int i = 0;
        if (read == -1) {
            this.f8480g = true;
            if (!this.f8478e || this.f8479f) {
                try {
                    this.f8482i = this.f8477d.mo63091c();
                    if (this.f8482i == null) {
                        return -1;
                    }
                    this.f8483j = 0;
                    this.f8484k = this.f8482i.length;
                    return this.f8484k;
                } catch (BadPaddingException e) {
                    if (S3CryptoScheme.m63013a(this.f8477d.m63216d())) {
                        throw new SecurityException(e);
                    }
                } catch (IllegalBlockSizeException unused) {
                }
            }
            return -1;
        }
        this.f8482i = this.f8477d.mo63092b(this.f8481h, 0, read);
        this.f8483j = 0;
        byte[] bArr = this.f8482i;
        if (bArr != null) {
            i = bArr.length;
        }
        this.f8484k = i;
        return this.f8484k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m63205b() {
        this.f8477d = this.f8477d.m63219a();
    }
}
