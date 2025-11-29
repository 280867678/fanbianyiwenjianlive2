package okio;

import com.amazonaws.services.p092s3.internal.Constants;
import com.google.android.exoplayer2.C6011c;
import com.umeng.commonsdk.proguard.C16075n;
import io.fabric.sdk.android.services.common.CommonUtils;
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
import kotlin.jvm.internal.C19592n;
import kotlin.text.C19749ac;

/* renamed from: okio.c */
/* loaded from: classes3.dex */
public final class C20173c implements Cloneable, ByteChannel, AbstractC20177d, AbstractC20178e {

    /* renamed from: a */
    static final int f62390a = 65533;

    /* renamed from: d */
    private static final byte[] f62391d = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    @Nullable

    /* renamed from: b */
    C20201t f62392b;

    /* renamed from: c */
    long f62393c;

    @Override // okio.AbstractC20177d, okio.AbstractC20178e
    /* renamed from: b */
    public C20173c mo7351b() {
        return this;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.AbstractC20203v
    public void close() {
    }

    /* renamed from: d */
    public C20173c mo7387H() {
        return this;
    }

    @Override // okio.AbstractC20177d
    /* renamed from: e */
    public AbstractC20177d mo7377e() {
        return this;
    }

    @Override // okio.AbstractC20177d, okio.AbstractC20203v, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* renamed from: a */
    public final long m7488a() {
        return this.f62393c;
    }

    @Override // okio.AbstractC20177d
    /* renamed from: c */
    public OutputStream mo7380c() {
        return new OutputStream() { // from class: okio.c.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            @Override // java.io.OutputStream
            public void write(int i) {
                C20173c.this.mo7371m((int) ((byte) i));
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                C20173c.this.mo7379c(bArr, i, i2);
            }

            public String toString() {
                return C20173c.this + ".outputStream()";
            }
        };
    }

    @Override // okio.AbstractC20178e
    /* renamed from: f */
    public boolean mo7343f() {
        return this.f62393c == 0;
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public void mo7362a(long j) throws EOFException {
        if (this.f62393c < j) {
            throw new EOFException();
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public boolean mo7350b(long j) {
        return this.f62393c >= j;
    }

    @Override // okio.AbstractC20178e
    /* renamed from: g */
    public InputStream mo7341g() {
        return new InputStream() { // from class: okio.c.2
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                if (C20173c.this.f62393c > 0) {
                    return C20173c.this.mo7339i() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return C20173c.this.mo7352a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(C20173c.this.f62393c, 2147483647L);
            }

            public String toString() {
                return C20173c.this + ".inputStream()";
            }
        };
    }

    /* renamed from: a */
    public final C20173c m7483a(OutputStream outputStream) throws IOException {
        return m7481a(outputStream, 0L, this.f62393c);
    }

    /* renamed from: a */
    public final C20173c m7481a(OutputStream outputStream, long j, long j2) throws IOException {
        int i;
        if (outputStream != null) {
            C20208z.m7300a(this.f62393c, j, j2);
            if (j2 == 0) {
                return this;
            }
            C20201t tVar = this.f62392b;
            while (j >= tVar.f62464e - tVar.f62463d) {
                j -= tVar.f62464e - tVar.f62463d;
                tVar = tVar.f62467h;
            }
            while (j2 > 0) {
                int min = (int) Math.min(tVar.f62464e - i, j2);
                outputStream.write(tVar.f62462c, (int) (tVar.f62463d + j), min);
                j2 -= min;
                tVar = tVar.f62467h;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: a */
    public final C20173c m7473a(C20173c cVar, long j, long j2) {
        if (cVar != null) {
            C20208z.m7300a(this.f62393c, j, j2);
            if (j2 == 0) {
                return this;
            }
            cVar.f62393c += j2;
            C20201t tVar = this.f62392b;
            while (j >= tVar.f62464e - tVar.f62463d) {
                j -= tVar.f62464e - tVar.f62463d;
                tVar = tVar.f62467h;
            }
            while (j2 > 0) {
                C20201t a = tVar.m7323a();
                a.f62463d = (int) (a.f62463d + j);
                a.f62464e = Math.min(a.f62463d + ((int) j2), a.f62464e);
                C20201t tVar2 = cVar.f62392b;
                if (tVar2 == null) {
                    a.f62468i = a;
                    a.f62467h = a;
                    cVar.f62392b = a;
                } else {
                    tVar2.f62468i.m7321a(a);
                }
                j2 -= a.f62464e - a.f62463d;
                tVar = tVar.f62467h;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: b */
    public final C20173c m7469b(OutputStream outputStream) throws IOException {
        return m7482a(outputStream, this.f62393c);
    }

    /* renamed from: a */
    public final C20173c m7482a(OutputStream outputStream, long j) throws IOException {
        if (outputStream != null) {
            C20208z.m7300a(this.f62393c, 0L, j);
            C20201t tVar = this.f62392b;
            while (j > 0) {
                int min = (int) Math.min(j, tVar.f62464e - tVar.f62463d);
                outputStream.write(tVar.f62462c, tVar.f62463d, min);
                tVar.f62463d += min;
                long j2 = min;
                this.f62393c -= j2;
                j -= j2;
                if (tVar.f62463d == tVar.f62464e) {
                    C20201t c = tVar.m7318c();
                    this.f62392b = c;
                    C20202u.m7315a(tVar);
                    tVar = c;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: a */
    public final C20173c m7486a(InputStream inputStream) throws IOException {
        m7484a(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    /* renamed from: a */
    public final C20173c m7485a(InputStream inputStream, long j) throws IOException {
        if (j >= 0) {
            m7484a(inputStream, j, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }

    /* renamed from: a */
    private void m7484a(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream != null) {
            while (true) {
                if (j > 0 || z) {
                    C20201t g = m7455g(1);
                    int read = inputStream.read(g.f62462c, g.f62464e, (int) Math.min(j, 8192 - g.f62464e));
                    if (read != -1) {
                        g.f62464e += read;
                        long j2 = read;
                        this.f62393c += j2;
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

    /* renamed from: h */
    public final long m7453h() {
        long j = this.f62393c;
        if (j == 0) {
            return 0L;
        }
        C20201t tVar = this.f62392b.f62468i;
        return (tVar.f62464e >= 8192 || !tVar.f62466g) ? j : j - (tVar.f62464e - tVar.f62463d);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: i */
    public byte mo7339i() {
        if (this.f62393c != 0) {
            C20201t tVar = this.f62392b;
            int i = tVar.f62463d;
            int i2 = tVar.f62464e;
            int i3 = i + 1;
            byte b = tVar.f62462c[i];
            this.f62393c--;
            if (i3 == i2) {
                this.f62392b = tVar.m7318c();
                C20202u.m7315a(tVar);
            } else {
                tVar.f62463d = i3;
            }
            return b;
        }
        throw new IllegalStateException("size == 0");
    }

    /* renamed from: c */
    public final byte m7465c(long j) {
        C20208z.m7300a(this.f62393c, j, 1L);
        long j2 = this.f62393c;
        if (j2 - j > j) {
            C20201t tVar = this.f62392b;
            while (true) {
                long j3 = tVar.f62464e - tVar.f62463d;
                if (j < j3) {
                    return tVar.f62462c[tVar.f62463d + ((int) j)];
                }
                j -= j3;
                tVar = tVar.f62467h;
            }
        } else {
            long j4 = j - j2;
            C20201t tVar2 = this.f62392b;
            do {
                tVar2 = tVar2.f62468i;
                j4 += tVar2.f62464e - tVar2.f62463d;
            } while (j4 < 0);
            return tVar2.f62462c[tVar2.f62463d + ((int) j4)];
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: j */
    public short mo7337j() {
        if (this.f62393c >= 2) {
            C20201t tVar = this.f62392b;
            int i = tVar.f62463d;
            int i2 = tVar.f62464e;
            if (i2 - i < 2) {
                return (short) (((mo7339i() & 255) << 8) | (mo7339i() & 255));
            }
            byte[] bArr = tVar.f62462c;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            this.f62393c -= 2;
            if (i4 == i2) {
                this.f62392b = tVar.m7318c();
                C20202u.m7315a(tVar);
            } else {
                tVar.f62463d = i4;
            }
            return (short) i5;
        }
        throw new IllegalStateException("size < 2: " + this.f62393c);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: k */
    public int mo7336k() {
        if (this.f62393c >= 4) {
            C20201t tVar = this.f62392b;
            int i = tVar.f62463d;
            int i2 = tVar.f62464e;
            if (i2 - i < 4) {
                return ((mo7339i() & 255) << 24) | ((mo7339i() & 255) << 16) | ((mo7339i() & 255) << 8) | (mo7339i() & 255);
            }
            byte[] bArr = tVar.f62462c;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            this.f62393c -= 4;
            if (i8 == i2) {
                this.f62392b = tVar.m7318c();
                C20202u.m7315a(tVar);
            } else {
                tVar.f62463d = i8;
            }
            return i9;
        }
        throw new IllegalStateException("size < 4: " + this.f62393c);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: l */
    public long mo7335l() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.f62393c >= 8) {
            C20201t tVar = this.f62392b;
            int i8 = tVar.f62463d;
            int i9 = tVar.f62464e;
            if (i9 - i8 < 8) {
                return ((mo7336k() & 4294967295L) << 32) | (4294967295L & mo7336k());
            }
            byte[] bArr = tVar.f62462c;
            long j = ((bArr[i8] & 255) << 56) | ((bArr[i] & 255) << 48) | ((bArr[i2] & 255) << 40) | ((bArr[i3] & 255) << 32) | ((bArr[i4] & 255) << 24) | ((bArr[i5] & 255) << 16);
            int i10 = i8 + 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1;
            long j2 = (bArr[i7] & 255) | ((bArr[i6] & 255) << 8) | j;
            this.f62393c -= 8;
            if (i10 == i9) {
                this.f62392b = tVar.m7318c();
                C20202u.m7315a(tVar);
            } else {
                tVar.f62463d = i10;
            }
            return j2;
        }
        throw new IllegalStateException("size < 8: " + this.f62393c);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: m */
    public short mo7334m() {
        return C20208z.m7298a(mo7337j());
    }

    @Override // okio.AbstractC20178e
    /* renamed from: n */
    public int mo7333n() {
        return C20208z.m7302a(mo7336k());
    }

    @Override // okio.AbstractC20178e
    /* renamed from: o */
    public long mo7332o() {
        return C20208z.m7301a(mo7335l());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae A[EDGE_INSN: B:44:0x00ae->B:38:0x00ae ?: BREAK  , SYNTHETIC] */
    @Override // okio.AbstractC20178e
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo7331p() {
        /*
            r17 = this;
            r0 = r17
            long r1 = r0.f62393c
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto Lb9
            r5 = -7
            r7 = 0
            r8 = r5
            r5 = 0
            r6 = 0
        L10:
            okio.t r10 = r0.f62392b
            byte[] r11 = r10.f62462c
            int r12 = r10.f62463d
            int r13 = r10.f62464e
        L18:
            if (r12 >= r13) goto L9a
            r15 = r11[r12]
            r14 = 48
            if (r15 < r14) goto L6c
            r1 = 57
            if (r15 > r1) goto L6c
            int r14 = r14 - r15
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 < 0) goto L3f
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 != 0) goto L38
            long r1 = (long) r14
            int r16 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r16 >= 0) goto L38
            goto L3f
        L38:
            r1 = 10
            long r3 = r3 * r1
            long r1 = (long) r14
            long r3 = r3 + r1
            goto L76
        L3f:
            okio.c r1 = new okio.c
            r1.<init>()
            okio.c r1 = r1.mo7368o(r3)
            okio.c r1 = r1.mo7371m(r15)
            if (r5 != 0) goto L51
            r1.mo7339i()
        L51:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Number too large: "
            r3.append(r4)
            java.lang.String r1 = r1.mo7328s()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L6c:
            r1 = 45
            if (r15 != r1) goto L7b
            if (r7 != 0) goto L7b
            r1 = 1
            long r8 = r8 - r1
            r5 = 1
        L76:
            int r12 = r12 + 1
            int r7 = r7 + 1
            goto L18
        L7b:
            if (r7 == 0) goto L7f
            r6 = 1
            goto L9a
        L7f:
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
        L9a:
            if (r12 != r13) goto La6
            okio.t r1 = r10.m7318c()
            r0.f62392b = r1
            okio.C20202u.m7315a(r10)
            goto La8
        La6:
            r10.f62463d = r12
        La8:
            if (r6 != 0) goto Lae
            okio.t r1 = r0.f62392b
            if (r1 != 0) goto L10
        Lae:
            long r1 = r0.f62393c
            long r6 = (long) r7
            long r1 = r1 - r6
            r0.f62393c = r1
            if (r5 == 0) goto Lb7
            goto Lb8
        Lb7:
            long r3 = -r3
        Lb8:
            return r3
        Lb9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "size == 0"
            r1.<init>(r2)
            goto Lc2
        Lc1:
            throw r1
        Lc2:
            goto Lc1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C20173c.mo7331p():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5 A[EDGE_INSN: B:42:0x00a5->B:38:0x00a5 ?: BREAK  , SYNTHETIC] */
    @Override // okio.AbstractC20178e
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo7330q() {
        /*
            r15 = this;
            long r0 = r15.f62393c
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lac
            r0 = 0
            r4 = r2
            r1 = 0
        Lb:
            okio.t r6 = r15.f62392b
            byte[] r7 = r6.f62462c
            int r8 = r6.f62463d
            int r9 = r6.f62464e
        L13:
            if (r8 >= r9) goto L91
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L3a
        L22:
            r11 = 97
            if (r10 < r11) goto L2f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2f
            int r11 = r10 + (-97)
        L2c:
            int r11 = r11 + 10
            goto L3a
        L2f:
            r11 = 65
            if (r10 < r11) goto L72
            r11 = 70
            if (r10 > r11) goto L72
            int r11 = r10 + (-65)
            goto L2c
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto L13
        L4a:
            okio.c r0 = new okio.c
            r0.<init>()
            okio.c r0 = r0.mo7369n(r4)
            okio.c r0 = r0.mo7371m(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.mo7328s()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L72:
            if (r1 == 0) goto L76
            r0 = 1
            goto L91
        L76:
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
        L91:
            if (r8 != r9) goto L9d
            okio.t r7 = r6.m7318c()
            r15.f62392b = r7
            okio.C20202u.m7315a(r6)
            goto L9f
        L9d:
            r6.f62463d = r8
        L9f:
            if (r0 != 0) goto La5
            okio.t r6 = r15.f62392b
            if (r6 != 0) goto Lb
        La5:
            long r2 = r15.f62393c
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.f62393c = r2
            return r4
        Lac:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            goto Lb5
        Lb4:
            throw r0
        Lb5:
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C20173c.mo7330q():long");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: r */
    public ByteString mo7329r() {
        return new ByteString(mo7324w());
    }

    @Override // okio.AbstractC20178e
    /* renamed from: d */
    public ByteString mo7345d(long j) throws EOFException {
        return new ByteString(mo7340h(j));
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public int mo7355a(C20193p pVar) {
        int a = m7472a(pVar, false);
        if (a == -1) {
            return -1;
        }
        try {
            mo7338i(pVar.f62440a[a].size());
            return a;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
        if (r19 == false) goto L28;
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
    public int m7472a(okio.C20193p r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C20173c.m7472a(okio.p, boolean):int");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public void mo7356a(C20173c cVar, long j) throws EOFException {
        long j2 = this.f62393c;
        if (j2 >= j) {
            cVar.write(this, j);
        } else {
            cVar.write(this, j2);
            throw new EOFException();
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7354a(AbstractC20203v vVar) throws IOException {
        long j = this.f62393c;
        if (j > 0) {
            vVar.write(this, j);
        }
        return j;
    }

    @Override // okio.AbstractC20178e
    /* renamed from: s */
    public String mo7328s() {
        try {
            return mo7361a(this.f62393c, C20208z.f62476a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: e */
    public String mo7344e(long j) throws EOFException {
        return mo7361a(j, C20208z.f62476a);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public String mo7358a(Charset charset) {
        try {
            return mo7361a(this.f62393c, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public String mo7361a(long j, Charset charset) throws EOFException {
        C20208z.m7300a(this.f62393c, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        } else if (j == 0) {
            return "";
        } else {
            C20201t tVar = this.f62392b;
            if (tVar.f62463d + j > tVar.f62464e) {
                return new String(mo7340h(j), charset);
            }
            String str = new String(tVar.f62462c, tVar.f62463d, (int) j, charset);
            tVar.f62463d = (int) (tVar.f62463d + j);
            this.f62393c -= j;
            if (tVar.f62463d == tVar.f62464e) {
                this.f62392b = tVar.m7318c();
                C20202u.m7315a(tVar);
            }
            return str;
        }
    }

    @Override // okio.AbstractC20178e
    @Nullable
    /* renamed from: t */
    public String mo7327t() throws EOFException {
        long a = mo7365a((byte) 10);
        if (a != -1) {
            return m7454g(a);
        }
        long j = this.f62393c;
        if (j != 0) {
            return mo7344e(j);
        }
        return null;
    }

    @Override // okio.AbstractC20178e
    /* renamed from: u */
    public String mo7326u() throws EOFException {
        return mo7342f(Long.MAX_VALUE);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: f */
    public String mo7342f(long j) throws EOFException {
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            long a = mo7363a((byte) 10, 0L, j2);
            if (a != -1) {
                return m7454g(a);
            }
            if (j2 < m7488a() && m7465c(j2 - 1) == 13 && m7465c(j2) == 10) {
                return m7454g(j2);
            }
            C20173c cVar = new C20173c();
            m7473a(cVar, 0L, Math.min(32L, m7488a()));
            throw new EOFException("\\n not found: limit=" + Math.min(m7488a(), j) + " content=" + cVar.mo7329r().hex() + C19749ac.f60341E);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public String m7454g(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (m7465c(j2) == 13) {
                String e = mo7344e(j2);
                mo7338i(2L);
                return e;
            }
        }
        String e2 = mo7344e(j);
        mo7338i(1L);
        return e2;
    }

    @Override // okio.AbstractC20178e
    /* renamed from: v */
    public int mo7325v() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.f62393c != 0) {
            byte c = m7465c(0L);
            if ((c & C19592n.f60139a) == 0) {
                i3 = c & C19592n.f60140b;
                i2 = 1;
                i = 0;
            } else if ((c & 224) == 192) {
                i3 = c & 31;
                i2 = 2;
                i = 128;
            } else if ((c & 240) == 224) {
                i3 = c & C16075n.f50006m;
                i2 = 3;
                i = 2048;
            } else if ((c & 248) == 240) {
                i3 = c & 7;
                i2 = 4;
                i = 65536;
            } else {
                mo7338i(1L);
                return f62390a;
            }
            long j = i2;
            if (this.f62393c >= j) {
                for (int i4 = 1; i4 < i2; i4++) {
                    long j2 = i4;
                    byte c2 = m7465c(j2);
                    if ((c2 & 192) == 128) {
                        i3 = (i3 << 6) | (c2 & 63);
                    } else {
                        mo7338i(j2);
                        return f62390a;
                    }
                }
                mo7338i(j);
                return i3 > 1114111 ? f62390a : ((i3 < 55296 || i3 > 57343) && i3 >= i) ? i3 : f62390a;
            }
            throw new EOFException("size < " + i2 + ": " + this.f62393c + " (to read code point prefixed 0x" + Integer.toHexString(c) + ")");
        }
        throw new EOFException();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: w */
    public byte[] mo7324w() {
        try {
            return mo7340h(this.f62393c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: h */
    public byte[] mo7340h(long j) throws EOFException {
        C20208z.m7300a(this.f62393c, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            mo7347b(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public int mo7353a(byte[] bArr) {
        return mo7352a(bArr, 0, bArr.length);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public void mo7347b(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int a = mo7352a(bArr, i, bArr.length - i);
            if (a != -1) {
                i += a;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public int mo7352a(byte[] bArr, int i, int i2) {
        C20208z.m7300a(bArr.length, i, i2);
        C20201t tVar = this.f62392b;
        if (tVar == null) {
            return -1;
        }
        int min = Math.min(i2, tVar.f62464e - tVar.f62463d);
        System.arraycopy(tVar.f62462c, tVar.f62463d, bArr, i, min);
        tVar.f62463d += min;
        this.f62393c -= min;
        if (tVar.f62463d == tVar.f62464e) {
            this.f62392b = tVar.m7318c();
            C20202u.m7315a(tVar);
        }
        return min;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C20201t tVar = this.f62392b;
        if (tVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), tVar.f62464e - tVar.f62463d);
        byteBuffer.put(tVar.f62462c, tVar.f62463d, min);
        tVar.f62463d += min;
        this.f62393c -= min;
        if (tVar.f62463d == tVar.f62464e) {
            this.f62392b = tVar.m7318c();
            C20202u.m7315a(tVar);
        }
        return min;
    }

    /* renamed from: x */
    public final void m7447x() {
        try {
            mo7338i(this.f62393c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: i */
    public void mo7338i(long j) throws EOFException {
        C20201t tVar;
        while (j > 0) {
            if (this.f62392b != null) {
                int min = (int) Math.min(j, tVar.f62464e - this.f62392b.f62463d);
                long j2 = min;
                this.f62393c -= j2;
                j -= j2;
                this.f62392b.f62463d += min;
                if (this.f62392b.f62463d == this.f62392b.f62464e) {
                    C20201t tVar2 = this.f62392b;
                    this.f62392b = tVar2.m7318c();
                    C20202u.m7315a(tVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    /* renamed from: a */
    public C20173c mo7376g(ByteString byteString) {
        if (byteString != null) {
            byteString.write(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    /* renamed from: a */
    public C20173c mo7384b(String str) {
        return mo7383b(str, 0, str.length());
    }

    /* renamed from: a */
    public C20173c mo7383b(String str, int i, int i2) {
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
                    C20201t g = m7455g(1);
                    byte[] bArr = g.f62462c;
                    int i3 = g.f62464e - i;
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
                    int i5 = (i3 + i4) - g.f62464e;
                    g.f62464e += i5;
                    this.f62393c += i5;
                    i = i4;
                } else {
                    if (charAt < 2048) {
                        mo7371m((charAt >> 6) | 192);
                        mo7371m((charAt & '?') | 128);
                    } else if (charAt < 55296 || charAt > 57343) {
                        mo7371m((charAt >> '\f') | 224);
                        mo7371m(((charAt >> 6) & 63) | 128);
                        mo7371m((charAt & '?') | 128);
                    } else {
                        int i6 = i + 1;
                        char charAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                        if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            mo7371m(63);
                            i = i6;
                        } else {
                            int i7 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                            mo7371m((i7 >> 18) | 240);
                            mo7371m(((i7 >> 12) & 63) | 128);
                            mo7371m(((i7 >> 6) & 63) | 128);
                            mo7371m((i7 & 63) | 128);
                            i += 2;
                        }
                    }
                    i++;
                }
            }
            return this;
        } else {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
    }

    /* renamed from: a */
    public C20173c mo7370n(int i) {
        if (i < 128) {
            mo7371m(i);
        } else if (i < 2048) {
            mo7371m((i >> 6) | 192);
            mo7371m((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                mo7371m((i >> 12) | 224);
                mo7371m(((i >> 6) & 63) | 128);
                mo7371m((i & 63) | 128);
            } else {
                mo7371m(63);
            }
        } else if (i <= 1114111) {
            mo7371m((i >> 18) | 240);
            mo7371m(((i >> 12) & 63) | 128);
            mo7371m(((i >> 6) & 63) | 128);
            mo7371m((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    /* renamed from: a */
    public C20173c mo7381b(String str, Charset charset) {
        return mo7382b(str, 0, str.length(), charset);
    }

    /* renamed from: a */
    public C20173c mo7382b(String str, int i, int i2, Charset charset) {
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
        } else if (charset.equals(C20208z.f62476a)) {
            return mo7383b(str, i, i2);
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return mo7379c(bytes, 0, bytes.length);
        }
    }

    /* renamed from: c */
    public C20173c mo7378d(byte[] bArr) {
        if (bArr != null) {
            return mo7379c(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: b */
    public C20173c mo7379c(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            C20208z.m7300a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                C20201t g = m7455g(1);
                int min = Math.min(i3 - i, 8192 - g.f62464e);
                System.arraycopy(bArr, i, g.f62462c, g.f62464e, min);
                i += min;
                g.f62464e += min;
            }
            this.f62393c += j;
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
                C20201t g = m7455g(1);
                int min = Math.min(i, 8192 - g.f62464e);
                byteBuffer.get(g.f62462c, g.f62464e, min);
                i -= min;
                g.f62464e += min;
            }
            this.f62393c += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.AbstractC20177d
    /* renamed from: a */
    public long mo7386a(AbstractC20204w wVar) throws IOException {
        if (wVar != null) {
            long j = 0;
            while (true) {
                long b = wVar.mo345b(this, 8192L);
                if (b == -1) {
                    return j;
                }
                j += b;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.AbstractC20177d
    /* renamed from: a */
    public AbstractC20177d mo7385a(AbstractC20204w wVar, long j) throws IOException {
        while (j > 0) {
            long b = wVar.mo345b(this, j);
            if (b != -1) {
                j -= b;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    /* renamed from: b */
    public C20173c mo7371m(int i) {
        C20201t g = m7455g(1);
        byte[] bArr = g.f62462c;
        int i2 = g.f62464e;
        g.f62464e = i2 + 1;
        bArr[i2] = (byte) i;
        this.f62393c++;
        return this;
    }

    /* renamed from: c */
    public C20173c mo7372l(int i) {
        C20201t g = m7455g(2);
        byte[] bArr = g.f62462c;
        int i2 = g.f62464e;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        g.f62464e = i3 + 1;
        this.f62393c += 2;
        return this;
    }

    /* renamed from: d */
    public C20173c mo7373k(int i) {
        return mo7372l((int) C20208z.m7298a((short) i));
    }

    /* renamed from: e */
    public C20173c mo7374j(int i) {
        C20201t g = m7455g(4);
        byte[] bArr = g.f62462c;
        int i2 = g.f62464e;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        g.f62464e = i5 + 1;
        this.f62393c += 4;
        return this;
    }

    /* renamed from: f */
    public C20173c mo7375i(int i) {
        return mo7374j(C20208z.m7302a(i));
    }

    /* renamed from: j */
    public C20173c mo7366q(long j) {
        C20201t g = m7455g(8);
        byte[] bArr = g.f62462c;
        int i = g.f62464e;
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
        g.f62464e = i8 + 1;
        this.f62393c += 8;
        return this;
    }

    /* renamed from: k */
    public C20173c mo7367p(long j) {
        return mo7366q(C20208z.m7301a(j));
    }

    /* renamed from: l */
    public C20173c mo7368o(long j) {
        if (j == 0) {
            return mo7371m(48);
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return mo7384b("-9223372036854775808");
            }
            z = true;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < C6011c.f17780h ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        C20201t g = m7455g(i);
        byte[] bArr = g.f62462c;
        int i2 = g.f62464e + i;
        while (j != 0) {
            i2--;
            bArr[i2] = f62391d[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        g.f62464e += i;
        this.f62393c += i;
        return this;
    }

    /* renamed from: m */
    public C20173c mo7369n(long j) {
        if (j == 0) {
            return mo7371m(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C20201t g = m7455g(numberOfTrailingZeros);
        byte[] bArr = g.f62462c;
        int i = g.f62464e;
        for (int i2 = (g.f62464e + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f62391d[(int) (15 & j)];
            j >>>= 4;
        }
        g.f62464e += numberOfTrailingZeros;
        this.f62393c += numberOfTrailingZeros;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C20201t m7455g(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C20201t tVar = this.f62392b;
        if (tVar == null) {
            this.f62392b = C20202u.m7316a();
            C20201t tVar2 = this.f62392b;
            tVar2.f62468i = tVar2;
            tVar2.f62467h = tVar2;
            return tVar2;
        }
        C20201t tVar3 = tVar.f62468i;
        return (tVar3.f62464e + i > 8192 || !tVar3.f62466g) ? tVar3.m7321a(C20202u.m7316a()) : tVar3;
    }

    @Override // okio.AbstractC20203v
    public void write(C20173c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (cVar != this) {
            C20208z.m7300a(cVar.f62393c, 0L, j);
            while (j > 0) {
                if (j < cVar.f62392b.f62464e - cVar.f62392b.f62463d) {
                    C20201t tVar = this.f62392b;
                    C20201t tVar2 = tVar != null ? tVar.f62468i : null;
                    if (tVar2 != null && tVar2.f62466g) {
                        if ((tVar2.f62464e + j) - (tVar2.f62465f ? 0 : tVar2.f62463d) <= 8192) {
                            cVar.f62392b.m7320a(tVar2, (int) j);
                            cVar.f62393c -= j;
                            this.f62393c += j;
                            return;
                        }
                    }
                    cVar.f62392b = cVar.f62392b.m7322a((int) j);
                }
                C20201t tVar3 = cVar.f62392b;
                long j2 = tVar3.f62464e - tVar3.f62463d;
                cVar.f62392b = tVar3.m7318c();
                C20201t tVar4 = this.f62392b;
                if (tVar4 == null) {
                    this.f62392b = tVar3;
                    C20201t tVar5 = this.f62392b;
                    tVar5.f62468i = tVar5;
                    tVar5.f62467h = tVar5;
                } else {
                    tVar4.f62468i.m7321a(tVar3).m7317d();
                }
                cVar.f62393c -= j2;
                this.f62393c += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    @Override // okio.AbstractC20204w
    /* renamed from: b */
    public long mo345b(C20173c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.f62393c;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.write(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7365a(byte b) {
        return mo7363a(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7364a(byte b, long j) {
        return mo7363a(b, j, Long.MAX_VALUE);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7363a(byte b, long j, long j2) {
        C20201t tVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f62393c), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.f62393c;
        if (j2 <= j4) {
            j4 = j2;
        }
        if (j == j4 || (tVar = this.f62392b) == null) {
            return -1L;
        }
        long j5 = this.f62393c;
        if (j5 - j >= j) {
            while (true) {
                j5 = j3;
                j3 = (tVar.f62464e - tVar.f62463d) + j5;
                if (j3 >= j) {
                    break;
                }
                tVar = tVar.f62467h;
            }
        } else {
            while (j5 > j) {
                tVar = tVar.f62468i;
                j5 -= tVar.f62464e - tVar.f62463d;
            }
        }
        long j6 = j;
        while (j5 < j4) {
            byte[] bArr = tVar.f62462c;
            int min = (int) Math.min(tVar.f62464e, (tVar.f62463d + j4) - j5);
            for (int i = (int) ((tVar.f62463d + j6) - j5); i < min; i++) {
                if (bArr[i] == b) {
                    return (i - tVar.f62463d) + j5;
                }
            }
            j6 = (tVar.f62464e - tVar.f62463d) + j5;
            tVar = tVar.f62467h;
            j5 = j6;
        }
        return -1L;
    }

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public long mo7349b(ByteString byteString) throws IOException {
        return mo7357a(byteString, 0L);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7357a(ByteString byteString, long j) throws IOException {
        byte[] bArr;
        C20201t tVar;
        if (byteString.size() != 0) {
            long j2 = 0;
            if (j >= 0) {
                C20201t tVar2 = this.f62392b;
                long j3 = -1;
                if (tVar2 == null) {
                    return -1L;
                }
                long j4 = this.f62393c;
                if (j4 - j >= j) {
                    while (true) {
                        j4 = j2;
                        j2 = (tVar2.f62464e - tVar2.f62463d) + j4;
                        if (j2 >= j) {
                            break;
                        }
                        tVar2 = tVar2.f62467h;
                    }
                } else {
                    while (j4 > j) {
                        tVar2 = tVar2.f62468i;
                        j4 -= tVar2.f62464e - tVar2.f62463d;
                    }
                }
                byte b = byteString.getByte(0);
                int size = byteString.size();
                long j5 = 1 + (this.f62393c - size);
                long j6 = j;
                C20201t tVar3 = tVar2;
                long j7 = j4;
                while (j7 < j5) {
                    byte[] bArr2 = tVar3.f62462c;
                    int min = (int) Math.min(tVar3.f62464e, (tVar3.f62463d + j5) - j7);
                    int i = (int) ((tVar3.f62463d + j6) - j7);
                    while (i < min) {
                        if (bArr2[i] == b) {
                            bArr = bArr2;
                            tVar = tVar3;
                            if (m7471a(tVar3, i + 1, byteString, 1, size)) {
                                return (i - tVar.f62463d) + j7;
                            }
                        } else {
                            bArr = bArr2;
                            tVar = tVar3;
                        }
                        i++;
                        tVar3 = tVar;
                        bArr2 = bArr;
                    }
                    C20201t tVar4 = tVar3;
                    j6 = (tVar4.f62464e - tVar4.f62463d) + j7;
                    tVar3 = tVar4.f62467h;
                    j3 = -1;
                    j7 = j6;
                }
                return j3;
            }
            throw new IllegalArgumentException("fromIndex < 0");
        }
        throw new IllegalArgumentException("bytes is empty");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: c */
    public long mo7346c(ByteString byteString) {
        return mo7348b(byteString, 0L);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public long mo7348b(ByteString byteString, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j >= 0) {
            C20201t tVar = this.f62392b;
            if (tVar == null) {
                return -1L;
            }
            long j3 = this.f62393c;
            if (j3 - j >= j) {
                while (true) {
                    j3 = j2;
                    j2 = (tVar.f62464e - tVar.f62463d) + j3;
                    if (j2 >= j) {
                        break;
                    }
                    tVar = tVar.f62467h;
                }
            } else {
                while (j3 > j) {
                    tVar = tVar.f62468i;
                    j3 -= tVar.f62464e - tVar.f62463d;
                }
            }
            if (byteString.size() == 2) {
                byte b = byteString.getByte(0);
                byte b2 = byteString.getByte(1);
                while (j3 < this.f62393c) {
                    byte[] bArr = tVar.f62462c;
                    i = (int) ((tVar.f62463d + j) - j3);
                    int i3 = tVar.f62464e;
                    while (i < i3) {
                        byte b3 = bArr[i];
                        if (b3 == b || b3 == b2) {
                            i2 = tVar.f62463d;
                            return (i - i2) + j3;
                        }
                        i++;
                    }
                    j = (tVar.f62464e - tVar.f62463d) + j3;
                    tVar = tVar.f62467h;
                    j3 = j;
                }
                return -1L;
            }
            byte[] internalArray = byteString.internalArray();
            while (j3 < this.f62393c) {
                byte[] bArr2 = tVar.f62462c;
                i = (int) ((tVar.f62463d + j) - j3);
                int i4 = tVar.f62464e;
                while (i < i4) {
                    byte b4 = bArr2[i];
                    for (byte b5 : internalArray) {
                        if (b4 == b5) {
                            i2 = tVar.f62463d;
                            return (i - i2) + j3;
                        }
                    }
                    i++;
                }
                j = (tVar.f62464e - tVar.f62463d) + j3;
                tVar = tVar.f62467h;
                j3 = j;
            }
            return -1L;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public boolean mo7360a(long j, ByteString byteString) {
        return mo7359a(j, byteString, 0, byteString.size());
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public boolean mo7359a(long j, ByteString byteString, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.f62393c - j < i2 || byteString.size() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (m7465c(i3 + j) != byteString.getByte(i + i3)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private boolean m7471a(C20201t tVar, int i, ByteString byteString, int i2, int i3) {
        int i4 = tVar.f62464e;
        byte[] bArr = tVar.f62462c;
        while (i2 < i3) {
            if (i == i4) {
                tVar = tVar.f62467h;
                byte[] bArr2 = tVar.f62462c;
                bArr = bArr2;
                i = tVar.f62463d;
                i4 = tVar.f62464e;
            }
            if (bArr[i] != byteString.getByte(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // okio.AbstractC20203v
    public C20205x timeout() {
        return C20205x.f62472c;
    }

    /* renamed from: y */
    List<Integer> m7446y() {
        if (this.f62392b == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(this.f62392b.f62464e - this.f62392b.f62463d));
        C20201t tVar = this.f62392b;
        while (true) {
            tVar = tVar.f62467h;
            if (tVar == this.f62392b) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(tVar.f62464e - tVar.f62463d));
        }
    }

    /* renamed from: z */
    public final ByteString m7445z() {
        return m7464c("MD5");
    }

    /* renamed from: A */
    public final ByteString m7495A() {
        return m7464c(CommonUtils.f55850a);
    }

    /* renamed from: B */
    public final ByteString m7494B() {
        return m7464c(CommonUtils.f55851b);
    }

    /* renamed from: C */
    public final ByteString m7493C() {
        return m7464c("SHA-512");
    }

    /* renamed from: c */
    private ByteString m7464c(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (this.f62392b != null) {
                messageDigest.update(this.f62392b.f62462c, this.f62392b.f62463d, this.f62392b.f62464e - this.f62392b.f62463d);
                C20201t tVar = this.f62392b;
                while (true) {
                    tVar = tVar.f62467h;
                    if (tVar == this.f62392b) {
                        break;
                    }
                    messageDigest.update(tVar.f62462c, tVar.f62463d, tVar.f62464e - tVar.f62463d);
                }
            }
            return ByteString.m7513of(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: d */
    public final ByteString m7460d(ByteString byteString) {
        return m7476a(Constants.f8359l, byteString);
    }

    /* renamed from: e */
    public final ByteString m7458e(ByteString byteString) {
        return m7476a("HmacSHA256", byteString);
    }

    /* renamed from: f */
    public final ByteString m7456f(ByteString byteString) {
        return m7476a("HmacSHA512", byteString);
    }

    /* renamed from: a */
    private ByteString m7476a(String str, ByteString byteString) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            if (this.f62392b != null) {
                mac.update(this.f62392b.f62462c, this.f62392b.f62463d, this.f62392b.f62464e - this.f62392b.f62463d);
                C20201t tVar = this.f62392b;
                while (true) {
                    tVar = tVar.f62467h;
                    if (tVar == this.f62392b) {
                        break;
                    }
                    mac.update(tVar.f62462c, tVar.f62463d, tVar.f62464e - tVar.f62463d);
                }
            }
            return ByteString.m7513of(mac.doFinal());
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
        if (!(obj instanceof C20173c)) {
            return false;
        }
        C20173c cVar = (C20173c) obj;
        long j = this.f62393c;
        if (j != cVar.f62393c) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C20201t tVar = this.f62392b;
        C20201t tVar2 = cVar.f62392b;
        int i = tVar.f62463d;
        int i2 = tVar2.f62463d;
        while (j2 < this.f62393c) {
            long min = Math.min(tVar.f62464e - i, tVar2.f62464e - i2);
            int i3 = i2;
            int i4 = i;
            for (int i5 = 0; i5 < min; i5++) {
                i4++;
                i3++;
                if (tVar.f62462c[i4] != tVar2.f62462c[i3]) {
                    return false;
                }
            }
            if (i4 == tVar.f62464e) {
                tVar = tVar.f62467h;
                i = tVar.f62463d;
            } else {
                i = i4;
            }
            if (i3 == tVar2.f62464e) {
                tVar2 = tVar2.f62467h;
                i2 = tVar2.f62463d;
            } else {
                i2 = i3;
            }
            j2 += min;
        }
        return true;
    }

    public int hashCode() {
        C20201t tVar = this.f62392b;
        if (tVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = tVar.f62464e;
            for (int i3 = tVar.f62463d; i3 < i2; i3++) {
                i = (i * 31) + tVar.f62462c[i3];
            }
            tVar = tVar.f62467h;
        } while (tVar != this.f62392b);
        return i;
    }

    public String toString() {
        return m7491E().toString();
    }

    /* renamed from: D */
    public C20173c clone() {
        C20173c cVar = new C20173c();
        if (this.f62393c == 0) {
            return cVar;
        }
        cVar.f62392b = this.f62392b.m7323a();
        C20201t tVar = cVar.f62392b;
        tVar.f62468i = tVar;
        tVar.f62467h = tVar;
        C20201t tVar2 = this.f62392b;
        while (true) {
            tVar2 = tVar2.f62467h;
            if (tVar2 != this.f62392b) {
                cVar.f62392b.f62468i.m7321a(tVar2.m7323a());
            } else {
                cVar.f62393c = this.f62393c;
                return cVar;
            }
        }
    }

    /* renamed from: E */
    public final ByteString m7491E() {
        long j = this.f62393c;
        if (j <= 2147483647L) {
            return m7452h((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f62393c);
    }

    /* renamed from: h */
    public final ByteString m7452h(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        return new SegmentedByteString(this, i);
    }

    /* renamed from: F */
    public final C20176a m7490F() {
        return m7474a(new C20176a());
    }

    /* renamed from: a */
    public final C20176a m7474a(C20176a aVar) {
        if (aVar.f62396a == null) {
            aVar.f62396a = this;
            aVar.f62397b = false;
            return aVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    /* renamed from: G */
    public final C20176a m7489G() {
        return m7468b(new C20176a());
    }

    /* renamed from: b */
    public final C20176a m7468b(C20176a aVar) {
        if (aVar.f62396a == null) {
            aVar.f62396a = this;
            aVar.f62397b = true;
            return aVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    /* renamed from: okio.c$a */
    /* loaded from: classes3.dex */
    public static final class C20176a implements Closeable {

        /* renamed from: a */
        public C20173c f62396a;

        /* renamed from: b */
        public boolean f62397b;

        /* renamed from: d */
        public byte[] f62399d;

        /* renamed from: g */
        private C20201t f62402g;

        /* renamed from: c */
        public long f62398c = -1;

        /* renamed from: e */
        public int f62400e = -1;

        /* renamed from: f */
        public int f62401f = -1;

        /* renamed from: a */
        public final int m7444a() {
            if (this.f62398c != this.f62396a.f62393c) {
                long j = this.f62398c;
                return j == -1 ? m7442a(0L) : m7442a(j + (this.f62401f - this.f62400e));
            }
            throw new IllegalStateException();
        }

        /* renamed from: a */
        public final int m7442a(long j) {
            if (j < -1 || j > this.f62396a.f62393c) {
                throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.f62396a.f62393c)));
            } else if (j == -1 || j == this.f62396a.f62393c) {
                this.f62402g = null;
                this.f62398c = j;
                this.f62399d = null;
                this.f62400e = -1;
                this.f62401f = -1;
                return -1;
            } else {
                long j2 = 0;
                long j3 = this.f62396a.f62393c;
                C20201t tVar = this.f62396a.f62392b;
                C20201t tVar2 = this.f62396a.f62392b;
                C20201t tVar3 = this.f62402g;
                if (tVar3 != null) {
                    long j4 = this.f62398c - (this.f62400e - tVar3.f62463d);
                    if (j4 > j) {
                        tVar2 = this.f62402g;
                        j3 = j4;
                    } else {
                        tVar = this.f62402g;
                        j2 = j4;
                    }
                }
                if (j3 - j > j - j2) {
                    while (j >= (tVar.f62464e - tVar.f62463d) + j2) {
                        j2 += tVar.f62464e - tVar.f62463d;
                        tVar = tVar.f62467h;
                    }
                } else {
                    j2 = j3;
                    tVar = tVar2;
                    while (j2 > j) {
                        tVar = tVar.f62468i;
                        j2 -= tVar.f62464e - tVar.f62463d;
                    }
                }
                if (this.f62397b && tVar.f62465f) {
                    C20201t b = tVar.m7319b();
                    if (this.f62396a.f62392b == tVar) {
                        this.f62396a.f62392b = b;
                    }
                    tVar = tVar.m7321a(b);
                    tVar.f62468i.m7318c();
                }
                this.f62402g = tVar;
                this.f62398c = j;
                this.f62399d = tVar.f62462c;
                this.f62400e = tVar.f62463d + ((int) (j - j2));
                this.f62401f = tVar.f62464e;
                return this.f62401f - this.f62400e;
            }
        }

        /* renamed from: b */
        public final long m7441b(long j) {
            C20173c cVar = this.f62396a;
            if (cVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            } else if (this.f62397b) {
                long j2 = cVar.f62393c;
                if (j <= j2) {
                    if (j >= 0) {
                        long j3 = j2 - j;
                        while (true) {
                            if (j3 <= 0) {
                                break;
                            }
                            C20201t tVar = this.f62396a.f62392b.f62468i;
                            long j4 = tVar.f62464e - tVar.f62463d;
                            if (j4 > j3) {
                                tVar.f62464e = (int) (tVar.f62464e - j3);
                                break;
                            }
                            this.f62396a.f62392b = tVar.m7318c();
                            C20202u.m7315a(tVar);
                            j3 -= j4;
                        }
                        this.f62402g = null;
                        this.f62398c = j;
                        this.f62399d = null;
                        this.f62400e = -1;
                        this.f62401f = -1;
                    } else {
                        throw new IllegalArgumentException("newSize < 0: " + j);
                    }
                } else if (j > j2) {
                    long j5 = j - j2;
                    boolean z = true;
                    while (j5 > 0) {
                        C20201t g = this.f62396a.m7455g(1);
                        int min = (int) Math.min(j5, 8192 - g.f62464e);
                        g.f62464e += min;
                        j5 -= min;
                        if (z) {
                            this.f62402g = g;
                            this.f62398c = j2;
                            this.f62399d = g.f62462c;
                            this.f62400e = g.f62464e - min;
                            this.f62401f = g.f62464e;
                            z = false;
                        }
                    }
                }
                this.f62396a.f62393c = j;
                return j2;
            } else {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
        }

        /* renamed from: a */
        public final long m7443a(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i);
            } else if (i <= 8192) {
                C20173c cVar = this.f62396a;
                if (cVar == null) {
                    throw new IllegalStateException("not attached to a buffer");
                } else if (this.f62397b) {
                    long j = cVar.f62393c;
                    C20201t g = this.f62396a.m7455g(i);
                    int i2 = 8192 - g.f62464e;
                    g.f62464e = 8192;
                    long j2 = i2;
                    this.f62396a.f62393c = j + j2;
                    this.f62402g = g;
                    this.f62398c = j;
                    this.f62399d = g.f62462c;
                    this.f62400e = 8192 - i2;
                    this.f62401f = 8192;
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
            if (this.f62396a != null) {
                this.f62396a = null;
                this.f62402g = null;
                this.f62398c = -1L;
                this.f62399d = null;
                this.f62400e = -1;
                this.f62401f = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }
    }
}
