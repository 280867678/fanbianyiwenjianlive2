package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p011a.C0953a;
import com.alipay.apmobilesecuritysdk.p012b.C0954a;
import com.alipay.apmobilesecuritysdk.p015e.C0963a;
import com.alipay.apmobilesecuritysdk.p015e.C0966d;
import com.alipay.apmobilesecuritysdk.p015e.C0969g;
import com.alipay.apmobilesecuritysdk.p015e.C0970h;
import com.alipay.apmobilesecuritysdk.p015e.C0971i;
import com.alipay.apmobilesecuritysdk.p016f.C0973b;
import com.alipay.sdk.cons.C1002b;
import com.alipay.security.mobile.module.p017a.C1081a;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class APSecuritySdk {

    /* renamed from: a */
    private static APSecuritySdk f219a;

    /* renamed from: c */
    private static Object f220c = new Object();

    /* renamed from: b */
    private Context f221b;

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
        this.f221b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f219a == null) {
            synchronized (f220c) {
                if (f219a == null) {
                    f219a = new APSecuritySdk(context);
                }
            }
        }
        return f219a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a = C0953a.m2410a(this.f221b, "");
        if (C1081a.m1891a(a)) {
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
            tokenResult.apdidToken = C0953a.m2410a(this.f221b, "");
            tokenResult.clientKey = C0970h.m2343f(this.f221b);
            tokenResult.apdid = C0953a.m2411a(this.f221b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f221b);
            if (C1081a.m1891a(tokenResult.apdid) || C1081a.m1891a(tokenResult.apdidToken) || C1081a.m1891a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        C0954a.m2405a().m2404a(i);
        String b = C0970h.m2351b(this.f221b);
        String c = C0954a.m2405a().m2402c();
        if (C1081a.m1887b(b) && !C1081a.m1890a(b, c)) {
            C0963a.m2384a(this.f221b);
            C0966d.m2377a(this.f221b);
            C0969g.m2359a(this.f221b);
            C0971i.m2322h();
        }
        if (!C1081a.m1890a(b, c)) {
            C0970h.m2348c(this.f221b, c);
        }
        String a = C1081a.m1888a(map, C1002b.f438g, "");
        String a2 = C1081a.m1888a(map, "tid", "");
        String a3 = C1081a.m1888a(map, "userId", "");
        if (C1081a.m1891a(a)) {
            a = UtdidWrapper.getUtdid(this.f221b);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(C1002b.f438g, a);
        hashMap.put("tid", a2);
        hashMap.put("userId", a3);
        hashMap.put("appName", "");
        hashMap.put("appKeyClient", "");
        hashMap.put("appchannel", "");
        hashMap.put("rpcVersion", "8");
        C0973b.m2317a().m2315a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new C0953a(APSecuritySdk.this.f221b).m2409a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
