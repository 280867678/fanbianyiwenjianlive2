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
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16793an;
import com.xiaomi.push.C16978g;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.Notification$BuilderC16906ds;
import com.xiaomi.push.Notification$BuilderC16907dt;
import com.xiaomi.push.Notification$BuilderC16908du;
import com.xiaomi.push.service.C17213p;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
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

/* renamed from: com.xiaomi.push.service.e */
/* loaded from: classes3.dex */
public class C17197e {

    /* renamed from: a */
    public static long f54751a;

    /* renamed from: b */
    private static final LinkedList<Pair<Integer, C17045ib>> f54752b = new LinkedList<>();

    /* renamed from: c */
    private static ExecutorService f54753c = Executors.newCachedThreadPool();

    /* renamed from: d */
    private static volatile AbstractC17207l f54754d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.service.e$a */
    /* loaded from: classes3.dex */
    public static class CallableC17198a implements Callable<Bitmap> {

        /* renamed from: a */
        private String f54755a;

        /* renamed from: b */
        private Context f54756b;

        /* renamed from: c */
        private boolean f54757c;

        public CallableC17198a(String str, Context context, boolean z) {
            this.f54756b = context;
            this.f54755a = str;
            this.f54757c = z;
        }

        /* renamed from: a */
        public Bitmap call() {
            Bitmap bitmap = null;
            if (!TextUtils.isEmpty(this.f54755a)) {
                if (this.f54755a.startsWith("http")) {
                    C17213p.C17215b a = C17213p.m19142a(this.f54756b, this.f54755a, this.f54757c);
                    if (a != null) {
                        return a.f54789a;
                    }
                } else {
                    bitmap = C17213p.m19143a(this.f54756b, this.f54755a);
                    if (bitmap != null) {
                        return bitmap;
                    }
                }
                AbstractC16662c.m22023a("Failed get online picture/icon resource");
                return bitmap;
            }
            AbstractC16662c.m22023a("Failed get online picture/icon resource cause picUrl is empty");
            return null;
        }
    }

    /* renamed from: com.xiaomi.push.service.e$b */
    /* loaded from: classes3.dex */
    public static class C17199b {

        /* renamed from: a */
        Notification f54758a;

        /* renamed from: b */
        long f54759b = 0;
    }

    /* renamed from: com.xiaomi.push.service.e$c */
    /* loaded from: classes3.dex */
    public static class C17200c {

        /* renamed from: a */
        public String f54760a;

        /* renamed from: b */
        public long f54761b = 0;
    }

    /* renamed from: a */
    private static int m19227a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    /* renamed from: a */
    private static int m19225a(Context context, String str, Map<String, String> map) {
        ComponentName a;
        Intent a2 = m19223a(context, str, map, "notify_effect", "intent_uri", "class_name", "web_uri");
        if (a2 == null || (a = C17169bk.m19351a(context, a2)) == null) {
            return 0;
        }
        return a.hashCode();
    }

    /* renamed from: a */
    private static Notification m19243a(Notification notification) {
        Object a = C16793an.m21384a(notification, "extraNotification");
        if (a != null) {
            C16793an.m21382a(a, "setCustomizedIcon", true);
        }
        return notification;
    }

