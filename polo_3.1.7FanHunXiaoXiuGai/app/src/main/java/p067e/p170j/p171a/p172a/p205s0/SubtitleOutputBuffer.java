package p067e.p170j.p171a.p172a.p205s0;

import android.support.p004v7.widget.RecyclerView;
import java.util.List;
import p067e.p170j.p171a.p172a.p175j0.OutputBuffer;

/* renamed from: e.j.a.a.s0.i */
/* loaded from: classes.dex */
public abstract class SubtitleOutputBuffer extends OutputBuffer implements Subtitle {

    /* renamed from: e */
    public Subtitle f15749e;

    /* renamed from: f */
    public long f15750f;

    /* renamed from: a */
    public void m6963a(long j, Subtitle eVar, long j2) {
        this.f13671c = j;
        this.f15749e = eVar;
        if (j2 == RecyclerView.FOREVER_NS) {
            j2 = this.f13671c;
        }
        this.f15750f = j2;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: b */
    public List<Cue> mo6684b(long j) {
        return this.f15749e.mo6684b(j - this.f15750f);
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.Buffer
    /* renamed from: b */
    public void mo6962b() {
        super.mo6962b();
        this.f15749e = null;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6687a() {
        return this.f15749e.mo6687a();
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public long mo6686a(int i) {
        return this.f15749e.mo6686a(i) + this.f15750f;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6685a(long j) {
        return this.f15749e.mo6685a(j - this.f15750f);
    }
}
