package com.youdao.sdk.app;

import com.youdao.sdk.app.other.RunnableC8932c;
import com.youdao.sdk.common.YouDaoLog;
import java.util.Map;

/* loaded from: classes10.dex */
public class HttpHelper {

    /* loaded from: classes10.dex */
    public interface HttpJsonListener {
        void onError(HttpErrorCode httpErrorCode);

        void onResult(String str);
    }

    public static void postRequest(String str, Map<String, String> map, HttpJsonListener httpJsonListener, int i) {
        try {
            new Thread(new RunnableC8932c(map, str, i, httpJsonListener)).start();
        } catch (Exception e) {
            YouDaoLog.m159e("Unspecified error occured in request", e);
            httpJsonListener.onError(HttpErrorCode.UNSPECIFICERROR);
        }
    }
}
