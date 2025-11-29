package com.tencent.rtmp.sharp.jni;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes5.dex */
public class TraeMediaPlayer implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    public static final int TRAE_MEDIAPLAER_DATASOURCE_FILEPATH = 2;
    public static final int TRAE_MEDIAPLAER_DATASOURCE_RSID = 0;
    public static final int TRAE_MEDIAPLAER_DATASOURCE_URI = 1;
    public static final int TRAE_MEDIAPLAER_STOP = 100;
    private Context _context;
    private AbstractC13105a mCallback;
    private MediaPlayer mMediaPlay = null;
    private int _streamType = 0;
    private boolean _hasCall = false;
    private boolean _loop = false;
    private int _durationMS = -1;
    int _loopCount = 0;
    boolean _ringMode = false;
    private Timer _watchTimer = null;
    private TimerTask _watchTimertask = null;
    private int _prevVolume = -1;

    /* renamed from: com.tencent.rtmp.sharp.jni.TraeMediaPlayer$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13105a {
        /* renamed from: a */
        void mo27271a();
    }

    public TraeMediaPlayer(Context context, AbstractC13105a aVar) {
        this._context = context;
        this.mCallback = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0366  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean playRing(int r26, int r27, android.net.Uri r28, java.lang.String r29, boolean r30, int r31, boolean r32, boolean r33, int r34) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.rtmp.sharp.jni.TraeMediaPlayer.playRing(int, int, android.net.Uri, java.lang.String, boolean, int, boolean, boolean, int):boolean");
    }

    public void stopRing() {
        if (QLog.isColorLevel()) {
            QLog.m27363d("TRAE", 2, "TraeMediaPlay stopRing ");
        }
        MediaPlayer mediaPlayer = this.mMediaPlay;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.mMediaPlay.stop();
            }
            this.mMediaPlay.reset();
            try {
                if (this._watchTimer != null) {
                    this._watchTimer.cancel();
                    this._watchTimer = null;
                    this._watchTimertask = null;
                }
                this.mMediaPlay.release();
            } catch (Exception unused) {
            }
            this.mMediaPlay = null;
            this._durationMS = -1;
        }
    }

    public int getStreamType() {
        return this._streamType;
    }

    public int getDuration() {
        return this._durationMS;
    }

    public boolean hasCall() {
        return this._hasCall;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        AudioDeviceInterface.LogTraceEntry(" cb:" + this.mCallback + " loopCount:" + this._loopCount + " _loop:" + this._loop);
        if (!this._loop) {
            try {
                if (this._loopCount <= 0) {
                    volumeUndo();
                    if (this.mMediaPlay.isPlaying()) {
                        this.mMediaPlay.stop();
                    }
                    this.mMediaPlay.reset();
                    this.mMediaPlay.release();
                    this.mMediaPlay = null;
                    if (this.mCallback != null) {
                        this.mCallback.mo27271a();
                    }
                } else {
                    this.mMediaPlay.start();
                    this._loopCount--;
                }
            } catch (Exception unused) {
            }
            AudioDeviceInterface.LogTraceExit();
        } else if (QLog.isColorLevel()) {
            QLog.m27363d("TRAE", 2, "loop play,continue...");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        AudioDeviceInterface.LogTraceEntry(" cb:" + this.mCallback + " arg1:" + i + " arg2:" + i2);
        try {
            this.mMediaPlay.release();
        } catch (Exception unused) {
        }
        this.mMediaPlay = null;
        AbstractC13105a aVar = this.mCallback;
        if (aVar != null) {
            aVar.mo27271a();
        }
        AudioDeviceInterface.LogTraceExit();
        return false;
    }

    private void volumeDo() {
        if (!(this.mMediaPlay == null || !this._ringMode || this._streamType == 2)) {
            try {
                AudioManager audioManager = (AudioManager) this._context.getSystemService("audio");
                int streamVolume = audioManager.getStreamVolume(this._streamType);
                int streamMaxVolume = audioManager.getStreamMaxVolume(this._streamType);
                int streamVolume2 = audioManager.getStreamVolume(2);
                int streamMaxVolume2 = audioManager.getStreamMaxVolume(2);
                double d = streamVolume2;
                Double.isNaN(d);
                double d2 = streamMaxVolume2;
                Double.isNaN(d2);
                double d3 = (d * 1.0d) / d2;
                double d4 = streamMaxVolume;
                Double.isNaN(d4);
                int i = (int) (d3 * d4);
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "TraeMediaPlay volumeDo currV:" + streamVolume + " maxV:" + streamMaxVolume + " currRV:" + streamVolume2 + " maxRV:" + streamMaxVolume2 + " setV:" + i);
                }
                int i2 = i + 1;
                if (i2 >= streamMaxVolume) {
                    i2 = streamMaxVolume;
                }
                audioManager.setStreamVolume(this._streamType, i2, 0);
                this._prevVolume = streamVolume;
            } catch (Exception unused) {
            }
        }
    }

    private void volumeUndo() {
        if (!(this.mMediaPlay == null || !this._ringMode || this._streamType == 2 || this._prevVolume == -1)) {
            try {
                if (QLog.isColorLevel()) {
                    QLog.m27361e("TRAE", 2, "TraeMediaPlay volumeUndo _prevVolume:" + this._prevVolume);
                }
                ((AudioManager) this._context.getSystemService("audio")).setStreamVolume(this._streamType, this._prevVolume, 0);
            } catch (Exception unused) {
            }
        }
    }
}
