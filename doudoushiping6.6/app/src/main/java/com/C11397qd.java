package com;

import android.media.MediaPlayer;

/* compiled from: ۢۖۢۢۖۢۖۖۢۢۖۢۢۖۢۖۢۖۢۖۢۖۖۖۖۖۢۢۢۖ */
/* renamed from: com.qd */
/* loaded from: classes6.dex */
public class C11397qd implements MediaPlayer.OnBufferingUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C11399qf f39001a;

    public C11397qd(C11399qf qfVar) {
        this.f39001a = qfVar;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.f39001a.f39016m = i;
    }
}
