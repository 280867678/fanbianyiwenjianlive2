package com.p076mh.webappStart.test.audio;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.p005v7.app.AppCompatActivity;
import android.view.View;
import com.gen.p060mh.webapp_extensions.R$layout;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.C2278Wx;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.InnerAudioContextZZBMediaPlayer;
import java.io.IOException;

/* renamed from: com.mh.webappStart.test.audio.ManyAudioPlayActivity */
public class ManyAudioPlayActivity extends AppCompatActivity implements MediaPlayer.OnBufferingUpdateListener {
    InnerAudioContextZZBMediaPlayer[] innerAudioContexts = new InnerAudioContextZZBMediaPlayer[3];

    /* access modifiers changed from: protected */
    @Override // android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.ComponentActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.web_sdk_activity_many_audio_play);
    }

    public void start(View view) throws IOException {
        for (int i = 0; i < 3; i++) {
            this.innerAudioContexts[i] = C2278Wx.createInnerAudioContext();
            this.innerAudioContexts[i].setAudioStreamType(3);
            this.innerAudioContexts[i].setOnBufferingUpdateListener(this);
            if (i == 0) {
                this.innerAudioContexts[i].setDataSource("http://49.234.81.36/3M.mp3");
            } else if (i == 1) {
                this.innerAudioContexts[i].setDataSource("http://49.234.81.36/4M.m4a");
            } else if (i == 2) {
                this.innerAudioContexts[i].setDataSource("http://49.234.81.36/18M.flac");
            }
            this.innerAudioContexts[i].start();
        }
    }

    public void stop(View view) {
        for (int i = 0; i < 3; i++) {
            this.innerAudioContexts[i].stop();
        }
    }

    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        Logger.m1712i(mediaPlayer.toString(), Integer.valueOf(i));
    }
}
