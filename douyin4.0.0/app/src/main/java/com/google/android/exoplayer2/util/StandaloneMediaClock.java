package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.PlaybackParameters;

/* renamed from: com.google.android.exoplayer2.util.v */
/* loaded from: classes.dex */
public final class StandaloneMediaClock implements MediaClock {

    /* renamed from: a */
    private final Clock f20532a;

    /* renamed from: b */
    private boolean f20533b;

    /* renamed from: c */
    private long f20534c;

    /* renamed from: d */
    private long f20535d;

    /* renamed from: e */
    private PlaybackParameters f20536e = PlaybackParameters.f19730a;

    public StandaloneMediaClock(Clock cVar) {
        this.f20532a = cVar;
    }

    /* renamed from: a */
    public void m22728a() {
        if (!this.f20533b) {
            this.f20535d = this.f20532a.mo22722a();
            this.f20533b = true;
        }
    }

    /* renamed from: b */
    public void m22725b() {
        if (this.f20533b) {
            m22727a(mo22724d());
            this.f20533b = false;
        }
    }

    /* renamed from: a */
    public void m22727a(long j) {
        this.f20534c = j;
        if (this.f20533b) {
            this.f20535d = this.f20532a.mo22722a();
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: d */
    public long mo22724d() {
        long j = this.f20534c;
        if (!this.f20533b) {
            return j;
        }
        long a = this.f20532a.mo22722a() - this.f20535d;
        if (this.f20536e.f19731b == 1.0f) {
            return j + C2423C.m26389b(a);
        }
        return j + this.f20536e.m23472a(a);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo22726a(PlaybackParameters uVar) {
        if (this.f20533b) {
            m22727a(mo22724d());
        }
        this.f20536e = uVar;
        return uVar;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: e */
    public PlaybackParameters mo22723e() {
        return this.f20536e;
    }
}
