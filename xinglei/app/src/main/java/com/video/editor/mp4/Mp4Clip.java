package com.video.editor.mp4;

import android.os.Handler;
import android.util.Log;
import com.common.use.util.FileNameUtil;
import com.common.use.util.FileUtils;
import com.video.editor.MovieCallback;
import com.video.editor.ffmpeg.VideoEditor;
import java.io.File;

/* loaded from: classes13.dex */
public class Mp4Clip {
    private String clipMovieName;
    private long endTime;
    private boolean isDelOriMovie = false;
    private String moviePath;
    private MovieCallback sMovieCallback;
    private long startTime;
    private Handler uiHandler;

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
        final String str = FileNameUtil.getRootUrl(this.moviePath) + File.separator + this.clipMovieName;
        if (FileUtils.isFileExists(str)) {
            FileUtils.delete(str);
        }
        VideoEditor.cropVideo2(this.moviePath, str, this.startTime, this.endTime, new VideoEditor.OnEditListener() { // from class: com.video.editor.mp4.Mp4Clip.1
            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onSuccess() {
                if (Mp4Clip.this.sMovieCallback != null) {
                    Mp4Clip.this.uiHandler.post(new Runnable() { // from class: com.video.editor.mp4.Mp4Clip.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Mp4Clip.this.sMovieCallback != null) {
                                Mp4Clip.this.sMovieCallback.onSuccess(str);
                            }
                            if (Mp4Clip.this.isDelOriMovie) {
                                FileUtils.deleteFile(Mp4Clip.this.moviePath);
                            }
                        }
                    });
                }
            }

            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onFailure() {
                if (Mp4Clip.this.sMovieCallback != null) {
                    Mp4Clip.this.uiHandler.post(new Runnable() { // from class: com.video.editor.mp4.Mp4Clip.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Mp4Clip.this.sMovieCallback != null) {
                                Mp4Clip.this.sMovieCallback.onError(2, "clip movie error !");
                            }
                        }
                    });
                }
            }

            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onProgress(int i) {
                Log.i("HHHH", "progress:" + i);
            }
        });
    }

    public void setsMovieCallback(MovieCallback movieCallback) {
        this.sMovieCallback = movieCallback;
    }

    public void setDelOriMovie(boolean z) {
        this.isDelOriMovie = z;
    }

    /* loaded from: classes13.dex */
    class ClipMovieRunnable implements Runnable {
        ClipMovieRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Mp4Clip.this.clipForFFMPEG();
        }
    }
}
