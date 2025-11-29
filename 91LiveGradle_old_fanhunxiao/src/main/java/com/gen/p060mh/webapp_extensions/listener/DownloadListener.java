package com.gen.p060mh.webapp_extensions.listener;

import com.gen.p060mh.webapps.listener.IErrorInfo;
import com.gen.p060mh.webapps.listener.OnAppInfoResponse;

/* renamed from: com.gen.mh.webapp_extensions.listener.DownloadListener */
public interface DownloadListener {
    void onDownloadFail(IErrorInfo iErrorInfo);

    void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse);
}
