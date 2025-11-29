package com.efs.sdk.net;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import java.util.Map;
import p446h.AbstractC7313d0;
import p446h.AbstractC7322f;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7560y;

/* loaded from: classes.dex */
public class NetManager {
    private static final String TAG = "OkHttpManager";
    private static NetConfigManager mNetConfigManager;
    private static EfsReporter mReporter;

    public static void get(String str, AbstractC7322f abstractC7322f) {
        new C7292a0.C7293a().m1724g(OkHttpListener.get()).m1729b(new OkHttpInterceptor()).m1728c().mo1622a(new C7308c0.C7309a().m1654i(str).m1662a()).mo1336V(abstractC7322f);
    }

    public static NetConfigManager getNetConfigManager() {
        return mNetConfigManager;
    }

    public static EfsReporter getReporter() {
        return mReporter;
    }

    public static void init(Context context, EfsReporter efsReporter) {
        if (context == null || efsReporter == null) {
            Log.m12575e(TAG, "init net manager error! parameter is null!");
            return;
        }
        mReporter = efsReporter;
        mNetConfigManager = new NetConfigManager(context, efsReporter);
    }

    public static void post(String str, Map<String, Object> map, AbstractC7322f abstractC7322f) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : map.keySet()) {
            sb.append(str2);
            sb.append("=");
            sb.append(map.get(str2));
            sb.append("&");
        }
        new C7292a0.C7293a().m1724g(OkHttpListener.get()).m1729b(new OkHttpInterceptor()).m1728c().mo1622a(new C7308c0.C7309a().m1654i(str).m1657f(AbstractC7313d0.m1636c(C7560y.m705g("application/x-www-form-urlencoded"), sb.toString())).m1662a()).mo1336V(abstractC7322f);
    }
}
