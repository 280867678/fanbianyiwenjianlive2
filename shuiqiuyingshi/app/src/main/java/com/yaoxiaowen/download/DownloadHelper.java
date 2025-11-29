package com.yaoxiaowen.download;

import android.content.Context;
import android.content.Intent;
import com.yaoxiaowen.download.bean.DownloadInfo;
import com.yaoxiaowen.download.bean.RequestInfo;
import com.yaoxiaowen.download.config.InnerConstant;
import com.yaoxiaowen.download.service.DownloadService;
import com.yaoxiaowen.download.utils.LogUtils;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class DownloadHelper {
    private static volatile DownloadHelper SINGLETANCE = null;
    public static final String TAG = "DownloadHelper";
    private static ArrayList<RequestInfo> requests = new ArrayList<>();

    private DownloadHelper() {
    }

    public static DownloadHelper getInstance() {
        if (SINGLETANCE == null) {
            synchronized (DownloadHelper.class) {
                if (SINGLETANCE == null) {
                    SINGLETANCE = new DownloadHelper();
                }
            }
        }
        return SINGLETANCE;
    }

    public synchronized void submit(Context context) {
        if (requests.isEmpty()) {
            LogUtils.w("没有下载任务可供执行");
            return;
        }
        Intent intent = new Intent(context, DownloadService.class);
        intent.putExtra(InnerConstant.Inner.SERVICE_INTENT_EXTRA, requests);
        context.startService(intent);
        requests.clear();
    }

    public DownloadHelper addTask(String str, File file, String str2) {
        RequestInfo createRequest = createRequest(str, file, str2, 10);
        LogUtils.i(TAG, "addTask() requestInfo=" + createRequest);
        requests.add(createRequest);
        return this;
    }

    public DownloadHelper pauseTask(String str, File file, String str2) {
        RequestInfo createRequest = createRequest(str, file, str2, 11);
        LogUtils.i(TAG, "pauseTask() -> requestInfo=" + createRequest);
        requests.add(createRequest);
        return this;
    }

    private DownloadHelper setDebug(boolean z) {
        LogUtils.setDebug(z);
        return this;
    }

    private RequestInfo createRequest(String str, File file, String str2, int i) {
        RequestInfo requestInfo = new RequestInfo();
        requestInfo.setDictate(i);
        requestInfo.setDownloadInfo(new DownloadInfo(str, file, str2));
        return requestInfo;
    }
}
