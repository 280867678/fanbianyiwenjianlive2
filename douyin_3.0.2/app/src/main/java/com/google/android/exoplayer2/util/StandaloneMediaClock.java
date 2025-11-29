package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.PlaybackParameters;

/* renamed from: com.google.android.exoplayer2.util.v */
/* loaded from: classes.dex */
public final class StandaloneMediaClock implements MediaClock {

    /* renamed from: a */
    private final Clock f18506a;

    /* renamed from: b */
    private boolean f18507b;

    /* renamed from: c */
    private long f18508c;

    /* renamed from: d */
    private long f18509d;

    /* renamed from: e */
    private PlaybackParameters f18510e = PlaybackParameters.f17704a;

    public StandaloneMediaClock(Clock cVar) {
        this.f18506a = cVar;
    }

    /* renamed from: a */
    public void m20143a() {
        if (!this.f18507b) {
            this.f18509d = this.f18506a.mo20137a();
            this.f18507b = true;
        }
    }

    /* renamed from: b */
    public void m20140b() {
        if (this.f18507b) {
            m20142a(mo20139d());
            this.f18507b = false;
        }
    }

    /* renamed from: a */
    public void m20142a(long j) {
        this.f18508c = j;
        if (this.f18507b) {
            this.f18509d = this.f18506a.mo20137a();
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: d */
    public long mo20139d() {
        long j = this.f18508c;
        if (!this.f18507b) {
            return j;
        }
        long a = this.f18506a.mo20137a() - this.f18509d;
        if (this.f18510e.f17705b == 1.0f) {
            return j + C2061C.m23804b(a);
        }
        return j + this.f18510e.m20887a(a);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo20141a(PlaybackParameters uVar) {
        if (this.f18507b) {
            m20142a(mo20139d());
        }
        this.f18510e = uVar;
        return uVar;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: e */
    public PlaybackParameters mo20138e() {
        return this.f18510e;
    }
}
