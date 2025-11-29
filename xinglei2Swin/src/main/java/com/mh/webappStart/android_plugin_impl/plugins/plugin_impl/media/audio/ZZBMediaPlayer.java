package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio;

import android.media.AudioManager;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.util.Log;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BaseUnity;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig.InnerAudioOption;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.InnerAudioContextCalls;

public class ZZBMediaPlayer extends CZMediaPlayer implements InnerAudioContextCalls {
    private static final String TAG = "ZZBMediaPlayer";
    private boolean autoplay;
    private int buffered;
    private String coverImgUrl;
    private String epname;
    private boolean loop;
    private final CZMediaPlayer$OnCZAudioFocusChangeListener onCZAudioFocusChangeListener;
    private CZMediaPlayer$PlayStateListener playStateListener;
    private String protocol;
    private String singer;
    private String src;
    private int startTime;
    private String title;
    private BaseUnity unity;
    private float volume;
    private String webUrl;
    protected IWebFragmentController webViewFragment;
    private boolean wx_onCanplay;
    private boolean wx_onEnded;
    private boolean wx_onError;
    private boolean wx_onPause;
    private boolean wx_onPlay;
    private boolean wx_onSeeked;
    private boolean wx_onSeeking;
    private boolean wx_onStop;
    private boolean wx_onTimeUpdate;
    private boolean wx_onWaiting;

    public ZZBMediaPlayer() {
        this.src = null;
        this.startTime = 0;
        this.autoplay = false;
        this.loop = false;
        this.volume = 1.0f;
        this.title = null;
        String str = "";
        this.epname = str;
        this.singer = str;
        this.coverImgUrl = str;
        this.webUrl = str;
        this.protocol = "http";
        this.wx_onCanplay = false;
        this.wx_onPlay = false;
        this.wx_onPause = false;
        this.wx_onStop = false;
        this.wx_onEnded = false;
        this.wx_onTimeUpdate = false;
        this.wx_onError = false;
        this.wx_onWaiting = false;
        this.wx_onSeeking = false;
        this.wx_onSeeked = false;
        this.buffered = 0;
        this.playStateListener = new CZMediaPlayer$PlayStateListener() {
            public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                return false;
            }

            public void onPrepare() {
            }

            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                mediaPlayer = new StringBuilder();
                mediaPlayer.append("onCommonError: what = ");
                mediaPlayer.append(i);
                mediaPlayer.append(",extra = ");
                mediaPlayer.append(i2);
                Logger.i(ZZBMediaPlayer.TAG, mediaPlayer.toString());
                if (ZZBMediaPlayer.this.wx_onError != null) {
                    ZZBMediaPlayer.this.runTask(0, JsCallBackKeys.ON_ERR_AUDIO);
                }
                return true;
            }

            public void onSeekComplete(MediaPlayer mediaPlayer) {
                if (ZZBMediaPlayer.this.wx_onSeeked != null) {
                    ZZBMediaPlayer.this.runTask(null, JsCallBackKeys.ON_SEEKED_AUDIO);
                }
            }

