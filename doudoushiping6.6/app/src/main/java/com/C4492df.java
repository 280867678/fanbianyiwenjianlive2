package com;

import arm.rl;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: ۖۖۖۖۢۢۖۖۢۢۢۢۢۢۖۢۖۖۢۢۖۖۢۖۖۖۢۖۢۖ */
/* renamed from: com.df */
/* loaded from: classes6.dex */
public final class C4492df implements Closeable {

    /* renamed from: g */
    public static final Logger f13120g = Logger.getLogger(C8588oV.class.getName());

    /* renamed from: a */
    public final AbstractC7633hz f13121a;

    /* renamed from: b */
    public final boolean f13122b;

    /* renamed from: c */
    public final C13445tf f13123c;

    /* renamed from: d */
    public int f13124d = 16384;

    /* renamed from: e */
    public boolean f13125e;

    /* renamed from: f */
    public final C8602oj f13126f;

    public C4492df(AbstractC7633hz hzVar, boolean z) {
        this.f13121a = hzVar;
        this.f13122b = z;
        C13445tf tfVar = new C13445tf();
        this.f13123c = tfVar;
        this.f13126f = new C8602oj(tfVar);
    }

    /* renamed from: a */
    public synchronized void m55554a(int i, long j) {
        if (this.f13125e) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            C8588oV.m42092a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            throw null;
        } else {
            m55556a(i, 4, (byte) 8, (byte) 0);
            this.f13121a.writeInt((int) j);
            this.f13121a.flush();
        }
    }

    /* renamed from: a */
    public synchronized void m55553a(int i, EnumC8090mG mGVar) {
        if (this.f13125e) {
            throw new IOException("closed");
        } else if (mGVar.httpCode != -1) {
            m55556a(i, 4, (byte) 3, (byte) 0);
            this.f13121a.writeInt(mGVar.httpCode);
            this.f13121a.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    public synchronized void m55552a(int i, EnumC8090mG mGVar, byte[] bArr) {
        if (this.f13125e) {
            throw new IOException("closed");
        } else if (mGVar.httpCode != -1) {
            m55556a(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f13121a.writeInt(i);
            this.f13121a.writeInt(mGVar.httpCode);
            if (bArr.length > 0) {
                this.f13121a.write(bArr);
            }
            this.f13121a.flush();
        } else {
            C8588oV.m42092a("errorCode.httpCode == -1", new Object[0]);
            throw null;
        }
    }

    /* renamed from: a */
    public synchronized void m55551a(C5198gc gcVar) {
        if (!this.f13125e) {
            int i = this.f13124d;
            if ((gcVar.f15456a & 32) != 0) {
                i = gcVar.f15457b[5];
            }
            this.f13124d = i;
            int i2 = -1;
            if (((gcVar.f15456a & 2) != 0 ? gcVar.f15457b[1] : -1) != -1) {
                C8602oj ojVar = this.f13126f;
                if ((gcVar.f15456a & 2) != 0) {
                    i2 = gcVar.f15457b[1];
                }
                if (ojVar != null) {
                    int min = Math.min(i2, 16384);
                    int i3 = ojVar.f27738e;
                    if (i3 != min) {
                        if (min < i3) {
                            ojVar.f27736c = Math.min(ojVar.f27736c, min);
                        }
                        ojVar.f27737d = true;
                        ojVar.f27738e = min;
                        int i4 = ojVar.f27742i;
                        if (min < i4) {
                            if (min == 0) {
                                ojVar.m42054a();
                            } else {
                                ojVar.m42053a(i4 - min);
                            }
                        }
                    }
                } else {
                    throw null;
                }
            }
            m55556a(0, 0, (byte) 4, (byte) 1);
            this.f13121a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public synchronized void m55550a(boolean z, int i, int i2) {
        if (!this.f13125e) {
            m55556a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.f13121a.writeInt(i);
            this.f13121a.writeInt(i2);
            this.f13121a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: b */
    public final void m55547b(int i, long j) {
        while (j > 0) {
            int min = (int) Math.min(this.f13124d, j);
            long j2 = min;
            j -= j2;
            m55556a(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f13121a.mo26149a(this.f13123c, j2);
        }
    }

    /* renamed from: b */
    public synchronized void m55546b(C5198gc gcVar) {
        if (!this.f13125e) {
            m55556a(0, Integer.bitCount(gcVar.f15456a) * 6, (byte) 4, (byte) 0);
            int i = 0;
            while (i < 10) {
                boolean z = true;
                if (((1 << i) & gcVar.f15456a) == 0) {
                    z = false;
                }
                if (z) {
                    this.f13121a.writeShort(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.f13121a.writeInt(gcVar.f15457b[i]);
                }
                i++;
            }
            this.f13121a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: b */
    public synchronized void m55545b(boolean z, int i, List list) {
        if (!this.f13125e) {
            m55548a(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f13125e = true;
        this.f13121a.close();
    }

    public synchronized void flush() {
        if (!this.f13125e) {
            this.f13121a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: j */
    public synchronized void m55544j() {
        if (this.f13125e) {
            throw new IOException("closed");
        } else if (this.f13122b) {
            if (f13120g.isLoggable(Level.FINE)) {
                f13120g.fine(C8600oh.m42072a(">> CONNECTION %s", C8588oV.f27685a.hex()));
            }
            this.f13121a.write(C8588oV.f27685a.toByteArray());
            this.f13121a.flush();
        }
    }

    /* renamed from: a */
    public synchronized void m55549a(boolean z, int i, C13445tf tfVar, int i2) {
        if (!this.f13125e) {
            m55556a(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
            if (i2 > 0) {
                this.f13121a.mo26149a(tfVar, i2);
            }
        } else {
            throw new IOException("closed");
        }
    }

    /* renamed from: a */
    public void m55556a(int i, int i2, byte b, byte b2) {
        if (f13120g.isLoggable(Level.FINE)) {
            f13120g.fine(C8588oV.m42091a(false, i, i2, b, b2));
        }
        int i3 = this.f13124d;
        if (i2 > i3) {
            C8588oV.m42092a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            throw null;
        } else if ((Integer.MIN_VALUE & i) == 0) {
            AbstractC7633hz hzVar = this.f13121a;
            hzVar.writeByte((i2 >>> 16) & 255);
            hzVar.writeByte((i2 >>> 8) & 255);
            hzVar.writeByte(i2 & 255);
            this.f13121a.writeByte(b & 255);
            this.f13121a.writeByte(b2 & 255);
            this.f13121a.writeInt(i & Integer.MAX_VALUE);
        } else {
            C8588oV.m42092a("reserved bit set: %s", Integer.valueOf(i));
            throw null;
        }
    }

    /* renamed from: a */
    public void m55548a(boolean z, int i, List<rl> list) {
        if (!this.f13125e) {
            this.f13126f.m42049a(list);
            long j = this.f13123c.f47023b;
            int min = (int) Math.min(this.f13124d, j);
            long j2 = min;
            byte b = j == j2 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            m55556a(i, min, (byte) 1, b);
            this.f13121a.mo26149a(this.f13123c, j2);
            if (j > j2) {
                m55547b(i, j - j2);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }

    /* renamed from: a */
    public synchronized void m55555a(int i, int i2, List<rl> list) {
        if (!this.f13125e) {
            this.f13126f.m42049a(list);
            long j = this.f13123c.f47023b;
            int min = (int) Math.min(this.f13124d - 4, j);
            long j2 = min;
            m55556a(i, min + 4, (byte) 5, j == j2 ? (byte) 4 : (byte) 0);
            this.f13121a.writeInt(i2 & Integer.MAX_VALUE);
            this.f13121a.mo26149a(this.f13123c, j2);
            if (j > j2) {
                m55547b(i, j - j2);
            }
        } else {
            throw new IOException("closed");
        }
    }
}
