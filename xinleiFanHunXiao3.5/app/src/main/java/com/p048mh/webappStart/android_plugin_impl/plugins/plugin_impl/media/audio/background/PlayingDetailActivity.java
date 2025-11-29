package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.p031mh.webapp_extensions.C1989R;
import com.gen.p031mh.webapp_extensions.WebApplication;
import com.gen.p031mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p031mh.webapps.utils.Logger;
import com.p048mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer;
import com.p048mh.webappStart.util.ActivityManager;
import com.p048mh.webappStart.util.TimeUtils;
import java.io.File;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayingDetailActivity */
/* loaded from: classes8.dex */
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

    @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onPrepare() {
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
    }

    @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onSeeking() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityManager.getInstance().addActivity(this);
        setContentView(C1989R.C1994layout.web_sdk_activity_playing_detail);
        initView();
        PlayerServiceMananger.getInstance().getMediaPlayer().addPlayStateListener(this);
    }

    private void initView() {
        final ImageView imageView = (ImageView) findViewById(C1989R.C1993id.img_cover);
        if (TextUtils.isEmpty(PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl())) {
            Log.e(TAG, "initView: CoverImgUrl not setted");
        } else if (PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl().startsWith("app")) {
            SelectionSpec.getInstance().imageEngine.load(this, imageView, PlayerServiceMananger.getInstance().getMediaPlayer().getWebViewFragment().realPath(PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl()));
        } else {
            SelectionSpec.getInstance().imageEngine.download(WebApplication.getInstance().getApplication(), PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl(), new CommonCallBack<File>() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayingDetailActivity.1
                public void onResult(File file) {
                    SelectionSpec.getInstance().imageEngine.load(PlayingDetailActivity.this, imageView, file);
                }

                @Override // com.p048mh.webappStart.android_plugin_impl.callback.CommonCallBack
                public void onFailure(Exception exc) {
                    exc.printStackTrace();
                }
            });
        }
        ((TextView) findViewById(C1989R.C1993id.tv_title)).setText(PlayerServiceMananger.getInstance().getMediaPlayer().getTitle());
        this.btn_play_controll = (ImageView) findViewById(C1989R.C1993id.btn_play_controll);
        this.btn_play_controll.setImageResource(PlayerServiceMananger.getInstance().getMediaPlayer().isPlaying() ? C1989R.mipmap.btn_pause : C1989R.mipmap.btn_play);
        this.tv_current_time = (TextView) findViewById(C1989R.C1993id.tv_current_time);
        this.tv_total_time = (TextView) findViewById(C1989R.C1993id.tv_total_time);
        this.seekBar = (SeekBar) findViewById(C1989R.C1993id.seekBar);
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
        findViewById(C1989R.C1993id.btn_back).setOnClickListener(new View.OnClickListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayingDetailActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlayingDetailActivity.this.finish();
            }
        });
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.seekBar.setProgress(100);
        this.btn_play_controll.setImageResource(C1989R.mipmap.btn_play);
    }

    @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onMpStart() {
        this.btn_play_controll.setImageResource(C1989R.mipmap.btn_pause);
    }

    @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onMpStop() {
        this.btn_play_controll.setImageResource(C1989R.mipmap.btn_play);
    }

    @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onMpPause() {
        this.btn_play_controll.setImageResource(C1989R.mipmap.btn_play);
    }

    @Override // com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
    public void onPlaying(int i, int i2) {
        Logger.m1533i(TAG, "onPlaying,currentPosition = " + i + ",duration = " + i2);
        this.tv_current_time.setText(TimeUtils.calculatTimeHMS((long) i));
        this.tv_total_time.setText(TimeUtils.calculatTimeHMS((long) i2));
        this.seekBar.setProgress((int) ((((float) i) * 100.0f) / ((float) i2)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ActivityManager.getInstance().removeActivity(this);
    }
}
