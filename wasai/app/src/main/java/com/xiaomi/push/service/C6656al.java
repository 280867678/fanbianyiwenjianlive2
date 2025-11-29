package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6340bh;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.EnumC6549hk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(24)
/* renamed from: com.xiaomi.push.service.al */
/* loaded from: classes2.dex */
public class C6656al {

    /* renamed from: a */
    private static C6656al f25858a = new C6656al();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.service.al$a */
    /* loaded from: classes2.dex */
    public class C6657a {

        /* renamed from: a */
        List<C6658b> f25860a;

        /* renamed from: b */
        List<C6658b> f25861b;

        private C6657a() {
            this.f25860a = new ArrayList();
            this.f25861b = new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.service.al$b */
    /* loaded from: classes2.dex */
    public class C6658b {

        /* renamed from: a */
        int f25862a;

        /* renamed from: a */
        Notification f25863a;

        public C6658b(int i, Notification notification) {
            this.f25862a = i;
            this.f25863a = notification;
        }

        public String toString() {
            return "id:" + this.f25862a;
        }
    }

    private C6656al() {
    }

    /* renamed from: a */
    private int m726a(String str, String str2) {
        return ("GroupSummary" + str + str2).hashCode();
    }

    /* renamed from: a */
    public static C6656al m737a() {
        return f25858a;
    }

    /* renamed from: a */
    private String m735a(Notification notification) {
        if (notification == null || notification.extras == null) {
            return null;
        }
        return notification.extras.getString("push_src_group_name");
    }

    /* renamed from: a */
    private List<StatusBarNotification> m727a(C6663ao aoVar) {
        List<StatusBarNotification> b = aoVar != null ? aoVar.m691b() : null;
        if (b == null || b.size() == 0) {
            return null;
        }
        return b;
    }

    /* renamed from: a */
    private void m731a(Context context, int i, Notification notification, boolean z) {
        String str;
        String a = C6664ap.m687a(notification);
        if (TextUtils.isEmpty(a)) {
            str = "group auto not extract pkg from notification:" + i;
        } else {
            List<StatusBarNotification> a2 = m727a(C6663ao.m702a(context, a));
            if (a2 == null) {
                str = "group auto not get notifications";
            } else {
                String b = m724b(notification);
                HashMap hashMap = new HashMap();
                for (StatusBarNotification statusBarNotification : a2) {
                    if (!(statusBarNotification.getNotification() == null || statusBarNotification.getId() == i)) {
                        m725a(hashMap, statusBarNotification);
                    }
                }
                for (Map.Entry<String, C6657a> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        C6657a value = entry.getValue();
                        if (z && key.equals(b) && !m723b(notification)) {
                            (m734a(notification) ? value.f25861b : value.f25860a).add(new C6658b(i, notification));
                        }
                        int size = value.f25860a.size();
                        if (value.f25861b.size() <= 0) {
                            if (z && size >= 2) {
                                m728a(context, a, key, value.f25860a.get(0).f25863a);
                            }
                        } else if (size <= 0) {
                            m729a(context, a, key);
                        }
                    }
                }
                return;
            }
        }
        AbstractC6188c.m3173a(str);
    }

    /* renamed from: a */
    private void m729a(Context context, String str, String str2) {
        AbstractC6188c.m3168b("group cancel summary:" + str2);
        C6663ao.m702a(context, str).m708a(m726a(str, str2));
    }

    /* renamed from: a */
    private void m728a(Context context, String str, String str2, Notification notification) {
        Notification.Builder builder;
        try {
            if (TextUtils.isEmpty(str2)) {
                AbstractC6188c.m3173a("group show summary group is null");
                return;
            }
            int a = C6664ap.m682a(context, str);
            if (a == 0) {
                AbstractC6188c.m3173a("group show summary not get icon from " + str);
                return;
            }
            C6663ao a2 = C6663ao.m702a(context, str);
            if (Build.VERSION.SDK_INT >= 26) {
                String b = a2.m689b(notification.getChannelId(), "groupSummary");
                NotificationChannel a3 = a2.m699a(b);
                if ("groupSummary".equals(b) && a3 == null) {
                    a2.m706a(new NotificationChannel(b, "group_summary", 3));
                }
                builder = new Notification.Builder(context, b);
            } else {
                builder = new Notification.Builder(context).setPriority(0).setDefaults(-1);
            }
            C6664ap.m688a(builder, true);
            Notification build = builder.setContentTitle("GroupSummary").setContentText("GroupSummary").setSmallIcon(Icon.createWithResource(str, a)).setAutoCancel(true).setGroup(str2).setGroupSummary(true).build();
            if (!C6613l.m926c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                C6664ap.m686a(build, str);
            }
            int a4 = m726a(str, str2);
            a2.m707a(a4, build);
            AbstractC6188c.m3168b("group show summary notify:" + a4);
        } catch (Exception e) {
            AbstractC6188c.m3173a("group show summary error " + e);
        }
    }

