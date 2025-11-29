package com.google.android.exoplayer2;

/* renamed from: com.google.android.exoplayer2.e */
/* loaded from: classes.dex */
public class DefaultControlDispatcher implements ControlDispatcher {
    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo25837a(Player player, boolean z) {
        player.mo25320a(z);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo25838a(Player player, int i, long j) {
        player.mo25331a(i, j);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: a */
    public boolean mo25839a(Player player, int i) {
        player.mo25332a(i);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: b */
    public boolean mo25836b(Player player, boolean z) {
        player.mo25313b(z);
        return true;
    }

    @Override // com.google.android.exoplayer2.ControlDispatcher
    /* renamed from: c */
    public boolean mo25835c(Player player, boolean z) {
        player.mo25309c(z);
        return true;
    }
}
