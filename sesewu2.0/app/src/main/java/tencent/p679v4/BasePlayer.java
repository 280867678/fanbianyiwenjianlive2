package tencent.p679v4;

import tencent.p679v4.Timeline;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v4.h0 */
/* loaded from: classes.dex */
public abstract class BasePlayer implements Player {

    /* renamed from: a */
    public final Timeline.C5791c f21862a = new Timeline.C5791c();

    @Override // tencent.p679v4.Player
    /* renamed from: B */
    public final int mo2766B() {
        Timeline J = mo2637J();
        if (J.m2566q()) {
            return -1;
        }
        int O = mo2632O();
        int I = mo2638I();
        if (I == 1) {
            I = 0;
        }
        return J.mo228e(O, I, mo2635L());
    }

    /* renamed from: c */
    public final int m2822c() {
        long o = mo2599o();
        long duration = getDuration();
        if (o == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return C6958m0.m620i((int) ((o * 100) / duration), 0, 100);
    }

    @Override // tencent.p679v4.Player
    public final boolean isPlaying() {
        return mo2596r() == 3 && mo2598p() && mo2640G() == 0;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: m */
    public final int mo2765m() {
        Timeline J = mo2637J();
        if (J.m2566q()) {
            return -1;
        }
        int O = mo2632O();
        int I = mo2638I();
        if (I == 1) {
            I = 0;
        }
        return J.mo227l(O, I, mo2635L());
    }

    @Override // tencent.p679v4.Player
    /* renamed from: v */
    public final boolean mo2764v() {
        Timeline J = mo2637J();
        return !J.m2566q() && J.m2567n(mo2632O(), this.f21862a).f22280h;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: z */
    public final boolean mo2763z(int i) {
        return mo2600n().f21974a.f26372a.get(i);
    }
}
