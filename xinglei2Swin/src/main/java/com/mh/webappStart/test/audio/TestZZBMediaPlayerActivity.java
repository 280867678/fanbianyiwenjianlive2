package com.mh.webappStart.test.audio;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.mh.webapp_extensions.R;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;

public class TestZZBMediaPlayerActivity extends AppCompatActivity {
    private ZZBMediaPlayer zzbMediaPlayer;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.web_sdk_activity_test_zzbmedia_player);
        this.zzbMediaPlayer = new ZZBMediaPlayer();
        this.zzbMediaPlayer.setAutoplay(true);
        try {
            this.zzbMediaPlayer.setWxLoop(true);
            this.zzbMediaPlayer.start();
            this.zzbMediaPlayer.setSrc("http://demo.srs.com/live/livestream.m3u8");
        } catch (Bundle bundle2) {
            bundle2.printStackTrace();
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_destroy();
        }
    }

    public void wx_play(View view) {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.wx_play();
        }
    }

    public void wx_pause(View view) {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.wx_pause();
        }
    }

    public void wx_stop(View view) {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.wx_stop();
        }
    }

    public void wx_seek(View view) {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.wx_seek(60);
        }
    }
}
