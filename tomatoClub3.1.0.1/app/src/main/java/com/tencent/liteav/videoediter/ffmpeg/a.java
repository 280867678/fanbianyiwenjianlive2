package com.tencent.liteav.videoediter.ffmpeg;

import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.videoediter.ffmpeg.jni.FFMediaInfo;
import com.tencent.liteav.videoediter.ffmpeg.jni.TXFFMediaInfoJNI;
import java.io.File;

/* compiled from: TXFFMediaRetriever.java */
/* loaded from: classes2.dex */
public class a {
    private String a;
    private FFMediaInfo b;

    public int a(String str) {
        if (str == null) {
            TXCLog.e("TXFFMediaRetriever", "setDataSource: path can't be null!");
            return -1;
        } else if (!new File(str).exists()) {
            TXCLog.e("TXFFMediaRetriever", "setDataSource: file isn't exists!");
            return -1;
        } else if (str.equals(this.a)) {
            return 0;
        } else {
            this.a = str;
            this.b = TXFFMediaInfoJNI.getMediaInfo(this.a);
            if (this.b != null) {
                TXCLog.i("TXFFMediaRetriever", "setDataSource: media info = " + this.b.toString());
                return 0;
            }
            TXCLog.e("TXFFMediaRetriever", "setDataSource: get media info fail!");
            return -1;
        }
    }

    public int b() {
        FFMediaInfo fFMediaInfo;
        if (this.a != null && (fFMediaInfo = this.b) != null) {
            return fFMediaInfo.width;
        }
        TXCLog.e("TXFFMediaRetriever", "getVideoWidth: you must set path first!");
        return 0;
    }

    public int c() {
        FFMediaInfo fFMediaInfo;
        if (this.a != null && (fFMediaInfo = this.b) != null) {
            return fFMediaInfo.height;
        }
        TXCLog.e("TXFFMediaRetriever", "getVideoHeight: you must set path first!");
        return 0;
    }

    public float d() {
        FFMediaInfo fFMediaInfo;
        if (this.a != null && (fFMediaInfo = this.b) != null) {
            return fFMediaInfo.fps;
        }
        TXCLog.e("TXFFMediaRetriever", "getVideoFPS: you must set path first!");
        return 0.0f;
    }

    public long e() {
        FFMediaInfo fFMediaInfo;
        if (this.a != null && (fFMediaInfo = this.b) != null) {
            return fFMediaInfo.videoBitrate;
        }
        TXCLog.e("TXFFMediaRetriever", "getVideoBitrate: you must set path first!");
        return 0L;
    }

    public long f() {
        FFMediaInfo fFMediaInfo;
        if (this.a != null && (fFMediaInfo = this.b) != null) {
            return fFMediaInfo.videoDuration;
        }
        TXCLog.e("TXFFMediaRetriever", "getVideoDuration: you must set path first!");
        return 0L;
    }

    public int g() {
        FFMediaInfo fFMediaInfo;
        if (this.a != null && (fFMediaInfo = this.b) != null) {
            return fFMediaInfo.sampleRate;
        }
        TXCLog.e("TXFFMediaRetriever", "getSampleRate: you must set path first!");
        return 0;
    }

    public long h() {
        FFMediaInfo fFMediaInfo;
        if (this.a != null && (fFMediaInfo = this.b) != null) {
            return fFMediaInfo.audioDuration;
        }
        TXCLog.e("TXFFMediaRetriever", "getAudioDuration: you must set path first!");
        return 0L;
    }

    public int a() {
        FFMediaInfo fFMediaInfo;
        if (this.a != null && (fFMediaInfo = this.b) != null) {
            return fFMediaInfo.rotation;
        }
        TXCLog.e("TXFFMediaRetriever", "getRotation: you must set path first!");
        return 0;
    }
}
