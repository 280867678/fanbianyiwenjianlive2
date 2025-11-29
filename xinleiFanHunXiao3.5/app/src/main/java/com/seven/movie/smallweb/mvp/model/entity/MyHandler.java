package com.seven.movie.smallweb.mvp.model.entity;

import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.gen.p031mh.webapps.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MyHandler {
    ApiCallBack apiCallBack;

    public MyHandler(ApiCallBack apiCallBack) {
        this.apiCallBack = apiCallBack;
    }

    @JavascriptInterface
    public void JsToAppMessage(String str) throws JSONException {
        ApiCallBack apiCallBack;
        String string = new JSONObject(str).getString(NotificationCompat.CATEGORY_EVENT);
        new JSONObject(str).getString("data");
        Logger.m1536e(str);
        if ("EXIT".equals(string) && (apiCallBack = this.apiCallBack) != null) {
            apiCallBack.onClose();
        }
    }
}
