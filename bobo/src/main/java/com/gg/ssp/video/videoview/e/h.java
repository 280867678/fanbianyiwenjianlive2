package com.gg.ssp.video.videoview.e;

import android.media.MediaPlayer;
import android.os.Bundle;
import com.gg.ssp.video.videoview.d.a;

/* compiled from: SysMediaPlayer */
class h implements MediaPlayer.OnInfoListener {
    final /* synthetic */ d a;

    h(d dVar) {
        this.a = dVar;
    }

    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        if (i == 3) {
            a.a("SysMediaPlayer", "MEDIA_INFO_VIDEO_RENDERING_START");
            this.a.l = 0;
            this.a.a(-99015, (Bundle) null);
            return true;
        } else if (i == 901) {
            a.a("SysMediaPlayer", "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
            this.a.a(-99029, (Bundle) null);
            return true;
        } else if (i != 902) {
            switch (i) {
                case 700:
                    a.a("SysMediaPlayer", "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                    return true;
                case 701:
                    a.a("SysMediaPlayer", "MEDIA_INFO_BUFFERING_START:" + i2);
                    Bundle a2 = com.gg.ssp.video.videoview.c.a.a();
                    a2.putLong("long_data", this.a.g);
                    this.a.a(-99010, a2);
                    return true;
                case 702:
                    a.a("SysMediaPlayer", "MEDIA_INFO_BUFFERING_END:" + i2);
                    Bundle a3 = com.gg.ssp.video.videoview.c.a.a();
                    a3.putLong("long_data", this.a.g);
                    this.a.a(-99011, a3);
                    return true;
                case 703:
                    a.a("SysMediaPlayer", "band_width : " + i2);
                    this.a.g = (long) (i2 * 1000);
                    return true;
                default:
                    switch (i) {
                        case 800:
                            a.a("SysMediaPlayer", "MEDIA_INFO_BAD_INTERLEAVING:");
                            this.a.a(-99025, (Bundle) null);
                            return true;
                        case 801:
                            a.a("SysMediaPlayer", "MEDIA_INFO_NOT_SEEKABLE:");
                            this.a.a(-99026, (Bundle) null);
                            return true;
                        case 802:
                            a.a("SysMediaPlayer", "MEDIA_INFO_METADATA_UPDATE:");
                            this.a.a(-99027, (Bundle) null);
                            return true;
                        default:
                            return true;
                    }
            }
        } else {
            a.a("SysMediaPlayer", "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
            this.a.a(-99030, (Bundle) null);
            return true;
        }
    }
}
