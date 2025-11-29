package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p095a.C1579a;
import com.alipay.apmobilesecuritysdk.p096b.C1580a;
import com.alipay.apmobilesecuritysdk.p099e.C1589a;
import com.alipay.apmobilesecuritysdk.p099e.C1592d;
import com.alipay.apmobilesecuritysdk.p099e.C1595g;
import com.alipay.apmobilesecuritysdk.p099e.C1596h;
import com.alipay.apmobilesecuritysdk.p099e.C1597i;
import com.alipay.apmobilesecuritysdk.p100f.C1599b;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.sdk.p113a.C1635b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class APSecuritySdk {

    /* renamed from: a */
    private static APSecuritySdk f11024a;

    /* renamed from: c */
    private static Object f11025c = new Object();

    /* renamed from: b */
    private Context f11026b;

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
        this.f11026b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f11024a == null) {
            synchronized (f11025c) {
                if (f11024a == null) {
                    f11024a = new APSecuritySdk(context);
                }
            }
        }
        return f11024a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a = C1579a.m33058a(this.f11026b, "");
        if (C1603a.m32958a(a)) {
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
            tokenResult.apdidToken = C1579a.m33058a(this.f11026b, "");
            tokenResult.clientKey = C1596h.m32991f(this.f11026b);
            tokenResult.apdid = C1579a.m33059a(this.f11026b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f11026b);
            if (C1603a.m32958a(tokenResult.apdid) || C1603a.m32958a(tokenResult.apdidToken) || C1603a.m32958a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        C1580a.m33053a().m33052a(i);
        String b = C1596h.m32999b(this.f11026b);
        String c = C1580a.m33053a().m33050c();
        if (C1603a.m32954b(b) && !C1603a.m32957a(b, c)) {
            C1589a.m33032a(this.f11026b);
            C1592d.m33025a(this.f11026b);
            C1595g.m33007a(this.f11026b);
            C1597i.m32970h();
        }
        if (!C1603a.m32957a(b, c)) {
            C1596h.m32996c(this.f11026b, c);
        }
        String a = C1603a.m32955a(map, C1635b.f11124g, "");
        String a2 = C1603a.m32955a(map, "tid", "");
        String a3 = C1603a.m32955a(map, "userId", "");
        if (C1603a.m32958a(a)) {
            a = UtdidWrapper.getUtdid(this.f11026b);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(C1635b.f11124g, a);
        hashMap.put("tid", a2);
        hashMap.put("userId", a3);
        hashMap.put("appName", "");
        hashMap.put("appKeyClient", "");
        hashMap.put("appchannel", "");
        hashMap.put("rpcVersion", "8");
        C1599b.m32965a().m32963a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new C1579a(APSecuritySdk.this.f11026b).m33057a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
