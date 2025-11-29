package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.StandaloneMediaClock;

/* renamed from: com.google.android.exoplayer2.g */
/* loaded from: classes.dex */
final class DefaultMediaClock implements MediaClock {

    /* renamed from: a */
    private final StandaloneMediaClock f15179a;

    /* renamed from: b */
    private final AbstractC2203a f15180b;
    @Nullable

    /* renamed from: c */
    private Renderer f15181c;
    @Nullable

    /* renamed from: d */
    private MediaClock f15182d;

    /* compiled from: DefaultMediaClock.java */
    /* renamed from: com.google.android.exoplayer2.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC2203a {
        /* renamed from: a */
        void mo22677a(PlaybackParameters uVar);
    }

    public DefaultMediaClock(AbstractC2203a aVar, Clock cVar) {
        this.f15180b = aVar;
        this.f15179a = new StandaloneMediaClock(cVar);
    }

    /* renamed from: a */
    public void m22776a() {
        this.f15179a.m20143a();
    }

    /* renamed from: b */
    public void m22773b() {
        this.f15179a.m20140b();
    }

    /* renamed from: a */
    public void m22775a(long j) {
        this.f15179a.m20142a(j);
    }

    /* renamed from: a */
    public void m22774a(Renderer renderer) throws ExoPlaybackException {
        MediaClock mVar;
        MediaClock c = renderer.mo22263c();
        if (c != null && c != (mVar = this.f15182d)) {
            if (mVar == null) {
                this.f15182d = c;
                this.f15181c = renderer;
                this.f15182d.mo20141a(this.f15179a.mo20138e());
                m22770f();
                return;
            }
            throw ExoPlaybackException.m23797a(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    /* renamed from: b */
    public void m22772b(Renderer renderer) {
        if (renderer == this.f15181c) {
            this.f15182d = null;
            this.f15181c = null;
        }
    }

    /* renamed from: c */
    public long m22771c() {
        if (!m22769g()) {
            return this.f15179a.mo20139d();
        }
        m22770f();
        return this.f15182d.mo20139d();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: d */
    public long mo20139d() {
        if (m22769g()) {
            return this.f15182d.mo20139d();
        }
        return this.f15179a.mo20139d();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo20141a(PlaybackParameters uVar) {
        MediaClock mVar = this.f15182d;
        if (mVar != null) {
            uVar = mVar.mo20141a(uVar);
        }
        this.f15179a.mo20141a(uVar);
        this.f15180b.mo22677a(uVar);
        return uVar;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: e */
    public PlaybackParameters mo20138e() {
        MediaClock mVar = this.f15182d;
        return mVar != null ? mVar.mo20138e() : this.f15179a.mo20138e();
    }

    /* renamed from: f */
    private void m22770f() {
        this.f15179a.m20142a(this.f15182d.mo20139d());
        PlaybackParameters e = this.f15182d.mo20138e();
        if (!e.equals(this.f15179a.mo20138e())) {
            this.f15179a.mo20141a(e);
            this.f15180b.mo22677a(e);
        }
    }

    /* renamed from: g */
    private boolean m22769g() {
        Renderer renderer = this.f15181c;
        return renderer != null && !renderer.mo21170o() && (this.f15181c.mo20048n() || !this.f15181c.mo22261g());
    }
}
