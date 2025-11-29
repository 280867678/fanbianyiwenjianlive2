package okio;

import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.text.Typography;

/* compiled from: Buffer.java */
/* renamed from: okio.c */
/* loaded from: classes2.dex */
public final class C6525c implements Cloneable, ByteChannel, BufferedSink, BufferedSource {

    /* renamed from: a */
    static final int f33922a = 65533;

    /* renamed from: d */
    private static final byte[] f33923d = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    @Nullable

    /* renamed from: b */
    C6538t f33924b;

    /* renamed from: c */
    long f33925c;

    @Override // okio.BufferedSink, okio.BufferedSource
    /* renamed from: c */
    public C6525c mo653c() {
        return this;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.Sink
    public void close() {
    }

    /* renamed from: e */
    public C6525c mo693I() {
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: f */
    public BufferedSink mo683f() {
        return this;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* renamed from: b */
    public final long m777b() {
        return this.f33925c;
    }

    @Override // okio.BufferedSink
    /* renamed from: d */
    public OutputStream mo685d() {
        return new OutputStream() { // from class: okio.c.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            @Override // java.io.OutputStream
            public void write(int i) {
                C6525c.this.mo677m((int) ((byte) i));
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                C6525c.this.mo686c(bArr, i, i2);
            }

            public String toString() {
                return C6525c.this + ".outputStream()";
            }
        };
    }

    @Override // okio.BufferedSource
    /* renamed from: g */
    public boolean mo648g() {
        return this.f33925c == 0;
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public void mo668a(long j) throws EOFException {
        if (this.f33925c < j) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public boolean mo658b(long j) {
        return this.f33925c >= j;
    }

    @Override // okio.BufferedSource
    /* renamed from: h */
    public InputStream mo647h() {
        return new InputStream() { // from class: okio.c.2
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                if (C6525c.this.f33925c > 0) {
                    return C6525c.this.mo644j() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return C6525c.this.mo659a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(C6525c.this.f33925c, 2147483647L);
            }

            public String toString() {
                return C6525c.this + ".inputStream()";
            }
        };
    }

    /* renamed from: a */
    public final C6525c m790a(OutputStream outputStream) throws IOException {
        return m788a(outputStream, 0L, this.f33925c);
    }

    /* renamed from: a */
    public final C6525c m788a(OutputStream outputStream, long j, long j2) throws IOException {
        int i;
        if (outputStream != null) {
            C6523aa.m811a(this.f33925c, j, j2);
            if (j2 == 0) {
                return this;
            }
            C6538t tVar = this.f33924b;
            while (j >= tVar.f33997e - tVar.f33996d) {
                j -= tVar.f33997e - tVar.f33996d;
                tVar = tVar.f34000h;
            }
            while (j2 > 0) {
                int min = (int) Math.min(tVar.f33997e - i, j2);
                outputStream.write(tVar.f33995c, (int) (tVar.f33996d + j), min);
                j2 -= min;
                tVar = tVar.f34000h;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: a */
    public final C6525c m780a(C6525c cVar, long j, long j2) {
        if (cVar != null) {
            C6523aa.m811a(this.f33925c, j, j2);
            if (j2 == 0) {
                return this;
            }
            cVar.f33925c += j2;
            C6538t tVar = this.f33924b;
            while (j >= tVar.f33997e - tVar.f33996d) {
                j -= tVar.f33997e - tVar.f33996d;
                tVar = tVar.f34000h;
            }
            while (j2 > 0) {
                C6538t a = tVar.m629a();
                a.f33996d = (int) (a.f33996d + j);
                a.f33997e = Math.min(a.f33996d + ((int) j2), a.f33997e);
                C6538t tVar2 = cVar.f33924b;
                if (tVar2 == null) {
                    a.f34001i = a;
                    a.f34000h = a;
                    cVar.f33924b = a;
                } else {
                    tVar2.f34001i.m627a(a);
                }
                j2 -= a.f33997e - a.f33996d;
                tVar = tVar.f34000h;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: b */
    public final C6525c m775b(OutputStream outputStream) throws IOException {
        return m789a(outputStream, this.f33925c);
    }

    /* renamed from: a */
    public final C6525c m789a(OutputStream outputStream, long j) throws IOException {
        if (outputStream != null) {
            C6523aa.m811a(this.f33925c, 0L, j);
            C6538t tVar = this.f33924b;
            while (j > 0) {
                int min = (int) Math.min(j, tVar.f33997e - tVar.f33996d);
                outputStream.write(tVar.f33995c, tVar.f33996d, min);
                tVar.f33996d += min;
                long j2 = min;
                this.f33925c -= j2;
                j -= j2;
                if (tVar.f33996d == tVar.f33997e) {
                    C6538t c = tVar.m624c();
                    this.f33924b = c;
                    SegmentPool.m621a(tVar);
                    tVar = c;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: a */
    public final C6525c m793a(InputStream inputStream) throws IOException {
        m791a(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    /* renamed from: a */
    public final C6525c m792a(InputStream inputStream, long j) throws IOException {
        if (j >= 0) {
            m791a(inputStream, j, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }

    /* renamed from: a */
    private void m791a(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream != null) {
            while (true) {
                if (j > 0 || z) {
                    C6538t g = m761g(1);
                    int read = inputStream.read(g.f33995c, g.f33997e, (int) Math.min(j, 8192 - g.f33997e));
                    if (read != -1) {
                        g.f33997e += read;
                        long j2 = read;
                        this.f33925c += j2;
                        j -= j2;
                    } else if (!z) {
                        throw new EOFException();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("in == null");
        }
    }

    /* renamed from: i */
    public final long m758i() {
        long j = this.f33925c;
        if (j == 0) {
            return 0L;
        }
        C6538t tVar = this.f33924b.f34001i;
        return (tVar.f33997e >= 8192 || !tVar.f33999g) ? j : j - (tVar.f33997e - tVar.f33996d);
    }

    @Override // okio.BufferedSource
    /* renamed from: j */
    public byte mo644j() {
        if (this.f33925c != 0) {
            C6538t tVar = this.f33924b;
            int i = tVar.f33996d;
            int i2 = tVar.f33997e;
            int i3 = i + 1;
            byte b = tVar.f33995c[i];
            this.f33925c--;
            if (i3 == i2) {
                this.f33924b = tVar.m624c();
                SegmentPool.m621a(tVar);
            } else {
                tVar.f33996d = i3;
            }
            return b;
        }
        throw new IllegalStateException("size == 0");
    }

    /* renamed from: c */
    public final byte m771c(long j) {
        C6523aa.m811a(this.f33925c, j, 1L);
        long j2 = this.f33925c;
        if (j2 - j > j) {
            C6538t tVar = this.f33924b;
            while (true) {
                long j3 = tVar.f33997e - tVar.f33996d;
                if (j < j3) {
                    return tVar.f33995c[tVar.f33996d + ((int) j)];
                }
                j -= j3;
                tVar = tVar.f34000h;
            }
        } else {
            long j4 = j - j2;
            C6538t tVar2 = this.f33924b;
            do {
                tVar2 = tVar2.f34001i;
                j4 += tVar2.f33997e - tVar2.f33996d;
            } while (j4 < 0);
            return tVar2.f33995c[tVar2.f33996d + ((int) j4)];
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: k */
    public short mo643k() {
        if (this.f33925c >= 2) {
            C6538t tVar = this.f33924b;
            int i = tVar.f33996d;
            int i2 = tVar.f33997e;
            if (i2 - i < 2) {
                return (short) (((mo644j() & 255) << 8) | (mo644j() & 255));
            }
            byte[] bArr = tVar.f33995c;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            this.f33925c -= 2;
            if (i4 == i2) {
                this.f33924b = tVar.m624c();
                SegmentPool.m621a(tVar);
            } else {
                tVar.f33996d = i4;
            }
            return (short) i5;
        }
        throw new IllegalStateException("size < 2: " + this.f33925c);
    }

    @Override // okio.BufferedSource
    /* renamed from: l */
    public int mo642l() {
        if (this.f33925c >= 4) {
            C6538t tVar = this.f33924b;
            int i = tVar.f33996d;
            int i2 = tVar.f33997e;
            if (i2 - i < 4) {
                return ((mo644j() & 255) << 24) | ((mo644j() & 255) << 16) | ((mo644j() & 255) << 8) | (mo644j() & 255);
            }
            byte[] bArr = tVar.f33995c;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            this.f33925c -= 4;
            if (i8 == i2) {
                this.f33924b = tVar.m624c();
                SegmentPool.m621a(tVar);
            } else {
                tVar.f33996d = i8;
            }
            return i9;
        }
        throw new IllegalStateException("size < 4: " + this.f33925c);
    }

    @Override // okio.BufferedSource
    /* renamed from: m */
    public long mo641m() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.f33925c >= 8) {
            C6538t tVar = this.f33924b;
            int i8 = tVar.f33996d;
            int i9 = tVar.f33997e;
            if (i9 - i8 < 8) {
                return ((mo642l() & 4294967295L) << 32) | (4294967295L & mo642l());
            }
            byte[] bArr = tVar.f33995c;
            int i10 = i8 + 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1;
            long j = (bArr[i7] & 255) | ((bArr[i8] & 255) << 56) | ((bArr[i] & 255) << 48) | ((bArr[i2] & 255) << 40) | ((bArr[i3] & 255) << 32) | ((bArr[i4] & 255) << 24) | ((bArr[i5] & 255) << 16) | ((bArr[i6] & 255) << 8);
            this.f33925c -= 8;
            if (i10 == i9) {
                this.f33924b = tVar.m624c();
                SegmentPool.m621a(tVar);
            } else {
                tVar.f33996d = i10;
            }
            return j;
        }
        throw new IllegalStateException("size < 8: " + this.f33925c);
    }

    @Override // okio.BufferedSource
    /* renamed from: n */
    public short mo640n() {
        return C6523aa.m809a(mo643k());
    }

    @Override // okio.BufferedSource
    /* renamed from: o */
    public int mo639o() {
        return C6523aa.m813a(mo642l());
    }

    @Override // okio.BufferedSource
    /* renamed from: p */
    public long mo638p() {
        return C6523aa.m812a(mo641m());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac A[EDGE_INSN: B:43:0x00ac->B:37:0x00ac ?: BREAK  , SYNTHETIC] */
    @Override // okio.BufferedSource
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo637q() {
        /*
            r17 = this;
            r0 = r17
            long r1 = r0.f33925c
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00b7
            r5 = -7
            r7 = 0
            r8 = r5
            r5 = 0
            r6 = 0
        L_0x0010:
            okio.t r10 = r0.f33924b
            byte[] r11 = r10.f33995c
            int r12 = r10.f33996d
            int r13 = r10.f33997e
        L_0x0018:
            if (r12 >= r13) goto L_0x0098
            r15 = r11[r12]
            r14 = 48
            if (r15 < r14) goto L_0x006a
            r1 = 57
            if (r15 > r1) goto L_0x006a
            int r14 = r14 - r15
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 < 0) goto L_0x003d
            if (r16 != 0) goto L_0x0036
            long r1 = (long) r14
            int r16 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r16 >= 0) goto L_0x0036
            goto L_0x003d
        L_0x0036:
            r1 = 10
            long r3 = r3 * r1
            long r1 = (long) r14
            long r3 = r3 + r1
            goto L_0x0074
        L_0x003d:
            okio.c r1 = new okio.c
            r1.<init>()
            okio.c r1 = r1.mo674o(r3)
            okio.c r1 = r1.mo677m(r15)
            if (r5 != 0) goto L_0x004f
            r1.mo644j()
        L_0x004f:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Number too large: "
            r3.append(r4)
            java.lang.String r1 = r1.mo634t()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L_0x006a:
            r1 = 45
            if (r15 != r1) goto L_0x0079
            if (r7 != 0) goto L_0x0079
            r1 = 1
            long r8 = r8 - r1
            r5 = 1
        L_0x0074:
            int r12 = r12 + 1
            int r7 = r7 + 1
            goto L_0x0018
        L_0x0079:
            if (r7 == 0) goto L_0x007d
            r6 = 1
            goto L_0x0098
        L_0x007d:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Expected leading [0-9] or '-' character but was 0x"
            r2.append(r3)
            java.lang.String r3 = java.lang.Integer.toHexString(r15)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0098:
            if (r12 != r13) goto L_0x00a4
            okio.t r1 = r10.m624c()
            r0.f33924b = r1
            okio.SegmentPool.m621a(r10)
            goto L_0x00a6
        L_0x00a4:
            r10.f33996d = r12
        L_0x00a6:
            if (r6 != 0) goto L_0x00ac
            okio.t r1 = r0.f33924b
            if (r1 != 0) goto L_0x0010
        L_0x00ac:
            long r1 = r0.f33925c
            long r6 = (long) r7
            long r1 = r1 - r6
            r0.f33925c = r1
            if (r5 == 0) goto L_0x00b5
            goto L_0x00b6
        L_0x00b5:
            long r3 = -r3
        L_0x00b6:
            return r3
        L_0x00b7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "size == 0"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C6525c.mo637q():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6 A[EDGE_INSN: B:42:0x00a6->B:37:0x00a6 ?: BREAK  , SYNTHETIC] */
    @Override // okio.BufferedSource
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo636r() {
        /*
            r15 = this;
            long r0 = r15.f33925c
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00ad
            r0 = 0
            r4 = r2
            r1 = 0
        L_0x000b:
            okio.t r6 = r15.f33924b
            byte[] r7 = r6.f33995c
            int r8 = r6.f33996d
            int r9 = r6.f33997e
        L_0x0013:
            if (r8 >= r9) goto L_0x0092
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L_0x0022
            r11 = 57
            if (r10 > r11) goto L_0x0022
            int r11 = r10 + (-48)
            goto L_0x003b
        L_0x0022:
            r11 = 97
            if (r10 < r11) goto L_0x002f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L_0x002f
            int r11 = r10 + (-97)
            int r11 = r11 + 10
            goto L_0x003b
        L_0x002f:
            r11 = 65
            if (r10 < r11) goto L_0x0073
            r11 = 70
            if (r10 > r11) goto L_0x0073
            int r11 = r10 + (-65)
            int r11 = r11 + 10
        L_0x003b:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L_0x004b
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto L_0x0013
        L_0x004b:
            okio.c r0 = new okio.c
            r0.<init>()
            okio.c r0 = r0.mo675n(r4)
            okio.c r0 = r0.mo677m(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.mo634t()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0073:
            if (r1 == 0) goto L_0x0077
            r0 = 1
            goto L_0x0092
        L_0x0077:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0092:
            if (r8 != r9) goto L_0x009e
            okio.t r7 = r6.m624c()
            r15.f33924b = r7
            okio.SegmentPool.m621a(r6)
            goto L_0x00a0
        L_0x009e:
            r6.f33996d = r8
        L_0x00a0:
            if (r0 != 0) goto L_0x00a6
            okio.t r6 = r15.f33924b
            if (r6 != 0) goto L_0x000b
        L_0x00a6:
            long r2 = r15.f33925c
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.f33925c = r2
            return r4
        L_0x00ad:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C6525c.mo636r():long");
    }

    @Override // okio.BufferedSource
    /* renamed from: s */
    public ByteString mo635s() {
        return new ByteString(mo630x());
    }

    @Override // okio.BufferedSource
    /* renamed from: d */
    public ByteString mo651d(long j) throws EOFException {
        return new ByteString(mo646h(j));
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public int mo662a(C6533p pVar) {
        int a = m779a(pVar, false);
        if (a == -1) {
            return -1;
        }
        try {
            mo645i(pVar.f33973a[a].size());
            return a;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
        if (r19 == false) goto L_0x005b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
        return r10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m779a(okio.C6533p r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C6525c.m779a(okio.p, boolean):int");
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public void mo655b(C6525c cVar, long j) throws EOFException {
        long j2 = this.f33925c;
        if (j2 >= j) {
            cVar.mo615a_(this, j);
        } else {
            cVar.mo615a_(this, j2);
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo661a(Sink wVar) throws IOException {
        long j = this.f33925c;
        if (j > 0) {
            wVar.mo615a_(this, j);
        }
        return j;
    }

    @Override // okio.BufferedSource
    /* renamed from: t */
    public String mo634t() {
        try {
            return mo667a(this.f33925c, C6523aa.f33919a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: e */
    public String mo650e(long j) throws EOFException {
        return mo667a(j, C6523aa.f33919a);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public String mo664a(Charset charset) {
        try {
            return mo667a(this.f33925c, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public String mo667a(long j, Charset charset) throws EOFException {
        C6523aa.m811a(this.f33925c, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        } else if (j == 0) {
            return "";
        } else {
            C6538t tVar = this.f33924b;
            if (tVar.f33996d + j > tVar.f33997e) {
                return new String(mo646h(j), charset);
            }
            String str = new String(tVar.f33995c, tVar.f33996d, (int) j, charset);
            tVar.f33996d = (int) (tVar.f33996d + j);
            this.f33925c -= j;
            if (tVar.f33996d == tVar.f33997e) {
                this.f33924b = tVar.m624c();
                SegmentPool.m621a(tVar);
            }
            return str;
        }
    }

    @Override // okio.BufferedSource
    @Nullable
    /* renamed from: u */
    public String mo633u() throws EOFException {
        long a = mo671a((byte) 10);
        if (a != -1) {
            return m760g(a);
        }
        long j = this.f33925c;
        if (j != 0) {
            return mo650e(j);
        }
        return null;
    }

    @Override // okio.BufferedSource
    /* renamed from: v */
    public String mo632v() throws EOFException {
        return mo649f(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: f */
    public String mo649f(long j) throws EOFException {
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            long a = mo669a((byte) 10, 0L, j2);
            if (a != -1) {
                return m760g(a);
            }
            if (j2 < m777b() && m771c(j2 - 1) == 13 && m771c(j2) == 10) {
                return m760g(j2);
            }
            C6525c cVar = new C6525c();
            m780a(cVar, 0L, Math.min(32L, m777b()));
            throw new EOFException("\\n not found: limit=" + Math.min(m777b(), j) + " content=" + cVar.mo635s().hex() + Typography.ellipsis);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public String m760g(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (m771c(j2) == 13) {
                String e = mo650e(j2);
                mo645i(2L);
                return e;
            }
        }
        String e2 = mo650e(j);
        mo645i(1L);
        return e2;
    }

    @Override // okio.BufferedSource
    /* renamed from: w */
    public int mo631w() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.f33925c != 0) {
            byte c = m771c(0L);
            if ((c & ByteCompanionObject.MIN_VALUE) == 0) {
                i3 = c & ByteCompanionObject.MAX_VALUE;
                i2 = 1;
                i = 0;
            } else if ((c & 224) == 192) {
                i3 = c & 31;
                i2 = 2;
                i = 128;
            } else if ((c & 240) == 224) {
                i3 = c & 15;
                i2 = 3;
                i = 2048;
            } else if ((c & 248) == 240) {
                i3 = c & 7;
                i2 = 4;
                i = 65536;
            } else {
                mo645i(1L);
                return f33922a;
            }
            long j = i2;
            if (this.f33925c >= j) {
                for (int i4 = 1; i4 < i2; i4++) {
                    long j2 = i4;
                    byte c2 = m771c(j2);
                    if ((c2 & 192) == 128) {
                        i3 = (i3 << 6) | (c2 & 63);
                    } else {
                        mo645i(j2);
                        return f33922a;
                    }
                }
                mo645i(j);
                return i3 > 1114111 ? f33922a : ((i3 < 55296 || i3 > 57343) && i3 >= i) ? i3 : f33922a;
            }
            throw new EOFException("size < " + i2 + ": " + this.f33925c + " (to read code point prefixed 0x" + Integer.toHexString(c) + ")");
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    /* renamed from: x */
    public byte[] mo630x() {
        try {
            return mo646h(this.f33925c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: h */
    public byte[] mo646h(long j) throws EOFException {
        C6523aa.m811a(this.f33925c, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            mo654b(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public int mo660a(byte[] bArr) {
        return mo659a(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public void mo654b(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int a = mo659a(bArr, i, bArr.length - i);
            if (a != -1) {
                i += a;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public int mo659a(byte[] bArr, int i, int i2) {
        C6523aa.m811a(bArr.length, i, i2);
        C6538t tVar = this.f33924b;
        if (tVar == null) {
            return -1;
        }
        int min = Math.min(i2, tVar.f33997e - tVar.f33996d);
        System.arraycopy(tVar.f33995c, tVar.f33996d, bArr, i, min);
        tVar.f33996d += min;
        this.f33925c -= min;
        if (tVar.f33996d == tVar.f33997e) {
            this.f33924b = tVar.m624c();
            SegmentPool.m621a(tVar);
        }
        return min;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C6538t tVar = this.f33924b;
        if (tVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), tVar.f33997e - tVar.f33996d);
        byteBuffer.put(tVar.f33995c, tVar.f33996d, min);
        tVar.f33996d += min;
        this.f33925c -= min;
        if (tVar.f33996d == tVar.f33997e) {
            this.f33924b = tVar.m624c();
            SegmentPool.m621a(tVar);
        }
        return min;
    }

    /* renamed from: y */
    public final void m753y() {
        try {
            mo645i(this.f33925c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: i */
    public void mo645i(long j) throws EOFException {
        C6538t tVar;
        while (j > 0) {
            if (this.f33924b != null) {
                int min = (int) Math.min(j, tVar.f33997e - this.f33924b.f33996d);
                long j2 = min;
                this.f33925c -= j2;
                j -= j2;
                this.f33924b.f33996d += min;
                if (this.f33924b.f33996d == this.f33924b.f33997e) {
                    C6538t tVar2 = this.f33924b;
                    this.f33924b = tVar2.m624c();
                    SegmentPool.m621a(tVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    /* renamed from: a */
    public C6525c mo682g(ByteString byteString) {
        if (byteString != null) {
            byteString.mo618a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    /* renamed from: a */
    public C6525c mo690b(String str) {
        return mo689b(str, 0, str.length());
    }

    /* renamed from: a */
    public C6525c mo689b(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        } else if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        } else if (i2 <= str.length()) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt < 128) {
                    C6538t g = m761g(1);
                    byte[] bArr = g.f33995c;
                    int i3 = g.f33997e - i;
                    int min = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) charAt;
                    while (i4 < min) {
                        char charAt2 = str.charAt(i4);
                        if (charAt2 >= 128) {
                            break;
                        }
                        i4++;
                        bArr[i4 + i3] = (byte) charAt2;
                    }
                    int i5 = (i3 + i4) - g.f33997e;
                    g.f33997e += i5;
                    this.f33925c += i5;
                    i = i4;
                } else if (charAt < 2048) {
                    mo677m((charAt >> 6) | PsExtractor.f15100f);
                    mo677m((charAt & '?') | 128);
                    i++;
                } else if (charAt < 55296 || charAt > 57343) {
                    mo677m((charAt >> '\f') | 224);
                    mo677m(((charAt >> 6) & 63) | 128);
                    mo677m((charAt & '?') | 128);
                    i++;
                } else {
                    int i6 = i + 1;
                    char charAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                    if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                        mo677m(63);
                        i = i6;
                    } else {
                        int i7 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                        mo677m((i7 >> 18) | PsExtractor.f15103i);
                        mo677m(((i7 >> 12) & 63) | 128);
                        mo677m(((i7 >> 6) & 63) | 128);
                        mo677m((i7 & 63) | 128);
                        i += 2;
                    }
                }
            }
            return this;
        } else {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
    }

    /* renamed from: a */
    public C6525c mo676n(int i) {
        if (i < 128) {
            mo677m(i);
        } else if (i < 2048) {
            mo677m((i >> 6) | PsExtractor.f15100f);
            mo677m((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                mo677m((i >> 12) | 224);
                mo677m(((i >> 6) & 63) | 128);
                mo677m((i & 63) | 128);
            } else {
                mo677m(63);
            }
        } else if (i <= 1114111) {
            mo677m((i >> 18) | PsExtractor.f15103i);
            mo677m(((i >> 12) & 63) | 128);
            mo677m(((i >> 6) & 63) | 128);
            mo677m((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    /* renamed from: a */
    public C6525c mo687b(String str, Charset charset) {
        return mo688b(str, 0, str.length(), charset);
    }

    /* renamed from: a */
    public C6525c mo688b(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        } else if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        } else if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        } else if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (charset.equals(C6523aa.f33919a)) {
            return mo689b(str, i, i2);
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return mo686c(bytes, 0, bytes.length);
        }
    }

    /* renamed from: c */
    public C6525c mo684d(byte[] bArr) {
        if (bArr != null) {
            return mo686c(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: b */
    public C6525c mo686c(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            C6523aa.m811a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                C6538t g = m761g(1);
                int min = Math.min(i3 - i, 8192 - g.f33997e);
                System.arraycopy(bArr, i, g.f33995c, g.f33997e, min);
                i += min;
                g.f33997e += min;
            }
            this.f33925c += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                C6538t g = m761g(1);
                int min = Math.min(i, 8192 - g.f33997e);
                byteBuffer.get(g.f33995c, g.f33997e, min);
                i -= min;
                g.f33997e += min;
            }
            this.f33925c += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public long mo692a(AbstractC6539x xVar) throws IOException {
        if (xVar != null) {
            long j = 0;
            while (true) {
                long a = xVar.mo613a(this, 8192L);
                if (a == -1) {
                    return j;
                }
                j += a;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public BufferedSink mo691a(AbstractC6539x xVar, long j) throws IOException {
        while (j > 0) {
            long a = xVar.mo613a(this, j);
            if (a != -1) {
                j -= a;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    /* renamed from: b */
    public C6525c mo677m(int i) {
        C6538t g = m761g(1);
        byte[] bArr = g.f33995c;
        int i2 = g.f33997e;
        g.f33997e = i2 + 1;
        bArr[i2] = (byte) i;
        this.f33925c++;
        return this;
    }

    /* renamed from: c */
    public C6525c mo678l(int i) {
        C6538t g = m761g(2);
        byte[] bArr = g.f33995c;
        int i2 = g.f33997e;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        g.f33997e = i3 + 1;
        this.f33925c += 2;
        return this;
    }

    /* renamed from: d */
    public C6525c mo679k(int i) {
        return mo678l((int) C6523aa.m809a((short) i));
    }

    /* renamed from: e */
    public C6525c mo680j(int i) {
        C6538t g = m761g(4);
        byte[] bArr = g.f33995c;
        int i2 = g.f33997e;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        g.f33997e = i5 + 1;
        this.f33925c += 4;
        return this;
    }

    /* renamed from: f */
    public C6525c mo681i(int i) {
        return mo680j(C6523aa.m813a(i));
    }

    /* renamed from: j */
    public C6525c mo672q(long j) {
        C6538t g = m761g(8);
        byte[] bArr = g.f33995c;
        int i = g.f33997e;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        g.f33997e = i8 + 1;
        this.f33925c += 8;
        return this;
    }

    /* renamed from: k */
    public C6525c mo673p(long j) {
        return mo672q(C6523aa.m812a(j));
    }

    /* renamed from: l */
    public C6525c mo674o(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return mo677m(48);
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                return mo690b("-9223372036854775808");
            }
            z = true;
        }
        if (j >= 100000000) {
            i2 = j < 1000000000000L ? j < 10000000000L ? j < C2061C.f13148h ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= WorkRequest.f8541e) {
            i2 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i2 = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i2 = 2;
        }
        if (z) {
            i2++;
        }
        C6538t g = m761g(i2);
        byte[] bArr = g.f33995c;
        int i3 = g.f33997e + i2;
        while (j != 0) {
            i3--;
            bArr[i3] = f33923d[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        g.f33997e += i2;
        this.f33925c += i2;
        return this;
    }

    /* renamed from: m */
    public C6525c mo675n(long j) {
        if (j == 0) {
            return mo677m(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C6538t g = m761g(numberOfTrailingZeros);
        byte[] bArr = g.f33995c;
        int i = g.f33997e;
        for (int i2 = (g.f33997e + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f33923d[(int) (15 & j)];
            j >>>= 4;
        }
        g.f33997e += numberOfTrailingZeros;
        this.f33925c += numberOfTrailingZeros;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C6538t m761g(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C6538t tVar = this.f33924b;
        if (tVar == null) {
            this.f33924b = SegmentPool.m622a();
            C6538t tVar2 = this.f33924b;
            tVar2.f34001i = tVar2;
            tVar2.f34000h = tVar2;
            return tVar2;
        }
        C6538t tVar3 = tVar.f34001i;
        return (tVar3.f33997e + i > 8192 || !tVar3.f33999g) ? tVar3.m627a(SegmentPool.m622a()) : tVar3;
    }

    @Override // okio.Sink
    /* renamed from: a_ */
    public void mo615a_(C6525c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (cVar != this) {
            C6523aa.m811a(cVar.f33925c, 0L, j);
            while (j > 0) {
                if (j < cVar.f33924b.f33997e - cVar.f33924b.f33996d) {
                    C6538t tVar = this.f33924b;
                    C6538t tVar2 = tVar != null ? tVar.f34001i : null;
                    if (tVar2 != null && tVar2.f33999g) {
                        if ((tVar2.f33997e + j) - (tVar2.f33998f ? 0 : tVar2.f33996d) <= 8192) {
                            cVar.f33924b.m626a(tVar2, (int) j);
                            cVar.f33925c -= j;
                            this.f33925c += j;
                            return;
                        }
                    }
                    cVar.f33924b = cVar.f33924b.m628a((int) j);
                }
                C6538t tVar3 = cVar.f33924b;
                long j2 = tVar3.f33997e - tVar3.f33996d;
                cVar.f33924b = tVar3.m624c();
                C6538t tVar4 = this.f33924b;
                if (tVar4 == null) {
                    this.f33924b = tVar3;
                    C6538t tVar5 = this.f33924b;
                    tVar5.f34001i = tVar5;
                    tVar5.f34000h = tVar5;
                } else {
                    tVar4.f34001i.m627a(tVar3).m623d();
                }
                cVar.f33925c -= j2;
                this.f33925c += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    @Override // okio.AbstractC6539x
    /* renamed from: a */
    public long mo613a(C6525c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.f33925c;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.mo615a_(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo671a(byte b) {
        return mo669a(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo670a(byte b, long j) {
        return mo669a(b, j, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo669a(byte b, long j, long j2) {
        C6538t tVar;
        long j3;
        long j4 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f33925c), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j5 = this.f33925c;
        if (j2 <= j5) {
            j5 = j2;
        }
        if (j == j5 || (tVar = this.f33924b) == null) {
            return -1L;
        }
        j4 = this.f33925c;
        if (j4 - j < j) {
            while (j4 > j) {
                tVar = tVar.f34001i;
                j4 -= tVar.f33997e - tVar.f33996d;
            }
            j3 = j;
        } else {
            while (true) {
                j4 = (tVar.f33997e - tVar.f33996d) + j4;
                if (j4 >= j) {
                    break;
                }
                tVar = tVar.f34000h;
            }
            j3 = j;
        }
        while (j4 < j5) {
            byte[] bArr = tVar.f33995c;
            int min = (int) Math.min(tVar.f33997e, (tVar.f33996d + j5) - j4);
            for (int i = (int) ((tVar.f33996d + j3) - j4); i < min; i++) {
                if (bArr[i] == b) {
                    return (i - tVar.f33996d) + j4;
                }
            }
            j3 = (tVar.f33997e - tVar.f33996d) + j4;
            tVar = tVar.f34000h;
            j4 = j3;
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public long mo657b(ByteString byteString) throws IOException {
        return mo663a(byteString, 0L);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo663a(ByteString byteString, long j) throws IOException {
        if (byteString.size() != 0) {
            long j2 = 0;
            if (j >= 0) {
                C6538t tVar = this.f33924b;
                long j3 = -1;
                if (tVar == null) {
                    return -1L;
                }
                j2 = this.f33925c;
                if (j2 - j >= j) {
                    while (true) {
                        j2 = (tVar.f33997e - tVar.f33996d) + j2;
                        if (j2 >= j) {
                            break;
                        }
                        tVar = tVar.f34000h;
                    }
                } else {
                    while (j2 > j) {
                        tVar = tVar.f34001i;
                        j2 -= tVar.f33997e - tVar.f33996d;
                    }
                }
                byte b = byteString.getByte(0);
                int size = byteString.size();
                long j4 = 1 + (this.f33925c - size);
                long j5 = j;
                while (j2 < j4) {
                    byte[] bArr = tVar.f33995c;
                    int min = (int) Math.min(tVar.f33997e, (tVar.f33996d + j4) - j2);
                    for (int i = (int) ((tVar.f33996d + j5) - j2); i < min; i++) {
                        if (bArr[i] == b) {
                            bArr = bArr;
                            tVar = tVar;
                            if (m778a(tVar, i + 1, byteString, 1, size)) {
                                return (i - tVar.f33996d) + j2;
                            }
                        } else {
                            bArr = bArr;
                            tVar = tVar;
                        }
                    }
                    j5 = (tVar.f33997e - tVar.f33996d) + j2;
                    tVar = tVar.f34000h;
                    j2 = j5;
                    j3 = -1;
                }
                return j3;
            }
            throw new IllegalArgumentException("fromIndex < 0");
        }
        throw new IllegalArgumentException("bytes is empty");
    }

    @Override // okio.BufferedSource
    /* renamed from: c */
    public long mo652c(ByteString byteString) {
        return mo656b(byteString, 0L);
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public long mo656b(ByteString byteString, long j) {
        long j2 = 0;
        if (j >= 0) {
            C6538t tVar = this.f33924b;
            if (tVar == null) {
                return -1L;
            }
            j2 = this.f33925c;
            if (j2 - j >= j) {
                while (true) {
                    j2 = (tVar.f33997e - tVar.f33996d) + j2;
                    if (j2 >= j) {
                        break;
                    }
                    tVar = tVar.f34000h;
                }
            } else {
                while (j2 > j) {
                    tVar = tVar.f34001i;
                    j2 -= tVar.f33997e - tVar.f33996d;
                }
            }
            if (byteString.size() == 2) {
                byte b = byteString.getByte(0);
                byte b2 = byteString.getByte(1);
                while (j2 < this.f33925c) {
                    byte[] bArr = tVar.f33995c;
                    int i = tVar.f33997e;
                    for (int i2 = (int) ((tVar.f33996d + j) - j2); i2 < i; i2++) {
                        byte b3 = bArr[i2];
                        if (b3 == b || b3 == b2) {
                            return (i2 - tVar.f33996d) + j2;
                        }
                    }
                    j = (tVar.f33997e - tVar.f33996d) + j2;
                    tVar = tVar.f34000h;
                    j2 = j;
                }
            } else {
                byte[] a = byteString.mo620a();
                while (j2 < this.f33925c) {
                    byte[] bArr2 = tVar.f33995c;
                    int i3 = tVar.f33997e;
                    for (int i4 = (int) ((tVar.f33996d + j) - j2); i4 < i3; i4++) {
                        byte b4 = bArr2[i4];
                        for (byte b5 : a) {
                            if (b4 == b5) {
                                return (i4 - tVar.f33996d) + j2;
                            }
                        }
                    }
                    j = (tVar.f33997e - tVar.f33996d) + j2;
                    tVar = tVar.f34000h;
                    j2 = j;
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public boolean mo666a(long j, ByteString byteString) {
        return mo665a(j, byteString, 0, byteString.size());
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public boolean mo665a(long j, ByteString byteString, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.f33925c - j < i2 || byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (m771c(i3 + j) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private boolean m778a(C6538t tVar, int i, ByteString byteString, int i2, int i3) {
        int i4 = tVar.f33997e;
        byte[] bArr = tVar.f33995c;
        while (i2 < i3) {
            if (i == i4) {
                tVar = tVar.f34000h;
                byte[] bArr2 = tVar.f33995c;
                bArr = bArr2;
                i = tVar.f33996d;
                i4 = tVar.f33997e;
            }
            if (bArr[i] != byteString.getByte(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // okio.Sink
    /* renamed from: a */
    public C6540y mo616a() {
        return C6540y.f34007c;
    }

    /* renamed from: z */
    List<Integer> m752z() {
        if (this.f33924b == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.f33924b.f33997e - this.f33924b.f33996d));
        C6538t tVar = this.f33924b;
        while (true) {
            tVar = tVar.f34000h;
            if (tVar == this.f33924b) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(tVar.f33997e - tVar.f33996d));
        }
    }

    /* renamed from: A */
    public final ByteString m802A() {
        return m770c("MD5");
    }

    /* renamed from: B */
    public final ByteString m801B() {
        return m770c("SHA-1");
    }

    /* renamed from: C */
    public final ByteString m800C() {
        return m770c("SHA-256");
    }

    /* renamed from: D */
    public final ByteString m799D() {
        return m770c("SHA-512");
    }

    /* renamed from: c */
    private ByteString m770c(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            if (this.f33924b != null) {
                instance.update(this.f33924b.f33995c, this.f33924b.f33996d, this.f33924b.f33997e - this.f33924b.f33996d);
                C6538t tVar = this.f33924b;
                while (true) {
                    tVar = tVar.f34000h;
                    if (tVar == this.f33924b) {
                        break;
                    }
                    instance.update(tVar.f33995c, tVar.f33996d, tVar.f33997e - tVar.f33996d);
                }
            }
            return ByteString.m824of(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: d */
    public final ByteString m767d(ByteString byteString) {
        return m783a("HmacSHA1", byteString);
    }

    /* renamed from: e */
    public final ByteString m764e(ByteString byteString) {
        return m783a("HmacSHA256", byteString);
    }

    /* renamed from: f */
    public final ByteString m762f(ByteString byteString) {
        return m783a("HmacSHA512", byteString);
    }

    /* renamed from: a */
    private ByteString m783a(String str, ByteString byteString) {
        try {
            Mac instance = Mac.getInstance(str);
            instance.init(new SecretKeySpec(byteString.toByteArray(), str));
            if (this.f33924b != null) {
                instance.update(this.f33924b.f33995c, this.f33924b.f33996d, this.f33924b.f33997e - this.f33924b.f33996d);
                C6538t tVar = this.f33924b;
                while (true) {
                    tVar = tVar.f34000h;
                    if (tVar == this.f33924b) {
                        break;
                    }
                    instance.update(tVar.f33995c, tVar.f33996d, tVar.f33997e - tVar.f33996d);
                }
            }
            return ByteString.m824of(instance.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6525c)) {
            return false;
        }
        C6525c cVar = (C6525c) obj;
        long j = this.f33925c;
        if (j != cVar.f33925c) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C6538t tVar = this.f33924b;
        C6538t tVar2 = cVar.f33924b;
        int i = tVar.f33996d;
        int i2 = tVar2.f33996d;
        while (j2 < this.f33925c) {
            long min = Math.min(tVar.f33997e - i, tVar2.f33997e - i2);
            int i3 = i2;
            int i4 = i;
            for (int i5 = 0; i5 < min; i5++) {
                i4++;
                i3++;
                if (tVar.f33995c[i4] != tVar2.f33995c[i3]) {
                    return false;
                }
            }
            if (i4 == tVar.f33997e) {
                tVar = tVar.f34000h;
                i = tVar.f33996d;
            } else {
                i = i4;
            }
            if (i3 == tVar2.f33997e) {
                tVar2 = tVar2.f34000h;
                i2 = tVar2.f33996d;
            } else {
                i2 = i3;
            }
            j2 += min;
        }
        return true;
    }

    public int hashCode() {
        C6538t tVar = this.f33924b;
        if (tVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = tVar.f33997e;
            for (int i3 = tVar.f33996d; i3 < i2; i3++) {
                i = (i * 31) + tVar.f33995c[i3];
            }
            tVar = tVar.f34000h;
        } while (tVar != this.f33924b);
        return i;
    }

    public String toString() {
        return m797F().toString();
    }

    /* renamed from: E */
    public C6525c clone() {
        C6525c cVar = new C6525c();
        if (this.f33925c == 0) {
            return cVar;
        }
        cVar.f33924b = this.f33924b.m629a();
        C6538t tVar = cVar.f33924b;
        tVar.f34001i = tVar;
        tVar.f34000h = tVar;
        C6538t tVar2 = this.f33924b;
        while (true) {
            tVar2 = tVar2.f34000h;
            if (tVar2 != this.f33924b) {
                cVar.f33924b.f34001i.m627a(tVar2.m629a());
            } else {
                cVar.f33925c = this.f33925c;
                return cVar;
            }
        }
    }

    /* renamed from: F */
    public final ByteString m797F() {
        long j = this.f33925c;
        if (j <= 2147483647L) {
            return m759h((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f33925c);
    }

    /* renamed from: h */
    public final ByteString m759h(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        return new SegmentedByteString(this, i);
    }

    /* renamed from: G */
    public final C6528a m796G() {
        return m781a(new C6528a());
    }

    /* renamed from: a */
    public final C6528a m781a(C6528a aVar) {
        if (aVar.f33928a == null) {
            aVar.f33928a = this;
            aVar.f33929b = false;
            return aVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    /* renamed from: H */
    public final C6528a m795H() {
        return m774b(new C6528a());
    }

    /* renamed from: b */
    public final C6528a m774b(C6528a aVar) {
        if (aVar.f33928a == null) {
            aVar.f33928a = this;
            aVar.f33929b = true;
            return aVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    /* compiled from: Buffer.java */
    /* renamed from: okio.c$a */
    /* loaded from: classes2.dex */
    public static final class C6528a implements Closeable {

        /* renamed from: a */
        public C6525c f33928a;

        /* renamed from: b */
        public boolean f33929b;

        /* renamed from: d */
        public byte[] f33931d;

        /* renamed from: g */
        private C6538t f33934g;

        /* renamed from: c */
        public long f33930c = -1;

        /* renamed from: e */
        public int f33932e = -1;

        /* renamed from: f */
        public int f33933f = -1;

        /* renamed from: a */
        public final int m751a() {
            if (this.f33930c != this.f33928a.f33925c) {
                long j = this.f33930c;
                return j == -1 ? m749a(0L) : m749a(j + (this.f33933f - this.f33932e));
            }
            throw new IllegalStateException();
        }

        /* renamed from: a */
        public final int m749a(long j) {
            int i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if (i < 0 || j > this.f33928a.f33925c) {
                throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.f33928a.f33925c)));
            } else if (i == 0 || j == this.f33928a.f33925c) {
                this.f33934g = null;
                this.f33930c = j;
                this.f33931d = null;
                this.f33932e = -1;
                this.f33933f = -1;
                return -1;
            } else {
                long j2 = 0;
                long j3 = this.f33928a.f33925c;
                C6538t tVar = this.f33928a.f33924b;
                tVar = this.f33928a.f33924b;
                C6538t tVar2 = this.f33934g;
                if (tVar2 != null) {
                    long j4 = this.f33930c - (this.f33932e - tVar2.f33996d);
                    if (j4 > j) {
                        tVar = this.f33934g;
                        j3 = j4;
                    } else {
                        tVar = this.f33934g;
                        j2 = j4;
                    }
                }
                if (j3 - j > j - j2) {
                    while (j >= (tVar.f33997e - tVar.f33996d) + j2) {
                        j2 += tVar.f33997e - tVar.f33996d;
                        tVar = tVar.f34000h;
                    }
                } else {
                    j2 = j3;
                    while (j2 > j) {
                        tVar = tVar.f34001i;
                        j2 -= tVar.f33997e - tVar.f33996d;
                    }
                }
                if (this.f33929b && tVar.f33998f) {
                    C6538t b = tVar.m625b();
                    if (this.f33928a.f33924b == tVar) {
                        this.f33928a.f33924b = b;
                    }
                    tVar = tVar.m627a(b);
                    tVar.f34001i.m624c();
                }
                this.f33934g = tVar;
                this.f33930c = j;
                this.f33931d = tVar.f33995c;
                this.f33932e = tVar.f33996d + ((int) (j - j2));
                this.f33933f = tVar.f33997e;
                return this.f33933f - this.f33932e;
            }
        }

        /* renamed from: b */
        public final long m748b(long j) {
            C6525c cVar = this.f33928a;
            if (cVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            } else if (this.f33929b) {
                long j2 = cVar.f33925c;
                int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                if (i <= 0) {
                    if (j >= 0) {
                        long j3 = j2 - j;
                        while (true) {
                            if (j3 <= 0) {
                                break;
                            }
                            C6538t tVar = this.f33928a.f33924b.f34001i;
                            long j4 = tVar.f33997e - tVar.f33996d;
                            if (j4 > j3) {
                                tVar.f33997e = (int) (tVar.f33997e - j3);
                                break;
                            }
                            this.f33928a.f33924b = tVar.m624c();
                            SegmentPool.m621a(tVar);
                            j3 -= j4;
                        }
                        this.f33934g = null;
                        this.f33930c = j;
                        this.f33931d = null;
                        this.f33932e = -1;
                        this.f33933f = -1;
                    } else {
                        throw new IllegalArgumentException("newSize < 0: " + j);
                    }
                } else if (i > 0) {
                    long j5 = j - j2;
                    boolean z = true;
                    while (j5 > 0) {
                        C6538t g = this.f33928a.m761g(1);
                        int min = (int) Math.min(j5, 8192 - g.f33997e);
                        g.f33997e += min;
                        j5 -= min;
                        if (z) {
                            this.f33934g = g;
                            this.f33930c = j2;
                            this.f33931d = g.f33995c;
                            this.f33932e = g.f33997e - min;
                            this.f33933f = g.f33997e;
                            z = false;
                        }
                    }
                }
                this.f33928a.f33925c = j;
                return j2;
            } else {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
        }

        /* renamed from: a */
        public final long m750a(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i);
            } else if (i <= 8192) {
                C6525c cVar = this.f33928a;
                if (cVar == null) {
                    throw new IllegalStateException("not attached to a buffer");
                } else if (this.f33929b) {
                    long j = cVar.f33925c;
                    C6538t g = this.f33928a.m761g(i);
                    int i2 = 8192 - g.f33997e;
                    g.f33997e = 8192;
                    long j2 = i2;
                    this.f33928a.f33925c = j + j2;
                    this.f33934g = g;
                    this.f33930c = j;
                    this.f33931d = g.f33995c;
                    this.f33932e = 8192 - i2;
                    this.f33933f = 8192;
                    return j2;
                } else {
                    throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
                }
            } else {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f33928a != null) {
                this.f33928a = null;
                this.f33934g = null;
                this.f33930c = -1L;
                this.f33931d = null;
                this.f33932e = -1;
                this.f33933f = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }
    }
}
