package okio;

import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {

    /* renamed from: a */
    public static final byte[] f42173a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: b */
    public Segment f42174b;

    /* renamed from: c */
    public long f42175c;

    @Override // okio.BufferedSource
    /* renamed from: c */
    public boolean mo2471c(long j) {
        return this.f42175c >= j;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        long j = this.f42175c;
        if (j != buffer.f42175c) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        Segment segment = this.f42174b;
        Segment segment2 = buffer.f42174b;
        int i = segment.f42244b;
        int i2 = segment2.f42244b;
        while (j2 < this.f42175c) {
            long min = Math.min(segment.f42245c - i, segment2.f42245c - i2);
            int i3 = i2;
            int i4 = i;
            for (int i5 = 0; i5 < min; i5++) {
                i4++;
                i3++;
                if (segment.f42243a[i4] != segment2.f42243a[i3]) {
                    return false;
                }
            }
            if (i4 == segment.f42245c) {
                segment = segment.f42248f;
                i = segment.f42244b;
            } else {
                i = i4;
            }
            if (i3 == segment2.f42245c) {
                segment2 = segment2.f42248f;
                i2 = segment2.f42244b;
            } else {
                i2 = i3;
            }
            j2 += min;
        }
        return true;
    }

    @Override // okio.BufferedSource
    /* renamed from: f */
    public String mo2470f(long j) throws EOFException {
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            long a = m2552a((byte) 10, 0L, j2);
            if (a != -1) {
                return m2533j(a);
            }
            if (j2 < size() && m2550a(j2 - 1) == 13 && m2550a(j2) == 10) {
                return m2533j(j2);
            }
            Buffer buffer = new Buffer();
            m2544a(buffer, 0L, Math.min(32L, size()));
            throw new EOFException("\\n not found: limit=" + Math.min(size(), j) + " content=" + buffer.m2536e().mo2439d() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.BufferedSource
    /* renamed from: g */
    public byte[] mo2469g(long j) throws EOFException {
        Util.m2416a(this.f42175c, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // okio.BufferedSource
    /* renamed from: h */
    public void mo2468h(long j) throws EOFException {
        if (this.f42175c < j) {
            throw new EOFException();
        }
    }

    public int hashCode() {
        Segment segment = this.f42174b;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.f42245c;
            for (int i3 = segment.f42244b; i3 < i2; i3++) {
                i = (i * 31) + segment.f42243a[i3];
            }
            segment = segment.f42248f;
        } while (segment != this.f42174b);
        return i;
    }

    @Override // okio.BufferedSource
    /* renamed from: i */
    public ByteString mo2467i(long j) throws EOFException {
        return new ByteString(mo2469g(j));
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* renamed from: j */
    public String m2533j(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (m2550a(j2) == 13) {
                String b = m2541b(j2);
                skip(2L);
                return b;
            }
        }
        String b2 = m2541b(j);
        skip(1L);
        return b2;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    /* renamed from: k */
    public Buffer mo2466k() {
        return this;
    }

    /* renamed from: k */
    public Buffer m2532k(long j) {
        Segment c = m2539c(8);
        byte[] bArr = c.f42243a;
        int i = c.f42245c;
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
        c.f42245c = i8 + 1;
        this.f42175c += 8;
        return this;
    }

    @Override // okio.Source
    /* renamed from: l */
    public Timeout mo2428l() {
        return Timeout.f42254a;
    }

    @Override // okio.BufferedSource
    /* renamed from: m */
    public Buffer mo2465m() {
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: n */
    public BufferedSink mo2479n() {
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: o */
    public Buffer mo2478o() {
        return this;
    }

    @Override // okio.BufferedSource
    /* renamed from: p */
    public String mo2464p() throws EOFException {
        return mo2470f(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: q */
    public short mo2463q() {
        return Util.m2414a(readShort());
    }

    @Override // okio.BufferedSource
    /* renamed from: r */
    public byte[] mo2462r() {
        try {
            return mo2469g(this.f42175c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        Segment segment = this.f42174b;
        if (segment == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), segment.f42245c - segment.f42244b);
        byteBuffer.put(segment.f42243a, segment.f42244b, min);
        segment.f42244b += min;
        this.f42175c -= min;
        if (segment.f42244b == segment.f42245c) {
            this.f42174b = segment.m2451b();
            SegmentPool.m2447a(segment);
        }
        return min;
    }

    @Override // okio.BufferedSource
    public byte readByte() {
        long j = this.f42175c;
        if (j != 0) {
            Segment segment = this.f42174b;
            int i = segment.f42244b;
            int i2 = segment.f42245c;
            int i3 = i + 1;
            byte b = segment.f42243a[i];
            this.f42175c = j - 1;
            if (i3 == i2) {
                this.f42174b = segment.m2451b();
                SegmentPool.m2447a(segment);
            } else {
                segment.f42244b = i3;
            }
            return b;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int a = m2542a(bArr, i, bArr.length - i);
            if (a != -1) {
                i += a;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.BufferedSource
    public int readInt() {
        long j = this.f42175c;
        if (j >= 4) {
            Segment segment = this.f42174b;
            int i = segment.f42244b;
            int i2 = segment.f42245c;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = segment.f42243a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            this.f42175c = j - 4;
            if (i8 == i2) {
                this.f42174b = segment.m2451b();
                SegmentPool.m2447a(segment);
            } else {
                segment.f42244b = i8;
            }
            return i9;
        }
        throw new IllegalStateException("size < 4: " + this.f42175c);
    }

    @Override // okio.BufferedSource
    public long readLong() {
        long j = this.f42175c;
        if (j >= 8) {
            Segment segment = this.f42174b;
            int i = segment.f42244b;
            int i2 = segment.f42245c;
            if (i2 - i < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = segment.f42243a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            long j2 = (bArr[i3] & 255) << 48;
            int i5 = i4 + 1;
            int i6 = i5 + 1;
            int i7 = i6 + 1;
            int i8 = i7 + 1;
            int i9 = i8 + 1;
            int i10 = i9 + 1;
            long j3 = j2 | ((bArr[i] & 255) << 56) | ((bArr[i4] & 255) << 40) | ((bArr[i5] & 255) << 32) | ((bArr[i6] & 255) << 24) | ((bArr[i7] & 255) << 16) | ((bArr[i8] & 255) << 8) | (bArr[i9] & 255);
            this.f42175c = j - 8;
            if (i10 == i2) {
                this.f42174b = segment.m2451b();
                SegmentPool.m2447a(segment);
            } else {
                segment.f42244b = i10;
            }
            return j3;
        }
        throw new IllegalStateException("size < 8: " + this.f42175c);
    }

    @Override // okio.BufferedSource
    public short readShort() {
        long j = this.f42175c;
        if (j >= 2) {
            Segment segment = this.f42174b;
            int i = segment.f42244b;
            int i2 = segment.f42245c;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = segment.f42243a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            this.f42175c = j - 2;
            if (i4 == i2) {
                this.f42174b = segment.m2451b();
                SegmentPool.m2447a(segment);
            } else {
                segment.f42244b = i4;
            }
            return (short) i5;
        }
        throw new IllegalStateException("size < 2: " + this.f42175c);
    }

    @Override // okio.BufferedSource
    /* renamed from: s */
    public boolean mo2461s() {
        return this.f42175c == 0;
    }

    public final long size() {
        return this.f42175c;
    }

    @Override // okio.BufferedSource
    public void skip(long j) throws EOFException {
        Segment segment;
        while (j > 0) {
            if (this.f42174b != null) {
                int min = (int) Math.min(j, segment.f42245c - segment.f42244b);
                long j2 = min;
                this.f42175c -= j2;
                j -= j2;
                Segment segment2 = this.f42174b;
                segment2.f42244b += min;
                if (segment2.f42244b == segment2.f42245c) {
                    this.f42174b = segment2.m2451b();
                    SegmentPool.m2447a(segment2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac A[EDGE_INSN: B:43:0x00ac->B:37:0x00ac ?: BREAK  , SYNTHETIC] */
    @Override // okio.BufferedSource
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo2460t() {
        /*
            r17 = this;
            r0 = r17
            long r1 = r0.f42175c
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto Lb7
            r5 = -7
            r7 = 0
            r8 = r5
            r5 = 0
            r6 = 0
        L10:
            okio.Segment r10 = r0.f42174b
            byte[] r11 = r10.f42243a
            int r12 = r10.f42244b
            int r13 = r10.f42245c
        L18:
            if (r12 >= r13) goto L98
            r15 = r11[r12]
            r14 = 48
            if (r15 < r14) goto L6a
            r1 = 57
            if (r15 > r1) goto L6a
            int r14 = r14 - r15
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 < 0) goto L3d
            if (r16 != 0) goto L36
            long r1 = (long) r14
            int r16 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r16 >= 0) goto L36
            goto L3d
        L36:
            r1 = 10
            long r3 = r3 * r1
            long r1 = (long) r14
            long r3 = r3 + r1
            goto L74
        L3d:
            okio.Buffer r1 = new okio.Buffer
            r1.<init>()
            okio.Buffer r1 = r1.mo2481d(r3)
            okio.Buffer r1 = r1.writeByte(r15)
            if (r5 != 0) goto L4f
            r1.readByte()
        L4f:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Number too large: "
            r3.append(r4)
            java.lang.String r1 = r1.mo2458v()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L6a:
            r1 = 45
            if (r15 != r1) goto L79
            if (r7 != 0) goto L79
            r1 = 1
            long r8 = r8 - r1
            r5 = 1
        L74:
            int r12 = r12 + 1
            int r7 = r7 + 1
            goto L18
        L79:
            if (r7 == 0) goto L7d
            r6 = 1
            goto L98
        L7d:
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
        L98:
            if (r12 != r13) goto La4
            okio.Segment r1 = r10.m2451b()
            r0.f42174b = r1
            okio.SegmentPool.m2447a(r10)
            goto La6
        La4:
            r10.f42244b = r12
        La6:
            if (r6 != 0) goto Lac
            okio.Segment r1 = r0.f42174b
            if (r1 != 0) goto L10
        Lac:
            long r1 = r0.f42175c
            long r6 = (long) r7
            long r1 = r1 - r6
            r0.f42175c = r1
            if (r5 == 0) goto Lb5
            goto Lb6
        Lb5:
            long r3 = -r3
        Lb6:
            return r3
        Lb7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "size == 0"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.mo2460t():long");
    }

    public String toString() {
        return m2534g().toString();
    }

    @Override // okio.BufferedSource
    /* renamed from: u */
    public int mo2459u() {
        return Util.m2417a(readInt());
    }

    @Override // okio.BufferedSource
    /* renamed from: v */
    public String mo2458v() {
        try {
            return m2549a(this.f42175c, Util.f42258a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5 A[EDGE_INSN: B:42:0x00a5->B:38:0x00a5 ?: BREAK  , SYNTHETIC] */
    @Override // okio.BufferedSource
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo2457w() {
        /*
            r15 = this;
            long r0 = r15.f42175c
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lac
            r0 = 0
            r4 = r2
            r1 = 0
        Lb:
            okio.Segment r6 = r15.f42174b
            byte[] r7 = r6.f42243a
            int r8 = r6.f42244b
            int r9 = r6.f42245c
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
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            okio.Buffer r0 = r0.mo2480e(r4)
            okio.Buffer r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.mo2458v()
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
            okio.Segment r7 = r6.m2451b()
            r15.f42174b = r7
            okio.SegmentPool.m2447a(r6)
            goto L9f
        L9d:
            r6.f42244b = r8
        L9f:
            if (r0 != 0) goto La5
            okio.Segment r6 = r15.f42174b
            if (r6 != 0) goto Lb
        La5:
            long r2 = r15.f42175c
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.f42175c = r2
            return r4
        Lac:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.mo2457w():long");
    }

    @Override // okio.BufferedSource
    /* renamed from: x */
    public InputStream mo2456x() {
        return new InputStream() { // from class: okio.Buffer.2
            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(Buffer.this.f42175c, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                Buffer buffer = Buffer.this;
                if (buffer.f42175c > 0) {
                    return buffer.readByte() & 255;
                }
                return -1;
            }

            public String toString() {
                return Buffer.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return Buffer.this.m2542a(bArr, i, i2);
            }
        };
    }

    /* renamed from: a */
    public final Buffer m2544a(Buffer buffer, long j, long j2) {
        if (buffer != null) {
            Util.m2416a(this.f42175c, j, j2);
            if (j2 == 0) {
                return this;
            }
            buffer.f42175c += j2;
            Segment segment = this.f42174b;
            while (true) {
                int i = segment.f42245c;
                int i2 = segment.f42244b;
                if (j >= i - i2) {
                    j -= i - i2;
                    segment = segment.f42248f;
                }
            }
            while (j2 > 0) {
                Segment c = segment.m2450c();
                c.f42244b = (int) (c.f42244b + j);
                c.f42245c = Math.min(c.f42244b + ((int) j2), c.f42245c);
                Segment segment2 = buffer.f42174b;
                if (segment2 == null) {
                    c.f42249g = c;
                    c.f42248f = c;
                    buffer.f42174b = c;
                } else {
                    segment2.f42249g.m2453a(c);
                }
                j2 -= c.f42245c - c.f42244b;
                segment = segment.f42248f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: c */
    public final long m2540c() {
        long j = this.f42175c;
        if (j == 0) {
            return 0L;
        }
        Segment segment = this.f42174b.f42249g;
        int i = segment.f42245c;
        return (i >= 8192 || !segment.f42247e) ? j : j - (i - segment.f42244b);
    }

    public Buffer clone() {
        Buffer buffer = new Buffer();
        if (this.f42175c == 0) {
            return buffer;
        }
        buffer.f42174b = this.f42174b.m2450c();
        Segment segment = buffer.f42174b;
        segment.f42249g = segment;
        segment.f42248f = segment;
        Segment segment2 = this.f42174b;
        while (true) {
            segment2 = segment2.f42248f;
            if (segment2 != this.f42174b) {
                buffer.f42174b.f42249g.m2453a(segment2.m2450c());
            } else {
                buffer.f42175c = this.f42175c;
                return buffer;
            }
        }
    }

    /* renamed from: d */
    public OutputStream m2538d() {
        return new OutputStream() { // from class: okio.Buffer.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            public String toString() {
                return Buffer.this + ".outputStream()";
            }

            @Override // java.io.OutputStream
            public void write(int i) {
                Buffer.this.writeByte((int) ((byte) i));
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                Buffer.this.write(bArr, i, i2);
            }
        };
    }

    /* renamed from: e */
    public ByteString m2536e() {
        return new ByteString(mo2462r());
    }

    @Override // okio.BufferedSink
    public Buffer writeByte(int i) {
        Segment c = m2539c(1);
        byte[] bArr = c.f42243a;
        int i2 = c.f42245c;
        c.f42245c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f42175c++;
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeInt(int i) {
        Segment c = m2539c(4);
        byte[] bArr = c.f42243a;
        int i2 = c.f42245c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        c.f42245c = i5 + 1;
        this.f42175c += 4;
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer writeShort(int i) {
        Segment c = m2539c(2);
        byte[] bArr = c.f42243a;
        int i2 = c.f42245c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        c.f42245c = i3 + 1;
        this.f42175c += 2;
        return this;
    }

    /* renamed from: b */
    public String m2541b(long j) throws EOFException {
        return m2549a(j, Util.f42258a);
    }

    /* renamed from: d */
    public Buffer m2537d(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            writeByte((i >> 6) | 192);
            writeByte((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                writeByte((i >> 12) | TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
                writeByte(((i >> 6) & 63) | 128);
                writeByte((i & 63) | 128);
            } else {
                writeByte(63);
            }
        } else if (i <= 1114111) {
            writeByte((i >> 18) | TbsListener.ErrorCode.TPATCH_VERSION_FAILED);
            writeByte(((i >> 12) & 63) | 128);
            writeByte(((i >> 6) & 63) | 128);
            writeByte((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: e */
    public Buffer mo2480e(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        Segment c = m2539c(numberOfTrailingZeros);
        byte[] bArr = c.f42243a;
        int i = c.f42245c;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f42173a[(int) (15 & j)];
            j >>>= 4;
        }
        c.f42245c += numberOfTrailingZeros;
        this.f42175c += numberOfTrailingZeros;
        return this;
    }

    @Override // okio.BufferedSink
    public Buffer write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* loaded from: classes3.dex */
    public static final class UnsafeCursor implements Closeable {

        /* renamed from: a */
        public Buffer f42176a;

        /* renamed from: b */
        public boolean f42177b;

        /* renamed from: c */
        public Segment f42178c;

        /* renamed from: e */
        public byte[] f42180e;

        /* renamed from: d */
        public long f42179d = -1;

        /* renamed from: f */
        public int f42181f = -1;

        /* renamed from: g */
        public int f42182g = -1;

        /* renamed from: a */
        public final int m2531a() {
            long j = this.f42179d;
            if (j == this.f42176a.f42175c) {
                throw new IllegalStateException();
            } else if (j == -1) {
                return m2530a(0L);
            } else {
                return m2530a(j + (this.f42182g - this.f42181f));
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f42176a != null) {
                this.f42176a = null;
                this.f42178c = null;
                this.f42179d = -1L;
                this.f42180e = null;
                this.f42181f = -1;
                this.f42182g = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        /* renamed from: a */
        public final int m2530a(long j) {
            int i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if (i >= 0) {
                Buffer buffer = this.f42176a;
                long j2 = buffer.f42175c;
                if (j <= j2) {
                    if (i == 0 || j == j2) {
                        this.f42178c = null;
                        this.f42179d = j;
                        this.f42180e = null;
                        this.f42181f = -1;
                        this.f42182g = -1;
                        return -1;
                    }
                    long j3 = 0;
                    Segment segment = buffer.f42174b;
                    Segment segment2 = this.f42178c;
                    if (segment2 != null) {
                        long j4 = this.f42179d - (this.f42181f - segment2.f42244b);
                        if (j4 > j) {
                            j2 = j4;
                            segment2 = segment;
                            segment = segment2;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        segment2 = segment;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            int i2 = segment2.f42245c;
                            int i3 = segment2.f42244b;
                            if (j < (i2 - i3) + j3) {
                                break;
                            }
                            j3 += i2 - i3;
                            segment2 = segment2.f42248f;
                        }
                    } else {
                        segment2 = segment;
                        j3 = j2;
                        while (j3 > j) {
                            segment2 = segment2.f42249g;
                            j3 -= segment2.f42245c - segment2.f42244b;
                        }
                    }
                    if (this.f42177b && segment2.f42246d) {
                        Segment d = segment2.m2449d();
                        Buffer buffer2 = this.f42176a;
                        if (buffer2.f42174b == segment2) {
                            buffer2.f42174b = d;
                        }
                        segment2 = segment2.m2453a(d);
                        segment2.f42249g.m2451b();
                    }
                    this.f42178c = segment2;
                    this.f42179d = j;
                    this.f42180e = segment2.f42243a;
                    this.f42181f = segment2.f42244b + ((int) (j - j3));
                    this.f42182g = segment2.f42245c;
                    return this.f42182g - this.f42181f;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.f42176a.f42175c)));
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public Buffer mo2482b(String str) {
        return m2548a(str, 0, str.length());
    }

    @Override // okio.BufferedSink
    /* renamed from: b */
    public Buffer mo2483b(int i) {
        return writeInt(Util.m2417a(i));
    }

    /* renamed from: g */
    public final ByteString m2534g() {
        long j = this.f42175c;
        if (j <= 2147483647L) {
            return m2551a((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f42175c);
    }

    @Override // okio.BufferedSink
    public Buffer write(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            Util.m2416a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                Segment c = m2539c(1);
                int min = Math.min(i3 - i, 8192 - c.f42245c);
                System.arraycopy(bArr, i, c.f42243a, c.f42245c, min);
                i += min;
                c.f42245c += min;
            }
            this.f42175c += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.Sink
    /* renamed from: b */
    public void mo2430b(Buffer buffer, long j) {
        if (buffer == null) {
            throw new IllegalArgumentException("source == null");
        } else if (buffer != this) {
            Util.m2416a(buffer.f42175c, 0L, j);
            while (j > 0) {
                Segment segment = buffer.f42174b;
                if (j < segment.f42245c - segment.f42244b) {
                    Segment segment2 = this.f42174b;
                    Segment segment3 = segment2 != null ? segment2.f42249g : null;
                    if (segment3 != null && segment3.f42247e) {
                        if ((segment3.f42245c + j) - (segment3.f42246d ? 0 : segment3.f42244b) <= 8192) {
                            buffer.f42174b.m2452a(segment3, (int) j);
                            buffer.f42175c -= j;
                            this.f42175c += j;
                            return;
                        }
                    }
                    buffer.f42174b = buffer.f42174b.m2454a((int) j);
                }
                Segment segment4 = buffer.f42174b;
                long j2 = segment4.f42245c - segment4.f42244b;
                buffer.f42174b = segment4.m2451b();
                Segment segment5 = this.f42174b;
                if (segment5 == null) {
                    this.f42174b = segment4;
                    Segment segment6 = this.f42174b;
                    segment6.f42249g = segment6;
                    segment6.f42248f = segment6;
                } else {
                    segment5.f42249g.m2453a(segment4).m2455a();
                }
                buffer.f42175c -= j2;
                this.f42175c += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    /* renamed from: c */
    public Segment m2539c(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        Segment segment = this.f42174b;
        if (segment == null) {
            this.f42174b = SegmentPool.m2448a();
            Segment segment2 = this.f42174b;
            segment2.f42249g = segment2;
            segment2.f42248f = segment2;
            return segment2;
        }
        Segment segment3 = segment.f42249g;
        return (segment3.f42245c + i > 8192 || !segment3.f42247e) ? segment3.m2453a(SegmentPool.m2448a()) : segment3;
    }

    /* renamed from: f */
    public int m2535f() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.f42175c != 0) {
            byte a = m2550a(0L);
            if ((a & 128) == 0) {
                i3 = a & Byte.MAX_VALUE;
                i2 = 1;
                i = 0;
            } else if ((a & 224) == 192) {
                i3 = a & 31;
                i2 = 2;
                i = 128;
            } else if ((a & 240) == 224) {
                i3 = a & 15;
                i2 = 3;
                i = 2048;
            } else if ((a & 248) == 240) {
                i3 = a & 7;
                i2 = 4;
                i = 65536;
            } else {
                skip(1L);
                return 65533;
            }
            long j = i2;
            if (this.f42175c >= j) {
                for (int i4 = 1; i4 < i2; i4++) {
                    long j2 = i4;
                    byte a2 = m2550a(j2);
                    if ((a2 & 192) == 128) {
                        i3 = (i3 << 6) | (a2 & 63);
                    } else {
                        skip(j2);
                        return 65533;
                    }
                }
                skip(j);
                if (i3 > 1114111) {
                    return 65533;
                }
                if ((i3 < 55296 || i3 > 57343) && i3 >= i) {
                    return i3;
                }
                return 65533;
            }
            throw new EOFException("size < " + i2 + ": " + this.f42175c + " (to read code point prefixed 0x" + Integer.toHexString(a) + ")");
        }
        throw new EOFException();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                Segment c = m2539c(1);
                int min = Math.min(i, 8192 - c.f42245c);
                byteBuffer.get(c.f42243a, c.f42245c, min);
                i -= min;
                c.f42245c += min;
            }
            this.f42175c += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // okio.Source
    /* renamed from: c */
    public long mo225c(Buffer buffer, long j) {
        if (buffer == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.f42175c;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            buffer.mo2430b(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    /* renamed from: a */
    public final byte m2550a(long j) {
        int i;
        Util.m2416a(this.f42175c, j, 1L);
        long j2 = this.f42175c;
        if (j2 - j > j) {
            Segment segment = this.f42174b;
            while (true) {
                int i2 = segment.f42245c;
                int i3 = segment.f42244b;
                long j3 = i2 - i3;
                if (j < j3) {
                    return segment.f42243a[i3 + ((int) j)];
                }
                j -= j3;
                segment = segment.f42248f;
            }
        } else {
            long j4 = j - j2;
            Segment segment2 = this.f42174b;
            do {
                segment2 = segment2.f42249g;
                int i4 = segment2.f42245c;
                i = segment2.f42244b;
                j4 += i4 - i;
            } while (j4 < 0);
            return segment2.f42243a[i + ((int) j4)];
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: d */
    public Buffer mo2481d(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return writeByte(48);
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                return mo2482b("-9223372036854775808");
            }
            z = true;
        }
        if (j >= 100000000) {
            i2 = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i2 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i2 = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i2 = 2;
        }
        if (z) {
            i2++;
        }
        Segment c = m2539c(i2);
        byte[] bArr = c.f42243a;
        int i3 = c.f42245c + i2;
        while (j != 0) {
            i3--;
            bArr[i3] = f42173a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        c.f42245c += i2;
        this.f42175c += i2;
        return this;
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public int mo2473a(Options options) {
        int a = m2543a(options, false);
        if (a == -1) {
            return -1;
        }
        try {
            skip(options.f42218a[a].mo2435h());
            return a;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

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
    public int m2543a(okio.Options r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.m2543a(okio.Options, boolean):int");
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public void mo2474a(Buffer buffer, long j) throws EOFException {
        long j2 = this.f42175c;
        if (j2 >= j) {
            buffer.mo2430b(this, j);
        } else {
            buffer.mo2430b(this, j2);
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo2472a(Sink sink) throws IOException {
        long j = this.f42175c;
        if (j > 0) {
            sink.mo2430b(this, j);
        }
        return j;
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public String mo2475a(Charset charset) {
        try {
            return m2549a(this.f42175c, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public String m2549a(long j, Charset charset) throws EOFException {
        Util.m2416a(this.f42175c, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        } else if (j == 0) {
            return "";
        } else {
            Segment segment = this.f42174b;
            int i = segment.f42244b;
            if (i + j > segment.f42245c) {
                return new String(mo2469g(j), charset);
            }
            String str = new String(segment.f42243a, i, (int) j, charset);
            segment.f42244b = (int) (segment.f42244b + j);
            this.f42175c -= j;
            if (segment.f42244b == segment.f42245c) {
                this.f42174b = segment.m2451b();
                SegmentPool.m2447a(segment);
            }
            return str;
        }
    }

    /* renamed from: a */
    public int m2542a(byte[] bArr, int i, int i2) {
        Util.m2416a(bArr.length, i, i2);
        Segment segment = this.f42174b;
        if (segment == null) {
            return -1;
        }
        int min = Math.min(i2, segment.f42245c - segment.f42244b);
        System.arraycopy(segment.f42243a, segment.f42244b, bArr, i, min);
        segment.f42244b += min;
        this.f42175c -= min;
        if (segment.f42244b == segment.f42245c) {
            this.f42174b = segment.m2451b();
            SegmentPool.m2447a(segment);
        }
        return min;
    }

    /* renamed from: a */
    public final void m2553a() {
        try {
            skip(this.f42175c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public Buffer mo2485a(ByteString byteString) {
        if (byteString != null) {
            byteString.mo2442a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    /* renamed from: a */
    public Buffer m2548a(String str, int i, int i2) {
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
                    Segment c = m2539c(1);
                    byte[] bArr = c.f42243a;
                    int i3 = c.f42245c - i;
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
                    int i5 = c.f42245c;
                    int i6 = (i3 + i4) - i5;
                    c.f42245c = i5 + i6;
                    this.f42175c += i6;
                    i = i4;
                } else {
                    if (charAt < 2048) {
                        writeByte((charAt >> 6) | 192);
                        writeByte((charAt & '?') | 128);
                    } else if (charAt < 55296 || charAt > 57343) {
                        writeByte((charAt >> '\f') | TbsListener.ErrorCode.EXCEED_INCR_UPDATE);
                        writeByte(((charAt >> 6) & 63) | 128);
                        writeByte((charAt & '?') | 128);
                    } else {
                        int i7 = i + 1;
                        char charAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            writeByte(63);
                            i = i7;
                        } else {
                            int i8 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                            writeByte((i8 >> 18) | TbsListener.ErrorCode.TPATCH_VERSION_FAILED);
                            writeByte(((i8 >> 12) & 63) | 128);
                            writeByte(((i8 >> 6) & 63) | 128);
                            writeByte((i8 & 63) | 128);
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
    public Buffer m2546a(String str, Charset charset) {
        return m2547a(str, 0, str.length(), charset);
    }

    /* renamed from: a */
    public Buffer m2547a(String str, int i, int i2, Charset charset) {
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
        } else if (charset.equals(Util.f42258a)) {
            return m2548a(str, i, i2);
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return write(bytes, 0, bytes.length);
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: a */
    public long mo2484a(Source source) throws IOException {
        if (source != null) {
            long j = 0;
            while (true) {
                long c = source.mo225c(this, 8192L);
                if (c == -1) {
                    return j;
                }
                j += c;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo2477a(byte b) {
        return m2552a(b, 0L, Long.MAX_VALUE);
    }

    /* renamed from: a */
    public long m2552a(byte b, long j, long j2) {
        Segment segment;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f42175c), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.f42175c;
        if (j2 <= j4) {
            j4 = j2;
        }
        if (j == j4 || (segment = this.f42174b) == null) {
            return -1L;
        }
        long j5 = this.f42175c;
        if (j5 - j >= j) {
            while (true) {
                j5 = j3;
                j3 = (segment.f42245c - segment.f42244b) + j5;
                if (j3 >= j) {
                    break;
                }
                segment = segment.f42248f;
            }
        } else {
            while (j5 > j) {
                segment = segment.f42249g;
                j5 -= segment.f42245c - segment.f42244b;
            }
        }
        long j6 = j;
        while (j5 < j4) {
            byte[] bArr = segment.f42243a;
            int min = (int) Math.min(segment.f42245c, (segment.f42244b + j4) - j5);
            for (int i = (int) ((segment.f42244b + j6) - j5); i < min; i++) {
                if (bArr[i] == b) {
                    return (i - segment.f42244b) + j5;
                }
            }
            j6 = (segment.f42245c - segment.f42244b) + j5;
            segment = segment.f42248f;
            j5 = j6;
        }
        return -1L;
    }

    /* renamed from: a */
    public final ByteString m2551a(int i) {
        if (i == 0) {
            return ByteString.f42184b;
        }
        return new SegmentedByteString(this, i);
    }

    /* renamed from: a */
    public final UnsafeCursor m2545a(UnsafeCursor unsafeCursor) {
        if (unsafeCursor.f42176a == null) {
            unsafeCursor.f42176a = this;
            unsafeCursor.f42177b = true;
            return unsafeCursor;
        }
        throw new IllegalStateException("already attached to a buffer");
    }
}
