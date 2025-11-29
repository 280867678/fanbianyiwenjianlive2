package com.taobao.gcanvas.audio;

import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.media.MediaRecorder;
import android.os.Environment;
import com.taobao.gcanvas.GCanvasResult;
import com.taobao.gcanvas.util.GLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class GAudioPlayer implements OnCompletionListener, OnPreparedListener, OnErrorListener {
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

    /* renamed from: com.taobao.gcanvas.audio.GAudioPlayer$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE = new int[MODE.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE = new int[STATE.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.taobao.gcanvas.audio.GAudioPlayer.STATE.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE = r0;
            r0 = 1;
            r1 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = com.taobao.gcanvas.audio.GAudioPlayer.STATE.MEDIA_NONE;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = r2.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1[r2] = r0;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r1 = 2;
            r2 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = com.taobao.gcanvas.audio.GAudioPlayer.STATE.MEDIA_LOADING;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2[r3] = r1;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r2 = 3;
            r3 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = com.taobao.gcanvas.audio.GAudioPlayer.STATE.MEDIA_STARTING;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r3[r4] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r3 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r4 = com.taobao.gcanvas.audio.GAudioPlayer.STATE.MEDIA_RUNNING;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r3[r4] = r5;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r3 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r4 = com.taobao.gcanvas.audio.GAudioPlayer.STATE.MEDIA_PAUSED;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r5 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r3[r4] = r5;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r3 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE;	 Catch:{ NoSuchFieldError -> 0x004b }
            r4 = com.taobao.gcanvas.audio.GAudioPlayer.STATE.MEDIA_STOPPED;	 Catch:{ NoSuchFieldError -> 0x004b }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r5 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r3[r4] = r5;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r3 = com.taobao.gcanvas.audio.GAudioPlayer.MODE.values();
            r3 = r3.length;
            r3 = new int[r3];
            $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE = r3;
            r3 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE;	 Catch:{ NoSuchFieldError -> 0x005e }
            r4 = com.taobao.gcanvas.audio.GAudioPlayer.MODE.PLAY;	 Catch:{ NoSuchFieldError -> 0x005e }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x005e }
            r3[r4] = r0;	 Catch:{ NoSuchFieldError -> 0x005e }
        L_0x005e:
            r0 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE;	 Catch:{ NoSuchFieldError -> 0x0068 }
            r3 = com.taobao.gcanvas.audio.GAudioPlayer.MODE.NONE;	 Catch:{ NoSuchFieldError -> 0x0068 }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x0068 }
            r0[r3] = r1;	 Catch:{ NoSuchFieldError -> 0x0068 }
        L_0x0068:
            r0 = $SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE;	 Catch:{ NoSuchFieldError -> 0x0072 }
            r1 = com.taobao.gcanvas.audio.GAudioPlayer.MODE.RECORD;	 Catch:{ NoSuchFieldError -> 0x0072 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0072 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0072 }
        L_0x0072:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.audio.GAudioPlayer.1.<clinit>():void");
        }
    }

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
        if (Environment.getExternalStorageState().equals("mounted") != null) {
            gAudioHandler = new StringBuilder();
            gAudioHandler.append(Environment.getExternalStorageDirectory().getAbsolutePath());
            gAudioHandler.append("/tmprecording.3gp");
            this.tempFile = gAudioHandler.toString();
            return;
        }
        str = new StringBuilder();
        str.append("/data/data/");
        str.append(gAudioHandler.getActivity().getPackageName());
        str.append("/cache/tmprecording.3gp");
        this.tempFile = str.toString();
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
        String str2 = "});";
        String str3 = ", { \"code\":";
        String str4 = "', ";
        String str5 = "Media.onStatus('";
        if (i == 1) {
            str = new StringBuilder();
            str.append(str5);
            str.append(this.id);
            str.append(str4);
            str.append(MEDIA_ERROR);
            str.append(str3);
            str.append(MEDIA_ERR_ABORTED);
            str.append(str2);
            sendJavascript(str.toString());
        } else if (i == 2) {
            this.audioFile = str;
            this.recorder.setOutputFormat(0);
            this.recorder.setAudioEncoder(0);
            this.recorder.setOutputFile(this.tempFile);
            try {
                this.recorder.prepare();
                this.recorder.start();
                setState(STATE.MEDIA_RUNNING);
                this.recorderCount += 1;
            } catch (String str6) {
                str6.printStackTrace();
                str6 = new StringBuilder();
                str6.append(str5);
                str6.append(this.id);
                str6.append(str4);
                str6.append(MEDIA_ERROR);
                str6.append(str3);
                str6.append(MEDIA_ERR_ABORTED);
                str6.append(str2);
                sendJavascript(str6.toString());
            } catch (String str62) {
                str62.printStackTrace();
                str62 = new StringBuilder();
                str62.append(str5);
                str62.append(this.id);
                str62.append(str4);
                str62.append(MEDIA_ERROR);
                str62.append(str3);
                str62.append(MEDIA_ERR_ABORTED);
                str62.append(str2);
                sendJavascript(str62.toString());
            }
        } else if (i == 3) {
            str62 = new StringBuilder();
            str62.append(str5);
            str62.append(this.id);
            str62.append(str4);
            str62.append(MEDIA_ERROR);
            str62.append(str3);
            str62.append(MEDIA_ERR_ABORTED);
            str62.append(str2);
            sendJavascript(str62.toString());
        }
    }

    public void moveFile(String str) {
        File file = new File(this.tempFile);
        if (!str.startsWith("/")) {
            StringBuilder stringBuilder;
            if (Environment.getExternalStorageState().equals("mounted")) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
                stringBuilder.append(File.separator);
                stringBuilder.append(str);
                str = stringBuilder.toString();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("/data/data/");
                stringBuilder.append(this.handler.getActivity().getPackageName());
                stringBuilder.append("/cache/");
                stringBuilder.append(str);
                str = stringBuilder.toString();
            }
        }
        if (!file.renameTo(new File(str))) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("renaming ");
            stringBuilder2.append(this.tempFile);
            stringBuilder2.append(" to ");
            stringBuilder2.append(str);
            str = stringBuilder2.toString();
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("FAILED ");
            stringBuilder2.append(str);
            GLog.e(LOG_TAG, stringBuilder2.toString());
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
        if (readyPlayer(str) != null) {
            str = this.player;
            if (str != null) {
                str.start();
                setState(STATE.MEDIA_RUNNING);
                this.seekOnPrepared = 0;
                return;
            }
        }
        this.prepareOnly = false;
    }

    public void seekToPlaying(int i) {
        if (readyPlayer(this.audioFile)) {
            this.player.seekTo(i);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media.onStatus('");
            stringBuilder.append(this.id);
            stringBuilder.append("', ");
            stringBuilder.append(MEDIA_POSITION);
            stringBuilder.append(", ");
            stringBuilder.append(((float) i) / 1148846080);
            stringBuilder.append(");");
            sendJavascript(stringBuilder.toString());
            return;
        }
        this.seekOnPrepared = i;
    }

    public void loadingAudio() {
        if (readyPlayer(this.audioFile)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media.onStatus('");
            stringBuilder.append(this.id);
            stringBuilder.append("', ");
            stringBuilder.append(MEDIA_READY);
            stringBuilder.append(");");
            sendJavascript(stringBuilder.toString());
        }
    }

    public void pausePlaying() {
        if (this.state == STATE.MEDIA_RUNNING) {
            MediaPlayer mediaPlayer = this.player;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
                setState(STATE.MEDIA_PAUSED);
                return;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Media.onStatus('");
        stringBuilder.append(this.id);
        stringBuilder.append("', ");
        stringBuilder.append(MEDIA_ERROR);
        stringBuilder.append(", { \"code\":");
        stringBuilder.append(MEDIA_ERR_NONE_ACTIVE);
        stringBuilder.append("});");
        sendJavascript(stringBuilder.toString());
    }

    public void stopPlaying() {
        STATE state = this.state;
        if (state != STATE.MEDIA_RUNNING) {
            if (state != STATE.MEDIA_PAUSED) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Media.onStatus('");
                stringBuilder.append(this.id);
                stringBuilder.append("', ");
                stringBuilder.append(MEDIA_ERROR);
                stringBuilder.append(", { \"code\":");
                stringBuilder.append(MEDIA_ERR_NONE_ACTIVE);
                stringBuilder.append("});");
                sendJavascript(stringBuilder.toString());
                return;
            }
        }
        this.player.pause();
        this.player.seekTo(0);
        setState(STATE.MEDIA_STOPPED);
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
        setState(STATE.MEDIA_STOPPED);
    }

    public long getCurrentPosition() {
        STATE state = this.state;
        if (state != STATE.MEDIA_RUNNING) {
            if (state != STATE.MEDIA_PAUSED) {
                return -1;
            }
        }
        int currentPosition = this.player.getCurrentPosition();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Media.onStatus('");
        stringBuilder.append(this.id);
        stringBuilder.append("', ");
        stringBuilder.append(MEDIA_POSITION);
        stringBuilder.append(", ");
        stringBuilder.append(((float) currentPosition) / 1000.0f);
        stringBuilder.append(");");
        sendJavascript(stringBuilder.toString());
        return (long) currentPosition;
    }

    public boolean isStreaming(String str) {
        if (!str.contains("http://")) {
            if (str.contains("https://") == null) {
                return null;
            }
        }
        return true;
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
        if (this.prepareOnly == null) {
            this.player.start();
            setState(STATE.MEDIA_RUNNING);
            this.seekOnPrepared = null;
        } else {
            setState(STATE.MEDIA_STARTING);
        }
        this.duration = getDurationInSeconds();
        this.prepareOnly = true;
        mediaPlayer = new StringBuilder();
        mediaPlayer.append("Media.onStatus('");
        mediaPlayer.append(this.id);
        mediaPlayer.append("', ");
        mediaPlayer.append(MEDIA_DURATION);
        mediaPlayer.append(",");
        mediaPlayer.append(this.duration);
        mediaPlayer.append(");");
        sendJavascript(mediaPlayer.toString());
    }

    private float getDurationInSeconds() {
        return ((float) this.player.getDuration()) / 1000.0f;
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.player.stop();
        this.player.release();
        mediaPlayer = new StringBuilder();
        mediaPlayer.append("Media.onStatus('");
        mediaPlayer.append(this.id);
        mediaPlayer.append("', { \"code\":");
        mediaPlayer.append(i);
        mediaPlayer.append("});");
        sendJavascript(mediaPlayer.toString());
        return null;
    }

    private void setMode(MODE mode) {
        this.mode = mode;
    }

    public int getState() {
        return this.state.ordinal();
    }

    private void setState(STATE state) {
        if (this.state != state) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media.onStatus('");
            stringBuilder.append(this.id);
            stringBuilder.append("', ");
            stringBuilder.append(MEDIA_STATE);
            stringBuilder.append(", ");
            stringBuilder.append(state.ordinal());
            stringBuilder.append(");");
            sendJavascript(stringBuilder.toString());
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
        int i = AnonymousClass1.$SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$MODE[this.mode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                setMode(MODE.PLAY);
            } else if (i == 3) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Media.onStatus('");
                stringBuilder.append(this.id);
                stringBuilder.append("', ");
                stringBuilder.append(MEDIA_ERROR);
                stringBuilder.append(", { \"code\":");
                stringBuilder.append(MEDIA_ERR_ABORTED);
                stringBuilder.append("});");
                sendJavascript(stringBuilder.toString());
                return false;
            }
        }
        return true;
    }

    private boolean readyPlayer(java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.playMode();
        r1 = 0;
        if (r0 == 0) goto L_0x00c4;
    L_0x0007:
        r0 = com.taobao.gcanvas.audio.GAudioPlayer.AnonymousClass1.$SwitchMap$com$taobao$gcanvas$audio$GAudioPlayer$STATE;
        r2 = r7.state;
        r2 = r2.ordinal();
        r0 = r0[r2];
        r2 = 1;
        r3 = "});";
        r4 = ", { \"code\":";
        r5 = "', ";
        r6 = "Media.onStatus('";
        switch(r0) {
            case 1: goto L_0x008e;
            case 2: goto L_0x008b;
            case 3: goto L_0x008a;
            case 4: goto L_0x008a;
            case 5: goto L_0x008a;
            case 6: goto L_0x0046;
            default: goto L_0x001d;
        };
    L_0x001d:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r8.append(r6);
        r0 = r7.id;
        r8.append(r0);
        r8.append(r5);
        r0 = MEDIA_ERROR;
        r8.append(r0);
        r8.append(r4);
        r0 = MEDIA_ERR_ABORTED;
        r8.append(r0);
        r8.append(r3);
        r8 = r8.toString();
        r7.sendJavascript(r8);
        goto L_0x00c4;
    L_0x0046:
        r0 = r7.audioFile;
        r0 = r0.compareTo(r8);
        if (r0 != 0) goto L_0x0059;
    L_0x004e:
        r8 = r7.player;
        r8.seekTo(r1);
        r8 = r7.player;
        r8.pause();
        return r2;
    L_0x0059:
        r0 = r7.player;
        r0.reset();
        r7.loadAudioFile(r8);	 Catch:{ Exception -> 0x0062 }
        goto L_0x0089;
    L_0x0062:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r8.append(r6);
        r0 = r7.id;
        r8.append(r0);
        r8.append(r5);
        r0 = MEDIA_ERROR;
        r8.append(r0);
        r8.append(r4);
        r0 = MEDIA_ERR_ABORTED;
        r8.append(r0);
        r8.append(r3);
        r8 = r8.toString();
        r7.sendJavascript(r8);
    L_0x0089:
        return r1;
    L_0x008a:
        return r2;
    L_0x008b:
        r7.prepareOnly = r1;
        return r1;
    L_0x008e:
        r0 = r7.player;
        if (r0 != 0) goto L_0x0099;
    L_0x0092:
        r0 = new android.media.MediaPlayer;
        r0.<init>();
        r7.player = r0;
    L_0x0099:
        r7.loadAudioFile(r8);	 Catch:{ Exception -> 0x009d }
        goto L_0x00c4;
    L_0x009d:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r8.append(r6);
        r0 = r7.id;
        r8.append(r0);
        r8.append(r5);
        r0 = MEDIA_ERROR;
        r8.append(r0);
        r8.append(r4);
        r0 = MEDIA_ERR_ABORTED;
        r8.append(r0);
        r8.append(r3);
        r8 = r8.toString();
        r7.sendJavascript(r8);
    L_0x00c4:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.gcanvas.audio.GAudioPlayer.readyPlayer(java.lang.String):boolean");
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
            str = this.handler.getActivity().getAssets().openFd(str.substring(15));
            this.player.setDataSource(str.getFileDescriptor(), str.getStartOffset(), str.getLength());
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
