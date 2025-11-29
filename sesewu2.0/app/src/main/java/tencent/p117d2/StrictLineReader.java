package tencent.p117d2;

import androidx.recyclerview.widget.RecyclerView;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* renamed from: tencent.d2.b */
/* loaded from: classes.dex */
public class StrictLineReader implements Closeable {

    /* renamed from: a */
    public final InputStream f7181a;

    /* renamed from: b */
    public final Charset f7182b;

    /* renamed from: c */
    public byte[] f7183c;

    /* renamed from: d */
    public int f7184d;

    /* renamed from: e */
    public int f7185e;

    /* compiled from: StrictLineReader.java */
    /* renamed from: tencent.d2.b$a */
    /* loaded from: classes.dex */
    public class C1473a extends ByteArrayOutputStream {
        public C1473a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, StrictLineReader.this.f7182b.name());
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
    }

    public StrictLineReader(InputStream inputStream, Charset charset) {
        if (charset == null) {
            throw null;
        } else if (charset.equals(Util.f7186a)) {
            this.f7181a = inputStream;
            this.f7182b = charset;
            this.f7183c = new byte[RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    /* renamed from: b */
    public final void m9269b() {
        InputStream inputStream = this.f7181a;
        byte[] bArr = this.f7183c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f7184d = 0;
            this.f7185e = read;
            return;
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f7181a) {
            if (this.f7183c != null) {
                this.f7183c = null;
                this.f7181a.close();
            }
        }
    }

    /* renamed from: q */
    public String m9268q() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f7181a) {
            if (this.f7183c != null) {
                if (this.f7184d >= this.f7185e) {
                    m9269b();
                }
                for (int i3 = this.f7184d; i3 != this.f7185e; i3++) {
                    byte[] bArr2 = this.f7183c;
                    if (bArr2[i3] == 10) {
                        if (i3 != this.f7184d) {
                            i2 = i3 - 1;
                            if (bArr2[i2] == 13) {
                                byte[] bArr3 = this.f7183c;
                                int i4 = this.f7184d;
                                String str = new String(bArr3, i4, i2 - i4, this.f7182b.name());
                                this.f7184d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        byte[] bArr32 = this.f7183c;
                        int i42 = this.f7184d;
                        String str2 = new String(bArr32, i42, i2 - i42, this.f7182b.name());
                        this.f7184d = i3 + 1;
                        return str2;
                    }
                }
                C1473a aVar = new C1473a((this.f7185e - this.f7184d) + 80);
                loop1: while (true) {
                    byte[] bArr4 = this.f7183c;
                    int i5 = this.f7184d;
                    aVar.write(bArr4, i5, this.f7185e - i5);
                    this.f7185e = -1;
                    m9269b();
                    i = this.f7184d;
                    while (i != this.f7185e) {
                        bArr = this.f7183c;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f7184d;
                if (i != i6) {
                    aVar.write(bArr, i6, i - i6);
                }
                this.f7184d = i + 1;
                return aVar.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }
}
