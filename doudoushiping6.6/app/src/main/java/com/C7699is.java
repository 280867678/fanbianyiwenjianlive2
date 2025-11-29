package com;

import java.io.EOFException;
import java.io.InputStream;
import kotlin.text.C19749ac;

/* compiled from: ۢۖۖۢۢۢۢۢۢۖۢۖۢۢۖۢۢۖۢۖۢۖۖۖۢۢۢۖۢۢ */
/* renamed from: com.is */
/* loaded from: classes6.dex */
public final class C7699is implements AbstractC2609al {

    /* renamed from: a */
    public final C13445tf f25631a = new C13445tf();

    /* renamed from: b */
    public final AbstractC2608ak f25632b;

    /* renamed from: c */
    public boolean f25633c;

    public C7699is(AbstractC2608ak akVar) {
        if (akVar != null) {
            this.f25632b = akVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // com.AbstractC2609al
    /* renamed from: a */
    public long mo26154a(byte b) {
        return m44063a(b, 0L, Long.MAX_VALUE);
    }

    /* renamed from: a */
    public long m44063a(byte b, long j, long j2) {
        if (this.f25633c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        } else {
            while (j < j2) {
                long a = this.f25631a.m26153a(b, j, j2);
                if (a == -1) {
                    C13445tf tfVar = this.f25631a;
                    long j3 = tfVar.f47023b;
                    if (j3 >= j2 || this.f25632b.mo26140b(tfVar, 8192L) == -1) {
                        break;
                    }
                    j = Math.max(j, j3);
                } else {
                    return a;
                }
            }
            return -1L;
        }
    }

    @Override // com.AbstractC2609al
    /* renamed from: a */
    public C13445tf mo26155a() {
        return this.f25631a;
    }

    /* renamed from: a */
    public void m44062a(byte[] bArr) {
        try {
            mo26141b(bArr.length);
            this.f25631a.m26145a(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                C13445tf tfVar = this.f25631a;
                long j = tfVar.f47023b;
                if (j > 0) {
                    int a = tfVar.m26144a(bArr, i, (int) j);
                    if (a != -1) {
                        i += a;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        if (tfVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.f25633c) {
            C13445tf tfVar2 = this.f25631a;
            if (tfVar2.f47023b == 0 && this.f25632b.mo26140b(tfVar2, 8192L) == -1) {
                return -1L;
            }
            return this.f25631a.mo26140b(tfVar, Math.min(j, this.f25631a.f47023b));
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f25632b.mo26143b();
    }

    @Override // com.AbstractC2609al
    /* renamed from: b */
    public void mo26141b(long j) {
        if (!m44061e(j)) {
            throw new EOFException();
        }
    }

    @Override // com.AbstractC2609al
    /* renamed from: c */
    public C3492bg mo26137c(long j) {
        if (m44061e(j)) {
            return this.f25631a.mo26137c(j);
        }
        throw new EOFException();
    }

    @Override // com.AbstractC2609al
    /* renamed from: c */
    public short mo26138c() {
        mo26141b(2L);
        return this.f25631a.mo26138c();
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f25633c) {
            this.f25633c = true;
            this.f25632b.close();
            this.f25631a.m26127j();
        }
    }

    @Override // com.AbstractC2609al
    /* renamed from: d */
    public byte[] mo26135d(long j) {
        if (m44061e(j)) {
            return this.f25631a.mo26135d(j);
        }
        throw new EOFException();
    }

    /* renamed from: e */
    public boolean m44061e(long j) {
        C13445tf tfVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.f25633c) {
            do {
                tfVar = this.f25631a;
                if (tfVar.f47023b >= j) {
                    return true;
                }
            } while (this.f25632b.mo26140b(tfVar, 8192L) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // com.AbstractC2609al
    /* renamed from: f */
    public int mo26132f() {
        mo26141b(4L);
        return this.f25631a.mo26132f();
    }

    @Override // com.AbstractC2609al
    /* renamed from: g */
    public boolean mo26130g() {
        if (!this.f25633c) {
            return this.f25631a.mo26130g() && this.f25632b.mo26140b(this.f25631a, 8192L) == -1;
        }
        throw new IllegalStateException("closed");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // com.AbstractC2609al
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo26129h() {
        /*
            r6 = this;
            r0 = 1
            r6.mo26141b(r0)
            r0 = 0
            r1 = 0
        L7:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.m44061e(r3)
            if (r3 == 0) goto L4a
            com.tf r3 = r6.f25631a
            long r4 = (long) r1
            byte r3 = r3.m26133e(r4)
            r4 = 48
            if (r3 < r4) goto L1f
            r4 = 57
            if (r3 <= r4) goto L30
        L1f:
            r4 = 97
            if (r3 < r4) goto L27
            r4 = 102(0x66, float:1.43E-43)
            if (r3 <= r4) goto L30
        L27:
            r4 = 65
            if (r3 < r4) goto L32
            r4 = 70
            if (r3 <= r4) goto L30
            goto L32
        L30:
            r1 = r2
            goto L7
        L32:
            if (r1 == 0) goto L35
            goto L4a
        L35:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r2[r0] = r3
            java.lang.String r0 = "Expected leading [0-9a-fA-F] character but was %#x"
            java.lang.String r0 = java.lang.String.format(r0, r2)
            r1.<init>(r0)
            throw r1
        L4a:
            com.tf r0 = r6.f25631a
            long r0 = r0.mo26129h()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7699is.mo26129h():long");
    }

    @Override // com.AbstractC2609al
    /* renamed from: i */
    public InputStream mo26128i() {
        return new C7698ir(this);
    }

    @Override // com.AbstractC2609al
    public byte readByte() {
        mo26141b(1L);
        return this.f25631a.readByte();
    }

    @Override // com.AbstractC2609al
    public int readInt() {
        mo26141b(4L);
        return this.f25631a.readInt();
    }

    @Override // com.AbstractC2609al
    public short readShort() {
        mo26141b(2L);
        return this.f25631a.readShort();
    }

    @Override // com.AbstractC2609al
    public void skip(long j) {
        if (!this.f25633c) {
            while (j > 0) {
                C13445tf tfVar = this.f25631a;
                if (tfVar.f47023b == 0 && this.f25632b.mo26140b(tfVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f25631a.f47023b);
                this.f25631a.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("buffer(");
        a.append(this.f25632b);
        a.append(")");
        return a.toString();
    }

    @Override // com.AbstractC2609al
    /* renamed from: d */
    public String mo26136d() {
        long a = m44063a((byte) 10, 0L, Long.MAX_VALUE);
        if (a != -1) {
            return this.f25631a.m26131f(a);
        }
        C13445tf tfVar = new C13445tf();
        C13445tf tfVar2 = this.f25631a;
        tfVar2.m26148a(tfVar, 0L, Math.min(32L, tfVar2.f47023b));
        StringBuilder a2 = C7565hQ.m44562a("\\n not found: limit=");
        a2.append(Math.min(this.f25631a.f47023b, Long.MAX_VALUE));
        a2.append(" content=");
        a2.append(tfVar.m26126k().hex());
        a2.append(C19749ac.f60341E);
        throw new EOFException(a2.toString());
    }
}
