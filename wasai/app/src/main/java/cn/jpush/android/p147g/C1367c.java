package cn.jpush.android.p147g;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import cn.jpush.android.p149i.C1386b;

/* renamed from: cn.jpush.android.g.c */
/* loaded from: classes.dex */
public final class C1367c {
    /* renamed from: a */
    public static boolean m18406a(Context context, String str) {
        ServiceInfo[] serviceInfoArr;
        try {
            serviceInfoArr = context.getPackageManager().getPackageInfo(str, 4).services;
        } catch (PackageManager.NameNotFoundException unused) {
            serviceInfoArr = null;
        }
        if (serviceInfoArr == null) {
            C1386b.m18315a("ConnectionFactory", "not found service by:" + str);
            return false;
        }
        for (int i = 0; i < serviceInfoArr.length; i++) {
            C1386b.m18315a("ConnectionFactory", "serviceInfos:" + serviceInfoArr[i].name);
            if ("cn.jpush.android.service.PushManagerService".equalsIgnoreCase(serviceInfoArr[i].name)) {
                return true;
            }
        }
        return false;
    }
}
