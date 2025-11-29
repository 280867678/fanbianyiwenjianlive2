package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.PlaybackParameters;

/* loaded from: classes.dex */
public final class StandaloneMediaClock implements MediaClock {

    /* renamed from: a */
    public final Clock f19560a;

    /* renamed from: b */
    public boolean f19561b;

    /* renamed from: c */
    public long f19562c;

    /* renamed from: d */
    public long f19563d;

    /* renamed from: e */
    public PlaybackParameters f19564e = PlaybackParameters.f14189a;

    public StandaloneMediaClock(Clock clock) {
        this.f19560a = clock;
    }

    /* renamed from: a */
    public void m25423a(long j) {
        this.f19562c = j;
        if (this.f19561b) {
            this.f19563d = this.f19560a.mo25418a();
        }
    }

    /* renamed from: b */
    public void m25421b() {
        if (!this.f19561b) {
            this.f19563d = this.f19560a.mo25418a();
            this.f19561b = true;
        }
    }

    /* renamed from: c */
    public void m25420c() {
        if (this.f19561b) {
            m25423a(mo25419k());
            this.f19561b = false;
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: k */
    public long mo25419k() {
        long j;
        long j2 = this.f19562c;
        if (!this.f19561b) {
            return j2;
        }
        long a = this.f19560a.mo25418a() - this.f19563d;
        PlaybackParameters playbackParameters = this.f19564e;
        if (playbackParameters.f14191c == 1.0f) {
            j = C2980C.m30775a(a);
        } else {
            j = playbackParameters.m30284a(a);
        }
        return j2 + j;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public void mo25422a(PlaybackParameters playbackParameters) {
        if (this.f19561b) {
            m25423a(mo25419k());
        }
        this.f19564e = playbackParameters;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo25424a() {
        return this.f19564e;
    }
}
