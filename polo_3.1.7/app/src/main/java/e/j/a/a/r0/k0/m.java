package e.j.a.a.r0.k0;

import com.google.android.exoplayer2.source.hls.SampleQueueMappingException;
import e.j.a.a.o;
import e.j.a.a.r0.d0;
import e.j.a.a.w0.e;
import java.io.IOException;

/* compiled from: HlsSampleStream.java */
/* loaded from: classes.dex */
public final class m implements d0 {

    /* renamed from: b  reason: collision with root package name */
    public final int f10172b;

    /* renamed from: c  reason: collision with root package name */
    public final n f10173c;

    /* renamed from: d  reason: collision with root package name */
    public int f10174d = -1;

    public m(n nVar, int i2) {
        this.f10173c = nVar;
        this.f10172b = i2;
    }

    @Override // e.j.a.a.r0.d0
    public void a() throws IOException {
        if (this.f10174d != -2) {
            this.f10173c.n();
            return;
        }
        throw new SampleQueueMappingException(this.f10173c.e().a(this.f10172b).a(0).f2379h);
    }

    public void b() {
        e.a(this.f10174d == -1);
        this.f10174d = this.f10173c.a(this.f10172b);
    }

    public final boolean c() {
        int i2 = this.f10174d;
        return (i2 == -1 || i2 == -3 || i2 == -2) ? false : true;
    }

    public void d() {
        if (this.f10174d != -1) {
            this.f10173c.c(this.f10172b);
            this.f10174d = -1;
        }
    }

    @Override // e.j.a.a.r0.d0
    public boolean isReady() {
        return this.f10174d == -3 || (c() && this.f10173c.b(this.f10174d));
    }

    @Override // e.j.a.a.r0.d0
    public int d(long j) {
        if (c()) {
            return this.f10173c.a(this.f10174d, j);
        }
        return 0;
    }

    @Override // e.j.a.a.r0.d0
    public int a(o oVar, e.j.a.a.j0.e eVar, boolean z) {
        if (c()) {
            return this.f10173c.a(this.f10174d, oVar, eVar, z);
        }
        return -3;
    }
}
