package com.video.editor;

/* loaded from: classes13.dex */
public interface MovieCallback {
    public static final int ERROR_CODE_CANCEL = 9;
    public static final int ERROR_CODE_CLIP_TIME = 3;
    public static final int ERROR_CODE_FAIL = 0;
    public static final int ERROR_CODE_MOVIE_CONCAT_FILE = 2;
    public static final int ERROR_CODE_MOVIE_INCOMPLETE_FILE = 4;
    public static final int ERROR_CODE_MOVIE_INCOMPLETE_FILE_KEY = 6;
    public static final int ERROR_CODE_MOVIE_INCOMPLETE_FILE_M3U8 = 5;
    public static final int ERROR_CODE_MOVIE_INCOMPLETE_FILE_TS = 7;
    public static final int ERROR_CODE_MOVIE_NOT_EXIST = 1;
    public static final int ERROR_CODE_MOVIE_OUTPUT_PATH_NOT_EXIST = 8;
    public static final int SUCCESS = 100;

    void onError(int i, String str);

    void onProgress(int i);

    void onSuccess(String str);
}
