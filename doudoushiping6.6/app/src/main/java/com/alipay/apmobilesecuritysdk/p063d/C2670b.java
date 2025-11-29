package com.alipay.apmobilesecuritysdk.p063d;

import android.content.Context;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.alipay.apmobilesecuritysdk.p064e.C2681h;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.sdk.p078a.C2720b;
import com.umeng.p412qq.handler.QQConstant;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* loaded from: classes2.dex */
public final class C2670b {
    /* renamed from: a */
    public static synchronized Map<String, String> m67088a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C2670b.class) {
            hashMap = new HashMap();
            String a = C2688a.m67001a(map, "tid", "");
            String a2 = C2688a.m67001a(map, C2720b.f5366g, "");
            String a3 = C2688a.m67001a(map, TopicDb.COLUMN_NAME_USERID, "");
            String a4 = C2688a.m67001a(map, QQConstant.f50561i, "");
            String a5 = C2688a.m67001a(map, "appKeyClient", "");
            String a6 = C2688a.m67001a(map, "tmxSessionId", "");
            String f = C2681h.m67037f(context);
            String a7 = C2688a.m67001a(map, "sessionId", "");
            hashMap.put("AC1", a);
            hashMap.put("AC2", a2);
            hashMap.put("AC3", "");
            hashMap.put("AC4", f);
            hashMap.put("AC5", a3);
            hashMap.put("AC6", a6);
            hashMap.put("AC7", "");
            hashMap.put("AC8", a4);
            hashMap.put("AC9", a5);
            if (C2688a.m67000b(a7)) {
                hashMap.put("AC10", a7);
            }
        }
        return hashMap;
    }
}
