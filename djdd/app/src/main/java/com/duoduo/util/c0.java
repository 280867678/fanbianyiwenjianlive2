package com.duoduo.util;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.media.e;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: NotificationUtils.java */
@SuppressLint({"NewApi"})
/* loaded from: classes.dex */
public class c0 {
    public static final int NOTIFICATION_ID = 79886;

    /* renamed from: a  reason: collision with root package name */
    private static String f4791a = "DJDDPlayPauseBtn";

    /* renamed from: b  reason: collision with root package name */
    private static String f4792b = "DJDDPreBtn";

    /* renamed from: c  reason: collision with root package name */
    private static String f4793c = "DJDDCloseBtn";

    /* renamed from: d  reason: collision with root package name */
    private static String f4794d = "DJDDNextBtn";

    /* renamed from: e  reason: collision with root package name */
    private static final String f4795e = "PLAY";

    /* renamed from: f  reason: collision with root package name */
    private static final String f4796f = "播放控制";

    /* renamed from: g  reason: collision with root package name */
    private static final String f4797g = "PUSH";

    /* renamed from: h  reason: collision with root package name */
    private static final String f4798h = "消息通知";

    /* renamed from: i  reason: collision with root package name */
    private static Notification f4799i;

    /* renamed from: j  reason: collision with root package name */
    private static BroadcastReceiver f4800j = new a();

    /* compiled from: NotificationUtils.java */
    /* loaded from: classes.dex */
    static class a extends BroadcastReceiver {
        a() {
        }

