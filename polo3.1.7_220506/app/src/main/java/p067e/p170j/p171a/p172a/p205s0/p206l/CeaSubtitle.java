package p067e.p170j.p171a.p172a.p205s0.p206l;

import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.s0.l.f */
/* loaded from: classes.dex */
public final class CeaSubtitle implements Subtitle {

    /* renamed from: b */
    public final List<Cue> f15849b;

    public CeaSubtitle(List<Cue> list) {
        this.f15849b = list;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6687a() {
        return 1;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6685a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public long mo6686a(int i) {
        Assertions.m6343a(i == 0);
        return 0L;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: b */
    public List<Cue> mo6684b(long j) {
        return j >= 0 ? this.f15849b : Collections.emptyList();
    }
}
