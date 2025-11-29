package com.alipay.apmobilesecuritysdk.face;

import android.content.Context;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.alipay.apmobilesecuritysdk.otherid.UtdidWrapper;
import com.alipay.apmobilesecuritysdk.p060a.C2664a;
import com.alipay.apmobilesecuritysdk.p065f.C2684b;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.sdk.p078a.C2720b;
import com.one.cucumber.constants.AbstractC8888a;
import com.umeng.p412qq.handler.QQConstant;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class TMNTokenClient {

    /* renamed from: a */
    private static TMNTokenClient f5273a;

    /* renamed from: b */
    private Context f5274b;

    /* loaded from: classes2.dex */
    public interface InitResultListener {
        void onResult(String str, int i);
    }

    private TMNTokenClient(Context context) {
        this.f5274b = null;
        if (context != null) {
            this.f5274b = context;
            return;
        }
        throw new IllegalArgumentException("TMNTokenClient initialization error: context is null.");
    }

    public static TMNTokenClient getInstance(Context context) {
        if (f5273a == null) {
            synchronized (TMNTokenClient.class) {
                if (f5273a == null) {
                    f5273a = new TMNTokenClient(context);
                }
            }
        }
        return f5273a;
    }

    public void intiToken(final String str, String str2, String str3, final InitResultListener initResultListener) {
        if (C2688a.m67004a(str) && initResultListener != null) {
            initResultListener.onResult("", 2);
        }
        if (C2688a.m67004a(str2) && initResultListener != null) {
            initResultListener.onResult("", 3);
        }
        final HashMap hashMap = new HashMap();
        hashMap.put(C2720b.f5366g, UtdidWrapper.getUtdid(this.f5274b));
        hashMap.put("tid", "");
        hashMap.put(TopicDb.COLUMN_NAME_USERID, "");
        hashMap.put(QQConstant.f50561i, str);
        hashMap.put("appKeyClient", str2);
        hashMap.put("appchannel", "openapi");
        hashMap.put("sessionId", str3);
        hashMap.put("rpcVersion", AbstractC8888a.f28878h);
        C2684b.m67011a().m67009a(new Runnable() { // from class: com.alipay.apmobilesecuritysdk.face.TMNTokenClient.1
            @Override // java.lang.Runnable
            public void run() {
                int a = new C2664a(TMNTokenClient.this.f5274b).m67103a(hashMap);
                InitResultListener initResultListener2 = initResultListener;
                if (initResultListener2 != null) {
                    if (a == 0) {
                        initResultListener.onResult(C2664a.m67104a(TMNTokenClient.this.f5274b, str), 0);
                        return;
                    }
                    initResultListener2.onResult("", a);
                }
            }
        });
    }
}
