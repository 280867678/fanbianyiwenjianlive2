package e.j.a.a.m0.t;

import com.flurry.android.Constants;
import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.h;
import e.j.a.a.w0.e;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: DefaultEbmlReader.java */
/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f9282a = new byte[8];

    /* renamed from: b  reason: collision with root package name */
    public final ArrayDeque<C0092b> f9283b = new ArrayDeque<>();

    /* renamed from: c  reason: collision with root package name */
    public final g f9284c = new g();

    /* renamed from: d  reason: collision with root package name */
    public d f9285d;

    /* renamed from: e  reason: collision with root package name */
    public int f9286e;

    /* renamed from: f  reason: collision with root package name */
    public int f9287f;

    /* renamed from: g  reason: collision with root package name */
    public long f9288g;

    /* compiled from: DefaultEbmlReader.java */
    /* renamed from: e.j.a.a.m0.t.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0092b {

        /* renamed from: a  reason: collision with root package name */
        public final int f9289a;

        /* renamed from: b  reason: collision with root package name */
        public final long f9290b;

        public C0092b(int i2, long j) {
            this.f9289a = i2;
            this.f9290b = j;
        }
    }

    @Override // e.j.a.a.m0.t.c
    public void a(d dVar) {
        this.f9285d = dVar;
    }

    public final long b(h hVar) throws IOException, InterruptedException {
        hVar.c();
        while (true) {
            hVar.a(this.f9282a, 0, 4);
            int a2 = g.a(this.f9282a[0]);
            if (a2 != -1 && a2 <= 4) {
                int a3 = (int) g.a(this.f9282a, a2, false);
                if (this.f9285d.c(a3)) {
                    hVar.c(a2);
                    return a3;
                }
            }
            hVar.c(1);
        }
    }

    public final String c(h hVar, int i2) throws IOException, InterruptedException {
        if (i2 == 0) {
            return "";
        }
        byte[] bArr = new byte[i2];
        hVar.readFully(bArr, 0, i2);
        while (i2 > 0 && bArr[i2 - 1] == 0) {
            i2--;
        }
        return new String(bArr, 0, i2);
    }

    @Override // e.j.a.a.m0.t.c
    public void reset() {
        this.f9286e = 0;
        this.f9283b.clear();
        this.f9284c.b();
    }

    @Override // e.j.a.a.m0.t.c
    public boolean a(h hVar) throws IOException, InterruptedException {
        e.b(this.f9285d != null);
        while (true) {
            if (this.f9283b.isEmpty() || hVar.getPosition() < this.f9283b.peek().f9290b) {
                if (this.f9286e == 0) {
                    long a2 = this.f9284c.a(hVar, true, false, 4);
                    if (a2 == -2) {
                        a2 = b(hVar);
                    }
                    if (a2 == -1) {
                        return false;
                    }
                    this.f9287f = (int) a2;
                    this.f9286e = 1;
                }
                if (this.f9286e == 1) {
                    this.f9288g = this.f9284c.a(hVar, false, true, 8);
                    this.f9286e = 2;
                }
                int b2 = this.f9285d.b(this.f9287f);
                if (b2 == 0) {
                    hVar.c((int) this.f9288g);
                    this.f9286e = 0;
                } else if (b2 == 1) {
                    long position = hVar.getPosition();
                    this.f9283b.push(new C0092b(this.f9287f, this.f9288g + position));
                    this.f9285d.a(this.f9287f, position, this.f9288g);
                    this.f9286e = 0;
                    return true;
                } else if (b2 == 2) {
                    long j = this.f9288g;
                    if (j <= 8) {
                        this.f9285d.a(this.f9287f, b(hVar, (int) j));
                        this.f9286e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid integer size: " + this.f9288g);
                } else if (b2 == 3) {
                    long j2 = this.f9288g;
                    if (j2 <= 2147483647L) {
                        this.f9285d.a(this.f9287f, c(hVar, (int) j2));
                        this.f9286e = 0;
                        return true;
                    }
                    throw new ParserException("String element size: " + this.f9288g);
                } else if (b2 == 4) {
                    this.f9285d.a(this.f9287f, (int) this.f9288g, hVar);
                    this.f9286e = 0;
                    return true;
                } else if (b2 == 5) {
                    long j3 = this.f9288g;
                    if (j3 == 4 || j3 == 8) {
                        this.f9285d.a(this.f9287f, a(hVar, (int) this.f9288g));
                        this.f9286e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid float size: " + this.f9288g);
                } else {
                    throw new ParserException("Invalid element type " + b2);
                }
            } else {
                this.f9285d.a(this.f9283b.pop().f9289a);
                return true;
            }
        }
    }

    public final long b(h hVar, int i2) throws IOException, InterruptedException {
        hVar.readFully(this.f9282a, 0, i2);
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j = (j << 8) | (this.f9282a[i3] & Constants.UNKNOWN);
        }
        return j;
    }

    public final double a(h hVar, int i2) throws IOException, InterruptedException {
        long b2 = b(hVar, i2);
        if (i2 == 4) {
            return Float.intBitsToFloat((int) b2);
        }
        return Double.longBitsToDouble(b2);
    }
}
