package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.view.View;
import android.view.View.OnClickListener;

class PlayingDetailActivity$3 implements OnClickListener {
    final /* synthetic */ PlayingDetailActivity this$0;

    PlayingDetailActivity$3(PlayingDetailActivity playingDetailActivity) {
        this.this$0 = playingDetailActivity;
    }

    public void onClick(View view) {
        PlayerServiceMananger.getInstance().change();
    }
}
