package tencent.p804z5;

import tencent.p679v4.FormatHolder;
import tencent.p803z4.DecoderInputBuffer;

/* renamed from: tencent.z5.u */
/* loaded from: classes.dex */
public final class EmptySampleStream implements SampleStream {
    @Override // tencent.p804z5.SampleStream
    /* renamed from: a */
    public void mo234a() {
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: g */
    public boolean mo233g() {
        return true;
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: i */
    public int mo232i(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
        fVar.f26930a = 4;
        return -4;
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: q */
    public int mo231q(long j) {
        return 0;
    }
}
