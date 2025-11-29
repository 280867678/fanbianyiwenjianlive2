package com.seven.movie.update.mvp.model.listener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.vector.update_app.HttpManager;
import java.io.File;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class UpdateHttpManger implements HttpManager {
    @Override // com.vector.update_app.HttpManager
    public void asyncGet(@NonNull String str, @NonNull Map<String, String> map, @NonNull HttpManager.Callback callback) {
    }

    @Override // com.vector.update_app.HttpManager
    public void asyncPost(@NonNull String str, @NonNull Map<String, String> map, @NonNull HttpManager.Callback callback) {
    }

    @Override // com.vector.update_app.HttpManager
    public void download(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull HttpManager.FileCallback fileCallback) {
        downloadApk(str, str2, str3, fileCallback);
    }

    public void downloadApk(@NonNull String str, @NonNull String str2, @NonNull String str3, final HttpManager.FileCallback fileCallback) {
        final long[] jArr = {0};
        final float[] fArr = {0.0f};
        createTask(str, str3, new File(str2)).enqueue(new DownloadListener() { // from class: com.seven.movie.update.mvp.model.listener.UpdateHttpManger.1
            @Override // com.liulishuo.okdownload.DownloadListener
            public void connectEnd(@NonNull DownloadTask downloadTask, int i, int i2, @NonNull Map<String, List<String>> map) {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void connectStart(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void connectTrialEnd(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void connectTrialStart(@NonNull DownloadTask downloadTask, @NonNull Map<String, List<String>> map) {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void fetchEnd(@NonNull DownloadTask downloadTask, int i, long j) {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void fetchStart(@NonNull DownloadTask downloadTask, int i, long j) {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskStart(@NonNull DownloadTask downloadTask) {
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void downloadFromBeginning(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull ResumeFailedCause resumeFailedCause) {
                fArr[0] = (float) breakpointInfo.getTotalOffset();
                jArr[0] = breakpointInfo.getTotalLength();
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void downloadFromBreakpoint(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
                fArr[0] = (float) breakpointInfo.getTotalOffset();
                jArr[0] = breakpointInfo.getTotalLength();
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
                float[] fArr2 = fArr;
                fArr2[0] = fArr2[0] + ((float) j);
                fileCallback.onProgress(fArr2[0] / 100.0f, jArr[0] / 100);
            }

            @Override // com.liulishuo.okdownload.DownloadListener
            public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc) {
                if (endCause == EndCause.COMPLETED || endCause == EndCause.LAST_COMPLETED) {
                    fileCallback.onResponse(downloadTask.getFile());
                } else {
                    fileCallback.onError("点击重试");
                }
            }
        });
    }

    private DownloadTask createTask(String str, String str2, File file) {
        return new DownloadTask.Builder(str, file).setFilename(str2).setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setConnectionCount(2).setPriority(100).setPassIfAlreadyCompleted(true).build();
    }
}
