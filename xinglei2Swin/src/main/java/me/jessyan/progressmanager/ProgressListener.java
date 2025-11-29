package me.jessyan.progressmanager;

import me.jessyan.progressmanager.body.ProgressInfo;

public interface ProgressListener {
    void onError(long j, Exception exception);

    void onProgress(ProgressInfo progressInfo);
}
