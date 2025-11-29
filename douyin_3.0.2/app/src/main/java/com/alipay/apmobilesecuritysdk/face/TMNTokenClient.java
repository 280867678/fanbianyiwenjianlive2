package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p088a.C1367a;
import com.alipay.apmobilesecuritysdk.p093f.C1387b;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.sdk.p106a.C1423b;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TMNTokenClient {

    /* renamed from: a */
    private static TMNTokenClient f9501a;

    /* renamed from: b */
    private Context f9502b;

    /* loaded from: classes.dex */
    public interface InitResultListener {
        void onResult(String str, int i);
    }

    private TMNTokenClient(Context context) {
        this.f9502b = null;
        if (context != null) {
            this.f9502b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f9501a == null) {
            synchronized (TMNTokenClient.class) {
                if (f9501a == null) {
                    f9501a = new TMNTokenClient(context);
                }
            }
        }
        return f9501a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (C1391a.m29114a(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (C1391a.m29114a(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(C1423b.f9594g, UtdidWrapper.getUtdid(this.f9502b));
        hashMap.put("tid", "");
        hashMap.put("userId", "");
        hashMap.put("appName", str);
        hashMap.put("appKeyClient", str2);
        hashMap.put("appchannel", "openapi");
        hashMap.put("sessionId", str3);
        hashMap.put("rpcVersion", "8");
        C1387b.m29121a().m29119a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.TMNTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int a = new C1367a(TMNTokenClient.this.f9502b).m29213a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    if (a == 0) {
                        initResultListener.onResult(C1367a.m29214a(TMNTokenClient.this.f9502b, str), 0);
                        return;
                    }
                    initResultListener2.onResult("", a);
                }
            }
        });
    }
}
