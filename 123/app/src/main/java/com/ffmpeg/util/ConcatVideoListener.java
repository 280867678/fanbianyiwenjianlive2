package com.ffmpeg.util;

import com.ffmpeg.util.entity.VideoInfo;

/* loaded from: classes6.dex */
public interface ConcatVideoListener {
    public static final int CHECK_PARAM_SUCCESS = 1;
    public static final int ERROR_CHECK_PARAM = 10;
    public static final int ERROR_CREATE_WATER_MARK_PIC = 12;
    public static final int ERROR_LANDSCAPE_FILM_TITLE_NOT_EXIST = 24;
    public static final int ERROR_LANDSCAPE_TAIL_LEADER_NOT_EXIST = 25;
    public static final int ERROR_LOGO_NOT_EXIST = 31;
    public static final int ERROR_MAIN_VIDEO_NOT_EXIST = 21;
    public static final int ERROR_OUTPUT_PATH_NULL = 2;
    public static final int ERROR_PORTRAIT_FILM_TITLE_NOT_EXIST = 22;
    public static final int ERROR_PORTRAIT_TAIL_LEADER_NOT_EXIST = 23;
    public static final int ERROR_WATER_MARK_TEXT = 11;

    /* renamed from: com.ffmpeg.util.ConcatVideoListener$-CC  reason: invalid class name */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static void $default$onInfo(ConcatVideoListener concatVideoListener, VideoInfo videoInfo) {
        }

        public static void $default$onProgress(ConcatVideoListener concatVideoListener, int i) {
        }
    }

    void onError(int i);

    void onInfo(VideoInfo videoInfo);

    void onProgress(int i);

    void onSuccess(String str);
}
