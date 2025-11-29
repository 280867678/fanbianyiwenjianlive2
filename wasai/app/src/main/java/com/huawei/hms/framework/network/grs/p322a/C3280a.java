package com.huawei.hms.framework.network.grs.p322a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.C3277a;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p323b.C3293d;
import com.huawei.hms.framework.network.grs.p323b.C3298h;
import com.huawei.hms.framework.network.grs.p326c.C3313e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.huawei.hms.framework.network.grs.a.a */
/* loaded from: classes.dex */
public class C3280a {

    /* renamed from: a */
    private static final String f15661a = "a";

    /* renamed from: b */
    private Map<String, Map<String, Map<String, String>>> f15662b = new ConcurrentHashMap(16);

    /* renamed from: c */
    private Map<String, Long> f15663c = new ConcurrentHashMap(16);

    /* renamed from: d */
    private C3282c f15664d;

    /* renamed from: e */
    private C3298h f15665e;

    public C3280a(C3282c cVar, C3298h hVar) {
        this.f15664d = cVar;
        this.f15665e = hVar;
        this.f15665e.m8850a(this);
    }

    /* renamed from: a */
    private void m8935a(GrsBaseInfo grsBaseInfo, C3281b bVar, Context context, String str) {
        Long l = this.f15663c.get(grsBaseInfo.getGrsParasKey(false, true, context));
        if (C3313e.m8802a(l)) {
            bVar.m8928a(2);
            return;
        }
        if (C3313e.m8801a(l, 300000L)) {
            this.f15665e.m8852a(grsBaseInfo, context, null, str);
        }
        bVar.m8928a(1);
    }

    /* renamed from: a */
    private void m8933a(GrsBaseInfo grsBaseInfo, String str, Context context) {
        if (C3313e.m8801a(this.f15663c.get(str), 300000L)) {
            this.f15665e.m8852a(grsBaseInfo, context, null, null);
        }
    }

    /* renamed from: a */
    public String m8931a(GrsBaseInfo grsBaseInfo, String str, String str2, C3281b bVar, Context context) {
        Map<String, String> a = m8932a(grsBaseInfo, str, bVar, context);
        if (a == null) {
            return null;
        }
        return a.get(str2);
    }

    /* renamed from: a */
    public Map<String, String> m8932a(GrsBaseInfo grsBaseInfo, String str, C3281b bVar, Context context) {
        Map<String, Map<String, String>> map = this.f15662b.get(grsBaseInfo.getGrsParasKey(false, true, context));
        if (map == null || map.isEmpty()) {
            return new HashMap();
        }
        m8935a(grsBaseInfo, bVar, context, str);
        return map.get(str);
    }

    /* renamed from: a */
    public void m8936a(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        String a = this.f15664d.m8924a(grsParasKey, "");
        C3282c cVar = this.f15664d;
        String a2 = cVar.m8924a(grsParasKey + "time", "0");
        long j = 0;
        if (!TextUtils.isEmpty(a2) && a2.matches("\\d+")) {
            try {
                j = Long.parseLong(a2);
            } catch (NumberFormatException e) {
                Logger.m8951w(f15661a, "convert urlParamKey from String to Long catch NumberFormatException.", e);
            }
        }
        this.f15662b.put(grsParasKey, C3277a.m8947a(a));
        this.f15663c.put(grsParasKey, Long.valueOf(j));
        m8933a(grsBaseInfo, grsParasKey, context);
    }

    /* renamed from: a */
    public void m8934a(GrsBaseInfo grsBaseInfo, C3293d dVar, Context context) {
        if (dVar.m8870f() == 2) {
            Logger.m8952w(f15661a, "update cache from server failed");
            return;
        }
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        this.f15664d.m8922b(grsParasKey, dVar.m8878c());
        C3282c cVar = this.f15664d;
        cVar.m8922b(grsParasKey + "time", dVar.m8874d());
        this.f15662b.put(grsParasKey, C3277a.m8947a(dVar.m8878c()));
        this.f15663c.put(grsParasKey, Long.valueOf(Long.parseLong(dVar.m8874d())));
    }

    /* renamed from: b */
    public void m8930b(GrsBaseInfo grsBaseInfo, Context context) {
        String grsParasKey = grsBaseInfo.getGrsParasKey(false, true, context);
        C3282c cVar = this.f15664d;
        cVar.m8922b(grsParasKey + "time", "0");
        Map<String, Long> map = this.f15663c;
        map.remove(grsParasKey + "time");
        this.f15662b.remove(grsParasKey);
        this.f15665e.m8846a(grsParasKey);
    }
}
