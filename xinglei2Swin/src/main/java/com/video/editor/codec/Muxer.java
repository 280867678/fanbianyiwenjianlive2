package com.video.editor.codec;

import android.os.Handler;
import com.common.use.util.EncryptUtils;
import com.common.use.util.FileNameUtil;
import com.video.editor.MovieCallback;
import com.video.editor.ffmpeg.VideoEditor;
import com.video.editor.ffmpeg.VideoEditor.OnEditListener;
import java.io.File;

public class Muxer {
    private String moviePath;
    private MovieCallback sMovieCallback;
    private Handler uiHandler;

    class MuxerToMp4Runnable implements Runnable {
        MuxerToMp4Runnable() {
        }

        public void run() {
            Muxer.this.muxerToMp4ForThread();
        }
    }

    public Muxer(String str, Handler handler) {
        this.uiHandler = handler;
        this.moviePath = str;
    }

    public void muxerToMp4() {
        new Thread(new MuxerToMp4Runnable()).start();
    }

    private void muxerToMp4ForThread() {
        String rootUrl = FileNameUtil.getRootUrl(this.moviePath);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(rootUrl);
        stringBuilder.append(File.separator);
        stringBuilder.append(EncryptUtils.encryptMD5ToString(this.moviePath));
        stringBuilder.append(".mp4");
        rootUrl = stringBuilder.toString();
        VideoEditor.codecMp4(this.moviePath, rootUrl, new OnEditListener() {
            public void onSuccess() {
                Muxer.this.uiHandler.post(new Runnable() {
                    public void run() {
                        if (Muxer.this.sMovieCallback != null) {
                            Muxer.this.sMovieCallback.onSuccess(rootUrl);
                        }
                    }
                });
            }

            public void onFailure() {
                Muxer.this.uiHandler.post(new Runnable() {
                    public void run() {
                        if (Muxer.this.sMovieCallback != null) {
                            Muxer.this.sMovieCallback.onError(0, "run cmd error !");
                        }
                    }
                });
            }

            public void onProgress(final int i) {
                Muxer.this.uiHandler.post(new Runnable() {
                    public void run() {
                        if (Muxer.this.sMovieCallback != null) {
                            Muxer.this.sMovieCallback.onProgress(i);
                        }
                    }
                });
            }
        });
    }

    public void setsMovieCallback(MovieCallback movieCallback) {
        this.sMovieCallback = movieCallback;
    }
}
