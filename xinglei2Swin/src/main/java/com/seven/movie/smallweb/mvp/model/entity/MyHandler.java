package com.seven.movie.smallweb.mvp.model.entity;

import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.gen.mh.webapps.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

public class MyHandler {
    ApiCallBack apiCallBack;

    public MyHandler(ApiCallBack apiCallBack) {
        this.apiCallBack = apiCallBack;
    }

    @JavascriptInterface
    public void JsToAppMessage(String str) throws JSONException {
        String string = new JSONObject(str).getString(NotificationCompat.CATEGORY_EVENT);
        new JSONObject(str).getString("data");
        Logger.e(str);
        if ("EXIT".equals(string) != null) {
            str = this.apiCallBack;
            if (str != null) {
                str.onClose();
            }
        }
    }
}
