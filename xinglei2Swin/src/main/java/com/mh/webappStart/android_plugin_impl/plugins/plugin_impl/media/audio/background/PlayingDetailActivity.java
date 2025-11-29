package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer$PlayStateListener;
import com.mh.webappStart.util.ActivityManager;
import com.mh.webappStart.util.TimeUtils;
import java.io.File;

public class PlayingDetailActivity extends AppCompatActivity implements CZMediaPlayer$PlayStateListener {
    private static final String TAG = "PlayingDetailActivity";
    private ImageView btn_play_controll;
    private SeekBar seekBar;
    private TextView tv_current_time;
    private TextView tv_total_time;

    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    public void onPrepare() {
    }

    public void onSeekComplete(MediaPlayer mediaPlayer) {
    }

    public void onSeeking() {
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityManager.getInstance().addActivity(this);
        setContentView(R.layout.web_sdk_activity_playing_detail);
        initView();
        PlayerServiceMananger.getInstance().getMediaPlayer().addPlayStateListener(this);
    }

    private void initView() {
        final ImageView imageView = (ImageView) findViewById(R.id.img_cover);
        if (TextUtils.isEmpty(PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl())) {
            Log.e(TAG, "initView: CoverImgUrl not setted");
        } else if (PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl().startsWith("app")) {
            SelectionSpec.getInstance().imageEngine.load(this, imageView, PlayerServiceMananger.getInstance().getMediaPlayer().getWebViewFragment().realPath(PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl()));
        } else {
            SelectionSpec.getInstance().imageEngine.download(WebApplication.getInstance().getApplication(), PlayerServiceMananger.getInstance().getMediaPlayer().getCoverImgUrl(), new CommonCallBack<File>() {
                public void onResult(File file) {
                    SelectionSpec.getInstance().imageEngine.load(PlayingDetailActivity.this, imageView, file);
                }

                public void onFailure(Exception exception) {
                    exception.printStackTrace();
                }
            });
        }
        ((TextView) findViewById(R.id.tv_title)).setText(PlayerServiceMananger.getInstance().getMediaPlayer().getTitle());
        this.btn_play_controll = (ImageView) findViewById(R.id.btn_play_controll);
        this.btn_play_controll.setImageResource(PlayerServiceMananger.getInstance().getMediaPlayer().isPlaying() ? R.mipmap.btn_pause : R.mipmap.btn_play);
        this.tv_current_time = (TextView) findViewById(R.id.tv_current_time);
        this.tv_total_time = (TextView) findViewById(R.id.tv_total_time);
        this.seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.seekBar.setMax(100);
        this.seekBar.setOnSeekBarChangeListener(new PlayingDetailActivity$2(this));
        this.btn_play_controll.setOnClickListener(new PlayingDetailActivity$3(this));
        findViewById(R.id.btn_back).setOnClickListener(new PlayingDetailActivity$4(this));
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
        this.seekBar.setProgress(100);
        this.btn_play_controll.setImageResource(R.mipmap.btn_play);
    }

    public void onMpStart() {
        this.btn_play_controll.setImageResource(R.mipmap.btn_pause);
    }

    public void onMpStop() {
        this.btn_play_controll.setImageResource(R.mipmap.btn_play);
    }

    public void onMpPause() {
        this.btn_play_controll.setImageResource(R.mipmap.btn_play);
    }

    public void onPlaying(int i, int i2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlaying,currentPosition = ");
        stringBuilder.append(i);
        stringBuilder.append(",duration = ");
        stringBuilder.append(i2);
        Logger.i(TAG, stringBuilder.toString());
        this.tv_current_time.setText(TimeUtils.calculatTimeHMS((long) i));
        this.tv_total_time.setText(TimeUtils.calculatTimeHMS((long) i2));
        this.seekBar.setProgress((int) ((((float) i) * 1120403456) / ((float) i2)));
    }

    protected void onDestroy() {
        super.onDestroy();
        ActivityManager.getInstance().removeActivity(this);
    }
}
