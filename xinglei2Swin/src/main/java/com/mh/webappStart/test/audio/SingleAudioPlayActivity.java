package com.mh.webappStart.test.audio;

import android.media.MediaPlayer;
import android.media.MediaPlayer.OnBufferingUpdateListener;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.mh.webapp_extensions.R;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.Wx;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.InnerAudioContextZZBMediaPlayer;

public class SingleAudioPlayActivity extends AppCompatActivity implements OnBufferingUpdateListener {
    private InnerAudioContextZZBMediaPlayer innerAudioContext;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.web_sdk_activity_audio_play);
        this.innerAudioContext = Wx.createInnerAudioContext();
        try {
            this.innerAudioContext.setAudioStreamType(3);
            this.innerAudioContext.setOnBufferingUpdateListener(this);
            this.innerAudioContext.setDataSource("https://m10.music.126.net/20190919093926/6d199bf69d07ffab8c264c70d3585b66/yyaac/555a/0652/050c/b005df5eda18803f28d02f18f7668b1a.m4a");
        } catch (Bundle bundle2) {
            bundle2.printStackTrace();
        }
        this.innerAudioContext.setOnCompletionListener(new SingleAudioPlayActivity$1(this));
    }

    public void play(View view) {
        this.innerAudioContext.start();
    }

    public void pause(View view) {
        this.innerAudioContext.pause();
    }

    public void stop(View view) {
        this.innerAudioContext.stop();
    }

    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        mediaPlayer = new StringBuilder();
        mediaPlayer.append("onBufferingUpdate: ");
        mediaPlayer.append(i);
        Log.e("SingleAudioPlayActivity", mediaPlayer.toString());
    }
}
