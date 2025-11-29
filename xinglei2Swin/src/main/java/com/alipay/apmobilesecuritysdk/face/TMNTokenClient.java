package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.sdk.cons.b;
import com.alipay.security.mobile.module.a.a;
import java.util.HashMap;
import java.util.Map;

public class TMNTokenClient {
    private static TMNTokenClient a;
    private Context b = null;

    public interface InitResultListener {
        void onResult(String str, int i);
    }

    private TMNTokenClient(Context context) {
        if (context != null) {
            this.b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public static TMNTokenClient getInstance(Context context) {
        if (a == null) {
            synchronized (TMNTokenClient.class) {
                if (a == null) {
                    a = new TMNTokenClient(context);
                }
            }
        }
        return a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        String str4 = "";
        if (a.a(str) && initResultListener != null) {
            initResultListener.onResult(str4, 2);
        }
        if (a.a(str2) && initResultListener != null) {
            initResultListener.onResult(str4, 3);
        }
        final Map hashMap = new HashMap();
        hashMap.put(b.g, UtdidWrapper.getUtdid(this.b));
        hashMap.put("tid", str4);
        hashMap.put("userId", str4);
        hashMap.put("appName", str);
        hashMap.put("appKeyClient", str2);
        hashMap.put("appchannel", "openapi");
        hashMap.put("sessionId", str3);
        hashMap.put("rpcVersion", "8");
        com.alipay.apmobilesecuritysdk.f.b.a().a(new Runnable(this) {
            final /* synthetic */ TMNTokenClient d;

            public void run() {
                int a = new com.alipay.apmobilesecuritysdk.a.a(this.d.b).a(hashMap);
                InitResultListener initResultListener = initResultListener;
                if (initResultListener != null) {
                    if (a == 0) {
                        initResultListener.onResult(com.alipay.apmobilesecuritysdk.a.a.a(this.d.b, str), 0);
                        return;
                    }
                    initResultListener.onResult("", a);
                }
            }
        });
    }
}
