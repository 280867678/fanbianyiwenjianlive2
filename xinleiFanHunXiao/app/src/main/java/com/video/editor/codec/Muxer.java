package com.video.editor.codec;

import android.os.Handler;
import com.common.use.util.EncryptUtils;
import com.common.use.util.FileNameUtil;
import com.video.editor.MovieCallback;
import com.video.editor.ffmpeg.VideoEditor;
import java.io.File;

/* loaded from: classes13.dex */
public class Muxer {
    private String moviePath;
    private MovieCallback sMovieCallback;
    private Handler uiHandler;

    public Muxer(String str, Handler handler) {
        this.uiHandler = handler;
        this.moviePath = str;
    }

    public void muxerToMp4() {
        new Thread(new MuxerToMp4Runnable()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void muxerToMp4ForThread() {
        final String str = FileNameUtil.getRootUrl(this.moviePath) + File.separator + EncryptUtils.encryptMD5ToString(this.moviePath) + ".mp4";
        VideoEditor.codecMp4(this.moviePath, str, new VideoEditor.OnEditListener() { // from class: com.video.editor.codec.Muxer.1
            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onSuccess() {
                Muxer.this.uiHandler.post(new Runnable() { // from class: com.video.editor.codec.Muxer.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Muxer.this.sMovieCallback != null) {
                            Muxer.this.sMovieCallback.onSuccess(str);
                        }
                    }
                });
            }

            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onFailure() {
                Muxer.this.uiHandler.post(new Runnable() { // from class: com.video.editor.codec.Muxer.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Muxer.this.sMovieCallback != null) {
                            Muxer.this.sMovieCallback.onError(0, "run cmd error !");
                        }
                    }
                });
            }

            @Override // com.video.editor.ffmpeg.VideoEditor.OnEditListener
            public void onProgress(final int i) {
                Muxer.this.uiHandler.post(new Runnable() { // from class: com.video.editor.codec.Muxer.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Muxer.this.sMovieCallback != null) {
                            Muxer.this.sMovieCallback.onProgress(i);
                        }
                    }
                });
            }
        });
    }

    /* loaded from: classes13.dex */
    class MuxerToMp4Runnable implements Runnable {
        MuxerToMp4Runnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Muxer.this.muxerToMp4ForThread();
        }
    }

    public void setsMovieCallback(MovieCallback movieCallback) {
        this.sMovieCallback = movieCallback;
    }
}
