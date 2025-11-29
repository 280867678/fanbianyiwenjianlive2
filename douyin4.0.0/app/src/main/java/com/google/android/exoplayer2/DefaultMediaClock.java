package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.StandaloneMediaClock;

/* renamed from: com.google.android.exoplayer2.g */
/* loaded from: classes.dex */
final class DefaultMediaClock implements MediaClock {

    /* renamed from: a */
    private final StandaloneMediaClock f17205a;

    /* renamed from: b */
    private final AbstractC2565a f17206b;
    @Nullable

    /* renamed from: c */
    private Renderer f17207c;
    @Nullable

    /* renamed from: d */
    private MediaClock f17208d;

    /* compiled from: DefaultMediaClock.java */
    /* renamed from: com.google.android.exoplayer2.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC2565a {
        /* renamed from: a */
        void mo25262a(PlaybackParameters uVar);
    }

    public DefaultMediaClock(AbstractC2565a aVar, Clock cVar) {
        this.f17206b = aVar;
        this.f17205a = new StandaloneMediaClock(cVar);
    }

    /* renamed from: a */
    public void m25361a() {
        this.f17205a.m22728a();
    }

    /* renamed from: b */
    public void m25358b() {
        this.f17205a.m22725b();
    }

    /* renamed from: a */
    public void m25360a(long j) {
        this.f17205a.m22727a(j);
    }

    /* renamed from: a */
    public void m25359a(Renderer renderer) throws ExoPlaybackException {
        MediaClock mVar;
        MediaClock c = renderer.mo24848c();
        if (c != null && c != (mVar = this.f17208d)) {
            if (mVar == null) {
                this.f17208d = c;
                this.f17207c = renderer;
                this.f17208d.mo22726a(this.f17205a.mo22723e());
                m25355f();
                return;
            }
            throw ExoPlaybackException.m26382a(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    /* renamed from: b */
    public void m25357b(Renderer renderer) {
        if (renderer == this.f17207c) {
            this.f17208d = null;
            this.f17207c = null;
        }
    }

    /* renamed from: c */
    public long m25356c() {
        if (!m25354g()) {
            return this.f17205a.mo22724d();
        }
        m25355f();
        return this.f17208d.mo22724d();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: d */
    public long mo22724d() {
        if (m25354g()) {
            return this.f17208d.mo22724d();
        }
        return this.f17205a.mo22724d();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo22726a(PlaybackParameters uVar) {
        MediaClock mVar = this.f17208d;
        if (mVar != null) {
            uVar = mVar.mo22726a(uVar);
        }
        this.f17205a.mo22726a(uVar);
        this.f17206b.mo25262a(uVar);
        return uVar;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: e */
    public PlaybackParameters mo22723e() {
        MediaClock mVar = this.f17208d;
        return mVar != null ? mVar.mo22723e() : this.f17205a.mo22723e();
    }

    /* renamed from: f */
    private void m25355f() {
        this.f17205a.m22727a(this.f17208d.mo22724d());
        PlaybackParameters e = this.f17208d.mo22723e();
        if (!e.equals(this.f17205a.mo22723e())) {
            this.f17205a.mo22726a(e);
            this.f17206b.mo25262a(e);
        }
    }

    /* renamed from: g */
    private boolean m25354g() {
        Renderer renderer = this.f17207c;
        return renderer != null && !renderer.mo23755o() && (this.f17207c.mo22633n() || !this.f17207c.mo24846g());
    }
}
