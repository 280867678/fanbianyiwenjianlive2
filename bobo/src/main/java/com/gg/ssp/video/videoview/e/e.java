package com.gg.ssp.video.videoview.e;

import android.media.MediaPlayer;
import android.os.Bundle;
import com.gg.ssp.video.videoview.d.a;

/* compiled from: SysMediaPlayer */
class e implements MediaPlayer.OnPreparedListener {
    final /* synthetic */ d a;

    e(d dVar) {
        this.a = dVar;
    }

    public void onPrepared(MediaPlayer mediaPlayer) {
        a.a("SysMediaPlayer", "onPrepared...");
        this.a.b(2);
        this.a.i = mediaPlayer.getVideoWidth();
        this.a.j = mediaPlayer.getVideoHeight();
        Bundle a2 = com.gg.ssp.video.videoview.c.a.a();
        a2.putInt("int_arg1", this.a.i);
        a2.putInt("int_arg2", this.a.j);
        this.a.a(-99018, a2);
        int i = this.a.l;
        if (i != 0) {
            this.a.e.seekTo(i);
            this.a.l = 0;
        }
        a.a("SysMediaPlayer", "mTargetState = " + this.a.f);
        if (this.a.f == 3) {
            this.a.g();
        } else if (this.a.f == 4) {
            this.a.i();
        } else if (this.a.f == 5 || this.a.f == 0) {
            this.a.h();
        }
        this.a.p();
    }
}
