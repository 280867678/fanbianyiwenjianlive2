package com.gg.ssp.video.videoview.e;

import android.media.MediaPlayer;
import android.os.Bundle;

/* compiled from: SysMediaPlayer */
class k implements MediaPlayer.OnBufferingUpdateListener {
    final /* synthetic */ d a;

    k(d dVar) {
        this.a = dVar;
    }

    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.a.c(i, (Bundle) null);
    }
}
