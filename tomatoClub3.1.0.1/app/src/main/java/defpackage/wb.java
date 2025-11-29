package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: DefaultEbmlReader.java */
/* renamed from: wb  reason: default package */
/* loaded from: classes.dex */
final class wb implements xb {
    private final byte[] a = new byte[8];
    private final ArrayDeque<b> b = new ArrayDeque<>();
    private final bc c = new bc();
    private yb d;
    private int e;
    private int f;
    private long g;

    /* compiled from: DefaultEbmlReader.java */
    /* renamed from: wb$b */
    /* loaded from: classes.dex */
    private static final class b {
        private final int a;
        private final long b;

        private b(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    private long b(lb lbVar) throws IOException, InterruptedException {
        lbVar.c();
        while (true) {
            lbVar.a(this.a, 0, 4);
            int a2 = bc.a(this.a[0]);
            if (a2 != -1 && a2 <= 4) {
                int a3 = (int) bc.a(this.a, a2, false);
                if (this.d.c(a3)) {
                    lbVar.c(a2);
                    return a3;
                }
            }
            lbVar.c(1);
        }
    }

    private String c(lb lbVar, int i) throws IOException, InterruptedException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        lbVar.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // defpackage.xb
    public void a(yb ybVar) {
        this.d = ybVar;
    }

    @Override // defpackage.xb
    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.b();
    }

    @Override // defpackage.xb
    public boolean a(lb lbVar) throws IOException, InterruptedException {
        com.google.android.exoplayer2.util.a.b(this.d != null);
        while (true) {
            if (this.b.isEmpty() || lbVar.getPosition() < this.b.peek().b) {
                if (this.e == 0) {
                    long a2 = this.c.a(lbVar, true, false, 4);
                    if (a2 == -2) {
                        a2 = b(lbVar);
                    }
                    if (a2 == -1) {
                        return false;
                    }
                    this.f = (int) a2;
                    this.e = 1;
                }
                if (this.e == 1) {
                    this.g = this.c.a(lbVar, false, true, 8);
                    this.e = 2;
                }
                int b2 = this.d.b(this.f);
                if (b2 == 0) {
                    lbVar.c((int) this.g);
                    this.e = 0;
                } else if (b2 == 1) {
                    long position = lbVar.getPosition();
                    this.b.push(new b(this.f, this.g + position));
                    this.d.a(this.f, position, this.g);
                    this.e = 0;
                    return true;
                } else if (b2 == 2) {
                    long j = this.g;
                    if (j <= 8) {
                        this.d.a(this.f, b(lbVar, (int) j));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid integer size: " + this.g);
                } else if (b2 == 3) {
                    long j2 = this.g;
                    if (j2 <= 2147483647L) {
                        this.d.a(this.f, c(lbVar, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("String element size: " + this.g);
                } else if (b2 == 4) {
                    this.d.a(this.f, (int) this.g, lbVar);
                    this.e = 0;
                    return true;
                } else if (b2 == 5) {
                    long j3 = this.g;
                    if (j3 == 4 || j3 == 8) {
                        this.d.a(this.f, a(lbVar, (int) this.g));
                        this.e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid float size: " + this.g);
                } else {
                    throw new ParserException("Invalid element type " + b2);
                }
            } else {
                this.d.a(this.b.pop().a);
                return true;
            }
        }
    }

    private long b(lb lbVar, int i) throws IOException, InterruptedException {
        lbVar.readFully(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.a[i2] & 255);
        }
        return j;
    }

    private double a(lb lbVar, int i) throws IOException, InterruptedException {
        long b2 = b(lbVar, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) b2);
        }
        return Double.longBitsToDouble(b2);
    }
}
