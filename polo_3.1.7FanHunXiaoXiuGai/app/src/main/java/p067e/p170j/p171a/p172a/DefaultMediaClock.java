package p067e.p170j.p171a.p172a;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import p067e.p170j.p171a.p172a.p219w0.Clock;
import p067e.p170j.p171a.p172a.p219w0.MediaClock;
import p067e.p170j.p171a.p172a.p219w0.StandaloneMediaClock;

/* renamed from: e.j.a.a.h */
/* loaded from: classes.dex */
public final class DefaultMediaClock implements MediaClock {

    /* renamed from: b */
    public final StandaloneMediaClock f13425b;

    /* renamed from: c */
    public final AbstractC4354a f13426c;
    @Nullable

    /* renamed from: d */
    public Renderer f13427d;
    @Nullable

    /* renamed from: e */
    public MediaClock f13428e;

    /* compiled from: DefaultMediaClock.java */
    /* renamed from: e.j.a.a.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC4354a {
        void onPlaybackParametersChanged(PlaybackParameters uVar);
    }

    public DefaultMediaClock(AbstractC4354a aVar, Clock gVar) {
        this.f13426c = aVar;
        this.f13425b = new StandaloneMediaClock(gVar);
    }

    /* renamed from: a */
    public void m8733a(long j) {
        this.f13425b.m6348a(j);
    }

    /* renamed from: b */
    public void m8731b(Renderer a0Var) throws ExoPlaybackException {
        MediaClock qVar;
        MediaClock k = a0Var.mo8576k();
        if (k != null && k != (qVar = this.f13428e)) {
            if (qVar == null) {
                this.f13428e = k;
                this.f13427d = a0Var;
                this.f13428e.mo6177a(this.f13425b.mo6176b());
                m8734a();
                return;
            }
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    /* renamed from: c */
    public final boolean m8730c() {
        Renderer a0Var = this.f13427d;
        return a0Var != null && !a0Var.mo5979a() && (this.f13427d.isReady() || !this.f13427d.mo8818e());
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: d */
    public long mo6175d() {
        if (m8730c()) {
            return this.f13428e.mo6175d();
        }
        return this.f13425b.mo6175d();
    }

    /* renamed from: e */
    public void m8729e() {
        this.f13425b.m6349a();
    }

    /* renamed from: f */
    public void m8728f() {
        this.f13425b.m6347c();
    }

    /* renamed from: g */
    public long m8727g() {
        if (!m8730c()) {
            return this.f13425b.mo6175d();
        }
        m8734a();
        return this.f13428e.mo6175d();
    }

    /* renamed from: a */
    public void m8732a(Renderer a0Var) {
        if (a0Var == this.f13427d) {
            this.f13428e = null;
            this.f13427d = null;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo6177a(PlaybackParameters uVar) {
        MediaClock qVar = this.f13428e;
        if (qVar != null) {
            uVar = qVar.mo6177a(uVar);
        }
        this.f13425b.mo6177a(uVar);
        this.f13426c.onPlaybackParametersChanged(uVar);
        return uVar;
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: b */
    public PlaybackParameters mo6176b() {
        MediaClock qVar = this.f13428e;
        return qVar != null ? qVar.mo6176b() : this.f13425b.mo6176b();
    }

    /* renamed from: a */
    public final void m8734a() {
        this.f13425b.m6348a(this.f13428e.mo6175d());
        PlaybackParameters b = this.f13428e.mo6176b();
        if (!b.equals(this.f13425b.mo6176b())) {
            this.f13425b.mo6177a(b);
            this.f13426c.onPlaybackParametersChanged(b);
        }
    }
}
