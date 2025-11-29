package com.gen.p172mh.webapp_extensions.listener;

import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.listener.OnAppInfoResponse;

/* renamed from: com.gen.mh.webapp_extensions.listener.DownloadListener */
/* loaded from: classes3.dex */
public interface DownloadListener {
    void onDownloadFail(IErrorInfo iErrorInfo);

    void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse);
}
