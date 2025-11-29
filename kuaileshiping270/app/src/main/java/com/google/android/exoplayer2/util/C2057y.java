package com.google.android.exoplayer2.util;

import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.google.android.exoplayer2.util.y */
/* loaded from: classes3.dex */
public final class C2057y extends Exception {
    public String OooO0Oo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2057y(int i, String str) {
        super(str);
        C1907tw.OooO0o0(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
        this.OooO0Oo = str;
    }

    public final String OooO00o() {
        return this.OooO0Oo;
    }

    public C2057y(EnumC2094z zVar) {
        C1907tw.OooO0o0(zVar, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
        zVar.OooO00o();
        this.OooO0Oo = zVar.OooO0O0();
    }
}
