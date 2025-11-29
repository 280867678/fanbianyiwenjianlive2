package com.huawei.hms.framework.network.grs.p326c;

import android.os.SystemClock;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.huawei.hms.framework.network.grs.c.d */
/* loaded from: classes.dex */
public class C3311d {

    /* renamed from: a */
    private static Map<String, C3312a> f15768a = new ConcurrentHashMap(16);

    /* renamed from: com.huawei.hms.framework.network.grs.c.d$a */
    /* loaded from: classes.dex */
    public static class C3312a {

        /* renamed from: a */
        private long f15769a;

        /* renamed from: b */
        private long f15770b;

        public C3312a(long j, long j2) {
            this.f15769a = j;
            this.f15770b = j2;
        }

        /* renamed from: a */
        public boolean m8803a() {
            return SystemClock.elapsedRealtime() - this.f15770b <= this.f15769a;
        }
    }

    /* renamed from: a */
    public static C3312a m8805a(String str) {
        Logger.m8954v("RequestUtil", "map size of get is before:" + f15768a.size());
        C3312a aVar = f15768a.get(str);
        Logger.m8954v("RequestUtil", "map size of get is after:" + f15768a.size());
        return aVar;
    }

    /* renamed from: a */
    public static void m8804a(String str, C3312a aVar) {
        Logger.m8954v("RequestUtil", "map size of put is before:" + f15768a.size());
        f15768a.put(str, aVar);
        Logger.m8954v("RequestUtil", "map size of put is after:" + f15768a.size());
    }
}
