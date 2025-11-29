package com.gg.ssp.video.videoview.e;

import android.media.MediaPlayer;
import android.os.Bundle;
import com.gg.ssp.video.videoview.d.a;

/* compiled from: SysMediaPlayer */
class i implements MediaPlayer.OnSeekCompleteListener {
    final /* synthetic */ d a;

    i(d dVar) {
        this.a = dVar;
    }

    public void onSeekComplete(MediaPlayer mediaPlayer) {
        a.a("SysMediaPlayer", "EVENT_CODE_SEEK_COMPLETE");
        this.a.a(-99014, (Bundle) null);
    }
}
