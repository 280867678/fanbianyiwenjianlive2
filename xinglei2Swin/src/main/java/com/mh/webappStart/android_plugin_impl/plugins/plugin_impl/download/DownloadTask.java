package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import android.text.TextUtils;
import android.util.Log;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.DownloadFileParamsBean;
import com.mh.webappStart.util.TempUtil;
import com.mh.webappStart.util.download.OkHttpDownloadUtil;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DownloadTask implements Runnable {
    private static final String TAG = "DownloadTask";
    private DownloadFileParamsBean downloadFileParamsBean;
    private Map downloadResultMap = new HashMap();
    private Executor executor;
    private final Map<String, String> headerMap;
    private boolean onHeadersReceived = false;
    private Map onHeadersReceivedMap = new HashMap();
    private boolean onProgressUpdate = false;
    private Map onProgressUpdateMap = new HashMap();
    private PluginCallback pluginCallback;
    private IWebFragmentController webViewFragment;

    public DownloadTask(DownloadFileParamsBean downloadFileParamsBean, IWebFragmentController iWebFragmentController, PluginCallback pluginCallback, Executor executor) {
        this.downloadFileParamsBean = downloadFileParamsBean;
        this.webViewFragment = iWebFragmentController;
        this.pluginCallback = pluginCallback;
        this.executor = executor;
        this.headerMap = new HashMap();
    }

    public void run() {
        if (DownloadTaskObserver.getInstance().findSameUrlTask(this.downloadFileParamsBean.getUrl()) != null) {
            callBackDownloadFailure("已有相同的URL下载任务");
            return;
        }
        DownloadTaskObserver.getInstance().joinTask(this);
        String tempFilePathFromSimpleFileName = TempUtil.getTempFilePathFromSimpleFileName(new File(this.downloadFileParamsBean.getUrl()).getName());
        if (!TextUtils.isEmpty(this.downloadFileParamsBean.getFilePath())) {
            tempFilePathFromSimpleFileName = this.webViewFragment.realPath(this.downloadFileParamsBean.getFilePath());
        }
        File file = new File(tempFilePathFromSimpleFileName);
        OkHttpDownloadUtil.getInstance().downloadFile(this.downloadFileParamsBean.getDownloadID(), this.downloadFileParamsBean.getUrl(), this.downloadFileParamsBean.getHeader(), file.getParent(), file.getName(), new DownloadTask$1(this));
    }

    private void callBackDownloadFailure(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("callBackDownloadFailure: ");
        stringBuilder.append(str);
        Log.e(TAG, stringBuilder.toString());
        DownloadTaskObserver.getInstance().removeTask(this);
        this.downloadResultMap.clear();
        this.downloadResultMap.put("success", Boolean.valueOf(false));
        this.downloadResultMap.put("errMsg", str);
        this.downloadResultMap.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
        this.downloadResultMap.put("downloadID", this.downloadFileParamsBean.getDownloadID());
        this.pluginCallback.response(this.downloadResultMap);
    }

    public void abort() {
        String str = "downloadFile:fail abort";
        DownloadTaskObserver.getInstance().removeTask(this);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("abort: ");
        stringBuilder.append(this.downloadFileParamsBean.toString());
        Logger.i(TAG, stringBuilder.toString());
        try {
            OkHttpDownloadUtil.getInstance().abort(this.downloadFileParamsBean.getDownloadID());
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            callBackDownloadFailure(str);
        }
        callBackDownloadFailure(str);
    }

    public void onHeadersReceived() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onHeadersReceived: ");
        stringBuilder.append(this.downloadFileParamsBean.toString());
        Logger.i(TAG, stringBuilder.toString());
        this.onHeadersReceived = true;
    }

    public void offHeadersReceived() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("offHeadersReceived: ");
        stringBuilder.append(this.downloadFileParamsBean.toString());
        Logger.i(TAG, stringBuilder.toString());
        this.onHeadersReceived = false;
    }

    public void onProgressUpdate() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onProgressUpdate: ");
        stringBuilder.append(this.downloadFileParamsBean.toString());
        Logger.i(TAG, stringBuilder.toString());
        this.onProgressUpdate = true;
    }

    public void offProgressUpdate() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onProgressUpdate: ");
        stringBuilder.append(this.downloadFileParamsBean.toString());
        Logger.i(TAG, stringBuilder.toString());
        this.onProgressUpdate = false;
    }

    public DownloadFileParamsBean getDownloadFileParamsBean() {
        return this.downloadFileParamsBean;
    }
}