            public void onMpStart() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onMpStart: ");
                stringBuilder.append(ZZBMediaPlayer.this.wx_onPlay);
                Log.e(ZZBMediaPlayer.TAG, stringBuilder.toString());
                if (ZZBMediaPlayer.this.wx_onPlay) {
                    ZZBMediaPlayer.this.runTask(null, JsCallBackKeys.ON_PLAY_AUDIO);
                }
            }

            public void onMpStop() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onMpStart: ");
                stringBuilder.append(ZZBMediaPlayer.this.wx_onStop);
                Log.e(ZZBMediaPlayer.TAG, stringBuilder.toString());
                if (ZZBMediaPlayer.this.wx_onStop) {
                    ZZBMediaPlayer.this.runTask(null, JsCallBackKeys.ON_STOP_AUDIO);
                }
            }

            public void onMpPause() {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onMpPause: ");
                stringBuilder.append(ZZBMediaPlayer.this.wx_onPause);
                Log.e(ZZBMediaPlayer.TAG, stringBuilder.toString());
                if (ZZBMediaPlayer.this.wx_onPause) {
                    ZZBMediaPlayer.this.runTask(null, JsCallBackKeys.ON_PAUSE_AUDIO);
                }
            }

            public void onSeeking() {
                if (ZZBMediaPlayer.this.wx_onSeeking) {
                    ZZBMediaPlayer.this.runTask(null, JsCallBackKeys.ON_SEEKING_AUDIO);
                }
            }

            public void onPlaying(int i, int i2) {
                if (ZZBMediaPlayer.this.wx_onTimeUpdate != 0) {
                    ZZBMediaPlayer.this.runTask(null, JsCallBackKeys.ON_UPDATE_AUDIO);
                }
                if (ZZBMediaPlayer.this.wx_onWaiting != 0 && i > ZZBMediaPlayer.this.buffered) {
                    ZZBMediaPlayer.this.runTask(null, JsCallBackKeys.ON_WAIT_AUDIO);
                }
            }

            public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
                mediaPlayer = ZZBMediaPlayer.this;
                mediaPlayer.buffered = (int) ((((float) i) / 1120403456) * ((float) mediaPlayer.getDuration()));
            }

            public void onCompletion(MediaPlayer mediaPlayer) {
                if (ZZBMediaPlayer.this.wx_onEnded != null) {
                    ZZBMediaPlayer.this.runTask(null, JsCallBackKeys.ON_END_AUDIO);
                }
            }
        };
        this.onCZAudioFocusChangeListener = new CZMediaPlayer$OnCZAudioFocusChangeListener() {
            public void audiofocus_gain(AudioManager audioManager, OnAudioFocusChangeListener onAudioFocusChangeListener) {
            }

            public void audiofocus_loss_transient_can_duck(AudioManager audioManager, OnAudioFocusChangeListener onAudioFocusChangeListener) {
            }

            public void audiofocus_loss(AudioManager audioManager, OnAudioFocusChangeListener onAudioFocusChangeListener) {
                if (InnerAudioOption.mixWithOther == null) {
                    ZZBMediaPlayer.this.pause();
                }
            }

            public void audiofocus_loss_transient(AudioManager audioManager, OnAudioFocusChangeListener onAudioFocusChangeListener) {
                ZZBMediaPlayer.this.pause();
            }
        };
        Logger.i(TAG, "ZZBMediaPlayer 构造方法Call了");
        this.startTime = 0;
        this.autoplay = false;
        this.loop = false;
        this.volume = 1.0f;
        addPlayStateListener(this.playStateListener);
        setOnCZAudioFocusChangeListener(this.onCZAudioFocusChangeListener);
    }

    public ZZBMediaPlayer(BaseUnity baseUnity) {
        this();
        this.unity = baseUnity;
    }

    protected void myStart() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("myStart222 ");
        stringBuilder.append(this.mState);
        Log.e(TAG, stringBuilder.toString());
        if (this.mState != CZMediaPlayer$State.PAUSED) {
            int i = this.startTime;
            if (i > 0) {
                seekTo(i);
            }
        }
        super.myStart();
    }

    public void seekTo(int i) throws IllegalStateException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("seekTo: ");
        stringBuilder.append(i);
        stringBuilder.append("秒");
        Log.e(TAG, stringBuilder.toString());
        super.seekTo(i * 1000);
    }

    public void wx_play() {
        if (!InnerAudioOption.mixWithOther) {
            requestAudioFocus();
        }
        start();
    }

    public void wx_pause() {
        pause();
    }

    public void wx_stop() {
        this.startTime = 0;
        stop();
    }

    public void wx_seek(int i) {
        seekTo(i);
    }

    public void wx_destroy() {
        release();
    }

    public int wx_getDuration() {
        return (int) (((float) getDuration()) / 1000.0f);
    }

    public int wx_getCurrent() {
        return (int) (((float) getCurrentPosition()) / 1000.0f);
    }

    public int wx_getBuffered() {
        return this.buffered;
    }

    public void wx_onCanplay() {
        this.wx_onCanplay = true;
    }

    public void wx_offCanplay() {
        this.wx_onCanplay = false;
    }

    public void onPrepared(MediaPlayer mediaPlayer) {
        super.onPrepared(mediaPlayer);
        if (this.wx_onCanplay != null) {
            runTask(null, JsCallBackKeys.ON_CAN_PLAY_AUDIO);
        }
    }

    public void wx_onPlay() {
        this.wx_onPlay = true;
    }

    public void wx_offPlay() {
        this.wx_onPlay = false;
    }

    public void wx_onPause() {
        Log.e(TAG, "wx_onPause: ");
        this.wx_onPause = true;
    }

    public void wx_offPause() {
        Log.e(TAG, "wx_offPause: ");
        this.wx_onPause = false;
    }

    public void wx_onStop() {
        this.wx_onStop = true;
    }

    public void wx_offStop() {
        this.wx_onStop = false;
    }

    public void wx_onEnded() {
        this.wx_onEnded = true;
    }

    public void wx_offEnded() {
        this.wx_onEnded = false;
    }

    public void wx_onTimeUpdate() {
        this.wx_onTimeUpdate = true;
    }

    public void wx_offTimeUpdate() {
        this.wx_onTimeUpdate = false;
    }

    public void wx_onError() {
        this.wx_onError = true;
    }

    public void wx_offError() {
        this.wx_onError = false;
    }

    public void wx_onWaiting() {
        this.wx_onWaiting = true;
    }

    public void wx_offWaiting() {
        this.wx_onWaiting = false;
    }

    public void wx_onSeeking() {
        this.wx_onSeeking = true;
    }

    public void wx_offSeeking() {
        this.wx_onSeeking = false;
    }

    public void wx_onSeeked() {
        this.wx_onSeeked = true;
    }

    public void wx_offSeeked() {
        this.wx_onSeeked = false;
    }

    private void runTask(Runnable runnable, String str) {
        if (runnable != null) {
            runnable.run();
        }
        runnable = this.unity;
        if (runnable != null) {
            runnable.responseFunctionCallBackSuccess(str);
        } else {
            Log.e(TAG, "runTask but unity == null");
        }
    }

    public void setSrc(String str) {
        try {
            this.src = str;
            setDataSource(str);
            if (this.autoplay != null) {
                start();
            }
        } catch (String str2) {
            str2.printStackTrace();
            onCommonError();
        }
    }

    protected void onCommonError() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onCommonError: ");
        stringBuilder.append(this.wx_onError);
        Log.e(TAG, stringBuilder.toString());
        if (this.wx_onError) {
            runTask(null, JsCallBackKeys.ON_ERR_AUDIO);
        }
    }

    public String getSrc() {
        return this.src;
    }

    public void setStartTime(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setStartTime: ");
        stringBuilder.append(i);
        Log.e(TAG, stringBuilder.toString());
        this.startTime = i;
    }

    public void setAutoplay(boolean z) {
        this.autoplay = z;
        if (z && !TextUtils.isEmpty(this.src)) {
            start();
        }
    }

    public void setWxLoop(boolean z) {
        this.loop = z;
        setLooping(z);
    }

    public void setVolume(float f) {
        this.volume = f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setVolume ");
        stringBuilder.append(f);
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        Logger.i(str, stringBuilder2);
        if (f < 0.0f || f > 1.0f) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Illegal Volume: ");
            stringBuilder.append(f);
            Logger.i(str, stringBuilder.toString());
            return;
        }
        setVolume(f, f);
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setTitle: ");
        stringBuilder.append(str);
        Log.e(TAG, stringBuilder.toString());
        this.title = str;
    }

    public String getEpname() {
        return this.epname;
    }

    public void setEpname(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setEpname: ");
        stringBuilder.append(str);
        Log.e(TAG, stringBuilder.toString());
        this.epname = str;
    }

    public String getSinger() {
        return this.singer;
    }

    public void setSinger(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setSinger: ");
        stringBuilder.append(str);
        Log.e(TAG, stringBuilder.toString());
        this.singer = str;
    }

    public String getCoverImgUrl() {
        return this.coverImgUrl;
    }

    public void setCoverImgUrl(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setCoverImgUrl: ");
        stringBuilder.append(str);
        Log.e(TAG, stringBuilder.toString());
        this.coverImgUrl = str;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setWebUrl(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setWebUrl: ");
        stringBuilder.append(str);
        Log.e(TAG, stringBuilder.toString());
        this.webUrl = str;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public void setProtocol(String str) {
        this.protocol = str;
    }

    public void setWebViewFragment(IWebFragmentController iWebFragmentController) {
        this.webViewFragment = iWebFragmentController;
    }

    public IWebFragmentController getWebViewFragment() {
        return this.webViewFragment;
    }

    public void setUnity(BaseUnity baseUnity) {
        this.unity = baseUnity;
    }
}
