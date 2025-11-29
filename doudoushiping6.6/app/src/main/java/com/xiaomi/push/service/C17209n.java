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
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16793an;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.EnumC17027hk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(24)
/* renamed from: com.xiaomi.push.service.n */
/* loaded from: classes3.dex */
public class C17209n {

    /* renamed from: a */
    private static C17209n f54779a = new C17209n();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.service.n$a */
    /* loaded from: classes3.dex */
    public class C17210a {

        /* renamed from: a */
        List<C17211b> f54780a;

        /* renamed from: b */
        List<C17211b> f54781b;

        private C17210a() {
            this.f54780a = new ArrayList();
            this.f54781b = new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.service.n$b */
    /* loaded from: classes3.dex */
    public class C17211b {

        /* renamed from: a */
        int f54783a;

        /* renamed from: b */
        Notification f54784b;

        public C17211b(int i, Notification notification) {
            this.f54783a = i;
            this.f54784b = notification;
        }

        public String toString() {
            return "id:" + this.f54783a;
        }
    }

    private C17209n() {
    }

    /* renamed from: a */
    private int m19153a(String str, String str2) {
        return ("GroupSummary" + str + str2).hashCode();
    }

    /* renamed from: a */
    public static C17209n m19162a() {
        return f54779a;
    }

    /* renamed from: a */
    private String m19161a(Notification notification) {
        if (notification == null || notification.extras == null) {
            return null;
        }
        return notification.extras.getString("push_src_group_name");
    }

    /* renamed from: a */
    private List<StatusBarNotification> m19154a(C17216q qVar) {
        List<StatusBarNotification> e = qVar != null ? qVar.m19118e() : null;
        if (e == null || e.size() == 0) {
            return null;
        }
        return e;
    }

    /* renamed from: a */
    private void m19158a(Context context, int i, Notification notification, boolean z) {
        String str;
        String a = C17217r.m19112a(notification);
        if (TextUtils.isEmpty(a)) {
            str = "group auto not extract pkg from notification:" + i;
        } else {
            List<StatusBarNotification> a2 = m19154a(C17216q.m19132a(context, a));
            if (a2 == null) {
                str = "group auto not get notifications";
            } else {
                String b = m19150b(notification);
                HashMap hashMap = new HashMap();
                for (StatusBarNotification statusBarNotification : a2) {
                    if (!(statusBarNotification.getNotification() == null || statusBarNotification.getId() == i)) {
                        m19152a(hashMap, statusBarNotification);
                    }
                }
                for (Map.Entry<String, C17210a> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        C17210a value = entry.getValue();
                        if (z && key.equals(b) && !m19146d(notification)) {
                            (m19147c(notification) ? value.f54781b : value.f54780a).add(new C17211b(i, notification));
                        }
                        int size = value.f54780a.size();
                        if (value.f54781b.size() <= 0) {
                            if (z && size >= 2) {
                                m19155a(context, a, key, value.f54780a.get(0).f54784b);
                            }
                        } else if (size <= 0) {
                            m19156a(context, a, key);
                        }
                    }
                }
                return;
            }
        }
        AbstractC16662c.m22023a(str);
    }

    /* renamed from: a */
    private void m19156a(Context context, String str, String str2) {
        AbstractC16662c.m22018b("group cancel summary:" + str2);
        C17216q.m19132a(context, str).m19137a(m19153a(str, str2));
    }

    /* renamed from: a */
    private void m19155a(Context context, String str, String str2, Notification notification) {
        Notification.Builder builder;
        try {
            if (TextUtils.isEmpty(str2)) {
                AbstractC16662c.m22023a("group show summary group is null");
                return;
            }
            int a = C17217r.m19108a(context, str);
            if (a == 0) {
                AbstractC16662c.m22023a("group show summary not get icon from " + str);
                return;
            }
            C17216q a2 = C17216q.m19132a(context, str);
            if (Build.VERSION.SDK_INT >= 26) {
                String b = a2.m19123b(notification.getChannelId(), "groupSummary");
                NotificationChannel c = a2.m19121c(b);
                if ("groupSummary".equals(b) && c == null) {
                    a2.m19135a(new NotificationChannel(b, "group_summary", 3));
                }
                builder = new Notification.Builder(context, b);
            } else {
                builder = new Notification.Builder(context).setPriority(0).setDefaults(-1);
            }
            C17217r.m19113a(builder, true);
            Notification build = builder.setContentTitle("GroupSummary").setContentText("GroupSummary").setSmallIcon(Icon.createWithResource(str, a)).setAutoCancel(true).setGroup(str2).setGroupSummary(true).build();
            if (!C17063it.m19701e() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                C17217r.m19111a(build, str);
            }
            int a3 = m19153a(str, str2);
            a2.m19136a(a3, build);
            AbstractC16662c.m22018b("group show summary notify:" + a3);
        } catch (Exception e) {
            AbstractC16662c.m22023a("group show summary error " + e);
        }
    }

