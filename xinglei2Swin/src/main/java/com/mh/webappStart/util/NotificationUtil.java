package com.mh.webappStart.util;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationManagerCompat;
import com.mh.webappStart.util.dialog.SystemDialogFactory;

public class NotificationUtil {

    public interface OnNextLitener {
        void onNext();
    }

    @RequiresApi(api = 19)
    public static void openNotificationSetting(Context context, OnNextLitener onNextLitener) {
        if (!isNotificationEnabled(context)) {
            showSettingDialog(context);
        } else if (onNextLitener != null) {
            onNextLitener.onNext();
        }
    }

    @RequiresApi(api = 19)
    public static boolean isNotificationEnabled(Context context) {
        if (VERSION.SDK_INT >= 19) {
            return NotificationManagerCompat.from(context).areNotificationsEnabled();
        }
        String str = "checkOpNoThrow";
        String str2 = "OP_POST_NOTIFICATION";
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        context = context.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        boolean z = false;
        try {
            if (((Integer) Class.forName(AppOpsManager.class.getName()).getMethod(str, new Class[]{Integer.TYPE, Integer.TYPE, String.class}).invoke(appOpsManager, new Object[]{Integer.valueOf(((Integer) r5.getDeclaredField(str2).get(Integer.class)).intValue()), Integer.valueOf(i), context})).intValue() == null) {
                z = true;
            }
            return z;
        } catch (Context context2) {
            context2.printStackTrace();
            return false;
        }
    }

    private static void gotoSet(Context context) {
        Intent intent = new Intent();
        int i = VERSION.SDK_INT;
        String str = "android.settings.APP_NOTIFICATION_SETTINGS";
        if (i >= 26) {
            intent.setAction(str);
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else if (i >= 21) {
            intent.setAction(str);
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
        } else {
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        }
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public static void showSettingDialog(final Context context) {
        SystemDialogFactory.getConfirmDialog(context, "检测到通知权限没有打开，可能会影响APP正常使用。前去设置一下？", new OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                NotificationUtil.gotoSet(context);
            }
        }, new OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }
}
