package com.p262mh.webappStart.util;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.app.NotificationManagerCompat;
import com.p262mh.webappStart.util.p265a.C8221a;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.socialize.net.dplus.C16398a;

/* renamed from: com.mh.webappStart.util.k */
/* loaded from: classes4.dex */
public class C8256k {

    /* renamed from: com.mh.webappStart.util.k$a */
    /* loaded from: classes4.dex */
    public interface AbstractC8259a {
        void onNext();
    }

    @AbstractC0213ak(m72228b = 19)
    /* renamed from: a */
    public static void m43327a(Context context, AbstractC8259a aVar) {
        if (!m43328a(context)) {
            m43326b(context);
        } else if (aVar != null) {
            aVar.onNext();
        }
    }

    @AbstractC0213ak(m72228b = 19)
    /* renamed from: a */
    public static boolean m43328a(Context context) {
        if (Build.VERSION.SDK_INT >= 19) {
            return NotificationManagerCompat.from(context).areNotificationsEnabled();
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m43324d(Context context) {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else if (Build.VERSION.SDK_INT >= 21) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
        } else {
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts(EnvConsts.PACKAGE_MANAGER_SRVNAME, context.getPackageName(), null));
        }
        intent.setFlags(C16398a.f51297ad);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m43326b(final Context context) {
        C8221a.m43407a(context, "检测到通知权限没有打开，可能会影响APP正常使用。前去设置一下？", new DialogInterface.OnClickListener() { // from class: com.mh.webappStart.util.k.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                C8256k.m43324d(context);
            }
        }, new DialogInterface.OnClickListener() { // from class: com.mh.webappStart.util.k.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }
}
