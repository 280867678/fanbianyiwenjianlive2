package e.j.a.a.m0.y;

import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.v;

/* compiled from: DtsReader.java */
/* loaded from: classes.dex */
public final class j implements l {

    /* renamed from: b  reason: collision with root package name */
    public final String f9624b;

    /* renamed from: c  reason: collision with root package name */
    public String f9625c;

    /* renamed from: d  reason: collision with root package name */
    public q f9626d;

    /* renamed from: f  reason: collision with root package name */
    public int f9628f;

    /* renamed from: g  reason: collision with root package name */
    public int f9629g;

    /* renamed from: h  reason: collision with root package name */
    public long f9630h;

    /* renamed from: i  reason: collision with root package name */
    public Format f9631i;
    public int j;
    public long k;

    /* renamed from: a  reason: collision with root package name */
    public final v f9623a = new v(new byte[18]);

    /* renamed from: e  reason: collision with root package name */
    public int f9627e = 0;

    public j(String str) {
        this.f9624b = str;
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        this.f9627e = 0;
        this.f9628f = 0;
        this.f9629g = 0;
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
    }

    public final boolean b(v vVar) {
        while (vVar.a() > 0) {
            this.f9629g <<= 8;
            this.f9629g |= vVar.u();
            if (e.j.a.a.i0.q.a(this.f9629g)) {
                byte[] bArr = this.f9623a.f10906a;
                int i2 = this.f9629g;
                bArr[0] = (byte) ((i2 >> 24) & 255);
                bArr[1] = (byte) ((i2 >> 16) & 255);
                bArr[2] = (byte) ((i2 >> 8) & 255);
                bArr[3] = (byte) (i2 & 255);
                this.f9628f = 4;
                this.f9629g = 0;
                return true;
            }
        }
        return false;
    }

    public final void c() {
        byte[] bArr = this.f9623a.f10906a;
        if (this.f9631i == null) {
            this.f9631i = e.j.a.a.i0.q.a(bArr, this.f9625c, this.f9624b, null);
            this.f9626d.a(this.f9631i);
        }
        this.j = e.j.a.a.i0.q.a(bArr);
        this.f9630h = (int) ((e.j.a.a.i0.q.d(bArr) * 1000000) / this.f9631i.v);
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9625c = dVar.b();
        this.f9626d = iVar.a(dVar.c(), 1);
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        this.k = j;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) {
        while (vVar.a() > 0) {
            int i2 = this.f9627e;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        int min = Math.min(vVar.a(), this.j - this.f9628f);
                        this.f9626d.a(vVar, min);
                        this.f9628f += min;
                        int i3 = this.f9628f;
                        int i4 = this.j;
                        if (i3 == i4) {
                            this.f9626d.a(this.k, 1, i4, 0, null);
                            this.k += this.f9630h;
                            this.f9627e = 0;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (a(vVar, this.f9623a.f10906a, 18)) {
                    c();
                    this.f9623a.e(0);
                    this.f9626d.a(this.f9623a, 18);
                    this.f9627e = 2;
                }
            } else if (b(vVar)) {
                this.f9627e = 1;
            }
        }
    }

    public final boolean a(v vVar, byte[] bArr, int i2) {
        int min = Math.min(vVar.a(), i2 - this.f9628f);
        vVar.a(bArr, this.f9628f, min);
        this.f9628f += min;
        return this.f9628f == i2;
    }
}
