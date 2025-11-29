package e.j.a.a.m0.y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.tencent.beacon.pack.JceStruct;
import e.j.a.a.i0.g;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import java.util.List;

/* compiled from: Ac3Reader.java */
/* loaded from: classes.dex */
public final class f implements l {

    /* renamed from: a  reason: collision with root package name */
    public final u f9592a;

    /* renamed from: b  reason: collision with root package name */
    public final v f9593b;

    /* renamed from: c  reason: collision with root package name */
    public final String f9594c;

    /* renamed from: d  reason: collision with root package name */
    public String f9595d;

    /* renamed from: e  reason: collision with root package name */
    public q f9596e;

    /* renamed from: f  reason: collision with root package name */
    public int f9597f;

    /* renamed from: g  reason: collision with root package name */
    public int f9598g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f9599h;

    /* renamed from: i  reason: collision with root package name */
    public long f9600i;
    public Format j;
    public int k;
    public long l;

    public f() {
        this(null);
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        this.f9597f = 0;
        this.f9598g = 0;
        this.f9599h = false;
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
    }

    public final boolean b(v vVar) {
        while (true) {
            boolean z = false;
            if (vVar.a() <= 0) {
                return false;
            }
            if (!this.f9599h) {
                if (vVar.u() == 11) {
                    z = true;
                }
                this.f9599h = z;
            } else {
                int u = vVar.u();
                if (u == 119) {
                    this.f9599h = false;
                    return true;
                }
                if (u == 11) {
                    z = true;
                }
                this.f9599h = z;
            }
        }
    }

    public final void c() {
        this.f9592a.b(0);
        g.b a2 = g.a(this.f9592a);
        Format format = this.j;
        if (!(format != null && a2.f8965c == format.u && a2.f8964b == format.v && a2.f8963a == format.f2379h)) {
            this.j = Format.a(this.f9595d, a2.f8963a, (String) null, -1, -1, a2.f8965c, a2.f8964b, (List<byte[]>) null, (DrmInitData) null, 0, this.f9594c);
            this.f9596e.a(this.j);
        }
        this.k = a2.f8966d;
        this.f9600i = (a2.f8967e * 1000000) / this.j.v;
    }

    public f(String str) {
        this.f9592a = new u(new byte[128]);
        this.f9593b = new v(this.f9592a.f10902a);
        this.f9597f = 0;
        this.f9594c = str;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9595d = dVar.b();
        this.f9596e = iVar.a(dVar.c(), 1);
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        this.l = j;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) {
        while (vVar.a() > 0) {
            int i2 = this.f9597f;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        int min = Math.min(vVar.a(), this.k - this.f9598g);
                        this.f9596e.a(vVar, min);
                        this.f9598g += min;
                        int i3 = this.f9598g;
                        int i4 = this.k;
                        if (i3 == i4) {
                            this.f9596e.a(this.l, 1, i4, 0, null);
                            this.l += this.f9600i;
                            this.f9597f = 0;
                        }
                    }
                } else if (a(vVar, this.f9593b.f10906a, 128)) {
                    c();
                    this.f9593b.e(0);
                    this.f9596e.a(this.f9593b, 128);
                    this.f9597f = 2;
                }
            } else if (b(vVar)) {
                this.f9597f = 1;
                byte[] bArr = this.f9593b.f10906a;
                bArr[0] = JceStruct.STRUCT_END;
                bArr[1] = 119;
                this.f9598g = 2;
            }
        }
    }

    public final boolean a(v vVar, byte[] bArr, int i2) {
        int min = Math.min(vVar.a(), i2 - this.f9598g);
        vVar.a(bArr, this.f9598g, min);
        this.f9598g += min;
        return this.f9598g == i2;
    }
}
