package com.google.android.exoplayer2.p200ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;

/* renamed from: com.google.android.exoplayer2.ui.d */
/* loaded from: classes.dex */
public final class DownloadNotificationUtil {
    @StringRes

    /* renamed from: a */
    private static final int f19972a = 0;

    private DownloadNotificationUtil() {
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.Notification m23264a(android.content.Context r17, @androidx.annotation.DrawableRes int r18, java.lang.String r19, @androidx.annotation.Nullable android.app.PendingIntent r20, @androidx.annotation.Nullable java.lang.String r21, com.google.android.exoplayer2.offline.DownloadManager.TaskState[] r22) {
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
            if (r4 >= r1) goto L_0x0042
            r11 = r0[r4]
            int r12 = r11.f17611h
            if (r12 == r2) goto L_0x001b
            int r12 = r11.f17611h
            r13 = 2
            if (r12 == r13) goto L_0x001b
            goto L_0x003f
        L_0x001b:
            com.google.android.exoplayer2.offline.b r12 = r11.f17610g
            boolean r12 = r12.f17652d
            if (r12 == 0) goto L_0x0023
            r6 = 1
            goto L_0x003f
        L_0x0023:
            float r5 = r11.f17612i
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 == 0) goto L_0x002f
            float r5 = r11.f17612i
            float r7 = r7 + r5
            r9 = 0
        L_0x002f:
            long r11 = r11.f17613j
            r13 = 0
            int r5 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r5 <= 0) goto L_0x0039
            r5 = 1
            goto L_0x003a
        L_0x0039:
            r5 = 0
        L_0x003a:
            r5 = r5 | r10
            int r8 = r8 + 1
            r10 = r5
            r5 = 1
        L_0x003f:
            int r4 = r4 + 1
            goto L_0x000d
        L_0x0042:
            if (r5 == 0) goto L_0x0049
            int r0 = com.google.android.exoplayer2.p200ui.C2824R.string.exo_download_downloading
        L_0x0046:
            r16 = r0
            goto L_0x0050
        L_0x0049:
            if (r6 == 0) goto L_0x004e
            int r0 = com.google.android.exoplayer2.p200ui.C2824R.string.exo_download_removing
            goto L_0x0046
        L_0x004e:
            r16 = 0
        L_0x0050:
            r11 = r17
            r12 = r18
            r13 = r19
            r14 = r20
            r15 = r21
            androidx.core.app.NotificationCompat$d r0 = m23265a(r11, r12, r13, r14, r15, r16)
            if (r5 == 0) goto L_0x006b
            float r1 = (float) r8
            float r7 = r7 / r1
            int r1 = (int) r7
            if (r9 == 0) goto L_0x0069
            if (r10 == 0) goto L_0x0069
            r4 = 1
            goto L_0x006d
        L_0x0069:
            r4 = 0
            goto L_0x006d
        L_0x006b:
            r1 = 0
            r4 = 1
        L_0x006d:
            r5 = 100
            r0.m40220a(r5, r1, r4)
            r0.m40175d(r2)
            r0.m40201a(r3)
            android.app.Notification r0 = r0.m40180d()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p200ui.DownloadNotificationUtil.m23264a(android.content.Context, int, java.lang.String, android.app.PendingIntent, java.lang.String, com.google.android.exoplayer2.offline.DownloadManager$TaskState[]):android.app.Notification");
    }

    /* renamed from: a */
    public static Notification m23266a(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2) {
        return m23265a(context, i, str, pendingIntent, str2, C2824R.string.exo_download_completed).m40180d();
    }

    /* renamed from: b */
    public static Notification m23263b(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2) {
        return m23265a(context, i, str, pendingIntent, str2, C2824R.string.exo_download_failed).m40180d();
    }

    /* renamed from: a */
    private static NotificationCompat.C0466d m23265a(Context context, @DrawableRes int i, String str, @Nullable PendingIntent pendingIntent, @Nullable String str2, @StringRes int i2) {
        NotificationCompat.C0466d a = new NotificationCompat.C0466d(context, str).m40223a(i);
        if (i2 != 0) {
            a.m40204a((CharSequence) context.getResources().getString(i2));
        }
        if (pendingIntent != null) {
            a.m40215a(pendingIntent);
        }
        if (str2 != null) {
            a.m40205a(new NotificationCompat.C0463b().m40243c(str2));
        }
        return a;
    }
}
