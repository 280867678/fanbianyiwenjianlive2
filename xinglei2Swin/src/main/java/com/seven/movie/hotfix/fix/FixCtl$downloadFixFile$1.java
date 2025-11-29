package com.seven.movie.hotfix.fix;

import android.util.Log;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener3;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.hotfix.fix.FixCtl.WhenMappings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000K\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0014J(\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u001c\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\t\u001a\u00060\u000fj\u0002`\u0010H\u0014J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014J0\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0019\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u001d"}, d2 = {"com/seven/movie/hotfix/fix/FixCtl$downloadFixFile$1", "Lcom/liulishuo/okdownload/core/listener/DownloadListener3;", "canceled", "", "p0", "Lcom/liulishuo/okdownload/DownloadTask;", "completed", "downloadTask", "connected", "p1", "", "p2", "", "p3", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "progress", "retry", "Lcom/liulishuo/okdownload/core/cause/ResumeFailedCause;", "started", "taskEnd", "task", "cause", "Lcom/liulishuo/okdownload/core/cause/EndCause;", "realCause", "model", "Lcom/liulishuo/okdownload/core/listener/assist/Listener1Assist$Listener1Model;", "warn", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class FixCtl$downloadFixFile$1 extends DownloadListener3 {
    final /* synthetic */ BizCallback $callback;
    final /* synthetic */ String $fixMd5;
    final /* synthetic */ FixCtl this$0;

    protected void canceled(@NotNull DownloadTask downloadTask) {
        Intrinsics.checkNotNullParameter(downloadTask, "p0");
    }

    protected void completed(@NotNull DownloadTask downloadTask) {
        Intrinsics.checkNotNullParameter(downloadTask, "downloadTask");
    }

    public void connected(@NotNull DownloadTask downloadTask, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(downloadTask, "p0");
    }

    protected void error(@NotNull DownloadTask downloadTask, @NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(downloadTask, "p0");
        Intrinsics.checkNotNullParameter(exception, "p1");
    }

    public void progress(@NotNull DownloadTask downloadTask, long j, long j2) {
        Intrinsics.checkNotNullParameter(downloadTask, "p0");
    }

    public void retry(@NotNull DownloadTask downloadTask, @NotNull ResumeFailedCause resumeFailedCause) {
        Intrinsics.checkNotNullParameter(downloadTask, "p0");
        Intrinsics.checkNotNullParameter(resumeFailedCause, "p1");
    }

    protected void started(@NotNull DownloadTask downloadTask) {
        Intrinsics.checkNotNullParameter(downloadTask, "p0");
    }

    protected void warn(@NotNull DownloadTask downloadTask) {
        Intrinsics.checkNotNullParameter(downloadTask, "p0");
    }

    FixCtl$downloadFixFile$1(FixCtl fixCtl, String str, BizCallback bizCallback) {
        this.this$0 = fixCtl;
        this.$fixMd5 = str;
        this.$callback = bizCallback;
    }

    public void taskEnd(@NotNull DownloadTask downloadTask, @NotNull EndCause endCause, @Nullable Exception exception, @NotNull Listener1Model listener1Model) {
        Intrinsics.checkNotNullParameter(downloadTask, "task");
        Intrinsics.checkNotNullParameter(endCause, "cause");
        Intrinsics.checkNotNullParameter(listener1Model, "model");
        super.taskEnd(downloadTask, endCause, exception, listener1Model);
        exception = new StringBuilder();
        exception.append("taskEnd:");
        exception.append(endCause.name());
        listener1Model = "FixCtl";
        Log.i(listener1Model, exception.toString());
        endCause = WhenMappings.$EnumSwitchMapping$0[endCause.ordinal()];
        if (endCause == 1 || endCause == 2) {
            endCause = downloadTask.getFile();
            endCause = endCause != null ? endCause.getAbsolutePath() : null;
            exception = FileUtils.getFileMD5ToString(endCause);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cacheFixFileMd5:");
            stringBuilder.append(exception);
            stringBuilder.append(",fixMd5:");
            stringBuilder.append(this.$fixMd5);
            stringBuilder.append(",fixFilePath:");
            stringBuilder.append(endCause);
            Log.i(listener1Model, stringBuilder.toString());
            if (StringUtils.equalsIgnoreCase(exception, this.$fixMd5) != null) {
                endCause = this.this$0;
                downloadTask = downloadTask.getFile();
                if (downloadTask != null) {
                    downloadTask = downloadTask.getAbsolutePath();
                    if (downloadTask != null) {
                        endCause.moveNewFixToUse(downloadTask);
                        downloadTask = this.$callback;
                        if (downloadTask != null) {
                            downloadTask.onSuccess();
                            return;
                        }
                        return;
                    }
                }
                downloadTask = "";
                endCause.moveNewFixToUse(downloadTask);
                downloadTask = this.$callback;
                if (downloadTask != null) {
                    downloadTask.onSuccess();
                    return;
                }
                return;
            }
            FileUtils.delete(downloadTask.getFile());
            downloadTask = this.$callback;
            if (downloadTask != null) {
                downloadTask.onError();
                return;
            }
            return;
        }
        FileUtils.delete(downloadTask.getFile());
        downloadTask = this.$callback;
        if (downloadTask != null) {
            downloadTask.onError();
        }
    }
}
