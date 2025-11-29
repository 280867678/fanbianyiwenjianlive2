package p067e.p170j.p171a.p172a.p196r0.p201k0;

import com.google.android.exoplayer2.source.hls.SampleQueueMappingException;
import java.io.IOException;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.k0.m */
/* loaded from: classes.dex */
public final class HlsSampleStream implements SampleStream {

    /* renamed from: b */
    public final int f15366b;

    /* renamed from: c */
    public final HlsSampleStreamWrapper f15367c;

    /* renamed from: d */
    public int f15368d = -1;

    public HlsSampleStream(HlsSampleStreamWrapper nVar, int i) {
        this.f15367c = nVar;
        this.f15366b = i;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: a */
    public void mo7059a() throws IOException {
        if (this.f15368d != -2) {
            this.f15367c.m7247n();
            return;
        }
        throw new SampleQueueMappingException(this.f15367c.m7255e().m19093a(this.f15366b).m19095a(0).f3250h);
    }

    /* renamed from: b */
    public void m7282b() {
        Assertions.m6343a(this.f15368d == -1);
        this.f15368d = this.f15367c.m7279a(this.f15366b);
    }

    /* renamed from: c */
    public final boolean m7281c() {
        int i = this.f15368d;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    /* renamed from: d */
    public void m7280d() {
        if (this.f15368d != -1) {
            this.f15367c.m7258c(this.f15366b);
            this.f15368d = -1;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    public boolean isReady() {
        return this.f15368d == -3 || (m7281c() && this.f15367c.m7262b(this.f15368d));
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: d */
    public int mo7056d(long j) {
        if (m7281c()) {
            return this.f15367c.m7278a(this.f15368d, j);
        }
        return 0;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: a */
    public int mo7058a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
        if (m7281c()) {
            return this.f15367c.m7277a(this.f15368d, oVar, eVar, z);
        }
        return -3;
    }
}
