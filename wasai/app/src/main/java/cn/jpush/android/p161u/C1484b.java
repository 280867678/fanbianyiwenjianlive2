package cn.jpush.android.p161u;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.C1383h;
import cn.jpush.android.helper.C1384i;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p138aa.C1304c;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p156p.C1406b;
import cn.jpush.android.p159s.C1424a;
import cn.jpush.android.p159s.C1438g;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.u.b */
/* loaded from: classes.dex */
public class C1484b {

    /* renamed from: a */
    private static int f7127a = 120;

    /* renamed from: b */
    private static volatile C1484b f7128b;

    /* renamed from: h */
    private long f7134h;

    /* renamed from: c */
    private boolean f7129c = true;

    /* renamed from: d */
    private int f7130d = 0;

    /* renamed from: e */
    private int f7131e = 0;

    /* renamed from: f */
    private boolean f7132f = false;

    /* renamed from: g */
    private boolean f7133g = false;

    /* renamed from: i */
    private String f7135i = "";

    /* renamed from: j */
    private long f7136j = 0;

    /* renamed from: k */
    private String f7137k = "";

    /* renamed from: l */
    private long f7138l = 0;

    /* renamed from: m */
    private long f7139m = 43200;

    /* renamed from: n */
    private AbstractC1490e f7140n = new AbstractC1490e() { // from class: cn.jpush.android.u.b.1
        @Override // cn.jpush.android.p161u.AbstractC1490e
        /* renamed from: a */
        public void mo17755a(Message message) {
            if (message != null && message.what == 1004) {
                Context context = JPushConstants.mApplicationContext;
                Bundle bundle = new Bundle();
                bundle.putBoolean("force", true);
                C1484b.this.m17790a(context, "tcp_send_rtc", bundle);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jpush.android.u.b$a */
    /* loaded from: classes.dex */
    public class C1486a extends AbstractRunnableC1327e {

        /* renamed from: b */
        private Context f7143b;

        /* renamed from: c */
        private String f7144c;

        /* renamed from: d */
        private Bundle f7145d;

        public C1486a(Context context, String str, Bundle bundle) {
            this.f7143b = context;
            this.f7144c = str;
            this.f7145d = bundle;
            this.f6526f = "HbPeriodManager#Action";
        }

        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
        /* renamed from: a */
        public void mo17533a() {
            C1484b bVar;
            Context context;
            Bundle bundle;
            try {
                Logger.m18398d("InAppHbPeriodManager", "action: " + this.f7144c);
                if (this.f7144c.equals("tcp_rtc")) {
                    C1487c.m17769a().m17767a(this.f7143b, false);
                    bVar = C1484b.this;
                    context = this.f7143b;
                    bundle = this.f7145d;
                } else if (this.f7144c.equals("tcp_send_rtc")) {
                    C1484b.this.m17779c(this.f7143b, this.f7145d);
                    return;
                } else if ("special_rtc".equals(this.f7144c)) {
                    bVar = C1484b.this;
                    context = this.f7143b;
                    bundle = this.f7145d;
                } else {
                    return;
                }
                bVar.m17791a(context, bundle);
            } catch (Throwable th) {
                Logger.m18387ww("InAppHbPeriodManager", "tcp action failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static C1484b m17793a() {
        if (f7128b == null) {
            synchronized (C1484b.class) {
                if (f7128b == null) {
                    f7128b = new C1484b();
                }
            }
        }
        return f7128b;
    }

    /* renamed from: a */
    private boolean m17786a(boolean z) {
        return !z ? this.f7130d > 0 ? System.currentTimeMillis() - this.f7134h < ((long) (this.f7130d + (-4))) * 1000 : System.currentTimeMillis() - this.f7134h < 18000 : System.currentTimeMillis() - this.f7134h < 10000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m17779c(Context context, Bundle bundle) {
        boolean z = false;
        if (bundle != null) {
            try {
                z = bundle.getBoolean("force", false);
            } catch (Throwable th) {
                Logger.m18388w("InAppHbPeriodManager", "[rtcKeepAlive] failed, " + th.getMessage());
                return;
            }
        }
        if (m17786a(z)) {
            Logger.m18398d("InAppHbPeriodManager", "No need to in app rtc, Because it have succeed recently");
            return;
        }
        Logger.m18397dd("InAppHbPeriodManager", "Send heart beat");
        if (this.f7132f) {
            m17775e(context);
        } else {
            Logger.m18398d("InAppHbPeriodManager", "socket is closed or push isn't login");
        }
    }

    /* renamed from: f */
    private String m17773f(Context context) {
        if (JCoreHelper.getJCoreSDKVersionInt() < 266) {
            return "-4";
        }
        if (System.currentTimeMillis() - this.f7136j < 600000) {
            return this.f7135i;
        }
        String h = m17771h(context);
        this.f7135i = h;
        this.f7136j = System.currentTimeMillis();
        return h;
    }

    /* renamed from: g */
    private String m17772g(Context context) {
        if (System.currentTimeMillis() - this.f7138l < this.f7139m * 1000) {
            return this.f7137k;
        }
        String i = m17770i(context);
        this.f7139m = !TextUtils.isEmpty(i) ? 43200L : 360L;
        if (!TextUtils.isEmpty(i)) {
            try {
                JSONObject jSONObject = new JSONObject(i);
                i = jSONObject.optString("imei1", " ") + "$$" + jSONObject.optString("imei2", " ") + "$$" + jSONObject.optString("joad", " ") + "$$" + jSONObject.optString("android_id", " ") + "$$" + jSONObject.optString("manufacturer", " ") + "$$" + jSONObject.optString("model", " ") + "$$" + C1383h.m18349a() + "$$" + jSONObject.optString("os_version", " ") + "$$" + jSONObject.optString("language", " ");
            } catch (Throwable th) {
                Logger.m18388w("InAppHbPeriodManager", "get device info failed, " + th.getMessage());
            }
        }
        this.f7137k = i;
        this.f7138l = System.currentTimeMillis();
        return i;
    }

    /* renamed from: h */
    private static String m17771h(Context context) {
        Object onEvent = JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 85, null, null, new Object[0]);
        return onEvent instanceof String ? (String) onEvent : "";
    }

    /* renamed from: i */
    private static String m17770i(Context context) {
        Object onEvent = JCoreManager.onEvent(context, JPushConstants.SDK_TYPE, 86, null, null, new Object[0]);
        return onEvent instanceof JSONObject ? ((JSONObject) onEvent).toString() : "";
    }

    /* renamed from: a */
    public synchronized void m17792a(Context context) {
        if (!this.f7133g) {
            this.f7131e = 0;
            Logger.m18398d("InAppHbPeriodManager", "start push period worker...");
            C1491f.m17754a().m17750b();
            C1487c.m17769a().m17767a(context, true);
            this.f7133g = true;
        }
    }

    /* renamed from: a */
    public void m17791a(Context context, Bundle bundle) {
        long j;
        if (C1352a.m18471d(context)) {
            Logger.m18397dd("InAppHbPeriodManager", "[rtc] tcp has close by active");
            return;
        }
        boolean z = true;
        if (bundle != null) {
            z = bundle.getBoolean("force", true);
            j = bundle.getLong("delay_time", 0L);
        } else {
            j = 0;
        }
        if (j <= 0) {
            m17779c(context, bundle);
        } else {
            C1491f.m17754a().m17748b(1004, j, this.f7140n);
        }
        Logger.m18392i("InAppHbPeriodManager", "send rtc force=" + z + " delay=" + j);
    }

    /* renamed from: a */
    public void m17790a(Context context, String str, Bundle bundle) {
        Logger.m18398d("InAppHbPeriodManager", "[doAction] action: " + str + ", userInAppHb: " + this.f7129c);
        m17792a(context);
        JCoreHelper.normalExecutor(context, "InAppHbPeriodManager", new C1486a(context, str, bundle));
    }

    /* renamed from: a */
    public void m17789a(Context context, String str, boolean z, long j) {
        try {
            Logger.m18398d("InAppHbPeriodManager", "[sendRtcToTcp], action: " + str + ", force: " + z + ", delayTime: " + j);
            Bundle bundle = new Bundle();
            bundle.putBoolean("force", z);
            bundle.putLong("delay_time", j * 1000);
            m17790a(context, str, bundle);
        } catch (Throwable th) {
            Logger.m18387ww("InAppHbPeriodManager", "sendRtcToTcp error:" + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m17788a(Context context, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            if (jSONObject2 != null) {
                int optInt = jSONObject2.optInt("inapp_next_time");
                Logger.m18398d("InAppHbPeriodManager", "need request in app soon, next_time: " + optInt);
                m17789a(context, "special_rtc", true, (long) Math.max(optInt, 0));
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppHbPeriodManager", "[handleCtrlNextInAppCmd] error:" + th.getMessage());
        }
    }

    /* renamed from: b */
    public void m17784b(Context context) {
        this.f7132f = true;
        Logger.m18398d("InAppHbPeriodManager", "onLoginedIn ...");
    }

    /* renamed from: b */
    public void m17783b(Context context, Bundle bundle) {
        if (this.f7132f && bundle != null) {
            C1438g.m18014a(bundle.getString("activity_name"), bundle.getInt("state"), bundle.getBoolean("type"));
        }
    }

    /* renamed from: b */
    public void m17782b(Context context, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            Logger.m18398d("InAppHbPeriodManager", "handleCtrlHeartBeatCmd cmd content: " + jSONObject2);
            if (jSONObject2 != null) {
                this.f7129c = jSONObject2.optBoolean("use_inapp");
                if (this.f7129c) {
                    int optInt = jSONObject2.optInt("inapp_interval");
                    int optInt2 = jSONObject2.optInt("inapp_max_interval", f7127a);
                    if (optInt2 <= f7127a) {
                        f7127a = f7127a;
                    }
                    f7127a = optInt2;
                    if (optInt <= 0) {
                        Logger.m18388w("InAppHbPeriodManager", "hb_interval is less than 0, will use 15s");
                        this.f7130d = 15;
                    } else if (optInt >= f7127a / 2) {
                        Logger.m18388w("InAppHbPeriodManager", "hb_interval is more than " + f7127a + ", will use " + f7127a + "s");
                        this.f7130d = f7127a;
                        this.f7130d = 0;
                    } else {
                        Logger.m18388w("InAppHbPeriodManager", "set ssp heartbeat interval:" + optInt);
                        this.f7130d = optInt;
                    }
                    m17792a(context);
                    C1487c.m17769a().m17767a(context, true);
                    return;
                }
                C1487c.m17769a().m17768a(context);
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppHbPeriodManager", "[InAppHbPeriodManager] handleCtrlHeartBeatCmd error:" + th);
        }
    }

    /* renamed from: b */
    public boolean m17785b() {
        return this.f7129c;
    }

    /* renamed from: c */
    public void m17781c() {
        int i;
        int i2 = this.f7131e;
        int i3 = this.f7130d;
        if (i3 > 0) {
            if (i2 == 0) {
                i = i3 * 2;
            } else {
                int i4 = i2 * 2;
                int i5 = f7127a;
                if (i4 < i5) {
                    i = i2 * 2;
                } else {
                    this.f7131e = i5;
                }
            }
            this.f7131e = i;
        }
        Logger.m18398d("InAppHbPeriodManager", "updateHeartBeatInterval  -- current HeartBeatInterval = " + this.f7131e + ", old hbInterval: " + i2);
    }

    /* renamed from: c */
    public void m17780c(Context context) {
        Logger.m18398d("InAppHbPeriodManager", "[onTcpDisconnected] hb cancel");
        if (m17785b()) {
            C1487c.m17769a().m17768a(context);
        }
        this.f7132f = false;
        this.f7133g = false;
        this.f7130d = 0;
    }

    /* renamed from: d */
    public int m17778d() {
        Logger.m18398d("InAppHbPeriodManager", "getHeartBeatInterval  -- current HeartBeatInterval = " + this.f7131e);
        int i = this.f7130d;
        if (i <= 0) {
            return f7127a;
        }
        int i2 = this.f7131e;
        return i2 == 0 ? i : i2;
    }

    /* renamed from: d */
    public void m17777d(Context context) {
        if (m17785b()) {
            if (m17778d() >= f7127a / 2 && this.f7130d > 0) {
                Logger.m18398d("InAppHbPeriodManager", "change foreground hb large " + (f7127a / 2) + ", reset current hb");
                m17774f();
            }
            Logger.m18398d("InAppHbPeriodManager", "change to foreground, force send rtc now(pull in app)");
            m17789a(context, "special_rtc", true, 0L);
        }
    }

    /* renamed from: e */
    public int m17776e() {
        Logger.m18398d("InAppHbPeriodManager", "getNextHbIntervalForLog  -- current HeartBeatInterval = " + this.f7131e);
        int i = this.f7130d;
        if (i <= 0) {
            return f7127a;
        }
        int i2 = this.f7131e;
        if (i2 == 0) {
            int i3 = i * 2;
            int i4 = f7127a;
            return i3 < i4 / 2 ? i * 2 : i4;
        }
        int i5 = i2 * 2;
        int i6 = f7127a;
        return i5 < i6 / 2 ? i2 * 2 : i6;
    }

    /* renamed from: e */
    public void m17775e(Context context) {
        try {
            if (C1438g.m18004d(context)) {
                Logger.m18398d("InAppHbPeriodManager", "current page in black list, not send hb");
                long uid = JCoreHelper.getUid(context);
                C1374c.m18377a(uid + "", 1325, context);
                return;
            }
            int i = C1406b.f6883a;
            if (i != 2) {
                i = C1320a.m18633l(context) ? 1 : 0;
                Logger.m18398d("InAppHbPeriodManager", "send heartbeat local userType= " + C1406b.f6883a + ", use process importance to judge type: " + i);
            }
            int i2 = C1406b.f6885c ? 1 : 0;
            byte g = C1424a.m18077g(context);
            byte b = C1384i.m18330b(context);
            int a = C1384i.m18337a(context);
            String f = m17773f(context);
            String g2 = m17772g(context);
            Logger.m18398d("InAppHbPeriodManager", "send status report - userType:" + i + ", supportInstall:" + i2 + ", sspLayoutVersion=" + a + " , suppprtINAPP:" + ((int) g) + ", supportSSP: " + ((int) b) + ", pkgIndex: " + f + ", devInfo: " + g2);
            JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 35, 3, 1L, 0L, C1304c.m18778a(i, i2, 1, a, g, b, f, g2));
            this.f7134h = System.currentTimeMillis();
        } catch (Throwable th) {
            Logger.m18388w("InAppHbPeriodManager", "send hb failed, error: " + th.getMessage());
        }
    }

    /* renamed from: f */
    public void m17774f() {
        this.f7131e = 0;
        C1487c.m17769a().m17765b();
    }
}
