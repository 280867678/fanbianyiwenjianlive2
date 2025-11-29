package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p182a.C1807a;
import com.alipay.apmobilesecuritysdk.p183b.C1808a;
import com.alipay.apmobilesecuritysdk.p186e.C1817a;
import com.alipay.apmobilesecuritysdk.p186e.C1820d;
import com.alipay.apmobilesecuritysdk.p186e.C1823g;
import com.alipay.apmobilesecuritysdk.p186e.C1824h;
import com.alipay.apmobilesecuritysdk.p186e.C1825i;
import com.alipay.apmobilesecuritysdk.p187f.C1827b;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.tencent.connect.common.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class APSecuritySdk {

    /* renamed from: a */
    private static APSecuritySdk f8088a;

    /* renamed from: c */
    private static Object f8089c = new Object();

    /* renamed from: b */
    private Context f8090b;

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
        this.f8090b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f8088a == null) {
            synchronized (f8089c) {
                if (f8088a == null) {
                    f8088a = new APSecuritySdk(context);
                }
            }
        }
        return f8088a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a = C1807a.m16729a(this.f8090b, "");
        if (C1831a.m16621a(a)) {
            initToken(0, new HashMap(), null);
        }
        return a;
    }

    public String getSdkName() {
        return "APPSecuritySDK-ALIPAY";
    }

    public String getSdkVersion() {
        return "3.2.2-20180331";
    }

    public synchronized TokenResult getTokenResult() {
        TokenResult tokenResult;
        tokenResult = new TokenResult();
        try {
            tokenResult.apdidToken = C1807a.m16729a(this.f8090b, "");
            tokenResult.clientKey = C1824h.m16654f(this.f8090b);
            tokenResult.apdid = C1807a.m16730a(this.f8090b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f8090b);
            if (C1831a.m16621a(tokenResult.apdid) || C1831a.m16621a(tokenResult.apdidToken) || C1831a.m16621a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        C1808a.m16724a().m16723a(i);
        String b = C1824h.m16662b(this.f8090b);
        String c = C1808a.m16724a().m16721c();
        if (C1831a.m16617b(b) && !C1831a.m16620a(b, c)) {
            C1817a.m16703a(this.f8090b);
            C1820d.m16688a(this.f8090b);
            C1823g.m16670a(this.f8090b);
            C1825i.m16633h();
        }
        if (!C1831a.m16620a(b, c)) {
            C1824h.m16659c(this.f8090b, c);
        }
        String a = C1831a.m16618a(map, "utdid", "");
        String a2 = C1831a.m16618a(map, "tid", "");
        String a3 = C1831a.m16618a(map, "userId", "");
        if (C1831a.m16621a(a)) {
            a = UtdidWrapper.getUtdid(this.f8090b);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put("utdid", a);
        hashMap.put("tid", a2);
        hashMap.put("userId", a3);
        hashMap.put("appName", "");
        hashMap.put("appKeyClient", "");
        hashMap.put("appchannel", "");
        hashMap.put("rpcVersion", Constants.VIA_SHARE_TYPE_PUBLISHVIDEO);
        C1827b.m16628a().m16626a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new C1807a(APSecuritySdk.this.f8090b).m16728a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
