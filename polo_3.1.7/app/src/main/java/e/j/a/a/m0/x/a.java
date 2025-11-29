package e.j.a.a.m0.x;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: RawCcExtractor.java */
/* loaded from: classes.dex */
public final class a implements g {

    /* renamed from: i  reason: collision with root package name */
    public static final int f9533i = i0.b("RCC\u0001");

    /* renamed from: a  reason: collision with root package name */
    public final Format f9534a;

    /* renamed from: c  reason: collision with root package name */
    public q f9536c;

    /* renamed from: e  reason: collision with root package name */
    public int f9538e;

    /* renamed from: f  reason: collision with root package name */
    public long f9539f;

    /* renamed from: g  reason: collision with root package name */
    public int f9540g;

    /* renamed from: h  reason: collision with root package name */
    public int f9541h;

    /* renamed from: b  reason: collision with root package name */
    public final v f9535b = new v(9);

    /* renamed from: d  reason: collision with root package name */
    public int f9537d = 0;

    public a(Format format) {
        this.f9534a = format;
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        iVar.a(new o.b(-9223372036854775807L));
        this.f9536c = iVar.a(0, 3);
        iVar.a();
        this.f9536c.a(this.f9534a);
    }

    public final boolean b(h hVar) throws IOException, InterruptedException {
        this.f9535b.C();
        if (!hVar.a(this.f9535b.f10906a, 0, 8, true)) {
            return false;
        }
        if (this.f9535b.i() == f9533i) {
            this.f9538e = this.f9535b.u();
            return true;
        }
        throw new IOException("Input not RawCC");
    }

    public final void c(h hVar) throws IOException, InterruptedException {
        while (this.f9540g > 0) {
            this.f9535b.C();
            hVar.readFully(this.f9535b.f10906a, 0, 3);
            this.f9536c.a(this.f9535b, 3);
            this.f9541h += 3;
            this.f9540g--;
        }
        int i2 = this.f9541h;
        if (i2 > 0) {
            this.f9536c.a(this.f9539f, 1, i2, 0, null);
        }
    }

    public final boolean d(h hVar) throws IOException, InterruptedException {
        this.f9535b.C();
        int i2 = this.f9538e;
        if (i2 == 0) {
            if (!hVar.a(this.f9535b.f10906a, 0, 5, true)) {
                return false;
            }
            this.f9539f = (this.f9535b.w() * 1000) / 45;
        } else if (i2 != 1) {
            throw new ParserException("Unsupported version number: " + this.f9538e);
        } else if (!hVar.a(this.f9535b.f10906a, 0, 9, true)) {
            return false;
        } else {
            this.f9539f = this.f9535b.q();
        }
        this.f9540g = this.f9535b.u();
        this.f9541h = 0;
        return true;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        this.f9535b.C();
        hVar.a(this.f9535b.f10906a, 0, 8);
        return this.f9535b.i() == f9533i;
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        while (true) {
            int i2 = this.f9537d;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        c(hVar);
                        this.f9537d = 1;
                        return 0;
                    }
                    throw new IllegalStateException();
                } else if (d(hVar)) {
                    this.f9537d = 2;
                } else {
                    this.f9537d = 0;
                    return -1;
                }
            } else if (!b(hVar)) {
                return -1;
            } else {
                this.f9537d = 1;
            }
        }
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.f9537d = 0;
    }
}
