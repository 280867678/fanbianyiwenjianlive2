package com.google.android.exoplayer2.ui;

import android.view.View;
import android.view.View.OnClickListener;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Player$DefaultEventListener;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.ui.TimeBar.OnScrubListener;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;

final class PlayerControlView$ComponentListener extends Player$DefaultEventListener implements OnScrubListener, OnClickListener {
    final /* synthetic */ PlayerControlView this$0;

    private PlayerControlView$ComponentListener(PlayerControlView playerControlView) {
        this.this$0 = playerControlView;
    }

    public void onScrubStart(TimeBar timeBar, long j) {
        timeBar = this.this$0;
        timeBar.removeCallbacks(PlayerControlView.access$200(timeBar));
        PlayerControlView.access$302(this.this$0, 1);
    }

    public void onScrubMove(TimeBar timeBar, long j) {
        if (PlayerControlView.access$400(this.this$0) != null) {
            PlayerControlView.access$400(this.this$0).setText(Util.getStringForTime(PlayerControlView.access$500(this.this$0), PlayerControlView.access$600(this.this$0), j));
        }
    }

    public void onScrubStop(TimeBar timeBar, long j, boolean z) {
        PlayerControlView.access$302(this.this$0, false);
        if (!(z || PlayerControlView.access$700(this.this$0) == null)) {
            PlayerControlView.access$800(this.this$0, j);
        }
        PlayerControlView.access$900(this.this$0);
    }

    public void onPlayerStateChanged(boolean z, int i) {
        PlayerControlView.access$1000(this.this$0);
        PlayerControlView.access$000(this.this$0);
    }

    public void onRepeatModeChanged(int i) {
        PlayerControlView.access$1100(this.this$0);
        PlayerControlView.access$1200(this.this$0);
    }

    public void onShuffleModeEnabledChanged(boolean z) {
        PlayerControlView.access$1300(this.this$0);
        PlayerControlView.access$1200(this.this$0);
    }

    public void onPositionDiscontinuity(int i) {
        PlayerControlView.access$1200(this.this$0);
        PlayerControlView.access$000(this.this$0);
    }

    public void onTimelineChanged(Timeline timeline, @Nullable Object obj, int i) {
        PlayerControlView.access$1200(this.this$0);
        PlayerControlView.access$1400(this.this$0);
        PlayerControlView.access$000(this.this$0);
    }

    public void onClick(View view) {
        if (PlayerControlView.access$700(this.this$0) != null) {
            if (PlayerControlView.access$1500(this.this$0) == view) {
                PlayerControlView.access$1600(this.this$0);
            } else if (PlayerControlView.access$1700(this.this$0) == view) {
                PlayerControlView.access$1800(this.this$0);
            } else if (PlayerControlView.access$1900(this.this$0) == view) {
                PlayerControlView.access$2000(this.this$0);
            } else if (PlayerControlView.access$2100(this.this$0) == view) {
                PlayerControlView.access$2200(this.this$0);
            } else if (PlayerControlView.access$2300(this.this$0) == view) {
                if (PlayerControlView.access$700(this.this$0).getPlaybackState() == 1) {
                    if (PlayerControlView.access$2400(this.this$0) != null) {
                        PlayerControlView.access$2400(this.this$0).preparePlayback();
                    }
                } else if (PlayerControlView.access$700(this.this$0).getPlaybackState() == 4) {
                    PlayerControlView.access$2500(this.this$0).dispatchSeekTo(PlayerControlView.access$700(this.this$0), PlayerControlView.access$700(this.this$0).getCurrentWindowIndex(), C.TIME_UNSET);
                }
                PlayerControlView.access$2500(this.this$0).dispatchSetPlayWhenReady(PlayerControlView.access$700(this.this$0), true);
            } else if (PlayerControlView.access$2600(this.this$0) == view) {
                PlayerControlView.access$2500(this.this$0).dispatchSetPlayWhenReady(PlayerControlView.access$700(this.this$0), false);
            } else if (PlayerControlView.access$2700(this.this$0) == view) {
                PlayerControlView.access$2500(this.this$0).dispatchSetRepeatMode(PlayerControlView.access$700(this.this$0), RepeatModeUtil.getNextRepeatMode(PlayerControlView.access$700(this.this$0).getRepeatMode(), PlayerControlView.access$2800(this.this$0)));
            } else if (PlayerControlView.access$2900(this.this$0) == view) {
                PlayerControlView.access$2500(this.this$0).dispatchSetShuffleModeEnabled(PlayerControlView.access$700(this.this$0), true ^ PlayerControlView.access$700(this.this$0).getShuffleModeEnabled());
            }
        }
        PlayerControlView.access$900(this.this$0);
    }
}
