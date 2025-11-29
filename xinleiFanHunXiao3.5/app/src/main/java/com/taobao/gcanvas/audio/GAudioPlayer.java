package com.taobao.gcanvas.audio;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Environment;
import com.seven.movie.commonres.utils.CommonUtils;
import com.taobao.gcanvas.GCanvasResult;
import com.taobao.gcanvas.util.GLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes9.dex */
public class GAudioPlayer implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener {
    private static final String LOG_TAG = "GAudioPlayer";
    private static int MEDIA_DURATION = 2;
    private static int MEDIA_ERROR = 9;
    private static int MEDIA_ERR_ABORTED = 1;
    private static int MEDIA_ERR_DECODE = 3;
    private static int MEDIA_ERR_NETWORK = 2;
    private static int MEDIA_ERR_NONE_ACTIVE = 0;
    private static int MEDIA_ERR_NONE_SUPPORTED = 4;
    private static int MEDIA_POSITION = 3;
    private static int MEDIA_READY = 4;
    private static int MEDIA_STATE = 1;
    private String audioFile;
    private GAudioHandler handler;

    /* renamed from: id */
    private String f3324id;
    private MediaRecorder recorder;
    private GCanvasResult resultContext;
    private String tempFile;
    private MODE mode = MODE.NONE;
    private STATE state = STATE.MEDIA_NONE;
    private float duration = -1.0f;
    private MediaPlayer player = null;
    private boolean prepareOnly = true;
    private int seekOnPrepared = 0;
    private int recorderCount = 0;

    /* loaded from: classes9.dex */
    public enum MODE {
        NONE,
        PLAY,
        RECORD
    }

    /* loaded from: classes9.dex */
    public enum STATE {
        MEDIA_NONE,
        MEDIA_STARTING,
        MEDIA_RUNNING,
        MEDIA_PAUSED,
        MEDIA_STOPPED,
        MEDIA_LOADING
    }

    public GAudioPlayer(GAudioHandler gAudioHandler, String str, String str2, GCanvasResult gCanvasResult) {
        this.audioFile = null;
        this.recorder = null;
        this.tempFile = null;
        this.handler = gAudioHandler;
        this.f3324id = str;
        this.audioFile = str2;
        this.recorder = new MediaRecorder();
        this.resultContext = gCanvasResult;
        if (Environment.getExternalStorageState().equals("mounted")) {
            this.tempFile = Environment.getExternalStorageDirectory().getAbsolutePath() + "/tmprecording.3gp";
            return;
        }
        this.tempFile = "/data/data/" + gAudioHandler.getActivity().getPackageName() + "/cache/tmprecording.3gp";
    }

    public void setSourceAudio(String str) {
        this.audioFile = str;
    }

    private void sendJavascript(String str) {
        GCanvasResult gCanvasResult = this.resultContext;
        if (gCanvasResult != null) {
            gCanvasResult.calljs(str);
        }
    }

    public void startRecording(String str) {
        int i = C84531.$SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[this.mode.ordinal()];
        if (i == 1) {
            sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
        } else if (i == 2) {
            this.audioFile = str;
            this.recorder.setOutputFormat(0);
            this.recorder.setAudioEncoder(0);
            this.recorder.setOutputFile(this.tempFile);
            try {
                this.recorder.prepare();
                this.recorder.start();
                setState(STATE.MEDIA_RUNNING);
                this.recorderCount++;
            } catch (IOException e) {
                e.printStackTrace();
                sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
                sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
            }
        } else if (i == 3) {
            sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
        }
    }

    public void moveFile(String str) {
        File file = new File(this.tempFile);
        if (!str.startsWith("/")) {
            if (Environment.getExternalStorageState().equals("mounted")) {
                str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + str;
            } else {
                str = "/data/data/" + this.handler.getActivity().getPackageName() + "/cache/" + str;
            }
        }
        if (!file.renameTo(new File(str))) {
            GLog.m1070e(LOG_TAG, "FAILED " + ("renaming " + this.tempFile + " to " + str));
        }
    }

    public void stopRecording() {
        MediaRecorder mediaRecorder = this.recorder;
        if (mediaRecorder != null && this.recorderCount > 0) {
            try {
                if (this.state == STATE.MEDIA_RUNNING) {
                    mediaRecorder.stop();
                    setState(STATE.MEDIA_STOPPED);
                }
                this.recorderCount--;
                this.recorder.reset();
                moveFile(this.audioFile);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void startPlaying(String str) {
        MediaPlayer mediaPlayer;
        if (!readyPlayer(str) || (mediaPlayer = this.player) == null) {
            this.prepareOnly = false;
            return;
        }
        mediaPlayer.start();
        setState(STATE.MEDIA_RUNNING);
        this.seekOnPrepared = 0;
    }

    public void seekToPlaying(int i) {
        if (readyPlayer(this.audioFile)) {
            this.player.seekTo(i);
            sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_POSITION + ", " + (i / 1000.0f) + ");");
            return;
        }
        this.seekOnPrepared = i;
    }

    public void loadingAudio() {
        if (readyPlayer(this.audioFile)) {
            sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_READY + ");");
        }
    }

    public void pausePlaying() {
        MediaPlayer mediaPlayer;
        if (this.state != STATE.MEDIA_RUNNING || (mediaPlayer = this.player) == null) {
            sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_NONE_ACTIVE + "});");
            return;
        }
        mediaPlayer.pause();
        setState(STATE.MEDIA_PAUSED);
    }

