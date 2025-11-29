package com.gen.mh.webapps.utils;

import android.os.Build.VERSION;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.alipay.sdk.util.i;
import com.gen.mh.webapps.listener.RequestResultListener;
import com.gen.mh.webapps.utils.Request.Response;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

class InjectJsContextUtils$1 extends RequestResultListener {
    final /* synthetic */ InjectJsContextUtils this$0;
    final /* synthetic */ CountDownLatch val$countDownResponse;
    final /* synthetic */ WebResourceResponse[] val$response;

    InjectJsContextUtils$1(InjectJsContextUtils injectJsContextUtils, WebResourceResponse[] webResourceResponseArr, CountDownLatch countDownLatch) {
        this.this$0 = injectJsContextUtils;
        this.val$response = webResourceResponseArr;
        this.val$countDownResponse = countDownLatch;
    }

    public void onFail(int i, String str) {
        this.val$response[null] = null;
        this.val$countDownResponse.countDown();
    }

    protected void onComplete(Response response, byte[] bArr) {
        String str;
        Map hashMap = new HashMap();
        for (String str2 : response.headers.keySet()) {
            hashMap.put(str2, ((List) response.headers.get(str2)).get(0).toString());
        }
        String str3 = (String) hashMap.get("Content-Type");
        List<String> arrayList = new ArrayList();
        Object obj = i.b;
        if (str3.contains(obj)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("mimeType,uncorrect:");
            stringBuilder.append(str3);
            Logger.e(stringBuilder.toString());
            arrayList.addAll(Arrays.asList(str3.split(obj)));
        } else {
            arrayList.add(str3);
        }
        String str4 = "mimeType";
        Logger.e(str4, arrayList);
        for (String str5 : arrayList) {
            if (MimeTypeMap.getSingleton().hasMimeType(str5)) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("mimeType,correct:");
                stringBuilder2.append(str5);
                Logger.e(stringBuilder2.toString());
                str2 = str5;
                break;
            }
        }
        str2 = str3;
        if (str2 != null && "text/html".equalsIgnoreCase(str2)) {
            bArr = this.this$0.html(bArr);
        }
        Logger.e(str4, str2);
        if (VERSION.SDK_INT >= 21) {
            WebResourceResponse[] webResourceResponseArr = this.val$response;
            int i = response.statusCode;
            if (bArr == null) {
                bArr = new byte[0];
            }
            webResourceResponseArr[0] = new WebResourceResponse(str2, "UTF-8", i, "OK", hashMap, new ByteArrayInputStream(bArr));
        } else {
            response = this.val$response;
            if (bArr == null) {
                bArr = new byte[0];
            }
            response[0] = new WebResourceResponse(str2, null, new ByteArrayInputStream(bArr));
        }
        this.val$countDownResponse.countDown();
    }
}
