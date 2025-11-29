package com.youdao.sdk.app;

import com.youdao.sdk.app.other.RunnableC4820c;
import com.youdao.sdk.common.YouDaoLog;
import java.util.Map;

public class HttpHelper {

    public interface HttpJsonListener {
        void onError(HttpErrorCode httpErrorCode);

        void onResult(String str);
    }

    public static void postRequest(String str, Map<String, String> map, HttpJsonListener httpJsonListener, int i) {
        try {
            new Thread(new RunnableC4820c(map, str, i, httpJsonListener)).start();
        } catch (Exception e) {
            YouDaoLog.m3210e("Unspecified error occured in request", e);
            httpJsonListener.onError(HttpErrorCode.UNSPECIFICERROR);
        }
    }
}
