package com.efs.sdk.net;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import java.util.Map;
import p451h.AbstractC7656d0;
import p451h.AbstractC7665f;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7924y;

/* loaded from: classes.dex */
public class NetManager {
    private static final String TAG = "OkHttpManager";
    private static NetConfigManager mNetConfigManager;
    private static EfsReporter mReporter;

    public static void get(String str, AbstractC7665f abstractC7665f) {
        new C7635a0.C7636a().m1837h(OkHttpListener.get()).m1843b(new OkHttpInterceptor()).m1842c().mo1733a(new C7651c0.C7652a().m1768i(str).m1776a()).mo1436V(abstractC7665f);
    }

    public static NetConfigManager getNetConfigManager() {
        return mNetConfigManager;
    }

    public static EfsReporter getReporter() {
        return mReporter;
    }

    public static void init(Context context, EfsReporter efsReporter) {
        if (context == null || efsReporter == null) {
            Log.m13486e(TAG, "init net manager error! parameter is null!");
            return;
        }
        mReporter = efsReporter;
        mNetConfigManager = new NetConfigManager(context, efsReporter);
    }

    public static void post(String str, Map<String, Object> map, AbstractC7665f abstractC7665f) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : map.keySet()) {
            sb.append(str2);
            sb.append("=");
            sb.append(map.get(str2));
            sb.append("&");
        }
        new C7635a0.C7636a().m1837h(OkHttpListener.get()).m1843b(new OkHttpInterceptor()).m1842c().mo1733a(new C7651c0.C7652a().m1768i(str).m1771f(AbstractC7656d0.m1749d(C7924y.m753g("application/x-www-form-urlencoded"), sb.toString())).m1776a()).mo1436V(abstractC7665f);
    }
}
