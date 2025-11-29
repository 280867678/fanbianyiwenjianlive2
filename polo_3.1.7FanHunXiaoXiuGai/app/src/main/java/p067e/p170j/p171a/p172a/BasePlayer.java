package p067e.p170j.p171a.p172a;

import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.b */
/* loaded from: classes.dex */
public abstract class BasePlayer implements Player {

    /* renamed from: a */
    public final Timeline.C4353c f13348a = new Timeline.C4353c();

    /* renamed from: a */
    public final void m8831a(long j) {
        mo6395a(mo6383h(), j);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public final boolean hasNext() {
        return mo6377n() != -1;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public final boolean hasPrevious() {
        return mo6380k() != -1;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: k */
    public final int mo6380k() {
        Timeline p = mo6375p();
        if (p.m8757c()) {
            return -1;
        }
        return p.mo7038b(mo6383h(), m8829w(), mo6373r());
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: n */
    public final int mo6377n() {
        Timeline p = mo6375p();
        if (p.m8757c()) {
            return -1;
        }
        return p.mo7039a(mo6383h(), m8829w(), mo6373r());
    }

    /* renamed from: v */
    public final long m8830v() {
        Timeline p = mo6375p();
        if (p.m8757c()) {
            return -9223372036854775807L;
        }
        return p.m8762a(mo6383h(), this.f13348a).m8736c();
    }

    /* renamed from: w */
    public final int m8829w() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    /* renamed from: x */
    public final void m8828x() {
        mo6390b(false);
    }

    /* renamed from: a */
    public final int m8832a() {
        long l = mo6379l();
        long duration = getDuration();
        if (l == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return C4643i0.m6283a((int) ((l * 100) / duration), 0, 100);
    }
}
