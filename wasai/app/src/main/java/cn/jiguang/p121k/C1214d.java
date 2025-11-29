package cn.jiguang.p121k;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import cn.jiguang.common.app.entity.C1160a;
import cn.jiguang.p085ar.C0972a;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

/* renamed from: cn.jiguang.k.d */
/* loaded from: classes.dex */
public class C1214d extends C1211a {
    @TargetApi(22)
    /* renamed from: a */
    private HashMap<String, C1160a> m19272a(Context context) {
        C1160a aVar;
        HashMap<String, C1160a> hashMap = new HashMap<>();
        if (!m19270b(context)) {
            C0972a.m20678b("CollectByUsageStateManager", "no usage state permission");
            return hashMap;
        }
        C0972a.m20678b("CollectByUsageStateManager", "start collect active data by usage state");
        Calendar instance = Calendar.getInstance();
        long timeInMillis = instance.getTimeInMillis();
        instance.add(7, -2);
        long timeInMillis2 = instance.getTimeInMillis();
        System.currentTimeMillis();
        List<UsageStats> queryUsageStats = ((UsageStatsManager) context.getSystemService("usagestats")).queryUsageStats(4, timeInMillis2, timeInMillis);
        if (queryUsageStats != null && !queryUsageStats.isEmpty()) {
            for (UsageStats usageStats : queryUsageStats) {
                String packageName = usageStats.getPackageName();
                long lastTimeStamp = usageStats.getLastTimeStamp();
                if (!hashMap.containsKey(packageName) || (aVar = hashMap.get(packageName)) == null || aVar.f6016d.isEmpty() || aVar.f6016d.get(0).longValue() < lastTimeStamp) {
                    C1160a aVar2 = new C1160a();
                    aVar2.f6013a = packageName;
                    aVar2.f6014b = usageStats.getTotalTimeInForeground() / 1000;
                    aVar2.f6016d.add(Long.valueOf(lastTimeStamp));
                    aVar2.f6015c = 0;
                    hashMap.put(packageName, aVar2);
                }
            }
        }
        return hashMap;
    }

    @TargetApi(21)
    /* renamed from: b */
    private boolean m19270b(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            return ((AppOpsManager) context.getSystemService("appops")).checkOpNoThrow("android:get_usage_stats", applicationInfo.uid, applicationInfo.packageName) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // cn.jiguang.p121k.C1211a
    /* renamed from: a */
    public HashMap<String, C1160a> mo19271a(Context context, List<String> list) {
        return m19272a(context);
    }
}
