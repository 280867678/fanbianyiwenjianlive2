package d.b.a.o;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StrictLineReader.java */
/* loaded from: classes.dex */
public class b implements Closeable {

    /* renamed from: f  reason: collision with root package name */
    private static final byte f6350f = 13;

    /* renamed from: g  reason: collision with root package name */
    private static final byte f6351g = 10;

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f6352a;

    /* renamed from: b  reason: collision with root package name */
    private final Charset f6353b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f6354c;

    /* renamed from: d  reason: collision with root package name */
    private int f6355d;

    /* renamed from: e  reason: collision with root package name */
    private int f6356e;

    /* compiled from: StrictLineReader.java */
    /* loaded from: classes.dex */
    class a extends ByteArrayOutputStream {
        a(int i2) {
            super(i2);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i2 = ((ByteArrayOutputStream) this).count;
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, (i2 <= 0 || ((ByteArrayOutputStream) this).buf[i2 + (-1)] != 13) ? ((ByteArrayOutputStream) this).count : i2 - 1, b.this.f6353b.name());
            } catch (UnsupportedEncodingException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE, charset);
    }

    private void B() throws IOException {
        InputStream inputStream = this.f6352a;
        byte[] bArr = this.f6354c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f6355d = 0;
            this.f6356e = read;
            return;
        }
        throw new EOFException();
    }

    public String A() throws IOException {
        int i2;
        int i3;
        synchronized (this.f6352a) {
            if (this.f6354c != null) {
                if (this.f6355d >= this.f6356e) {
                    B();
                }
                for (int i4 = this.f6355d; i4 != this.f6356e; i4++) {
                    if (this.f6354c[i4] == 10) {
                        if (i4 != this.f6355d) {
                            i3 = i4 - 1;
                            if (this.f6354c[i3] == 13) {
                                String str = new String(this.f6354c, this.f6355d, i3 - this.f6355d, this.f6353b.name());
                                this.f6355d = i4 + 1;
                                return str;
                            }
                        }
                        i3 = i4;
                        String str2 = new String(this.f6354c, this.f6355d, i3 - this.f6355d, this.f6353b.name());
                        this.f6355d = i4 + 1;
                        return str2;
                    }
                }
                a aVar = new a((this.f6356e - this.f6355d) + 80);
                loop1: while (true) {
                    aVar.write(this.f6354c, this.f6355d, this.f6356e - this.f6355d);
                    this.f6356e = -1;
                    B();
                    i2 = this.f6355d;
                    while (i2 != this.f6356e) {
                        if (this.f6354c[i2] == 10) {
                            break loop1;
                        }
                        i2++;
                    }
                }
                if (i2 != this.f6355d) {
                    aVar.write(this.f6354c, this.f6355d, i2 - this.f6355d);
                }
                this.f6355d = i2 + 1;
                return aVar.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f6352a) {
            if (this.f6354c != null) {
                this.f6354c = null;
                this.f6352a.close();
            }
        }
    }

    public boolean z() {
        return this.f6356e == -1;
    }

    public b(InputStream inputStream, int i2, Charset charset) {
        if (inputStream == null || charset == null) {
            throw new NullPointerException();
        } else if (i2 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(c.f6358a)) {
            this.f6352a = inputStream;
            this.f6353b = charset;
            this.f6354c = new byte[i2];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }
}
