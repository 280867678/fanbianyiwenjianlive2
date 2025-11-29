package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p040a.C0907a;
import com.alipay.apmobilesecuritysdk.p045f.C0927b;
import com.alipay.security.mobile.module.p046a.C1027a;
import java.util.HashMap;

public class TMNTokenClient {

    /* renamed from: a */
    private static TMNTokenClient f893a;

    /* renamed from: b */
    private Context f894b = null;

    public interface InitResultListener {
        void onResult(String str, int i);
    }

    private TMNTokenClient(Context context) {
        if (context != null) {
            this.f894b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f893a == null) {
            synchronized (TMNTokenClient.class) {
                if (f893a == null) {
                    f893a = new TMNTokenClient(context);
                }
            }
        }
        return f893a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (C1027a.m1466a(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (C1027a.m1466a(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put("utdid", UtdidWrapper.getUtdid(this.f894b));
        hashMap.put("tid", "");
        hashMap.put("userId", "");
        hashMap.put("appName", str);
        hashMap.put("appKeyClient", str2);
        hashMap.put("appchannel", "openapi");
        hashMap.put("sessionId", str3);
        hashMap.put("rpcVersion", "8");
        C0927b.m1035a().mo12603a(new Runnable() {
            /* class com.alipay.apmobilesecuritysdk.face.TMNTokenClient.RunnableC09301 */

            public void run() {
                int a = new C0907a(TMNTokenClient.this.f894b).mo12589a(hashMap);
                InitResultListener initResultListener = initResultListener;
                if (initResultListener != null) {
                    if (a == 0) {
                        initResultListener.onResult(C0907a.m941a(TMNTokenClient.this.f894b, str), 0);
                        return;
                    }
                    initResultListener.onResult("", a);
                }
            }
        });
    }
}