    /* renamed from: a */
    private void m19152a(Map<String, C17210a> map, StatusBarNotification statusBarNotification) {
        String b = m19150b(statusBarNotification.getNotification());
        C17210a aVar = map.get(b);
        if (aVar == null) {
            aVar = new C17210a();
            map.put(b, aVar);
        }
        (m19147c(statusBarNotification.getNotification()) ? aVar.f54781b : aVar.f54780a).add(new C17211b(statusBarNotification.getId(), statusBarNotification.getNotification()));
    }

    /* renamed from: a */
    private boolean m19160a(Context context) {
        if (m19149b(context) && C17216q.m19133a(context)) {
            return C17219s.m19098a(context).m19099a(EnumC17027hk.LatestNotificationNotIntoGroupSwitch.m20262a(), false);
        }
        return false;
    }

    /* renamed from: b */
    private String m19150b(Notification notification) {
        if (notification == null) {
            return null;
        }
        return m19146d(notification) ? m19161a(notification) : notification.getGroup();
    }

    /* renamed from: b */
    private void m19148b(Context context, int i, Notification notification) {
        String str;
        String a = C17217r.m19112a(notification);
        if (TextUtils.isEmpty(a)) {
            str = "group restore not extract pkg from notification:" + i;
        } else {
            C17216q a2 = C17216q.m19132a(context, a);
            List<StatusBarNotification> a3 = m19154a(a2);
            if (a3 == null) {
                str = "group restore not get notifications";
            } else {
                for (StatusBarNotification statusBarNotification : a3) {
                    Notification notification2 = statusBarNotification.getNotification();
                    if (!(notification2 == null || !m19146d(notification2) || statusBarNotification.getId() == i)) {
                        Notification.Builder recoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
                        recoverBuilder.setGroup(m19161a(notification2));
                        C17217r.m19113a(recoverBuilder, m19147c(notification2));
                        a2.m19136a(statusBarNotification.getId(), recoverBuilder.build());
                        AbstractC16662c.m22018b("group restore notification:" + statusBarNotification.getId());
                    }
                }
                return;
            }
        }
        AbstractC16662c.m22023a(str);
    }

    /* renamed from: b */
    private boolean m19151b() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* renamed from: b */
    private boolean m19149b(Context context) {
        return C17219s.m19098a(context).m19099a(EnumC17027hk.NotificationAutoGroupSwitch.m20262a(), true);
    }

    /* renamed from: c */
    private boolean m19147c(Notification notification) {
        if (notification == null) {
            return false;
        }
        Object a = C16793an.m21382a((Object) notification, "isGroupSummary", (Object[]) null);
        if (a instanceof Boolean) {
            return ((Boolean) a).booleanValue();
        }
        return false;
    }

    /* renamed from: d */
    private boolean m19146d(Notification notification) {
        if (notification == null || notification.getGroup() == null || notification.extras == null) {
            return false;
        }
        long j = notification.extras.getLong("push_src_group_time");
        return notification.getGroup().equals(String.format("pushmask_%s_%s", Long.valueOf(j), m19161a(notification)));
    }

    /* renamed from: a */
    public String m19157a(Context context, Notification.Builder builder, String str) {
        if (!m19151b() || !m19160a(context)) {
            return str;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Bundle extras = builder.getExtras();
        extras.putString("push_src_group_name", str);
        extras.putLong("push_src_group_time", currentTimeMillis);
        return String.format("pushmask_%s_%s", Long.valueOf(currentTimeMillis), str);
    }

    /* renamed from: a */
    public void m19159a(Context context, int i, Notification notification) {
        if (m19151b()) {
            if (m19160a(context)) {
                try {
                    m19148b(context, i, notification);
                } catch (Exception e) {
                    AbstractC16662c.m22023a("group notify handle restore error " + e);
                }
            }
            if (m19149b(context)) {
                try {
                    m19158a(context, i, notification, true);
                } catch (Exception e2) {
                    AbstractC16662c.m22023a("group notify handle auto error " + e2);
                }
            }
        }
    }
}
