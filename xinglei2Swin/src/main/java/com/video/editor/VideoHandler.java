package com.video.editor;

import android.os.Handler;
import android.os.Looper;
import com.common.use.util.FileUtils;
import com.video.editor.codec.Muxer;
import com.video.editor.m3u8.HlsCtl;
import com.video.editor.mp4.Mp4Clip;
import java.io.File;

public class VideoHandler {
    public static boolean isCancel;
    private Handler uiHandler = new Handler(Looper.getMainLooper());

    public void m3u8ToMp4(String str, String str2, MovieCallback movieCallback) {
        if (FileUtils.isFile(str)) {
            HlsCtl hlsCtl = new HlsCtl(str, str2, this.uiHandler);
            hlsCtl.setsMovieCallback(movieCallback);
            hlsCtl.concatMovieToMp4();
            return;
        }
        if (movieCallback != null) {
            movieCallback.onError(1, "error: movie not exist !");
        }
    }

    public void m3u8ToMp4(String str, String str2, boolean z, MovieCallback movieCallback) {
        if (FileUtils.isFile(str)) {
            HlsCtl hlsCtl = new HlsCtl(str, str2, this.uiHandler);
            hlsCtl.setsMovieCallback(movieCallback);
            hlsCtl.setDelTemp(z);
            hlsCtl.concatMovieToMp4();
            return;
        }
        if (movieCallback != null) {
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
            if (FileUtils.isFileExists(file) != null) {
                FileUtils.delete(file);
            }
            isCancel = null;
            str3 = new HlsCtl(str, str2, file, this.uiHandler);
            str3.setsMovieCallback(movieCallback);
            str3.setDelTemp(z);
            str3.concatMovieToMp4();
        } else {
            if (movieCallback != null) {
                movieCallback.onError(8, "error: output path not exist !");
            }
        }
    }

    public void clipShotMp4(String str, String str2, long j, long j2, MovieCallback movieCallback) {
        MovieCallback movieCallback2 = movieCallback;
        if (FileUtils.isFile(str)) {
            VideoHandler videoHandler;
            if (j >= 0) {
                if (j2 >= 0) {
                    if (j > j2) {
                        if (movieCallback2 != null) {
                            movieCallback2.onError(3, "error: startTime > endTime");
                        }
                        return;
                    }
                    if (str.toLowerCase().endsWith(".mp4")) {
                        clipToMp4(str, str2, j, j2, movieCallback);
                        videoHandler = this;
                    } else {
                        movieCallback2 = movieCallback;
                        final String str3 = str2;
                        final long j3 = j;
                        final long j4 = j2;
                        MovieCallback anonymousClass1 = new MovieCallback() {
                            public void onProgress(int i) {
                            }

                            public void onError(int i, String str) {
                                if (movieCallback2 != 0) {
                                    VideoHandler.this.uiHandler.post(new Runnable() {
                                        public void run() {
                                            movieCallback2.onError(0, "error : exec cmd wrong ! ");
                                        }
                                    });
                                }
                            }

                            public void onSuccess(String str) {
                                VideoHandler.this.clipMp4(str, str3, j3, j4, movieCallback2);
                            }
                        };
                        String str4 = str;
                        muxerToMp4(str, anonymousClass1);
                    }
                    return;
                }
            }
            videoHandler = this;
            if (movieCallback2 != null) {
                movieCallback2.onError(3, "error: startTime < 0 || endTime < 0");
            }
            return;
        }
        if (movieCallback2 != null) {
            movieCallback2.onError(1, "error: movie not exist !");
        }
    }

    public void clipToMp4(String str, String str2, long j, long j2, MovieCallback movieCallback) {
        Mp4Clip mp4Clip = new Mp4Clip(str, str2, this.uiHandler);
        mp4Clip.setsMovieCallback(movieCallback);
        mp4Clip.setDelOriMovie(null);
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
            return;
        }
        if (movieCallback != null) {
            movieCallback.onError(1, "error: movie not exist !");
        }
    }

    public static void exit() {
        new Thread() {
            public void run() {
                super.run();
                VideoHandler.isCancel = true;
                FFmpegCmd.exit();
            }
        }.start();
    }
}
