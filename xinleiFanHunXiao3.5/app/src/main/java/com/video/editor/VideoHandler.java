package com.video.editor;

import android.os.Handler;
import android.os.Looper;
import com.common.use.util.FileUtils;
import com.video.editor.codec.Muxer;
import com.video.editor.m3u8.HlsCtl;
import com.video.editor.mp4.Mp4Clip;
import java.io.File;

/* loaded from: classes9.dex */
public class VideoHandler {
    public static boolean isCancel = false;
    private Handler uiHandler = new Handler(Looper.getMainLooper());

    public void m3u8ToMp4(String str, String str2, MovieCallback movieCallback) {
        if (FileUtils.isFile(str)) {
            HlsCtl hlsCtl = new HlsCtl(str, str2, this.uiHandler);
            hlsCtl.setsMovieCallback(movieCallback);
            hlsCtl.concatMovieToMp4();
        } else if (movieCallback != null) {
            movieCallback.onError(1, "error: movie not exist !");
        }
    }

    public void m3u8ToMp4(String str, String str2, boolean z, MovieCallback movieCallback) {
        if (FileUtils.isFile(str)) {
            HlsCtl hlsCtl = new HlsCtl(str, str2, this.uiHandler);
            hlsCtl.setsMovieCallback(movieCallback);
            hlsCtl.setDelTemp(z);
            hlsCtl.concatMovieToMp4();
        } else if (movieCallback != null) {
            movieCallback.onError(1, "error: movie not exist !");
        }
    }

    public void m3u8ToMp4(String str, String str2, String str3, boolean z, MovieCallback movieCallback) {
        if (!FileUtils.isFile(str)) {
            if (movieCallback != null) {
                movieCallback.onError(1, "error: movie not exist !");
            }
        } else if (FileUtils.isFileExists(str3)) {
            File file = new File(str3, str2);
            if (FileUtils.isFileExists(file)) {
                FileUtils.delete(file);
            }
            isCancel = false;
            HlsCtl hlsCtl = new HlsCtl(str, str2, file, this.uiHandler);
            hlsCtl.setsMovieCallback(movieCallback);
            hlsCtl.setDelTemp(z);
            hlsCtl.concatMovieToMp4();
        } else if (movieCallback != null) {
            movieCallback.onError(8, "error: output path not exist !");
        }
    }

    public void clipShotMp4(String str, final String str2, final long j, final long j2, final MovieCallback movieCallback) {
        if (!FileUtils.isFile(str)) {
            if (movieCallback != null) {
                movieCallback.onError(1, "error: movie not exist !");
            }
        } else if (j < 0 || j2 < 0) {
            if (movieCallback != null) {
                movieCallback.onError(3, "error: startTime < 0 || endTime < 0");
            }
        } else if (j > j2) {
            if (movieCallback != null) {
                movieCallback.onError(3, "error: startTime > endTime");
            }
        } else if (str.toLowerCase().endsWith(".mp4")) {
            clipToMp4(str, str2, j, j2, movieCallback);
        } else {
            muxerToMp4(str, new MovieCallback() { // from class: com.video.editor.VideoHandler.1
                @Override // com.video.editor.MovieCallback
                public void onProgress(int i) {
                }

                @Override // com.video.editor.MovieCallback
                public void onError(int i, String str3) {
                    if (movieCallback != null) {
                        VideoHandler.this.uiHandler.post(new Runnable() { // from class: com.video.editor.VideoHandler.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                movieCallback.onError(0, "error : exec cmd wrong ! ");
                            }
                        });
                    }
                }

                @Override // com.video.editor.MovieCallback
                public void onSuccess(String str3) {
                    VideoHandler.this.clipMp4(str3, str2, j, j2, movieCallback);
                }
            });
        }
    }

    public void clipToMp4(String str, String str2, long j, long j2, MovieCallback movieCallback) {
        Mp4Clip mp4Clip = new Mp4Clip(str, str2, this.uiHandler);
        mp4Clip.setsMovieCallback(movieCallback);
        mp4Clip.setDelOriMovie(false);
        mp4Clip.clip(j, j2);
    }

    public void clipMp4(String str, String str2, long j, long j2, MovieCallback movieCallback) {
        Mp4Clip mp4Clip = new Mp4Clip(str, str2, this.uiHandler);
        mp4Clip.setsMovieCallback(movieCallback);
        mp4Clip.setDelOriMovie(true);
        mp4Clip.clip(j, j2);
    }

    public void muxerToMp4(String str, MovieCallback movieCallback) {
        if (FileUtils.isFile(str)) {
            Muxer muxer = new Muxer(str, this.uiHandler);
            muxer.setsMovieCallback(movieCallback);
            muxer.muxerToMp4();
        } else if (movieCallback != null) {
            movieCallback.onError(1, "error: movie not exist !");
        }
    }

    public static void exit() {
        new Thread() { // from class: com.video.editor.VideoHandler.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                VideoHandler.isCancel = true;
                FFmpegCmd.exit();
            }
        }.start();
    }
}
