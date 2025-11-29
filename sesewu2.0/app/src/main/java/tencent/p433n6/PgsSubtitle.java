package tencent.p433n6;

import java.util.List;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;

/* renamed from: tencent.n6.b */
/* loaded from: classes.dex */
public final class PgsSubtitle implements Subtitle {

    /* renamed from: a */
    public final List<Cue> f14667a;

    public PgsSubtitle(List<Cue> list) {
        this.f14667a = list;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: a */
    public int mo3392a(long j) {
        return -1;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: b */
    public long mo3391b(int i) {
        return 0L;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: f */
    public List<Cue> mo3390f(long j) {
        return this.f14667a;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        return 1;
    }
}
