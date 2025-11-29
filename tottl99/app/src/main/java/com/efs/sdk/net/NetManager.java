package com.efs.sdk.net;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import java.util.Map;
import p448h.AbstractC7286d0;
import p448h.AbstractC7295f;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7533y;

/* loaded from: classes.dex */
public class NetManager {
    private static final String TAG = "OkHttpManager";
    private static NetConfigManager mNetConfigManager;
    private static EfsReporter mReporter;

    public static void get(String str, AbstractC7295f abstractC7295f) {
        new C7265a0.C7266a().mo25131g(OkHttpListener.get()).mo25126b(new OkHttpInterceptor()).mo25127c().mo25087a(new C7281c0.C7282a().mo25203i(str).mo25195a()).mo25235V(abstractC7295f);
    }

    public static NetConfigManager getNetConfigManager() {
        return mNetConfigManager;
    }

    public static EfsReporter getReporter() {
        return mReporter;
    }

    public static void init(Context context, EfsReporter efsReporter) {
        if (context == null || efsReporter == null) {
            Log.m17860e(TAG, "init net manager error! parameter is null!");
            return;
        }
        mReporter = efsReporter;
        mNetConfigManager = new NetConfigManager(context, efsReporter);
    }

    public static void post(String str, Map<String, Object> map, AbstractC7295f abstractC7295f) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : map.keySet()) {
            sb.append(str2);
            sb.append("=");
            sb.append(map.get(str2));
            sb.append("&");
        }
        new C7265a0.C7266a().mo25131g(OkHttpListener.get()).mo25126b(new OkHttpInterceptor()).mo25127c().mo25087a(new C7281c0.C7282a().mo25203i(str).mo25200f(AbstractC7286d0.m30859c(C7533y.m31966g("application/x-www-form-urlencoded"), sb.toString())).mo25195a()).mo25235V(abstractC7295f);
    }
}
