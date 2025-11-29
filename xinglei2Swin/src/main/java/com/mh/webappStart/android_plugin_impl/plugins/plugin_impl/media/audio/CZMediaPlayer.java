package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioAttributes.Builder;
import android.media.AudioManager;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnBufferingUpdateListener;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnInfoListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.media.MediaPlayer.OnSeekCompleteListener;
import android.util.Log;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.utils.Logger;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig.InnerAudioOption;
import com.mh.webappStart.util.TimeCounter;
import com.mh.webappStart.util.TimeCounter.TimeCallBack;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CZMediaPlayer extends MediaPlayer implements OnBufferingUpdateListener, OnCompletionListener, OnErrorListener, OnInfoListener, OnPreparedListener, OnSeekCompleteListener, TimeCallBack {
    private static final String TAG = "CZMediaPlayer";
    private int duration = -1;
    private boolean isNetMode = false;
    private OnAudioFocusChangeListener mAudioFocusChange = new CZMediaPlayer$1(this);
    private AudioManager mAudioManager;
    protected CZMediaPlayer$State mState = CZMediaPlayer$State.IDLE;
    private CZMediaPlayer$OnCZAudioFocusChangeListener onCZAudioFocusChangeListener;
    private List<CZMediaPlayer$PlayStateListener> playStateListenerList;
    private TimeCounter timeCounter;

    public CZMediaPlayer() {
        Logger.i(TAG, "CZMediaPlayer 构造方法Call了");
        init();
    }

    private void init() {
        this.playStateListenerList = new ArrayList();
        this.mState = CZMediaPlayer$State.IDLE;
        this.isNetMode = false;
        if (!InnerAudioOption.mixWithOther) {
            requestAudioFocus();
        }
        setOnCompletionListener(this);
        setOnBufferingUpdateListener(this);
        setOnSeekCompleteListener(this);
        setOnErrorListener(this);
        setOnInfoListener(this);
        this.timeCounter = new TimeCounter();
        this.timeCounter.setDelayTime(350);
        this.timeCounter.setTimeCallBack(this);
    }

    protected void requestAudioFocus() {
        this.mAudioManager = (AudioManager) WebApplication.getInstance().getApplication().getSystemService("audio");
        this.mAudioManager.requestAudioFocus(this.mAudioFocusChange, 3, 1);
    }

    public void addPlayStateListener(CZMediaPlayer$PlayStateListener cZMediaPlayer$PlayStateListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("addPlayStateListener: ");
        stringBuilder.append(cZMediaPlayer$PlayStateListener);
        Logger.i(TAG, stringBuilder.toString());
        this.playStateListenerList.add(cZMediaPlayer$PlayStateListener);
    }

    public void setOnCZAudioFocusChangeListener(CZMediaPlayer$OnCZAudioFocusChangeListener cZMediaPlayer$OnCZAudioFocusChangeListener) {
        this.onCZAudioFocusChangeListener = cZMediaPlayer$OnCZAudioFocusChangeListener;
    }

    public void setDataSource(String str) throws IOException, IllegalArgumentException, IllegalStateException, SecurityException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setDataSource: ");
        stringBuilder.append(str);
        Logger.i(TAG, stringBuilder.toString());
        if (CZMediaPlayer$State.IDLE != this.mState) {
            reset();
        }
        super.setDataSource(str);
        this.mState = CZMediaPlayer$State.INITIALIZED;
        this.isNetMode = true;
    }

    public void reset() {
        Logger.i(TAG, "reset: ");
        super.reset();
        this.mState = CZMediaPlayer$State.IDLE;
        this.isNetMode = false;
    }

    public int getDuration() {
        if (CZMediaPlayer$State.access$300(this.mState) < CZMediaPlayer$State.access$300(CZMediaPlayer$State.PREPARED) || CZMediaPlayer$State.access$300(this.mState) > CZMediaPlayer$State.access$300(CZMediaPlayer$State.PLAYBACKCOMPLETED)) {
            return 0;
        }
        this.duration = super.getDuration();
        return this.duration;
    }

    public void start() throws IllegalStateException {
        if (isPlaying()) {
            Logger.i("is playing now,don't call start again");
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("start: mState = ");
        stringBuilder.append(this.mState);
        Log.e(TAG, stringBuilder.toString());
        CZMediaPlayer$State cZMediaPlayer$State = CZMediaPlayer$State.PREPARED;
        CZMediaPlayer$State cZMediaPlayer$State2 = this.mState;
        if (cZMediaPlayer$State == cZMediaPlayer$State2) {
            myStart();
        } else if (CZMediaPlayer$State.INITIALIZED == cZMediaPlayer$State2) {
            setOnPreparedListener(new CZMediaPlayer$2(this));
            prepareAsync();
        } else if (CZMediaPlayer$State.PREPARING == cZMediaPlayer$State2) {
            Logger.i("is preparing now,please wait...");
        } else if (CZMediaPlayer$State.STOP == cZMediaPlayer$State2) {
            setOnPreparedListener(new CZMediaPlayer$3(this));
            prepareAsync();
        } else {
            myStart();
        }
    }

    protected void myStart() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("myStart111");
        stringBuilder.append(this.mState);
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Log.e(str, stringBuilder2);
        super.start();
        this.mState = CZMediaPlayer$State.STARTED;
        Logger.i(str, TtmlNode.START);
        for (CZMediaPlayer$PlayStateListener onMpStart : this.playStateListenerList) {
            onMpStart.onMpStart();
        }
        this.timeCounter.startCount();
    }

    public void pause() throws IllegalStateException {
        if (CZMediaPlayer$State.STARTED == this.mState) {
            myPause();
        } else {
            Logger.i(TAG, "pause can only called after start");
        }
    }

    private void myPause() {
        super.pause();
        this.mState = CZMediaPlayer$State.PAUSED;
        Logger.i(TAG, PlayRecord.FLOW_TAG_PAUSE);
        for (CZMediaPlayer$PlayStateListener onMpPause : this.playStateListenerList) {
            onMpPause.onMpPause();
        }
        this.timeCounter.stop();
    }

    public void stop() throws IllegalStateException {
        CZMediaPlayer$State cZMediaPlayer$State = CZMediaPlayer$State.STARTED;
        CZMediaPlayer$State cZMediaPlayer$State2 = this.mState;
        if (!(cZMediaPlayer$State == cZMediaPlayer$State2 || CZMediaPlayer$State.PAUSED == cZMediaPlayer$State2)) {
            if (CZMediaPlayer$State.PLAYBACKCOMPLETED != cZMediaPlayer$State2) {
                Logger.i(TAG, "pause can only called after on state STARTED,PAUSED,PLAYBACKCOMPLETED");
                return;
            }
        }
        myStop();
    }

    private void myStop() {
        super.stop();
        this.mState = CZMediaPlayer$State.STOP;
        Logger.i(TAG, "stop");
        for (CZMediaPlayer$PlayStateListener onMpStop : this.playStateListenerList) {
            onMpStop.onMpStop();
        }
        this.timeCounter.stop();
    }

    public void prepareAsync() throws IllegalStateException {
        Logger.i(TAG, "prepareAsync: ");
        this.mState = CZMediaPlayer$State.PREPARING;
        super.prepareAsync();
        for (CZMediaPlayer$PlayStateListener onPrepare : this.playStateListenerList) {
            onPrepare.onPrepare();
        }
    }

    public void prepare() throws IOException, IllegalStateException {
        this.mState = CZMediaPlayer$State.PREPARING;
        super.prepare();
        for (CZMediaPlayer$PlayStateListener onPrepare : this.playStateListenerList) {
            onPrepare.onPrepare();
        }
    }

    public void seekTo(int i) throws IllegalStateException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("seekTo: ");
        stringBuilder.append(i);
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Logger.i(str, stringBuilder2);
        CZMediaPlayer$State cZMediaPlayer$State = CZMediaPlayer$State.PREPARED;
        CZMediaPlayer$State cZMediaPlayer$State2 = this.mState;
        if (!(cZMediaPlayer$State == cZMediaPlayer$State2 || CZMediaPlayer$State.STARTED == cZMediaPlayer$State2 || CZMediaPlayer$State.PAUSED == cZMediaPlayer$State2)) {
            if (CZMediaPlayer$State.PLAYBACKCOMPLETED != cZMediaPlayer$State2) {
                Log.e(str, "call seekTo on Illegal state");
                return;
            }
        }
        super.seekTo(i);
        for (CZMediaPlayer$PlayStateListener onSeeking : this.playStateListenerList) {
            onSeeking.onSeeking();
        }
    }

    public void release() {
        super.release();
        this.mState = CZMediaPlayer$State.END;
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.mAudioFocusChange);
        }
        TimeCounter timeCounter = this.timeCounter;
        if (timeCounter != null) {
            timeCounter.stop();
            this.timeCounter = null;
        }
        this.playStateListenerList.clear();
        this.onCZAudioFocusChangeListener = null;
        this.timeCounter = null;
        this.mAudioManager = null;
        this.isNetMode = false;
    }

    public static MediaPlayer create(Context context, MediaPlayer mediaPlayer, int i) {
        return create(context, mediaPlayer, i, null, 0);
    }

    public static MediaPlayer create(Context context, MediaPlayer mediaPlayer, int i, AudioAttributes audioAttributes, int i2) {
        String str = "create failed:";
        String str2 = TAG;
        try {
            context = context.getResources().openRawResourceFd(i);
            if (context == null) {
                return null;
            }
            if (audioAttributes == null) {
                audioAttributes = new Builder().build();
            }
            mediaPlayer.setAudioAttributes(audioAttributes);
            mediaPlayer.setAudioSessionId(i2);
            mediaPlayer.setDataSource(context.getFileDescriptor(), context.getStartOffset(), context.getLength());
            context.close();
            mediaPlayer.prepare();
            return mediaPlayer;
        } catch (Context context2) {
            Log.d(str2, str, context2);
            return null;
        } catch (Context context22) {
            Log.d(str2, str, context22);
            return null;
        } catch (Context context222) {
            Log.d(str2, str, context222);
            return null;
        }
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
        this.mState = CZMediaPlayer$State.PLAYBACKCOMPLETED;
        for (CZMediaPlayer$PlayStateListener onCompletion : this.playStateListenerList) {
            onCompletion.onCompletion(mediaPlayer);
        }
        this.timeCounter.stop();
    }

    public CZMediaPlayer$State getmState() {
        return this.mState;
    }

    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        for (CZMediaPlayer$PlayStateListener onBufferingUpdate : this.playStateListenerList) {
            onBufferingUpdate.onBufferingUpdate(mediaPlayer, i);
        }
    }

    public void onTime(int i, long j) {
        if (this.timeCounter != 0) {
            for (CZMediaPlayer$PlayStateListener cZMediaPlayer$PlayStateListener : this.playStateListenerList) {
                if (this.duration < 0) {
                    this.duration = getDuration();
                }
                cZMediaPlayer$PlayStateListener.onPlaying(getCurrentPosition(), this.duration);
            }
        }
    }

    public void onPrepared(MediaPlayer mediaPlayer) {
        this.mState = CZMediaPlayer$State.PREPARED;
        Logger.i(TAG, "inner call onPrepared: ");
    }

    public void onSeekComplete(MediaPlayer mediaPlayer) {
        for (CZMediaPlayer$PlayStateListener onSeekComplete : this.playStateListenerList) {
            onSeekComplete.onSeekComplete(mediaPlayer);
        }
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        TimeCounter timeCounter = this.timeCounter;
        if (timeCounter != null) {
            timeCounter.startCount();
        }
        this.mState = CZMediaPlayer$State.ERROR;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onError: what = ");
        stringBuilder.append(i);
        stringBuilder.append(",extra = ");
        stringBuilder.append(i2);
        Logger.i(TAG, stringBuilder.toString());
        for (CZMediaPlayer$PlayStateListener onError : this.playStateListenerList) {
            onError.onError(mediaPlayer, i, i2);
        }
        return true;
    }

    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        for (CZMediaPlayer$PlayStateListener onInfo : this.playStateListenerList) {
            onInfo.onInfo(mediaPlayer, i, i2);
        }
        return true;
    }
}
