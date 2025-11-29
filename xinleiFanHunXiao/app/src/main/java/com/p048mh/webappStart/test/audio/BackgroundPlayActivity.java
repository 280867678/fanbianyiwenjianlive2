package com.p048mh.webappStart.test.audio;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.p031mh.webapp_extensions.C1990R;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger;
import com.p048mh.webappStart.util.NotificationUtil;
import java.io.IOException;

/* renamed from: com.mh.webappStart.test.audio.BackgroundPlayActivity */
/* loaded from: classes8.dex */
public class BackgroundPlayActivity extends AppCompatActivity {
    private ZZBMediaPlayer zzbMediaPlayer;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1990R.C1995layout.web_sdk_activity_background_play);
        if (Build.VERSION.SDK_INT >= 19) {
            NotificationUtil.openNotificationSetting(this, new NotificationUtil.OnNextLitener() { // from class: com.mh.webappStart.test.audio.BackgroundPlayActivity.1
                @Override // com.p048mh.webappStart.util.NotificationUtil.OnNextLitener
                public void onNext() {
                    Toast.makeText(BackgroundPlayActivity.this, "已开启通知权限", 0).show();
                }
            });
        }
    }

    public void open(View view) {
        PlayerServiceMananger.getInstance().start(new PlayerServiceMananger.OnServiceStateListener() { // from class: com.mh.webappStart.test.audio.BackgroundPlayActivity.2
            @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger.OnServiceStateListener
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
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.setAutoplay(true);
            this.zzbMediaPlayer.setWxLoop(true);
            this.zzbMediaPlayer.setSrc("http://devimages.apple.com/iphone/samples/bipbop/bipbopall.m3u8");
        }
    }

    public void pause(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_pause();
        }
    }

    public void stop(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_stop();
        }
    }

    public void volume_low(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.setVolume(0.2f);
        }
    }

    public void volume_high(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.zzbMediaPlayer;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.setVolume(1.0f);
        }
    }
}
