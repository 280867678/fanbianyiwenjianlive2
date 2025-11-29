package p067e.p170j.p171a.p172a.p196r0;

import java.io.IOException;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;

/* renamed from: e.j.a.a.r0.t */
/* loaded from: classes.dex */
public final class EmptySampleStream implements SampleStream {
    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: a */
    public int mo7058a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z) {
        eVar.m8518e(4);
        return -4;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: a */
    public void mo7059a() throws IOException {
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    /* renamed from: d */
    public int mo7056d(long j) {
        return 0;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SampleStream
    public boolean isReady() {
        return true;
    }
}
