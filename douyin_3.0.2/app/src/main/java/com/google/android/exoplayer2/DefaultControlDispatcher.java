package com.google.android.exoplayer2;

/* renamed from: com.google.android.exoplayer2.e */
/* loaded from: classes.dex */
public class DefaultControlDispatcher implements ControlDispatcher {
    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo23252a(Player player, boolean z) {
        player.mo22735a(z);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo23253a(Player player, int i, long j) {
        player.mo22746a(i, j);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo23254a(Player player, int i) {
        player.mo22747a(i);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: b */
    public boolean mo23251b(Player player, boolean z) {
        player.mo22728b(z);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: c */
    public boolean mo23250c(Player player, boolean z) {
        player.mo22724c(z);
        return true;
    }
}
