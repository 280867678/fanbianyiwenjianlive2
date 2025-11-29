package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.BasePlayer;
import com.google.android.exoplayer2.Player;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.sh */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1857sh implements BasePlayer.ListenerInvocation {
    public static final /* synthetic */ C1857sh OooO00o = new C1857sh();

    private /* synthetic */ C1857sh() {
    }

    @Override // com.google.android.exoplayer2.BasePlayer.ListenerInvocation
    public final void invokeListener(Player.EventListener eventListener) {
        eventListener.onSeekProcessed();
    }
}
