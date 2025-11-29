package com.lody.virtual.server.notification;

import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.widget.RemoteViews;
import com.lody.virtual.client.core.VirtualCore;

/* loaded from: classes2.dex */
public class NotificationCompatCompatV14 extends NotificationCompat {
    public final RemoteViewsFixer mRemoteViewsFixer = new RemoteViewsFixer(this);

    private RemoteViewsFixer getRemoteViewsFixer() {
        return this.mRemoteViewsFixer;
    }

    @Override // com.lody.virtual.server.notification.NotificationCompat
    public boolean dealNotification(int i, Notification notification, String str) {
        RemoteViews remoteViews;
        RemoteViews remoteViews2;
        Context appContext = getAppContext(str);
        if (appContext == null) {
            return false;
        }
        if (VirtualCore.get().isOutsideInstalled(str)) {
            if (notification.icon != 0) {
                getNotificationFixer().fixIconImage(appContext.getResources(), notification.contentView, false, notification);
                if (Build.VERSION.SDK_INT >= 16) {
                    getNotificationFixer().fixIconImage(appContext.getResources(), notification.bigContentView, false, notification);
                }
                notification.icon = getHostContext().getApplicationInfo().icon;
            }
            return true;
        }
        RemoteViews remoteViews3 = notification.tickerView;
        if (remoteViews3 != null) {
            if (isSystemLayout(remoteViews3)) {
                getNotificationFixer().fixRemoteViewActions(appContext, false, notification.tickerView);
            } else {
                RemoteViewsFixer remoteViewsFixer = getRemoteViewsFixer();
                notification.tickerView = remoteViewsFixer.makeRemoteViews(i + ":tickerView", appContext, notification.tickerView, false, false);
            }
        }
        RemoteViews remoteViews4 = notification.contentView;
        if (remoteViews4 != null) {
            if (isSystemLayout(remoteViews4)) {
                getNotificationFixer().fixIconImage(appContext.getResources(), notification.contentView, getNotificationFixer().fixRemoteViewActions(appContext, false, notification.contentView), notification);
            } else {
                RemoteViewsFixer remoteViewsFixer2 = getRemoteViewsFixer();
                notification.contentView = remoteViewsFixer2.makeRemoteViews(i + ":contentView", appContext, notification.contentView, false, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 16 && (remoteViews2 = notification.bigContentView) != null) {
            if (isSystemLayout(remoteViews2)) {
                getNotificationFixer().fixRemoteViewActions(appContext, false, notification.bigContentView);
            } else {
                RemoteViewsFixer remoteViewsFixer3 = getRemoteViewsFixer();
                notification.bigContentView = remoteViewsFixer3.makeRemoteViews(i + ":bigContentView", appContext, notification.bigContentView, true, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 21 && (remoteViews = notification.headsUpContentView) != null) {
            if (isSystemLayout(remoteViews)) {
                getNotificationFixer().fixIconImage(appContext.getResources(), notification.contentView, getNotificationFixer().fixRemoteViewActions(appContext, false, notification.headsUpContentView), notification);
            } else {
                RemoteViewsFixer remoteViewsFixer4 = getRemoteViewsFixer();
                notification.headsUpContentView = remoteViewsFixer4.makeRemoteViews(i + ":headsUpContentView", appContext, notification.headsUpContentView, false, false);
            }
        }
        if (notification.icon != 0) {
            notification.icon = getHostContext().getApplicationInfo().icon;
        }
        return true;
    }

    public Context getAppContext(String str) {
        try {
            return getHostContext().createPackageContext(str, 3);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
