package com.youdao.sdk.app.other;

import com.youdao.sdk.common.DownloadResponse;
import com.youdao.sdk.common.DownloadTask;
import com.youdao.sdk.common.HttpResponses;
import com.youdao.sdk.common.YouDaoLog;

/* renamed from: com.youdao.sdk.app.other.n */
/* loaded from: classes10.dex */
public final class C8946n implements DownloadTask.DownloadTaskListener {
    @Override // com.youdao.sdk.common.DownloadTask.DownloadTaskListener
    public void onComplete(String str, DownloadResponse downloadResponse) {
        if (downloadResponse == null || downloadResponse.getStatusCode() != 200) {
            YouDaoLog.m162d("Failed to hit tracking endpoint: " + str);
        } else if (HttpResponses.asResponseString(downloadResponse) != null) {
            YouDaoLog.m162d("Successfully hit tracking endpoint: " + str);
        } else {
            YouDaoLog.m162d("Failed to hit tracking endpoint: " + str);
        }
    }
}
