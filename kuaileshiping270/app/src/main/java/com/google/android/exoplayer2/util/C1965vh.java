package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.BasePlayer;
import com.google.android.exoplayer2.Player;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.vh */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1965vh implements BasePlayer.ListenerInvocation {
    public static final /* synthetic */ C1965vh OooO00o = new C1965vh();

    private /* synthetic */ C1965vh() {
    }

    @Override // com.google.android.exoplayer2.BasePlayer.ListenerInvocation
    public final void invokeListener(Player.EventListener eventListener) {
        eventListener.onPositionDiscontinuity(1);
    }
}
