package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p319a.C2530a;
import com.alipay.apmobilesecuritysdk.p324f.C2550b;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.lody.virtual.client.stub.ChooseTypeAndAccountActivity;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TMNTokenClient {

    /* renamed from: a */
    public static TMNTokenClient f8744a;

    /* renamed from: b */
    public Context f8745b;

    /* loaded from: classes.dex */
    public interface InitResultListener {
        void onResult(String str, int i);
    }

    public TMNTokenClient(Context context) {
        this.f8745b = null;
        if (context != null) {
            this.f8745b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f8744a == null) {
            synchronized (TMNTokenClient.class) {
                if (f8744a == null) {
                    f8744a = new TMNTokenClient(context);
                }
            }
        }
        return f8744a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (C2654a.m35321a(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (C2654a.m35321a(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put("utdid", UtdidWrapper.getUtdid(this.f8745b));
        hashMap.put("tid", "");
        hashMap.put(ChooseTypeAndAccountActivity.KEY_USER_ID, "");
        hashMap.put("appName", str);
        hashMap.put("appKeyClient", str2);
        hashMap.put("appchannel", "openapi");
        hashMap.put("sessionId", str3);
        hashMap.put("rpcVersion", "8");
        C2550b.m35728a().m35726a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.TMNTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int a = new C2530a(TMNTokenClient.this.f8745b).m35820a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    if (a == 0) {
                        initResultListener.onResult(C2530a.m35821a(TMNTokenClient.this.f8745b, str), 0);
                        return;
                    }
                    initResultListener2.onResult("", a);
                }
            }
        });
    }
}
