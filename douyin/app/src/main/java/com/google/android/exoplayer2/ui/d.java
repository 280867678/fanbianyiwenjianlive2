package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;

/* compiled from: DownloadNotificationUtil.java */
/* loaded from: classes.dex */
public final class d {
    @StringRes

    /* renamed from: a  reason: collision with root package name */
    private static final int f5489a = 0;

    private d() {
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.Notification a(android.content.Context r17, @androidx.annotation.DrawableRes int r18, java.lang.String r19, @androidx.annotation.Nullable android.app.PendingIntent r20, @androidx.annotation.Nullable java.lang.String r21, com.google.android.exoplayer2.offline.DownloadManager.TaskState[] r22) {
        /*
            r0 = r22
            int r1 = r0.length
            r2 = 1
            r3 = 0
            r4 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 1
            r10 = 0
        L_0x000d:
            if (r4 >= r1) goto L_0x003e
            r11 = r0[r4]
            int r12 = r11.f4998c
            if (r12 == r2) goto L_0x0019
            r13 = 2
            if (r12 == r13) goto L_0x0019
            goto L_0x003b
        L_0x0019:
            com.google.android.exoplayer2.offline.b r12 = r11.f4997b
            boolean r12 = r12.f5011d
            if (r12 == 0) goto L_0x0021
            r6 = 1
            goto L_0x003b
        L_0x0021:
            float r5 = r11.f4999d
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r12 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r12 == 0) goto L_0x002b
            float r7 = r7 + r5
            r9 = 0
        L_0x002b:
            long r11 = r11.e
            r13 = 0
            int r5 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r5 <= 0) goto L_0x0035
            r5 = 1
            goto L_0x0036
        L_0x0035:
            r5 = 0
        L_0x0036:
            r5 = r5 | r10
            int r8 = r8 + 1
            r10 = r5
            r5 = 1
        L_0x003b:
            int r4 = r4 + 1
            goto L_0x000d
        L_0x003e:
            if (r5 == 0) goto L_0x0045
            int r0 = com.google.android.exoplayer2.ui.R.string.exo_download_downloading
        L_0x0042:
            r16 = r0
            goto L_0x004c
        L_0x0045:
            if (r6 == 0) goto L_0x004a
            int r0 = com.google.android.exoplayer2.ui.R.string.exo_download_removing
            goto L_0x0042
        L_0x004a:
            r16 = 0
        L_0x004c:
            r11 = r17
            r12 = r18
            r13 = r19
            r14 = r20
            r15 = r21
            androidx.core.app.NotificationCompat$e r0 = a(r11, r12, r13, r14, r15, r16)
            if (r5 == 0) goto L_0x0066
            float r1 = (float) r8
            float r7 = r7 / r1
            int r1 = (int) r7
            if (r9 == 0) goto L_0x0064
            if (r10 == 0) goto L_0x0064
            goto L_0x0067
        L_0x0064:
            r4 = 0
            goto L_0x0068
        L_0x0066:
            r1 = 0
        L_0x0067:
            r4 = 1
        L_0x0068:
            r5 = 100
            r0.a(r5, r1, r4)
            r0.g(r2)
            r0.i(r3)
            android.app.Notification r0 = r0.a()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.d.a(android.content.Context, int, java.lang.String, android.app.PendingIntent, java.lang.String, com.google.android.exoplayer2.offline.DownloadManager$TaskState[]):android.app.Notification");
    }

    public static Notification b(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2) {
        return a(context, i, str, pendingIntent, str2, R.string.exo_download_failed).a();
    }

    public static Notification a(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2) {
        return a(context, i, str, pendingIntent, str2, R.string.exo_download_completed).a();
    }

    private static NotificationCompat.e a(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2, @StringRes int i2) {
        NotificationCompat.e g = new NotificationCompat.e(context, str).g(i);
        if (i2 != 0) {
            g.c((CharSequence) context.getResources().getString(i2));
        }
        if (pendingIntent != null) {
            g.a(pendingIntent);
        }
        if (str2 != null) {
            g.a(new NotificationCompat.c().a(str2));
        }
        return g;
    }
}
