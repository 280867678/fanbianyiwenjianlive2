package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.huawei.hms.framework.network.grs.d */
/* loaded from: classes.dex */
public class C3314d {

    /* renamed from: a */
    private static Map<String, C3301c> f15772a = new ConcurrentHashMap(16);

    /* renamed from: b */
    private static final Object f15773b = new Object();

    /* renamed from: a */
    public static C3301c m8800a(GrsBaseInfo grsBaseInfo, Context context) {
        synchronized (f15773b) {
            int uniqueCode = grsBaseInfo.uniqueCode();
            Map<String, C3301c> map = f15772a;
            C3301c cVar = map.get(context.getPackageName() + uniqueCode);
            if (cVar == null) {
                C3301c cVar2 = new C3301c(context, grsBaseInfo);
                Map<String, C3301c> map2 = f15772a;
                map2.put(context.getPackageName() + uniqueCode, cVar2);
                return cVar2;
            } else if (cVar.m8837a((Object) new C3301c(grsBaseInfo))) {
                return cVar;
            } else {
                C3301c cVar3 = new C3301c(context, grsBaseInfo);
                Map<String, C3301c> map3 = f15772a;
                map3.put(context.getPackageName() + uniqueCode, cVar3);
                return cVar3;
            }
        }
    }
}
