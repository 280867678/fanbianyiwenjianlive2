package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Timeline;
import com.tencent.smtt.export.external.DexClassLoaderProvider;

/* loaded from: classes.dex */
public class DefaultControlDispatcher implements ControlDispatcher {

    /* renamed from: a */
    public final Timeline.Window f13733a;

    /* renamed from: b */
    public long f13734b;

    /* renamed from: c */
    public long f13735c;

    public DefaultControlDispatcher() {
        this(15000L, 5000L);
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo30768a(Player player, int i, long j) {
        player.mo30222a(i, j);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: b */
    public boolean mo30762b(Player player) {
        if (!mo30764b() || !player.mo30281f()) {
            return true;
        }
        m30767a(player, this.f13735c);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: c */
    public boolean mo30759c(Player player) {
        player.prepare();
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: d */
    public boolean mo30756d(Player player) {
        Timeline m = player.mo30147m();
        if (!m.m30081c() && !player.mo30189b()) {
            int g = player.mo30159g();
            m.m30086a(g, this.f13733a);
            int u = player.mo30280u();
            boolean z = this.f13733a.m30057f() && !this.f13733a.f14349l;
            if (u != -1 && (player.getCurrentPosition() <= DexClassLoaderProvider.LOAD_DEX_DELAY || z)) {
                player.mo30222a(u, -9223372036854775807L);
            } else if (!z) {
                player.mo30222a(g, 0L);
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: e */
    public boolean mo30755e(Player player) {
        Timeline m = player.mo30147m();
        if (!m.m30081c() && !player.mo30189b()) {
            int g = player.mo30159g();
            m.m30086a(g, this.f13733a);
            int w = player.mo30279w();
            if (w != -1) {
                player.mo30222a(w, -9223372036854775807L);
            } else if (this.f13733a.m30057f() && this.f13733a.f14350m) {
                player.mo30222a(g, -9223372036854775807L);
            }
        }
        return true;
    }

    public DefaultControlDispatcher(long j, long j2) {
        this.f13735c = j;
        this.f13734b = j2;
        this.f13733a = new Timeline.Window();
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo30770a(Player player) {
        if (!mo30772a() || !player.mo30281f()) {
            return true;
        }
        m30767a(player, -this.f13734b);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: c */
    public boolean mo30758c(Player player, boolean z) {
        player.mo30192a(z);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: b */
    public boolean mo30761b(Player player, boolean z) {
        player.mo30165c(z);
        return true;
    }

    /* renamed from: c */
    public long m30760c() {
        return this.f13735c;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo30769a(Player player, int i) {
        player.setRepeatMode(i);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: b */
    public boolean mo30764b() {
        return this.f13735c > 0;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo30765a(Player player, boolean z) {
        player.mo30171b(z);
        return true;
    }

    @Deprecated
    /* renamed from: b */
    public void m30763b(long j) {
        this.f13734b = j;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo30766a(Player player, PlaybackParameters playbackParameters) {
        player.mo30216a(playbackParameters);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo30772a() {
        return this.f13734b > 0;
    }

    @Deprecated
    /* renamed from: a */
    public void m30771a(long j) {
        this.f13735c = j;
    }

    /* renamed from: a */
    public static void m30767a(Player player, long j) {
        long currentPosition = player.getCurrentPosition() + j;
        long duration = player.getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        player.mo30222a(player.mo30159g(), Math.max(currentPosition, 0L));
    }

    /* renamed from: d */
    public long m30757d() {
        return this.f13734b;
    }
}
