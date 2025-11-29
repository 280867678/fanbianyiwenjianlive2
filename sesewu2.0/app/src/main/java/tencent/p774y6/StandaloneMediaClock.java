package tencent.p774y6;

import tencent.p679v4.C;
import tencent.p679v4.PlaybackParameters;

/* renamed from: tencent.y6.h0 */
/* loaded from: classes.dex */
public final class StandaloneMediaClock implements MediaClock {

    /* renamed from: a */
    public final AbstractC6953h f26317a;

    /* renamed from: b */
    public boolean f26318b;

    /* renamed from: c */
    public long f26319c;

    /* renamed from: d */
    public long f26320d;

    /* renamed from: e */
    public PlaybackParameters f26321e = PlaybackParameters.f21942d;

    public StandaloneMediaClock(AbstractC6953h hVar) {
        this.f26317a = hVar;
    }

    /* renamed from: a */
    public void m683a(long j) {
        this.f26319c = j;
        if (this.f26318b) {
            this.f26320d = this.f26317a.mo675d();
        }
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: b */
    public PlaybackParameters mo580b() {
        return this.f26321e;
    }

    /* renamed from: c */
    public void m682c() {
        if (!this.f26318b) {
            this.f26320d = this.f26317a.mo675d();
            this.f26318b = true;
        }
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: d */
    public void mo579d(PlaybackParameters m1Var) {
        if (this.f26318b) {
            m683a(mo578w());
        }
        this.f26321e = m1Var;
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: w */
    public long mo578w() {
        long j = this.f26319c;
        if (!this.f26318b) {
            return j;
        }
        long d = this.f26317a.mo675d() - this.f26320d;
        PlaybackParameters m1Var = this.f26321e;
        if (m1Var.f21943a == 1.0f) {
            return j + C.m2788b(d);
        }
        return j + (d * m1Var.f21945c);
    }
}
