package com.p262mh.webappStart.test.audio;

import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;

/* renamed from: com.mh.webappStart.test.audio.TestZZBMediaPlayerActivity */
/* loaded from: classes4.dex */
public class TestZZBMediaPlayerActivity extends AppCompatActivity {

    /* renamed from: a */
    private ZZBMediaPlayer f26431a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5201R.C5205layout.web_sdk_activity_test_zzbmedia_player);
        this.f26431a = new ZZBMediaPlayer();
        this.f26431a.setAutoplay(true);
        try {
            this.f26431a.setWxLoop(true);
            this.f26431a.start();
            this.f26431a.setSrc("http://demo.srs.com/live/livestream.m3u8");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ZZBMediaPlayer zZBMediaPlayer = this.f26431a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_destroy();
        }
    }

    public void wx_play(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.f26431a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_play();
        }
    }

    public void wx_pause(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.f26431a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_pause();
        }
    }

    public void wx_stop(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.f26431a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_stop();
        }
    }

    public void wx_seek(View view) {
        ZZBMediaPlayer zZBMediaPlayer = this.f26431a;
        if (zZBMediaPlayer != null) {
            zZBMediaPlayer.wx_seek(60);
        }
    }
}
