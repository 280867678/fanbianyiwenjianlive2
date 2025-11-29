package com.ffmpeg.util;

import com.ffmpeg.util.entity.VideoInfo;
import com.ffmpeg.util.entity.VideoSet;

/* loaded from: classes6.dex */
public class FFMPEGLoader {
    static {
        System.loadLibrary("ffmpeg-util");
    }

    public static native void cancelConcatVideo();

    public static native void concatVideo(VideoSet videoSet, ConcatVideo concatVideo);

    public static native void convertRotate(VideoSet videoSet, ConcatVideo concatVideo);

    public static native void getVersion();

    public static native VideoInfo getVideoInfo(String str);
}
