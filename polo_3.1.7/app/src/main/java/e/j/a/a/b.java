package e.j.a.a;

import e.j.a.a.g0;
import e.j.a.a.w0.i0;

/* compiled from: BasePlayer.java */
/* loaded from: classes.dex */
public abstract class b implements w {

    /* renamed from: a  reason: collision with root package name */
    public final g0.c f8867a = new g0.c();

    public final void a(long j) {
        a(h(), j);
    }

    @Override // e.j.a.a.w
    public final boolean hasNext() {
        return n() != -1;
    }

    @Override // e.j.a.a.w
    public final boolean hasPrevious() {
        return k() != -1;
    }

    @Override // e.j.a.a.w
    public final int k() {
        g0 p = p();
        if (p.c()) {
            return -1;
        }
        return p.b(h(), w(), r());
    }

    @Override // e.j.a.a.w
    public final int n() {
        g0 p = p();
        if (p.c()) {
            return -1;
        }
        return p.a(h(), w(), r());
    }

    public final long v() {
        g0 p = p();
        if (p.c()) {
            return -9223372036854775807L;
        }
        return p.a(h(), this.f8867a).c();
    }

    public final int w() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    public final void x() {
        b(false);
    }

    public final int a() {
        long l = l();
        long duration = getDuration();
        if (l == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return i0.a((int) ((l * 100) / duration), 0, 100);
    }
}
