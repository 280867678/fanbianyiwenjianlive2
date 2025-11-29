package tencent.p340k6;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Objects;
import tencent.p803z4.OutputBuffer;

/* renamed from: tencent.k6.j */
/* loaded from: classes.dex */
public abstract class SubtitleOutputBuffer extends OutputBuffer implements Subtitle {

    /* renamed from: c */
    public Subtitle f12601c;

    /* renamed from: d */
    public long f12602d;

    @Override // tencent.p340k6.Subtitle
    /* renamed from: a */
    public int mo3392a(long j) {
        Subtitle eVar = this.f12601c;
        Objects.requireNonNull(eVar);
        return eVar.mo3392a(j - this.f12602d);
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: b */
    public long mo3391b(int i) {
        Subtitle eVar = this.f12601c;
        Objects.requireNonNull(eVar);
        return eVar.mo3391b(i) + this.f12602d;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: f */
    public List<Cue> mo3390f(long j) {
        Subtitle eVar = this.f12601c;
        Objects.requireNonNull(eVar);
        return eVar.mo3390f(j - this.f12602d);
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        Subtitle eVar = this.f12601c;
        Objects.requireNonNull(eVar);
        return eVar.mo3389g();
    }

    /* renamed from: o */
    public void m7455o() {
        this.f26930a = 0;
        this.f12601c = null;
    }

    /* renamed from: p */
    public void m7454p(long j, Subtitle eVar, long j2) {
        this.f26966b = j;
        this.f12601c = eVar;
        if (j2 != RecyclerView.FOREVER_NS) {
            j = j2;
        }
        this.f12602d = j;
    }
}
