package com.google.android.exoplayer2.ui;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player$DefaultEventListener;
import com.google.android.exoplayer2.Timeline;

class PlayerNotificationManager$PlayerListener extends Player$DefaultEventListener {
    final /* synthetic */ PlayerNotificationManager this$0;

    private PlayerNotificationManager$PlayerListener(PlayerNotificationManager playerNotificationManager) {
        this.this$0 = playerNotificationManager;
    }

    public void onPlayerStateChanged(boolean z, int i) {
        if (!((PlayerNotificationManager.access$800(this.this$0) == z || i == 1) && PlayerNotificationManager.access$900(this.this$0) == i)) {
            PlayerNotificationManager.access$1000(this.this$0);
        }
        PlayerNotificationManager.access$802(this.this$0, z);
        PlayerNotificationManager.access$902(this.this$0, i);
    }

    public void onTimelineChanged(Timeline timeline, @Nullable Object obj, int i) {
        if (PlayerNotificationManager.access$000(this.this$0) == null) {
            return;
        }
        if (PlayerNotificationManager.access$000(this.this$0).getPlaybackState() != 1) {
            PlayerNotificationManager.access$1000(this.this$0);
        }
    }

    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        if (PlayerNotificationManager.access$000(this.this$0) == null) {
            return;
        }
        if (PlayerNotificationManager.access$000(this.this$0).getPlaybackState() != 1) {
            PlayerNotificationManager.access$1000(this.this$0);
        }
    }

    public void onPositionDiscontinuity(int i) {
        PlayerNotificationManager.access$1000(this.this$0);
    }

    public void onRepeatModeChanged(int i) {
        if (PlayerNotificationManager.access$000(this.this$0) == 0) {
            return;
        }
        if (PlayerNotificationManager.access$000(this.this$0).getPlaybackState() != 1) {
            PlayerNotificationManager.access$1000(this.this$0);
        }
    }
}
