package com;

import android.media.MediaPlayer;

/* compiled from: ۢۖۢۖۢۖۖۢۢۖۢۖۢۢۢۖۢۢۖۖۢۢۢۢۖۢۖۖۢۖ */
/* renamed from: com.qa */
/* loaded from: classes6.dex */
public class C11394qa implements MediaPlayer.OnInfoListener {

    /* renamed from: a */
    public final /* synthetic */ C11399qf f38998a;

    public C11394qa(C11399qf qfVar) {
        this.f38998a = qfVar;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        MediaPlayer.OnInfoListener onInfoListener = this.f38998a.f39018o;
        if (onInfoListener == null) {
            return true;
        }
        onInfoListener.onInfo(mediaPlayer, i, i2);
        return true;
    }
}
