package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.decoder.OutputBuffer;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.g */
/* loaded from: classes.dex */
public abstract class SubtitleOutputBuffer extends OutputBuffer implements Subtitle {

    /* renamed from: c */
    private Subtitle f19383c;

    /* renamed from: d */
    private long f19384d;

    @Override // com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: e */
    public abstract void mo23759e();

    /* renamed from: a */
    public void m23760a(long j, Subtitle cVar, long j2) {
        this.f15720a = j;
        this.f19383c = cVar;
        if (j2 == Long.MAX_VALUE) {
            j2 = this.f15720a;
        }
        this.f19384d = j2;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo23604b() {
        return this.f19383c.mo23604b();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo23606a(int i) {
        return this.f19383c.mo23606a(i) + this.f19384d;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo23605a(long j) {
        return this.f19383c.mo23605a(j - this.f19384d);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo23603b(long j) {
        return this.f19383c.mo23603b(j - this.f19384d);
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: a */
    public void mo23761a() {
        super.mo23761a();
        this.f19383c = null;
    }
}
