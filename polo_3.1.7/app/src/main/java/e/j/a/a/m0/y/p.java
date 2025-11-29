package e.j.a.a.m0.y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.v;

/* compiled from: Id3Reader.java */
/* loaded from: classes.dex */
public final class p implements l {

    /* renamed from: a  reason: collision with root package name */
    public final v f9697a = new v(10);

    /* renamed from: b  reason: collision with root package name */
    public q f9698b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9699c;

    /* renamed from: d  reason: collision with root package name */
    public long f9700d;

    /* renamed from: e  reason: collision with root package name */
    public int f9701e;

    /* renamed from: f  reason: collision with root package name */
    public int f9702f;

    @Override // e.j.a.a.m0.y.l
    public void a() {
        this.f9699c = false;
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
        int i2;
        if (this.f9699c && (i2 = this.f9701e) != 0 && this.f9702f == i2) {
            this.f9698b.a(this.f9700d, 1, i2, 0, null);
            this.f9699c = false;
        }
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9698b = iVar.a(dVar.c(), 4);
        this.f9698b.a(Format.a(dVar.b(), "application/id3", (String) null, -1, (DrmInitData) null));
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        if ((i2 & 4) != 0) {
            this.f9699c = true;
            this.f9700d = j;
            this.f9701e = 0;
            this.f9702f = 0;
        }
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) {
        if (this.f9699c) {
            int a2 = vVar.a();
            int i2 = this.f9702f;
            if (i2 < 10) {
                int min = Math.min(a2, 10 - i2);
                System.arraycopy(vVar.f10906a, vVar.c(), this.f9697a.f10906a, this.f9702f, min);
                if (this.f9702f + min == 10) {
                    this.f9697a.e(0);
                    if (73 == this.f9697a.u() && 68 == this.f9697a.u() && 51 == this.f9697a.u()) {
                        this.f9697a.f(3);
                        this.f9701e = this.f9697a.t() + 10;
                    } else {
                        o.d("Id3Reader", "Discarding invalid ID3 tag");
                        this.f9699c = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(a2, this.f9701e - this.f9702f);
            this.f9698b.a(vVar, min2);
            this.f9702f += min2;
        }
    }
}
