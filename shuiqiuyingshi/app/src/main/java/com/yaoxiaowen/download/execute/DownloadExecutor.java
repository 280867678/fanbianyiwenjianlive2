package com.yaoxiaowen.download.execute;

import android.content.Intent;
import com.yaoxiaowen.download.DownloadConstant;
import com.yaoxiaowen.download.utils.LogUtils;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public class DownloadExecutor extends ThreadPoolExecutor {
    public static final String TAG = "DownloadExecutor";

    public DownloadExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        super(i, i2, j, timeUnit, blockingQueue);
    }

    public void executeTask(DownloadTask downloadTask) {
        int status = downloadTask.getStatus();
        if (status == 45 || status == 47) {
            downloadTask.setFileStatus(42);
            Intent intent = new Intent();
            intent.setAction(downloadTask.getDownLoadInfo().getAction());
            intent.putExtra(DownloadConstant.EXTRA_INTENT_DOWNLOAD, downloadTask.getFileInfo());
            downloadTask.sendBroadcast(intent);
            execute(downloadTask);
            return;
        }
        LogUtils.w(TAG, "文件状态不正确, 不进行下载 FileInfo=" + downloadTask.getFileInfo());
    }
}
