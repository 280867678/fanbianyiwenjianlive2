package tencent.p679v4;

import java.util.Arrays;
import java.util.List;
import tencent.p679v4.C5768v0;
import tencent.p681v6.C5817h0;

/* compiled from: lambda */
/* renamed from: tencent.v4.u */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC5766u implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ExoPlayerImpl f22050a;

    /* renamed from: b */
    public final /* synthetic */ C5768v0.C5772d f22051b;

    public /* synthetic */ RunnableC5766u(ExoPlayerImpl t0Var, C5768v0.C5772d dVar) {
        this.f22050a = t0Var;
        this.f22051b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        boolean z;
        long j2;
        ExoPlayerImpl t0Var = this.f22050a;
        C5768v0.C5772d dVar = this.f22051b;
        int i = t0Var.f22042u - dVar.f22106c;
        t0Var.f22042u = i;
        boolean z2 = true;
        if (dVar.f22107d) {
            t0Var.f22043v = dVar.f22108e;
            t0Var.f22044w = true;
        }
        if (dVar.f22109f) {
            t0Var.f22045x = dVar.f22110g;
        }
        if (i == 0) {
            Timeline z1Var = dVar.f22105b.f21919a;
            if (!t0Var.f22020C.f21919a.m2566q() && z1Var.m2566q()) {
                t0Var.f22021D = -1;
                t0Var.f22022E = 0L;
            }
            if (!z1Var.m2566q()) {
                List asList = Arrays.asList(((PlaylistTimeline) z1Var).f22011i);
                C5817h0.m2426r(asList.size() == t0Var.f22033l.size());
                for (int i2 = 0; i2 < asList.size(); i2++) {
                    t0Var.f22033l.get(i2).f22049b = (Timeline) asList.get(i2);
                }
            }
            long j3 = -9223372036854775807L;
            if (t0Var.f22044w) {
                if (dVar.f22105b.f21920b.equals(t0Var.f22020C.f21920b) && dVar.f22105b.f21922d == t0Var.f22020C.f21937s) {
                    z2 = false;
                }
                if (z2) {
                    if (z1Var.m2566q() || dVar.f22105b.f21920b.m361a()) {
                        j2 = dVar.f22105b.f21922d;
                    } else {
                        PlaybackInfo l1Var = dVar.f22105b;
                        j2 = t0Var.m2726Y(z1Var, l1Var.f21920b, l1Var.f21922d);
                    }
                    j3 = j2;
                }
                j = j3;
                z = z2;
            } else {
                j = -9223372036854775807L;
                z = false;
            }
            t0Var.f22044w = false;
            t0Var.m2719f0(dVar.f22105b, 1, t0Var.f22045x, false, z, t0Var.f22043v, j, -1);
        }
    }
}
