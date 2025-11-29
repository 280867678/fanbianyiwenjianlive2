package com.p262mh.webappStart.test.audio;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.C8188Wx;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.InnerAudioContextZZBMediaPlayer;
import java.io.IOException;

/* renamed from: com.mh.webappStart.test.audio.SingleAudioPlayActivity */
/* loaded from: classes4.dex */
public class SingleAudioPlayActivity extends AppCompatActivity implements MediaPlayer.OnBufferingUpdateListener {

    /* renamed from: a */
    private InnerAudioContextZZBMediaPlayer f26429a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5201R.C5205layout.web_sdk_activity_audio_play);
        this.f26429a = C8188Wx.createInnerAudioContext();
        try {
            this.f26429a.setAudioStreamType(3);
            this.f26429a.setOnBufferingUpdateListener(this);
            this.f26429a.setDataSource("https://m10.music.126.net/20190919093926/6d199bf69d07ffab8c264c70d3585b66/yyaac/555a/0652/050c/b005df5eda18803f28d02f18f7668b1a.m4a");
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.f26429a.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.mh.webappStart.test.audio.SingleAudioPlayActivity.1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                Log.e("SingleAudioPlayActivity", "onCompletion: ");
            }
        });
    }

    public void play(View view) {
        this.f26429a.start();
    }

    public void pause(View view) {
        this.f26429a.pause();
    }

    public void stop(View view) {
        this.f26429a.stop();
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        Log.e("SingleAudioPlayActivity", "onBufferingUpdate: " + i);
    }
}
