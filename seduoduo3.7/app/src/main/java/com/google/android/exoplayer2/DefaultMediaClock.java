package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.StandaloneMediaClock;

/* loaded from: classes.dex */
public final class DefaultMediaClock implements MediaClock {

    /* renamed from: a */
    public final StandaloneMediaClock f13781a;

    /* renamed from: b */
    public final PlaybackParametersListener f13782b;
    @Nullable

    /* renamed from: c */
    public Renderer f13783c;
    @Nullable

    /* renamed from: d */
    public MediaClock f13784d;

    /* renamed from: e */
    public boolean f13785e = true;

    /* renamed from: f */
    public boolean f13786f;

    /* loaded from: classes.dex */
    public interface PlaybackParametersListener {
        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);
    }

    public DefaultMediaClock(PlaybackParametersListener playbackParametersListener, Clock clock) {
        this.f13782b = playbackParametersListener;
        this.f13781a = new StandaloneMediaClock(clock);
    }

    /* renamed from: a */
    public void m30745a(long j) {
        this.f13781a.m25423a(j);
    }

    /* renamed from: b */
    public void m30742b() {
        this.f13786f = true;
        this.f13781a.m25421b();
    }

    /* renamed from: c */
    public void m30739c() {
        this.f13786f = false;
        this.f13781a.m25420c();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: k */
    public long mo25419k() {
        if (this.f13785e) {
            return this.f13781a.mo25419k();
        }
        MediaClock mediaClock = this.f13784d;
        Assertions.m25717a(mediaClock);
        return mediaClock.mo25419k();
    }

    /* renamed from: a */
    public void m30744a(Renderer renderer) {
        if (renderer == this.f13783c) {
            this.f13784d = null;
            this.f13783c = null;
            this.f13785e = true;
        }
    }

    /* renamed from: b */
    public void m30741b(Renderer renderer) throws ExoPlaybackException {
        MediaClock mediaClock;
        MediaClock m = renderer.mo26427m();
        if (m != null && m != (mediaClock = this.f13784d)) {
            if (mediaClock == null) {
                this.f13784d = m;
                this.f13783c = renderer;
                this.f13784d.mo25422a(this.f13781a.mo25424a());
                return;
            }
            throw ExoPlaybackException.m30725a((RuntimeException) new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    /* renamed from: c */
    public final void m30738c(boolean z) {
        if (m30743a(z)) {
            this.f13785e = true;
            if (this.f13786f) {
                this.f13781a.m25421b();
                return;
            }
            return;
        }
        MediaClock mediaClock = this.f13784d;
        Assertions.m25717a(mediaClock);
        MediaClock mediaClock2 = mediaClock;
        long k = mediaClock2.mo25419k();
        if (this.f13785e) {
            if (k < this.f13781a.mo25419k()) {
                this.f13781a.m25420c();
                return;
            }
            this.f13785e = false;
            if (this.f13786f) {
                this.f13781a.m25421b();
            }
        }
        this.f13781a.m25423a(k);
        PlaybackParameters a = mediaClock2.mo25424a();
        if (!a.equals(this.f13781a.mo25424a())) {
            this.f13781a.mo25422a(a);
            this.f13782b.onPlaybackParametersChanged(a);
        }
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public void mo25422a(PlaybackParameters playbackParameters) {
        MediaClock mediaClock = this.f13784d;
        if (mediaClock != null) {
            mediaClock.mo25422a(playbackParameters);
            playbackParameters = this.f13784d.mo25424a();
        }
        this.f13781a.mo25422a(playbackParameters);
    }

    /* renamed from: b */
    public long m30740b(boolean z) {
        m30738c(z);
        return mo25419k();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo25424a() {
        MediaClock mediaClock = this.f13784d;
        if (mediaClock != null) {
            return mediaClock.mo25424a();
        }
        return this.f13781a.mo25424a();
    }

    /* renamed from: a */
    public final boolean m30743a(boolean z) {
        Renderer renderer = this.f13783c;
        return renderer == null || renderer.mo25063c() || (!this.f13783c.mo25064b() && (z || this.f13783c.mo30248f()));
    }
}
