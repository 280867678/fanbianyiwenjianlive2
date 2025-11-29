package com.lody.virtual.server.notification;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.widget.RemoteViews;
import com.lody.virtual.helper.utils.OSUtils;
import com.lody.virtual.helper.utils.Reflect;
import mirror.com.android.internal.R_Hide;

/* loaded from: classes2.dex */
public class NotificationFixer {
    public static final String TAG = NotificationCompat.TAG;
    public NotificationCompat mNotificationCompat;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class BitmapReflectionAction {
        public Bitmap bitmap;
        public String methodName;
        public int viewId;

        public BitmapReflectionAction(int i, String str, Bitmap bitmap) {
            this.viewId = i;
            this.methodName = str;
            this.bitmap = bitmap;
        }
    }

    public NotificationFixer(NotificationCompat notificationCompat) {
        this.mNotificationCompat = notificationCompat;
    }

    public static Bitmap drawableToBitMap(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    public static void fixNotificationIcon(Context context, Notification notification, Notification.Builder builder) {
        Bitmap drawableToBitMap;
        Bitmap drawableToBitMap2;
        if (Build.VERSION.SDK_INT < 23) {
            builder.setSmallIcon(notification.icon);
            builder.setLargeIcon(notification.largeIcon);
            return;
        }
        Icon smallIcon = notification.getSmallIcon();
        if (!(smallIcon == null || (drawableToBitMap2 = drawableToBitMap(smallIcon.loadDrawable(context))) == null)) {
            builder.setSmallIcon(Icon.createWithBitmap(drawableToBitMap2));
        }
        Icon largeIcon = notification.getLargeIcon();
        if (largeIcon != null && (drawableToBitMap = drawableToBitMap(largeIcon.loadDrawable(context))) != null) {
            builder.setLargeIcon(Icon.createWithBitmap(drawableToBitMap));
        }
    }

    @TargetApi(23)
    public void fixIcon(Icon icon, Context context, boolean z) {
        if (icon == null || mirror.android.graphics.drawable.Icon.mType.get(icon).intValue() != 2) {
            return;
        }
        if (z) {
            mirror.android.graphics.drawable.Icon.mObj1.set(icon, context.getResources());
            mirror.android.graphics.drawable.Icon.mString1.set(icon, context.getPackageName());
            return;
        }
        mirror.android.graphics.drawable.Icon.mObj1.set(icon, drawableToBitMap(icon.loadDrawable(context)));
        mirror.android.graphics.drawable.Icon.mString1.set(icon, null);
        mirror.android.graphics.drawable.Icon.mType.set(icon, 1);
    }

    public void fixIconImage(Resources resources, RemoteViews remoteViews, boolean z, Notification notification) {
        if (remoteViews != null && notification.icon != 0 && this.mNotificationCompat.isSystemLayout(remoteViews)) {
            try {
                int i = R_Hide.C5202id.icon.get();
                if (!z && notification.largeIcon == null) {
                    Drawable drawable = resources.getDrawable(notification.icon);
                    drawable.setLevel(notification.iconLevel);
                    Bitmap drawableToBitMap = drawableToBitMap(drawable);
                    remoteViews.setImageViewBitmap(i, drawableToBitMap);
                    if (OSUtils.getInstance().isEmui() && notification.largeIcon == null) {
                        notification.largeIcon = drawableToBitMap;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @TargetApi(21)
    public void fixNotificationRemoteViews(Context context, Notification notification) {
        Notification.Builder builder;
        try {
            builder = (Notification.Builder) Reflect.m8620on((Class<?>) Notification.Builder.class).create(context, notification).get();
        } catch (Exception unused) {
            builder = null;
        }
        if (builder != null) {
            Notification build = builder.build();
            if (notification.tickerView == null) {
                notification.tickerView = build.tickerView;
            }
            if (notification.contentView == null) {
                notification.contentView = build.contentView;
            }
            if (notification.bigContentView == null) {
                notification.bigContentView = build.bigContentView;
            }
            if (notification.headsUpContentView == null) {
                notification.headsUpContentView = build.headsUpContentView;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean fixRemoteViewActions(android.content.Context r19, boolean r20, android.widget.RemoteViews r21) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lody.virtual.server.notification.NotificationFixer.fixRemoteViewActions(android.content.Context, boolean, android.widget.RemoteViews):boolean");
    }
}
