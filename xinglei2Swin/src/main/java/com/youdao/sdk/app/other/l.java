package com.youdao.sdk.app.other;

import com.youdao.sdk.common.DownloadResponse;
import com.youdao.sdk.common.DownloadTask.DownloadTaskListener;
import com.youdao.sdk.common.HttpResponses;
import com.youdao.sdk.common.YouDaoLog;

public final class l implements DownloadTaskListener {
    public void onComplete(String str, DownloadResponse downloadResponse) {
        String str2 = "Failed to hit tracking endpoint: ";
        if (downloadResponse != null) {
            if (downloadResponse.getStatusCode() == 200) {
                if (HttpResponses.asResponseString(downloadResponse) != null) {
                    downloadResponse = new StringBuilder();
                    downloadResponse.append("Successfully hit tracking endpoint: ");
                    downloadResponse.append(str);
                    YouDaoLog.d(downloadResponse.toString());
                } else {
                    downloadResponse = new StringBuilder();
                    downloadResponse.append(str2);
                    downloadResponse.append(str);
                    YouDaoLog.d(downloadResponse.toString());
                }
                return;
            }
        }
        downloadResponse = new StringBuilder();
        downloadResponse.append(str2);
        downloadResponse.append(str);
        YouDaoLog.d(downloadResponse.toString());
    }
}
