package com.zzz.ipfssdk.callback;

import org.json.JSONException;

/* loaded from: classes14.dex */
public interface HttpRequestCallBack {
    void onHttpCancel(int i);

    void onHttpDownload(int i, String str, String str2) throws JSONException;

    void onHttpRequest(int i, String str, String str2, String str3) throws JSONException;
}
