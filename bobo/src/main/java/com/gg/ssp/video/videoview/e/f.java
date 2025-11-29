package com.gg.ssp.video.videoview.e;

import android.media.MediaPlayer;
import android.os.Bundle;
import com.gg.ssp.video.videoview.c.a;

/* compiled from: SysMediaPlayer */
class f implements MediaPlayer.OnVideoSizeChangedListener {
    final /* synthetic */ d a;

    f(d dVar) {
        this.a = dVar;
    }

    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        this.a.i = mediaPlayer.getVideoWidth();
        this.a.j = mediaPlayer.getVideoHeight();
        Bundle a2 = a.a();
        a2.putInt("int_arg1", this.a.i);
        a2.putInt("int_arg2", this.a.j);
        this.a.a(-99017, a2);
    }
}
