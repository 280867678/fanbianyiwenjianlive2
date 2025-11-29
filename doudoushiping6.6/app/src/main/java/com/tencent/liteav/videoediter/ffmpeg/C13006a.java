package com.tencent.liteav.videoediter.ffmpeg;

import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.videoediter.ffmpeg.jni.FFMediaInfo;
import com.tencent.liteav.videoediter.ffmpeg.jni.TXFFMediaInfoJNI;
import java.io.File;

/* renamed from: com.tencent.liteav.videoediter.ffmpeg.a */
/* loaded from: classes5.dex */
public class C13006a {

    /* renamed from: a */
    private String f45512a;

    /* renamed from: b */
    private FFMediaInfo f45513b;

    /* renamed from: a */
    public int m27500a(String str) {
        if (str == null) {
            TXCLog.m29916e("TXFFMediaRetriever", "setDataSource: path can't be null!");
            return -1;
        } else if (!new File(str).exists()) {
            TXCLog.m29916e("TXFFMediaRetriever", "setDataSource: file isn't exists!");
            return -1;
        } else if (str.equals(this.f45512a)) {
            return 0;
        } else {
            this.f45512a = str;
            this.f45513b = TXFFMediaInfoJNI.getMediaInfo(this.f45512a);
            if (this.f45513b != null) {
                TXCLog.m29915i("TXFFMediaRetriever", "setDataSource: media info = " + this.f45513b.toString());
                return 0;
            }
            TXCLog.m29916e("TXFFMediaRetriever", "setDataSource: get media info fail!");
            return -1;
        }
    }

    /* renamed from: a */
    public int m27501a() {
        FFMediaInfo fFMediaInfo;
        if (this.f45512a != null && (fFMediaInfo = this.f45513b) != null) {
            return fFMediaInfo.rotation;
        }
        TXCLog.m29916e("TXFFMediaRetriever", "getRotation: you must set path first!");
        return 0;
    }

    /* renamed from: b */
    public int m27499b() {
        FFMediaInfo fFMediaInfo;
        if (this.f45512a != null && (fFMediaInfo = this.f45513b) != null) {
            return fFMediaInfo.width;
        }
        TXCLog.m29916e("TXFFMediaRetriever", "getVideoWidth: you must set path first!");
        return 0;
    }

    /* renamed from: c */
    public int m27498c() {
        FFMediaInfo fFMediaInfo;
        if (this.f45512a != null && (fFMediaInfo = this.f45513b) != null) {
            return fFMediaInfo.height;
        }
        TXCLog.m29916e("TXFFMediaRetriever", "getVideoHeight: you must set path first!");
        return 0;
    }

    /* renamed from: d */
    public float m27497d() {
        FFMediaInfo fFMediaInfo;
        if (this.f45512a != null && (fFMediaInfo = this.f45513b) != null) {
            return fFMediaInfo.fps;
        }
        TXCLog.m29916e("TXFFMediaRetriever", "getVideoFPS: you must set path first!");
        return 0.0f;
    }

    /* renamed from: e */
    public long m27496e() {
        FFMediaInfo fFMediaInfo;
        if (this.f45512a != null && (fFMediaInfo = this.f45513b) != null) {
            return fFMediaInfo.videoBitrate;
        }
        TXCLog.m29916e("TXFFMediaRetriever", "getVideoBitrate: you must set path first!");
        return 0L;
    }

    /* renamed from: f */
    public long m27495f() {
        FFMediaInfo fFMediaInfo;
        if (this.f45512a != null && (fFMediaInfo = this.f45513b) != null) {
            return fFMediaInfo.videoDuration;
        }
        TXCLog.m29916e("TXFFMediaRetriever", "getVideoDuration: you must set path first!");
        return 0L;
    }

    /* renamed from: g */
    public int m27494g() {
        FFMediaInfo fFMediaInfo;
        if (this.f45512a != null && (fFMediaInfo = this.f45513b) != null) {
            return fFMediaInfo.sampleRate;
        }
        TXCLog.m29916e("TXFFMediaRetriever", "getSampleRate: you must set path first!");
        return 0;
    }

    /* renamed from: h */
    public long m27493h() {
        FFMediaInfo fFMediaInfo;
        if (this.f45512a != null && (fFMediaInfo = this.f45513b) != null) {
            return fFMediaInfo.audioDuration;
        }
        TXCLog.m29916e("TXFFMediaRetriever", "getAudioDuration: you must set path first!");
        return 0L;
    }
}
