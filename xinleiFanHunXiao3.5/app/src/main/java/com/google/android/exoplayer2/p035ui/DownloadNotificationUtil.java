package com.google.android.exoplayer2.p035ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.offline.DownloadManager;

/* renamed from: com.google.android.exoplayer2.ui.DownloadNotificationUtil */
/* loaded from: classes7.dex */
public final class DownloadNotificationUtil {
    @StringRes
    private static final int NULL_STRING_ID = 0;

    private DownloadNotificationUtil() {
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Notification buildProgressNotification(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2, DownloadManager.TaskState[] taskStateArr) {
        int i2;
        boolean z;
        int i3;
        boolean z2 = false;
        boolean z3 = false;
        float f = 0.0f;
        int i4 = 0;
        boolean z4 = true;
        boolean z5 = false;
        for (DownloadManager.TaskState taskState : taskStateArr) {
            int i5 = taskState.state;
            if (i5 == 1 || i5 == 2) {
                if (taskState.action.isRemoveAction) {
                    z3 = true;
                } else {
                    float f2 = taskState.downloadPercentage;
                    if (f2 != -1.0f) {
                        f += f2;
                        z4 = false;
                    }
                    z5 = (taskState.downloadedBytes > 0) | z5;
                    i4++;
                    z2 = true;
                }
            }
        }
        if (z2) {
            i2 = C2654R.string.exo_download_downloading;
        } else if (z3) {
            i2 = C2654R.string.exo_download_removing;
        } else {
            i2 = 0;
            NotificationCompat.Builder newNotificationBuilder = newNotificationBuilder(context, i, str, pendingIntent, str2, i2);
            if (!z2) {
                i3 = (int) (f / i4);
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
        return newNotificationBuilder(context, i, str, pendingIntent, str2, C2654R.string.exo_download_completed).build();
    }

    public static Notification buildDownloadFailedNotification(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2) {
        return newNotificationBuilder(context, i, str, pendingIntent, str2, C2654R.string.exo_download_failed).build();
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
