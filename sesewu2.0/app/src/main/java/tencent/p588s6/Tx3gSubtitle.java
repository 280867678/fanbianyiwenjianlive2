package tencent.p588s6;

import java.util.Collections;
import java.util.List;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.s6.b */
/* loaded from: classes.dex */
public final class Tx3gSubtitle implements Subtitle {

    /* renamed from: b */
    public static final Tx3gSubtitle f20128b = new Tx3gSubtitle();

    /* renamed from: a */
    public final List<Cue> f20129a;

    public Tx3gSubtitle(Cue bVar) {
        this.f20129a = Collections.singletonList(bVar);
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
        return j >= 0 ? this.f20129a : Collections.emptyList();
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        return 1;
    }

    public Tx3gSubtitle() {
        this.f20129a = Collections.emptyList();
    }
}
