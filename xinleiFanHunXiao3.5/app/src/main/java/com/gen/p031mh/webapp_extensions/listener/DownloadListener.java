package com.gen.p031mh.webapp_extensions.listener;

import com.gen.p031mh.webapps.listener.IErrorInfo;
import com.gen.p031mh.webapps.listener.OnAppInfoResponse;

/* renamed from: com.gen.mh.webapp_extensions.listener.DownloadListener */
/* loaded from: classes7.dex */
public interface DownloadListener {
    void onDownloadFail(IErrorInfo iErrorInfo);

    void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse);
}
