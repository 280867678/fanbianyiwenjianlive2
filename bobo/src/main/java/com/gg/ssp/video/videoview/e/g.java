package com.gg.ssp.video.videoview.e;

import android.media.MediaPlayer;
import android.os.Bundle;

/* compiled from: SysMediaPlayer */
class g implements MediaPlayer.OnCompletionListener {
    final /* synthetic */ d a;

    g(d dVar) {
        this.a = dVar;
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
        this.a.b(6);
        this.a.f = 6;
        this.a.a(-99016, (Bundle) null);
    }
}
