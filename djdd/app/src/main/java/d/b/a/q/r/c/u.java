package d.b.a.q.r.c;

import a.b.a.g0;
import a.b.a.w0;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import d.b.a.q.p.z.b;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: RecyclableBufferedInputStream.java */
/* loaded from: classes.dex */
public class u extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    private volatile byte[] f6994a;

    /* renamed from: b  reason: collision with root package name */
    private int f6995b;

    /* renamed from: c  reason: collision with root package name */
    private int f6996c;

    /* renamed from: d  reason: collision with root package name */
    private int f6997d;

    /* renamed from: e  reason: collision with root package name */
    private int f6998e;

    /* renamed from: f  reason: collision with root package name */
    private final b f6999f;

    /* compiled from: RecyclableBufferedInputStream.java */
    /* loaded from: classes.dex */
    static class a extends IOException {

        /* renamed from: a  reason: collision with root package name */
        private static final long f7000a = -4338378848813561757L;

        a(String str) {
            super(str);
        }
    }

    public u(@g0 InputStream inputStream, @g0 b bVar) {
        this(inputStream, bVar, b.STANDARD_BUFFER_SIZE_BYTES);
    }

    private static IOException B() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i2 = this.f6997d;
        if (i2 != -1) {
            int i3 = this.f6998e - i2;
            int i4 = this.f6996c;
            if (i3 < i4) {
                if (i2 == 0 && i4 > bArr.length && this.f6995b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length > i4) {
                        length = i4;
                    }
                    byte[] bArr2 = (byte[]) this.f6999f.b(length, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f6994a = bArr2;
                    this.f6999f.put(bArr);
                    bArr = bArr2;
                } else {
                    int i5 = this.f6997d;
                    if (i5 > 0) {
                        System.arraycopy(bArr, i5, bArr, 0, bArr.length - i5);
                    }
                }
                this.f6998e -= this.f6997d;
                this.f6997d = 0;
                this.f6995b = 0;
                int i6 = this.f6998e;
                int read = inputStream.read(bArr, i6, bArr.length - i6);
                int i7 = this.f6998e;
                if (read > 0) {
                    i7 += read;
                }
                this.f6995b = i7;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f6997d = -1;
            this.f6998e = 0;
            this.f6995b = read2;
        }
        return read2;
    }

    public synchronized void A() {
        if (this.f6994a != null) {
            this.f6999f.put(this.f6994a);
            this.f6994a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f6994a == null || inputStream == null) {
            throw B();
        }
        return (this.f6995b - this.f6998e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f6994a != null) {
            this.f6999f.put(this.f6994a);
            this.f6994a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i2) {
        this.f6996c = Math.max(this.f6996c, i2);
        this.f6997d = this.f6998e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f6994a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw B();
        } else if (this.f6998e >= this.f6995b && a(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr != this.f6994a && (bArr = this.f6994a) == null) {
                throw B();
            }
            if (this.f6995b - this.f6998e <= 0) {
                return -1;
            }
            int i2 = this.f6998e;
            this.f6998e = i2 + 1;
            return bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f6994a == null) {
            throw new IOException("Stream is closed");
        } else if (-1 != this.f6997d) {
            this.f6998e = this.f6997d;
        } else {
            throw new a("Mark has been invalidated, pos: " + this.f6998e + " markLimit: " + this.f6996c);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j2) throws IOException {
        if (j2 < 1) {
            return 0L;
        }
        byte[] bArr = this.f6994a;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream == null) {
                throw B();
            } else if (this.f6995b - this.f6998e >= j2) {
                this.f6998e = (int) (this.f6998e + j2);
                return j2;
            } else {
                long j3 = this.f6995b - this.f6998e;
                this.f6998e = this.f6995b;
                if (this.f6997d == -1 || j2 > this.f6996c) {
                    return j3 + inputStream.skip(j2 - j3);
                } else if (a(inputStream, bArr) == -1) {
                    return j3;
                } else {
                    if (this.f6995b - this.f6998e >= j2 - j3) {
                        this.f6998e = (int) ((this.f6998e + j2) - j3);
                        return j2;
                    }
                    long j4 = (j3 + this.f6995b) - this.f6998e;
                    this.f6998e = this.f6995b;
                    return j4;
                }
            }
        } else {
            throw B();
        }
    }

    public synchronized void z() {
        this.f6996c = this.f6994a.length;
    }

    @w0
    u(@g0 InputStream inputStream, @g0 b bVar, int i2) {
        super(inputStream);
        this.f6997d = -1;
        this.f6999f = bVar;
        this.f6994a = (byte[]) bVar.b(i2, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@g0 byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        int i5;
        byte[] bArr2 = this.f6994a;
        if (bArr2 == null) {
            throw B();
        } else if (i3 == 0) {
            return 0;
        } else {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                if (this.f6998e < this.f6995b) {
                    int i6 = this.f6995b - this.f6998e >= i3 ? i3 : this.f6995b - this.f6998e;
                    System.arraycopy(bArr2, this.f6998e, bArr, i2, i6);
                    this.f6998e += i6;
                    if (i6 == i3 || inputStream.available() == 0) {
                        return i6;
                    }
                    i2 += i6;
                    i4 = i3 - i6;
                } else {
                    i4 = i3;
                }
                while (true) {
                    int i7 = -1;
                    if (this.f6997d == -1 && i4 >= bArr2.length) {
                        i5 = inputStream.read(bArr, i2, i4);
                        if (i5 == -1) {
                            if (i4 != i3) {
                                i7 = i3 - i4;
                            }
                            return i7;
                        }
                    } else if (a(inputStream, bArr2) == -1) {
                        if (i4 != i3) {
                            i7 = i3 - i4;
                        }
                        return i7;
                    } else {
                        if (bArr2 != this.f6994a && (bArr2 = this.f6994a) == null) {
                            throw B();
                        }
                        i5 = this.f6995b - this.f6998e >= i4 ? i4 : this.f6995b - this.f6998e;
                        System.arraycopy(bArr2, this.f6998e, bArr, i2, i5);
                        this.f6998e += i5;
                    }
                    i4 -= i5;
                    if (i4 == 0) {
                        return i3;
                    }
                    if (inputStream.available() == 0) {
                        return i3 - i4;
                    }
                    i2 += i5;
                }
            } else {
                throw B();
            }
        }
    }
}
