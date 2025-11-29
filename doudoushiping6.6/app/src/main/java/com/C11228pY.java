package com;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.widget.MediaController;

/* compiled from: ۢۢۢۖۖۖۢۢۢۢۢۖۖۢۢۢۢۖۖۖۢۖۖۖۢۢۢۖۖۖ */
/* renamed from: com.pY */
/* loaded from: classes6.dex */
public class C11228pY implements MediaPlayer.OnPreparedListener {

    /* renamed from: a */
    public final /* synthetic */ C11399qf f38403a;

    public C11228pY(C11399qf qfVar) {
        this.f38403a = qfVar;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        MediaController mediaController;
        C11399qf qfVar = this.f38403a;
        qfVar.f39006c = 2;
        qfVar.f39022s = true;
        qfVar.f39021r = true;
        qfVar.f39020q = true;
        MediaPlayer.OnPreparedListener onPreparedListener = qfVar.f39015l;
        if (onPreparedListener != null) {
            onPreparedListener.onPrepared(qfVar.f39009f);
        }
        MediaController mediaController2 = this.f38403a.f39013j;
        if (mediaController2 != null) {
            mediaController2.setEnabled(true);
        }
        this.f38403a.f39011h = mediaPlayer.getVideoWidth();
        this.f38403a.f39012i = mediaPlayer.getVideoHeight();
        C11399qf qfVar2 = this.f38403a;
        int i = qfVar2.f39019p;
        if (i != 0) {
            qfVar2.seekTo(i);
        }
        C11399qf qfVar3 = this.f38403a;
        if (qfVar3.f39011h == 0 || qfVar3.f39012i == 0) {
            C11399qf qfVar4 = this.f38403a;
            if (qfVar4.f39007d == 3) {
                qfVar4.start();
                return;
            }
            return;
        }
        SurfaceTexture surfaceTexture = qfVar3.getSurfaceTexture();
        C11399qf qfVar5 = this.f38403a;
        surfaceTexture.setDefaultBufferSize(qfVar5.f39011h, qfVar5.f39012i);
        C11399qf qfVar6 = this.f38403a;
        if (qfVar6.f39007d == 3) {
            qfVar6.start();
            MediaController mediaController3 = this.f38403a.f39013j;
            if (mediaController3 != null) {
                mediaController3.show();
            }
        } else if (qfVar6.isPlaying()) {
        } else {
            if ((i != 0 || this.f38403a.getCurrentPosition() > 0) && (mediaController = this.f38403a.f39013j) != null) {
                mediaController.show(0);
            }
        }
    }
}
