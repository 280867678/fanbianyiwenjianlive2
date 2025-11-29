package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.p416ut.device.AidConstants;
import com.pili.pldroid.player.AVOptions;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6340bh;
import com.xiaomi.push.C6501g;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.Notification$BuilderC6453em;
import com.xiaomi.push.Notification$BuilderC6454en;
import com.xiaomi.push.Notification$BuilderC6455eo;
import com.xiaomi.push.service.C6660an;
import com.zhihu.matisse.filter.Filter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.xiaomi.push.service.ac */
/* loaded from: classes2.dex */
public class C6644ac {

    /* renamed from: a */
    public static long f25831a;

    /* renamed from: a */
    private static volatile AbstractC6654aj f25832a;

    /* renamed from: a */
    private static final LinkedList<Pair<Integer, C6567ib>> f25833a = new LinkedList<>();

    /* renamed from: a */
    private static ExecutorService f25834a = Executors.newCachedThreadPool();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.service.ac$a */
    /* loaded from: classes2.dex */
    public static class CallableC6645a implements Callable<Bitmap> {

        /* renamed from: a */
        private Context f25835a;

        /* renamed from: a */
        private String f25836a;

        /* renamed from: a */
        private boolean f25837a;

        public CallableC6645a(String str, Context context, boolean z) {
            this.f25835a = context;
            this.f25836a = str;
            this.f25837a = z;
        }

        /* renamed from: a */
        public Bitmap call() {
            String str;
            Bitmap bitmap = null;
            if (!TextUtils.isEmpty(this.f25836a)) {
                if (this.f25836a.startsWith("http")) {
                    C6660an.C6662b a = C6660an.m717a(this.f25835a, this.f25836a, this.f25837a);
                    if (a != null) {
                        return a.f25869a;
                    }
                } else {
                    bitmap = C6660an.m718a(this.f25835a, this.f25836a);
                    if (bitmap != null) {
                        return bitmap;
                    }
                }
                str = "Failed get online picture/icon resource";
            } else {
                str = "Failed get online picture/icon resource cause picUrl is empty";
            }
            AbstractC6188c.m3173a(str);
            return bitmap;
        }
    }

    /* renamed from: com.xiaomi.push.service.ac$b */
    /* loaded from: classes2.dex */
    public static class C6646b {

        /* renamed from: a */
        long f25838a = 0;

        /* renamed from: a */
        Notification f25839a;
    }

    /* renamed from: com.xiaomi.push.service.ac$c */
    /* loaded from: classes2.dex */
    public static class C6647c {

        /* renamed from: a */
        public long f25840a = 0;

        /* renamed from: a */
        public String f25841a;
    }

