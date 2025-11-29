package com.google.android.exoplayer2.p217ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.app.NotificationCompat;

/* renamed from: com.google.android.exoplayer2.ui.d */
/* loaded from: classes4.dex */
public final class C6718d {
    @AbstractC0220ap

    /* renamed from: a */
    private static final int f22043a = 0;

    private C6718d() {
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.Notification m48157a(android.content.Context r17, @android.support.annotation.AbstractC0242p int r18, java.lang.String r19, @android.support.annotation.AbstractC0209ag android.app.PendingIntent r20, @android.support.annotation.AbstractC0209ag java.lang.String r21, com.google.android.exoplayer2.offline.C6314d.C6324c[] r22) {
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
        Ld:
            if (r4 >= r1) goto L42
            r11 = r0[r4]
            int r12 = r11.f19770h
            if (r12 == r2) goto L1b
            int r12 = r11.f19770h
            r13 = 2
            if (r12 == r13) goto L1b
            goto L3f
        L1b:
            com.google.android.exoplayer2.offline.b r12 = r11.f19769g
            boolean r12 = r12.f19713d
            if (r12 == 0) goto L23
            r6 = 1
            goto L3f
        L23:
            float r5 = r11.f19771i
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 == 0) goto L2f
            float r5 = r11.f19771i
            float r7 = r7 + r5
            r9 = 0
        L2f:
            long r11 = r11.f19772j
            r13 = 0
            int r5 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r5 <= 0) goto L39
            r5 = 1
            goto L3a
        L39:
            r5 = 0
        L3a:
            r5 = r5 | r10
            int r8 = r8 + 1
            r10 = r5
            r5 = 1
        L3f:
            int r4 = r4 + 1
            goto Ld
        L42:
            if (r5 == 0) goto L49
            int r0 = com.google.android.exoplayer2.p217ui.C6709R.string.exo_download_downloading
        L46:
            r16 = r0
            goto L50
        L49:
            if (r6 == 0) goto L4e
            int r0 = com.google.android.exoplayer2.p217ui.C6709R.string.exo_download_removing
            goto L46
        L4e:
            r16 = 0
        L50:
            r11 = r17
            r12 = r18
            r13 = r19
            r14 = r20
            r15 = r21
            android.support.v4.app.NotificationCompat$Builder r0 = m48158a(r11, r12, r13, r14, r15, r16)
            if (r5 == 0) goto L6a
            float r1 = (float) r8
            float r7 = r7 / r1
            int r1 = (int) r7
            if (r9 == 0) goto L68
            if (r10 == 0) goto L68
            goto L6b
        L68:
            r4 = 0
            goto L6c
        L6a:
            r1 = 0
        L6b:
            r4 = 1
        L6c:
            r5 = 100
            r0.setProgress(r5, r1, r4)
            r0.setOngoing(r2)
            r0.setShowWhen(r3)
            android.app.Notification r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p217ui.C6718d.m48157a(android.content.Context, int, java.lang.String, android.app.PendingIntent, java.lang.String, com.google.android.exoplayer2.offline.d$c[]):android.app.Notification");
    }

    /* renamed from: a */
    public static Notification m48159a(Context context, @AbstractC0242p int i, String str, @AbstractC0209ag PendingIntent pendingIntent, @AbstractC0209ag String str2) {
        return m48158a(context, i, str, pendingIntent, str2, C6709R.string.exo_download_completed).build();
    }

    /* renamed from: b */
    public static Notification m48156b(Context context, @AbstractC0242p int i, String str, @AbstractC0209ag PendingIntent pendingIntent, @AbstractC0209ag String str2) {
        return m48158a(context, i, str, pendingIntent, str2, C6709R.string.exo_download_failed).build();
    }

    /* renamed from: a */
    private static NotificationCompat.Builder m48158a(Context context, @AbstractC0242p int i, String str, @AbstractC0209ag PendingIntent pendingIntent, @AbstractC0209ag String str2, @AbstractC0220ap int i2) {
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
