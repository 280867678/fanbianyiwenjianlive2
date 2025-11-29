package e.j.a.a.m0.w;

import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.h;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: OggPageHeader.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: i  reason: collision with root package name */
    public static final int f9498i = i0.b("OggS");

    /* renamed from: a  reason: collision with root package name */
    public int f9499a;

    /* renamed from: b  reason: collision with root package name */
    public int f9500b;

    /* renamed from: c  reason: collision with root package name */
    public long f9501c;

    /* renamed from: d  reason: collision with root package name */
    public int f9502d;

    /* renamed from: e  reason: collision with root package name */
    public int f9503e;

    /* renamed from: f  reason: collision with root package name */
    public int f9504f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f9505g = new int[255];

    /* renamed from: h  reason: collision with root package name */
    public final v f9506h = new v(255);

    public void a() {
        this.f9499a = 0;
        this.f9500b = 0;
        this.f9501c = 0L;
        this.f9502d = 0;
        this.f9503e = 0;
        this.f9504f = 0;
    }

    public boolean a(h hVar, boolean z) throws IOException, InterruptedException {
        this.f9506h.C();
        a();
        if (!(hVar.a() == -1 || hVar.a() - hVar.b() >= 27) || !hVar.b(this.f9506h.f10906a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        } else if (this.f9506h.w() == f9498i) {
            this.f9499a = this.f9506h.u();
            if (this.f9499a == 0) {
                this.f9500b = this.f9506h.u();
                this.f9501c = this.f9506h.m();
                this.f9506h.n();
                this.f9506h.n();
                this.f9506h.n();
                this.f9502d = this.f9506h.u();
                this.f9503e = this.f9502d + 27;
                this.f9506h.C();
                hVar.a(this.f9506h.f10906a, 0, this.f9502d);
                for (int i2 = 0; i2 < this.f9502d; i2++) {
                    this.f9505g[i2] = this.f9506h.u();
                    this.f9504f += this.f9505g[i2];
                }
                return true;
            } else if (z) {
                return false;
            } else {
                throw new ParserException("unsupported bit stream revision");
            }
        } else if (z) {
            return false;
        } else {
            throw new ParserException("expected OggS capture pattern at begin of page");
        }
    }
}
