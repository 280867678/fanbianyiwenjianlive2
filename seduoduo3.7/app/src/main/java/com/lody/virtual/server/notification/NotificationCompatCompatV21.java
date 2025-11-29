package com.lody.virtual.server.notification;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.lody.virtual.helper.utils.Reflect;
import com.lody.virtual.p369os.VEnvironment;

@TargetApi(21)
/* loaded from: classes2.dex */
public class NotificationCompatCompatV21 extends NotificationCompatCompatV14 {
    public static final String TAG = "NotificationCompatCompatV21";

    private void fixApplicationInfo(RemoteViews remoteViews, ApplicationInfo applicationInfo) {
        if (remoteViews != null) {
            mirror.android.widget.RemoteViews.mApplication.set(remoteViews, applicationInfo);
        }
    }

    private ApplicationInfo getApplicationInfo(Notification notification) {
        ApplicationInfo applicationInfo;
        ApplicationInfo applicationInfo2;
        ApplicationInfo applicationInfo3 = getApplicationInfo(notification.tickerView);
        if (applicationInfo3 != null) {
            return applicationInfo3;
        }
        ApplicationInfo applicationInfo4 = getApplicationInfo(notification.contentView);
        if (applicationInfo4 != null) {
            return applicationInfo4;
        }
        if (Build.VERSION.SDK_INT >= 16 && (applicationInfo2 = getApplicationInfo(notification.bigContentView)) != null) {
            return applicationInfo2;
        }
        if (Build.VERSION.SDK_INT < 21 || (applicationInfo = getApplicationInfo(notification.headsUpContentView)) == null) {
            return null;
        }
        return applicationInfo;
    }

    private boolean resolveRemoteViews(Context context, String str, Notification notification) {
        boolean z = false;
        if (notification == null) {
            return false;
        }
        String str2 = null;
        PackageInfo packageInfo = getPackageInfo(str);
        ApplicationInfo applicationInfo = getHostContext().getApplicationInfo();
        if (packageInfo != null) {
            str2 = packageInfo.applicationInfo.sourceDir;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = VEnvironment.getPackageResourcePath(str).getAbsolutePath();
        }
        getNotificationFixer().fixNotificationRemoteViews(context, notification);
        if (Build.VERSION.SDK_INT >= 23) {
            getNotificationFixer().fixIcon(notification.getSmallIcon(), context, packageInfo != null);
            NotificationFixer notificationFixer = getNotificationFixer();
            Icon largeIcon = notification.getLargeIcon();
            if (packageInfo != null) {
                z = true;
            }
            notificationFixer.fixIcon(largeIcon, context, z);
        } else {
            getNotificationFixer().fixIconImage(context.getResources(), notification.contentView, false, notification);
        }
        notification.icon = applicationInfo.icon;
        ApplicationInfo applicationInfo2 = new ApplicationInfo(applicationInfo);
        applicationInfo2.packageName = str;
        applicationInfo2.publicSourceDir = str2;
        applicationInfo2.sourceDir = str2;
        fixApplicationInfo(notification.tickerView, applicationInfo2);
        fixApplicationInfo(notification.contentView, applicationInfo2);
        fixApplicationInfo(notification.bigContentView, applicationInfo2);
        fixApplicationInfo(notification.headsUpContentView, applicationInfo2);
        Bundle bundle = (Bundle) Reflect.m8619on(notification).get("extras");
        if (bundle != null) {
            bundle.putParcelable(NotificationCompat.EXTRA_BUILDER_APPLICATION_INFO, applicationInfo2);
        }
        return true;
    }

    @Override // com.lody.virtual.server.notification.NotificationCompatCompatV14, com.lody.virtual.server.notification.NotificationCompat
    public boolean dealNotification(int i, Notification notification, String str) {
        Context appContext = getAppContext(str);
        return resolveRemoteViews(appContext, str, notification) || resolveRemoteViews(appContext, str, notification.publicVersion);
    }

    private ApplicationInfo getApplicationInfo(RemoteViews remoteViews) {
        if (remoteViews != null) {
            return mirror.android.widget.RemoteViews.mApplication.get(remoteViews);
        }
        return null;
    }
}
