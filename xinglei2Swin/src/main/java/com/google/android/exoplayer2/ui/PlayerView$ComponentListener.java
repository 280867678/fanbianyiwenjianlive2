package com.google.android.exoplayer2.ui;

import android.view.TextureView;
import android.view.View;
import android.view.View.OnLayoutChangeListener;
import com.google.android.exoplayer2.Player$DefaultEventListener;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoListener;
import java.util.List;

final class PlayerView$ComponentListener extends Player$DefaultEventListener implements TextOutput, VideoListener, OnLayoutChangeListener {
    final /* synthetic */ PlayerView this$0;

    private PlayerView$ComponentListener(PlayerView playerView) {
        this.this$0 = playerView;
    }

    public void onCues(List<Cue> list) {
        if (PlayerView.access$100(this.this$0) != null) {
            PlayerView.access$100(this.this$0).onCues(list);
        }
    }

    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        if (PlayerView.access$200(this.this$0) != null) {
            if (i2 != 0) {
                if (i != 0) {
                    i = (((float) i) * f) / ((float) i2);
                    if ((PlayerView.access$300(this.this$0) instanceof TextureView) != 0) {
                        if (i3 == 90 || i3 == 270) {
                            i = 1.0f / i;
                        }
                        if (PlayerView.access$400(this.this$0) != 0) {
                            PlayerView.access$300(this.this$0).removeOnLayoutChangeListener(this);
                        }
                        PlayerView.access$402(this.this$0, i3);
                        if (PlayerView.access$400(this.this$0) != 0) {
                            PlayerView.access$300(this.this$0).addOnLayoutChangeListener(this);
                        }
                        PlayerView.access$500((TextureView) PlayerView.access$300(this.this$0), PlayerView.access$400(this.this$0));
                    }
                    PlayerView.access$200(this.this$0).setAspectRatio(i);
                }
            }
            i = 1065353216;
            if ((PlayerView.access$300(this.this$0) instanceof TextureView) != 0) {
                i = 1.0f / i;
                if (PlayerView.access$400(this.this$0) != 0) {
                    PlayerView.access$300(this.this$0).removeOnLayoutChangeListener(this);
                }
                PlayerView.access$402(this.this$0, i3);
                if (PlayerView.access$400(this.this$0) != 0) {
                    PlayerView.access$300(this.this$0).addOnLayoutChangeListener(this);
                }
                PlayerView.access$500((TextureView) PlayerView.access$300(this.this$0), PlayerView.access$400(this.this$0));
            }
            PlayerView.access$200(this.this$0).setAspectRatio(i);
        }
    }

    public void onRenderedFirstFrame() {
        if (PlayerView.access$600(this.this$0) != null) {
            PlayerView.access$600(this.this$0).setVisibility(4);
        }
    }

    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        PlayerView.access$700(this.this$0, null);
    }

    public void onPlayerStateChanged(boolean z, int i) {
        PlayerView.access$800(this.this$0);
        PlayerView.access$900(this.this$0);
        if (PlayerView.access$1000(this.this$0) && PlayerView.access$1100(this.this$0)) {
            this.this$0.hideController();
        } else {
            PlayerView.access$1200(this.this$0, 0);
        }
    }

    public void onPositionDiscontinuity(int i) {
        if (PlayerView.access$1000(this.this$0) != 0 && PlayerView.access$1100(this.this$0) != 0) {
            this.this$0.hideController();
        }
    }

    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        PlayerView.access$500((TextureView) view, PlayerView.access$400(this.this$0));
    }
}
