package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.hwangjr.rxbus.Bus;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6340bh;
import com.xiaomi.push.C6565i;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.EnumC6549hk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: com.xiaomi.push.service.ao */
/* loaded from: classes2.dex */
public class C6663ao {

    /* renamed from: a */
    private static Context f25870a;

    /* renamed from: a */
    private static Object f25871a;

    /* renamed from: a */
    private static WeakHashMap<Integer, C6663ao> f25872a = new WeakHashMap<>();

    /* renamed from: a */
    private static boolean f25873a;

    /* renamed from: a */
    private String f25874a;

    /* renamed from: b */
    private String f25875b;

    private C6663ao(String str) {
        this.f25874a = str;
    }

    /* renamed from: a */
    private static int m700a(String str) {
        if (Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        try {
            return f25870a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: a */
    private static NotificationManager m713a() {
        return (NotificationManager) f25870a.getSystemService("notification");
    }

    /* renamed from: a */
    public static C6663ao m702a(Context context, String str) {
        m704a(context);
        int hashCode = str.hashCode();
        C6663ao aoVar = f25872a.get(Integer.valueOf(hashCode));
        if (aoVar != null) {
            return aoVar;
        }
        C6663ao aoVar2 = new C6663ao(str);
        f25872a.put(Integer.valueOf(hashCode), aoVar2);
        return aoVar2;
    }

    /* renamed from: a */
    private static <T> T m701a(Object obj) {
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
    private static Object m693a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    /* renamed from: a */
    public static String m695a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String a = m694a("mipush|%s|%s", str2, "");
        return str.startsWith(a) ? m694a("mipush_%s_%s", str2, str.replace(a, "")) : str;
    }

    /* renamed from: a */
    private static String m694a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    /* renamed from: a */
    private static void m704a(Context context) {
        if (f25870a == null) {
            f25870a = context.getApplicationContext();
            NotificationManager a = m713a();
            Boolean bool = (Boolean) C6340bh.m2549a((Object) a, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m697a("fwk is support.init:" + bool);
            f25873a = bool != null ? bool.booleanValue() : false;
            if (f25873a) {
                f25871a = C6340bh.m2549a((Object) a, "getService", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    static void m697a(String str) {
        AbstractC6188c.m3173a("NMHelper:" + str);
    }

    @TargetApi(26)
    /* renamed from: a */
    private static boolean m709a() {
        if (C6613l.m935a() && C6665aq.m676a(f25870a).m677a(EnumC6549hk.NotificationBelongToAppSwitch.m1596a(), true)) {
            return f25873a;
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m703a(Context context) {
        m704a(context);
        return m709a();
    }

    /* renamed from: b */
    private String m690b(String str) {
        return m694a(m709a() ? "mipush|%s|%s" : "mipush_%s_%s", this.f25874a, str);
    }

    @TargetApi(26)
    /* renamed from: a */
    public NotificationChannel m699a(String str) {
        NotificationChannel notificationChannel = null;
        try {
            if (m709a()) {
                List<NotificationChannel> a = m710a();
                if (a != null) {
                    for (NotificationChannel notificationChannel2 : a) {
                        if (str.equals(notificationChannel2.getId())) {
                            notificationChannel = notificationChannel2;
                            break;
                        }
                    }
                }
            } else {
                notificationChannel = m713a().getNotificationChannel(str);
            }
        } catch (Exception e) {
            m697a("getNotificationChannel error" + e);
        }
        return notificationChannel;
    }

    /* renamed from: a */
    public Context m712a() {
        return f25870a;
    }

    /* renamed from: a */
    public String m711a() {
        return this.f25874a;
    }

    /* renamed from: a */
    public String m698a(String str) {
        return TextUtils.isEmpty(str) ? m692b() : C6613l.m935a() ? m690b(str) : str;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:10:0x0038
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @android.annotation.TargetApi(26)
    /* renamed from: a */
    java.util.List<android.app.NotificationChannel> m710a() {
        /*
            r9 = this;
            java.lang.String r0 = r9.f25874a
            r1 = 0
            boolean r2 = m709a()     // Catch: Exception -> 0x007a
            if (r2 == 0) goto L_0x003d
            int r2 = m700a(r0)     // Catch: Exception -> 0x007a
            r3 = -1
            if (r2 == r3) goto L_0x003b
            java.lang.Object r3 = com.xiaomi.push.service.C6663ao.f25871a     // Catch: Exception -> 0x007a
            java.lang.String r4 = "getNotificationChannelsForPackage"
            r5 = 3
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: Exception -> 0x007a
            r6 = 0
            r5[r6] = r0     // Catch: Exception -> 0x007a
            r7 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: Exception -> 0x007a
            r5[r7] = r2     // Catch: Exception -> 0x007a
            r2 = 2
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: Exception -> 0x007a
            r5[r2] = r6     // Catch: Exception -> 0x007a
            java.lang.Object r2 = com.xiaomi.push.C6340bh.m2549a(r3, r4, r5)     // Catch: Exception -> 0x007a
            java.lang.Object r2 = m701a(r2)     // Catch: Exception -> 0x007a
            java.util.List r2 = (java.util.List) r2     // Catch: Exception -> 0x007a
            java.lang.String r1 = "mipush|%s|%s"
            r8 = r2
            r2 = r1
            r1 = r8
            goto L_0x0047
        L_0x0038:
            r0 = move-exception
            r1 = r2
            goto L_0x007b
        L_0x003b:
            r2 = r1
            goto L_0x0047
        L_0x003d:
            android.app.NotificationManager r2 = m713a()     // Catch: Exception -> 0x007a
            java.util.List r1 = r2.getNotificationChannels()     // Catch: Exception -> 0x007a
            java.lang.String r2 = "mipush_%s_%s"
        L_0x0047:
            boolean r3 = com.xiaomi.push.C6613l.m935a()     // Catch: Exception -> 0x007a
            if (r3 == 0) goto L_0x008f
            if (r1 == 0) goto L_0x008f
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: Exception -> 0x007a
            r3.<init>()     // Catch: Exception -> 0x007a
            java.lang.String r4 = ""
            java.lang.String r0 = m694a(r2, r0, r4)     // Catch: Exception -> 0x007a
            java.util.Iterator r2 = r1.iterator()     // Catch: Exception -> 0x007a
        L_0x005e:
            boolean r4 = r2.hasNext()     // Catch: Exception -> 0x007a
            if (r4 == 0) goto L_0x0078
            java.lang.Object r4 = r2.next()     // Catch: Exception -> 0x007a
            android.app.NotificationChannel r4 = (android.app.NotificationChannel) r4     // Catch: Exception -> 0x007a
            java.lang.String r5 = r4.getId()     // Catch: Exception -> 0x007a
            boolean r5 = r5.startsWith(r0)     // Catch: Exception -> 0x007a
            if (r5 == 0) goto L_0x005e
            r3.add(r4)     // Catch: Exception -> 0x007a
            goto L_0x005e
        L_0x0078:
            r1 = r3
            goto L_0x008f
        L_0x007a:
            r0 = move-exception
        L_0x007b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "getNotificationChannels error "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            m697a(r0)
        L_0x008f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6663ao.m710a():java.util.List");
    }

    /* renamed from: a */
    public void m708a(int i) {
        String str = this.f25874a;
        try {
            if (m709a()) {
                int a = C6565i.m1369a();
                String packageName = m712a().getPackageName();
                if (Build.VERSION.SDK_INT >= 30) {
                    C6340bh.m2541b(f25871a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(a));
                } else {
                    C6340bh.m2541b(f25871a, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(a));
                }
                m697a("cancel succ:" + i);
                return;
            }
            m713a().cancel(i);
        } catch (Exception e) {
            m697a("cancel error" + e);
        }
    }

    /* renamed from: a */
    public void m707a(int i, Notification notification) {
        String str = this.f25874a;
        NotificationManager a = m713a();
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (m709a()) {
                if (i2 >= 19) {
                    notification.extras.putString("xmsf_target_package", str);
                }
                if (i2 >= 29) {
                    a.notifyAsPackage(str, null, i, notification);
                    return;
                }
            }
            a.notify(i, notification);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(26)
    /* renamed from: a */
    public void m706a(NotificationChannel notificationChannel) {
        String str = this.f25874a;
        try {
            if (m709a()) {
                int a = m700a(str);
                if (a != -1) {
                    C6340bh.m2541b(f25871a, "createNotificationChannelsForPackage", str, Integer.valueOf(a), m693a(Arrays.asList(notificationChannel)));
                }
            } else {
                m713a().createNotificationChannel(notificationChannel);
            }
        } catch (Exception e) {
            m697a("createNotificationChannel error" + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m705a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f25874a;
        try {
            if (z) {
                int a = m700a(str);
                if (a != -1) {
                    C6340bh.m2541b(f25871a, "updateNotificationChannelForPackage", str, Integer.valueOf(a), notificationChannel);
                }
            } else {
                m706a(notificationChannel);
            }
        } catch (Exception e) {
            m697a("updateNotificationChannel error " + e);
        }
    }

    /* renamed from: a */
    public boolean m696a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.startsWith(m690b(""));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m692b() {
        if (TextUtils.isEmpty(this.f25875b)) {
            this.f25875b = m690b(Bus.DEFAULT_IDENTIFIER);
        }
        return this.f25875b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m689b(String str, String str2) {
        return m709a() ? str : str2;
    }

    @TargetApi(23)
    /* renamed from: b */
    public List<StatusBarNotification> m691b() {
        Exception e;
        String str = this.f25874a;
        NotificationManager a = m713a();
        ArrayList arrayList = null;
        try {
            if (m709a()) {
                int a2 = C6565i.m1369a();
                if (a2 != -1) {
                    arrayList = (List) m701a(C6340bh.m2549a(f25871a, "getAppActiveNotifications", str, Integer.valueOf(a2)));
                }
            } else {
                StatusBarNotification[] activeNotifications = a.getActiveNotifications();
                boolean a3 = C6613l.m935a();
                if (activeNotifications != null && activeNotifications.length > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        for (StatusBarNotification statusBarNotification : activeNotifications) {
                            if (!a3 || str.equals(C6664ap.m687a(statusBarNotification.getNotification()))) {
                                arrayList2.add(statusBarNotification);
                            }
                        }
                        arrayList = arrayList2;
                    } catch (Exception e2) {
                        e = e2;
                        arrayList = arrayList2;
                        m697a("getActiveNotifications error " + e);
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
        return "NotificationManagerHelper{" + this.f25874a + "}";
    }
}
