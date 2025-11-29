package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio;

import android.media.AudioManager.OnAudioFocusChangeListener;
import android.util.Log;
import com.gen.mh.webapps.utils.Logger;

class CZMediaPlayer$1 implements OnAudioFocusChangeListener {
    final /* synthetic */ CZMediaPlayer this$0;

    CZMediaPlayer$1(CZMediaPlayer cZMediaPlayer) {
        this.this$0 = cZMediaPlayer;
    }

    public void onAudioFocusChange(int i) {
        String str = "CZMediaPlayer";
        if (i == -3) {
            Logger.d(str, "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK");
            if (CZMediaPlayer.access$000(this.this$0) != 0) {
                CZMediaPlayer.access$000(this.this$0).audiofocus_loss_transient_can_duck(CZMediaPlayer.access$100(this.this$0), CZMediaPlayer.access$200(this.this$0));
            }
        } else if (i == -2) {
            Logger.d(str, "AUDIOFOCUS_LOSS_TRANSIENT");
            if (CZMediaPlayer.access$000(this.this$0) == 0) {
                this.this$0.pause();
            } else {
                CZMediaPlayer.access$000(this.this$0).audiofocus_loss_transient(CZMediaPlayer.access$100(this.this$0), CZMediaPlayer.access$200(this.this$0));
            }
        } else if (i == -1) {
            Logger.d(str, "AUDIOFOCUS_LOSS");
            if (CZMediaPlayer.access$000(this.this$0) == 0) {
                this.this$0.pause();
            } else {
                CZMediaPlayer.access$000(this.this$0).audiofocus_loss(CZMediaPlayer.access$100(this.this$0), CZMediaPlayer.access$200(this.this$0));
            }
        } else if (i == 1) {
            Log.d(str, "AUDIOFOCUS_GAIN");
            if (CZMediaPlayer.access$000(this.this$0) == 0) {
                this.this$0.start();
            } else {
                CZMediaPlayer.access$000(this.this$0).audiofocus_gain(CZMediaPlayer.access$100(this.this$0), CZMediaPlayer.access$200(this.this$0));
            }
        }
    }
}
