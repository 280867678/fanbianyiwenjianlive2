package com.tencent.rtmp.sharp.jni;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes3.dex */
public class TraeMediaPlayer implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    public static final int TRAE_MEDIAPLAER_DATASOURCE_FILEPATH = 2;
    public static final int TRAE_MEDIAPLAER_DATASOURCE_RSID = 0;
    public static final int TRAE_MEDIAPLAER_DATASOURCE_URI = 1;
    public static final int TRAE_MEDIAPLAER_STOP = 100;
    private Context _context;
    private a mCallback;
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

    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    public TraeMediaPlayer(Context context, a aVar) {
        this._context = context;
        this.mCallback = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x037f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean playRing(int i, int i2, Uri uri, String str, boolean z, int i3, boolean z2, boolean z3, int i4) {
        String str2;
        Exception e;
        Exception e2;
        String str3;
        IllegalStateException e3;
        String str4;
        IOException e4;
        String str5;
        IllegalArgumentException e5;
        int i5;
        Uri uri2 = uri;
        if (QLog.isColorLevel()) {
            StringBuilder sb = new StringBuilder();
            sb.append("TraeMediaPlay | playRing datasource:");
            sb.append(i);
            sb.append(" rsid:");
            sb.append(i2);
            sb.append(" uri:");
            sb.append(uri2);
            sb.append(" filepath:");
            sb.append(str);
            sb.append(" loop:");
            sb.append(z ? "Y" : "N");
            sb.append(" :loopCount");
            sb.append(i3);
            sb.append(" ringMode:");
            sb.append(z2 ? "Y" : "N");
            sb.append(" hasCall:");
            sb.append(z3);
            sb.append(" cst:");
            sb.append(i4);
            QLog.e("TRAE", 2, sb.toString());
        }
        if (z || i3 > 0) {
            try {
                try {
                    try {
                        if (this.mMediaPlay != null) {
                            try {
                                if (this.mMediaPlay.isPlaying()) {
                                    return false;
                                }
                                try {
                                    this.mMediaPlay.release();
                                } catch (Exception unused) {
                                } catch (Throwable th) {
                                    this.mMediaPlay = null;
                                    throw th;
                                }
                                this.mMediaPlay = null;
                            } catch (IOException e6) {
                                e4 = e6;
                                str4 = ConstantUtils.PLACEHOLDER_STR_ONE;
                                if (QLog.isColorLevel()) {
                                    QLog.d("TRAE", 2, "TraeMediaPlay | IOException: " + e4.getLocalizedMessage() + str4 + e4.getMessage());
                                }
                                try {
                                    this.mMediaPlay.release();
                                } catch (Exception unused2) {
                                }
                                this.mMediaPlay = null;
                                return false;
                            } catch (IllegalArgumentException e7) {
                                e5 = e7;
                                str5 = ConstantUtils.PLACEHOLDER_STR_ONE;
                                if (QLog.isColorLevel()) {
                                    QLog.d("TRAE", 2, "TraeMediaPlay | IllegalArgumentException: " + e5.getLocalizedMessage() + str5 + e5.getMessage());
                                }
                                this.mMediaPlay.release();
                                this.mMediaPlay = null;
                                return false;
                            } catch (IllegalStateException e8) {
                                e3 = e8;
                                str3 = ConstantUtils.PLACEHOLDER_STR_ONE;
                                if (QLog.isColorLevel()) {
                                    QLog.d("TRAE", 2, "TraeMediaPlay | IllegalStateException: " + e3.getLocalizedMessage() + str3 + e3.getMessage());
                                }
                                this.mMediaPlay.release();
                                this.mMediaPlay = null;
                                return false;
                            }
                        }
                        if (this._watchTimer != null) {
                            this._watchTimer.cancel();
                            this._watchTimer = null;
                            this._watchTimertask = null;
                        }
                        AudioManager audioManager = (AudioManager) this._context.getSystemService("audio");
                        this.mMediaPlay = new MediaPlayer();
                        if (this.mMediaPlay == null) {
                            this.mMediaPlay.release();
                            this.mMediaPlay = null;
                            return false;
                        }
                        this.mMediaPlay.setOnCompletionListener(this);
                        this.mMediaPlay.setOnErrorListener(this);
                        if (i == 0) {
                            if (QLog.isColorLevel()) {
                                QLog.e("TRAE", 2, "TraeMediaPlay | rsid:" + i2);
                            }
                            AssetFileDescriptor openRawResourceFd = this._context.getResources().openRawResourceFd(i2);
                            if (openRawResourceFd == null) {
                                if (QLog.isColorLevel()) {
                                    QLog.e("TRAE", 2, "TraeMediaPlay | afd == null rsid:" + i2);
                                }
                                this.mMediaPlay.release();
                                this.mMediaPlay = null;
                                return false;
                            }
                            this.mMediaPlay.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                            openRawResourceFd.close();
                        } else if (i == 1) {
                            if (QLog.isColorLevel()) {
                                QLog.e("TRAE", 2, "TraeMediaPlay | uri:" + uri2);
                            }
                            this.mMediaPlay.setDataSource(this._context, uri2);
                        } else if (i != 2) {
                            if (QLog.isColorLevel()) {
                                QLog.e("TRAE", 2, "TraeMediaPlay | err datasource:" + i);
                            }
                            this.mMediaPlay.release();
                            this.mMediaPlay = null;
                        } else {
                            if (QLog.isColorLevel()) {
                                QLog.e("TRAE", 2, "TraeMediaPlay | FilePath:" + str);
                            }
                            this.mMediaPlay.setDataSource(str);
                        }
                        if (this.mMediaPlay == null) {
                            return false;
                        }
                        this._ringMode = z2;
                        if (this._ringMode) {
                            this._streamType = 2;
                            i5 = 1;
                        } else {
                            this._streamType = 0;
                            i5 = Build.VERSION.SDK_INT >= 11 ? 3 : 0;
                        }
                        this._hasCall = z3;
                        if (this._hasCall) {
                            this._streamType = i4;
                        }
                        this.mMediaPlay.setAudioStreamType(this._streamType);
                        this.mMediaPlay.prepare();
                        this.mMediaPlay.setLooping(z);
                        this.mMediaPlay.start();
                        this._loop = z;
                        if (this._loop) {
                            this._loopCount = 1;
                            this._durationMS = -1;
                        } else {
                            this._loopCount = i3;
                            this._durationMS = this._loopCount * this.mMediaPlay.getDuration();
                        }
                        this._loopCount--;
                        if (!this._hasCall) {
                            audioManager.setMode(i5);
                        }
                        if (this._durationMS > 0) {
                            this._watchTimer = new Timer();
                            this._watchTimertask = new TimerTask() { // from class: com.tencent.rtmp.sharp.jni.TraeMediaPlayer.1
                                @Override // java.util.TimerTask, java.lang.Runnable
                                public void run() {
                                    if (TraeMediaPlayer.this.mMediaPlay != null) {
                                        if (QLog.isColorLevel()) {
                                            QLog.e("TRAE", 2, "TraeMediaPlay | play timeout");
                                        }
                                        if (TraeMediaPlayer.this.mCallback != null) {
                                            TraeMediaPlayer.this.mCallback.a();
                                        }
                                    }
                                }
                            };
                            this._watchTimer.schedule(this._watchTimertask, this._durationMS + 1000);
                        }
                        if (QLog.isColorLevel()) {
                            QLog.e("TRAE", 2, "TraeMediaPlay | DurationMS:" + this.mMediaPlay.getDuration() + " loop:" + z);
                        }
                        return true;
                    } catch (Exception e9) {
                        e2 = e9;
                        e = e2;
                        str2 = uri2;
                        if (QLog.isColorLevel()) {
                            QLog.d("TRAE", 2, "TraeMediaPlay | Except: " + e.getLocalizedMessage() + str2 + e.getMessage());
                        }
                        this.mMediaPlay.release();
                        this.mMediaPlay = null;
                        return false;
                    }
                } catch (SecurityException e10) {
                    try {
                        if (QLog.isColorLevel()) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("TraeMediaPlay | SecurityException: ");
                            sb2.append(e10.getLocalizedMessage());
                            sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                            sb2.append(e10.getMessage());
                            QLog.d("TRAE", 2, sb2.toString());
                        }
                    } catch (Exception e11) {
                        e2 = e11;
                        uri2 = ConstantUtils.PLACEHOLDER_STR_ONE;
                        e = e2;
                        str2 = uri2;
                        if (QLog.isColorLevel()) {
                        }
                        this.mMediaPlay.release();
                        this.mMediaPlay = null;
                        return false;
                    }
                    this.mMediaPlay.release();
                    this.mMediaPlay = null;
                    return false;
                } catch (Exception e12) {
                    e = e12;
                    str2 = ConstantUtils.PLACEHOLDER_STR_ONE;
                    if (QLog.isColorLevel()) {
                    }
                    this.mMediaPlay.release();
                    this.mMediaPlay = null;
                    return false;
                }
            } catch (IOException e13) {
                e4 = e13;
                str4 = ConstantUtils.PLACEHOLDER_STR_ONE;
            } catch (IllegalArgumentException e14) {
                e5 = e14;
                str5 = ConstantUtils.PLACEHOLDER_STR_ONE;
            } catch (IllegalStateException e15) {
                e3 = e15;
                str3 = ConstantUtils.PLACEHOLDER_STR_ONE;
            }
        } else {
            if (QLog.isColorLevel()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("TraeMediaPlay | playRing err datasource:");
                sb3.append(i);
                sb3.append(" loop:");
                sb3.append(z ? "Y" : "N");
                sb3.append(" :loopCount");
                sb3.append(i3);
                QLog.e("TRAE", 2, sb3.toString());
            }
            return false;
        }
    }

    public void stopRing() {
        if (QLog.isColorLevel()) {
            QLog.d("TRAE", 2, "TraeMediaPlay stopRing ");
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
                        this.mCallback.a();
                    }
                } else {
                    this.mMediaPlay.start();
                    this._loopCount--;
                }
            } catch (Exception unused) {
            }
            AudioDeviceInterface.LogTraceExit();
        } else if (QLog.isColorLevel()) {
            QLog.d("TRAE", 2, "loop play,continue...");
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
        a aVar = this.mCallback;
        if (aVar != null) {
            aVar.a();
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
                int i = (int) (((streamVolume2 * 1.0d) / streamMaxVolume2) * streamMaxVolume);
                if (QLog.isColorLevel()) {
                    QLog.e("TRAE", 2, "TraeMediaPlay volumeDo currV:" + streamVolume + " maxV:" + streamMaxVolume + " currRV:" + streamVolume2 + " maxRV:" + streamMaxVolume2 + " setV:" + i);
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
                    QLog.e("TRAE", 2, "TraeMediaPlay volumeUndo _prevVolume:" + this._prevVolume);
                }
                ((AudioManager) this._context.getSystemService("audio")).setStreamVolume(this._streamType, this._prevVolume, 0);
            } catch (Exception unused) {
            }
        }
    }
}