    /* renamed from: a */
    static int m803a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Filter.MAX);
    }

    /* renamed from: a */
    private static int m796a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    /* renamed from: a */
    private static int m794a(Context context, String str, Map<String, String> map) {
        ComponentName a;
        Intent a2 = m791a(context, str, map, "notify_effect", "intent_uri", "class_name", "web_uri");
        if (a2 == null || (a = C6722g.m535a(context, a2)) == null) {
            return 0;
        }
        return a.hashCode();
    }

    /* renamed from: a */
    private static int m780a(Map<String, String> map) {
        String str = map == null ? null : map.get(AVOptions.KEY_PREPARE_TIMEOUT);
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a */
    private static Notification m816a(Notification notification) {
        Object a = C6340bh.m2551a(notification, "extraNotification");
        if (a != null) {
            C6340bh.m2549a(a, "setCustomizedIcon", true);
        }
        return notification;
    }

    /* renamed from: a */
    private static Notification m814a(Notification notification, String str) {
        try {
            Field declaredField = Notification.class.getDeclaredField("extraNotification");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(notification);
            Method declaredMethod = obj.getClass().getDeclaredMethod("setTargetPkg", CharSequence.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj, str);
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
        return notification;
    }

    /* renamed from: a */
    private static PendingIntent m809a(Context context, C6567ib ibVar, String str, byte[] bArr, int i) {
        return m808a(context, ibVar, str, bArr, i, 0, m810a(context, ibVar, str));
    }

    /* renamed from: a */
    private static PendingIntent m808a(Context context, C6567ib ibVar, String str, byte[] bArr, int i, int i2, boolean z) {
        Intent intent;
        int i3 = m767c(ibVar) ? AidConstants.EVENT_REQUEST_STARTED : m783a(ibVar) ? 3000 : -1;
        String str2 = "";
        C6557hs a = ibVar.m1311a();
        if (a != null) {
            str2 = a.m1518a();
        }
        boolean a2 = m783a(ibVar);
        if (a == null || TextUtils.isEmpty(a.f25217e)) {
            if (a2) {
                intent = new Intent();
                intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
                intent.putExtra("mipush_payload", bArr);
                intent.putExtra("mipush_notified", true);
                intent.addCategory(String.valueOf(i));
                intent.addCategory(String.valueOf(str2));
            } else {
                intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
                intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
                intent.putExtra("mipush_payload", bArr);
                intent.putExtra("mipush_notified", true);
                intent.addCategory(String.valueOf(i));
                intent.addCategory(String.valueOf(str2));
            }
            intent.putExtra("notification_click_button", i2);
            intent.putExtra("messageId", str2);
            intent.putExtra("eventMessageType", i3);
            if (a2 || !z) {
                m812a(context, intent, ibVar, a);
                return PendingIntent.getService(context, 0, intent, 134217728);
            }
            Intent intent2 = new Intent();
            intent2.setComponent(m782a(str));
            intent2.addFlags(276824064);
            intent2.putExtra("mipush_serviceIntent", intent);
            intent2.addCategory(String.valueOf(i));
            intent2.addCategory(String.valueOf(str2));
            intent2.addCategory(String.valueOf(i2));
            m812a(context, intent2, ibVar, a);
            m788a(intent2);
            return PendingIntent.getActivity(context, 0, intent2, 134217728);
        }
        Intent intent3 = new Intent("android.intent.action.VIEW");
        intent3.setData(Uri.parse(a.f25217e));
        intent3.addFlags(268435456);
        intent3.putExtra("messageId", str2);
        intent3.putExtra("eventMessageType", i3);
        return PendingIntent.getActivity(context, 0, intent3, 134217728);
    }

    /* renamed from: a */
    private static PendingIntent m797a(Context context, String str, C6567ib ibVar, byte[] bArr, int i, int i2) {
        Map<String, String> a = ibVar.m1311a().m1517a();
        if (a == null) {
            return null;
        }
        boolean a2 = m810a(context, ibVar, str);
        if (a2) {
            return m808a(context, ibVar, str, bArr, i, i2, a2);
        }
        Intent a3 = m792a(context, str, a, i2);
        if (a3 != null) {
            return PendingIntent.getActivity(context, 0, a3, 134217728);
        }
        return null;
    }

    /* renamed from: a */
    public static ComponentName m782a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* renamed from: a */
    public static Intent m792a(Context context, String str, Map<String, String> map, int i) {
        String str2;
        String str3;
        String str4;
        String str5;
        switch (i) {
            case 1:
                str2 = "notification_style_button_left_notify_effect";
                str3 = "notification_style_button_left_intent_uri";
                str4 = "notification_style_button_left_intent_class";
                str5 = "notification_style_button_left_web_uri";
                break;
            case 2:
                str2 = "notification_style_button_mid_notify_effect";
                str3 = "notification_style_button_mid_intent_uri";
                str4 = "notification_style_button_mid_intent_class";
                str5 = "notification_style_button_mid_web_uri";
                break;
            case 3:
                str2 = "notification_style_button_right_notify_effect";
                str3 = "notification_style_button_right_intent_uri";
                str4 = "notification_style_button_right_intent_class";
                str5 = "notification_style_button_right_web_uri";
                break;
            case 4:
                str2 = "notification_colorful_button_notify_effect";
                str3 = "notification_colorful_button_intent_uri";
                str4 = "notification_colorful_button_intent_class";
                str5 = "notification_colorful_button_web_uri";
                break;
            default:
                return null;
        }
        return m791a(context, str, map, str2, str3, str4, str5);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0110  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.content.Intent m791a(android.content.Context r2, java.lang.String r3, java.util.Map<java.lang.String, java.lang.String> r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6644ac.m791a(android.content.Context, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String):android.content.Intent");
    }

    /* renamed from: a */
    private static Bitmap m813a(Context context, int i) {
        return m787a(context.getResources().getDrawable(i));
    }

    /* renamed from: a */
    private static Bitmap m790a(Context context, String str, boolean z) {
        Future submit = f25834a.submit(new CallableC6645a(str, context, z));
        try {
            try {
                Bitmap bitmap = (Bitmap) submit.get(180L, TimeUnit.SECONDS);
                return bitmap == null ? bitmap : bitmap;
            } finally {
                submit.cancel(true);
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            AbstractC6188c.m3170a(e);
            submit.cancel(true);
            return null;
        }
    }

    /* renamed from: a */
    public static Bitmap m787a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int i = 1;
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight > 0) {
            i = intrinsicHeight;
        }
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    private static RemoteViews m807a(Context context, C6567ib ibVar, byte[] bArr) {
        C6557hs a = ibVar.m1311a();
        String a2 = m784a(ibVar);
        if (!(a == null || a.m1517a() == null)) {
            Map<String, String> a3 = a.m1517a();
            String str = a3.get("layout_name");
            String str2 = a3.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(a2);
                    int identifier = resourcesForApplication.getIdentifier(str, "layout", a2);
                    if (identifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(a2, identifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("text")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("text");
                            Iterator<String> keys = jSONObject2.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                String string = jSONObject2.getString(next);
                                int identifier2 = resourcesForApplication.getIdentifier(next, "id", a2);
                                if (identifier2 > 0) {
                                    remoteViews.setTextViewText(identifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                            Iterator<String> keys2 = jSONObject3.keys();
                            while (keys2.hasNext()) {
                                String next2 = keys2.next();
                                String string2 = jSONObject3.getString(next2);
                                int identifier3 = resourcesForApplication.getIdentifier(next2, "id", a2);
                                int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", a2);
                                if (identifier3 > 0) {
                                    remoteViews.setImageViewResource(identifier3, identifier4);
                                }
                            }
                        }
                        if (jSONObject.has("time")) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject("time");
                            Iterator<String> keys3 = jSONObject4.keys();
                            while (keys3.hasNext()) {
                                String next3 = keys3.next();
                                String string3 = jSONObject4.getString(next3);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int identifier5 = resourcesForApplication.getIdentifier(next3, "id", a2);
                                if (identifier5 > 0) {
                                    remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e) {
                        AbstractC6188c.m3170a(e);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    AbstractC6188c.m3170a(e2);
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    private static C6302ai.AbstractRunnableC6303a m799a(Context context, String str, int i, String str2, Notification notification) {
        return new C6649ae(i, str2, context, str, notification);
    }

    @TargetApi(16)
    /* renamed from: a */
    private static Notification$BuilderC6454en m804a(Context context, C6567ib ibVar, byte[] bArr, String str, int i) {
        PendingIntent a;
        String a2 = m784a(ibVar);
        Map<String, String> a3 = ibVar.m1311a().m1517a();
        String str2 = a3.get("notification_style_type");
        Notification$BuilderC6454en a4 = (!C6613l.m933a(context) || f25832a == null) ? null : f25832a.m753a(context, i, a2, a3);
        if (a4 != null) {
            a4.mo2006a(a3);
            return a4;
        } else if (Build.VERSION.SDK_INT >= 16 && "2".equals(str2)) {
            Notification$BuilderC6454en enVar = new Notification$BuilderC6454en(context);
            Bitmap a5 = TextUtils.isEmpty(a3.get("notification_bigPic_uri")) ? null : m790a(context, a3.get("notification_bigPic_uri"), false);
            if (a5 == null) {
                AbstractC6188c.m3173a("can not get big picture.");
                return enVar;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(enVar);
            bigPictureStyle.bigPicture(a5);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            enVar.setStyle(bigPictureStyle);
            return enVar;
        } else if (Build.VERSION.SDK_INT >= 16 && "1".equals(str2)) {
            Notification$BuilderC6454en enVar2 = new Notification$BuilderC6454en(context);
            enVar2.setStyle(new Notification.BigTextStyle().bigText(str));
            return enVar2;
        } else if ("4".equals(str2) && C6613l.m933a(context)) {
            Notification$BuilderC6453em emVar = new Notification$BuilderC6453em(context, a2);
            if (!TextUtils.isEmpty(a3.get("notification_banner_image_uri"))) {
                emVar.mo26329a(m790a(context, a3.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(a3.get("notification_banner_icon_uri"))) {
                emVar.m2027b(m790a(context, a3.get("notification_banner_icon_uri"), false));
            }
            emVar.mo2006a(a3);
            return emVar;
        } else if (!"3".equals(str2) || !C6613l.m933a(context)) {
            return new Notification$BuilderC6454en(context);
        } else {
            Notification$BuilderC6455eo eoVar = new Notification$BuilderC6455eo(context, i, a2);
            if (!TextUtils.isEmpty(a3.get("notification_colorful_button_text")) && (a = m797a(context, a2, ibVar, bArr, i, 4)) != null) {
                eoVar.m2020a(a3.get("notification_colorful_button_text"), a).m2019a(a3.get("notification_colorful_button_bg_color"));
            }
            if (!TextUtils.isEmpty(a3.get("notification_colorful_bg_color"))) {
                eoVar.m2018b(a3.get("notification_colorful_bg_color"));
            } else if (!TextUtils.isEmpty(a3.get("notification_colorful_bg_image_uri"))) {
                eoVar.mo26329a(m790a(context, a3.get("notification_colorful_bg_image_uri"), false));
            }
            eoVar.mo2006a(a3);
            return eoVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027e  */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.xiaomi.push.service.C6644ac.C6646b m805a(android.content.Context r26, com.xiaomi.push.C6567ib r27, byte[] r28, android.widget.RemoteViews r29, android.app.PendingIntent r30, int r31) {
        /*
            Method dump skipped, instructions count: 1230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6644ac.m805a(android.content.Context, com.xiaomi.push.ib, byte[], android.widget.RemoteViews, android.app.PendingIntent, int):com.xiaomi.push.service.ac$b");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0321 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x045c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x030f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xiaomi.push.service.C6644ac.C6647c m806a(android.content.Context r20, com.xiaomi.push.C6567ib r21, byte[] r22) {
        /*
            Method dump skipped, instructions count: 1141
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6644ac.m806a(android.content.Context, com.xiaomi.push.ib, byte[]):com.xiaomi.push.service.ac$c");
    }

    /* renamed from: a */
    private static String m793a(Context context, String str, Map<String, String> map) {
        return (map == null || TextUtils.isEmpty(map.get("channel_name"))) ? C6501g.m1800b(context, str) : map.get("channel_name");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m784a(C6567ib ibVar) {
        C6557hs a;
        if (!(!"com.xiaomi.xmsf".equals(ibVar.f25379b) || (a = ibVar.m1311a()) == null || a.m1517a() == null)) {
            String str = a.m1517a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ibVar.f25379b;
    }

    /* renamed from: a */
    private static String m778a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* renamed from: a */
    private static void m815a(Notification notification, int i) {
        Object a = C6340bh.m2551a(notification, "extraNotification");
        if (a != null) {
            C6340bh.m2549a(a, "setMessageCount", Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    private static void m812a(Context context, Intent intent, C6567ib ibVar, C6557hs hsVar) {
        if (ibVar != null && hsVar != null) {
            String a = m778a(hsVar.m1517a(), "notify_effect");
            if (TextUtils.isEmpty(a)) {
                return;
            }
            if (AbstractC6681az.f25937a.equals(a) || AbstractC6681az.f25938b.equals(a) || AbstractC6681az.f25939c.equals(a)) {
                intent.putExtra("local_paid", ibVar.f25375a);
                if (!TextUtils.isEmpty(ibVar.f25379b)) {
                    intent.putExtra("target_package", ibVar.f25379b);
                }
                intent.putExtra("job_key", m778a(hsVar.m1517a(), "jobkey"));
                intent.putExtra("target_component", m794a(context, ibVar.f25379b, hsVar.m1517a()));
            }
        }
    }

    /* renamed from: a */
    public static void m802a(Context context, String str) {
        m800a(context, str, -1);
    }

    /* renamed from: a */
    public static void m800a(Context context, String str, int i) {
        C6663ao a = C6663ao.m702a(context, str);
        int hashCode = ((str.hashCode() / 10) * 10) + i;
        LinkedList linkedList = new LinkedList();
        if (i >= 0) {
            a.m708a(hashCode);
        }
        synchronized (f25833a) {
            Iterator<Pair<Integer, C6567ib>> it2 = f25833a.iterator();
            while (it2.hasNext()) {
                Pair<Integer, C6567ib> next = it2.next();
                C6567ib ibVar = (C6567ib) next.second;
                if (ibVar != null) {
                    String a2 = m784a(ibVar);
                    if (i >= 0) {
                        if (hashCode == ((Integer) next.first).intValue() && TextUtils.equals(a2, str)) {
                            linkedList.add(next);
                        }
                    } else if (i == -1 && TextUtils.equals(a2, str)) {
                        a.m708a(((Integer) next.first).intValue());
                        linkedList.add(next);
                    }
                }
            }
            if (f25833a != null) {
                f25833a.removeAll(linkedList);
                m789a(context, linkedList);
            }
        }
    }

    /* renamed from: a */
    public static void m795a(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            LinkedList linkedList = new LinkedList();
            synchronized (f25833a) {
                Iterator<Pair<Integer, C6567ib>> it2 = f25833a.iterator();
                while (it2.hasNext()) {
                    Pair<Integer, C6567ib> next = it2.next();
                    C6567ib ibVar = (C6567ib) next.second;
                    if (ibVar != null) {
                        String a = m784a(ibVar);
                        C6557hs a2 = ibVar.m1311a();
                        if (a2 != null && TextUtils.equals(a, str)) {
                            String c = a2.m1498c();
                            String d = a2.m1493d();
                            if (!TextUtils.isEmpty(c) && !TextUtils.isEmpty(d) && m781a(str2, c) && m781a(str3, d)) {
                                C6663ao.m702a(context, str).m708a(((Integer) next.first).intValue());
                                linkedList.add(next);
                            }
                        }
                    }
                }
                if (f25833a != null) {
                    f25833a.removeAll(linkedList);
                    m789a(context, linkedList);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m789a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList != null && linkedList.size() > 0) {
            C6699bm.m568a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
        }
    }

    /* renamed from: a */
    private static void m788a(Intent intent) {
        try {
            Method declaredMethod = intent.getClass().getDeclaredMethod("addMiuiFlags", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(intent, 2);
        } catch (Exception e) {
            AbstractC6188c.m3168b("insert flags error " + e);
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    private static void m786a(Notification$BuilderC6454en enVar, Context context, String str, C6567ib ibVar, byte[] bArr, int i) {
        PendingIntent a;
        PendingIntent a2;
        PendingIntent a3;
        Map<String, String> a4 = ibVar.m1311a().m1517a();
        if (!TextUtils.equals("3", a4.get("notification_style_type")) && !TextUtils.equals("4", a4.get("notification_style_type"))) {
            if (!TextUtils.isEmpty(a4.get("notification_style_button_left_name")) && (a3 = m797a(context, str, ibVar, bArr, i, 1)) != null) {
                enVar.addAction(0, a4.get("notification_style_button_left_name"), a3);
            }
            if (!TextUtils.isEmpty(a4.get("notification_style_button_mid_name")) && (a2 = m797a(context, str, ibVar, bArr, i, 2)) != null) {
                enVar.addAction(0, a4.get("notification_style_button_mid_name"), a2);
            }
            if (!TextUtils.isEmpty(a4.get("notification_style_button_right_name")) && (a = m797a(context, str, ibVar, bArr, i, 3)) != null) {
                enVar.addAction(0, a4.get("notification_style_button_right_name"), a);
            }
        }
    }

    /* renamed from: a */
    private static boolean m810a(Context context, C6567ib ibVar, String str) {
        if (ibVar != null && ibVar.m1311a() != null && ibVar.m1311a().m1517a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(ibVar.m1311a().m1517a().get("use_clicked_activity")) && C6722g.m536a(context, m782a(str));
        }
        AbstractC6188c.m3173a("should clicked activity params are null.");
        return false;
    }

    /* renamed from: a */
    public static boolean m801a(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && Arrays.asList(runningAppProcessInfo.pkgList).contains(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m785a(C6557hs hsVar) {
        if (hsVar == null) {
            return false;
        }
        String a = hsVar.m1518a();
        return !TextUtils.isEmpty(a) && a.length() == 22 && "satuigmo".indexOf(a.charAt(0)) >= 0;
    }

    /* renamed from: a */
    public static boolean m783a(C6567ib ibVar) {
        C6557hs a = ibVar.m1311a();
        return m785a(a) && a.m1481l();
    }

    /* renamed from: a */
    private static boolean m781a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* renamed from: a */
    public static boolean m779a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L_0x0072;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L_0x0072;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String[] m811a(android.content.Context r3, com.xiaomi.push.C6557hs r4) {
        /*
            java.lang.String r0 = r4.m1498c()
            java.lang.String r1 = r4.m1493d()
            java.util.Map r4 = r4.m1517a()
            if (r4 == 0) goto L_0x0073
            android.content.res.Resources r2 = r3.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r2 = (float) r2
            float r2 = r2 / r3
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r3
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            int r3 = r3.intValue()
            r2 = 320(0x140, float:4.48E-43)
            if (r3 > r2) goto L_0x0051
            java.lang.String r3 = "title_short"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L_0x0042
            r0 = r3
        L_0x0042:
            java.lang.String r3 = "description_short"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L_0x0073
            goto L_0x0072
        L_0x0051:
            r2 = 360(0x168, float:5.04E-43)
            if (r3 <= r2) goto L_0x0073
            java.lang.String r3 = "title_long"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L_0x0064
            r0 = r3
        L_0x0064:
            java.lang.String r3 = "description_long"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L_0x0073
        L_0x0072:
            r1 = r3
        L_0x0073:
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]
            r4 = 0
            r3[r4] = r0
            r4 = 1
            r3[r4] = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6644ac.m811a(android.content.Context, com.xiaomi.push.hs):java.lang.String[]");
    }

    /* renamed from: b */
    private static int m776b(Context context, String str) {
        int a = m796a(context, str, "mipush_notification");
        int a2 = m796a(context, str, "mipush_small_notification");
        if (a <= 0) {
            a = a2 > 0 ? a2 : context.getApplicationInfo().icon;
        }
        return (a != 0 || Build.VERSION.SDK_INT < 9) ? a : context.getApplicationInfo().logo;
    }

    /* renamed from: b */
    private static int m769b(Map<String, String> map) {
        if (map == null) {
            return 3;
        }
        String str = map.get("channel_importance");
        if (TextUtils.isEmpty(str)) {
            return 3;
        }
        try {
            AbstractC6188c.m3165c("importance=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            AbstractC6188c.m3163d("parsing channel importance error: " + e);
            return 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m777b(int i, String str) {
        return "n_top_update_" + i + "_" + str;
    }

    /* renamed from: b */
    public static String m771b(C6567ib ibVar) {
        return m783a(ibVar) ? "E100002" : m767c(ibVar) ? "E100000" : m770b(ibVar) ? "E100001" : m765d(ibVar) ? "E100003" : "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m775b(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m773b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(19)
    /* renamed from: b */
    public static void m772b(Context context, String str, int i, String str2, Notification notification) {
        boolean z;
        Notification notification2 = notification;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && C6663ao.m702a(context, str) != null && Build.VERSION.SDK_INT >= 26) {
            C6663ao a = C6663ao.m702a(context, str);
            if (notification2 == null) {
                List<StatusBarNotification> b = a.m691b();
                if (b != null) {
                    Iterator<StatusBarNotification> it2 = b.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            notification2 = null;
                            break;
                        }
                        StatusBarNotification next = it2.next();
                        Notification notification3 = next.getNotification();
                        String string = notification3.extras.getString("message_id");
                        if (i == next.getId() && str2.equals(string)) {
                            notification2 = notification3;
                            break;
                        }
                    }
                    z = false;
                } else {
                    return;
                }
            } else if (str2.equals(notification2.extras.getString("message_id"))) {
                z = true;
            } else {
                return;
            }
            if (notification2 != null) {
                if (notification2.getGroupAlertBehavior() != 1) {
                    C6340bh.m2550a((Object) notification2, "mGroupAlertBehavior", (Object) 1);
                }
                long currentTimeMillis = System.currentTimeMillis();
                long j = notification2.extras.getLong("mipush_org_when", 0L);
                int i2 = notification2.extras.getInt("mipush_n_top_fre", 0);
                int i3 = notification2.extras.getInt("mipush_n_top_prd", 0);
                if (i3 > 0 && i3 >= i2) {
                    long j2 = (i3 * AidConstants.EVENT_REQUEST_STARTED) + j;
                    if (j >= currentTimeMillis || currentTimeMillis >= j2) {
                        i3 = 0;
                    } else if (i2 > 0) {
                        int min = (int) Math.min((j2 - currentTimeMillis) / 1000, i2);
                        if (min > 0 && !z) {
                            notification2.when = currentTimeMillis;
                            AbstractC6188c.m3173a("update top notification: " + str2);
                            a.m707a(i, notification2);
                        }
                        i3 = min;
                    }
                    if (i3 > 0) {
                        AbstractC6188c.m3173a("schedule top notification next update delay: " + i3);
                        C6302ai.m2687a(context).m2675a(m777b(i, str2));
                        C6302ai.m2687a(context).m2674b(m799a(context, str, i, str2, (Notification) null), i3);
                        return;
                    }
                    String a2 = C6655ak.m743a(a);
                    Notification.Builder recoverBuilder = Notification.Builder.recoverBuilder(context, notification2);
                    recoverBuilder.setChannelId(a2);
                    recoverBuilder.setPriority(0);
                    AbstractC6188c.m3173a("update top notification to common: " + str2);
                    a.m707a(i, recoverBuilder.build());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m774b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    /* renamed from: b */
    public static boolean m770b(C6567ib ibVar) {
        C6557hs a = ibVar.m1311a();
        return m785a(a) && a.f25210b == 1 && !m783a(ibVar);
    }

    /* renamed from: b */
    private static boolean m768b(Map<String, String> map) {
        if (map != null) {
            String str = map.get("notification_top_repeat");
            if (!TextUtils.isEmpty(str)) {
                boolean parseBoolean = Boolean.parseBoolean(str);
                AbstractC6188c.m3165c("top notification' repeat is " + parseBoolean);
                return parseBoolean;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static int m766c(Map<String, String> map) {
        if (map == null) {
            return 0;
        }
        String str = map.get("notification_priority");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            AbstractC6188c.m3165c("priority=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            AbstractC6188c.m3163d("parsing notification priority error: " + e);
            return 0;
        }
    }

    /* renamed from: c */
    public static boolean m767c(C6567ib ibVar) {
        C6557hs a = ibVar.m1311a();
        return m785a(a) && a.f25210b == 0 && !m783a(ibVar);
    }

    /* renamed from: d */
    private static int m764d(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_frequency");
            if (!TextUtils.isEmpty(str)) {
                try {
                    AbstractC6188c.m3165c("fre of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    AbstractC6188c.m3163d("parsing top notification frequency error: " + e);
                }
                return Math.max(0, i);
            }
        }
        i = 0;
        return Math.max(0, i);
    }

    /* renamed from: d */
    public static boolean m765d(C6567ib ibVar) {
        return ibVar.m1312a() == EnumC6544hf.Registration;
    }

    /* renamed from: e */
    private static int m762e(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_period");
            if (!TextUtils.isEmpty(str)) {
                try {
                    AbstractC6188c.m3165c("prd of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    AbstractC6188c.m3163d("parsing top notification period error: " + e);
                }
                return Math.max(0, i);
            }
        }
        i = 0;
        return Math.max(0, i);
    }

    /* renamed from: e */
    public static boolean m763e(C6567ib ibVar) {
        return m783a(ibVar) || m767c(ibVar) || m770b(ibVar);
    }
}
