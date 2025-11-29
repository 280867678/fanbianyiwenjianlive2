package tencent.p679v4;

import java.util.Objects;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.MediaClock;
import tencent.p774y6.StandaloneMediaClock;

/* renamed from: tencent.v4.p0 */
/* loaded from: classes.dex */
public final class DefaultMediaClock implements MediaClock {

    /* renamed from: a */
    public final StandaloneMediaClock f21986a;

    /* renamed from: b */
    public final AbstractC5756a f21987b;

    /* renamed from: c */
    public Renderer f21988c;

    /* renamed from: d */
    public MediaClock f21989d;

    /* renamed from: e */
    public boolean f21990e = true;

    /* renamed from: f */
    public boolean f21991f;

    /* compiled from: DefaultMediaClock.java */
    /* renamed from: tencent.v4.p0$a */
    /* loaded from: classes.dex */
    public interface AbstractC5756a {
    }

    public DefaultMediaClock(AbstractC5756a aVar, AbstractC6953h hVar) {
        this.f21987b = aVar;
        this.f21986a = new StandaloneMediaClock(hVar);
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: b */
    public PlaybackParameters mo580b() {
        MediaClock wVar = this.f21989d;
        if (wVar != null) {
            return wVar.mo580b();
        }
        return this.f21986a.f26321e;
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: d */
    public void mo579d(PlaybackParameters m1Var) {
        MediaClock wVar = this.f21989d;
        if (wVar != null) {
            wVar.mo579d(m1Var);
            m1Var = this.f21989d.mo580b();
        }
        this.f21986a.mo579d(m1Var);
    }

    @Override // tencent.p774y6.MediaClock
    /* renamed from: w */
    public long mo578w() {
        if (this.f21990e) {
            return this.f21986a.mo578w();
        }
        MediaClock wVar = this.f21989d;
        Objects.requireNonNull(wVar);
        return wVar.mo578w();
    }
}
