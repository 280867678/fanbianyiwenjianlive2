package p067e.p170j.p171a.p172a.p205s0.p207m;

import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;

/* renamed from: e.j.a.a.s0.m.c */
/* loaded from: classes.dex */
public final class DvbSubtitle implements Subtitle {

    /* renamed from: b */
    public final List<Cue> f15902b;

    public DvbSubtitle(List<Cue> list) {
        this.f15902b = list;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6687a() {
        return 1;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6685a(long j) {
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public long mo6686a(int i) {
        return 0L;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: b */
    public List<Cue> mo6684b(long j) {
        return this.f15902b;
    }
}
