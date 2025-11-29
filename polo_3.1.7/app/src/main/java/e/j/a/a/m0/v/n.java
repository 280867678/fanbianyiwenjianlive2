package e.j.a.a.m0.v;

import e.j.a.a.m0.h;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: TrackFragment.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public e f9457a;

    /* renamed from: b  reason: collision with root package name */
    public long f9458b;

    /* renamed from: c  reason: collision with root package name */
    public long f9459c;

    /* renamed from: d  reason: collision with root package name */
    public long f9460d;

    /* renamed from: e  reason: collision with root package name */
    public int f9461e;

    /* renamed from: f  reason: collision with root package name */
    public int f9462f;

    /* renamed from: g  reason: collision with root package name */
    public long[] f9463g;

    /* renamed from: h  reason: collision with root package name */
    public int[] f9464h;

    /* renamed from: i  reason: collision with root package name */
    public int[] f9465i;
    public int[] j;
    public long[] k;
    public boolean[] l;
    public boolean m;
    public boolean[] n;
    public m o;
    public int p;
    public v q;
    public boolean r;
    public long s;

    public void a() {
        this.f9461e = 0;
        this.s = 0L;
        this.m = false;
        this.r = false;
        this.o = null;
    }

    public void b(int i2) {
        v vVar = this.q;
        if (vVar == null || vVar.d() < i2) {
            this.q = new v(i2);
        }
        this.p = i2;
        this.m = true;
        this.r = true;
    }

    public boolean c(int i2) {
        return this.m && this.n[i2];
    }

    public void a(int i2, int i3) {
        this.f9461e = i2;
        this.f9462f = i3;
        int[] iArr = this.f9464h;
        if (iArr == null || iArr.length < i2) {
            this.f9463g = new long[i2];
            this.f9464h = new int[i2];
        }
        int[] iArr2 = this.f9465i;
        if (iArr2 == null || iArr2.length < i3) {
            int i4 = (i3 * 125) / 100;
            this.f9465i = new int[i4];
            this.j = new int[i4];
            this.k = new long[i4];
            this.l = new boolean[i4];
            this.n = new boolean[i4];
        }
    }

    public void a(h hVar) throws IOException, InterruptedException {
        hVar.readFully(this.q.f10906a, 0, this.p);
        this.q.e(0);
        this.r = false;
    }

    public void a(v vVar) {
        vVar.a(this.q.f10906a, 0, this.p);
        this.q.e(0);
        this.r = false;
    }

    public long a(int i2) {
        return this.k[i2] + this.j[i2];
    }
}
