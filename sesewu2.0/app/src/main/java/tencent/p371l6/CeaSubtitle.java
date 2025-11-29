package tencent.p371l6;

import java.util.Collections;
import java.util.List;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.l6.f */
/* loaded from: classes.dex */
public final class CeaSubtitle implements Subtitle {

    /* renamed from: a */
    public final List<Cue> f13233a;

    public CeaSubtitle(List<Cue> list) {
        this.f13233a = list;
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
        return j >= 0 ? this.f13233a : Collections.emptyList();
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        return 1;
    }
}
