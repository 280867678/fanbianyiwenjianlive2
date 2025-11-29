package com.p262mh.webappStart.test.audio;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.C8188Wx;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.InnerAudioContextZZBMediaPlayer;
import java.io.IOException;

/* renamed from: com.mh.webappStart.test.audio.ManyAudioPlayActivity */
/* loaded from: classes4.dex */
public class ManyAudioPlayActivity extends AppCompatActivity implements MediaPlayer.OnBufferingUpdateListener {

    /* renamed from: a */
    InnerAudioContextZZBMediaPlayer[] f26428a = new InnerAudioContextZZBMediaPlayer[3];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5201R.C5205layout.web_sdk_activity_many_audio_play);
    }

    public void start(View view) throws IOException {
        for (int i = 0; i < 3; i++) {
            this.f26428a[i] = C8188Wx.createInnerAudioContext();
            this.f26428a[i].setAudioStreamType(3);
            this.f26428a[i].setOnBufferingUpdateListener(this);
            if (i == 0) {
                this.f26428a[i].setDataSource("http://49.234.81.36/3M.mp3");
            } else if (i == 1) {
                this.f26428a[i].setDataSource("http://49.234.81.36/4M.m4a");
            } else if (i == 2) {
                this.f26428a[i].setDataSource("http://49.234.81.36/18M.flac");
            }
            this.f26428a[i].start();
        }
    }

    public void stop(View view) {
        for (int i = 0; i < 3; i++) {
            this.f26428a[i].stop();
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        Logger.m51440i(mediaPlayer.toString(), Integer.valueOf(i));
    }
}
