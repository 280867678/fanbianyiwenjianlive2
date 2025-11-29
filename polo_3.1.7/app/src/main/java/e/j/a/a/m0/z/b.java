package e.j.a.a.m0.z;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.q;
import e.j.a.a.w0.e;
import java.io.IOException;
import java.util.List;

/* compiled from: WavExtractor.java */
/* loaded from: classes.dex */
public final class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public i f9771a;

    /* renamed from: b  reason: collision with root package name */
    public q f9772b;

    /* renamed from: c  reason: collision with root package name */
    public c f9773c;

    /* renamed from: d  reason: collision with root package name */
    public int f9774d;

    /* renamed from: e  reason: collision with root package name */
    public int f9775e;

    static {
        a aVar = a.f9770a;
    }

    public static /* synthetic */ g[] a() {
        return new g[]{new b()};
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        return d.a(hVar) != null;
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.f9771a = iVar;
        this.f9772b = iVar.a(0, 1);
        this.f9773c = null;
        iVar.a();
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.f9775e = 0;
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        if (this.f9773c == null) {
            this.f9773c = d.a(hVar);
            c cVar = this.f9773c;
            if (cVar != null) {
                this.f9772b.a(Format.a((String) null, "audio/raw", (String) null, cVar.d(), 32768, this.f9773c.h(), this.f9773c.i(), this.f9773c.g(), (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f9774d = this.f9773c.e();
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (!this.f9773c.j()) {
            d.a(hVar, this.f9773c);
            this.f9771a.a(this.f9773c);
        }
        long f2 = this.f9773c.f();
        e.b(f2 != -1);
        long position = f2 - hVar.getPosition();
        if (position <= 0) {
            return -1;
        }
        int a2 = this.f9772b.a(hVar, (int) Math.min(32768 - this.f9775e, position), true);
        if (a2 != -1) {
            this.f9775e += a2;
        }
        int i2 = this.f9775e / this.f9774d;
        if (i2 > 0) {
            long a3 = this.f9773c.a(hVar.getPosition() - this.f9775e);
            int i3 = i2 * this.f9774d;
            this.f9775e -= i3;
            this.f9772b.a(a3, 1, i3, this.f9775e, null);
        }
        return a2 == -1 ? -1 : 0;
    }
}
