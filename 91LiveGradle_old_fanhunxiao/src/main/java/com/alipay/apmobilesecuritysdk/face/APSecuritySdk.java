package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p040a.C0907a;
import com.alipay.apmobilesecuritysdk.p041b.C0908a;
import com.alipay.apmobilesecuritysdk.p044e.C0917a;
import com.alipay.apmobilesecuritysdk.p044e.C0920d;
import com.alipay.apmobilesecuritysdk.p044e.C0923g;
import com.alipay.apmobilesecuritysdk.p044e.C0924h;
import com.alipay.apmobilesecuritysdk.p044e.C0925i;
import com.alipay.apmobilesecuritysdk.p045f.C0927b;
import com.alipay.security.mobile.module.p046a.C1027a;
import java.util.HashMap;
import java.util.Map;

public class APSecuritySdk {

    /* renamed from: a */
    private static APSecuritySdk f886a;

    /* renamed from: c */
    private static Object f887c = new Object();

    /* renamed from: b */
    private Context f888b;

    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    public class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult() {
        }
    }

    private APSecuritySdk(Context context) {
        this.f888b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f886a == null) {
            synchronized (f887c) {
                if (f886a == null) {
                    f886a = new APSecuritySdk(context);
                }
            }
        }
        return f886a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a = C0907a.m941a(this.f888b, "");
        if (C1027a.m1466a(a)) {
            initToken(0, new HashMap(), null);
        }
        return a;
    }

    public String getSdkName() {
        return "APPSecuritySDK-ALIPAYSDK";
    }

    public String getSdkVersion() {
        return "3.4.0.201910161639";
    }

    public synchronized TokenResult getTokenResult() {
        TokenResult tokenResult;
        tokenResult = new TokenResult();
        try {
            tokenResult.apdidToken = C0907a.m941a(this.f888b, "");
            tokenResult.clientKey = C0924h.m1009f(this.f888b);
            tokenResult.apdid = C0907a.m940a(this.f888b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f888b);
            if (C1027a.m1466a(tokenResult.apdid) || C1027a.m1466a(tokenResult.apdidToken) || C1027a.m1466a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        C0908a.m947a().mo12590a(i);
        String b = C0924h.m1001b(this.f888b);
        String c = C0908a.m947a().mo12592c();
        if (C1027a.m1469b(b) && !C1027a.m1467a(b, c)) {
            C0917a.m969a(this.f888b);
            C0920d.m976a(this.f888b);
            C0923g.m994a(this.f888b);
            C0925i.m1030h();
        }
        if (!C1027a.m1467a(b, c)) {
            C0924h.m1003c(this.f888b, c);
        }
        String a = C1027a.m1465a(map, "utdid", "");
        String a2 = C1027a.m1465a(map, "tid", "");
        String a3 = C1027a.m1465a(map, "userId", "");
        if (C1027a.m1466a(a)) {
            a = UtdidWrapper.getUtdid(this.f888b);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put("utdid", a);
        hashMap.put("tid", a2);
        hashMap.put("userId", a3);
        hashMap.put("appName", "");
        hashMap.put("appKeyClient", "");
        hashMap.put("appchannel", "");
        hashMap.put("rpcVersion", "8");
        C0927b.m1035a().mo12603a(new Runnable() {
            /* class com.alipay.apmobilesecuritysdk.face.APSecuritySdk.RunnableC09291 */

            public void run() {
                new C0907a(APSecuritySdk.this.f888b).mo12589a(hashMap);
                InitResultListener initResultListener = initResultListener;
                if (initResultListener != null) {
                    initResultListener.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