    public void stopPlaying() {
        STATE state = this.state;
        if (state == STATE.MEDIA_RUNNING || state == STATE.MEDIA_PAUSED) {
            this.player.pause();
            this.player.seekTo(0);
            setState(STATE.MEDIA_STOPPED);
            return;
        }
        sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_NONE_ACTIVE + "});");
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        setState(STATE.MEDIA_STOPPED);
    }

    public long getCurrentPosition() {
        STATE state = this.state;
        if (state != STATE.MEDIA_RUNNING && state != STATE.MEDIA_PAUSED) {
            return -1L;
        }
        int currentPosition = this.player.getCurrentPosition();
        sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_POSITION + ", " + (currentPosition / 1000.0f) + ");");
        return currentPosition;
    }

    public boolean isStreaming(String str) {
        return str.contains("http://") || str.contains("https://");
    }

    public float getDuration(String str) {
        if (this.recorder != null) {
            return -2.0f;
        }
        if (this.player != null) {
            return this.duration;
        }
        this.prepareOnly = true;
        startPlaying(str);
        return this.duration;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.player.setOnCompletionListener(this);
        seekToPlaying(this.seekOnPrepared);
        if (!this.prepareOnly) {
            this.player.start();
            setState(STATE.MEDIA_RUNNING);
            this.seekOnPrepared = 0;
        } else {
            setState(STATE.MEDIA_STARTING);
        }
        this.duration = getDurationInSeconds();
        this.prepareOnly = true;
        sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_DURATION + CommonUtils.COMMA_STR + this.duration + ");");
    }

    private float getDurationInSeconds() {
        return this.player.getDuration() / 1000.0f;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.player.stop();
        this.player.release();
        sendJavascript("Media.onStatus('" + this.f3324id + "', { \"code\":" + i + "});");
        return false;
    }

    private void setMode(MODE mode) {
        this.mode = mode;
    }

    public int getState() {
        return this.state.ordinal();
    }

    private void setState(STATE state) {
        if (this.state != state) {
            sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_STATE + ", " + state.ordinal() + ");");
        }
        this.state = state;
    }

    public void setVolume(float f) {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
    }

    public void destroy() {
        if (this.player != null) {
            STATE state = this.state;
            if (state == STATE.MEDIA_RUNNING || state == STATE.MEDIA_PAUSED) {
                this.player.stop();
                setState(STATE.MEDIA_STOPPED);
            }
            this.player.release();
            this.player = null;
        }
        if (this.recorder != null) {
            stopRecording();
            this.recorder.release();
            this.recorder = null;
        }
    }

    private boolean playMode() {
        int i = C84531.$SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[this.mode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                setMode(MODE.PLAY);
            } else if (i == 3) {
                sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.taobao.gcanvas.audio.GAudioPlayer$1 */
    /* loaded from: classes9.dex */
    public static /* synthetic */ class C84531 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE;
        static final /* synthetic */ int[] $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE = new int[STATE.values().length];

        static {
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_STARTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_RUNNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_STOPPED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE = new int[MODE.values().length];
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[MODE.PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[MODE.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[MODE.RECORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private boolean readyPlayer(String str) {
        if (playMode()) {
            switch (C84531.$SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[this.state.ordinal()]) {
                case 1:
                    if (this.player == null) {
                        this.player = new MediaPlayer();
                    }
                    try {
                        loadAudioFile(str);
                        break;
                    } catch (Exception unused) {
                        sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
                        break;
                    }
                case 2:
                    this.prepareOnly = false;
                    return false;
                case 3:
                case 4:
                case 5:
                    return true;
                case 6:
                    if (this.audioFile.compareTo(str) == 0) {
                        this.player.seekTo(0);
                        this.player.pause();
                        return true;
                    }
                    this.player.reset();
                    try {
                        loadAudioFile(str);
                    } catch (Exception unused2) {
                        sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
                    }
                    return false;
                default:
                    sendJavascript("Media.onStatus('" + this.f3324id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
                    break;
            }
        }
        return false;
    }

    private void loadAudioFile(String str) throws IllegalArgumentException, SecurityException, IllegalStateException, IOException {
        if (isStreaming(str)) {
            this.player.setDataSource(str);
            this.player.setAudioStreamType(3);
            setMode(MODE.PLAY);
            setState(STATE.MEDIA_STARTING);
            this.player.setOnPreparedListener(this);
            this.player.prepareAsync();
            return;
        }
        if (str.startsWith("/android_asset/")) {
            AssetFileDescriptor openFd = this.handler.getActivity().getAssets().openFd(str.substring(15));
            this.player.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
        } else if (new File(str).exists()) {
            FileInputStream fileInputStream = new FileInputStream(str);
            this.player.setDataSource(fileInputStream.getFD());
            fileInputStream.close();
        } else {
            throw new IOException();
        }
        setState(STATE.MEDIA_STARTING);
        this.player.setOnPreparedListener(this);
        this.player.prepare();
        this.duration = getDurationInSeconds();
    }
}
