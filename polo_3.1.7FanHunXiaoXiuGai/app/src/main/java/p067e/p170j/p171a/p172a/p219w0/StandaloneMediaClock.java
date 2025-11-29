package p067e.p170j.p171a.p172a.p219w0;

import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.PlaybackParameters;

/* renamed from: e.j.a.a.w0.b0 */
/* loaded from: classes.dex */
public final class StandaloneMediaClock implements MediaClock {

    /* renamed from: b */
    public final Clock f16396b;

    /* renamed from: c */
    public boolean f16397c;

    /* renamed from: d */
    public long f16398d;

    /* renamed from: e */
    public long f16399e;

    /* renamed from: f */
    public PlaybackParameters f16400f = PlaybackParameters.f16112e;

    public StandaloneMediaClock(Clock gVar) {
        this.f16396b = gVar;
    }

    /* renamed from: a */
    public void m6349a() {
        if (!this.f16397c) {
            this.f16399e = this.f16396b.mo6313b();
            this.f16397c = true;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: b */
    public PlaybackParameters mo6176b() {
        return this.f16400f;
    }

    /* renamed from: c */
    public void m6347c() {
        if (this.f16397c) {
            m6348a(mo6175d());
            this.f16397c = false;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: d */
    public long mo6175d() {
        long j;
        long j2 = this.f16398d;
        if (!this.f16397c) {
            return j2;
        }
        long b = this.f16396b.mo6313b() - this.f16399e;
        PlaybackParameters uVar = this.f16400f;
        if (uVar.f16113a == 1.0f) {
            j = C.m8807a(b);
        } else {
            j = uVar.m6627a(b);
        }
        return j2 + j;
    }

    /* renamed from: a */
    public void m6348a(long j) {
        this.f16398d = j;
        if (this.f16397c) {
            this.f16399e = this.f16396b.mo6313b();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo6177a(PlaybackParameters uVar) {
        if (this.f16397c) {
            m6348a(mo6175d());
        }
        this.f16400f = uVar;
        return uVar;
    }
}
