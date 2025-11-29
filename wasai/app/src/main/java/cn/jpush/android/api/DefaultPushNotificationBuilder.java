package cn.jpush.android.api;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p166y.C1523a;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.p166y.C1535h;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DefaultPushNotificationBuilder implements PushNotificationBuilder {
    public static final int NOTI_STYLE_BIG_PICTURE = 3;
    public static final int NOTI_STYLE_BIG_TEXT = 1;
    public static final int NOTI_STYLE_INBOX = 2;
    private static final String TAG = "DefaultPushNotificationBuilder";
    protected Context context;
    private NotificationMessage notificationMessage;

    RemoteViews buildContentView(String str, String str2) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0150  */
    @Override // cn.jpush.android.api.PushNotificationBuilder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.app.Notification buildNotification(android.content.Context r4, cn.jpush.android.api.NotificationMessage r5) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.api.DefaultPushNotificationBuilder.buildNotification(android.content.Context, cn.jpush.android.api.NotificationMessage):android.app.Notification");
    }

    @Override // cn.jpush.android.api.PushNotificationBuilder
    public Notification buildNotification(Map<String, String> map) {
        String str;
        Context context = this.context;
        if (context == null) {
            Logger.m18388w(TAG, "Can't find valid context when build notification.");
            return null;
        }
        try {
            str = context.getApplicationInfo().loadLabel(this.context.getPackageManager()).toString();
        } catch (Throwable unused) {
            str = null;
        }
        String str2 = "";
        String str3 = "";
        String str4 = "";
        String str5 = "";
        String str6 = "";
        String str7 = "";
        if (map.containsKey(JPushInterface.EXTRA_MSG_ID)) {
            map.get(JPushInterface.EXTRA_MSG_ID);
        }
        if (map.containsKey(JPushInterface.EXTRA_ALERT)) {
            str2 = map.get(JPushInterface.EXTRA_ALERT);
        }
        if (TextUtils.isEmpty(str2)) {
            Logger.m18387ww(TAG, "No notification content to show. Give up.");
            return null;
        }
        if (map.containsKey(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON)) {
            map.get(JPushInterface.EXTRA_NOTIFICATION_SMALL_ICON);
        }
        if (map.containsKey(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON)) {
            str7 = map.get(JPushInterface.EXTRA_NOTIFICATION_LARGET_ICON);
        }
        if (map.containsKey(JPushInterface.EXTRA_NOTIFICATION_TITLE)) {
            str = map.get(JPushInterface.EXTRA_NOTIFICATION_TITLE);
        }
        if (map.containsKey(JPushInterface.EXTRA_BIG_TEXT)) {
            str3 = map.get(JPushInterface.EXTRA_BIG_TEXT);
        }
        if (map.containsKey(JPushInterface.EXTRA_INBOX)) {
            str4 = map.get(JPushInterface.EXTRA_INBOX);
        }
        int parseInt = map.containsKey(JPushInterface.EXTRA_NOTI_PRIORITY) ? Integer.parseInt(map.get(JPushInterface.EXTRA_NOTI_PRIORITY)) : 0;
        if (map.containsKey(JPushInterface.EXTRA_NOTI_CATEGORY)) {
            str5 = map.get(JPushInterface.EXTRA_NOTI_CATEGORY);
        }
        if (map.containsKey(JPushInterface.EXTRA_BIG_PIC_PATH)) {
            str6 = map.get(JPushInterface.EXTRA_BIG_PIC_PATH);
        }
        int parseInt2 = map.containsKey(JPushInterface.EXTRA_ALERT_TYPE) ? Integer.parseInt(map.get(JPushInterface.EXTRA_ALERT_TYPE)) : -1;
        int i = (parseInt2 < -1 || parseInt2 > 7) ? -1 : parseInt2;
        RemoteViews buildContentView = buildContentView(str2, str);
        if (Build.VERSION.SDK_INT >= 11) {
            Notification.Builder builder = new Notification.Builder(this.context);
            builder.setContentTitle(str).setContentText(str2).setTicker(str2);
            int a = C1535h.m17499a(this.context);
            if (a != 0) {
                Logger.m18397dd(TAG, "setSmallIcon with resId:" + a);
            } else {
                Logger.m18387ww(TAG, "not found small icon in your app,will setSmallIcon with android.R.color.transparent ");
                a = 17170445;
            }
            builder.setSmallIcon(a);
            Object c = C1526c.m17564c(this.context, str7);
            if (Build.VERSION.SDK_INT >= 23) {
                if (c instanceof Icon) {
                    builder.setLargeIcon((Icon) c);
                }
            } else if (c instanceof Bitmap) {
                builder.setLargeIcon((Bitmap) c);
            }
            if (Build.VERSION.SDK_INT >= 17) {
                builder.setShowWhen(true);
            }
            Context context2 = this.context;
            NotificationMessage notificationMessage = this.notificationMessage;
            C1523a.m17620a(context2, builder, notificationMessage != null ? notificationMessage.notificationChannelId : "", "", parseInt, i, (String) null);
            if (Build.VERSION.SDK_INT >= 16) {
                if (buildContentView == null) {
                    if (!TextUtils.isEmpty(str3)) {
                        Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
                        bigTextStyle.bigText(str3);
                        builder.setStyle(bigTextStyle);
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
                        try {
                            TreeMap treeMap = new TreeMap();
                            JSONObject jSONObject = new JSONObject(str4);
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                treeMap.put(next, jSONObject.optString(next));
                            }
                            for (String str8 : treeMap.values()) {
                                inboxStyle.addLine(str8);
                            }
                            inboxStyle.setSummaryText(" + " + jSONObject.length() + " new messages");
                        } catch (Throwable th) {
                            Logger.m18394ee(TAG, "Set inbox style error: " + th.getMessage());
                        }
                        builder.setStyle(inboxStyle);
                    }
                    if (!TextUtils.isEmpty(str6)) {
                        Logger.m18392i(TAG, "Set notification BPS with picture path:" + str6);
                        try {
                            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
                            bigPictureStyle.bigPicture(BitmapFactory.decodeFile(str6));
                            builder.setStyle(bigPictureStyle);
                        } catch (Throwable unused2) {
                            Logger.m18387ww(TAG, "Create big picture style failed.");
                        }
                    }
                }
                if (parseInt != 0) {
                    if (parseInt == 1) {
                        builder.setPriority(1);
                    } else {
                        int i2 = 2;
                        if (parseInt != 2) {
                            if (parseInt == -1) {
                                builder.setPriority(-1);
                            } else {
                                i2 = -2;
                                if (parseInt != -2) {
                                    builder.setPriority(0);
                                }
                            }
                        }
                        builder.setPriority(i2);
                    }
                }
                if (!TextUtils.isEmpty(str5) && Build.VERSION.SDK_INT >= 21) {
                    builder.setCategory(str5);
                }
            }
            if (buildContentView != null) {
                builder.setContent(buildContentView);
            } else {
                Logger.m18392i(TAG, " Use default notification view! ");
            }
            builder.setDefaults(i);
            return getNotification(builder);
        }
        Notification notification = new Notification(C1535h.m17499a(this.context), str2, System.currentTimeMillis());
        resetNotificationParams(notification);
        notification.defaults = i;
        if (buildContentView != null) {
            notification.contentView = buildContentView;
        } else {
            C1526c.m17604a(notification, this.context, str, str2, (PendingIntent) null);
        }
        return notification;
    }

    @Override // cn.jpush.android.api.PushNotificationBuilder
    public String getDeveloperArg0() {
        return null;
    }

    Notification getNotification(Notification.Builder builder) {
        try {
            return Build.VERSION.SDK_INT >= 16 ? builder.build() : builder.getNotification();
        } catch (Throwable th) {
            Logger.m18386ww(TAG, "Build notification error:", th);
            return null;
        }
    }

    void resetNotificationParams(Notification notification) {
    }

    public String toString() {
        return "";
    }
}
