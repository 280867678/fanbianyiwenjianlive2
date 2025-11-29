package com.youdao.sdk.app;

import com.youdao.sdk.app.other.c;
import com.youdao.sdk.common.YouDaoLog;
import java.util.Map;

public class HttpHelper {

    public interface HttpJsonListener {
        void onError(HttpErrorCode httpErrorCode);

        void onResult(String str);
    }

    public static void postRequest(String str, Map<String, String> map, HttpJsonListener httpJsonListener, int i) {
        try {
            new Thread(new c(map, str, i, httpJsonListener)).start();
        } catch (String str2) {
            YouDaoLog.e("Unspecified error occured in request", str2);
            httpJsonListener.onError(HttpErrorCode.UNSPECIFICERROR);
        }
    }
}
