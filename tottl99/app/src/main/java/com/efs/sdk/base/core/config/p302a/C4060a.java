package com.efs.sdk.base.core.config.p302a;

import android.text.TextUtils;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p299a.C4028a;
import com.efs.sdk.base.core.p299a.C4030b;
import com.efs.sdk.base.core.p299a.C4032c;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p309b.C4107c;
import com.efs.sdk.base.core.util.p309b.C4108d;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* renamed from: com.efs.sdk.base.core.config.a.a */
/* loaded from: classes.dex */
public final class C4060a implements IConfigRefreshAction {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.efs.sdk.base.core.config.a.a$a */
    /* loaded from: classes.dex */
    public static class C4061a {

        /* renamed from: a */
        private static final C4060a f15204a = new C4060a();
    }

    /* renamed from: a */
    public static C4060a m17787a() {
        return C4061a.f15204a;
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
            String mo14465a = C4063c.m17791a().mo14465a(true);
            C4032c m17731a = C4032c.m17731a();
            int i = 0;
            while (true) {
                if (i >= 3) {
                    break;
                }
                C4028a m17721a = C4028a.m17721a();
                String mo14413b = m17731a.mo14413b();
                String str2 = mo14465a + "/apm_cc";
                if (m17721a.f15135a) {
                    Log.m17864i("efs.px.api", "get config from server, url is ".concat(String.valueOf(str2)));
                }
                HashMap hashMap = new HashMap(1);
                hashMap.put("wpk-header", mo14413b);
                C4107c mo14524a = new C4108d(str2).mo14527a(hashMap).mo14525a(C4030b.m17727a()).mo14524a();
                mo14524a.f15297a.f15294e = "get";
                HttpResponse mo14516a = mo14524a.mo14516a();
                if (mo14516a.succ) {
                    str = mo14516a.data;
                    break;
                } else if (TextUtils.isEmpty(mo14516a.getBizCode()) || !"1000".equals(mo14516a.getBizCode())) {
                    break;
                } else {
                    i++;
                }
            }
            return str;
        }
        concat = "Config refresh fail, network is disconnected.";
        Log.m17864i("efs.config", concat);
        return str;
    }
}
