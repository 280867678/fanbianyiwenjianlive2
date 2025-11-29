package e.j.a.a.m0.y;

import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.i;
import e.j.a.a.m0.m;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.v;
import java.util.List;

/* compiled from: MpegAudioReader.java */
/* loaded from: classes.dex */
public final class r implements l {

    /* renamed from: a  reason: collision with root package name */
    public final v f9712a;

    /* renamed from: b  reason: collision with root package name */
    public final m f9713b;

    /* renamed from: c  reason: collision with root package name */
    public final String f9714c;

    /* renamed from: d  reason: collision with root package name */
    public String f9715d;

    /* renamed from: e  reason: collision with root package name */
    public q f9716e;

    /* renamed from: f  reason: collision with root package name */
    public int f9717f;

    /* renamed from: g  reason: collision with root package name */
    public int f9718g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f9719h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f9720i;
    public long j;
    public int k;
    public long l;

    public r() {
        this(null);
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        this.f9717f = 0;
        this.f9718g = 0;
        this.f9720i = false;
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
    }

    public final void b(v vVar) {
        byte[] bArr = vVar.f10906a;
        int d2 = vVar.d();
        for (int c2 = vVar.c(); c2 < d2; c2++) {
            boolean z = (bArr[c2] & Constants.UNKNOWN) == 255;
            boolean z2 = this.f9720i && (bArr[c2] & 224) == 224;
            this.f9720i = z;
            if (z2) {
                vVar.e(c2 + 1);
                this.f9720i = false;
                this.f9712a.f10906a[1] = bArr[c2];
                this.f9718g = 2;
                this.f9717f = 1;
                return;
            }
        }
        vVar.e(d2);
    }

    public final void c(v vVar) {
        int min = Math.min(vVar.a(), this.k - this.f9718g);
        this.f9716e.a(vVar, min);
        this.f9718g += min;
        int i2 = this.f9718g;
        int i3 = this.k;
        if (i2 >= i3) {
            this.f9716e.a(this.l, 1, i3, 0, null);
            this.l += this.j;
            this.f9718g = 0;
            this.f9717f = 0;
        }
    }

    public final void d(v vVar) {
        int min = Math.min(vVar.a(), 4 - this.f9718g);
        vVar.a(this.f9712a.f10906a, this.f9718g, min);
        this.f9718g += min;
        if (this.f9718g >= 4) {
            this.f9712a.e(0);
            if (!m.a(this.f9712a.i(), this.f9713b)) {
                this.f9718g = 0;
                this.f9717f = 1;
                return;
            }
            m mVar = this.f9713b;
            this.k = mVar.f9234c;
            if (!this.f9719h) {
                int i2 = mVar.f9235d;
                this.j = (mVar.f9238g * 1000000) / i2;
                this.f9716e.a(Format.a(this.f9715d, mVar.f9233b, (String) null, -1, 4096, mVar.f9236e, i2, (List<byte[]>) null, (DrmInitData) null, 0, this.f9714c));
                this.f9719h = true;
            }
            this.f9712a.e(0);
            this.f9716e.a(this.f9712a, 4);
            this.f9717f = 2;
        }
    }

    public r(String str) {
        this.f9717f = 0;
        this.f9712a = new v(4);
        this.f9712a.f10906a[0] = -1;
        this.f9713b = new m();
        this.f9714c = str;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9715d = dVar.b();
        this.f9716e = iVar.a(dVar.c(), 1);
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        this.l = j;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) {
        while (vVar.a() > 0) {
            int i2 = this.f9717f;
            if (i2 == 0) {
                b(vVar);
            } else if (i2 == 1) {
                d(vVar);
            } else if (i2 == 2) {
                c(vVar);
            } else {
                throw new IllegalStateException();
            }
        }
    }
}
