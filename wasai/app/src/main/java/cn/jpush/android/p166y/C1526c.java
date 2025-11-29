package cn.jpush.android.p166y;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.api.PushNotificationBuilder;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.C1371a;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.C1384i;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p141ad.C1322b;
import cn.jpush.android.p141ad.C1324c;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p162ui.PopWinActivity;
import cn.jpush.android.p162ui.PushActivity;
import cn.jpush.android.p165x.C1522a;
import cn.jpush.android.p166y.C1523a;
import cn.jpush.android.p166y.C1531f;
import cn.jpush.android.service.JNotifyActivity;
import cn.jpush.android.service.JPushMessageReceiver;
import com.p416ut.device.AidConstants;
import com.tencent.open.SocialConstants;
import com.wasai.apk.socket.ConnectManager;
import java.io.File;
import java.util.Calendar;
import java.util.Random;
import java.util.UUID;
import java.util.zip.Adler32;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.y.c */
/* loaded from: classes.dex */
public class C1526c {

    /* renamed from: a */
    private static Boolean f7319a;

    /* renamed from: cn.jpush.android.y.c$a */
    /* loaded from: classes.dex */
    static class C1528a extends AbstractRunnableC1327e {

        /* renamed from: a */
        private Context f7320a;

        /* renamed from: b */
        private C1356d f7321b;

        public C1528a(Context context, C1356d dVar) {
            this.f7320a = context;
            this.f7321b = dVar;
            this.f6526f = "NotificationHelper#NotifyAction";
        }

