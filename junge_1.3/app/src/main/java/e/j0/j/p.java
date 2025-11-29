package e.j0.j;

import b.a.a.a.a;
import e.j0.c;
import e.j0.j.d;
import f.e;
import f.f;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class p implements Closeable {
    public static final Logger h = Logger.getLogger(e.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public final e f3298b;

    /* renamed from: c  reason: collision with root package name */
    public int f3299c = 16384;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3300d;

    /* renamed from: e  reason: collision with root package name */
    public final d.b f3301e;

    /* renamed from: f  reason: collision with root package name */
    public final f f3302f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f3303g;

    public p(f fVar, boolean z) {
        d.j.b.d.d(fVar, "sink");
        this.f3302f = fVar;
        this.f3303g = z;
        e eVar = new e();
        this.f3298b = eVar;
        this.f3301e = new d.b(0, false, eVar, 3);
    }

    public final void A(int i, int i2, int i3, int i4) {
        Logger logger = h;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.f3214e.b(false, i, i2, i3, i4));
        }
        boolean z = true;
        if (i2 <= this.f3299c) {
            if ((((int) 2147483648L) & i) != 0) {
                z = false;
            }
            if (z) {
                f fVar = this.f3302f;
                byte[] bArr = c.f3038a;
                d.j.b.d.d(fVar, "$this$writeMedium");
                fVar.s((i2 >>> 16) & 255);
                fVar.s((i2 >>> 8) & 255);
                fVar.s(i2 & 255);
                this.f3302f.s(i3 & 255);
                this.f3302f.s(i4 & 255);
                this.f3302f.n(i & Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException(a.b("reserved bit set: ", i).toString());
        }
        StringBuilder i5 = a.i("FRAME_SIZE_ERROR length > ");
        i5.append(this.f3299c);
        i5.append(": ");
        i5.append(i2);
        throw new IllegalArgumentException(i5.toString().toString());
    }

    public final synchronized void B(int i, b bVar, byte[] bArr) {
        d.j.b.d.d(bVar, "errorCode");
        d.j.b.d.d(bArr, "debugData");
        if (!this.f3300d) {
            boolean z = false;
            if (bVar.f3185b != -1) {
                A(0, bArr.length + 8, 7, 0);
                this.f3302f.n(i);
                this.f3302f.n(bVar.f3185b);
                if (bArr.length == 0) {
                    z = true;
                }
                if (!z) {
                    this.f3302f.c(bArr);
                }
                this.f3302f.flush();
            } else {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void C(boolean z, int i, List<c> list) {
        d.j.b.d.d(list, "headerBlock");
        if (!this.f3300d) {
            this.f3301e.e(list);
            long j = this.f3298b.f3436c;
            long min = Math.min(this.f3299c, j);
            int i2 = j == min ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            A(i, (int) min, 1, i2);
            this.f3302f.d(this.f3298b, min);
            if (j > min) {
                G(i, j - min);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void D(boolean z, int i, int i2) {
        if (!this.f3300d) {
            A(0, 8, 6, z ? 1 : 0);
            this.f3302f.n(i);
            this.f3302f.n(i2);
            this.f3302f.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void E(int i, b bVar) {
        d.j.b.d.d(bVar, "errorCode");
        if (!this.f3300d) {
            if (bVar.f3185b != -1) {
                A(i, 4, 3, 0);
                this.f3302f.n(bVar.f3185b);
                this.f3302f.flush();
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void F(int i, long j) {
        if (!this.f3300d) {
            if (j != 0 && j <= 2147483647L) {
                A(i, 4, 8, 0);
                this.f3302f.n((int) j);
                this.f3302f.flush();
            } else {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final void G(int i, long j) {
        while (j > 0) {
            long min = Math.min(this.f3299c, j);
            j -= min;
            A(i, (int) min, 9, j == 0 ? 4 : 0);
            this.f3302f.d(this.f3298b, min);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f3300d = true;
        this.f3302f.close();
    }

    public final synchronized void flush() {
        if (!this.f3300d) {
            this.f3302f.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void y(t tVar) {
        d.j.b.d.d(tVar, "peerSettings");
        if (!this.f3300d) {
            int i = this.f3299c;
            int i2 = tVar.f3312a;
            if ((i2 & 32) != 0) {
                i = tVar.f3313b[5];
            }
            this.f3299c = i;
            int i3 = i2 & 2;
            int i4 = -1;
            if ((i3 != 0 ? tVar.f3313b[1] : -1) != -1) {
                d.b bVar = this.f3301e;
                if (i3 != 0) {
                    i4 = tVar.f3313b[1];
                }
                bVar.h = i4;
                int min = Math.min(i4, 16384);
                int i5 = bVar.f3205c;
                if (i5 != min) {
                    if (min < i5) {
                        bVar.f3203a = Math.min(bVar.f3203a, min);
                    }
                    bVar.f3204b = true;
                    bVar.f3205c = min;
                    int i6 = bVar.f3209g;
                    if (min < i6) {
                        if (min == 0) {
                            bVar.a();
                        } else {
                            bVar.b(i6 - min);
                        }
                    }
                }
            }
            A(0, 0, 4, 1);
            this.f3302f.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void z(boolean z, int i, e eVar, int i2) {
        if (!this.f3300d) {
            A(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                f fVar = this.f3302f;
                d.j.b.d.b(eVar);
                fVar.d(eVar, i2);
            }
        } else {
            throw new IOException("closed");
        }
    }
}
