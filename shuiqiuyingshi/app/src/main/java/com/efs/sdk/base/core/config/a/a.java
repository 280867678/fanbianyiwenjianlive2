package com.efs.sdk.base.core.config.a;

import android.text.TextUtils;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class a implements IConfigRefreshAction {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.efs.sdk.base.core.config.a.a$a */
    /* loaded from: classes7.dex */
    public static class C0030a {

        /* renamed from: a */
        private static final a f1191a = new a();
    }

    public static a a() {
        return C0030a.f1191a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a1, code lost:
        com.efs.sdk.base.core.util.Log.i("efs.config", "config request succ, config is:\n ".concat(java.lang.String.valueOf(r2)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ae, code lost:
        return r2;
     */
    @Override // com.efs.sdk.base.IConfigRefreshAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String refresh() {
        String str = "";
        if (!NetworkUtil.isConnected(ControllerCenter.getGlobalEnvStruct().mAppContext)) {
            Log.i("efs.config", "Config refresh fail, network is disconnected.");
            return str;
        }
        String a2 = c.a().a(true);
        com.efs.sdk.base.core.a.c a3 = com.efs.sdk.base.core.a.c.a();
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            com.efs.sdk.base.core.a.a a4 = com.efs.sdk.base.core.a.a.a();
            String b2 = a3.b();
            String str2 = a2 + "/apm_cc";
            if (a4.f1159a) {
                Log.i("efs.px.api", "get config from server, url is ".concat(String.valueOf(str2)));
            }
            HashMap hashMap = new HashMap(1);
            hashMap.put("wpk-header", b2);
            com.efs.sdk.base.core.util.a.c a5 = new com.efs.sdk.base.core.util.a.d(str2).a(hashMap).a(com.efs.sdk.base.core.a.b.a()).a();
            a5.f1239a.e = "get";
            HttpResponse a6 = a5.a();
            if (a6.succ) {
                str = a6.data;
                break;
            } else if (TextUtils.isEmpty(a6.getBizCode()) || !"1000".equals(a6.getBizCode())) {
                break;
            } else {
                i++;
            }
        }
        return str;
    }
}
