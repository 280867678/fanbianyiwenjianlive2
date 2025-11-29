package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16793an;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.EnumC17027hk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: com.xiaomi.push.service.q */
/* loaded from: classes3.dex */
public class C17216q {

    /* renamed from: a */
    private static Context f54791a;

    /* renamed from: b */
    private static Object f54792b;

    /* renamed from: c */
    private static boolean f54793c;

    /* renamed from: d */
    private static WeakHashMap<Integer, C17216q> f54794d = new WeakHashMap<>();

    /* renamed from: e */
    private String f54795e;

    /* renamed from: f */
    private String f54796f;

    private C17216q(String str) {
        this.f54795e = str;
    }

    /* renamed from: a */
    public static C17216q m19132a(Context context, String str) {
        m19125b(context);
        int hashCode = str.hashCode();
        C17216q qVar = f54794d.get(Integer.valueOf(hashCode));
        if (qVar != null) {
            return qVar;
        }
        C17216q qVar2 = new C17216q(str);
        f54794d.put(Integer.valueOf(hashCode), qVar2);
        return qVar2;
    }

    /* renamed from: a */
    private static <T> T m19131a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (T) obj.getClass().getMethod("getList", new Class[0]).invoke(obj, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static Object m19127a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    /* renamed from: a */
    public static String m19129a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String a = m19128a("mipush|%s|%s", str2, "");
        return str.startsWith(a) ? m19128a("mipush_%s_%s", str2, str.replace(a, "")) : str;
    }

    /* renamed from: a */
    private static String m19128a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    /* renamed from: a */
    public static boolean m19133a(Context context) {
        m19125b(context);
        return m19114g();
    }

