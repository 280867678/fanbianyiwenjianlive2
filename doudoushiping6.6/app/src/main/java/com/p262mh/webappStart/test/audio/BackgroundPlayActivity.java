package com.p262mh.webappStart.test.audio;

import android.os.Build;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger;
import com.p262mh.webappStart.util.C8256k;
import java.io.IOException;

/* renamed from: com.mh.webappStart.test.audio.BackgroundPlayActivity */
/* loaded from: classes4.dex */
public class BackgroundPlayActivity extends AppCompatActivity {

    /* renamed from: a */
    private ZZBMediaPlayer f26425a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5201R.C5205layout.web_sdk_activity_background_play);
        if (Build.VERSION.SDK_INT >= 19) {
            C8256k.m43327a(this, new C8256k.AbstractC8259a() { // from class: com.mh.webappStart.test.audio.BackgroundPlayActivity.1
                @Override // com.p262mh.webappStart.util.C8256k.AbstractC8259a
                public void onNext() {
                    Toast.makeText(BackgroundPlayActivity.this, "已开启通知权限", 0).show();
                }
            });
        }
    }

    public void open(View view) {
        PlayerServiceMananger.getInstance().start(new PlayerServiceMananger.OnServiceStateListener() { // from class: com.mh.webappStart.test.audio.BackgroundPlayActivity.2
            @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger.OnServiceStateListener
            public void onServiceCreated() {
                BackgroundPlayActivity.this.f26425a = PlayerServiceMananger.getInstance().getMediaPlayer();
            }
        });
    }

    public void close(View view) {
        PlayerServiceMananger.getInstance().destroy();
        this.f26425a = null;
    }

    public void play(View view) throws IOException {
        ZZBMediaPlayer zZBMediaPlayer = this.f26425a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.setAutoplay(true);
            this.f26425a.setWxLoop(true);
            this.f26425a.setSrc("http://devimages.apple.com/iphone/samples/bipbop/bipbopall.m3u8");
        }
    }

    public void pause(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.f26425a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_pause();
        }
    }

    public void stop(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.f26425a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_stop();
        }
    }

    public void volume_low(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.f26425a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.setVolume(0.2f);
        }
    }

    public void volume_high(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.f26425a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.setVolume(1.0f);
        }
    }
}
