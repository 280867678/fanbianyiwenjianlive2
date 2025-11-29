package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public abstract class BasePlayer implements Player {

    /* renamed from: a */
    public final Timeline.Window f13713a = new Timeline.Window();

    /* renamed from: A */
    public final int m30795A() {
        long v = mo30135v();
        long duration = getDuration();
        if (v == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return Util.m25361a((int) ((v * 100) / duration), 0, 100);
    }

    /* renamed from: B */
    public final long m30794B() {
        Timeline m = mo30147m();
        if (m.m30081c()) {
            return -9223372036854775807L;
        }
        return m.m30086a(mo30159g(), this.f13713a).m30059d();
    }

    /* renamed from: C */
    public final int m30793C() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    /* renamed from: D */
    public final boolean m30792D() {
        return mo30279w() != -1;
    }

    /* renamed from: E */
    public final boolean m30791E() {
        return mo30280u() != -1;
    }

    /* renamed from: F */
    public final void m30790F() {
        mo30192a(true);
    }

    /* renamed from: G */
    public final void m30789G() {
        mo30165c(false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public final boolean mo30282a(int i) {
        return mo30141p().m30278a(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: f */
    public final boolean mo30281f() {
        Timeline m = mo30147m();
        return !m.m30081c() && m.m30086a(mo30159g(), this.f13713a).f14349l;
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isPlaying() {
        return getPlaybackState() == 3 && mo30139q() && mo30151k() == 0;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: u */
    public final int mo30280u() {
        Timeline m = mo30147m();
        if (m.m30081c()) {
            return -1;
        }
        return m.mo28204b(mo30159g(), m30793C(), mo30134x());
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: w */
    public final int mo30279w() {
        Timeline m = mo30147m();
        if (m.m30081c()) {
            return -1;
        }
        return m.mo28205a(mo30159g(), m30793C(), mo30134x());
    }

    /* renamed from: z */
    public final void m30786z() {
        mo30224a(0, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public final void m30788a(long j) {
        mo30222a(mo30159g(), j);
    }

    /* renamed from: a */
    public Player.Commands m30787a(Player.Commands commands) {
        boolean z = true;
        Player.Commands.Builder a = new Player.Commands.Builder().m30273a(commands).m30274a(3, !mo30189b()).m30274a(4, mo30281f() && !mo30189b()).m30274a(5, m30792D() && !mo30189b()).m30274a(6, m30791E() && !mo30189b());
        if (mo30189b()) {
            z = false;
        }
        return a.m30274a(7, z).m30276a();
    }
}
