package cn.jpush.android.p166y;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.C1322b;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p166y.C1526c;
import cn.jpush.android.service.SchedulerReceiver;
import com.p416ut.device.AidConstants;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.y.f */
/* loaded from: classes.dex */
public class C1531f {

    /* renamed from: a */
    private static volatile C1531f f7329a;

    /* renamed from: b */
    private LinkedList<C1533a> f7330b;

    /* renamed from: c */
    private final Comparator<C1533a> f7331c = new Comparator<C1533a>() { // from class: cn.jpush.android.y.f.1
        /* renamed from: a */
        public int compare(C1533a aVar, C1533a aVar2) {
            if (aVar.f7333a < aVar2.f7333a) {
                return -1;
            }
            return aVar.f7333a == aVar2.f7333a ? 0 : 1;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jpush.android.y.f$a */
    /* loaded from: classes.dex */
    public static class C1533a {

        /* renamed from: a */
        private long f7333a;

        /* renamed from: b */
        private boolean f7334b;

        /* renamed from: c */
        private C1356d f7335c;

        /* renamed from: d */
        private int f7336d;

        public C1533a(long j, int i) {
            this.f7333a = j;
            this.f7334b = false;
            this.f7336d = i;
        }

        public C1533a(long j, C1356d dVar) {
            this.f7333a = j;
            this.f7334b = true;
            this.f7335c = dVar;
        }

        public C1533a(JSONObject jSONObject) {
            try {
                this.f7333a = jSONObject.getLong("operationTime");
                this.f7334b = jSONObject.optBoolean("showOrDismiss");
                String optString = jSONObject.optString("pushEntity");
                if (!TextUtils.isEmpty(optString)) {
                    this.f7335c = C1356d.m18428a(optString);
                }
                this.f7336d = jSONObject.optInt("notifyId");
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public JSONObject m17508a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("operationTime", this.f7333a);
                jSONObject.put("showOrDismiss", this.f7334b);
                if (this.f7334b) {
                    jSONObject.put("pushEntity", this.f7335c != null ? this.f7335c.m18420c() : null);
                } else {
                    jSONObject.put("notifyId", this.f7336d);
                }
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public String toString() {
            return "Item{operationTime=" + this.f7333a + ", showOrDismiss=" + this.f7334b + ", pushEntity=" + this.f7335c + ", notifyId=" + this.f7336d + '}';
        }
    }

    private C1531f() {
    }

    /* renamed from: a */
    public static C1531f m17515a() {
        if (f7329a == null) {
            synchronized (C1531f.class) {
                if (f7329a == null) {
                    f7329a = new C1531f();
                }
            }
        }
        return f7329a;
    }

    /* renamed from: a */
    private static void m17512a(Context context, LinkedList<C1533a> linkedList, long j, C1533a aVar) {
        if (aVar != null) {
            if (aVar.f7333a > j) {
                linkedList.add(aVar);
            } else if (!aVar.f7334b) {
                Logger.m18398d("NotificationScheduler", "cancelNotification:" + aVar);
                C1526c.m17559d(context, aVar.f7336d);
            } else if (aVar.f7335c == null || !C1530e.m17519a(context, aVar.f7335c.f6711c, aVar.f7335c.f6715g)) {
                long b = C1322b.m18620b(aVar.f7335c.f6687ar);
                int a = C1526c.m17580a(aVar.f7335c);
                if (b <= 0) {
                    Logger.m18398d("NotificationScheduler", "handleNotification:" + aVar);
                    C1526c.C1528a.m17532a(context, aVar.f7335c);
                } else if (b <= j) {
                    Logger.m18398d("NotificationScheduler", "cancelNotification:" + aVar);
                    C1526c.m17559d(context, a);
                } else {
                    Logger.m18398d("NotificationScheduler", "handleNotification:" + aVar);
                    C1526c.C1528a.m17532a(context, aVar.f7335c);
                    linkedList.add(new C1533a(b, a));
                }
            } else {
                Logger.m18398d("NotificationScheduler", "item: " + aVar + " already cancel");
            }
        }
    }

    /* renamed from: b */
    private void m17510b(Context context, C1533a aVar) {
        try {
            Logger.m18398d("NotificationScheduler", "schedule item=" + aVar);
            Intent intent = new Intent(context, SchedulerReceiver.class);
            intent.setAction(SchedulerReceiver.DELAY_NOTIFY);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, AidConstants.EVENT_REQUEST_STARTED, intent, 0);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager != null) {
                if (Build.VERSION.SDK_INT >= 19) {
                    alarmManager.setWindow(0, aVar.f7333a, 300L, broadcast);
                } else {
                    alarmManager.set(0, aVar.f7333a, broadcast);
                }
                Logger.m18398d("NotificationScheduler", "setAlarm at=" + C1322b.m18621a("yyyy-MM-dd HH:mm:ss").format(new Date(aVar.f7333a)));
            }
        } catch (Throwable th) {
            Logger.m18387ww("NotificationScheduler", "can't trigger alarm cause by exception:" + th);
        }
    }

    /* renamed from: a */
    public void m17514a(Context context) {
        this.f7330b = new LinkedList<>();
        String str = (String) C1351Sp.get(context, Key.NotiSchedule());
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.f7330b.add(new C1533a(jSONArray.getJSONObject(i)));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public synchronized void m17513a(Context context, C1533a aVar) {
        m17514a(context);
        LinkedList<C1533a> linkedList = new LinkedList<>();
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = aVar != null;
        Iterator<C1533a> it2 = this.f7330b.iterator();
        while (it2.hasNext()) {
            C1533a next = it2.next();
            if (z && next.f7333a > aVar.f7333a) {
                m17512a(context, linkedList, currentTimeMillis, aVar);
                z = false;
            }
            m17512a(context, linkedList, currentTimeMillis, next);
        }
        if (z) {
            m17512a(context, linkedList, currentTimeMillis, aVar);
        }
        this.f7330b = linkedList;
        m17511b(context);
        if (!linkedList.isEmpty()) {
            m17510b(context, linkedList.getFirst());
        }
    }

    /* renamed from: b */
    public void m17511b(Context context) {
        LinkedList<C1533a> linkedList = this.f7330b;
        if (linkedList != null && !linkedList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<C1533a> it2 = this.f7330b.iterator();
            while (it2.hasNext()) {
                jSONArray.put(it2.next().m17508a());
            }
            String jSONArray2 = jSONArray.toString();
            Collections.sort(this.f7330b, this.f7331c);
            C1351Sp.set(context, Key.NotiSchedule().set(jSONArray2));
        }
    }
}
