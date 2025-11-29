package cn.jpush.android.p146f;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.text.TextUtils;
import cn.jiguang.push.asus.PushMessageReceiver;
import cn.jpush.android.p147g.AbstractC1365a;
import cn.jpush.android.p147g.C1367c;
import cn.jpush.android.p149i.C1385a;
import cn.jpush.android.p149i.C1386b;
import cn.jpush.android.p150j.C1387a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.f.c */
/* loaded from: classes.dex */
public final class C1362c {

    /* renamed from: a */
    public static Context f6754a;

    /* renamed from: b */
    public static String f6755b;

    /* renamed from: g */
    private static AbstractC1365a f6760g;

    /* renamed from: h */
    private static String f6761h;

    /* renamed from: i */
    private static Boolean f6762i;

    /* renamed from: f */
    private static AtomicLong f6759f = new AtomicLong(0);

    /* renamed from: c */
    public static String f6756c = null;

    /* renamed from: d */
    public static boolean f6757d = false;

    /* renamed from: e */
    public static String f6758e = "com.asus.as";

    /* renamed from: j */
    private static ExecutorService f6763j = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    public static long m18412a() {
        long incrementAndGet = f6759f.incrementAndGet();
        if (incrementAndGet == Long.MAX_VALUE) {
            f6759f.set(0L);
        }
        return incrementAndGet;
    }

    /* renamed from: a */
    public static void m18410a(Context context, String str, long j, JSONObject jSONObject) {
        if (m18407c(context)) {
            f6763j.execute(new RunnableC1363d(str, j, jSONObject));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ void m18409a(String str, long j, JSONObject jSONObject) {
        AbstractC1365a aVar = f6760g;
        if (!(aVar != null ? aVar.mo18402b() : false)) {
            C1386b.m18315a("Gobal", "connect has disconnect, will reconnect.");
            AbstractC1365a aVar2 = f6760g;
            if (aVar2 != null) {
                aVar2.mo18405a();
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("JPUSH_PACKAGE", f6756c);
            if (j <= 0) {
                j = m18412a();
            }
            jSONObject.put("JPUSH_RID", j);
            String jSONObject2 = jSONObject.toString();
            C1386b.m18313c("Gobal", "cmd:" + str + ",data:" + jSONObject2);
            if (f6760g != null) {
                f6760g.mo18403a(str, jSONObject2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m18411a(Context context) {
        return C1367c.m18406a(context, f6758e);
    }

    /* renamed from: b */
    public static String m18408b(Context context) {
        if (!TextUtils.isEmpty(f6761h)) {
            return f6761h;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("com.ups.push.PUSH_RESPONSE");
            intent.setPackage(context.getPackageName());
            ComponentInfo a = C1387a.m18307a(context, context.getPackageName(), PushMessageReceiver.class);
            if (a != null) {
                f6761h = a.name;
                C1385a.m18316a("ASUS_PUSH", "Gobal", 4, "found userServiceClass :" + f6761h + " by getComponentInfo");
            }
        } catch (Throwable th) {
            C1386b.m18311e("Gobal", "not found PushMessageReceiver :" + th.getMessage());
        }
        return f6761h;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m18407c(android.content.Context r4) {
        /*
            java.lang.Boolean r0 = cn.jpush.android.p146f.C1362c.f6762i
            if (r0 == 0) goto L_0x0009
            boolean r4 = r0.booleanValue()
            return r4
        L_0x0009:
            r0 = 0
            if (r4 != 0) goto L_0x0014
            java.lang.String r4 = "Gobal"
            java.lang.String r1 = "context is null"
            cn.jpush.android.p149i.C1386b.m18309g(r4, r1)
            return r0
        L_0x0014:
            boolean r1 = cn.jpush.android.p150j.C1387a.m18308a(r4)
            r2 = 0
            if (r1 != 0) goto L_0x0023
            java.lang.String r1 = "ConnectionFactory"
            java.lang.String r3 = "Manufacturer not match, give up create connection."
        L_0x001f:
            cn.jpush.android.p149i.C1386b.m18310f(r1, r3)
            goto L_0x0035
        L_0x0023:
            java.lang.String r1 = cn.jpush.android.p146f.C1362c.f6758e
            boolean r1 = cn.jpush.android.p147g.C1367c.m18406a(r4, r1)
            if (r1 != 0) goto L_0x0030
            java.lang.String r1 = "ConnectionFactory"
            java.lang.String r3 = "cn.jpush.android.service.PushManagerService not exist in system, give up create connection."
            goto L_0x001f
        L_0x0030:
            cn.jpush.android.g.d r2 = new cn.jpush.android.g.d
            r2.<init>()
        L_0x0035:
            cn.jpush.android.p146f.C1362c.f6760g = r2
            if (r2 != 0) goto L_0x004b
            java.lang.String r4 = "Gobal"
            java.lang.String r1 = "unsupport this device."
            cn.jpush.android.p149i.C1386b.m18309g(r4, r1)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L_0x0044:
            cn.jpush.android.p146f.C1362c.f6762i = r4
            boolean r4 = r4.booleanValue()
            return r4
        L_0x004b:
            android.content.Context r0 = r4.getApplicationContext()
            cn.jpush.android.p146f.C1362c.f6754a = r0
            java.lang.String r0 = r0.getPackageName()
            cn.jpush.android.p146f.C1362c.f6756c = r0
            cn.jpush.android.p137a.C1301b.m18793a(r4)
            java.lang.String r0 = "notification"
            java.lang.Object r4 = r4.getSystemService(r0)     // Catch: Throwable -> 0x0085
            android.app.NotificationManager r4 = (android.app.NotificationManager) r4     // Catch: Throwable -> 0x0085
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: Throwable -> 0x0085
            r1 = 26
            if (r0 < r1) goto L_0x009d
            java.lang.String r0 = "asus_default_channel_id"
            android.app.NotificationChannel r0 = r4.getNotificationChannel(r0)     // Catch: Throwable -> 0x0085
            if (r0 != 0) goto L_0x009d
            java.lang.String r0 = "Gobal"
            java.lang.String r1 = "create default channel:默认"
            cn.jpush.android.p149i.C1386b.m18314b(r0, r1)     // Catch: Throwable -> 0x0085
            android.app.NotificationChannel r0 = new android.app.NotificationChannel     // Catch: Throwable -> 0x0085
            java.lang.String r1 = "asus_default_channel_id"
            java.lang.String r2 = "默认"
            r3 = 3
            r0.<init>(r1, r2, r3)     // Catch: Throwable -> 0x0085
            r4.createNotificationChannel(r0)     // Catch: Throwable -> 0x0085
            goto L_0x009d
        L_0x0085:
            r4 = move-exception
            java.lang.String r0 = "Gobal"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[initNotificationChannel] failed:"
            r1.<init>(r2)
            java.lang.String r4 = r4.getMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            cn.jpush.android.p149i.C1386b.m18311e(r0, r4)
        L_0x009d:
            r4 = 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L_0x0044
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p146f.C1362c.m18407c(android.content.Context):boolean");
    }
}
