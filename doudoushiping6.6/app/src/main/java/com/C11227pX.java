package com;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;

/* compiled from: ۢۢۖۖۢۢۢۖۢۖۖۢۢۖۖۖۖۖۢۖۢۖۢۢۢۖۖۢۢۢ */
/* renamed from: com.pX */
/* loaded from: classes6.dex */
public class C11227pX implements MediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: a */
    public final /* synthetic */ C11399qf f38402a;

    public C11227pX(C11399qf qfVar) {
        this.f38402a = qfVar;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        this.f38402a.f39011h = mediaPlayer.getVideoWidth();
        this.f38402a.f39012i = mediaPlayer.getVideoHeight();
        C11399qf qfVar = this.f38402a;
        if (qfVar.f39011h != 0 && qfVar.f39012i != 0) {
            SurfaceTexture surfaceTexture = qfVar.getSurfaceTexture();
            C11399qf qfVar2 = this.f38402a;
            surfaceTexture.setDefaultBufferSize(qfVar2.f39011h, qfVar2.f39012i);
            this.f38402a.requestLayout();
        }
    }
}
