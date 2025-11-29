package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.decoder.OutputBuffer;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.g */
/* loaded from: classes.dex */
public abstract class SubtitleOutputBuffer extends OutputBuffer implements Subtitle {

    /* renamed from: c */
    private Subtitle f17357c;

    /* renamed from: d */
    private long f17358d;

    @Override // com.google.android.exoplayer2.decoder.OutputBuffer
    /* renamed from: e */
    public abstract void mo21174e();

    /* renamed from: a */
    public void m21175a(long j, Subtitle cVar, long j2) {
        this.f13694a = j;
        this.f17357c = cVar;
        if (j2 == Long.MAX_VALUE) {
            j2 = this.f13694a;
        }
        this.f17358d = j2;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo21019b() {
        return this.f17357c.mo21019b();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo21021a(int i) {
        return this.f17357c.mo21021a(i) + this.f17358d;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo21020a(long j) {
        return this.f17357c.mo21020a(j - this.f17358d);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo21018b(long j) {
        return this.f17357c.mo21018b(j - this.f17358d);
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: a */
    public void mo21176a() {
        super.mo21176a();
        this.f17357c = null;
    }
}
