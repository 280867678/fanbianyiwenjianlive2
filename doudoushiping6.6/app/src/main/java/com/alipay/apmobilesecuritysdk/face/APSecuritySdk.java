package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p060a.C2664a;
import com.alipay.apmobilesecuritysdk.p061b.C2665a;
import com.alipay.apmobilesecuritysdk.p064e.C2674a;
import com.alipay.apmobilesecuritysdk.p064e.C2677d;
import com.alipay.apmobilesecuritysdk.p064e.C2680g;
import com.alipay.apmobilesecuritysdk.p064e.C2681h;
import com.alipay.apmobilesecuritysdk.p064e.C2682i;
import com.alipay.apmobilesecuritysdk.p065f.C2684b;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.sdk.p078a.C2720b;
import com.one.cucumber.constants.AbstractC8888a;
import com.umeng.p412qq.handler.QQConstant;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class APSecuritySdk {

    /* renamed from: a */
    private static APSecuritySdk f5266a;

    /* renamed from: c */
    private static Object f5267c = new Object();

    /* renamed from: b */
    private Context f5268b;

    /* loaded from: classes2.dex */
    public interface InitResultListener {
        void onResult(TokenResult tokenResult);
    }

    /* loaded from: classes2.dex */
    public class TokenResult {
        public String apdid;
        public String apdidToken;
        public String clientKey;
        public String umidToken;

        public TokenResult() {
        }
    }

    private APSecuritySdk(Context context) {
        this.f5268b = context;
    }

    public static APSecuritySdk getInstance(Context context) {
        if (f5266a == null) {
            synchronized (f5267c) {
                if (f5266a == null) {
                    f5266a = new APSecuritySdk(context);
                }
            }
        }
        return f5266a;
    }

    public static String getUtdid(Context context) {
        return UtdidWrapper.getUtdid(context);
    }

    public String getApdidToken() {
        String a = C2664a.m67104a(this.f5268b, "");
        if (C2688a.m67004a(a)) {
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
            tokenResult.apdidToken = C2664a.m67104a(this.f5268b, "");
            tokenResult.clientKey = C2681h.m67037f(this.f5268b);
            tokenResult.apdid = C2664a.m67105a(this.f5268b);
            tokenResult.umidToken = UmidSdkWrapper.getSecurityToken(this.f5268b);
            if (C2688a.m67004a(tokenResult.apdid) || C2688a.m67004a(tokenResult.apdidToken) || C2688a.m67004a(tokenResult.clientKey)) {
                initToken(0, new HashMap(), null);
            }
        } catch (Throwable unused) {
        }
        return tokenResult;
    }

    public void initToken(int i, Map<String, String> map, final InitResultListener initResultListener) {
        C2665a.m67099a().m67098a(i);
        String b = C2681h.m67045b(this.f5268b);
        String c = C2665a.m67099a().m67096c();
        if (C2688a.m67000b(b) && !C2688a.m67003a(b, c)) {
            C2674a.m67078a(this.f5268b);
            C2677d.m67071a(this.f5268b);
            C2680g.m67053a(this.f5268b);
            C2682i.m67016h();
        }
        if (!C2688a.m67003a(b, c)) {
            C2681h.m67042c(this.f5268b, c);
        }
        String a = C2688a.m67001a(map, C2720b.f5366g, "");
        String a2 = C2688a.m67001a(map, "tid", "");
        String a3 = C2688a.m67001a(map, TopicDb.COLUMN_NAME_USERID, "");
        if (C2688a.m67004a(a)) {
            a = UtdidWrapper.getUtdid(this.f5268b);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(C2720b.f5366g, a);
        hashMap.put("tid", a2);
        hashMap.put(TopicDb.COLUMN_NAME_USERID, a3);
        hashMap.put(QQConstant.f50561i, "");
        hashMap.put("appKeyClient", "");
        hashMap.put("appchannel", "");
        hashMap.put("rpcVersion", AbstractC8888a.f28878h);
        C2684b.m67011a().m67009a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.APSecuritySdk.1
            @Override // java.lang.Runnable
            public void run() {
                new C2664a(APSecuritySdk.this.f5268b).m67103a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    initResultListener2.onResult(APSecuritySdk.this.getTokenResult());
                }
            }
        });
    }
}
