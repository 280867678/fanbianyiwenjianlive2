package tencent.p619t6;

import java.util.Collections;
import java.util.List;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.t6.e */
/* loaded from: classes.dex */
public final class Mp4WebvttSubtitle implements Subtitle {

    /* renamed from: a */
    public final List<Cue> f20470a;

    public Mp4WebvttSubtitle(List<Cue> list) {
        this.f20470a = Collections.unmodifiableList(list);
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: a */
    public int mo3392a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: b */
    public long mo3391b(int i) {
        C5817h0.m2460f(i == 0);
        return 0L;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: f */
    public List<Cue> mo3390f(long j) {
        return j >= 0 ? this.f20470a : Collections.emptyList();
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        return 1;
    }
}
