package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.support.annotation.DrawableRes;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.support.v4.app.NotificationCompat;
import com.google.android.exoplayer2.offline.DownloadManager;

public final class DownloadNotificationUtil {
    @StringRes
    private static final int NULL_STRING_ID = 0;

    private DownloadNotificationUtil() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006a  */
    public static Notification buildProgressNotification(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2, DownloadManager.TaskState[] taskStateArr) {
        int i2;
        boolean z;
        int i3;
        int i4;
        boolean z2 = false;
        boolean z3 = false;
        float f = 0.0f;
        int i5 = 0;
        boolean z4 = true;
        boolean z5 = false;
        for (DownloadManager.TaskState taskState : taskStateArr) {
            if (taskState.state == 1 || taskState.state == 2) {
                if (taskState.action.isRemoveAction) {
                    z3 = true;
                } else {
                    if (taskState.downloadPercentage != -1.0f) {
                        f += taskState.downloadPercentage;
                        z4 = false;
                    }
                    i5++;
                    z5 = (taskState.downloadedBytes > 0) | z5;
                    z2 = true;
                }
            }
        }
        if (z2) {
            i4 = R.string.exo_download_downloading;
        } else if (z3) {
            i4 = R.string.exo_download_removing;
        } else {
            i2 = 0;
            NotificationCompat.Builder newNotificationBuilder = newNotificationBuilder(context, i, str, pendingIntent, str2, i2);
            if (!z2) {
                i3 = (int) (f / ((float) i5));
                if (!z4 || !z5) {
                    z = false;
                    newNotificationBuilder.setProgress(100, i3, z);
                    newNotificationBuilder.setOngoing(true);
                    newNotificationBuilder.setShowWhen(false);
                    return newNotificationBuilder.build();
                }
            } else {
                i3 = 0;
            }
            z = true;
            newNotificationBuilder.setProgress(100, i3, z);
            newNotificationBuilder.setOngoing(true);
            newNotificationBuilder.setShowWhen(false);
            return newNotificationBuilder.build();
        }
        i2 = i4;
        NotificationCompat.Builder newNotificationBuilder2 = newNotificationBuilder(context, i, str, pendingIntent, str2, i2);
        if (!z2) {
        }
        z = true;
        newNotificationBuilder2.setProgress(100, i3, z);
        newNotificationBuilder2.setOngoing(true);
        newNotificationBuilder2.setShowWhen(false);
        return newNotificationBuilder2.build();
    }

    public static Notification buildDownloadCompletedNotification(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2) {
        return newNotificationBuilder(context, i, str, pendingIntent, str2, R.string.exo_download_completed).build();
    }

    public static Notification buildDownloadFailedNotification(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2) {
        return newNotificationBuilder(context, i, str, pendingIntent, str2, R.string.exo_download_failed).build();
    }

    private static NotificationCompat.Builder newNotificationBuilder(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2, @StringRes int i2) {
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(context, str).setSmallIcon(i);
        if (i2 != 0) {
            smallIcon.setContentTitle(context.getResources().getString(i2));
        }
        if (pendingIntent != null) {
            smallIcon.setContentIntent(pendingIntent);
        }
        if (str2 != null) {
            smallIcon.setStyle(new NotificationCompat.BigTextStyle().bigText(str2));
        }
        return smallIcon;
    }
}
