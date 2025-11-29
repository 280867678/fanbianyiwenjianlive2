package com.efs.sdk.base.core.config.p301a;

import android.text.TextUtils;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p298a.C4049a;
import com.efs.sdk.base.core.p298a.C4051b;
import com.efs.sdk.base.core.p298a.C4053c;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p308b.C4128c;
import com.efs.sdk.base.core.util.p308b.C4129d;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* renamed from: com.efs.sdk.base.core.config.a.a */
/* loaded from: classes.dex */
public final class C4081a implements IConfigRefreshAction {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.efs.sdk.base.core.config.a.a$a */
    /* loaded from: classes.dex */
    public static class C4082a {

        /* renamed from: a */
        private static final C4081a f15215a = new C4081a();
    }

    /* renamed from: a */
    public static C4081a m12640a() {
        return C4082a.f15215a;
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
            String m12631a = C4084c.m12636a().m12631a(true);
            C4053c m12684a = C4053c.m12684a();
            int i = 0;
            while (true) {
                if (i >= 3) {
                    break;
                }
                C4049a m12693a = C4049a.m12693a();
                String m12683b = m12684a.m12683b();
                String str2 = m12631a + "/apm_cc";
                if (m12693a.f15146a) {
                    Log.m12571i("efs.px.api", "get config from server, url is ".concat(String.valueOf(str2)));
                }
                HashMap hashMap = new HashMap(1);
                hashMap.put("wpk-header", m12683b);
                C4128c m12527a = new C4129d(str2).m12524a(hashMap).m12526a(C4051b.m12687a()).m12527a();
                m12527a.f15308a.f15305e = "get";
                HttpResponse m12549a = m12527a.m12549a();
                if (m12549a.succ) {
                    str = m12549a.data;
                    break;
                } else if (TextUtils.isEmpty(m12549a.getBizCode()) || !"1000".equals(m12549a.getBizCode())) {
                    break;
                } else {
                    i++;
                }
            }
            return str;
        }
        concat = "Config refresh fail, network is disconnected.";
        Log.m12571i("efs.config", concat);
        return str;
    }
}