    /* renamed from: a */
    private void m725a(Map<String, C6657a> map, StatusBarNotification statusBarNotification) {
        String b = m724b(statusBarNotification.getNotification());
        C6657a aVar = map.get(b);
        if (aVar == null) {
            aVar = new C6657a();
            map.put(b, aVar);
        }
        (m734a(statusBarNotification.getNotification()) ? aVar.f25861b : aVar.f25860a).add(new C6658b(statusBarNotification.getId(), statusBarNotification.getNotification()));
    }

    /* renamed from: a */
    private boolean m736a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: a */
    private boolean m734a(Notification notification) {
        if (notification == null) {
            return false;
        }
        Object a = C6340bh.m2549a((Object) notification, "isGroupSummary", (Object[]) null);
        if (a instanceof Boolean) {
            return ((Boolean) a).booleanValue();
        }
        return false;
    }

    /* renamed from: a */
    private boolean m733a(Context context) {
        if (m722b(context) && C6663ao.m703a(context)) {
            return C6665aq.m676a(context).m677a(EnumC6549hk.LatestNotificationNotIntoGroupSwitch.m1596a(), false);
        }
        return false;
    }

    /* renamed from: b */
    private String m724b(Notification notification) {
        if (notification == null) {
            return null;
        }
        return m723b(notification) ? m735a(notification) : notification.getGroup();
    }

    /* renamed from: b */
    private void m721b(Context context, int i, Notification notification) {
        String str;
        String a = C6664ap.m687a(notification);
        if (TextUtils.isEmpty(a)) {
            str = "group restore not extract pkg from notification:" + i;
        } else {
            C6663ao a2 = C6663ao.m702a(context, a);
            List<StatusBarNotification> a3 = m727a(a2);
            if (a3 == null) {
                str = "group restore not get notifications";
            } else {
                for (StatusBarNotification statusBarNotification : a3) {
                    Notification notification2 = statusBarNotification.getNotification();
                    if (!(notification2 == null || !m723b(notification2) || statusBarNotification.getId() == i)) {
                        Notification.Builder recoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
                        recoverBuilder.setGroup(m735a(notification2));
                        C6664ap.m688a(recoverBuilder, m734a(notification2));
                        a2.m707a(statusBarNotification.getId(), recoverBuilder.build());
                        AbstractC6188c.m3168b("group restore notification:" + statusBarNotification.getId());
                    }
                }
                return;
            }
        }
        AbstractC6188c.m3173a(str);
    }

    /* renamed from: b */
    private boolean m723b(Notification notification) {
        if (notification == null || notification.getGroup() == null || notification.extras == null) {
            return false;
        }
        long j = notification.extras.getLong("push_src_group_time");
        return notification.getGroup().equals(String.format("pushmask_%s_%s", Long.valueOf(j), m735a(notification)));
    }

    /* renamed from: b */
    private boolean m722b(Context context) {
        return C6665aq.m676a(context).m677a(EnumC6549hk.NotificationAutoGroupSwitch.m1596a(), true);
    }

    /* renamed from: a */
    public String m730a(Context context, Notification.Builder builder, String str) {
        if (!m736a() || !m733a(context)) {
            return str;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Bundle extras = builder.getExtras();
        extras.putString("push_src_group_name", str);
        extras.putLong("push_src_group_time", currentTimeMillis);
        return String.format("pushmask_%s_%s", Long.valueOf(currentTimeMillis), str);
    }

    /* renamed from: a */
    public void m732a(Context context, int i, Notification notification) {
        if (m736a()) {
            if (m733a(context)) {
                try {
                    m721b(context, i, notification);
                } catch (Exception e) {
                    AbstractC6188c.m3173a("group notify handle restore error " + e);
                }
            }
            if (m722b(context)) {
                try {
                    m731a(context, i, notification, true);
                } catch (Exception e2) {
                    AbstractC6188c.m3173a("group notify handle auto error " + e2);
                }
            }
        }
    }
}
