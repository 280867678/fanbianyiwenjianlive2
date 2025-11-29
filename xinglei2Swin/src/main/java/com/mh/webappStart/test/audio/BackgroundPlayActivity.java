package com.mh.webappStart.test.audio;

import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.mh.webapp_extensions.R;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger$OnServiceStateListener;
import com.mh.webappStart.util.NotificationUtil;
import com.mh.webappStart.util.NotificationUtil.OnNextLitener;
import java.io.IOException;

public class BackgroundPlayActivity extends AppCompatActivity {
    private ZZBMediaPlayer zzbMediaPlayer;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.web_sdk_activity_background_play);
        if (VERSION.SDK_INT >= 19) {
            NotificationUtil.openNotificationSetting(this, new OnNextLitener() {
                public void onNext() {
                    Toast.makeText(BackgroundPlayActivity.this, "已开启通知权限", 0).show();
                }
            });
        }
    }

    public void open(View view) {
        PlayerServiceMananger.getInstance().start(new PlayerServiceMananger$OnServiceStateListener() {
            public void onServiceCreated() {
                BackgroundPlayActivity.this.zzbMediaPlayer = PlayerServiceMananger.getInstance().getMediaPlayer();
            }
        });
    }

    public void close(View view) {
        PlayerServiceMananger.getInstance().destroy();
        this.zzbMediaPlayer = null;
    }

    public void play(View view) throws IOException {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.setAutoplay(true);
            this.zzbMediaPlayer.setWxLoop(true);
            this.zzbMediaPlayer.setSrc("http://devimages.apple.com/iphone/samples/bipbop/bipbopall.m3u8");
        }
    }

    public void pause(View view) {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.wx_pause();
        }
    }

    public void stop(View view) {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.wx_stop();
        }
    }

    public void volume_low(View view) {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.setVolume(0.2f);
        }
    }

    public void volume_high(View view) {
        view = this.zzbMediaPlayer;
        if (view != null) {
            view.setVolume(1.0f);
        }
    }
}
