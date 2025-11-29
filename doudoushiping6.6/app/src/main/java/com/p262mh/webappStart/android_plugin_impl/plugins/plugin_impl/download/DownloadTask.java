package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.beans.DownloadFileParamsBean;
import com.p262mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p262mh.webappStart.util.C8261m;
import com.p262mh.webappStart.util.p266b.C8223a;
import com.tencent.smtt.sdk.TbsReaderView;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import okhttp3.C19977ad;
import okhttp3.C20154u;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTask */
/* loaded from: classes4.dex */
public class DownloadTask implements Runnable {
    private static final String TAG = "DownloadTask";
    private DownloadFileParamsBean downloadFileParamsBean;
    private Plugin.AbstractC5680a executor;
    private Plugin.AbstractC5681b pluginCallback;
    private IWebFragmentController webViewFragment;
    private boolean onHeadersReceived = false;
    private boolean onProgressUpdate = false;
    private Map onProgressUpdateMap = new HashMap();
    private Map downloadResultMap = new HashMap();
    private Map onHeadersReceivedMap = new HashMap();
    private final Map<String, String> headerMap = new HashMap();

    public DownloadTask(DownloadFileParamsBean downloadFileParamsBean, IWebFragmentController iWebFragmentController, Plugin.AbstractC5681b bVar, Plugin.AbstractC5680a aVar) {
        this.downloadFileParamsBean = downloadFileParamsBean;
        this.webViewFragment = iWebFragmentController;
        this.pluginCallback = bVar;
        this.executor = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (DownloadTaskObserver.getInstance().findSameUrlTask(this.downloadFileParamsBean.getUrl()) != null) {
            callBackDownloadFailure("已有相同的URL下载任务");
            return;
        }
        DownloadTaskObserver.getInstance().joinTask(this);
        String a = C8261m.m43321a(new File(this.downloadFileParamsBean.getUrl()).getName());
        if (!TextUtils.isEmpty(this.downloadFileParamsBean.getFilePath())) {
            a = this.webViewFragment.realPath(this.downloadFileParamsBean.getFilePath());
        }
        File file = new File(a);
        C8223a.m43402a().m43399a(this.downloadFileParamsBean.getDownloadID(), this.downloadFileParamsBean.getUrl(), this.downloadFileParamsBean.getHeader(), file.getParent(), file.getName(), new C8223a.AbstractC8227b() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTask.1
            @Override // com.p262mh.webappStart.util.p266b.C8223a.AbstractC8227b
            public void onResponse(C19977ad adVar) {
                if (DownloadTask.this.onHeadersReceived) {
                    DownloadTask.this.onHeadersReceivedMap.clear();
                    C20154u g = adVar.m8532g();
                    int a2 = g.m7750a();
                    DownloadTask.this.headerMap.clear();
                    for (int i = 0; i < a2; i++) {
                        String a3 = g.m7749a(i);
                        String a4 = g.m7748a(a3);
                        Log.e(DownloadTask.TAG, "onResponse: headerName = " + a3 + ",headerValue = " + a4);
                        DownloadTask.this.headerMap.put(a3, a4);
                    }
                    DownloadTask.this.onHeadersReceivedMap.put("header", DownloadTask.this.headerMap);
                    DownloadTask.this.onHeadersReceivedMap.put("downloadID", DownloadTask.this.downloadFileParamsBean.getDownloadID());
                    Plugin.AbstractC5680a aVar = DownloadTask.this.executor;
                    aVar.executeEvent(DownloadTask.this.downloadFileParamsBean.getDownloadID() + JsCallBackKeys.ON_HEADERS_RECEIVED, DownloadTask.this.onHeadersReceivedMap, null);
                }
            }

            @Override // com.p262mh.webappStart.util.p266b.C8223a.AbstractC8227b
            public void onProgress(long j, long j2) {
                StringBuilder sb = new StringBuilder();
                sb.append("onProgress: ,progress = ");
                float f = (((float) j) * 100.0f) / ((float) j2);
                sb.append(f);
                sb.append(",alreadyDownloadedSize = ");
                sb.append(j);
                sb.append(",fileTotalSize = ");
                sb.append(j2);
                sb.append(",downloadUrl = ");
                sb.append(DownloadTask.this.downloadFileParamsBean.getUrl());
                sb.append(",downloadId = ");
                sb.append(DownloadTask.this.downloadFileParamsBean.getDownloadID());
                Logger.m51440i(DownloadTask.TAG, sb.toString());
                if (DownloadTask.this.onProgressUpdate) {
                    DownloadTask.this.onProgressUpdateMap.clear();
                    DownloadTask.this.onProgressUpdateMap.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(Math.round(f)));
                    DownloadTask.this.onProgressUpdateMap.put("totalBytesWritten", Long.valueOf(j));
                    DownloadTask.this.onProgressUpdateMap.put("totalBytesExpectedToWrite", Long.valueOf(j2));
                    DownloadTask.this.onProgressUpdateMap.put("downloadID", DownloadTask.this.downloadFileParamsBean.getDownloadID());
                    Plugin.AbstractC5680a aVar = DownloadTask.this.executor;
                    aVar.executeEvent(DownloadTask.this.downloadFileParamsBean.getDownloadID() + JsCallBackKeys.ON_PROGRESSUPDATE, DownloadTask.this.onProgressUpdateMap, null);
                }
            }

            @Override // com.p262mh.webappStart.util.p266b.C8223a.AbstractC8227b
            public void onSuccess(File file2) {
                DownloadTaskObserver.getInstance().removeTask(DownloadTask.this);
                Logger.m51440i(DownloadTask.TAG, "onSuccess: " + file2.getAbsolutePath());
                DownloadTask.this.downloadResultMap.clear();
                DownloadTask.this.downloadResultMap.put("tempFilePath", C8261m.m43322a(DownloadTask.this.webViewFragment, file2.getAbsolutePath()));
                DownloadTask.this.downloadResultMap.put(TbsReaderView.KEY_FILE_PATH, DownloadTask.this.downloadFileParamsBean.getFilePath());
                DownloadTask.this.downloadResultMap.put("statusCode", 200);
                DownloadTask.this.downloadResultMap.put(C16398a.f51290X, true);
                DownloadTask.this.downloadResultMap.put("complete", true);
                DownloadTask.this.downloadResultMap.put("downloadID", DownloadTask.this.downloadFileParamsBean.getDownloadID());
                DownloadTask.this.pluginCallback.response(DownloadTask.this.downloadResultMap);
            }

            @Override // com.p262mh.webappStart.util.p266b.C8223a.AbstractC8227b
            public void onFailure(Exception exc) {
                Logger.m51440i(DownloadTask.TAG, "onFailure: " + exc.getMessage());
                DownloadTask.this.callBackDownloadFailure(exc.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callBackDownloadFailure(String str) {
        Log.e(TAG, "callBackDownloadFailure: " + str);
        DownloadTaskObserver.getInstance().removeTask(this);
        this.downloadResultMap.clear();
        this.downloadResultMap.put(C16398a.f51290X, false);
        this.downloadResultMap.put("errMsg", str);
        this.downloadResultMap.put("complete", true);
        this.downloadResultMap.put("downloadID", this.downloadFileParamsBean.getDownloadID());
        this.pluginCallback.response(this.downloadResultMap);
    }

    public void abort() {
        DownloadTaskObserver.getInstance().removeTask(this);
        Logger.m51440i(TAG, "abort: " + this.downloadFileParamsBean.toString());
        try {
            try {
                C8223a.m43402a().m43400a(this.downloadFileParamsBean.getDownloadID());
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            callBackDownloadFailure("downloadFile:fail abort");
        }
    }

    public void onHeadersReceived() {
        Logger.m51440i(TAG, "onHeadersReceived: " + this.downloadFileParamsBean.toString());
        this.onHeadersReceived = true;
    }

    public void offHeadersReceived() {
        Logger.m51440i(TAG, "offHeadersReceived: " + this.downloadFileParamsBean.toString());
        this.onHeadersReceived = false;
    }

    public void onProgressUpdate() {
        Logger.m51440i(TAG, "onProgressUpdate: " + this.downloadFileParamsBean.toString());
        this.onProgressUpdate = true;
    }

    public void offProgressUpdate() {
        Logger.m51440i(TAG, "onProgressUpdate: " + this.downloadFileParamsBean.toString());
        this.onProgressUpdate = false;
    }

    public DownloadFileParamsBean getDownloadFileParamsBean() {
        return this.downloadFileParamsBean;
    }
}