        /* renamed from: ًٌٌٌٍٍَُُُُّْْٜٟٕٖٟٜٕٛٗ٘ٛ٘ٗٔٔٙٗٞٗٞٚٔٚٚٛٞ  reason: not valid java name and contains not printable characters */
        private static String m3903(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 832));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31809));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14242));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌََُُّّْٕٜٕٕٖٟٖٖٟٟٕٖ٘ٙٓٚٞ٘٘٘ٛٗٛٞٝٔ٘ٞٝٔٛٓ  reason: not valid java name and contains not printable characters */
        private static int m3904(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 10148295;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action != null) {
                boolean equals = action.equals(c0.f4791a);
                String intern = m3903("̎簮㟖ﾖ̦簨㟁ﾞ̴簨㟍ﾑ").intern();
                if (equals) {
                    if (e.x().m() == null) {
                        n0.d(g.TIP_PLAYING_NONE);
                        return;
                    }
                    e.x().v();
                    if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                        o0.c(intern, intern, intern);
                    }
                } else if (action.equals(c0.f4794d)) {
                    e.x().s();
                    if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                        o0.c(intern, intern, intern);
                    }
                } else if (action.equals(c0.f4792b)) {
                    e.x().w();
                    if (k0.e(d.e.b.a.CUR_SONG_TYPE)) {
                        o0.c(intern, intern, intern);
                    }
                } else if (action.equals(c0.f4793c)) {
                    App.e().a();
                }
            }
        }
    }

    public static void e() {
        a(m3902("匚汫䨞ﾦ").intern(), m3902("㟧ङ⧸귉").intern(), 2);
        a(m3902("匚汲䨌ﾷ").intern(), m3902("㻂ై\uda45蠚").intern(), 3);
    }

    /* renamed from: ًًًٌٌٍٍَِِِّّْْٟٟٖٜٖٖٖٝٗٓٗٗٛٝ٘ٞٓٞ٘ٙٞٚٛ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m3901(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-949689156);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍُِّْْْْٟٖٜٕٜٜٟٟٕٗٝٔٚٙٔٝٗٙٛٔ٘ٝٓ  reason: not valid java name and contains not printable characters */
    private static String m3902(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21322));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27687));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19039));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(int i2, int i3) {
        NotificationManager notificationManager = (NotificationManager) App.d().getSystemService(m3902("匤汈䨫ﾖ匬汎䨼ﾞ匾汎䨰ﾑ").intern());
        if (notificationManager != null) {
            f4799i.contentView.setImageViewResource(i2, i3);
            f4799i.bigContentView.setImageViewResource(i2, i3);
            notificationManager.notify(NOTIFICATION_ID, f4799i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public static void b(String str, String str2) {
        NotificationManager notificationManager = (NotificationManager) App.d().getSystemService(m3902("匤汈䨫ﾖ匬汎䨼ﾞ匾汎䨰ﾑ").intern());
        if (notificationManager != null) {
            notificationManager.notify(NOTIFICATION_ID, a(str, str2));
        }
    }

    /* JADX WARN: Type inference failed for: r15v1, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.app.Notification a(java.lang.String r16, java.lang.String r17) {
        /*
            r0 = r16
            r1 = r17
            com.duoduo.dj.App r2 = com.duoduo.dj.App.d()
            a(r2)     // Catch: Exception -> 0x011b
            android.content.Intent r3 = new android.content.Intent     // Catch: Exception -> 0x011b
            java.lang.String r4 = com.duoduo.util.c0.f4791a     // Catch: Exception -> 0x011b
            r3.<init>(r4)     // Catch: Exception -> 0x011b
            android.content.Intent r4 = new android.content.Intent     // Catch: Exception -> 0x011b
            java.lang.String r5 = com.duoduo.util.c0.f4794d     // Catch: Exception -> 0x011b
            r4.<init>(r5)     // Catch: Exception -> 0x011b
            android.content.Intent r5 = new android.content.Intent     // Catch: Exception -> 0x011b
            java.lang.String r6 = com.duoduo.util.c0.f4793c     // Catch: Exception -> 0x011b
            r5.<init>(r6)     // Catch: Exception -> 0x011b
            r6 = 0
            android.app.PendingIntent r3 = android.app.PendingIntent.getBroadcast(r2, r6, r3, r6)     // Catch: Exception -> 0x011b
            android.app.PendingIntent r4 = android.app.PendingIntent.getBroadcast(r2, r6, r4, r6)     // Catch: Exception -> 0x011b
            android.app.PendingIntent r5 = android.app.PendingIntent.getBroadcast(r2, r6, r5, r6)     // Catch: Exception -> 0x011b
            android.content.Intent r7 = new android.content.Intent     // Catch: Exception -> 0x011b
            java.lang.String r8 = com.duoduo.util.c0.f4792b     // Catch: Exception -> 0x011b
            r7.<init>(r8)     // Catch: Exception -> 0x011b
            android.app.PendingIntent r7 = android.app.PendingIntent.getBroadcast(r2, r6, r7, r6)     // Catch: Exception -> 0x011b
            android.content.Intent r8 = new android.content.Intent     // Catch: Exception -> 0x011b
            java.lang.Class<com.duoduo.dj.RootActivity> r9 = com.duoduo.dj.RootActivity.class
            r8.<init>(r2, r9)     // Catch: Exception -> 0x011b
            android.widget.RemoteViews r9 = new android.widget.RemoteViews     // Catch: Exception -> 0x011b
            java.lang.String r10 = r2.getPackageName()     // Catch: Exception -> 0x011b
            r11 = -1011827632(0xffffffffc3b0bc50, float:-353.4712)
            int r11 = m3901(r11)     // Catch: Exception -> 0x011b
            r9.<init>(r10, r11)     // Catch: Exception -> 0x011b
            r10 = -1011564919(0xffffffffc3b4be89, float:-361.48856)
            int r10 = m3901(r10)     // Catch: Exception -> 0x011b
            android.graphics.Bitmap r10 = a(r2, r10)     // Catch: Exception -> 0x011b
            r11 = 2131296985(0x7f0902d9, float:1.8211902E38)
            r9.setOnClickPendingIntent(r11, r3)     // Catch: Exception -> 0x011b
            r12 = 2131296951(0x7f0902b7, float:1.8211833E38)
            r9.setOnClickPendingIntent(r12, r4)     // Catch: Exception -> 0x011b
            r13 = 2131296959(0x7f0902bf, float:1.821185E38)
            r9.setOnClickPendingIntent(r13, r5)     // Catch: Exception -> 0x011b
            boolean r14 = com.duoduo.util.k0.e(r16)     // Catch: Exception -> 0x011b
            r15 = 2131296957(0x7f0902bd, float:1.8211845E38)
            r6 = 2131296958(0x7f0902be, float:1.8211847E38)
            if (r14 != 0) goto L_0x007e
            r9.setTextViewText(r6, r0)     // Catch: Exception -> 0x011b
            r9.setTextViewText(r15, r1)     // Catch: Exception -> 0x011b
        L_0x007e:
            r14 = 2131296961(0x7f0902c1, float:1.8211853E38)
            if (r10 == 0) goto L_0x0086
            r9.setImageViewBitmap(r14, r10)     // Catch: Exception -> 0x011b
        L_0x0086:
            android.support.v4.app.NotificationCompat$Builder r14 = new android.support.v4.app.NotificationCompat$Builder     // Catch: Exception -> 0x011b
            com.duoduo.dj.App r15 = com.duoduo.dj.App.d()     // Catch: Exception -> 0x011b
            java.lang.String r6 = "匚汫䨞ﾦ"
            java.lang.String r6 = m3902(r6)     // Catch: Exception -> 0x011b
            java.lang.String r6 = r6.intern()     // Catch: Exception -> 0x011b
            r14.<init>(r15, r6)     // Catch: Exception -> 0x011b
            android.widget.RemoteViews r6 = new android.widget.RemoteViews     // Catch: Exception -> 0x011b
            java.lang.String r15 = r2.getPackageName()     // Catch: Exception -> 0x011b
            r13 = -1011827625(0xffffffffc3b0bc57, float:-353.4714)
            int r13 = m3901(r13)     // Catch: Exception -> 0x011b
            r6.<init>(r15, r13)     // Catch: Exception -> 0x011b
            r6.setOnClickPendingIntent(r11, r3)     // Catch: Exception -> 0x011b
            r6.setOnClickPendingIntent(r12, r4)     // Catch: Exception -> 0x011b
            r3 = 2131297008(0x7f0902f0, float:1.8211949E38)
            r6.setOnClickPendingIntent(r3, r7)     // Catch: Exception -> 0x011b
            r3 = 2131296959(0x7f0902bf, float:1.821185E38)
            r6.setOnClickPendingIntent(r3, r5)     // Catch: Exception -> 0x011b
            boolean r3 = com.duoduo.util.k0.e(r16)     // Catch: Exception -> 0x011b
            if (r3 != 0) goto L_0x00cd
            r3 = 2131296958(0x7f0902be, float:1.8211847E38)
            r6.setTextViewText(r3, r0)     // Catch: Exception -> 0x011b
            r3 = 2131296957(0x7f0902bd, float:1.8211845E38)
            r6.setTextViewText(r3, r1)     // Catch: Exception -> 0x011b
        L_0x00cd:
            if (r10 == 0) goto L_0x00d5
            r1 = 2131296961(0x7f0902c1, float:1.8211853E38)
            r6.setImageViewBitmap(r1, r10)     // Catch: Exception -> 0x011b
        L_0x00d5:
            android.support.v4.app.NotificationCompat$Builder r1 = r14.setCustomBigContentView(r6)     // Catch: Exception -> 0x011b
            android.support.v4.app.NotificationCompat$Builder r1 = r1.setCustomContentView(r9)     // Catch: Exception -> 0x011b
            r3 = -1011565349(0xffffffffc3b4bcdb, float:-361.47543)
            int r3 = m3901(r3)     // Catch: Exception -> 0x011b
            android.support.v4.app.NotificationCompat$Builder r1 = r1.setSmallIcon(r3)     // Catch: Exception -> 0x011b
            r3 = 1
            android.support.v4.app.NotificationCompat$Builder r1 = r1.setVisibility(r3)     // Catch: Exception -> 0x011b
            java.lang.String r3 = "匮汍䨀ﾏ匦汆䨦"
            java.lang.String r3 = m3902(r3)     // Catch: Exception -> 0x011b
            java.lang.String r3 = r3.intern()     // Catch: Exception -> 0x011b
            android.support.v4.app.NotificationCompat$Builder r1 = r1.setGroup(r3)     // Catch: Exception -> 0x011b
            java.lang.String r3 = com.duoduo.util.g.APP_NAME     // Catch: Exception -> 0x011b
            android.support.v4.app.NotificationCompat$Builder r1 = r1.setTicker(r3)     // Catch: Exception -> 0x011b
            android.app.Notification r1 = r1.build()     // Catch: Exception -> 0x011b
            com.duoduo.util.c0.f4799i = r1     // Catch: Exception -> 0x011b
            android.app.Notification r1 = com.duoduo.util.c0.f4799i     // Catch: Exception -> 0x011b
            r3 = 32
            r1.flags = r3     // Catch: Exception -> 0x011b
            r1 = 134217728(0x8000000, float:3.85186E-34)
            android.app.Notification r3 = com.duoduo.util.c0.f4799i     // Catch: Exception -> 0x011b
            r4 = 0
            android.app.PendingIntent r1 = android.app.PendingIntent.getActivity(r2, r4, r8, r1)     // Catch: Exception -> 0x011b
            r3.contentIntent = r1     // Catch: Exception -> 0x011b
            android.app.Notification r0 = com.duoduo.util.c0.f4799i     // Catch: Exception -> 0x011b
            return r0
        L_0x011b:
            android.app.Notification r0 = a(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.c0.a(java.lang.String, java.lang.String):android.app.Notification");
    }

    private static Bitmap b(Resources resources, int i2) {
        return BitmapFactory.decodeResource(resources, i2);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Application, com.duoduo.dj.App] */
    private static void a(String str, String str2, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, i2);
            NotificationManager notificationManager = (NotificationManager) App.d().getSystemService(m3902("匤汈䨫ﾖ匬汎䨼ﾞ匾汎䨰ﾑ").intern());
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
    }

    private static Notification a(Context context, String str) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context);
        builder.setSmallIcon(m3901(-1011565349));
        builder.setContentTitle(g.APP_NAME);
        builder.setOngoing(true);
        if (!k0.e(str)) {
            builder.setContentText(str);
            builder.setTicker(k0.b(m3901(-1011630771)) + str);
        }
        Resources resources = context.getResources();
        int i2 = m3901(-1011564919);
        if (a(resources, i2) != null) {
            builder.setLargeIcon(BitmapFactory.decodeResource(context.getResources(), i2));
        }
        builder.setContentIntent(PendingIntent.getActivity(context, 0, new Intent(context, RootActivity.class), 134217728));
        return builder.build();
    }

    private static Bitmap a(Context context, int i2) {
        return BitmapFactory.decodeResource(context.getResources(), i2);
    }

    private static void a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f4791a);
        intentFilter.addAction(f4794d);
        intentFilter.addAction(f4792b);
        intentFilter.addAction(f4793c);
        context.registerReceiver(f4800j, intentFilter);
    }

    private static Bitmap a(Resources resources, int i2) {
        try {
            return b(resources, i2);
        } catch (OutOfMemoryError unused) {
            System.gc();
            try {
                return b(resources, i2);
            } catch (OutOfMemoryError unused2) {
                return null;
            }
        }
    }
}
