package com.youdao.sdk.app.other;

import com.youdao.sdk.common.DownloadResponse;
import com.youdao.sdk.common.DownloadTask;
import com.youdao.sdk.common.HttpResponses;
import com.youdao.sdk.common.YouDaoLog;

/* renamed from: com.youdao.sdk.app.other.l */
/* loaded from: classes14.dex */
public final class C8927l implements DownloadTask.DownloadTaskListener {
    @Override // com.youdao.sdk.common.DownloadTask.DownloadTaskListener
    public void onComplete(String str, DownloadResponse downloadResponse) {
        if (downloadResponse == null || downloadResponse.getStatusCode() != 200) {
            YouDaoLog.m289d("Failed to hit tracking endpoint: " + str);
        } else if (HttpResponses.asResponseString(downloadResponse) != null) {
            YouDaoLog.m289d("Successfully hit tracking endpoint: " + str);
        } else {
            YouDaoLog.m289d("Failed to hit tracking endpoint: " + str);
        }
    }
}
