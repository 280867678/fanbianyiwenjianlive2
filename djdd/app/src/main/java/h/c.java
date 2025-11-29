package h;

import com.ali.auth.third.core.model.Constants;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.duoduo.util.n;
import com.duoduo.util.r;
import com.pgl.sys.ces.out.ISdkLite;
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

/* compiled from: Buffer.java */
/* loaded from: classes.dex */
public final class c implements e, d, Cloneable, ByteChannel {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f12465c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: d  reason: collision with root package name */
    static final int f12466d = 65533;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    u f12467a;

    /* renamed from: b  reason: collision with root package name */
    long f12468b;

    /* compiled from: Buffer.java */
    /* loaded from: classes.dex */
    class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return c.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i2) {
            c.this.writeByte((int) ((byte) i2));
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) {
            c.this.write(bArr, i2, i3);
        }
    }

    /* compiled from: Buffer.java */
    /* loaded from: classes.dex */
    class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.f12468b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.f12468b > 0) {
                return cVar.readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            return c.this.read(bArr, i2, i3);
        }
    }

    /* compiled from: Buffer.java */
    /* renamed from: h.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0340c implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public c f12471a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f12472b;

        /* renamed from: c  reason: collision with root package name */
        private u f12473c;

        /* renamed from: e  reason: collision with root package name */
        public byte[] f12475e;

        /* renamed from: d  reason: collision with root package name */
        public long f12474d = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f12476f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f12477g = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f12471a != null) {
                this.f12471a = null;
                this.f12473c = null;
                this.f12474d = -1L;
                this.f12475e = null;
                this.f12476f = -1;
                this.f12477g = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        public final long d(int i2) {
            if (i2 <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i2);
            } else if (i2 <= 8192) {
                c cVar = this.f12471a;
                if (cVar == null) {
                    throw new IllegalStateException("not attached to a buffer");
                } else if (this.f12472b) {
                    long j2 = cVar.f12468b;
                    u e2 = cVar.e(i2);
                    int i3 = 8192 - e2.f12543c;
                    e2.f12543c = d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE;
                    long j3 = i3;
                    this.f12471a.f12468b = j2 + j3;
                    this.f12473c = e2;
                    this.f12474d = j2;
                    this.f12475e = e2.f12541a;
                    this.f12476f = 8192 - i3;
                    this.f12477g = d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE;
                    return j3;
                } else {
                    throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
                }
            } else {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i2);
            }
        }

        public final long j(long j2) {
            c cVar = this.f12471a;
            if (cVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            } else if (this.f12472b) {
                long j3 = cVar.f12468b;
                if (j2 <= j3) {
                    if (j2 >= 0) {
                        long j4 = j3 - j2;
                        while (true) {
                            if (j4 <= 0) {
                                break;
                            }
                            c cVar2 = this.f12471a;
                            u uVar = cVar2.f12467a.f12547g;
                            int i2 = uVar.f12543c;
                            long j5 = i2 - uVar.f12542b;
                            if (j5 > j4) {
                                uVar.f12543c = (int) (i2 - j4);
                                break;
                            }
                            cVar2.f12467a = uVar.b();
                            v.a(uVar);
                            j4 -= j5;
                        }
                        this.f12473c = null;
                        this.f12474d = j2;
                        this.f12475e = null;
                        this.f12476f = -1;
                        this.f12477g = -1;
                    } else {
                        throw new IllegalArgumentException("newSize < 0: " + j2);
                    }
                } else if (j2 > j3) {
                    long j6 = j2 - j3;
                    boolean z = true;
                    while (j6 > 0) {
                        u e2 = this.f12471a.e(1);
                        int min = (int) Math.min(j6, 8192 - e2.f12543c);
                        e2.f12543c += min;
                        j6 -= min;
                        if (z) {
                            this.f12473c = e2;
                            this.f12474d = j3;
                            this.f12475e = e2.f12541a;
                            int i3 = e2.f12543c;
                            this.f12476f = i3 - min;
                            this.f12477g = i3;
                            z = false;
                        }
                    }
                }
                this.f12471a.f12468b = j2;
                return j3;
            } else {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
        }

        public final int k(long j2) {
            if (j2 >= -1) {
                c cVar = this.f12471a;
                long j3 = cVar.f12468b;
                if (j2 <= j3) {
                    if (j2 == -1 || j2 == j3) {
                        this.f12473c = null;
                        this.f12474d = j2;
                        this.f12475e = null;
                        this.f12476f = -1;
                        this.f12477g = -1;
                        return -1;
                    }
                    long j4 = 0;
                    u uVar = cVar.f12467a;
                    uVar = this.f12473c;
                    if (uVar != null) {
                        long j5 = this.f12474d - (this.f12476f - uVar.f12542b);
                        if (j5 > j2) {
                            j3 = j5;
                            uVar = uVar;
                            uVar = uVar;
                        } else {
                            j4 = j5;
                        }
                    } else {
                        uVar = uVar;
                    }
                    if (j3 - j2 > j2 - j4) {
                        while (true) {
                            int i2 = uVar.f12543c;
                            int i3 = uVar.f12542b;
                            if (j2 < (i2 - i3) + j4) {
                                break;
                            }
                            j4 += i2 - i3;
                            uVar = uVar.f12546f;
                        }
                    } else {
                        j4 = j3;
                        while (j4 > j2) {
                            uVar = uVar.f12547g;
                            j4 -= uVar.f12543c - uVar.f12542b;
                        }
                    }
                    if (this.f12472b && uVar.f12544d) {
                        u d2 = uVar.d();
                        c cVar2 = this.f12471a;
                        if (cVar2.f12467a == uVar) {
                            cVar2.f12467a = d2;
                        }
                        uVar = uVar.a(d2);
                        uVar.f12547g.b();
                    }
                    this.f12473c = uVar;
                    this.f12474d = j2;
                    this.f12475e = uVar.f12541a;
                    this.f12476f = uVar.f12542b + ((int) (j2 - j4));
                    this.f12477g = uVar.f12543c;
                    return this.f12477g - this.f12476f;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j2), Long.valueOf(this.f12471a.f12468b)));
        }

        public final int z() {
            long j2 = this.f12474d;
            if (j2 == this.f12471a.f12468b) {
                throw new IllegalStateException();
            } else if (j2 == -1) {
                return k(0L);
            } else {
                return k(j2 + (this.f12477g - this.f12476f));
            }
        }
    }

    public final long A() {
        return this.f12468b;
    }

    public final f B() {
        long j2 = this.f12468b;
        if (j2 <= 2147483647L) {
            return d((int) j2);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f12468b);
    }

    @Override // h.y
    public z U() {
        return z.NONE;
    }

    @Override // h.e, h.d
    public c a() {
        return this;
    }

    @Override // h.d
    public d b() {
        return this;
    }

    @Override // h.d
    public c c() {
        return this;
    }

    @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // h.d
    public OutputStream d() {
        return new a();
    }

    @Override // h.e
    public f e(long j2) throws EOFException {
        return new f(h(j2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j2 = this.f12468b;
        if (j2 != cVar.f12468b) {
            return false;
        }
        long j3 = 0;
        if (j2 == 0) {
            return true;
        }
        u uVar = this.f12467a;
        u uVar2 = cVar.f12467a;
        int i2 = uVar.f12542b;
        int i3 = uVar2.f12542b;
        while (j3 < this.f12468b) {
            long min = Math.min(uVar.f12543c - i2, uVar2.f12543c - i3);
            int i4 = i3;
            int i5 = i2;
            for (int i6 = 0; i6 < min; i6++) {
                i5++;
                i4++;
                if (uVar.f12541a[i5] != uVar2.f12541a[i4]) {
                    return false;
                }
            }
            if (i5 == uVar.f12543c) {
                uVar = uVar.f12546f;
                i2 = uVar.f12542b;
            } else {
                i2 = i5;
            }
            if (i4 == uVar2.f12543c) {
                uVar2 = uVar2.f12546f;
                i3 = uVar2.f12542b;
            } else {
                i3 = i4;
            }
            j3 += min;
        }
        return true;
    }

    @Override // h.e
    public boolean f() {
        return this.f12468b == 0;
    }

    @Override // h.d, h.x, java.io.Flushable
    public void flush() {
    }

    @Override // h.e
    public boolean g(long j2) {
        return this.f12468b >= j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae A[EDGE_INSN: B:44:0x00ae->B:38:0x00ae ?: BREAK  , SYNTHETIC] */
    @Override // h.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long h() {
        /*
            r17 = this;
            r0 = r17
            long r1 = r0.f12468b
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00b9
            r5 = -7
            r7 = 0
            r8 = r5
            r5 = 0
            r6 = 0
        L_0x0010:
            h.u r10 = r0.f12467a
            byte[] r11 = r10.f12541a
            int r12 = r10.f12542b
            int r13 = r10.f12543c
        L_0x0018:
            if (r12 >= r13) goto L_0x009a
            r15 = r11[r12]
            r14 = 48
            if (r15 < r14) goto L_0x006c
            r1 = 57
            if (r15 > r1) goto L_0x006c
            int r14 = r14 - r15
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 < 0) goto L_0x003f
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 != 0) goto L_0x0038
            long r1 = (long) r14
            int r16 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r16 >= 0) goto L_0x0038
            goto L_0x003f
        L_0x0038:
            r1 = 10
            long r3 = r3 * r1
            long r1 = (long) r14
            long r3 = r3 + r1
            goto L_0x0076
        L_0x003f:
            h.c r1 = new h.c
            r1.<init>()
            h.c r1 = r1.c(r3)
            h.c r1 = r1.writeByte(r15)
            if (r5 != 0) goto L_0x0051
            r1.readByte()
        L_0x0051:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Number too large: "
            r3.append(r4)
            java.lang.String r1 = r1.m()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L_0x006c:
            r1 = 45
            if (r15 != r1) goto L_0x007b
            if (r7 != 0) goto L_0x007b
            r1 = 1
            long r8 = r8 - r1
            r5 = 1
        L_0x0076:
            int r12 = r12 + 1
            int r7 = r7 + 1
            goto L_0x0018
        L_0x007b:
            if (r7 == 0) goto L_0x007f
            r6 = 1
            goto L_0x009a
        L_0x007f:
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
        L_0x009a:
            if (r12 != r13) goto L_0x00a6
            h.u r1 = r10.b()
            r0.f12467a = r1
            h.v.a(r10)
            goto L_0x00a8
        L_0x00a6:
            r10.f12542b = r12
        L_0x00a8:
            if (r6 != 0) goto L_0x00ae
            h.u r1 = r0.f12467a
            if (r1 != 0) goto L_0x0010
        L_0x00ae:
            long r1 = r0.f12468b
            long r6 = (long) r7
            long r1 = r1 - r6
            r0.f12468b = r1
            if (r5 == 0) goto L_0x00b7
            goto L_0x00b8
        L_0x00b7:
            long r3 = -r3
        L_0x00b8:
            return r3
        L_0x00b9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "size == 0"
            r1.<init>(r2)
            goto L_0x00c2
        L_0x00c1:
            throw r1
        L_0x00c2:
            goto L_0x00c1
        */
        throw new UnsupportedOperationException("Method not decompiled: h.c.h():long");
    }

    public int hashCode() {
        u uVar = this.f12467a;
        if (uVar == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = uVar.f12543c;
            for (int i4 = uVar.f12542b; i4 < i3; i4++) {
                i2 = (i2 * 31) + uVar.f12541a[i4];
            }
            uVar = uVar.f12546f;
        } while (uVar != this.f12467a);
        return i2;
    }

    @Override // h.e
    public void i(long j2) throws EOFException {
        if (this.f12468b < j2) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final byte j(long j2) {
        int i2;
        b0.a(this.f12468b, j2, 1L);
        long j3 = this.f12468b;
        if (j3 - j2 > j2) {
            u uVar = this.f12467a;
            while (true) {
                int i3 = uVar.f12543c;
                int i4 = uVar.f12542b;
                long j4 = i3 - i4;
                if (j2 < j4) {
                    return uVar.f12541a[i4 + ((int) j2)];
                }
                j2 -= j4;
                uVar = uVar.f12546f;
            }
        } else {
            long j5 = j2 - j3;
            u uVar2 = this.f12467a;
            do {
                uVar2 = uVar2.f12547g;
                int i5 = uVar2.f12543c;
                i2 = uVar2.f12542b;
                j5 += i5 - i2;
            } while (j5 < 0);
            return uVar2.f12541a[i2 + ((int) j5)];
        }
    }

    @Override // h.e
    public String k() throws EOFException {
        return f(Long.MAX_VALUE);
    }

    @Override // h.e
    public int l() {
        return b0.a(readInt());
    }

    @Override // h.e
    public String m() {
        try {
            return a(this.f12468b, b0.UTF_8);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // h.e
    public short n() {
        return b0.a(readShort());
    }

    @Override // h.e
    public long o() {
        return b0.a(readLong());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5 A[EDGE_INSN: B:42:0x00a5->B:38:0x00a5 ?: BREAK  , SYNTHETIC] */
    @Override // h.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long p() {
        /*
            r15 = this;
            long r0 = r15.f12468b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00ac
            r0 = 0
            r4 = r2
            r1 = 0
        L_0x000b:
            h.u r6 = r15.f12467a
            byte[] r7 = r6.f12541a
            int r8 = r6.f12542b
            int r9 = r6.f12543c
        L_0x0013:
            if (r8 >= r9) goto L_0x0091
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L_0x0022
            r11 = 57
            if (r10 > r11) goto L_0x0022
            int r11 = r10 + (-48)
            goto L_0x003a
        L_0x0022:
            r11 = 97
            if (r10 < r11) goto L_0x002f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L_0x002f
            int r11 = r10 + (-97)
        L_0x002c:
            int r11 = r11 + 10
            goto L_0x003a
        L_0x002f:
            r11 = 65
            if (r10 < r11) goto L_0x0072
            r11 = 70
            if (r10 > r11) goto L_0x0072
            int r11 = r10 + (-65)
            goto L_0x002c
        L_0x003a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L_0x004a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto L_0x0013
        L_0x004a:
            h.c r0 = new h.c
            r0.<init>()
            h.c r0 = r0.b(r4)
            h.c r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.m()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0072:
            if (r1 == 0) goto L_0x0076
            r0 = 1
            goto L_0x0091
        L_0x0076:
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
        L_0x0091:
            if (r8 != r9) goto L_0x009d
            h.u r7 = r6.b()
            r15.f12467a = r7
            h.v.a(r6)
            goto L_0x009f
        L_0x009d:
            r6.f12542b = r8
        L_0x009f:
            if (r0 != 0) goto L_0x00a5
            h.u r6 = r15.f12467a
            if (r6 != 0) goto L_0x000b
        L_0x00a5:
            long r2 = r15.f12468b
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.f12468b = r2
            return r4
        L_0x00ac:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            goto L_0x00b5
        L_0x00b4:
            throw r0
        L_0x00b5:
            goto L_0x00b4
        */
        throw new UnsupportedOperationException("Method not decompiled: h.c.p():long");
    }

    @Override // h.e
    public InputStream q() {
        return new b();
    }

    public final void r() {
        try {
            skip(this.f12468b);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // h.e
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // h.e
    public byte readByte() {
        long j2 = this.f12468b;
        if (j2 != 0) {
            u uVar = this.f12467a;
            int i2 = uVar.f12542b;
            int i3 = uVar.f12543c;
            int i4 = i2 + 1;
            byte b2 = uVar.f12541a[i2];
            this.f12468b = j2 - 1;
            if (i4 == i3) {
                this.f12467a = uVar.b();
                v.a(uVar);
            } else {
                uVar.f12542b = i4;
            }
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // h.e
    public void readFully(byte[] bArr) throws EOFException {
        int i2 = 0;
        while (i2 < bArr.length) {
            int read = read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                i2 += read;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // h.e
    public int readInt() {
        long j2 = this.f12468b;
        if (j2 >= 4) {
            u uVar = this.f12467a;
            int i2 = uVar.f12542b;
            int i3 = uVar.f12543c;
            if (i3 - i2 < 4) {
                return ((readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 24) | ((readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16) | ((readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | (readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            }
            byte[] bArr = uVar.f12541a;
            int i4 = i2 + 1;
            int i5 = i4 + 1;
            int i6 = ((bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 24) | ((bArr[i4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16);
            int i7 = i5 + 1;
            int i8 = i6 | ((bArr[i5] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8);
            int i9 = i7 + 1;
            int i10 = i8 | (bArr[i7] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            this.f12468b = j2 - 4;
            if (i9 == i3) {
                this.f12467a = uVar.b();
                v.a(uVar);
            } else {
                uVar.f12542b = i9;
            }
            return i10;
        }
        throw new IllegalStateException("size < 4: " + this.f12468b);
    }

    @Override // h.e
    public long readLong() {
        long j2 = this.f12468b;
        if (j2 >= 8) {
            u uVar = this.f12467a;
            int i2 = uVar.f12542b;
            int i3 = uVar.f12543c;
            if (i3 - i2 < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = uVar.f12541a;
            int i4 = i2 + 1;
            int i5 = i4 + 1;
            long j3 = (bArr[i4] & 255) << 48;
            int i6 = i5 + 1;
            int i7 = i6 + 1;
            int i8 = i7 + 1;
            int i9 = i8 + 1;
            int i10 = i9 + 1;
            int i11 = i10 + 1;
            long j4 = j3 | ((bArr[i2] & 255) << 56) | ((bArr[i5] & 255) << 40) | ((bArr[i6] & 255) << 32) | ((bArr[i7] & 255) << 24) | ((bArr[i8] & 255) << 16) | ((bArr[i9] & 255) << 8) | (bArr[i10] & 255);
            this.f12468b = j2 - 8;
            if (i11 == i3) {
                this.f12467a = uVar.b();
                v.a(uVar);
            } else {
                uVar.f12542b = i11;
            }
            return j4;
        }
        throw new IllegalStateException("size < 8: " + this.f12468b);
    }

    @Override // h.e
    public short readShort() {
        long j2 = this.f12468b;
        if (j2 >= 2) {
            u uVar = this.f12467a;
            int i2 = uVar.f12542b;
            int i3 = uVar.f12543c;
            if (i3 - i2 < 2) {
                return (short) (((readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | (readByte() & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT));
            }
            byte[] bArr = uVar.f12541a;
            int i4 = i2 + 1;
            int i5 = i4 + 1;
            int i6 = ((bArr[i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | (bArr[i4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            this.f12468b = j2 - 2;
            if (i5 == i3) {
                this.f12467a = uVar.b();
                v.a(uVar);
            } else {
                uVar.f12542b = i5;
            }
            return (short) i6;
        }
        throw new IllegalStateException("size < 2: " + this.f12468b);
    }

    public final long s() {
        long j2 = this.f12468b;
        if (j2 == 0) {
            return 0L;
        }
        u uVar = this.f12467a.f12547g;
        int i2 = uVar.f12543c;
        return (i2 >= 8192 || !uVar.f12545e) ? j2 : j2 - (i2 - uVar.f12542b);
    }

    @Override // h.e
    public void skip(long j2) throws EOFException {
        u uVar;
        while (j2 > 0) {
            if (this.f12467a != null) {
                int min = (int) Math.min(j2, uVar.f12543c - uVar.f12542b);
                long j3 = min;
                this.f12468b -= j3;
                j2 -= j3;
                u uVar2 = this.f12467a;
                uVar2.f12542b += min;
                if (uVar2.f12542b == uVar2.f12543c) {
                    this.f12467a = uVar2.b();
                    v.a(uVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public final f t() {
        return b(n.MD5);
    }

    public String toString() {
        return B().toString();
    }

    public final C0340c u() {
        return a(new C0340c());
    }

    public final C0340c v() {
        return b(new C0340c());
    }

    List<Integer> w() {
        if (this.f12467a == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        u uVar = this.f12467a;
        arrayList.add(Integer.valueOf(uVar.f12543c - uVar.f12542b));
        u uVar2 = this.f12467a;
        while (true) {
            uVar2 = uVar2.f12546f;
            if (uVar2 == this.f12467a) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(uVar2.f12543c - uVar2.f12542b));
        }
    }

    public final f x() {
        return b(n.SHA1);
    }

    public final f y() {
        return b(n.SHA256);
    }

    public final f z() {
        return b(n.SHA512);
    }

    public c clone() {
        c cVar = new c();
        if (this.f12468b == 0) {
            return cVar;
        }
        cVar.f12467a = this.f12467a.c();
        u uVar = cVar.f12467a;
        uVar.f12547g = uVar;
        uVar.f12546f = uVar;
        u uVar2 = this.f12467a;
        while (true) {
            uVar2 = uVar2.f12546f;
            if (uVar2 != this.f12467a) {
                cVar.f12467a.f12547g.a(uVar2.c());
            } else {
                cVar.f12468b = this.f12468b;
                return cVar;
            }
        }
    }

    @Override // h.e
    public String d(long j2) throws EOFException {
        return a(j2, b0.UTF_8);
    }

    @Override // h.e
    public byte[] e() {
        try {
            return h(this.f12468b);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // h.e
    public String f(long j2) throws EOFException {
        if (j2 >= 0) {
            long j3 = Long.MAX_VALUE;
            if (j2 != Long.MAX_VALUE) {
                j3 = j2 + 1;
            }
            long a2 = a((byte) 10, 0L, j3);
            if (a2 != -1) {
                return k(a2);
            }
            if (j3 < A() && j(j3 - 1) == 13 && j(j3) == 10) {
                return k(j3);
            }
            c cVar = new c();
            a(cVar, 0L, Math.min(32L, A()));
            throw new EOFException("\\n not found: limit=" + Math.min(A(), j2) + " content=" + cVar.j().d() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j2);
    }

    @Override // h.e
    @Nullable
    public String g() throws EOFException {
        long a2 = a((byte) 10);
        if (a2 != -1) {
            return k(a2);
        }
        long j2 = this.f12468b;
        if (j2 != 0) {
            return d(j2);
        }
        return null;
    }

    @Override // h.e
    public int i() throws EOFException {
        int i2;
        int i3;
        int i4;
        if (this.f12468b != 0) {
            byte j2 = j(0L);
            if ((j2 & 128) == 0) {
                i4 = j2 & Byte.MAX_VALUE;
                i3 = 1;
                i2 = 0;
            } else if ((j2 & 224) == 192) {
                i4 = j2 & 31;
                i3 = 2;
                i2 = e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE;
            } else if ((j2 & 240) == 224) {
                i4 = j2 & 15;
                i3 = 3;
                i2 = r.MAX_BUFFER_BYTES;
            } else if ((j2 & 248) == 240) {
                i4 = j2 & 7;
                i3 = 4;
                i2 = d.b.a.q.p.z.b.STANDARD_BUFFER_SIZE_BYTES;
            } else {
                skip(1L);
                return f12466d;
            }
            long j3 = i3;
            if (this.f12468b >= j3) {
                for (int i5 = 1; i5 < i3; i5++) {
                    long j4 = i5;
                    byte j5 = j(j4);
                    if ((j5 & 192) == 128) {
                        i4 = (i4 << 6) | (j5 & 63);
                    } else {
                        skip(j4);
                        return f12466d;
                    }
                }
                skip(j3);
                return i4 > 1114111 ? f12466d : ((i4 < 55296 || i4 > 57343) && i4 >= i2) ? i4 : f12466d;
            }
            throw new EOFException("size < " + i3 + ": " + this.f12468b + " (to read code point prefixed 0x" + Integer.toHexString(j2) + ")");
        }
        throw new EOFException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String k(long j2) throws EOFException {
        if (j2 > 0) {
            long j3 = j2 - 1;
            if (j(j3) == 13) {
                String d2 = d(j3);
                skip(2L);
                return d2;
            }
        }
        String d3 = d(j2);
        skip(1L);
        return d3;
    }

    @Override // h.e
    public int read(byte[] bArr, int i2, int i3) {
        b0.a(bArr.length, i2, i3);
        u uVar = this.f12467a;
        if (uVar == null) {
            return -1;
        }
        int min = Math.min(i3, uVar.f12543c - uVar.f12542b);
        System.arraycopy(uVar.f12541a, uVar.f12542b, bArr, i2, min);
        uVar.f12542b += min;
        this.f12468b -= min;
        if (uVar.f12542b == uVar.f12543c) {
            this.f12467a = uVar.b();
            v.a(uVar);
        }
        return min;
    }

    @Override // h.d
    public c writeByte(int i2) {
        u e2 = e(1);
        byte[] bArr = e2.f12541a;
        int i3 = e2.f12543c;
        e2.f12543c = i3 + 1;
        bArr[i3] = (byte) i2;
        this.f12468b++;
        return this;
    }

    @Override // h.d
    public c writeInt(int i2) {
        u e2 = e(4);
        byte[] bArr = e2.f12541a;
        int i3 = e2.f12543c;
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i2 >>> 24) & ISdkLite.REGION_UNSET);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i2 >>> 16) & ISdkLite.REGION_UNSET);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((i2 >>> 8) & ISdkLite.REGION_UNSET);
        bArr[i6] = (byte) (i2 & ISdkLite.REGION_UNSET);
        e2.f12543c = i6 + 1;
        this.f12468b += 4;
        return this;
    }

    @Override // h.d
    public c writeLong(long j2) {
        u e2 = e(8);
        byte[] bArr = e2.f12541a;
        int i2 = e2.f12543c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j2 >>> 56) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j2 >>> 48) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j2 >>> 40) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j2 >>> 32) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j2 >>> 24) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j2 >>> 16) & 255);
        int i9 = i8 + 1;
        bArr[i8] = (byte) ((j2 >>> 8) & 255);
        bArr[i9] = (byte) (j2 & 255);
        e2.f12543c = i9 + 1;
        this.f12468b += 8;
        return this;
    }

    @Override // h.d
    public c writeShort(int i2) {
        u e2 = e(2);
        byte[] bArr = e2.f12541a;
        int i3 = e2.f12543c;
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i2 >>> 8) & ISdkLite.REGION_UNSET);
        bArr[i4] = (byte) (i2 & ISdkLite.REGION_UNSET);
        e2.f12543c = i4 + 1;
        this.f12468b += 2;
        return this;
    }

    public final c b(OutputStream outputStream) throws IOException {
        return a(outputStream, this.f12468b);
    }

    public final f d(f fVar) {
        return a(n.HmacSHA1, fVar);
    }

    @Override // h.d
    public c write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // h.d
    public c b(int i2) {
        return writeInt(b0.a(i2));
    }

    @Override // h.d
    public c c(int i2) {
        return writeShort((int) b0.a((short) i2));
    }

    public final f d(int i2) {
        if (i2 == 0) {
            return f.EMPTY;
        }
        return new w(this, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u e(int i2) {
        if (i2 < 1 || i2 > 8192) {
            throw new IllegalArgumentException();
        }
        u uVar = this.f12467a;
        if (uVar == null) {
            this.f12467a = v.a();
            u uVar2 = this.f12467a;
            uVar2.f12547g = uVar2;
            uVar2.f12546f = uVar2;
            return uVar2;
        }
        u uVar3 = uVar.f12547g;
        return (uVar3.f12543c + i2 > 8192 || !uVar3.f12545e) ? uVar3.a(v.a()) : uVar3;
    }

    @Override // h.d
    public c b(long j2) {
        if (j2 == 0) {
            return writeByte(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j2)) / 4) + 1;
        u e2 = e(numberOfTrailingZeros);
        byte[] bArr = e2.f12541a;
        int i2 = e2.f12543c;
        for (int i3 = (i2 + numberOfTrailingZeros) - 1; i3 >= i2; i3--) {
            bArr[i3] = f12465c[(int) (15 & j2)];
            j2 >>>= 4;
        }
        e2.f12543c += numberOfTrailingZeros;
        this.f12468b += numberOfTrailingZeros;
        return this;
    }

    @Override // h.d
    public c c(long j2) {
        if (j2 == 0) {
            return writeByte(48);
        }
        boolean z = false;
        int i2 = 1;
        if (j2 < 0) {
            j2 = -j2;
            if (j2 < 0) {
                return a("-9223372036854775808");
            }
            z = true;
        }
        if (j2 >= 100000000) {
            i2 = j2 < 1000000000000L ? j2 < 10000000000L ? j2 < 1000000000 ? 9 : 10 : j2 < 100000000000L ? 11 : 12 : j2 < 1000000000000000L ? j2 < 10000000000000L ? 13 : j2 < 100000000000000L ? 14 : 15 : j2 < 100000000000000000L ? j2 < 10000000000000000L ? 16 : 17 : j2 < 1000000000000000000L ? 18 : 19;
        } else if (j2 >= Constants.mBusyControlThreshold) {
            i2 = j2 < 1000000 ? j2 < 100000 ? 5 : 6 : j2 < 10000000 ? 7 : 8;
        } else if (j2 >= 100) {
            i2 = j2 < 1000 ? 3 : 4;
        } else if (j2 >= 10) {
            i2 = 2;
        }
        if (z) {
            i2++;
        }
        u e2 = e(i2);
        byte[] bArr = e2.f12541a;
        int i3 = e2.f12543c + i2;
        while (j2 != 0) {
            i3--;
            bArr[i3] = f12465c[(int) (j2 % 10)];
            j2 /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        e2.f12543c += i2;
        this.f12468b += i2;
        return this;
    }

    @Override // h.d
    public c write(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            long j2 = i3;
            b0.a(bArr.length, i2, j2);
            int i4 = i3 + i2;
            while (i2 < i4) {
                u e2 = e(1);
                int min = Math.min(i4 - i2, 8192 - e2.f12543c);
                System.arraycopy(bArr, i2, e2.f12541a, e2.f12543c, min);
                i2 += min;
                e2.f12543c += min;
            }
            this.f12468b += j2;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public final c a(OutputStream outputStream) throws IOException {
        return a(outputStream, 0L, this.f12468b);
    }

    public final c a(OutputStream outputStream, long j2, long j3) throws IOException {
        int i2;
        if (outputStream != null) {
            b0.a(this.f12468b, j2, j3);
            if (j3 == 0) {
                return this;
            }
            u uVar = this.f12467a;
            while (true) {
                int i3 = uVar.f12543c;
                int i4 = uVar.f12542b;
                if (j2 >= i3 - i4) {
                    j2 -= i3 - i4;
                    uVar = uVar.f12546f;
                }
            }
            while (j3 > 0) {
                int min = (int) Math.min(uVar.f12543c - i2, j3);
                outputStream.write(uVar.f12541a, (int) (uVar.f12542b + j2), min);
                j3 -= min;
                uVar = uVar.f12546f;
                j2 = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // h.e
    public f j() {
        return new f(e());
    }

    public final f e(f fVar) {
        return a(n.HmacSHA256, fVar);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        u uVar = this.f12467a;
        if (uVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), uVar.f12543c - uVar.f12542b);
        byteBuffer.put(uVar.f12541a, uVar.f12542b, min);
        uVar.f12542b += min;
        this.f12468b -= min;
        if (uVar.f12542b == uVar.f12543c) {
            this.f12467a = uVar.b();
            v.a(uVar);
        }
        return min;
    }

    public final f f(f fVar) {
        return a(n.HmacSHA512, fVar);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i2 = remaining;
            while (i2 > 0) {
                u e2 = e(1);
                int min = Math.min(i2, 8192 - e2.f12543c);
                byteBuffer.get(e2.f12541a, e2.f12543c, min);
                i2 -= min;
                e2.f12543c += min;
            }
            this.f12468b += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // h.x
    public void b(c cVar, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (cVar != this) {
            b0.a(cVar.f12468b, 0L, j2);
            while (j2 > 0) {
                u uVar = cVar.f12467a;
                if (j2 < uVar.f12543c - uVar.f12542b) {
                    u uVar2 = this.f12467a;
                    u uVar3 = uVar2 != null ? uVar2.f12547g : null;
                    if (uVar3 != null && uVar3.f12545e) {
                        if ((uVar3.f12543c + j2) - (uVar3.f12544d ? 0 : uVar3.f12542b) <= 8192) {
                            cVar.f12467a.a(uVar3, (int) j2);
                            cVar.f12468b -= j2;
                            this.f12468b += j2;
                            return;
                        }
                    }
                    cVar.f12467a = cVar.f12467a.a((int) j2);
                }
                u uVar4 = cVar.f12467a;
                long j3 = uVar4.f12543c - uVar4.f12542b;
                cVar.f12467a = uVar4.b();
                u uVar5 = this.f12467a;
                if (uVar5 == null) {
                    this.f12467a = uVar4;
                    u uVar6 = this.f12467a;
                    uVar6.f12547g = uVar6;
                    uVar6.f12546f = uVar6;
                } else {
                    uVar5.f12547g.a(uVar4).a();
                }
                cVar.f12468b -= j3;
                this.f12468b += j3;
                j2 -= j3;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    @Override // h.y
    public long c(c cVar, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j2 >= 0) {
            long j3 = this.f12468b;
            if (j3 == 0) {
                return -1L;
            }
            if (j2 > j3) {
                j2 = j3;
            }
            cVar.b(this, j2);
            return j2;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }
    }

    public final c a(c cVar, long j2, long j3) {
        if (cVar != null) {
            b0.a(this.f12468b, j2, j3);
            if (j3 == 0) {
                return this;
            }
            cVar.f12468b += j3;
            u uVar = this.f12467a;
            while (true) {
                int i2 = uVar.f12543c;
                int i3 = uVar.f12542b;
                if (j2 >= i2 - i3) {
                    j2 -= i2 - i3;
                    uVar = uVar.f12546f;
                }
            }
            while (j3 > 0) {
                u c2 = uVar.c();
                c2.f12542b = (int) (c2.f12542b + j2);
                c2.f12543c = Math.min(c2.f12542b + ((int) j3), c2.f12543c);
                u uVar2 = cVar.f12467a;
                if (uVar2 == null) {
                    c2.f12547g = c2;
                    c2.f12546f = c2;
                    cVar.f12467a = c2;
                } else {
                    uVar2.f12547g.a(c2);
                }
                j3 -= c2.f12543c - c2.f12542b;
                uVar = uVar.f12546f;
                j2 = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // h.e
    public byte[] h(long j2) throws EOFException {
        b0.a(this.f12468b, 0L, j2);
        if (j2 <= 2147483647L) {
            byte[] bArr = new byte[(int) j2];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
    }

    @Override // h.e
    public long c(f fVar) {
        return b(fVar, 0L);
    }

    public final c a(OutputStream outputStream, long j2) throws IOException {
        if (outputStream != null) {
            b0.a(this.f12468b, 0L, j2);
            u uVar = this.f12467a;
            while (j2 > 0) {
                int min = (int) Math.min(j2, uVar.f12543c - uVar.f12542b);
                outputStream.write(uVar.f12541a, uVar.f12542b, min);
                uVar.f12542b += min;
                long j3 = min;
                this.f12468b -= j3;
                j2 -= j3;
                if (uVar.f12542b == uVar.f12543c) {
                    u b2 = uVar.b();
                    this.f12467a = b2;
                    v.a(uVar);
                    uVar = b2;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // h.e
    public long b(f fVar) throws IOException {
        return a(fVar, 0L);
    }

    @Override // h.e
    public long b(f fVar, long j2) {
        int i2;
        int i3;
        long j3 = 0;
        if (j2 >= 0) {
            u uVar = this.f12467a;
            if (uVar == null) {
                return -1L;
            }
            j3 = this.f12468b;
            if (j3 - j2 >= j2) {
                while (true) {
                    j3 = (uVar.f12543c - uVar.f12542b) + j3;
                    if (j3 >= j2) {
                        break;
                    }
                    uVar = uVar.f12546f;
                }
            } else {
                while (j3 > j2) {
                    uVar = uVar.f12547g;
                    j3 -= uVar.f12543c - uVar.f12542b;
                }
            }
            if (fVar.j() == 2) {
                byte a2 = fVar.a(0);
                byte a3 = fVar.a(1);
                while (j3 < this.f12468b) {
                    byte[] bArr = uVar.f12541a;
                    i2 = (int) ((uVar.f12542b + j2) - j3);
                    int i4 = uVar.f12543c;
                    while (i2 < i4) {
                        byte b2 = bArr[i2];
                        if (b2 == a2 || b2 == a3) {
                            i3 = uVar.f12542b;
                            return (i2 - i3) + j3;
                        }
                        i2++;
                    }
                    j2 = (uVar.f12543c - uVar.f12542b) + j3;
                    uVar = uVar.f12546f;
                    j3 = j2;
                }
                return -1L;
            }
            byte[] e2 = fVar.e();
            while (j3 < this.f12468b) {
                byte[] bArr2 = uVar.f12541a;
                i2 = (int) ((uVar.f12542b + j2) - j3);
                int i5 = uVar.f12543c;
                while (i2 < i5) {
                    byte b3 = bArr2[i2];
                    for (byte b4 : e2) {
                        if (b3 == b4) {
                            i3 = uVar.f12542b;
                            return (i2 - i3) + j3;
                        }
                    }
                    i2++;
                }
                j2 = (uVar.f12543c - uVar.f12542b) + j3;
                uVar = uVar.f12546f;
                j3 = j2;
            }
            return -1L;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    public final c a(InputStream inputStream) throws IOException {
        a(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    public final c a(InputStream inputStream, long j2) throws IOException {
        if (j2 >= 0) {
            a(inputStream, j2, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j2);
    }

    private void a(InputStream inputStream, long j2, boolean z) throws IOException {
        if (inputStream != null) {
            while (true) {
                if (j2 > 0 || z) {
                    u e2 = e(1);
                    int read = inputStream.read(e2.f12541a, e2.f12543c, (int) Math.min(j2, 8192 - e2.f12543c));
                    if (read != -1) {
                        e2.f12543c += read;
                        long j3 = read;
                        this.f12468b += j3;
                        j2 -= j3;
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

    @Override // h.e
    public int a(q qVar) {
        int a2 = a(qVar, false);
        if (a2 == -1) {
            return -1;
        }
        try {
            skip(qVar.f12519a[a2].j());
            return a2;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(h.q r18, boolean r19) {
        /*
            r17 = this;
            r0 = r18
            r1 = r17
            h.u r2 = r1.f12467a
            r3 = -2
            if (r2 != 0) goto L_0x0013
            if (r19 == 0) goto L_0x000c
            return r3
        L_0x000c:
            h.f r2 = h.f.EMPTY
            int r0 = r0.indexOf(r2)
            return r0
        L_0x0013:
            byte[] r4 = r2.f12541a
            int r5 = r2.f12542b
            int r6 = r2.f12543c
            int[] r0 = r0.f12520b
            r7 = 0
            r8 = -1
            r9 = r5
            r11 = r6
            r10 = -1
            r5 = r2
            r6 = r4
            r4 = 0
        L_0x0023:
            int r12 = r4 + 1
            r4 = r0[r4]
            int r13 = r12 + 1
            r12 = r0[r12]
            if (r12 == r8) goto L_0x002e
            r10 = r12
        L_0x002e:
            if (r5 != 0) goto L_0x0031
            goto L_0x0058
        L_0x0031:
            r12 = 0
            if (r4 >= 0) goto L_0x006c
            int r4 = r4 * (-1)
            int r14 = r13 + r4
        L_0x0038:
            int r4 = r9 + 1
            r9 = r6[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r15 = r13 + 1
            r13 = r0[r13]
            if (r9 == r13) goto L_0x0045
            return r10
        L_0x0045:
            if (r15 != r14) goto L_0x0049
            r9 = 1
            goto L_0x004a
        L_0x0049:
            r9 = 0
        L_0x004a:
            if (r4 != r11) goto L_0x0064
            h.u r4 = r5.f12546f
            int r5 = r4.f12542b
            byte[] r6 = r4.f12541a
            int r11 = r4.f12543c
            if (r4 != r2) goto L_0x005f
            if (r9 != 0) goto L_0x005c
        L_0x0058:
            if (r19 == 0) goto L_0x005b
            return r3
        L_0x005b:
            return r10
        L_0x005c:
            r4 = r5
            r5 = r12
            goto L_0x0064
        L_0x005f:
            r16 = r5
            r5 = r4
            r4 = r16
        L_0x0064:
            if (r9 == 0) goto L_0x0069
            r9 = r0[r15]
            goto L_0x0091
        L_0x0069:
            r9 = r4
            r13 = r15
            goto L_0x0038
        L_0x006c:
            int r14 = r9 + 1
            r9 = r6[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r15 = r13 + r4
        L_0x0074:
            if (r13 != r15) goto L_0x0077
            return r10
        L_0x0077:
            r3 = r0[r13]
            if (r9 != r3) goto L_0x0099
            int r13 = r13 + r4
            r9 = r0[r13]
            if (r14 != r11) goto L_0x0090
            h.u r3 = r5.f12546f
            int r4 = r3.f12542b
            byte[] r5 = r3.f12541a
            int r6 = r3.f12543c
            r11 = r6
            r6 = r5
            if (r3 != r2) goto L_0x008e
            r5 = r12
            goto L_0x0091
        L_0x008e:
            r5 = r3
            goto L_0x0091
        L_0x0090:
            r4 = r14
        L_0x0091:
            if (r9 < 0) goto L_0x0094
            return r9
        L_0x0094:
            int r3 = -r9
            r9 = r4
            r4 = r3
            r3 = -2
            goto L_0x0023
        L_0x0099:
            int r13 = r13 + 1
            r3 = -2
            goto L_0x0074
        */
        throw new UnsupportedOperationException("Method not decompiled: h.c.a(h.q, boolean):int");
    }

    private f b(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            if (this.f12467a != null) {
                instance.update(this.f12467a.f12541a, this.f12467a.f12542b, this.f12467a.f12543c - this.f12467a.f12542b);
                u uVar = this.f12467a;
                while (true) {
                    uVar = uVar.f12546f;
                    if (uVar == this.f12467a) {
                        break;
                    }
                    instance.update(uVar.f12541a, uVar.f12542b, uVar.f12543c - uVar.f12542b);
                }
            }
            return f.e(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final C0340c b(C0340c cVar) {
        if (cVar.f12471a == null) {
            cVar.f12471a = this;
            cVar.f12472b = false;
            return cVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }

    @Override // h.e
    public void a(c cVar, long j2) throws EOFException {
        long j3 = this.f12468b;
        if (j3 >= j2) {
            cVar.b(this, j2);
        } else {
            cVar.b(this, j3);
            throw new EOFException();
        }
    }

    @Override // h.e
    public long a(x xVar) throws IOException {
        long j2 = this.f12468b;
        if (j2 > 0) {
            xVar.b(this, j2);
        }
        return j2;
    }

    @Override // h.e
    public String a(Charset charset) {
        try {
            return a(this.f12468b, charset);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // h.e
    public String a(long j2, Charset charset) throws EOFException {
        b0.a(this.f12468b, 0L, j2);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        } else if (j2 == 0) {
            return "";
        } else {
            u uVar = this.f12467a;
            int i2 = uVar.f12542b;
            if (i2 + j2 > uVar.f12543c) {
                return new String(h(j2), charset);
            }
            String str = new String(uVar.f12541a, i2, (int) j2, charset);
            uVar.f12542b = (int) (uVar.f12542b + j2);
            this.f12468b -= j2;
            if (uVar.f12542b == uVar.f12543c) {
                this.f12467a = uVar.b();
                v.a(uVar);
            }
            return str;
        }
    }

    @Override // h.d
    public c a(f fVar) {
        if (fVar != null) {
            fVar.a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // h.d
    public c a(String str) {
        return a(str, 0, str.length());
    }

    @Override // h.d
    public c a(String str, int i2, int i3) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i2 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i2);
        } else if (i3 < i2) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i3 + " < " + i2);
        } else if (i3 <= str.length()) {
            while (i2 < i3) {
                char charAt = str.charAt(i2);
                if (charAt < 128) {
                    u e2 = e(1);
                    byte[] bArr = e2.f12541a;
                    int i4 = e2.f12543c - i2;
                    int min = Math.min(i3, 8192 - i4);
                    int i5 = i2 + 1;
                    bArr[i2 + i4] = (byte) charAt;
                    while (i5 < min) {
                        char charAt2 = str.charAt(i5);
                        if (charAt2 >= 128) {
                            break;
                        }
                        i5++;
                        bArr[i5 + i4] = (byte) charAt2;
                    }
                    int i6 = e2.f12543c;
                    int i7 = (i4 + i5) - i6;
                    e2.f12543c = i6 + i7;
                    this.f12468b += i7;
                    i2 = i5;
                } else {
                    if (charAt < 2048) {
                        writeByte((charAt >> 6) | 192);
                        writeByte((charAt & '?') | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                    } else if (charAt < 55296 || charAt > 57343) {
                        writeByte((charAt >> '\f') | 224);
                        writeByte(((charAt >> 6) & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                        writeByte((charAt & '?') | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                    } else {
                        int i8 = i2 + 1;
                        char charAt3 = i8 < i3 ? str.charAt(i8) : (char) 0;
                        if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            writeByte(63);
                            i2 = i8;
                        } else {
                            int i9 = (((charAt & 10239) << 10) | (9215 & charAt3)) + d.b.a.q.p.z.b.STANDARD_BUFFER_SIZE_BYTES;
                            writeByte((i9 >> 18) | 240);
                            writeByte(((i9 >> 12) & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                            writeByte(((i9 >> 6) & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                            writeByte((i9 & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                            i2 += 2;
                        }
                    }
                    i2++;
                }
            }
            return this;
        } else {
            throw new IllegalArgumentException("endIndex > string.length: " + i3 + " > " + str.length());
        }
    }

    @Override // h.d
    public c a(int i2) {
        if (i2 < 128) {
            writeByte(i2);
        } else if (i2 < 2048) {
            writeByte((i2 >> 6) | 192);
            writeByte((i2 & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
        } else if (i2 < 65536) {
            if (i2 < 55296 || i2 > 57343) {
                writeByte((i2 >> 12) | 224);
                writeByte(((i2 >> 6) & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                writeByte((i2 & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
            } else {
                writeByte(63);
            }
        } else if (i2 <= 1114111) {
            writeByte((i2 >> 18) | 240);
            writeByte(((i2 >> 12) & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
            writeByte(((i2 >> 6) & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
            writeByte((i2 & 63) | e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i2));
        }
        return this;
    }

    @Override // h.d
    public c a(String str, Charset charset) {
        return a(str, 0, str.length(), charset);
    }

    @Override // h.d
    public c a(String str, int i2, int i3, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i2 < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i2);
        } else if (i3 < i2) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i3 + " < " + i2);
        } else if (i3 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i3 + " > " + str.length());
        } else if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (charset.equals(b0.UTF_8)) {
            return a(str, i2, i3);
        } else {
            byte[] bytes = str.substring(i2, i3).getBytes(charset);
            return write(bytes, 0, bytes.length);
        }
    }

    @Override // h.d
    public long a(y yVar) throws IOException {
        if (yVar != null) {
            long j2 = 0;
            while (true) {
                long c2 = yVar.c(this, 8192L);
                if (c2 == -1) {
                    return j2;
                }
                j2 += c2;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // h.d
    public d a(y yVar, long j2) throws IOException {
        while (j2 > 0) {
            long c2 = yVar.c(this, j2);
            if (c2 != -1) {
                j2 -= c2;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    @Override // h.d
    public c a(long j2) {
        return writeLong(b0.a(j2));
    }

    @Override // h.e
    public long a(byte b2) {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    @Override // h.e
    public long a(byte b2, long j2) {
        return a(b2, j2, Long.MAX_VALUE);
    }

    @Override // h.e
    public long a(byte b2, long j2, long j3) {
        u uVar;
        long j4 = 0;
        if (j2 < 0 || j3 < j2) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f12468b), Long.valueOf(j2), Long.valueOf(j3)));
        }
        long j5 = this.f12468b;
        if (j3 <= j5) {
            j5 = j3;
        }
        if (j2 == j5 || (uVar = this.f12467a) == null) {
            return -1L;
        }
        j4 = this.f12468b;
        if (j4 - j2 >= j2) {
            while (true) {
                j4 = (uVar.f12543c - uVar.f12542b) + j4;
                if (j4 >= j2) {
                    break;
                }
                uVar = uVar.f12546f;
            }
        } else {
            while (j4 > j2) {
                uVar = uVar.f12547g;
                j4 -= uVar.f12543c - uVar.f12542b;
            }
        }
        long j6 = j2;
        while (j4 < j5) {
            byte[] bArr = uVar.f12541a;
            int min = (int) Math.min(uVar.f12543c, (uVar.f12542b + j5) - j4);
            for (int i2 = (int) ((uVar.f12542b + j6) - j4); i2 < min; i2++) {
                if (bArr[i2] == b2) {
                    return (i2 - uVar.f12542b) + j4;
                }
            }
            j6 = (uVar.f12543c - uVar.f12542b) + j4;
            uVar = uVar.f12546f;
            j4 = j6;
        }
        return -1L;
    }

    @Override // h.e
    public long a(f fVar, long j2) throws IOException {
        if (fVar.j() != 0) {
            long j3 = 0;
            if (j2 >= 0) {
                u uVar = this.f12467a;
                long j4 = -1;
                if (uVar == null) {
                    return -1L;
                }
                j3 = this.f12468b;
                if (j3 - j2 >= j2) {
                    while (true) {
                        j3 = (uVar.f12543c - uVar.f12542b) + j3;
                        if (j3 >= j2) {
                            break;
                        }
                        uVar = uVar.f12546f;
                    }
                } else {
                    while (j3 > j2) {
                        uVar = uVar.f12547g;
                        j3 -= uVar.f12543c - uVar.f12542b;
                    }
                }
                byte a2 = fVar.a(0);
                int j5 = fVar.j();
                long j6 = 1 + (this.f12468b - j5);
                long j7 = j2;
                while (j3 < j6) {
                    byte[] bArr = uVar.f12541a;
                    int min = (int) Math.min(uVar.f12543c, (uVar.f12542b + j6) - j3);
                    for (int i2 = (int) ((uVar.f12542b + j7) - j3); i2 < min; i2++) {
                        if (bArr[i2] == a2) {
                            bArr = bArr;
                            uVar = uVar;
                            if (a(uVar, i2 + 1, fVar, 1, j5)) {
                                return (i2 - uVar.f12542b) + j3;
                            }
                        } else {
                            bArr = bArr;
                            uVar = uVar;
                        }
                    }
                    j7 = (uVar.f12543c - uVar.f12542b) + j3;
                    uVar = uVar.f12546f;
                    j4 = -1;
                    j3 = j7;
                }
                return j4;
            }
            throw new IllegalArgumentException("fromIndex < 0");
        }
        throw new IllegalArgumentException("bytes is empty");
    }

    @Override // h.e
    public boolean a(long j2, f fVar) {
        return a(j2, fVar, 0, fVar.j());
    }

    @Override // h.e
    public boolean a(long j2, f fVar, int i2, int i3) {
        if (j2 < 0 || i2 < 0 || i3 < 0 || this.f12468b - j2 < i3 || fVar.j() - i2 < i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (j(i4 + j2) != fVar.a(i2 + i4)) {
                return false;
            }
        }
        return true;
    }

    private boolean a(u uVar, int i2, f fVar, int i3, int i4) {
        int i5 = uVar.f12543c;
        byte[] bArr = uVar.f12541a;
        while (i3 < i4) {
            if (i2 == i5) {
                uVar = uVar.f12546f;
                byte[] bArr2 = uVar.f12541a;
                bArr = bArr2;
                i2 = uVar.f12542b;
                i5 = uVar.f12543c;
            }
            if (bArr[i2] != fVar.a(i3)) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    private f a(String str, f fVar) {
        try {
            Mac instance = Mac.getInstance(str);
            instance.init(new SecretKeySpec(fVar.m(), str));
            if (this.f12467a != null) {
                instance.update(this.f12467a.f12541a, this.f12467a.f12542b, this.f12467a.f12543c - this.f12467a.f12542b);
                u uVar = this.f12467a;
                while (true) {
                    uVar = uVar.f12546f;
                    if (uVar == this.f12467a) {
                        break;
                    }
                    instance.update(uVar.f12541a, uVar.f12542b, uVar.f12543c - uVar.f12542b);
                }
            }
            return f.e(instance.doFinal());
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException(e2);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final C0340c a(C0340c cVar) {
        if (cVar.f12471a == null) {
            cVar.f12471a = this;
            cVar.f12472b = true;
            return cVar;
        }
        throw new IllegalStateException("already attached to a buffer");
    }
}
