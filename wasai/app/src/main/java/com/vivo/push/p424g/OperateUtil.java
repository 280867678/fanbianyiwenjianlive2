package com.vivo.push.p424g;

import cn.jiguang.internal.JConstants;
import com.vivo.push.p419b.BaseAppCommand;

/* renamed from: com.vivo.push.g.v */
/* loaded from: classes2.dex */
public final class OperateUtil {
    /* renamed from: a */
    public static int m5117a(BaseAppCommand aVar) {
        SharePreferenceManager b = SharePreferenceManager.m5224b();
        int h = aVar.m5061h();
        long currentTimeMillis = System.currentTimeMillis();
        int a = b.m5181a("com.vivo.push_preferences.operate." + h + "OPERATE_COUNT");
        long b2 = currentTimeMillis - b.m5174b("com.vivo.push_preferences.operate." + h + "START_TIME", 0L);
        if (b2 > JConstants.DAY || b2 < 0) {
            b.m5179a("com.vivo.push_preferences.operate." + h + "START_TIME", System.currentTimeMillis());
            b.m5180a("com.vivo.push_preferences.operate." + h + "OPERATE_COUNT", 1);
            return 0;
        } else if (a >= aVar.m5395a()) {
            return 1001;
        } else {
            b.m5180a("com.vivo.push_preferences.operate." + h + "OPERATE_COUNT", a + 1);
            return 0;
        }
    }
}
