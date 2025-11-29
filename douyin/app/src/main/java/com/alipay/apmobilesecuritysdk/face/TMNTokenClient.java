package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import c.a.c.a.a.a.b;
import com.alipay.apmobilesecuritysdk.a.a;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TMNTokenClient {

    /* renamed from: a  reason: collision with root package name */
    private static TMNTokenClient f3122a;

    /* renamed from: b  reason: collision with root package name */
    private Context f3123b;

    /* loaded from: classes.dex */
    public interface InitResultListener {
        void onResult(String str, int i);
    }

    private TMNTokenClient(Context context) {
        this.f3123b = null;
        if (context != null) {
            this.f3123b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f3122a == null) {
            synchronized (TMNTokenClient.class) {
                if (f3122a == null) {
                    f3122a = new TMNTokenClient(context);
                }
            }
        }
        return f3122a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (b.a(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (b.a(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(c.a.b.c.b.g, UtdidWrapper.getUtdid(this.f3123b));
        hashMap.put("tid", "");
        hashMap.put("userId", "");
        hashMap.put("appName", str);
        hashMap.put("appKeyClient", str2);
        hashMap.put("appchannel", "openapi");
        hashMap.put("sessionId", str3);
        hashMap.put("rpcVersion", "8");
        com.alipay.apmobilesecuritysdk.f.b.a().a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.TMNTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int a2 = new a(TMNTokenClient.this.f3123b).a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    if (a2 == 0) {
                        initResultListener.onResult(a.a(TMNTokenClient.this.f3123b, str), 0);
                        return;
                    }
                    initResultListener2.onResult("", a2);
                }
            }
        });
    }
}
