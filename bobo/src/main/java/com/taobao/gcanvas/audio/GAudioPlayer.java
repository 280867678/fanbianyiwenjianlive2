package com.taobao.gcanvas.audio;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Environment;
import com.taobao.gcanvas.GCanvasResult;
import com.taobao.gcanvas.util.GLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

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
    private String audioFile = null;
    private float duration = -1.0f;
    private GAudioHandler handler;
    private String id;
    private MODE mode = MODE.NONE;
    private MediaPlayer player = null;
    private boolean prepareOnly = true;
    private MediaRecorder recorder = null;
    private int recorderCount = 0;
    private GCanvasResult resultContext;
    private int seekOnPrepared = 0;
    private STATE state = STATE.MEDIA_NONE;
    private String tempFile = null;

    public enum MODE {
        NONE,
        PLAY,
        RECORD
    }

    public enum STATE {
        MEDIA_NONE,
        MEDIA_STARTING,
        MEDIA_RUNNING,
        MEDIA_PAUSED,
        MEDIA_STOPPED,
        MEDIA_LOADING
    }

    public GAudioPlayer(GAudioHandler gAudioHandler, String str, String str2, GCanvasResult gCanvasResult) {
        this.handler = gAudioHandler;
        this.id = str;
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
        int i = AnonymousClass1.$SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[this.mode.ordinal()];
        if (i == 1) {
            sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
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
            } catch (IllegalStateException e) {
                e.printStackTrace();
                sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
            } catch (IOException e2) {
                e2.printStackTrace();
                sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
            }
        } else if (i == 3) {
            sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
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
            GLog.e(LOG_TAG, "FAILED " + ("renaming " + this.tempFile + " to " + str));
        }
    }

    public void stopRecording() {
        if (this.recorder != null && this.recorderCount > 0) {
            try {
                if (this.state == STATE.MEDIA_RUNNING) {
                    this.recorder.stop();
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
            sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_POSITION + ", " + (((float) i) / 1000.0f) + ");");
            return;
        }
        this.seekOnPrepared = i;
    }

    public void loadingAudio() {
        if (readyPlayer(this.audioFile)) {
            sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_READY + ");");
        }
    }

    public void pausePlaying() {
        MediaPlayer mediaPlayer;
        if (this.state != STATE.MEDIA_RUNNING || (mediaPlayer = this.player) == null) {
            sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_NONE_ACTIVE + "});");
            return;
        }
        mediaPlayer.pause();
        setState(STATE.MEDIA_PAUSED);
    }

    public void stopPlaying() {
        if (this.state == STATE.MEDIA_RUNNING || this.state == STATE.MEDIA_PAUSED) {
            this.player.pause();
            this.player.seekTo(0);
            setState(STATE.MEDIA_STOPPED);
            return;
        }
        sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_NONE_ACTIVE + "});");
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
        setState(STATE.MEDIA_STOPPED);
    }

    public long getCurrentPosition() {
        if (this.state != STATE.MEDIA_RUNNING && this.state != STATE.MEDIA_PAUSED) {
            return -1;
        }
        int currentPosition = this.player.getCurrentPosition();
        sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_POSITION + ", " + (((float) currentPosition) / 1000.0f) + ");");
        return (long) currentPosition;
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
        sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_DURATION + "," + this.duration + ");");
    }

    private float getDurationInSeconds() {
        return ((float) this.player.getDuration()) / 1000.0f;
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.player.stop();
        this.player.release();
        sendJavascript("Media.onStatus('" + this.id + "', { \"code\":" + i + "});");
        return false;
    }

    private void setMode(MODE mode2) {
        this.mode = mode2;
    }

    public int getState() {
        return this.state.ordinal();
    }

    private void setState(STATE state2) {
        if (this.state != state2) {
            sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_STATE + ", " + state2.ordinal() + ");");
        }
        this.state = state2;
    }

    public void setVolume(float f) {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
    }

    public void destroy() {
        if (this.player != null) {
            if (this.state == STATE.MEDIA_RUNNING || this.state == STATE.MEDIA_PAUSED) {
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
        int i = AnonymousClass1.$SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[this.mode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                setMode(MODE.PLAY);
            } else if (i == 3) {
                sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.taobao.gcanvas.audio.GAudioPlayer$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE = new int[MODE.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|(2:15|16)|17|19|20|21|22|(3:23|24|26)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|(2:15|16)|17|19|20|21|22|(3:23|24|26)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(21:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|(2:15|16)|17|19|20|21|22|23|24|26) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0035 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0040 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0068 */
        static {
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE = new int[STATE.values().length];
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_STARTING.ordinal()] = 3;
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_RUNNING.ordinal()] = 4;
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_PAUSED.ordinal()] = 5;
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE[STATE.MEDIA_STOPPED.ordinal()] = 6;
            } catch (NoSuchFieldError unused3) {
            }
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[MODE.PLAY.ordinal()] = 1;
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[MODE.NONE.ordinal()] = 2;
            try {
                $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[MODE.RECORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private boolean readyPlayer(String str) {
        if (playMode()) {
            switch (this.state) {
                case MEDIA_NONE:
                    if (this.player == null) {
                        this.player = new MediaPlayer();
                    }
                    try {
                        loadAudioFile(str);
                        break;
                    } catch (Exception unused) {
                        sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
                        break;
                    }
                case MEDIA_LOADING:
                    this.prepareOnly = false;
                    return false;
                case MEDIA_STARTING:
                case MEDIA_RUNNING:
                case MEDIA_PAUSED:
                    return true;
                case MEDIA_STOPPED:
                    if (this.audioFile.compareTo(str) == 0) {
                        this.player.seekTo(0);
                        this.player.pause();
                        return true;
                    }
                    this.player.reset();
                    try {
                        loadAudioFile(str);
                    } catch (Exception unused2) {
                        sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
                    }
                    return false;
                default:
                    sendJavascript("Media.onStatus('" + this.id + "', " + MEDIA_ERROR + ", { \"code\":" + MEDIA_ERR_ABORTED + "});");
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
