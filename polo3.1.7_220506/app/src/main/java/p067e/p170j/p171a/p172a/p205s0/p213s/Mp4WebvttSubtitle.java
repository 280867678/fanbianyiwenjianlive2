package p067e.p170j.p171a.p172a.p205s0.p213s;

import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.s0.s.c */
/* loaded from: classes.dex */
public final class Mp4WebvttSubtitle implements Subtitle {

    /* renamed from: b */
    public final List<Cue> f16004b;

    public Mp4WebvttSubtitle(List<Cue> list) {
        this.f16004b = Collections.unmodifiableList(list);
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
        return j >= 0 ? this.f16004b : Collections.emptyList();
    }
}
