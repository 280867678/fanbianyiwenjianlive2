package com.mh.webappStart.test.audio;

import android.media.MediaPlayer;
import android.media.MediaPlayer.OnBufferingUpdateListener;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.Wx;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.InnerAudioContextZZBMediaPlayer;
import java.io.IOException;

public class ManyAudioPlayActivity extends AppCompatActivity implements OnBufferingUpdateListener {
    InnerAudioContextZZBMediaPlayer[] innerAudioContexts = new InnerAudioContextZZBMediaPlayer[3];

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.web_sdk_activity_many_audio_play);
    }

    public void start(View view) throws IOException {
        for (view = null; view < 3; view++) {
            this.innerAudioContexts[view] = Wx.createInnerAudioContext();
            this.innerAudioContexts[view].setAudioStreamType(3);
            this.innerAudioContexts[view].setOnBufferingUpdateListener(this);
            if (view == null) {
                this.innerAudioContexts[view].setDataSource("http://49.234.81.36/3M.mp3");
            } else if (view == 1) {
                this.innerAudioContexts[view].setDataSource("http://49.234.81.36/4M.m4a");
            } else if (view == 2) {
                this.innerAudioContexts[view].setDataSource("http://49.234.81.36/18M.flac");
            }
            this.innerAudioContexts[view].start();
        }
    }

    public void stop(View view) {
        for (view = null; view < 3; view++) {
            this.innerAudioContexts[view].stop();
        }
    }

    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        Logger.i(mediaPlayer.toString(), Integer.valueOf(i));
    }
}
