package com.google.android.exoplayer2.text;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.util.List;

/* loaded from: classes.dex */
public abstract class SubtitleOutputBuffer extends OutputBuffer implements Subtitle {
    @Nullable

    /* renamed from: d */
    public Subtitle f18049d;

    /* renamed from: e */
    public long f18050e;

    /* renamed from: a */
    public void m26950a(long j, Subtitle subtitle, long j2) {
        this.f14864b = j;
        this.f18049d = subtitle;
        if (j2 == Long.MAX_VALUE) {
            j2 = this.f14864b;
        }
        this.f18050e = j2;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo26612b(long j) {
        Subtitle subtitle = this.f18049d;
        Assertions.m25717a(subtitle);
        return subtitle.mo26612b(j - this.f18050e);
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* renamed from: c */
    public void mo26949c() {
        super.mo26949c();
        this.f18049d = null;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26616a() {
        Subtitle subtitle = this.f18049d;
        Assertions.m25717a(subtitle);
        return subtitle.mo26616a();
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo26615a(int i) {
        Subtitle subtitle = this.f18049d;
        Assertions.m25717a(subtitle);
        return subtitle.mo26615a(i) + this.f18050e;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26614a(long j) {
        Subtitle subtitle = this.f18049d;
        Assertions.m25717a(subtitle);
        return subtitle.mo26614a(j - this.f18050e);
    }
}
