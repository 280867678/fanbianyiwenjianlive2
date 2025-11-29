package p067e.p170j.p171a.p172a.p205s0.p211q;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.s0.q.f */
/* loaded from: classes.dex */
public final class TtmlSubtitle implements Subtitle {

    /* renamed from: b */
    public final TtmlNode f15980b;

    /* renamed from: c */
    public final long[] f15981c;

    /* renamed from: d */
    public final Map<String, TtmlStyle> f15982d;

    /* renamed from: e */
    public final Map<String, TtmlRegion> f15983e;

    /* renamed from: f */
    public final Map<String, String> f15984f;

    public TtmlSubtitle(TtmlNode bVar, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, Map<String, String> map3) {
        this.f15980b = bVar;
        this.f15983e = map2;
        this.f15984f = map3;
        this.f15982d = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f15981c = bVar.m6802b();
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6685a(long j) {
        int a = C4643i0.m6248a(this.f15981c, j, false, false);
        if (a < this.f15981c.length) {
            return a;
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: b */
    public List<Cue> mo6684b(long j) {
        return this.f15980b.m6811a(j, this.f15982d, this.f15983e, this.f15984f);
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6687a() {
        return this.f15981c.length;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public long mo6686a(int i) {
        return this.f15981c[i];
    }
}
