package com.pili.pldroid.player;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.pili.pldroid.player.common.Logger;
import com.qiniu.qplayer.mediaEngine.MediaPlayer;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class PLMediaPlayer {

    /* renamed from: a */
    private MediaPlayer f17279a;

    /* renamed from: b */
    private boolean f17280b;

    /* renamed from: c */
    private Map<String, String> f17281c;

    /* renamed from: d */
    private AVOptions f17282d;

    public PLMediaPlayer(Context context) {
        this(context, null);
    }

    public PLMediaPlayer(Context context, AVOptions aVOptions) {
        this.f17280b = true;
        this.f17281c = null;
        this.f17282d = null;
        this.f17279a = new MediaPlayer(context.getApplicationContext(), aVOptions);
    }

    public void release() {
        if (!this.f17280b) {
            stop();
        }
        MediaPlayer mediaPlayer = this.f17279a;
        if (mediaPlayer != null) {
            mediaPlayer.m6704a();
            this.f17279a = null;
        }
    }

    public PlayerState getPlayerState() {
        return this.f17279a.m6656g();
    }

    public HashMap<String, String> getMetadata() {
        return this.f17279a.m6641v();
    }

    public void setAVOptions(AVOptions aVOptions) {
        if (aVOptions != null) {
            this.f17279a.m6692a(aVOptions);
        }
    }

    public long getRtmpAudioTimestamp() {
        return this.f17279a.m6643t();
    }

    public long getRtmpVideoTimestamp() {
        return this.f17279a.m6642u();
    }

    public void setDisplay(SurfaceHolder surfaceHolder) {
        this.f17279a.m6693a(surfaceHolder);
    }

    public void setSurface(Surface surface) {
        MediaPlayer mediaPlayer = this.f17279a;
        if (mediaPlayer != null) {
            mediaPlayer.m6694a(surface);
        }
    }

    public void setWakeMode(Context context, int i) {
        this.f17279a.m6695a(context, i);
    }

    public void setVideoArea(int i, int i2, int i3, int i4) {
        this.f17279a.m6700a(i, i2, i3, i4);
    }

    public void setScreenOnWhilePlaying(boolean z) {
        Logger.m6762b("PLMediaPlayer", "not implemented !");
    }

    public void setDataSource(String str) throws IOException {
        setDataSource(str, null);
    }

    public void setDataSource(String str, Map<String, String> map) throws IOException {
        this.f17279a.m6677a(str, map);
    }

    public String getDataSource() {
        return this.f17279a.m6645r();
    }

    public void prepareAsync() throws IllegalStateException {
        this.f17279a.m6673b();
        this.f17280b = false;
    }

    public boolean setPlaySpeed(int i) {
        return this.f17279a.m6672b(i);
    }

    public boolean setPlaySpeed(float f) {
        if (f < 0.1d || f > 32.0f) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString((int) (f * 100.0f)));
        while (sb.length() < 4) {
            sb.insert(0, '0');
        }
        return this.f17279a.m6672b(Integer.valueOf(sb.toString().concat("0064"), 16).intValue());
    }

    public void setVolume(float f, float f2) {
        this.f17279a.m6703a(f);
    }

    public void addCache(String str) {
        this.f17279a.m6678a(str);
    }

    public void delCache(String str) {
        this.f17279a.m6670b(str);
    }

    public void addIOCache(String str) {
        this.f17279a.m6664c(str);
    }

    public void delIOCache(String str) {
        this.f17279a.m6670b(str);
    }

    public void setIOCacheSize(long j) {
        this.f17279a.m6679a(Long.valueOf(j));
    }

    public void start() throws IllegalStateException {
        this.f17279a.m6667c();
    }

    public void pause() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f17279a;
        if (mediaPlayer != null) {
            mediaPlayer.m6662d();
        }
    }

    public void stop() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f17279a;
        if (mediaPlayer != null) {
            mediaPlayer.m6658e();
        }
        this.f17280b = true;
    }

    public void setOnPreparedListener(PLOnPreparedListener pLOnPreparedListener) {
        this.f17279a.m6685a(pLOnPreparedListener);
    }

    public void setOnInfoListener(PLOnInfoListener pLOnInfoListener) {
        this.f17279a.m6686a(pLOnInfoListener);
    }

    public void setOnCompletionListener(PLOnCompletionListener pLOnCompletionListener) {
        this.f17279a.m6689a(pLOnCompletionListener);
    }

    public void setOnErrorListener(PLOnErrorListener pLOnErrorListener) {
        this.f17279a.m6688a(pLOnErrorListener);
    }

    public void setOnBufferingUpdateListener(PLOnBufferingUpdateListener pLOnBufferingUpdateListener) {
        this.f17279a.m6690a(pLOnBufferingUpdateListener);
    }

    public void setOnVideoSizeChangedListener(PLOnVideoSizeChangedListener pLOnVideoSizeChangedListener) {
        this.f17279a.m6682a(pLOnVideoSizeChangedListener);
    }

    public void setOnSeekCompleteListener(PLOnSeekCompleteListener pLOnSeekCompleteListener) {
        this.f17279a.m6684a(pLOnSeekCompleteListener);
    }

    public void setOnVideoFrameListener(PLOnVideoFrameListener pLOnVideoFrameListener) {
        this.f17279a.m6683a(pLOnVideoFrameListener);
    }

    public void setOnAudioFrameListener(PLOnAudioFrameListener pLOnAudioFrameListener) {
        this.f17279a.m6691a(pLOnAudioFrameListener);
    }

    public void setOnImageCapturedListener(PLOnImageCapturedListener pLOnImageCapturedListener) {
        this.f17279a.m6687a(pLOnImageCapturedListener);
    }

    public void seekTo(long j) throws IllegalStateException {
        this.f17279a.m6702a((int) j);
    }

    public int getVideoWidth() {
        return this.f17279a.m6653j();
    }

    public int getVideoHeight() {
        return this.f17279a.m6652k();
    }

    public long getVideoBitrate() {
        return this.f17279a.m6649n();
    }

    public int getVideoFps() {
        return this.f17279a.m6647p();
    }

    public int getAudioSampleRate() {
        return this.f17279a.m6651l();
    }

    public int getAudioChannels() {
        return this.f17279a.m6650m();
    }

    public int getAudioBitrate() {
        return this.f17279a.m6648o();
    }

    public int getAudioFps() {
        return this.f17279a.m6646q();
    }

    public boolean isPlaying() {
        return this.f17279a.m6657f();
    }

    public long getCurrentPosition() {
        MediaPlayer mediaPlayer = this.f17279a;
        if (mediaPlayer != null) {
            return mediaPlayer.m6655h();
        }
        return -1L;
    }

    public long getDuration() {
        MediaPlayer mediaPlayer = this.f17279a;
        if (mediaPlayer != null) {
            return mediaPlayer.m6654i();
        }
        return -1L;
    }

    public void setLooping(boolean z) {
        this.f17279a.m6676a(z);
    }

    public boolean isLooping() {
        return this.f17279a.m6644s();
    }

    public void captureImage(long j) {
        this.f17279a.m6697a(j);
    }

    public void setVideoEnabled(boolean z) {
        this.f17279a.m6669b(z);
    }

    public void setBufferingEnabled(boolean z) {
        this.f17279a.m6663c(z);
    }

    public BigInteger getHttpBufferSize() {
        return this.f17279a.m6640w();
    }

    public static void setDeviceID(Context context, String str) {
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("qos", 0).edit();
        edit.putString("deviceId", str);
        edit.apply();
    }

    public String getResponseInfo() {
        return this.f17279a.m6639x();
    }
}