        /* renamed from: a */
        public static void m17532a(Context context, C1356d dVar) {
            C1526c.m17534q(context, dVar);
            if (dVar.f6641Y == 0 || dVar.f6641Y == 4) {
                C1374c.m18377a(dVar.f6711c, 995, context);
                C1526c.m17573b(context, dVar);
                return;
            }
            C1526c.m17535p(context, dVar);
        }

        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
        /* renamed from: a */
        public void mo17533a() {
            try {
                long b = C1322b.m18620b(this.f7321b.f6686aq);
                long b2 = C1322b.m18620b(this.f7321b.f6687ar);
                if (b <= 0 || b != b2) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = (b2 > 0L ? 1 : (b2 == 0L ? 0 : -1));
                    if (i > 0) {
                        if (b2 < b) {
                            Logger.m18396e("NotificationHelper", "illegal argument, endTime earlier than beginTime");
                            return;
                        } else if (b2 < currentTimeMillis) {
                            Logger.m18388w("NotificationHelper", this.f7321b.f6711c + " already end");
                            C1374c.m18377a(this.f7321b.f6711c, 1034, this.f7320a);
                            return;
                        }
                    }
                    if (b >= currentTimeMillis) {
                        C1531f.m17515a().m17513a(this.f7320a, new C1531f.C1533a(b, this.f7321b));
                        C1374c.m18377a(this.f7321b.f6711c, 1035, this.f7320a);
                    } else if (!C1526c.m17539l(this.f7320a, this.f7321b)) {
                        m17532a(this.f7320a, this.f7321b);
                        if (i > 0) {
                            C1531f.m17515a().m17513a(this.f7320a, new C1531f.C1533a(b2, C1526c.m17580a(this.f7321b)));
                        }
                    }
                } else {
                    Logger.m18387ww("NotificationHelper", "the beginTime == endTime,not deal this notification");
                }
            } catch (Throwable th) {
                Logger.m18388w("NotificationHelper", "run NotifyAction failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    private static int m17607a(int i) {
        switch (i) {
            case 0:
            default:
                return 1;
            case 1:
                return 16;
            case 2:
                return 32;
        }
    }

    /* renamed from: a */
    public static int m17580a(C1356d dVar) {
        return m17578a(TextUtils.isEmpty(dVar.f6715g) ? dVar.f6711c : dVar.f6715g, 0);
    }

    /* renamed from: a */
    public static int m17578a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            Logger.m18398d("NotificationHelper", "action:getNotificationID - empty messageId");
            return 0;
        }
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            Logger.m18388w("NotificationHelper", "Ths msgId is not a integer");
            Adler32 adler32 = new Adler32();
            adler32.update(str.getBytes());
            int value = (int) adler32.getValue();
            return value < 0 ? Math.abs(value) : value;
        }
    }

    /* renamed from: a */
    static Notification m17606a(Notification.Builder builder) {
        try {
            return Build.VERSION.SDK_INT >= 16 ? builder.build() : builder.getNotification();
        } catch (Throwable th) {
            Logger.m18387ww("NotificationHelper", "Build notification error:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01de  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.app.Notification m17591a(android.content.Context r7, cn.jpush.android.p144d.C1356d r8, android.widget.RemoteViews r9, boolean r10, cn.jpush.android.p166y.C1529d r11, cn.jpush.android.p166y.C1529d r12) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17591a(android.content.Context, cn.jpush.android.d.d, android.widget.RemoteViews, boolean, cn.jpush.android.y.d, cn.jpush.android.y.d):android.app.Notification");
    }

    /* renamed from: a */
    public static Intent m17586a(Context context, String str, C1356d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, PushActivity.class);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.m18420c());
        }
        if (!C1320a.m18633l(context) && Build.VERSION.SDK_INT >= 11) {
            intent.addFlags(32768);
        }
        return intent;
    }

    @TargetApi(23)
    /* renamed from: a */
    private static Icon m17579a(String str) {
        try {
            if (new File(str).exists()) {
                return Icon.createWithFilePath(str);
            }
            Logger.m18388w("NotificationHelper", "icon file doesn't exist, path=" + str);
            return null;
        } catch (Throwable th) {
            Logger.m18388w("NotificationHelper", "createIcon err:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static Uri m17588a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (context.getResources().getIdentifier(str, "raw", context.getPackageName()) != 0) {
                Uri parse = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
                StringBuilder sb = new StringBuilder();
                sb.append("found sound uri=");
                sb.append(parse);
                Logger.m18398d("NotificationHelper", sb.toString());
                return parse;
            }
            Logger.m18398d("NotificationHelper", "not found sound=" + str);
            return null;
        } catch (Throwable th) {
            Logger.m18388w("NotificationHelper", "find sound e:" + th);
            return null;
        }
    }

    /* renamed from: a */
    private static PushNotificationBuilder m17593a(Context context, NotificationMessage notificationMessage) {
        try {
            Class<?> cls = Class.forName("cn.jpush.android.support.JPushSupport");
            return (PushNotificationBuilder) cls.getDeclaredMethod("getNotificationBuilder", Context.class, NotificationMessage.class).invoke(cls, context, notificationMessage);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static C1356d m17594a(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("msg_data");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return C1356d.m18428a(stringExtra);
    }

    @TargetApi(11)
    /* renamed from: a */
    public static C1529d m17587a(Context context, String str, int i) {
        C1529d dVar = new C1529d();
        Object b = m17571b(context, str, i);
        if (b == null) {
            dVar.m17524c(973);
            return dVar;
        }
        if (Build.VERSION.SDK_INT >= 23 && (b instanceof Icon)) {
            dVar.m17530a(102);
            dVar.m17528a(b);
        } else if (b instanceof Bitmap) {
            dVar.m17530a(100);
            dVar.m17529a((Bitmap) b);
        } else {
            dVar.m17524c(973);
            return dVar;
        }
        return dVar;
    }

    @TargetApi(11)
    /* renamed from: a */
    public static C1529d m17581a(Context context, String str, String str2, String str3, String str4, String str5) {
        Icon a;
        C1529d dVar = new C1529d();
        String str6 = "";
        int i = 0;
        try {
            if (TextUtils.isEmpty(str)) {
                Logger.m18398d("NotificationHelper", "source is empty,need not diy small icon");
            } else if (!TextUtils.isEmpty(str3)) {
                if (C1320a.m18649c(str3)) {
                    str6 = m17556d(JPushConstants.mApplicationContext, str3, 307200);
                } else {
                    i = JPushConstants.mApplicationContext.getResources().getIdentifier(str3, "drawable", JPushConstants.mApplicationContext.getPackageName());
                }
            }
        } catch (Throwable th) {
            Logger.m18398d("NotificationHelper", "load small icon failed:" + th.getMessage());
        }
        if (!TextUtils.isEmpty(str6)) {
            Bitmap bitmap = null;
            try {
                if (C1324c.m18613a(str6)) {
                    bitmap = BitmapFactory.decodeFile(str6);
                }
                if (bitmap != null) {
                    Logger.m18398d("NotificationHelper", "set small icon with path bitmap:" + bitmap);
                    dVar.m17530a(100);
                    dVar.m17529a(bitmap);
                    return dVar;
                }
                Logger.m18398d("NotificationHelper", "not set small icon by bitmap");
                if (Build.VERSION.SDK_INT >= 23 && (a = m17579a(str6)) != null) {
                    Logger.m18398d("NotificationHelper", "set small icon success by path:" + str6);
                    dVar.m17530a(102);
                    dVar.m17528a(a);
                    return dVar;
                }
            } catch (Throwable unused) {
                Logger.m18388w("NotificationHelper", "resource not found with sdcard path");
            }
        }
        if (i != 0) {
            dVar.m17530a(101);
            dVar.m17526b(i);
            Logger.m18398d("NotificationHelper", "set small icon success by resId:" + i + ",resName:" + str3);
            return dVar;
        } else if (TextUtils.isEmpty(str2) || str2.equals(context.getPackageName())) {
            int a2 = C1535h.m17499a(context);
            if (a2 != 0) {
                dVar.m17530a(101);
                dVar.m17526b(a2);
                Logger.m18398d("NotificationHelper", "set small icon success by mine icon resId:" + a2);
                return dVar;
            }
            dVar.m17524c(972);
            return dVar;
        } else {
            try {
                if (!C1320a.m18669a(context, str2, str5)) {
                    Logger.m18388w("NotificationHelper", "targetApp ：" + str2 + " is not install,will give up notify the msg");
                    dVar.m17524c(993);
                    return dVar;
                }
                Bitmap d = m17557d(context, str2);
                if (d == null) {
                    Logger.m18388w("NotificationHelper", "not found targetApp small icon bitmap,will give up notify the msg");
                    dVar.m17524c(972);
                    return dVar;
                }
                dVar.m17530a(100);
                dVar.m17529a(d);
                Logger.m18398d("NotificationHelper", "set small icon success by targetAppBitmap");
                return dVar;
            } catch (Throwable th2) {
                Logger.m18388w("NotificationHelper", "set small icon by targetApp icon bitmap failed:" + th2.getMessage());
                dVar.m17524c(972);
                return dVar;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:246:0x090b, code lost:
        if (r8.length == 1) goto L_0x08f3;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0a89  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0a96  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0b11  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0b89  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0b8b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0b90 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0bd1  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0bed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0c06 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0c13  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0c36  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0c9f  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0cb0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0cb1  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0a06 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0495  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Object m17590a(android.content.Context r53, cn.jpush.android.p144d.C1356d r54, cn.jpush.android.p166y.C1529d r55, cn.jpush.android.p166y.C1529d r56) {
        /*
            Method dump skipped, instructions count: 3346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17590a(android.content.Context, cn.jpush.android.d.d, cn.jpush.android.y.d, cn.jpush.android.y.d):java.lang.Object");
    }

    /* renamed from: a */
    public static void m17604a(Notification notification, Context context, String str, String str2, PendingIntent pendingIntent) {
        try {
            Class.forName("android.app.Notification").getDeclaredMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, str, str2, pendingIntent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m17603a(Notification notification, C1523a.C1524a aVar) {
        if (aVar != null) {
            try {
                if (Build.VERSION.SDK_INT < 16) {
                    notification.defaults = aVar.f7315e;
                    notification.sound = aVar.f7317g;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m17602a(Context context) {
        while (true) {
            Integer valueOf = Integer.valueOf(C1534g.m17503a());
            if (valueOf.intValue() != 0) {
                m17559d(context, valueOf.intValue());
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m17600a(Context context, int i, int i2, String str) {
    }

    /* renamed from: a */
    public static void m17599a(Context context, int i, int i2, String str, Bundle bundle) {
        try {
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            if (!TextUtils.isEmpty(messageReceiverClass)) {
                Intent intent = new Intent();
                intent.setClassName(context, messageReceiverClass);
                intent.setAction(C1320a.m18641f(context, "cmd_msg"));
                intent.putExtra("cmd", i);
                intent.putExtra(JThirdPlatFormInterface.KEY_CODE, i2);
                intent.putExtra(ConnectManager.MESSAGE, str);
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                if (JPushConstants.getPushMessageReceiver(context) != null) {
                    C1371a.m18380a(JPushConstants.getPushMessageReceiver(context), context, intent);
                } else {
                    context.sendBroadcast(intent);
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("NotificationHelper", "sendCmdMsgToUser failed:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m17598a(Context context, int i, boolean z) {
        try {
            boolean z2 = true;
            if (m17560d(context) != 1) {
                z2 = false;
            }
            Logger.m18398d("NotificationHelper", "[checkNotificationSettings] new state:" + z2 + ",last state:" + f7319a + ",soucre:" + i + ",isFocre:" + z);
            if (f7319a == null || z2 != f7319a.booleanValue() || z) {
                f7319a = Boolean.valueOf(z2);
                JPushMessageReceiver pushMessageReceiver = JPushConstants.getPushMessageReceiver(context);
                if (pushMessageReceiver != null) {
                    pushMessageReceiver.onNotificationSettingsCheck(context, f7319a.booleanValue(), i);
                    return;
                }
                Intent intent = new Intent(context, Class.forName(JPushConstants.getMessageReceiverClass(context)));
                intent.setAction("on_noti_settings_check");
                intent.putExtra("isOn", f7319a);
                intent.putExtra(SocialConstants.PARAM_SOURCE, i);
                context.sendBroadcast(intent);
                return;
            }
            Logger.m18398d("NotificationHelper", "[checkNotificationSettings] no change");
        } catch (Throwable th) {
            Logger.m18388w("NotificationHelper", "checkNotificationSettings e:" + th);
        }
    }

    /* renamed from: a */
    public static void m17597a(Context context, Notification.Builder builder, C1523a.C1524a aVar) {
        if (aVar != null) {
            try {
                if (Build.VERSION.SDK_INT >= 26 && aVar.f7318h) {
                    Logger.m18398d("NotificationHelper", "setChannelId =" + aVar.f7311a);
                    m17549f(context, aVar.f7311a);
                    builder.setChannelId(aVar.f7311a);
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    builder.setPriority(aVar.f7313c);
                    builder.setDefaults(aVar.f7315e);
                    builder.setSound(aVar.f7317g);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m17592a(Context context, C1356d dVar) {
        Logger.m18398d("NotificationHelper", "[processMessage] pushEntity:" + dVar);
        if (dVar.f6642Z != 0) {
            Logger.m18398d("NotificationHelper", "Unexpected: unknown show  mode - " + dVar.f6642Z);
            return;
        }
        JCoreHelper.majorExecutor(context, JPushConstants.SDK_TYPE, new C1528a(context, dVar));
    }

    /* renamed from: a */
    public static void m17589a(Context context, Integer num, Notification notification) {
        if (num != null) {
            Key<Integer> BadgeCurNum = Key.BadgeCurNum();
            int intValue = ((Integer) C1351Sp.get(context, BadgeCurNum)).intValue();
            if (intValue < 0) {
                intValue = 0;
            }
            if (num.intValue() != 0) {
                if (num.intValue() + intValue < 0) {
                    num = Integer.valueOf(-intValue);
                }
                intValue += num.intValue();
                C1351Sp.set(context, BadgeCurNum.set(Integer.valueOf(intValue)));
            }
            Logger.m18398d("NotificationHelper", "curNum：" + intValue + ",addNum:" + num);
            m17595a(context, notification, num.intValue(), intValue);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0159 A[Catch: Throwable -> 0x0169, TryCatch #0 {Throwable -> 0x0169, blocks: (B:2:0x0000, B:4:0x000f, B:6:0x001f, B:7:0x0024, B:9:0x0029, B:10:0x004c, B:12:0x0052, B:14:0x005a, B:15:0x0068, B:17:0x006f, B:18:0x0073, B:20:0x007b, B:21:0x0081, B:23:0x0089, B:24:0x0092, B:26:0x009a, B:27:0x00a3, B:29:0x00ab, B:30:0x00b4, B:32:0x00bc, B:33:0x00c5, B:37:0x00d1, B:38:0x00e3, B:39:0x00f5, B:41:0x00fd, B:42:0x0105, B:44:0x010d, B:45:0x0115, B:47:0x011d, B:48:0x0125, B:50:0x012d, B:51:0x0135, B:53:0x013d, B:54:0x0145, B:57:0x014e, B:58:0x0151, B:60:0x0159, B:61:0x015d, B:63:0x0165), top: B:67:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015d A[Catch: Throwable -> 0x0169, TryCatch #0 {Throwable -> 0x0169, blocks: (B:2:0x0000, B:4:0x000f, B:6:0x001f, B:7:0x0024, B:9:0x0029, B:10:0x004c, B:12:0x0052, B:14:0x005a, B:15:0x0068, B:17:0x006f, B:18:0x0073, B:20:0x007b, B:21:0x0081, B:23:0x0089, B:24:0x0092, B:26:0x009a, B:27:0x00a3, B:29:0x00ab, B:30:0x00b4, B:32:0x00bc, B:33:0x00c5, B:37:0x00d1, B:38:0x00e3, B:39:0x00f5, B:41:0x00fd, B:42:0x0105, B:44:0x010d, B:45:0x0115, B:47:0x011d, B:48:0x0125, B:50:0x012d, B:51:0x0135, B:53:0x013d, B:54:0x0145, B:57:0x014e, B:58:0x0151, B:60:0x0159, B:61:0x015d, B:63:0x0165), top: B:67:0x0000 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m17585a(android.content.Context r3, java.lang.String r4, cn.jpush.android.p144d.C1356d r5, android.content.Intent r6) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17585a(android.content.Context, java.lang.String, cn.jpush.android.d.d, android.content.Intent):void");
    }

    /* renamed from: a */
    private static boolean m17608a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui");
            if (!TextUtils.isEmpty(str)) {
                Logger.m18392i("NotificationHelper", "get EMUI version is:" + str);
                return C1320a.m18664a(str.toLowerCase().replace("emotionui_", ""), "8.0") >= 0;
            }
        } catch (Throwable th) {
            Logger.m18396e("NotificationHelper", " getEmuiVersion wrong error:" + th);
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m17605a(Notification notification, int i) {
        if (notification != null) {
            try {
                Object obj = notification.getClass().getDeclaredField("extraNotification").get(notification);
                obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(i));
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m17601a(Context context, int i) {
        String str;
        String str2;
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                StatusBarNotification[] activeNotifications = ((NotificationManager) context.getSystemService("notification")).getActiveNotifications();
                Logger.m18398d("NotificationHelper", "active size:" + activeNotifications.length);
                if (activeNotifications != null) {
                    int length = activeNotifications.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (activeNotifications[i2].getId() == i) {
                            z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (z) {
                str = "NotificationHelper";
                str2 = "show  notification success:" + i;
            } else {
                str = "NotificationHelper";
                str2 = "show  notification maybe failed:" + i;
            }
            Logger.m18397dd(str, str2);
        } catch (Throwable th) {
            Logger.m18387ww("NotificationHelper", "[checkNotficationShow] failed:" + th.getMessage());
        }
        return z;
    }

    @TargetApi(11)
    /* renamed from: a */
    private static boolean m17596a(Context context, Notification.Builder builder, C1529d dVar, C1529d dVar2) {
        boolean z;
        boolean z2;
        int a = dVar.m17531a();
        if (a != 102 || Build.VERSION.SDK_INT < 23) {
            z = false;
        } else {
            builder.setSmallIcon((Icon) dVar.m17527b());
            z = true;
        }
        if (!z && a == 100 && Build.VERSION.SDK_INT >= 23) {
            builder.setSmallIcon(Icon.createWithBitmap(dVar.m17525c()));
            z = true;
        }
        if (!z && a == 101) {
            try {
                context.getResources().getDrawable(dVar.m17523d());
                z2 = true;
            } catch (Throwable unused) {
                Logger.m18388w("NotificationHelper", "resource not found with local app");
                z2 = false;
            }
            if (z2) {
                Logger.m18398d("NotificationHelper", "set small icon by local resId:" + dVar.m17523d());
                builder.setSmallIcon(Integer.valueOf(dVar.m17523d()).intValue());
                z = true;
            }
        }
        if (!z) {
            return false;
        }
        int a2 = dVar2.m17531a();
        if (a2 == 102) {
            if (Build.VERSION.SDK_INT >= 23) {
                builder.setLargeIcon((Icon) dVar2.m17527b());
            }
        } else if (a2 == 100) {
            builder.setLargeIcon(dVar2.m17525c());
        } else {
            Logger.m18398d("NotificationHelper", "not set large icon");
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m17595a(Context context, Notification notification, int i, int i2) {
        if (Build.MANUFACTURER.equalsIgnoreCase("xiaomi")) {
            return m17605a(notification, i);
        }
        if (!m17608a()) {
            Logger.m18398d("NotificationHelper", "not support");
            return false;
        } else if (i2 == 0 || i != 0) {
            return m17554e(context, i2);
        } else {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m17584a(Context context, String str, C1356d dVar, NotificationMessage notificationMessage) {
        try {
        } catch (Throwable th) {
            Logger.m18387ww("NotificationHelper", "check display foreground failed:" + th.getMessage());
        }
        if (Class.forName(str).getMethod("onNotifyMessageUnShow", Context.class, NotificationMessage.class) == null) {
            Logger.m18397dd("NotificationHelper", "not found onNotifyMessageUnShow method");
            return false;
        }
        if (!TextUtils.isEmpty(dVar.f6622F)) {
            if (dVar.f6622F.equals("0")) {
                if (C1320a.m18633l(context)) {
                    Logger.m18397dd("NotificationHelper", "displayForeground...");
                    m17585a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
                    C1374c.m18377a(dVar.f6711c, 1060, context);
                    return true;
                }
            } else if (!((JPushMessageReceiver) Class.forName(str).newInstance()).isNeedShowNotification(context, notificationMessage, C1320a.m18647d(context))) {
                Logger.m18397dd("NotificationHelper", "need not show notication by user");
                m17585a(context, "cn.jpush.android.intent.NOTIFICATION_UN_SHOW", dVar, (Intent) null);
                C1374c.m18377a(dVar.f6711c, 1061, context);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m17583a(Context context, String str, String str2) {
        boolean c;
        if (TextUtils.isEmpty(str)) {
            Logger.m18398d("NotificationHelper", "link uri is empty");
            return false;
        }
        try {
            Logger.m18398d("NotificationHelper", "url:" + str);
            if (str.startsWith("http")) {
                c = m17546g(context, str);
            } else {
                Logger.m18398d("NotificationHelper", "jump intent:" + str);
                c = m17561c(context, str, str2);
            }
            return c;
        } catch (Throwable th) {
            Logger.m18398d("NotificationHelper", "[handleSSP] start fail uri error:" + th.getMessage());
            m17600a(context, 100002, 1, str + "---" + th.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m17582a(Context context, String str, String str2, String str3, int i) {
        Logger.m18398d("NotificationHelper", "[handleWxMini] appid=" + str + ",originid=" + str2 + ",path=" + str3 + ", type=" + i);
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Logger.m18398d("NotificationHelper", "launchWXUsingPendingIntent");
                PendingIntent.getActivity(context, 1, context.getPackageManager().getLaunchIntentForPackage("com.tencent.mm"), 134217728).send(context, 2, null, new PendingIntent.OnFinished() { // from class: cn.jpush.android.y.c.1
                    @Override // android.app.PendingIntent.OnFinished
                    public void onSendFinished(PendingIntent pendingIntent, Intent intent, int i2, String str4, Bundle bundle) {
                        Logger.m18398d("NotificationHelper", "onSendFinished resultCode: " + i2 + ", resultData: " + str4);
                    }
                }, null);
            }
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Uri parse = Uri.parse("content://com.tencent.mm.sdk.comm.provider/launchWXMiniprogram");
                Cursor query = contentResolver.query(parse, null, null, new String[]{str, str2, str3, "" + i, ""}, null);
                if (query != null) {
                    query.close();
                }
                return true;
            } catch (Throwable th) {
                Logger.m18398d("NotificationHelper", "[handleWxMini] open wx mini failed,e:" + th.getMessage());
                return false;
            }
        } catch (Throwable th2) {
            Logger.m18388w("NotificationHelper", "launchWXUsingPendingIntent pendingIntent send failed: " + th2.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    public static Intent m17570b(Context context, String str, C1356d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, PopWinActivity.class);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.m18420c());
        }
        return intent;
    }

    /* renamed from: b */
    public static NotificationMessage m17574b(Context context, Intent intent) {
        C1356d a = m17594a(context, intent);
        NotificationMessage notificationMessage = new NotificationMessage();
        if (a != null) {
            notificationMessage = a.m18423b();
        }
        if (TextUtils.isEmpty(notificationMessage.appkey)) {
            notificationMessage.appkey = JCoreHelper.getAppKey(context);
        }
        return notificationMessage;
    }

    /* renamed from: b */
    public static C1529d m17572b(Context context, String str) {
        return m17587a(context, str, 307200);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5 A[Catch: Throwable -> 0x00fa, TryCatch #0 {Throwable -> 0x00fa, blocks: (B:17:0x0057, B:18:0x0072, B:19:0x0076, B:21:0x007c, B:23:0x0087, B:27:0x00a5, B:30:0x00ad, B:31:0x00c4, B:32:0x00c8, B:34:0x00ce, B:36:0x00d4, B:41:0x00f1), top: B:46:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003b -> B:46:0x0055). Please submit an issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m17571b(android.content.Context r5, java.lang.String r6, int r7) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17571b(android.content.Context, java.lang.String, int):java.lang.Object");
    }

    /* renamed from: b */
    private static String m17569b(Context context, String str, String str2) {
        if (C1320a.m18655b(str)) {
            Logger.m18392i("NotificationHelper", "The url is a picture resources.");
            String str3 = C1324c.m18605c(context, str2) + (str2 + C1320a.m18665a(str));
            Logger.m18392i("NotificationHelper", "Big picture notification resource path: " + str3);
            byte[] a = C1522a.m17627a(str, 5, 5000L, 4);
            return (a == null || !C1324c.m18611a(str3, a)) ? "" : str3;
        }
        Logger.m18392i("NotificationHelper", "The url is not a picture resources.");
        return "";
    }

    /* renamed from: b */
    public static void m17576b(Context context, int i) {
        int a;
        if (!C1534g.m17500b(i)) {
            C1534g.m17502a(i);
        }
        int i2 = C1352a.m18458i(context);
        Logger.m18398d("NotificationHelper", "queueSize:" + C1534g.m17501b() + ", max num:" + i2);
        if (C1534g.m17501b() > i2 && (a = C1534g.m17503a()) != 0) {
            m17559d(context, a);
        }
    }

    /* renamed from: b */
    public static void m17575b(Context context, int i, int i2, String str) {
        m17599a(context, i, i2, str, (Bundle) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x03c4  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m17573b(android.content.Context r22, cn.jpush.android.p144d.C1356d r23) {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17573b(android.content.Context, cn.jpush.android.d.d):void");
    }

    /* renamed from: b */
    public static boolean m17577b(Context context) {
        try {
            if (!C1352a.m18464f(context)) {
                Logger.m18391ii("NotificationHelper", "Notification was disabled by JPushInterface.setPushTime !");
                return false;
            }
            String g = C1352a.m18462g(context);
            if (TextUtils.isEmpty(g)) {
                Logger.m18392i("NotificationHelper", "no time limited");
                return true;
            }
            Logger.m18392i("NotificationHelper", "push time is ：" + g);
            String[] split = g.split("_");
            String str = split[0];
            String str2 = split[1];
            char[] charArray = str.toCharArray();
            String[] split2 = str2.split("\\^");
            Calendar instance = Calendar.getInstance();
            int i = instance.get(7);
            int i2 = instance.get(11);
            for (char c : charArray) {
                if (i == Integer.valueOf(String.valueOf(c)).intValue() + 1) {
                    int intValue = Integer.valueOf(split2[0]).intValue();
                    int intValue2 = Integer.valueOf(split2[1]).intValue();
                    if (i2 >= intValue && i2 <= intValue2) {
                        return true;
                    }
                }
            }
            Logger.m18391ii("NotificationHelper", "Current time is out of the push time - " + g);
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: c */
    private static Intent m17562c(Context context, String str, C1356d dVar) {
        Intent intent = new Intent(str);
        intent.setClass(context, JNotifyActivity.class);
        intent.setFlags(NTLMConstants.FLAG_NEGOTIATE_TARGET_INFO);
        if (dVar != null) {
            intent.putExtra("msg_data", dVar.m18420c());
        }
        return intent;
    }

    /* renamed from: c */
    public static Object m17564c(Context context, String str) {
        return m17571b(context, str, 307200);
    }

    /* renamed from: c */
    public static String m17563c(Context context, String str, int i) {
        if (C1320a.m18655b(str)) {
            Logger.m18392i("NotificationHelper", "The url is a picture resources.");
            String d = C1320a.m18645d(str);
            if (TextUtils.isEmpty(d)) {
                d = UUID.randomUUID().toString();
            }
            String str2 = C1324c.m18605c(context, "noti_res") + (d + C1320a.m18665a(str));
            Logger.m18392i("NotificationHelper", "picture notification resource path: " + str2);
            if (new File(str2).exists()) {
                Logger.m18398d("NotificationHelper", "need not download again with same url:" + str);
                return str2;
            }
            byte[] a = C1522a.m17629a(str, 2, i);
            return (a == null || !C1324c.m18611a(str2, a)) ? "" : str2;
        }
        Logger.m18392i("NotificationHelper", "The url is not a picture resources.");
        return "";
    }

    /* renamed from: c */
    public static void m17567c(Context context, int i) {
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                Integer valueOf = Integer.valueOf(C1534g.m17503a());
                if (valueOf.intValue() != 0) {
                    m17559d(context, valueOf.intValue());
                }
            }
        }
    }

    /* renamed from: c */
    private static void m17566c(Context context, Intent intent) {
        if ("com.mt.mtxx.mtxx".equals(context.getPackageName())) {
            intent.putExtra("infoProvider", "JPush");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x01b6, code lost:
        if (r0 == 4) goto L_0x01ba;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x033e  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m17565c(android.content.Context r23, cn.jpush.android.p144d.C1356d r24) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17565c(android.content.Context, cn.jpush.android.d.d):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b5, code lost:
        if (r6 <= 23) goto L_0x00c3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b9, code lost:
        if (r6 < r4) goto L_0x00c3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bd, code lost:
        if (r5 >= r3) goto L_0x00c3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c1, code lost:
        if (r5 <= r0) goto L_0x00c3;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m17568c(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17568c(android.content.Context):boolean");
    }

    /* renamed from: c */
    private static boolean m17561c(Context context, String str, String str2) {
        try {
            Intent parseUri = Build.VERSION.SDK_INT >= 22 ? Intent.parseUri(str, 4) : Intent.parseUri(str, 0);
            parseUri.setFlags(268435456);
            if (!TextUtils.isEmpty(str2)) {
                parseUri.setPackage(str2);
            }
            if (context.getPackageManager().resolveActivity(parseUri, 0) == null) {
                Logger.m18398d("NotificationHelper", "deeplink is wrong, " + str);
                return false;
            }
            m17566c(context, parseUri);
            context.startActivity(parseUri);
            m17600a(context, 100002, 0, str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static int m17560d(Context context) {
        String str;
        StringBuilder sb;
        String str2;
        boolean z = false;
        if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
            Logger.m18387ww("NotificationHelper", "sdk is banned, call failed");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (notificationManager == null) {
                    return -1;
                }
                boolean areNotificationsEnabled = notificationManager.areNotificationsEnabled();
                Logger.m18398d("NotificationHelper", "from NotificationManager enable=" + areNotificationsEnabled);
                return areNotificationsEnabled ? 1 : 0;
            } catch (Throwable th) {
                th = th;
                str = "NotificationHelper";
                sb = new StringBuilder();
                str2 = "isNotificationEnabled e:";
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                String packageName = context.getApplicationContext().getPackageName();
                int i = applicationInfo.uid;
                Class<?> cls = Class.forName(AppOpsManager.class.getName());
                if (((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) context.getSystemService("appops"), Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0) {
                    z = true;
                }
                Logger.m18398d("NotificationHelper", "from AppOpsManager enable=" + z);
                int i2 = z ? 1 : 0;
                int i3 = z ? 1 : 0;
                return i2;
            } catch (Throwable th2) {
                th = th2;
                str = "NotificationHelper";
                sb = new StringBuilder();
                str2 = "appOps check e:";
            }
        } else {
            Logger.m18398d("NotificationHelper", "below 19 return true");
            return 1;
        }
        sb.append(str2);
        sb.append(th);
        Logger.m18388w(str, sb.toString());
        return -1;
    }

    /* renamed from: d */
    public static synchronized Bitmap m17557d(Context context, String str) {
        synchronized (C1526c.class) {
            try {
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                Drawable applicationIcon = packageManager.getApplicationIcon(packageManager.getApplicationInfo(str, 0));
                if (applicationIcon != null) {
                    if (Build.VERSION.SDK_INT < 26 || !(applicationIcon instanceof AdaptiveIconDrawable)) {
                        return ((BitmapDrawable) applicationIcon).getBitmap();
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    applicationIcon.draw(canvas);
                    Logger.m18398d("NotificationHelper", "adaptive-icon to bitmap");
                    return createBitmap;
                }
            } catch (Throwable th) {
                Logger.m18388w("NotificationHelper", "getTargetAppBitmap failed:" + th.getMessage());
            }
            return null;
        }
    }

    /* renamed from: d */
    private static String m17556d(Context context, String str, int i) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith(JPushConstants.HTTP_PRE) && !str.startsWith(JPushConstants.HTTPS_PRE)) {
            return null;
        }
        if (!C1320a.m18677a()) {
            str2 = "NotificationHelper";
            str3 = "SDCard is not mounted,need not download pic";
        } else {
            String c = m17563c(context, str, i);
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
            str2 = "NotificationHelper";
            str3 = "Get network picture failed.";
        }
        Logger.m18387ww(str2, str3);
        return null;
    }

    /* renamed from: d */
    public static void m17559d(Context context, int i) {
        try {
            Logger.m18398d("NotificationHelper", "action:cleanNotification - notificationId:" + i);
            ((NotificationManager) context.getSystemService("notification")).cancel(i);
        } catch (Throwable th) {
            Logger.m18388w("NotificationHelper", "cancelNotification failed:" + th.getMessage());
        }
    }

    /* renamed from: d */
    public static void m17558d(Context context, C1356d dVar) {
        int i;
        int i2;
        Notification notification;
        String str;
        int m = m17538m(context, dVar);
        String str2 = "push_notification";
        if (m == 3) {
            str2 = "push_notification_middle";
        } else if (m == 4) {
            str2 = "push_notification_large";
        }
        int identifier = context.getResources().getIdentifier(str2, "layout", context.getPackageName());
        Logger.m18398d("NotificationHelper", "layoutId:" + identifier);
        if (identifier > 0) {
            int g = C1384i.m18321g();
            Logger.m18398d("NotificationHelper", "use notification style :" + g);
            int identifier2 = context.getResources().getIdentifier("push_notification_style_default", "id", context.getPackageName());
            if (g != 0) {
                i = context.getResources().getIdentifier("push_notification_style_" + g, "id", context.getPackageName());
                if (i <= 0) {
                    Logger.m18387ww("NotificationHelper", "not found push_notification_style_" + g + " in layout");
                    return;
                }
            } else {
                i = 0;
            }
            int identifier3 = context.getResources().getIdentifier("push_notification_fb_content", "id", context.getPackageName());
            int identifier4 = context.getResources().getIdentifier("push_notification_main_layout", "id", context.getPackageName());
            int identifier5 = context.getResources().getIdentifier("push_notification_layout_lefttop", "id", context.getPackageName());
            int identifier6 = context.getResources().getIdentifier("push_notification_banner_img", "id", context.getPackageName());
            int identifier7 = context.getResources().getIdentifier("push_notification_header_expand", "id", context.getPackageName());
            int identifier8 = context.getResources().getIdentifier("jpush_ic_action_close", "drawable", context.getPackageName());
            int identifier9 = context.getResources().getIdentifier("jpush_ic_action_close2", "drawable", context.getPackageName());
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), identifier);
            remoteViews.setViewVisibility(identifier3, 8);
            if (m == 2 && C1384i.m18327c()) {
                remoteViews.setViewVisibility(identifier6, 0);
            } else if ((m == 3 || m == 4) && C1384i.m18331b()) {
                remoteViews.setViewVisibility(identifier4, 0);
                remoteViews.setViewVisibility(identifier5, 0);
            } else if (g == 0) {
                remoteViews.setViewVisibility(identifier2, 0);
            } else {
                remoteViews.setViewVisibility(i, 0);
            }
            try {
                i2 = new JSONObject(dVar.f6619C).optInt("ssp_style");
            } catch (Throwable unused) {
                i2 = 0;
            }
            Logger.m18398d("NotificationHelper", "showRealNotification ssp style:" + i2);
            if ((i2 & 8) != 0) {
                remoteViews.setImageViewResource(identifier7, identifier8);
            }
            if ((i2 & 16) != 0) {
                remoteViews.setImageViewResource(identifier7, identifier9);
            }
            remoteViews.setOnClickPendingIntent(identifier7, C1525b.m17611a(context, m17580a(dVar), "cn.jpush.android.action.fb_no_like", "", dVar));
            if (Build.VERSION.SDK_INT >= 11) {
                Notification.Builder builder = new Notification.Builder(context);
                builder.setContentTitle(dVar.f6728t).setContentText(dVar.f6730v).setTicker("").setSmallIcon(m17536o(context, dVar)).setDefaults(0).setVibrate(new long[]{0}).setSound(null);
                if (Build.VERSION.SDK_INT >= 17) {
                    builder.setShowWhen(true);
                }
                builder.setContent(remoteViews);
                C1523a.C1524a aVar = new C1523a.C1524a(dVar.f6621E, "", dVar.f6617A, 0, "fb_ssp");
                C1523a.m17618a(context, aVar);
                m17597a(context, builder, aVar);
                if (Build.VERSION.SDK_INT >= 20) {
                    if (C1384i.m18322f()) {
                        builder.setGroupSummary(true);
                        str = "group" + new Random(System.currentTimeMillis()).nextInt();
                    } else {
                        builder.setGroupSummary(false);
                        str = "group";
                    }
                    builder.setGroup(str);
                }
                notification = m17606a(builder);
            } else {
                notification = new Notification(C1535h.m17499a(context), dVar.f6730v, System.currentTimeMillis());
                notification.contentView = remoteViews;
            }
            Intent b = dVar.f6636T ? 2 == dVar.f6641Y ? m17570b(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : m17586a(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar) : m17562c(context, JPushInterface.ACTION_NOTIFICATION_OPENED, dVar);
            if (notification != null) {
                notification.contentIntent = PendingIntent.getActivity(context, (int) System.currentTimeMillis(), b, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                notification.deleteIntent = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() + 1), m17562c(context, "cn.jpush.android.intent.NOTIFICATION_DISMISS", dVar), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
                int a = m17580a(dVar);
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                if (!C1384i.m18322f()) {
                    notification.flags = 17;
                }
                if (notificationManager != null) {
                    notificationManager.notify(a, notification);
                }
            }
        }
    }

    /* renamed from: e */
    public static void m17553e(Context context, C1356d dVar) {
        if (dVar != null) {
            m17559d(context, m17580a(dVar));
        }
    }

    /* renamed from: e */
    public static boolean m17555e(Context context) {
        String str;
        int i;
        try {
            if (JCoreHelper.checkSdkBanned(context).booleanValue()) {
                Logger.m18387ww("NotificationHelper", "sdk is banned, call failed");
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            if (Build.VERSION.SDK_INT >= 26) {
                intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
                str = "android.provider.extra.CHANNEL_ID";
                i = context.getApplicationInfo().uid;
            } else {
                if (Build.VERSION.SDK_INT >= 21) {
                    intent.putExtra("app_package", context.getPackageName());
                    str = "app_uid";
                    i = context.getApplicationInfo().uid;
                }
                intent.setFlags(268435456);
                context.startActivity(intent);
                return true;
            }
            intent.putExtra(str, i);
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: e */
    private static boolean m17554e(Context context, int i) {
        try {
            Logger.m18398d("NotificationHelper", "【setEMUIBadge】number：" + i);
            if (Build.VERSION.SDK_INT < 11) {
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString("package", context.getPackageName());
            bundle.putString("class", m17543i(context));
            bundle.putInt("badgenumber", i);
            context.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
            return true;
        } catch (Exception e) {
            Logger.m18396e("NotificationHelper", "e: " + e);
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m17552e(Context context, String str) {
        boolean c;
        if (TextUtils.isEmpty(str)) {
            Logger.m18398d("NotificationHelper", "link uri is empty");
            return false;
        }
        try {
            Logger.m18398d("NotificationHelper", "url:" + str);
            if (str.startsWith("http")) {
                c = m17546g(context, str);
            } else {
                Logger.m18398d("NotificationHelper", "jump intent:" + str);
                c = m17561c(context, str, "");
            }
            return c;
        } catch (Throwable th) {
            Logger.m18398d("NotificationHelper", "[handleSSP] start fail uri error:" + th.getMessage());
            m17600a(context, 100002, 1, str + "---" + th.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x017e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017f A[RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m17550f(android.content.Context r7, cn.jpush.android.p144d.C1356d r8) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17550f(android.content.Context, cn.jpush.android.d.d):int");
    }

    /* renamed from: f */
    public static boolean m17551f(Context context) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    private static boolean m17549f(Context context, String str) {
        try {
            if (Build.VERSION.SDK_INT < 26 || TextUtils.isEmpty(str)) {
                return true;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            NotificationChannel notificationChannel = notificationManager != null ? notificationManager.getNotificationChannel(str) : null;
            if (!(notificationChannel == null || notificationChannel.getImportance() == 0)) {
                Logger.m18397dd("NotificationHelper", str + " channel is opened,will use it");
                return true;
            }
            Logger.m18387ww("NotificationHelper", str + " channel maybe closed,please check it");
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: g */
    public static void m17548g(Context context) {
        int identifier;
        if (context == null) {
            Logger.m18387ww("NotificationHelper", "context is null");
        } else if (!C1320a.m18672a(context, JNotifyActivity.class)) {
            Logger.m18394ee("NotificationHelper", "AndroidManifest.xml missing required activity: " + JNotifyActivity.class.getCanonicalName());
        } else if (context.getResources().getIdentifier("push_notification", "layout", context.getPackageName()) <= 0) {
            Logger.m18396e("NotificationHelper", "not exist file push_notification.xml, please check directory: res/layout/");
        } else {
            if (Build.VERSION.SDK_INT >= 29 && (identifier = context.getResources().getIdentifier("v21", "id", context.getPackageName())) <= 0) {
                Logger.m18387ww("NotificationHelper", "device is night mode style, and v21ID = " + identifier + ", please check your layout-v21/push_notification.xml");
            }
            int identifier2 = context.getResources().getIdentifier("push_notification_large", "layout", context.getPackageName());
            if (identifier2 <= 0) {
                Logger.m18387ww("NotificationHelper", "not exist file push_notification_large.xml, please check directory: res/layout/");
            }
            int identifier3 = context.getResources().getIdentifier("push_notification_middle", "layout", context.getPackageName());
            if (identifier3 <= 0) {
                Logger.m18387ww("NotificationHelper", "not exist file push_notification_middle.xml, please check directory: res/layout/");
            }
            int identifier4 = context.getResources().getIdentifier("jpush_ic_action_cancle", "drawable", context.getPackageName());
            int identifier5 = context.getResources().getIdentifier("jpush_ic_action_close", "drawable", context.getPackageName());
            int identifier6 = context.getResources().getIdentifier("jpush_ic_action_close2", "drawable", context.getPackageName());
            if (identifier4 <= 0 || identifier5 <= 0 || identifier6 <= 0) {
                String str = "not exist file";
                if (identifier4 <= 0) {
                    str = str + " jpush_ic_action_cancle.png";
                }
                if (identifier5 <= 0) {
                    str = str + " jpush_ic_action_close.png";
                }
                if (identifier6 <= 0) {
                    str = str + " jpush_ic_action_close2.png";
                }
                Logger.m18387ww("NotificationHelper", str + ", please check directory: res/drawable/");
            }
            int identifier7 = context.getResources().getIdentifier("push_notification_layout_lefttop", "id", context.getPackageName());
            if (identifier7 <= 0) {
                Logger.m18387ww("NotificationHelper", "not find layout push_notification_layout_lefttop in push_notification.xml, please check the file: res/layout/push_notification.xml");
            }
            int a = C1384i.m18337a(context);
            if (identifier2 > 0 && identifier3 > 0 && identifier4 > 0 && identifier5 > 0 && identifier6 > 0 && identifier7 > 0) {
                Logger.m18397dd("NotificationHelper", "ssp is integrated succeed, layoutVersion: " + a);
                return;
            }
            Logger.m18396e("NotificationHelper", "some ssp functions are limited, layoutVersion: " + a);
        }
    }

    /* renamed from: g */
    private static boolean m17546g(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.m18398d("NotificationHelper", "link uri is empty");
            return false;
        }
        Logger.m18398d("NotificationHelper", "[openWebUri]:" + str);
        try {
        } catch (Throwable unused) {
            Logger.m18398d("NotificationHelper", "start android default browser failed");
            try {
                Intent parseUri = Intent.parseUri(str, 0);
                parseUri.setFlags(268435456);
                m17566c(context, parseUri);
                context.startActivity(parseUri);
                m17600a(context, 100002, 0, str + "---by parse");
            } catch (Throwable th) {
                th.printStackTrace();
                Logger.m18398d("NotificationHelper", "[openWebUri] start fail uri error:" + th.getMessage());
                m17600a(context, 100002, 1, str + "---" + th.getMessage());
                return false;
            }
        }
        if (C1320a.m18646d(context, "com.android.browser")) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.setFlags(268435456);
            intent.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
            m17566c(context, intent);
            context.startActivity(intent);
            m17600a(context, 100002, 0, str + "---by default browser");
            return true;
        }
        Logger.m18397dd("NotificationHelper", "not found com.android.browser,user will choose other browser");
        throw new Throwable("not found com.android.browser,user will choose other browser");
    }

    /* renamed from: h */
    private static String m17545h(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setPackage(context.getPackageName());
            intent.addCategory("android.intent.category.LAUNCHER");
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 65536);
            if (resolveActivity == null) {
                resolveActivity = packageManager.resolveActivity(intent, 0);
            }
            if (resolveActivity != null) {
                return resolveActivity.activityInfo.name;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: i */
    private static String m17543i(Context context) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (!(launchIntentForPackage == null || launchIntentForPackage.getComponent() == null)) {
                return launchIntentForPackage.getComponent().getClassName();
            }
        } catch (Throwable unused) {
        }
        return m17545h(context);
    }

    /* renamed from: j */
    private static int m17541j(Context context, C1356d dVar) {
        try {
            JSONObject jSONObject = new JSONObject(dVar.f6619C);
            int optInt = jSONObject.optInt("ssp_msgcount_limit", 5);
            long optLong = jSONObject.optLong("ssp_msg_gap", 1800L);
            if (optInt > 0) {
                Logger.m18398d("NotificationHelper", "setSSPLimitCount:" + optInt);
            }
            if (optLong > 0) {
                optLong *= 1000;
                Logger.m18398d("NotificationHelper", "setSSPLimitInterval:" + optLong);
            }
            return C1384i.m18335a(context, optInt, optLong);
        } catch (Throwable th) {
            Logger.m18388w("NotificationHelper", "parse ssp notificationExtra of frequency failed, error:" + th.getMessage());
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f1 A[Catch: Throwable -> 0x0119, TryCatch #0 {Throwable -> 0x0119, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0029, B:10:0x002f, B:13:0x0039, B:14:0x0048, B:16:0x004d, B:18:0x008f, B:20:0x0097, B:22:0x009d, B:24:0x00a3, B:26:0x00a9, B:28:0x00c5, B:30:0x00cb, B:33:0x00d4, B:37:0x00e1, B:40:0x00f1, B:41:0x00f9, B:42:0x0101, B:43:0x0109, B:44:0x0111), top: B:49:0x0001 }] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m17540k(android.content.Context r11, cn.jpush.android.p144d.C1356d r12) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p166y.C1526c.m17540k(android.content.Context, cn.jpush.android.d.d):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static boolean m17539l(Context context, C1356d dVar) {
        try {
        } catch (Throwable th) {
            Logger.m18388w("NotificationHelper", "check same in-app show already error， err:" + th.getMessage());
        }
        if (context == null) {
            Logger.m18398d("NotificationHelper", "[checkSameSSPAlreadyExists] context is null return false");
            return false;
        }
        if (!(!TextUtils.isEmpty(dVar.f6623G) && dVar.f6631O == 1001)) {
            Logger.m18398d("NotificationHelper", "not ssp notification, need not check in-app content of showing recently.");
            return false;
        }
        String str = dVar.f6728t;
        String str2 = dVar.f6730v;
        String d = C1320a.m18645d(str + str2);
        if (!TextUtils.isEmpty(d)) {
            JSONObject jSONObject = new JSONObject(dVar.f6619C);
            int optInt = jSONObject.optInt("ssp_in_app_gap", 180);
            if (jSONObject.optInt("ssp_filter_msg", 1) != 0) {
                if (optInt > 0) {
                    optInt *= AidConstants.EVENT_REQUEST_STARTED;
                    Logger.m18398d("NotificationHelper", "ssp_in_app_gap: " + optInt);
                }
                switch (C1384i.m18333a(context, d, optInt)) {
                    case 1:
                        Logger.m18388w("NotificationHelper", "in-app message display recently, spp notification delay to show, delay time: " + (optInt / AidConstants.EVENT_REQUEST_STARTED) + "s");
                        long currentTimeMillis = System.currentTimeMillis() + ((long) optInt);
                        C1531f.m17515a().m17513a(context, new C1531f.C1533a(currentTimeMillis, dVar));
                        long b = C1322b.m18620b(dVar.f6687ar);
                        if (b > 0 && b > currentTimeMillis) {
                            Logger.m18398d("NotificationHelper", "delay to show ssp, and it will auto cancel by end time, showTime: " + currentTimeMillis + ", endTime: " + b);
                            C1531f.m17515a().m17513a(context, new C1531f.C1533a(b, m17580a(dVar)));
                        }
                        C1374c.m18377a(dVar.f6711c, 1098, context);
                        return true;
                    case 2:
                        Logger.m18398d("NotificationHelper", "same content in-app message display recently, ssp notification not display");
                        C1374c.m18377a(dVar.f6711c, 1097, context);
                        return true;
                }
            }
        }
        return false;
    }

    /* renamed from: m */
    private static int m17538m(Context context, C1356d dVar) {
        String str;
        if (dVar == null || context == null) {
            return 0;
        }
        int identifier = context.getResources().getIdentifier("push_notification", "layout", context.getPackageName());
        int identifier2 = context.getResources().getIdentifier("push_notification_large", "layout", context.getPackageName());
        int identifier3 = context.getResources().getIdentifier("push_notification_middle", "layout", context.getPackageName());
        int identifier4 = context.getResources().getIdentifier("push_notification_banner_img", "id", context.getPackageName());
        int g = C1384i.m18321g();
        if (g == 0) {
            str = "";
        } else {
            str = "style_" + g + "_";
        }
        int identifier5 = context.getResources().getIdentifier("push_notification_" + str + "banner_icon", "id", context.getPackageName());
        try {
            int optInt = new JSONObject(dVar.f6619C).optInt("ssp_style");
            if ((optInt & 64) != 0) {
                if (!C1384i.m18331b() || identifier3 <= 0 || identifier5 <= 0) {
                    return 1;
                }
                Logger.m18398d("NotificationHelper", "choseLayoutType : use middle layout");
                return 3;
            } else if ((optInt & 128) != 0) {
                if (!C1384i.m18331b() || identifier2 <= 0 || identifier5 <= 0) {
                    return 1;
                }
                Logger.m18398d("NotificationHelper", "choseLayoutType : use large layout");
                return 4;
            } else if ((optInt & 32) == 0 || identifier <= 0 || identifier4 <= 0) {
                return 1;
            } else {
                Logger.m18398d("NotificationHelper", "choseLayoutType : use banner layout");
                return 2;
            }
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* renamed from: n */
    private static boolean m17537n(Context context, C1356d dVar) {
        boolean z = true;
        if (dVar != null) {
            try {
                if (new JSONObject(dVar.f6619C).optInt("ssp_use_app_icon", 0) != 0) {
                    z = false;
                }
                Logger.m18398d("NotificationHelper", "ssp use transparent icon: " + z + ", extras: " + dVar.f6619C);
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    /* renamed from: o */
    private static int m17536o(Context context, C1356d dVar) {
        if (m17537n(context, dVar)) {
            return 17170445;
        }
        return C1535h.m17499a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static void m17535p(Context context, C1356d dVar) {
        boolean z;
        String str = "";
        String str2 = dVar.f6711c;
        String str3 = dVar.f6637U;
        if (!TextUtils.isEmpty(str3)) {
            String a = C1522a.m17628a(str3, 5, 5000L);
            boolean isEmpty = TextUtils.isEmpty(a);
            if (!isEmpty) {
                str = a;
            }
            z = !isEmpty;
        } else {
            Logger.m18388w("NotificationHelper", "Show url is Empty! Give up to download!");
            z = false;
        }
        String c = C1324c.m18605c(context, str2);
        if (z) {
            String str4 = c + str2 + ".html";
            String substring = str3.substring(0, str3.lastIndexOf("/") + 1);
            if (dVar.f6670aa.isEmpty()) {
                dVar.f6639W = dVar.f6637U;
            } else if (!C1536i.m17498a(dVar.f6670aa, context, substring, str2, true)) {
                Logger.m18398d("NotificationHelper", "Loads rich push resources failed, webView will open url!");
                C1374c.m18377a(str2, 1014, context);
                m17573b(context, dVar);
                return;
            } else {
                Logger.m18398d("NotificationHelper", "Loads rich push resources succeed, webView will open cache!");
                if (C1324c.m18607b(str4, str.replaceAll("img src=\"" + substring, "img src=\"" + c))) {
                    dVar.f6639W = "file://" + str4;
                    C1374c.m18377a(str2, 995, context);
                } else {
                    C1374c.m18377a(str2, 1014, context);
                    return;
                }
            }
            m17573b(context, dVar);
            return;
        }
        Logger.m18388w("NotificationHelper", "NOTE: failed to download html page. Give up this.");
        C1374c.m18377a(str2, 1014, context);
        C1374c.m18376a(str2, 1021, (String) null, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m17534q(Context context, C1356d dVar) {
        String b;
        String str;
        String str2;
        String str3 = dVar.f6733y;
        dVar.f6733y = "";
        if (dVar.f6731w == 3 && !TextUtils.isEmpty(str3)) {
            if (str3.startsWith(JPushConstants.HTTP_PRE) || str3.startsWith(JPushConstants.HTTPS_PRE)) {
                b = m17569b(context, str3, dVar.f6711c);
                if (TextUtils.isEmpty(b)) {
                    str = "NotificationHelper";
                    str2 = "Get network picture failed, show basic notification only.";
                    Logger.m18387ww(str, str2);
                    return;
                }
                dVar.f6733y = b;
            }
            b = C1324c.m18603d(context, str3);
            if (TextUtils.isEmpty(b)) {
                str = "NotificationHelper";
                str2 = "Get developer picture failed, show basic notification only.";
                Logger.m18387ww(str, str2);
                return;
            }
            dVar.f6733y = b;
        }
    }
}
