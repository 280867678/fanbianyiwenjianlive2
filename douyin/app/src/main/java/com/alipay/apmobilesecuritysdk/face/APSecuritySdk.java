package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import c.a.c.a.a.a.b;
import com.alipay.apmobilesecuritysdk.a.a;
import com.alipay.apmobilesecuritysdk.e.d;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class APSecuritySdk {

    /* renamed from: a  reason: collision with root package name */
    private static APSecuritySdk f3115a;

    /* renamed from: c  reason: collision with root package name */
    private static Object f3116c = new Object();

    /* renamed from: b  reason: collision with root package name */
    private Context f3117b;

    /* loaded from: classes.dex */
    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    /* loaded from: classes.dex */
    public class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult() {
        }
    }

    private APSecuritySdk(Context context) {
        this.f3117b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f3115a == null) {
            synchronized (f3116c) {
                if (f3115a == null) {
                    f3115a = new APSecuritySdk(context);
                }
            }
        }
        return f3115a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a2 = a.a(this.f3117b, "");
        if (b.a(a2)) {
            initToken(0, new HashMap(), null);
        }
        return a2;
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
            tokenResult.apdidToken = a.a(this.f3117b, "");
            tokenResult.clientKey = h.f(this.f3117b);
            tokenResult.apdid = a.a(this.f3117b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f3117b);
            if (b.a(tokenResult.apdid) || b.a(tokenResult.apdidToken) || b.a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        com.alipay.apmobilesecuritysdk.b.a.a().a(i);
        String b2 = h.b(this.f3117b);
        String c2 = com.alipay.apmobilesecuritysdk.b.a.a().c();
        if (b.b(b2) && !b.a(b2, c2)) {
            com.alipay.apmobilesecuritysdk.e.a.a(this.f3117b);
            d.a(this.f3117b);
            g.a(this.f3117b);
            i.h();
        }
        if (!b.a(b2, c2)) {
            h.c(this.f3117b, c2);
        }
        String a2 = b.a(map, c.a.b.c.b.g, "");
        String a3 = b.a(map, "tid", "");
        String a4 = b.a(map, "userId", "");
        if (b.a(a2)) {
            a2 = UtdidWrapper.getUtdid(this.f3117b);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(c.a.b.c.b.g, a2);
        hashMap.put("tid", a3);
        hashMap.put("userId", a4);
        hashMap.put("appName", "");
        hashMap.put("appKeyClient", "");
        hashMap.put("appchannel", "");
        hashMap.put("rpcVersion", "8");
        com.alipay.apmobilesecuritysdk.f.b.a().a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new a(APSecuritySdk.this.f3117b).a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
