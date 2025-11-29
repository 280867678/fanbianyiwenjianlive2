package com.gg.ssp.video.videoview.e;

import android.media.MediaPlayer;
import com.gg.ssp.video.videoview.d.a;

/* compiled from: SysMediaPlayer */
class j implements MediaPlayer.OnErrorListener {
    final /* synthetic */ d a;

    j(d dVar) {
        this.a = dVar;
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        a.a("SysMediaPlayer", "Error: " + i + "," + i2);
        this.a.b(-1);
        this.a.f = -1;
        this.a.b(i != -1010 ? i != -1007 ? i != -1004 ? i != -110 ? i != 1 ? i != 100 ? i != 200 ? -88011 : -88014 : -88013 : -88012 : -88018 : -88015 : -88016 : -88017, com.gg.ssp.video.videoview.c.a.a());
        return true;
    }
}
