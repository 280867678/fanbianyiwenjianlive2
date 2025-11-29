package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.offline.Download;
import java.util.List;

/* loaded from: classes7.dex */
public final class DownloadNotificationHelper {
    private static final int NULL_STRING_ID = 0;
    private final NotificationCompat.Builder notificationBuilder;

    public DownloadNotificationHelper(Context context, String str) {
        this.notificationBuilder = new NotificationCompat.Builder(context.getApplicationContext(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Notification buildProgressNotification(Context context, int i, PendingIntent pendingIntent, String str, List<Download> list) {
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2 = true;
        float f = 0.0f;
        boolean z3 = false;
        boolean z4 = false;
        int i5 = 0;
        boolean z5 = true;
        boolean z6 = false;
        for (int i6 = 0; i6 < list.size(); i6++) {
            Download download = list.get(i6);
            if (download.state == 5) {
                z4 = true;
            } else if (download.state == 7 || download.state == 2) {
                float percentDownloaded = download.getPercentDownloaded();
                if (percentDownloaded != -1.0f) {
                    f += percentDownloaded;
                    z5 = false;
                }
                z6 |= download.getBytesDownloaded() > 0;
                i5++;
                z3 = true;
            }
        }
        if (z3) {
            i3 = R.string.exo_download_downloading;
        } else if (z4) {
            i3 = R.string.exo_download_removing;
        } else {
            i2 = 0;
            if (!z3) {
                int i7 = (int) (f / i5);
                if (!z5 || !z6) {
                    z2 = false;
                }
                z = z2;
                i4 = i7;
            } else {
                i4 = 0;
                z = true;
            }
            return buildNotification(context, i, pendingIntent, str, i2, 100, i4, z, true, false);
        }
        i2 = i3;
        if (!z3) {
        }
        return buildNotification(context, i, pendingIntent, str, i2, 100, i4, z, true, false);
    }

    public Notification buildDownloadCompletedNotification(Context context, int i, PendingIntent pendingIntent, String str) {
        return buildEndStateNotification(context, i, pendingIntent, str, R.string.exo_download_completed);
    }

    public Notification buildDownloadFailedNotification(Context context, int i, PendingIntent pendingIntent, String str) {
        return buildEndStateNotification(context, i, pendingIntent, str, R.string.exo_download_failed);
    }

    private Notification buildEndStateNotification(Context context, int i, PendingIntent pendingIntent, String str, int i2) {
        return buildNotification(context, i, pendingIntent, str, i2, 0, 0, false, false, true);
    }

    private Notification buildNotification(Context context, int i, PendingIntent pendingIntent, String str, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        this.notificationBuilder.setSmallIcon(i);
        NotificationCompat.BigTextStyle bigTextStyle = null;
        this.notificationBuilder.setContentTitle(i2 == 0 ? null : context.getResources().getString(i2));
        this.notificationBuilder.setContentIntent(pendingIntent);
        NotificationCompat.Builder builder = this.notificationBuilder;
        if (str != null) {
            bigTextStyle = new NotificationCompat.BigTextStyle().bigText(str);
        }
        builder.setStyle(bigTextStyle);
        this.notificationBuilder.setProgress(i3, i4, z);
        this.notificationBuilder.setOngoing(z2);
        this.notificationBuilder.setShowWhen(z3);
        return this.notificationBuilder.build();
    }
}
