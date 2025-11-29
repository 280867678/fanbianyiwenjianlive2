package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p095a.C1579a;
import com.alipay.apmobilesecuritysdk.p100f.C1599b;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.sdk.p113a.C1635b;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TMNTokenClient {

    /* renamed from: a */
    private static TMNTokenClient f11031a;

    /* renamed from: b */
    private Context f11032b;

    /* loaded from: classes.dex */
    public interface InitResultListener {
        void onResult(String str, int i);
    }

    private TMNTokenClient(Context context) {
        this.f11032b = null;
        if (context != null) {
            this.f11032b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f11031a == null) {
            synchronized (TMNTokenClient.class) {
                if (f11031a == null) {
                    f11031a = new TMNTokenClient(context);
                }
            }
        }
        return f11031a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (C1603a.m32958a(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (C1603a.m32958a(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(C1635b.f11124g, UtdidWrapper.getUtdid(this.f11032b));
        hashMap.put("tid", "");
        hashMap.put("userId", "");
        hashMap.put("appName", str);
        hashMap.put("appKeyClient", str2);
        hashMap.put("appchannel", "openapi");
        hashMap.put("sessionId", str3);
        hashMap.put("rpcVersion", "8");
        C1599b.m32965a().m32963a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.TMNTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int a = new C1579a(TMNTokenClient.this.f11032b).m33057a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    if (a == 0) {
                        initResultListener.onResult(C1579a.m33058a(TMNTokenClient.this.f11032b, str), 0);
                        return;
                    }
                    initResultListener2.onResult("", a);
                }
            }
        });
    }
}