    /* renamed from: b */
    private static void m19125b(Context context) {
        if (f54791a == null) {
            f54791a = context.getApplicationContext();
            NotificationManager f = m19116f();
            Boolean bool = (Boolean) C16793an.m21382a((Object) f, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m19119d("fwk is support.init:" + bool);
            f54793c = bool != null ? bool.booleanValue() : false;
            if (f54793c) {
                f54792b = C16793an.m21382a((Object) f, "getService", new Object[0]);
            }
        }
    }

    /* renamed from: d */
    static void m19119d(String str) {
        AbstractC16662c.m22023a("NMHelper:" + str);
    }

    /* renamed from: e */
    private static int m19117e(String str) {
        if (Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        try {
            return f54791a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: f */
    private static NotificationManager m19116f() {
        return (NotificationManager) f54791a.getSystemService(TransferService.f7606c);
    }

    /* renamed from: f */
    private String m19115f(String str) {
        return m19128a(m19114g() ? "mipush|%s|%s" : "mipush_%s_%s", this.f54795e, str);
    }

    @TargetApi(26)
    /* renamed from: g */
    private static boolean m19114g() {
        if (C17063it.m19711a() && C17219s.m19098a(f54791a).m19099a(EnumC17027hk.NotificationBelongToAppSwitch.m20262a(), true)) {
            return f54793c;
        }
        return false;
    }

    /* renamed from: a */
    public Context m19138a() {
        return f54791a;
    }

    /* renamed from: a */
    public void m19137a(int i) {
        String str = this.f54795e;
        try {
            if (m19114g()) {
                int a = C17000go.m20380a();
                String packageName = m19138a().getPackageName();
                if (Build.VERSION.SDK_INT >= 30) {
                    C16793an.m21375b(f54792b, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(a));
                } else {
                    C16793an.m21375b(f54792b, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(a));
                }
                m19119d("cancel succ:" + i);
                return;
            }
            m19116f().cancel(i);
        } catch (Exception e) {
            m19119d("cancel error" + e);
        }
    }

    /* renamed from: a */
    public void m19136a(int i, Notification notification) {
        String str = this.f54795e;
        NotificationManager f = m19116f();
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (m19114g()) {
                if (i2 >= 19) {
                    notification.extras.putString("xmsf_target_package", str);
                }
                if (i2 >= 29) {
                    f.notifyAsPackage(str, null, i, notification);
                    return;
                }
            }
            f.notify(i, notification);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(26)
    /* renamed from: a */
    public void m19135a(NotificationChannel notificationChannel) {
        String str = this.f54795e;
        try {
            if (m19114g()) {
                int e = m19117e(str);
                if (e != -1) {
                    C16793an.m21375b(f54792b, "createNotificationChannelsForPackage", str, Integer.valueOf(e), m19127a(Arrays.asList(notificationChannel)));
                }
            } else {
                m19116f().createNotificationChannel(notificationChannel);
            }
        } catch (Exception e2) {
            m19119d("createNotificationChannel error" + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m19134a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f54795e;
        try {
            if (z) {
                int e = m19117e(str);
                if (e != -1) {
                    C16793an.m21375b(f54792b, "updateNotificationChannelForPackage", str, Integer.valueOf(e), notificationChannel);
                }
            } else {
                m19135a(notificationChannel);
            }
        } catch (Exception e2) {
            m19119d("updateNotificationChannel error " + e2);
        }
    }

    /* renamed from: a */
    public boolean m19130a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(m19115f(""));
        }
        return false;
    }

    /* renamed from: b */
    public String m19126b() {
        return this.f54795e;
    }

    /* renamed from: b */
    public String m19124b(String str) {
        return TextUtils.isEmpty(str) ? m19122c() : C17063it.m19711a() ? m19115f(str) : str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m19123b(String str, String str2) {
        return m19114g() ? str : str2;
    }

    @TargetApi(26)
    /* renamed from: c */
    public NotificationChannel m19121c(String str) {
        NotificationChannel notificationChannel = null;
        try {
            if (m19114g()) {
                List<NotificationChannel> d = m19120d();
                if (d != null) {
                    for (NotificationChannel notificationChannel2 : d) {
                        if (str.equals(notificationChannel2.getId())) {
                            notificationChannel = notificationChannel2;
                            break;
                        }
                    }
                }
            } else {
                notificationChannel = m19116f().getNotificationChannel(str);
            }
        } catch (Exception e) {
            m19119d("getNotificationChannel error" + e);
        }
        return notificationChannel;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public String m19122c() {
        if (TextUtils.isEmpty(this.f54796f)) {
            this.f54796f = m19115f("default");
        }
        return this.f54796f;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:10:0x0038
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @android.annotation.TargetApi(26)
    /* renamed from: d */
    java.util.List<android.app.NotificationChannel> m19120d() {
        /*
            r9 = this;
            java.lang.String r0 = r9.f54795e
            r1 = 0
            boolean r2 = m19114g()     // Catch: java.lang.Exception -> L7a
            if (r2 == 0) goto L3d
            int r2 = m19117e(r0)     // Catch: java.lang.Exception -> L7a
            r3 = -1
            if (r2 == r3) goto L3b
            java.lang.Object r3 = com.xiaomi.push.service.C17216q.f54792b     // Catch: java.lang.Exception -> L7a
            java.lang.String r4 = "getNotificationChannelsForPackage"
            r5 = 3
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L7a
            r6 = 0
            r5[r6] = r0     // Catch: java.lang.Exception -> L7a
            r7 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L7a
            r5[r7] = r2     // Catch: java.lang.Exception -> L7a
            r2 = 2
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Exception -> L7a
            r5[r2] = r6     // Catch: java.lang.Exception -> L7a
            java.lang.Object r2 = com.xiaomi.push.C16793an.m21382a(r3, r4, r5)     // Catch: java.lang.Exception -> L7a
            java.lang.Object r2 = m19131a(r2)     // Catch: java.lang.Exception -> L7a
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Exception -> L7a
            java.lang.String r1 = "mipush|%s|%s"
            r8 = r2
            r2 = r1
            r1 = r8
            goto L47
        L38:
            r0 = move-exception
            r1 = r2
            goto L7b
        L3b:
            r2 = r1
            goto L47
        L3d:
            android.app.NotificationManager r2 = m19116f()     // Catch: java.lang.Exception -> L7a
            java.util.List r1 = r2.getNotificationChannels()     // Catch: java.lang.Exception -> L7a
            java.lang.String r2 = "mipush_%s_%s"
        L47:
            boolean r3 = com.xiaomi.push.C17063it.m19711a()     // Catch: java.lang.Exception -> L7a
            if (r3 == 0) goto L8f
            if (r1 == 0) goto L8f
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L7a
            r3.<init>()     // Catch: java.lang.Exception -> L7a
            java.lang.String r4 = ""
            java.lang.String r0 = m19128a(r2, r0, r4)     // Catch: java.lang.Exception -> L7a
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Exception -> L7a
        L5e:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Exception -> L7a
            if (r4 == 0) goto L78
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Exception -> L7a
            android.app.NotificationChannel r4 = (android.app.NotificationChannel) r4     // Catch: java.lang.Exception -> L7a
            java.lang.String r5 = r4.getId()     // Catch: java.lang.Exception -> L7a
            boolean r5 = r5.startsWith(r0)     // Catch: java.lang.Exception -> L7a
            if (r5 == 0) goto L5e
            r3.add(r4)     // Catch: java.lang.Exception -> L7a
            goto L5e
        L78:
            r1 = r3
            goto L8f
        L7a:
            r0 = move-exception
        L7b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "getNotificationChannels error "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            m19119d(r0)
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17216q.m19120d():java.util.List");
    }

    @TargetApi(23)
    /* renamed from: e */
    public List<StatusBarNotification> m19118e() {
        Exception e;
        String str = this.f54795e;
        NotificationManager f = m19116f();
        ArrayList arrayList = null;
        try {
            if (m19114g()) {
                int a = C17000go.m20380a();
                if (a != -1) {
                    arrayList = (List) m19131a(C16793an.m21382a(f54792b, "getAppActiveNotifications", str, Integer.valueOf(a)));
                }
            } else {
                StatusBarNotification[] activeNotifications = f.getActiveNotifications();
                boolean a2 = C17063it.m19711a();
                if (activeNotifications != null && activeNotifications.length > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        for (StatusBarNotification statusBarNotification : activeNotifications) {
                            if (!a2 || str.equals(C17217r.m19112a(statusBarNotification.getNotification()))) {
                                arrayList2.add(statusBarNotification);
                            }
                        }
                        arrayList = arrayList2;
                    } catch (Exception e2) {
                        e = e2;
                        arrayList = arrayList2;
                        m19119d("getActiveNotifications error " + e);
                        return arrayList;
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return arrayList;
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f54795e + C2794j.f5766d;
    }
}
