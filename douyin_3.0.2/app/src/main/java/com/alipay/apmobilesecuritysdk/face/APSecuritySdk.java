package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p088a.C1367a;
import com.alipay.apmobilesecuritysdk.p089b.C1368a;
import com.alipay.apmobilesecuritysdk.p092e.C1377a;
import com.alipay.apmobilesecuritysdk.p092e.C1380d;
import com.alipay.apmobilesecuritysdk.p092e.C1383g;
import com.alipay.apmobilesecuritysdk.p092e.C1384h;
import com.alipay.apmobilesecuritysdk.p092e.C1385i;
import com.alipay.apmobilesecuritysdk.p093f.C1387b;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.sdk.p106a.C1423b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class APSecuritySdk {

    /* renamed from: a */
    private static APSecuritySdk f9494a;

    /* renamed from: c */
    private static Object f9495c = new Object();

    /* renamed from: b */
    private Context f9496b;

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
        this.f9496b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f9494a == null) {
            synchronized (f9495c) {
                if (f9494a == null) {
                    f9494a = new APSecuritySdk(context);
                }
            }
        }
        return f9494a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a = C1367a.m29214a(this.f9496b, "");
        if (C1391a.m29114a(a)) {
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
            tokenResult.apdidToken = C1367a.m29214a(this.f9496b, "");
            tokenResult.clientKey = C1384h.m29147f(this.f9496b);
            tokenResult.apdid = C1367a.m29215a(this.f9496b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f9496b);
            if (C1391a.m29114a(tokenResult.apdid) || C1391a.m29114a(tokenResult.apdidToken) || C1391a.m29114a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        C1368a.m29209a().m29208a(i);
        String b = C1384h.m29155b(this.f9496b);
        String c = C1368a.m29209a().m29206c();
        if (C1391a.m29110b(b) && !C1391a.m29113a(b, c)) {
            C1377a.m29188a(this.f9496b);
            C1380d.m29181a(this.f9496b);
            C1383g.m29163a(this.f9496b);
            C1385i.m29126h();
        }
        if (!C1391a.m29113a(b, c)) {
            C1384h.m29152c(this.f9496b, c);
        }
        String a = C1391a.m29111a(map, C1423b.f9594g, "");
        String a2 = C1391a.m29111a(map, "tid", "");
        String a3 = C1391a.m29111a(map, "userId", "");
        if (C1391a.m29114a(a)) {
            a = UtdidWrapper.getUtdid(this.f9496b);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(C1423b.f9594g, a);
        hashMap.put("tid", a2);
        hashMap.put("userId", a3);
        hashMap.put("appName", "");
        hashMap.put("appKeyClient", "");
        hashMap.put("appchannel", "");
        hashMap.put("rpcVersion", "8");
        C1387b.m29121a().m29119a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new C1367a(APSecuritySdk.this.f9496b).m29213a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
