package com.video.editor.mp4;

import android.os.Handler;
import android.util.Log;
import com.common.use.util.FileNameUtil;
import com.common.use.util.FileUtils;
import com.video.editor.MovieCallback;
import com.video.editor.ffmpeg.VideoEditor;
import com.video.editor.ffmpeg.VideoEditor.OnEditListener;
import java.io.File;

public class Mp4Clip {
    private String clipMovieName;
    private long endTime;
    private boolean isDelOriMovie = false;
    private String moviePath;
    private MovieCallback sMovieCallback;
    private long startTime;
    private Handler uiHandler;

    class ClipMovieRunnable implements Runnable {
        ClipMovieRunnable() {
        }

        public void run() {
            Mp4Clip.this.clipForFFMPEG();
        }
    }

    public Mp4Clip(String str, String str2, Handler handler) {
        this.moviePath = str;
        this.clipMovieName = str2;
        this.uiHandler = handler;
    }

    public void clip(long j, long j2) {
        this.startTime = j;
        this.endTime = j2;
        new Thread(new ClipMovieRunnable()).start();
    }

    public void clipForFFMPEG() {
        String rootUrl = FileNameUtil.getRootUrl(this.moviePath);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(rootUrl);
        stringBuilder.append(File.separator);
        stringBuilder.append(this.clipMovieName);
        final String stringBuilder2 = stringBuilder.toString();
        if (FileUtils.isFileExists(stringBuilder2)) {
            FileUtils.delete(stringBuilder2);
        }
        VideoEditor.cropVideo2(this.moviePath, stringBuilder2, this.startTime, this.endTime, new OnEditListener() {
            public void onSuccess() {
                if (Mp4Clip.this.sMovieCallback != null) {
                    Mp4Clip.this.uiHandler.post(new Runnable() {
                        public void run() {
                            if (Mp4Clip.this.sMovieCallback != null) {
                                Mp4Clip.this.sMovieCallback.onSuccess(stringBuilder2);
                            }
                            if (Mp4Clip.this.isDelOriMovie) {
                                FileUtils.deleteFile(Mp4Clip.this.moviePath);
                            }
                        }
                    });
                }
            }

            public void onFailure() {
                if (Mp4Clip.this.sMovieCallback != null) {
                    Mp4Clip.this.uiHandler.post(new Runnable() {
                        public void run() {
                            if (Mp4Clip.this.sMovieCallback != null) {
                                Mp4Clip.this.sMovieCallback.onError(2, "clip movie error !");
                            }
                        }
                    });
                }
            }

            public void onProgress(int i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("progress:");
                stringBuilder.append(i);
                Log.i("HHHH", stringBuilder.toString());
            }
        });
    }

    public void setsMovieCallback(MovieCallback movieCallback) {
        this.sMovieCallback = movieCallback;
    }

    public void setDelOriMovie(boolean z) {
        this.isDelOriMovie = z;
    }
}