    /* renamed from: a */
    private static Notification m19241a(Notification notification, String str) {
        try {
            Field declaredField = Notification.class.getDeclaredField("extraNotification");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(notification);
            Method declaredMethod = obj.getClass().getDeclaredMethod("setTargetPkg", CharSequence.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj, str);
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
        return notification;
    }

    /* renamed from: a */
    private static PendingIntent m19236a(Context context, C17045ib ibVar, String str, byte[] bArr, int i) {
        return m19235a(context, ibVar, str, bArr, i, 0, m19237a(context, ibVar, str));
    }

    /* renamed from: a */
    private static PendingIntent m19235a(Context context, C17045ib ibVar, String str, byte[] bArr, int i, int i2, boolean z) {
        Intent intent;
        int i3 = m19198d(ibVar) ? 1000 : m19205b(ibVar) ? 3000 : -1;
        C17035hs a = ibVar.m20015a();
        String a2 = a != null ? a.m20184a() : "";
        boolean b = m19205b(ibVar);
        if (a == null || TextUtils.isEmpty(a.f53924e)) {
            if (b) {
                intent = new Intent();
                intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
                intent.putExtra("mipush_payload", bArr);
                intent.putExtra("mipush_notified", true);
                intent.addCategory(String.valueOf(i));
                intent.addCategory(String.valueOf(a2));
            } else {
                intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
                intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
                intent.putExtra("mipush_payload", bArr);
                intent.putExtra("mipush_notified", true);
                intent.addCategory(String.valueOf(i));
                intent.addCategory(String.valueOf(a2));
            }
            intent.putExtra("notification_click_button", i2);
            intent.putExtra("messageId", a2);
            intent.putExtra("eventMessageType", i3);
            if (b || !z) {
                m19239a(context, intent, ibVar, a);
                return PendingIntent.getService(context, 0, intent, 134217728);
            }
            Intent intent2 = new Intent();
            intent2.setComponent(m19215a(str));
            intent2.addFlags(276824064);
            intent2.putExtra("mipush_serviceIntent", intent);
            intent2.addCategory(String.valueOf(i));
            intent2.addCategory(String.valueOf(a2));
            intent2.addCategory(String.valueOf(i2));
            m19239a(context, intent2, ibVar, a);
            m19220a(intent2);
            return PendingIntent.getActivity(context, 0, intent2, 134217728);
        }
        Intent intent3 = new Intent("android.intent.action.VIEW");
        intent3.setData(Uri.parse(a.f53924e));
        intent3.addFlags(C16398a.f51297ad);
        intent3.putExtra("messageId", a2);
        intent3.putExtra("eventMessageType", i3);
        return PendingIntent.getActivity(context, 0, intent3, 134217728);
    }

    /* renamed from: a */
    private static PendingIntent m19228a(Context context, String str, C17045ib ibVar, byte[] bArr, int i, int i2) {
        Map<String, String> a = ibVar.m20015a().m20183a();
        if (a == null) {
            return null;
        }
        boolean a2 = m19237a(context, ibVar, str);
        if (a2) {
            return m19235a(context, ibVar, str, bArr, i, i2, a2);
        }
        Intent a3 = m19224a(context, str, a, i2);
        if (a3 != null) {
            return PendingIntent.getActivity(context, 0, a3, 134217728);
        }
        return null;
    }

    /* renamed from: a */
    public static ComponentName m19215a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* renamed from: a */
    public static Intent m19224a(Context context, String str, Map<String, String> map, int i) {
        String str2;
        String str3;
        String str4;
        String str5;
        if (i == 1) {
            str2 = "notification_style_button_left_notify_effect";
            str3 = "notification_style_button_left_intent_uri";
            str4 = "notification_style_button_left_intent_class";
            str5 = "notification_style_button_left_web_uri";
        } else if (i == 2) {
            str2 = "notification_style_button_mid_notify_effect";
            str3 = "notification_style_button_mid_intent_uri";
            str4 = "notification_style_button_mid_intent_class";
            str5 = "notification_style_button_mid_web_uri";
        } else if (i == 3) {
            str2 = "notification_style_button_right_notify_effect";
            str3 = "notification_style_button_right_intent_uri";
            str4 = "notification_style_button_right_intent_class";
            str5 = "notification_style_button_right_web_uri";
        } else if (i != 4) {
            return null;
        } else {
            str2 = "notification_colorful_button_notify_effect";
            str3 = "notification_colorful_button_intent_uri";
            str4 = "notification_colorful_button_intent_class";
            str5 = "notification_colorful_button_web_uri";
        }
        return m19223a(context, str, map, str2, str3, str4, str5);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x010a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.content.Intent m19223a(android.content.Context r3, java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17197e.m19223a(android.content.Context, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String):android.content.Intent");
    }

    /* renamed from: a */
    private static Bitmap m19240a(Context context, int i) {
        return m19219a(context.getResources().getDrawable(i));
    }

    /* renamed from: a */
    private static Bitmap m19222a(Context context, String str, boolean z) {
        Future submit = f54753c.submit(new CallableC17198a(str, context, z));
        try {
            try {
                Bitmap bitmap = (Bitmap) submit.get(180L, TimeUnit.SECONDS);
                return bitmap == null ? bitmap : bitmap;
            } finally {
                submit.cancel(true);
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            AbstractC16662c.m22020a(e);
            submit.cancel(true);
            return null;
        }
    }

    /* renamed from: a */
    public static Bitmap m19219a(Drawable drawable) {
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

    @TargetApi(16)
    /* renamed from: a */
    private static Notification$BuilderC16907dt m19232a(Context context, C17045ib ibVar, byte[] bArr, String str, int i) {
        PendingIntent a;
        String a2 = m19216a(ibVar);
        Map<String, String> a3 = ibVar.m20015a().m20183a();
        String str2 = a3.get("notification_style_type");
        Notification$BuilderC16907dt b = (!C17063it.m19710a(context) || f54754d == null) ? null : f54754d.m19176b(context, i, a2, a3);
        if (b != null) {
            b.mo20767a(a3);
            return b;
        } else if (Build.VERSION.SDK_INT >= 16 && "2".equals(str2)) {
            Notification$BuilderC16907dt dtVar = new Notification$BuilderC16907dt(context);
            Bitmap a4 = TextUtils.isEmpty(a3.get("notification_bigPic_uri")) ? null : m19222a(context, a3.get("notification_bigPic_uri"), false);
            if (a4 == null) {
                AbstractC16662c.m22023a("can not get big picture.");
                return dtVar;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(dtVar);
            bigPictureStyle.bigPicture(a4);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            dtVar.setStyle(bigPictureStyle);
            return dtVar;
        } else if (Build.VERSION.SDK_INT >= 16 && "1".equals(str2)) {
            Notification$BuilderC16907dt dtVar2 = new Notification$BuilderC16907dt(context);
            dtVar2.setStyle(new Notification.BigTextStyle().bigText(str));
            return dtVar2;
        } else if ("4".equals(str2) && C17063it.m19710a(context)) {
            Notification$BuilderC16906ds dsVar = new Notification$BuilderC16906ds(context, a2);
            if (!TextUtils.isEmpty(a3.get("notification_banner_image_uri"))) {
                dsVar.m20788a(m19222a(context, a3.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(a3.get("notification_banner_icon_uri"))) {
                dsVar.m20786b(m19222a(context, a3.get("notification_banner_icon_uri"), false));
            }
            dsVar.mo20767a(a3);
            return dsVar;
        } else if (!"3".equals(str2) || !C17063it.m19710a(context)) {
            return new Notification$BuilderC16907dt(context);
        } else {
            Notification$BuilderC16908du duVar = new Notification$BuilderC16908du(context, i, a2);
            if (!TextUtils.isEmpty(a3.get("notification_colorful_button_text")) && (a = m19228a(context, a2, ibVar, bArr, i, 4)) != null) {
                duVar.m20778a(a3.get("notification_colorful_button_text"), a).m20777a(a3.get("notification_colorful_button_bg_color"));
            }
            if (!TextUtils.isEmpty(a3.get("notification_colorful_bg_color"))) {
                duVar.m20776b(a3.get("notification_colorful_bg_color"));
            } else if (!TextUtils.isEmpty(a3.get("notification_colorful_bg_image_uri"))) {
                duVar.m20780a(m19222a(context, a3.get("notification_colorful_bg_image_uri"), false));
            }
            duVar.mo20767a(a3);
            return duVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0278  */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.xiaomi.push.service.C17197e.C17199b m19233a(android.content.Context r25, com.xiaomi.push.C17045ib r26, byte[] r27, android.widget.RemoteViews r28, android.app.PendingIntent r29, int r30) {
        /*
            Method dump skipped, instructions count: 1214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17197e.m19233a(android.content.Context, com.xiaomi.push.ib, byte[], android.widget.RemoteViews, android.app.PendingIntent, int):com.xiaomi.push.service.e$b");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0322 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x045d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0310  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xiaomi.push.service.C17197e.C17200c m19234a(android.content.Context r20, com.xiaomi.push.C17045ib r21, byte[] r22) {
        /*
            Method dump skipped, instructions count: 1144
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17197e.m19234a(android.content.Context, com.xiaomi.push.ib, byte[]):com.xiaomi.push.service.e$c");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m19216a(C17045ib ibVar) {
        C17035hs a;
        if (!(!"com.xiaomi.xmsf".equals(ibVar.f54079b) || (a = ibVar.m20015a()) == null || a.m20183a() == null)) {
            String str = a.m20183a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ibVar.f54079b;
    }

    /* renamed from: a */
    private static String m19212a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* renamed from: a */
    private static void m19242a(Notification notification, int i) {
        Object a = C16793an.m21384a(notification, "extraNotification");
        if (a != null) {
            C16793an.m21382a(a, "setMessageCount", Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    private static void m19239a(Context context, Intent intent, C17045ib ibVar, C17035hs hsVar) {
        if (ibVar != null && hsVar != null) {
            String a = m19212a(hsVar.m20183a(), "notify_effect");
            if (TextUtils.isEmpty(a)) {
                return;
            }
            if (AbstractC17120aa.f54536a.equals(a) || AbstractC17120aa.f54537b.equals(a) || AbstractC17120aa.f54538c.equals(a)) {
                intent.putExtra("local_paid", ibVar.f54075a);
                if (!TextUtils.isEmpty(ibVar.f54079b)) {
                    intent.putExtra("target_package", ibVar.f54079b);
                }
                intent.putExtra("job_key", m19212a(hsVar.m20183a(), "jobkey"));
                intent.putExtra("target_component", m19225a(context, ibVar.f54079b, hsVar.m20183a()));
            }
        }
    }

    /* renamed from: a */
    public static void m19230a(Context context, String str, int i) {
        C17216q a = C17216q.m19132a(context, str);
        int hashCode = ((str.hashCode() / 10) * 10) + i;
        LinkedList linkedList = new LinkedList();
        if (i >= 0) {
            a.m19137a(hashCode);
        }
        synchronized (f54752b) {
            Iterator<Pair<Integer, C17045ib>> it2 = f54752b.iterator();
            while (it2.hasNext()) {
                Pair<Integer, C17045ib> next = it2.next();
                C17045ib ibVar = (C17045ib) next.second;
                if (ibVar != null) {
                    String a2 = m19216a(ibVar);
                    if (i >= 0) {
                        if (hashCode == ((Integer) next.first).intValue() && TextUtils.equals(a2, str)) {
                            linkedList.add(next);
                        }
                    } else if (i == -1 && TextUtils.equals(a2, str)) {
                        a.m19137a(((Integer) next.first).intValue());
                        linkedList.add(next);
                    }
                }
            }
            if (f54752b != null) {
                f54752b.removeAll(linkedList);
                m19221a(context, linkedList);
            }
        }
    }

    /* renamed from: a */
    public static void m19226a(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            LinkedList linkedList = new LinkedList();
            synchronized (f54752b) {
                Iterator<Pair<Integer, C17045ib>> it2 = f54752b.iterator();
                while (it2.hasNext()) {
                    Pair<Integer, C17045ib> next = it2.next();
                    C17045ib ibVar = (C17045ib) next.second;
                    if (ibVar != null) {
                        String a = m19216a(ibVar);
                        C17035hs a2 = ibVar.m20015a();
                        if (a2 != null && TextUtils.equals(a, str)) {
                            String c = a2.m20164c();
                            String d = a2.m20159d();
                            if (!TextUtils.isEmpty(c) && !TextUtils.isEmpty(d) && m19214a(str2, c) && m19214a(str3, d)) {
                                C17216q.m19132a(context, str).m19137a(((Integer) next.first).intValue());
                                linkedList.add(next);
                            }
                        }
                    }
                }
                if (f54752b != null) {
                    f54752b.removeAll(linkedList);
                    m19221a(context, linkedList);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m19221a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList != null && linkedList.size() > 0) {
            C17138ao.m19423a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
        }
    }

    /* renamed from: a */
    private static void m19220a(Intent intent) {
        try {
            Method declaredMethod = intent.getClass().getDeclaredMethod("addMiuiFlags", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(intent, 2);
        } catch (Exception e) {
            AbstractC16662c.m22018b("insert flags error " + e);
        }
    }

    @TargetApi(16)
    /* renamed from: a */
    private static void m19218a(Notification$BuilderC16907dt dtVar, Context context, String str, C17045ib ibVar, byte[] bArr, int i) {
        PendingIntent a;
        PendingIntent a2;
        PendingIntent a3;
        Map<String, String> a4 = ibVar.m20015a().m20183a();
        if (!TextUtils.equals("3", a4.get("notification_style_type")) && !TextUtils.equals("4", a4.get("notification_style_type"))) {
            if (!TextUtils.isEmpty(a4.get("notification_style_button_left_name")) && (a3 = m19228a(context, str, ibVar, bArr, i, 1)) != null) {
                dtVar.addAction(0, a4.get("notification_style_button_left_name"), a3);
            }
            if (!TextUtils.isEmpty(a4.get("notification_style_button_mid_name")) && (a2 = m19228a(context, str, ibVar, bArr, i, 2)) != null) {
                dtVar.addAction(0, a4.get("notification_style_button_mid_name"), a2);
            }
            if (!TextUtils.isEmpty(a4.get("notification_style_button_right_name")) && (a = m19228a(context, str, ibVar, bArr, i, 3)) != null) {
                dtVar.addAction(0, a4.get("notification_style_button_right_name"), a);
            }
        }
    }

    /* renamed from: a */
    private static boolean m19237a(Context context, C17045ib ibVar, String str) {
        if (ibVar != null && ibVar.m20015a() != null && ibVar.m20015a().m20183a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(ibVar.m20015a().m20183a().get("use_clicked_activity")) && C17169bk.m19352a(context, m19215a(str));
        }
        AbstractC16662c.m22023a("should clicked activity params are null.");
        return false;
    }

    /* renamed from: a */
    public static boolean m19231a(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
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
    private static boolean m19217a(C17035hs hsVar) {
        if (hsVar == null) {
            return false;
        }
        String a = hsVar.m20184a();
        return !TextUtils.isEmpty(a) && a.length() == 22 && "satuigmo".indexOf(a.charAt(0)) >= 0;
    }

    /* renamed from: a */
    private static boolean m19214a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* renamed from: a */
    public static boolean m19213a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
        r1 = r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String[] m19238a(android.content.Context r3, com.xiaomi.push.C17035hs r4) {
        /*
            java.lang.String r0 = r4.m20164c()
            java.lang.String r1 = r4.m20159d()
            java.util.Map r4 = r4.m20183a()
            if (r4 == 0) goto L73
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
            if (r3 > r2) goto L51
            java.lang.String r3 = "title_short"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L42
            r0 = r3
        L42:
            java.lang.String r3 = "description_short"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L73
            goto L72
        L51:
            r2 = 360(0x168, float:5.04E-43)
            if (r3 <= r2) goto L73
            java.lang.String r3 = "title_long"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L64
            r0 = r3
        L64:
            java.lang.String r3 = "description_long"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L73
        L72:
            r1 = r3
        L73:
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]
            r4 = 0
            r3[r4] = r0
            r4 = 1
            r3[r4] = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17197e.m19238a(android.content.Context, com.xiaomi.push.hs):java.lang.String[]");
    }

    /* renamed from: b */
    private static int m19204b(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    private static RemoteViews m19210b(Context context, C17045ib ibVar, byte[] bArr) {
        C17035hs a = ibVar.m20015a();
        String a2 = m19216a(ibVar);
        if (!(a == null || a.m20183a() == null)) {
            Map<String, String> a3 = a.m20183a();
            String str = a3.get("layout_name");
            String str2 = a3.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(a2);
                    int identifier = resourcesForApplication.getIdentifier(str, C6639b.f21514j, a2);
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
                        if (jSONObject.has(AopConstants.TIME_KEY)) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject(AopConstants.TIME_KEY);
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
                        AbstractC16662c.m22020a(e);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    AbstractC16662c.m22020a(e2);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m19211b(int i, String str) {
        return "n_top_update_" + i + AbstractC17582d.f55805a + str;
    }

    /* renamed from: b */
    private static String m19206b(Context context, String str, Map<String, String> map) {
        return (map == null || TextUtils.isEmpty(map.get("channel_name"))) ? C16978g.m20448f(context, str) : map.get("channel_name");
    }

    /* renamed from: b */
    public static void m19209b(Context context, String str) {
        m19230a(context, str, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m19208b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(19)
    /* renamed from: b */
    public static void m19207b(Context context, String str, int i, String str2, Notification notification) {
        boolean z;
        Notification notification2 = notification;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && C17216q.m19132a(context, str) != null && Build.VERSION.SDK_INT >= 26) {
            C17216q a = C17216q.m19132a(context, str);
            if (notification2 == null) {
                List<StatusBarNotification> e = a.m19118e();
                if (e != null) {
                    Iterator<StatusBarNotification> it2 = e.iterator();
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
                    C16793an.m21383a((Object) notification2, "mGroupAlertBehavior", (Object) 1);
                }
                long currentTimeMillis = System.currentTimeMillis();
                long j = notification2.extras.getLong("mipush_org_when", 0L);
                int i2 = notification2.extras.getInt("mipush_n_top_fre", 0);
                int i3 = notification2.extras.getInt("mipush_n_top_prd", 0);
                if (i3 > 0 && i3 >= i2) {
                    long j2 = (i3 * 1000) + j;
                    if (j >= currentTimeMillis || currentTimeMillis >= j2) {
                        i3 = 0;
                    } else if (i2 > 0) {
                        int min = (int) Math.min((j2 - currentTimeMillis) / 1000, i2);
                        if (min > 0 && !z) {
                            notification2.when = currentTimeMillis;
                            AbstractC16662c.m22023a("update top notification: " + str2);
                            a.m19136a(i, notification2);
                        }
                        i3 = min;
                    }
                    if (i3 > 0) {
                        AbstractC16662c.m22023a("schedule top notification next update delay: " + i3);
                        C17088m.m19613a(context).m19605a(m19211b(i, str2));
                        C17088m.m19613a(context).m19603b(m19202c(context, str, i, str2, null), i3);
                        return;
                    }
                    String a2 = C17208m.m19169a(a);
                    Notification.Builder recoverBuilder = Notification.Builder.recoverBuilder(context, notification2);
                    recoverBuilder.setChannelId(a2);
                    recoverBuilder.setPriority(0);
                    AbstractC16662c.m22023a("update top notification to common: " + str2);
                    a.m19136a(i, recoverBuilder.build());
                }
            }
        }
    }

    /* renamed from: b */
    public static boolean m19205b(C17045ib ibVar) {
        C17035hs a = ibVar.m20015a();
        return m19217a(a) && a.m20147l();
    }

    /* renamed from: c */
    static int m19203c(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    /* renamed from: c */
    private static int m19200c(Map<String, String> map) {
        if (map == null) {
            return 3;
        }
        String str = map.get("channel_importance");
        if (TextUtils.isEmpty(str)) {
            return 3;
        }
        try {
            AbstractC16662c.m22015c("importance=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            AbstractC16662c.m22013d("parsing channel importance error: " + e);
            return 3;
        }
    }

    /* renamed from: c */
    private static C17088m.AbstractRunnableC17089a m19202c(Context context, String str, int i, String str2, Notification notification) {
        return new C17202g(i, str2, context, str, notification);
    }

    /* renamed from: c */
    public static boolean m19201c(C17045ib ibVar) {
        C17035hs a = ibVar.m20015a();
        return m19217a(a) && a.f53917b == 1 && !m19205b(ibVar);
    }

    /* renamed from: d */
    private static int m19197d(Map<String, String> map) {
        if (map == null) {
            return 0;
        }
        String str = map.get("notification_priority");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            AbstractC16662c.m22015c("priority=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            AbstractC16662c.m22013d("parsing notification priority error: " + e);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m19199d(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    /* renamed from: d */
    public static boolean m19198d(C17045ib ibVar) {
        C17035hs a = ibVar.m20015a();
        return m19217a(a) && a.f53917b == 0 && !m19205b(ibVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static boolean m19196e(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    /* renamed from: e */
    public static boolean m19195e(C17045ib ibVar) {
        return ibVar.m20016a() == EnumC17022hf.Registration;
    }

    /* renamed from: e */
    private static boolean m19194e(Map<String, String> map) {
        if (map != null) {
            String str = map.get("notification_top_repeat");
            if (!TextUtils.isEmpty(str)) {
                boolean parseBoolean = Boolean.parseBoolean(str);
                AbstractC16662c.m22015c("top notification' repeat is " + parseBoolean);
                return parseBoolean;
            }
        }
        return true;
    }

    /* renamed from: f */
    private static int m19193f(Context context, String str) {
        int a = m19227a(context, str, "mipush_notification");
        int a2 = m19227a(context, str, "mipush_small_notification");
        if (a <= 0) {
            a = a2 > 0 ? a2 : context.getApplicationInfo().icon;
        }
        return (a != 0 || Build.VERSION.SDK_INT < 9) ? a : context.getApplicationInfo().logo;
    }

    /* renamed from: f */
    private static int m19191f(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_frequency");
            if (!TextUtils.isEmpty(str)) {
                try {
                    AbstractC16662c.m22015c("fre of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    AbstractC16662c.m22013d("parsing top notification frequency error: " + e);
                }
                return Math.max(0, i);
            }
        }
        i = 0;
        return Math.max(0, i);
    }

    /* renamed from: f */
    public static boolean m19192f(C17045ib ibVar) {
        return m19205b(ibVar) || m19198d(ibVar) || m19201c(ibVar);
    }

    /* renamed from: g */
    private static int m19189g(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_period");
            if (!TextUtils.isEmpty(str)) {
                try {
                    AbstractC16662c.m22015c("prd of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    AbstractC16662c.m22013d("parsing top notification period error: " + e);
                }
                return Math.max(0, i);
            }
        }
        i = 0;
        return Math.max(0, i);
    }

    /* renamed from: g */
    public static String m19190g(C17045ib ibVar) {
        return m19205b(ibVar) ? "E100002" : m19198d(ibVar) ? "E100000" : m19201c(ibVar) ? "E100001" : m19195e(ibVar) ? "E100003" : "";
    }
}
