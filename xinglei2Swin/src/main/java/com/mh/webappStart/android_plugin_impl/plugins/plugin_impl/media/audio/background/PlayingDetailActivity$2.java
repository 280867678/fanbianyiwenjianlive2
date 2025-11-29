package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;

class PlayingDetailActivity$2 implements OnSeekBarChangeListener {
    final /* synthetic */ PlayingDetailActivity this$0;

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    PlayingDetailActivity$2(PlayingDetailActivity playingDetailActivity) {
        this.this$0 = playingDetailActivity;
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        PlayerServiceMananger.getInstance().getMediaPlayer().wx_seek((int) (((((float) seekBar.getProgress()) / 100.0f) * ((float) PlayerServiceMananger.getInstance().getMediaPlayer().getDuration())) / 1000.0f));
    }
}
