package com.efs.sdk.base.core.config.p306a;

import android.text.TextUtils;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p303a.C4122a;
import com.efs.sdk.base.core.p303a.C4124b;
import com.efs.sdk.base.core.p303a.C4126c;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p313b.C4201c;
import com.efs.sdk.base.core.util.p313b.C4202d;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* renamed from: com.efs.sdk.base.core.config.a.a */
/* loaded from: classes.dex */
public final class C4154a implements IConfigRefreshAction {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.efs.sdk.base.core.config.a.a$a */
    /* loaded from: classes.dex */
    public static class C4155a {

        /* renamed from: a */
        private static final C4154a f15388a = new C4154a();
    }

    /* renamed from: a */
    public static C4154a m13551a() {
        return C4155a.f15388a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
        r0 = "config request succ, config is:\n ".concat(java.lang.String.valueOf(r2));
     */
    @Override // com.efs.sdk.base.IConfigRefreshAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String refresh() {
        String concat;
        String str = "";
        if (NetworkUtil.isConnected(ControllerCenter.getGlobalEnvStruct().mAppContext)) {
            String m13542a = C4157c.m13547a().m13542a(true);
            C4126c m13595a = C4126c.m13595a();
            int i = 0;
            while (true) {
                if (i >= 3) {
                    break;
                }
                C4122a m13604a = C4122a.m13604a();
                String m13594b = m13595a.m13594b();
                String str2 = m13542a + "/apm_cc";
                if (m13604a.f15319a) {
                    Log.m13482i("efs.px.api", "get config from server, url is ".concat(String.valueOf(str2)));
                }
                HashMap hashMap = new HashMap(1);
                hashMap.put("wpk-header", m13594b);
                C4201c m13438a = new C4202d(str2).m13435a(hashMap).m13437a(C4124b.m13598a()).m13438a();
                m13438a.f15481a.f15478e = "get";
                HttpResponse m13460a = m13438a.m13460a();
                if (m13460a.succ) {
                    str = m13460a.data;
                    break;
                } else if (TextUtils.isEmpty(m13460a.getBizCode()) || !"1000".equals(m13460a.getBizCode())) {
                    break;
                } else {
                    i++;
                }
            }
            return str;
        }
        concat = "Config refresh fail, network is disconnected.";
        Log.m13482i("efs.config", concat);
        return str;
    }
}
