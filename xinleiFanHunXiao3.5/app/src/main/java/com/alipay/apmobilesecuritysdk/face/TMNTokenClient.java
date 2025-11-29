package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p011a.C0953a;
import com.alipay.apmobilesecuritysdk.p016f.C0973b;
import com.alipay.sdk.cons.C1002b;
import com.alipay.security.mobile.module.p017a.C1081a;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TMNTokenClient {

    /* renamed from: a */
    private static TMNTokenClient f226a;

    /* renamed from: b */
    private Context f227b;

    /* loaded from: classes.dex */
    public interface InitResultListener {
        void onResult(String str, int i);
    }

    private TMNTokenClient(Context context) {
        this.f227b = null;
        if (context != null) {
            this.f227b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f226a == null) {
            synchronized (TMNTokenClient.class) {
                if (f226a == null) {
                    f226a = new TMNTokenClient(context);
                }
            }
        }
        return f226a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (C1081a.m1891a(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (C1081a.m1891a(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(C1002b.f438g, UtdidWrapper.getUtdid(this.f227b));
        hashMap.put("tid", "");
        hashMap.put("userId", "");
        hashMap.put("appName", str);
        hashMap.put("appKeyClient", str2);
        hashMap.put("appchannel", "openapi");
        hashMap.put("sessionId", str3);
        hashMap.put("rpcVersion", "8");
        C0973b.m2317a().m2315a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.TMNTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int a = new C0953a(TMNTokenClient.this.f227b).m2409a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    if (a == 0) {
                        initResultListener.onResult(C0953a.m2410a(TMNTokenClient.this.f227b, str), 0);
                        return;
                    }
                    initResultListener2.onResult("", a);
                }
            }
        });
    }
}
