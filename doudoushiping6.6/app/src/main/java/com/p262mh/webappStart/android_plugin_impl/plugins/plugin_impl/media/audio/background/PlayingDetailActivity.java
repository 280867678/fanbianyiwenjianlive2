package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer;
import com.p262mh.webappStart.util.C8220a;
import com.p262mh.webappStart.util.C8266o;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayingDetailActivity */
/* loaded from: classes4.dex */
public class PlayingDetailActivity extends AppCompatActivity implements CZMediaPlayer.PlayStateListener {
    private static final String TAG = "PlayingDetailActivity";
    private ImageView btn_play_controll;
    private SeekBar seekBar;
    private TextView tv_current_time;
    private TextView tv_total_time;

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onPrepare() {
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onSeeking() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8220a.m43414a().m43413a(this);
        setContentView(C5201R.C5205layout.web_sdk_activity_playing_detail);
        initView();
        PlayerServiceMananger.getInstance().getMediaPlayer().addPlayStateListener(this);
    }

    private void initView() {
        final ImageView imageView = (ImageView) findViewById(C5201R.C5204id.img_cover);
        if (TextUtils.isEmpty(PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl())) {
            Log.e(TAG, "initView: CoverImgUrl not setted");
        } else if (PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl().startsWith(C17720u.f56329b)) {
            SelectionSpec.getInstance().imageEngine.load(this, imageView, PlayerServiceMananger.getInstance().getMediaPlayer().getWebViewFragment().realPath(PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl()));
        } else {
            SelectionSpec.getInstance().imageEngine.download(WebApplication.getInstance().getApplication(), PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl(), new CommonCallBack<File>() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayingDetailActivity.1
                public void onResult(File file) {
                    SelectionSpec.getInstance().imageEngine.load(PlayingDetailActivity.this, imageView, file);
                }

                @Override // com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack
                public void onFailure(Exception exc) {
                    exc.printStackTrace();
                }
            });
        }
        ((TextView) findViewById(C5201R.C5204id.tv_title)).setText(PlayerServiceMananger.getInstance().getMediaPlayer().getTitle());
        this.btn_play_controll = (ImageView) findViewById(C5201R.C5204id.btn_play_controll);
        this.btn_play_controll.setImageResource(PlayerServiceMananger.getInstance().getMediaPlayer().isPlaying() ? C5201R.mipmap.btn_pause : C5201R.mipmap.btn_play);
        this.tv_current_time = (TextView) findViewById(C5201R.C5204id.tv_current_time);
        this.tv_total_time = (TextView) findViewById(C5201R.C5204id.tv_total_time);
        this.seekBar = (SeekBar) findViewById(C5201R.C5204id.seekBar);
        this.seekBar.setMax(100);
        this.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayingDetailActivity.2
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                PlayerServiceMananger.getInstance().getMediaPlayer().wx_seek((int) (((seekBar.getProgress() / 100.0f) * PlayerServiceMananger.getInstance().getMediaPlayer().getDuration()) / 1000.0f));
            }
        });
        this.btn_play_controll.setOnClickListener(new View.OnClickListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayingDetailActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlayerServiceMananger.getInstance().change();
            }
        });
        findViewById(C5201R.C5204id.btn_back).setOnClickListener(new View.OnClickListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayingDetailActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlayingDetailActivity.this.finish();
            }
        });
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.seekBar.setProgress(100);
        this.btn_play_controll.setImageResource(C5201R.mipmap.btn_play);
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onMpStart() {
        this.btn_play_controll.setImageResource(C5201R.mipmap.btn_pause);
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onMpStop() {
        this.btn_play_controll.setImageResource(C5201R.mipmap.btn_play);
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onMpPause() {
        this.btn_play_controll.setImageResource(C5201R.mipmap.btn_play);
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onPlaying(int i, int i2) {
        Logger.m51440i(TAG, "onPlaying,currentPosition = " + i + ",duration = " + i2);
        this.tv_current_time.setText(C8266o.m43305a((long) i));
        this.tv_total_time.setText(C8266o.m43305a((long) i2));
        this.seekBar.setProgress((int) ((((float) i) * 100.0f) / ((float) i2)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8220a.m43414a().m43411b(this);
    }
}
