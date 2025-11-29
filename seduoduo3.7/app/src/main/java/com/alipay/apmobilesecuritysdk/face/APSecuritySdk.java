package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p319a.C2530a;
import com.alipay.apmobilesecuritysdk.p320b.C2531a;
import com.alipay.apmobilesecuritysdk.p323e.C2540a;
import com.alipay.apmobilesecuritysdk.p323e.C2543d;
import com.alipay.apmobilesecuritysdk.p323e.C2546g;
import com.alipay.apmobilesecuritysdk.p323e.C2547h;
import com.alipay.apmobilesecuritysdk.p323e.C2548i;
import com.alipay.apmobilesecuritysdk.p324f.C2550b;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.lody.virtual.client.stub.ChooseTypeAndAccountActivity;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class APSecuritySdk {

    /* renamed from: a */
    public static APSecuritySdk f8737a;

    /* renamed from: c */
    public static Object f8738c = new Object();

    /* renamed from: b */
    public Context f8739b;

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

    public APSecuritySdk(Context context) {
        this.f8739b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f8737a == null) {
            synchronized (f8738c) {
                if (f8737a == null) {
                    f8737a = new APSecuritySdk(context);
                }
            }
        }
        return f8737a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a = C2530a.m35821a(this.f8739b, "");
        if (C2654a.m35321a(a)) {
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
            tokenResult.apdidToken = C2530a.m35821a(this.f8739b, "");
            tokenResult.clientKey = C2547h.m35754f(this.f8739b);
            tokenResult.apdid = C2530a.m35822a(this.f8739b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f8739b);
            if (C2654a.m35321a(tokenResult.apdid) || C2654a.m35321a(tokenResult.apdidToken) || C2654a.m35321a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        C2531a.m35816a().m35815a(i);
        String b = C2547h.m35762b(this.f8739b);
        String c = C2531a.m35816a().m35813c();
        if (C2654a.m35317b(b) && !C2654a.m35320a(b, c)) {
            C2540a.m35795a(this.f8739b);
            C2543d.m35788a(this.f8739b);
            C2546g.m35770a(this.f8739b);
            C2548i.m35733h();
        }
        if (!C2654a.m35320a(b, c)) {
            C2547h.m35759c(this.f8739b, c);
        }
        String a = C2654a.m35318a(map, "utdid", "");
        String a2 = C2654a.m35318a(map, "tid", "");
        String a3 = C2654a.m35318a(map, ChooseTypeAndAccountActivity.KEY_USER_ID, "");
        if (C2654a.m35321a(a)) {
            a = UtdidWrapper.getUtdid(this.f8739b);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put("utdid", a);
        hashMap.put("tid", a2);
        hashMap.put(ChooseTypeAndAccountActivity.KEY_USER_ID, a3);
        hashMap.put("appName", "");
        hashMap.put("appKeyClient", "");
        hashMap.put("appchannel", "");
        hashMap.put("rpcVersion", "8");
        C2550b.m35728a().m35726a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new C2530a(APSecuritySdk.this.f8739b).m35820a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
