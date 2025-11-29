package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

@GwtIncompatible
/* renamed from: com.google.common.io.ReaderInputStream */
/* loaded from: classes2.dex */
public final class ReaderInputStream extends InputStream {

    /* renamed from: a */
    public final Reader f26035a;

    /* renamed from: b */
    public final CharsetEncoder f26036b;

    /* renamed from: c */
    public final byte[] f26037c;

    /* renamed from: d */
    public CharBuffer f26038d;

    /* renamed from: e */
    public ByteBuffer f26039e;

    /* renamed from: f */
    public boolean f26040f;

    /* renamed from: g */
    public boolean f26041g;

    /* renamed from: h */
    public boolean f26042h;

    public ReaderInputStream(Reader reader, Charset charset, int i) {
        this(reader, charset.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE), i);
    }

    /* renamed from: a */
    public static CharBuffer m17249a(CharBuffer charBuffer) {
        CharBuffer wrap = CharBuffer.wrap(Arrays.copyOf(charBuffer.array(), charBuffer.capacity() * 2));
        wrap.position(charBuffer.position());
        wrap.limit(charBuffer.limit());
        return wrap;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26035a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f26037c) == 1) {
            return UnsignedBytes.m17085a(this.f26037c[0]);
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r1 <= 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
        return r1;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(byte[] r8, int r9, int r10) throws java.io.IOException {
        /*
            r7 = this;
            int r0 = r9 + r10
            int r1 = r8.length
            com.google.common.base.Preconditions.m19021b(r9, r0, r1)
            r0 = 0
            if (r10 != 0) goto La
            return r0
        La:
            boolean r1 = r7.f26040f
            r2 = r1
            r1 = 0
        Le:
            boolean r3 = r7.f26041g
            if (r3 == 0) goto L2f
            int r3 = r9 + r1
            int r4 = r10 - r1
            int r3 = r7.m17247a(r8, r3, r4)
            int r1 = r1 + r3
            if (r1 == r10) goto L2a
            boolean r3 = r7.f26042h
            if (r3 == 0) goto L22
            goto L2a
        L22:
            r7.f26041g = r0
            java.nio.ByteBuffer r3 = r7.f26039e
            r3.clear()
            goto L2f
        L2a:
            if (r1 <= 0) goto L2d
            goto L2e
        L2d:
            r1 = -1
        L2e:
            return r1
        L2f:
            boolean r3 = r7.f26042h
            if (r3 == 0) goto L36
            java.nio.charset.CoderResult r3 = java.nio.charset.CoderResult.UNDERFLOW
            goto L4d
        L36:
            if (r2 == 0) goto L41
            java.nio.charset.CharsetEncoder r3 = r7.f26036b
            java.nio.ByteBuffer r4 = r7.f26039e
            java.nio.charset.CoderResult r3 = r3.flush(r4)
            goto L4d
        L41:
            java.nio.charset.CharsetEncoder r3 = r7.f26036b
            java.nio.CharBuffer r4 = r7.f26038d
            java.nio.ByteBuffer r5 = r7.f26039e
            boolean r6 = r7.f26040f
            java.nio.charset.CoderResult r3 = r3.encode(r4, r5, r6)
        L4d:
            boolean r4 = r3.isOverflow()
            r5 = 1
            if (r4 == 0) goto L58
            r7.m17248a(r5)
            goto Le
        L58:
            boolean r4 = r3.isUnderflow()
            if (r4 == 0) goto L70
            if (r2 == 0) goto L66
            r7.f26042h = r5
            r7.m17248a(r0)
            goto Le
        L66:
            boolean r3 = r7.f26040f
            if (r3 == 0) goto L6c
            r2 = 1
            goto L2f
        L6c:
            r7.m17251a()
            goto L2f
        L70:
            boolean r4 = r3.isError()
            if (r4 == 0) goto L2f
            r3.throwException()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.p339io.ReaderInputStream.read(byte[], int, int):int");
    }

    public ReaderInputStream(Reader reader, CharsetEncoder charsetEncoder, int i) {
        boolean z = true;
        this.f26037c = new byte[1];
        Preconditions.m19035a(reader);
        this.f26035a = reader;
        Preconditions.m19035a(charsetEncoder);
        this.f26036b = charsetEncoder;
        Preconditions.m19029a(i <= 0 ? false : z, "bufferSize must be positive: %s", i);
        charsetEncoder.reset();
        this.f26038d = CharBuffer.allocate(i);
        this.f26038d.flip();
        this.f26039e = ByteBuffer.allocate(i);
    }

    /* renamed from: a */
    public final void m17251a() throws IOException {
        if (m17250a((Buffer) this.f26038d) == 0) {
            if (this.f26038d.position() > 0) {
                this.f26038d.compact().flip();
            } else {
                this.f26038d = m17249a(this.f26038d);
            }
        }
        int limit = this.f26038d.limit();
        int read = this.f26035a.read(this.f26038d.array(), limit, m17250a((Buffer) this.f26038d));
        if (read == -1) {
            this.f26040f = true;
        } else {
            this.f26038d.limit(limit + read);
        }
    }

    /* renamed from: a */
    public static int m17250a(Buffer buffer) {
        return buffer.capacity() - buffer.limit();
    }

    /* renamed from: a */
    public final void m17248a(boolean z) {
        this.f26039e.flip();
        if (!z || this.f26039e.remaining() != 0) {
            this.f26041g = true;
        } else {
            this.f26039e = ByteBuffer.allocate(this.f26039e.capacity() * 2);
        }
    }

    /* renamed from: a */
    public final int m17247a(byte[] bArr, int i, int i2) {
        int min = Math.min(i2, this.f26039e.remaining());
        this.f26039e.get(bArr, i, min);
        return min;
    }
}
