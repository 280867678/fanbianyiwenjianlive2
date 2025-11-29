package cn.jpush.android.p159s;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.View;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p157q.C1408b;
import cn.jpush.android.p159s.C1446l;
import cn.jpush.android.p160t.C1467b;
import cn.jpush.android.p163v.C1502a;
import cn.jpush.android.p163v.C1505b;
import cn.jpush.android.p163v.C1508c;
import cn.jpush.android.p163v.C1510e;
import com.p416ut.device.AidConstants;
import io.agora.rtc.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.s.f */
/* loaded from: classes.dex */
public class C1433f implements Handler.Callback, C1467b.AbstractC1468a {

    /* renamed from: a */
    private static Map<String, C1443j> f6975a;

    /* renamed from: d */
    private C1467b f6978d;

    /* renamed from: f */
    private C1446l f6980f;

    /* renamed from: g */
    private long f6981g;

    /* renamed from: b */
    private C1458o f6976b = new C1458o();

    /* renamed from: e */
    private HashMap<Integer, AbstractC1432e> f6979e = new LinkedHashMap();

    /* renamed from: c */
    private Handler f6977c = new Handler(Looper.getMainLooper(), this);

    public C1433f() {
        f6975a = new HashMap();
    }

    /* renamed from: a */
    private void m18060a() {
        if (this.f6980f != null) {
            Logger.m18398d("InAppDisplayHelper", "cancel js load timer");
            this.f6980f.m17920a();
        }
    }

    /* renamed from: a */
    private static void m18056a(Context context, int i, C1508c cVar) {
        C1443j jVar;
        if (context == null) {
            Logger.m18398d("InAppDisplayHelper", "set layout config failed with context is null.");
            return;
        }
        try {
            DisplayMetrics a = C1510e.m17684a(context);
            C1510e eVar = new C1510e();
            String a2 = C1510e.m17685a(i, 1);
            C1443j jVar2 = null;
            if (!(a2 == null || f6975a == null)) {
                switch (i) {
                    case 1:
                        jVar = eVar.m17683a(context, a, cVar);
                        break;
                    case 2:
                        jVar = eVar.m17679e(context, a, cVar);
                        break;
                    case 3:
                        jVar = eVar.m17681c(context, a, cVar);
                        break;
                    default:
                        jVar = null;
                        break;
                }
                if (jVar != null) {
                    f6975a.put(a2, jVar);
                }
            }
            String a3 = C1510e.m17685a(i, 2);
            if (a3 != null && f6975a != null) {
                switch (i) {
                    case 1:
                        jVar2 = eVar.m17682b(context, a, cVar);
                        break;
                    case 2:
                        jVar2 = eVar.m17678f(context, a, cVar);
                        break;
                    case 3:
                        jVar2 = eVar.m17680d(context, a, cVar);
                        break;
                }
                if (jVar2 != null) {
                    f6975a.put(a3, jVar2);
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDisplayHelper", "[setInAppLayoutConfig] failed, error: " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18053a(final Context context, final C1508c cVar) {
        m18060a();
        this.f6981g = System.currentTimeMillis();
        this.f6980f = new C1446l();
        this.f6980f.m17919a(new C1446l.AbstractC1448a() { // from class: cn.jpush.android.s.f.3
            @Override // cn.jpush.android.p159s.C1446l.AbstractC1448a
            /* renamed from: a */
            public void mo17845a() {
                Logger.m18387ww("InAppDisplayHelper", "js load callback timeout, time: " + (System.currentTimeMillis() - C1433f.this.f6981g));
                C1433f.this.m18055a(context, 1006, cVar, true, new Object[0]);
            }
        }, 10000L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18051a(Context context, C1508c cVar, boolean z) {
        int i;
        try {
            if (!cVar.m17695n() && !C1320a.m18633l(context)) {
                Logger.m18397dd("InAppDisplayHelper", "delay time up, is in background");
                m18055a(context, !z ? 1009 : 1010, cVar, true, new Object[0]);
            } else if (m18055a(context, 1012, cVar, false, new Object[0])) {
                m18055a(context, 1015, cVar, true, new Object[0]);
                Logger.m18397dd("InAppDisplayHelper", "message is intercepted, not to show");
            } else {
                Logger.m18398d("InAppDisplayHelper", "ready to display message");
                if (C1438g.m18004d(context)) {
                    Logger.m18398d("InAppDisplayHelper", "inapp message not display in black page");
                    m18055a(context, 1028, cVar, true, new Object[0]);
                    return;
                }
                int i2 = 100;
                if (C1320a.m18652c(context)) {
                    cVar.m17700i();
                }
                Activity a = C1427c.m18071a(context);
                if (a != null) {
                    i2 = this.f6976b.m17894a((Context) a, this.f6978d, false);
                }
                JSONObject jSONObject = new JSONObject();
                if (i2 != 0) {
                    m18055a(context, 1015, cVar, true, new Object[0]);
                    Logger.m18387ww("InAppDisplayHelper", "show in app message failed. displayCode: " + i2);
                    i = 1013;
                } else {
                    if (cVar.m17691r()) {
                        String canonicalName = a.getClass().getCanonicalName();
                        jSONObject.put("activity_name", canonicalName);
                        Logger.m18398d("InAppDisplayHelper", "show in app message success, report activity page name: " + canonicalName);
                    }
                    i = 1014;
                }
                m18055a(context, i, cVar, false, Integer.valueOf(i2), false, jSONObject);
                C1408b.m18192a(context, "cn.jpush.android.intent.IN_APP_MSG_ARRIVED_INTERVAL", cVar.m17690s(), false);
            }
        } catch (Throwable th) {
            Logger.m18387ww("InAppDisplayHelper", "in app message show failed" + th.getMessage());
            m18055a(context, 1008, cVar, true, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m18055a(Context context, int i, C1508c cVar, boolean z, Object... objArr) {
        boolean z2 = true;
        if (cVar != null) {
            int i2 = cVar.m17690s().f6706bj;
            Logger.m18398d("InAppDisplayHelper", "dispatch display action, eventType: " + i + ", inAppType: " + i2 + ", dismiss: " + z);
            AbstractC1432e eVar = this.f6979e.get(Integer.valueOf(i2));
            if (!(eVar == null || i == 1015)) {
                z2 = eVar.mo17886a(context, i, cVar, objArr).booleanValue();
            }
            if (z && m18026e(context) && eVar != null) {
                eVar.mo17886a(context, 1015, cVar, new Object[0]);
            }
        }
        return z2;
    }

    /* renamed from: b */
    private long m18037b(Context context, C1508c cVar) {
        long max = Math.max(System.currentTimeMillis() - C1427c.m18070b(), 0L);
        long max2 = Math.max(cVar.m17694o(), 0);
        Logger.m18398d("InAppDisplayHelper", "stayForeTime: " + max + ", delayDisTime: " + max2);
        if (max2 <= 0 || max >= max2) {
            Logger.m18398d("InAppDisplayHelper", "notify in-app message display directory, stay foreground time: " + max + ", server delay time: " + max2);
            return 0L;
        }
        long j = max2 - max;
        Logger.m18398d("InAppDisplayHelper", "notify in-app message should delay to show, delay time: " + j + ", server delay time: " + max2);
        m18055a(context, 1007, cVar, false, new Object[0]);
        return j;
    }

    /* renamed from: b */
    private static C1508c m18038b(Context context, C1356d dVar) {
        if (dVar == null) {
            return null;
        }
        try {
            Logger.m18398d("InAppDisplayHelper", "start buildAppMessage, message type: " + dVar.f6695az);
            switch (dVar.f6695az) {
                case 1:
                    return m18027d(context, dVar);
                case 2:
                    C1508c cVar = new C1508c(dVar);
                    m18056a(context, cVar.m17696m(), cVar);
                    return cVar;
                case 3:
                    return m18031c(context, dVar);
                default:
                    return null;
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppDisplayHelper", "in-app message buildAppMessage failed, " + th.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private boolean m18041b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: b */
    private boolean m18040b(Context context) {
        C1458o oVar = this.f6976b;
        return oVar != null && oVar.m17893a(this.f6978d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static C1443j m18032c(Context context, int i) {
        Throwable th;
        C1443j jVar = null;
        if (context == null) {
            Logger.m18398d("InAppDisplayHelper", "[getLayoutConfig] context is null");
            return null;
        }
        try {
            if (f6975a != null) {
                int d = m18028d(context);
                if (d < 0) {
                    Logger.m18398d("InAppDisplayHelper", "[getLayoutConfig] get screen orientation failed, curOrientation: " + d);
                    return null;
                }
                C1443j jVar2 = f6975a.get(C1510e.m17685a(i, d));
                if (jVar2 != null) {
                    return jVar2;
                }
                try {
                    Logger.m18398d("InAppDisplayHelper", "get in-app layout config failed, orientation config not exist");
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    jVar = jVar2;
                    Logger.m18388w("InAppDisplayHelper", "[getLayoutConfig] failed. err: " + th.getMessage());
                    return jVar;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return jVar;
    }

    /* renamed from: c */
    private static C1508c m18031c(Context context, C1356d dVar) {
        try {
            C1505b a = C1505b.m17708d().m17705a(dVar.f6645aB).m17706a(dVar.f6700bd).m17703b(dVar.f6664aU).m17704a(dVar).m17707a();
            m18056a(context, a.m17696m(), a);
            return a;
        } catch (Throwable th) {
            Logger.m18388w("InAppDisplayHelper", "build banner style message failed, err: " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m18033c(Context context) {
        C1458o oVar = this.f6976b;
        return oVar != null && oVar.m17890b(this.f6978d);
    }

    /* renamed from: d */
    private static int m18028d(Context context) {
        if (context == null) {
            return -1;
        }
        return context.getResources().getConfiguration().orientation;
    }

    /* renamed from: d */
    private static C1508c m18027d(Context context, C1356d dVar) {
        try {
            C1502a a = C1502a.m17720h().m17718a(dVar.f6664aU).m17715b(dVar.f6665aV).m17713c(dVar.f6666aW).m17717a(dVar.f6646aC).m17712c(dVar.f6645aB).m17714b(dVar.f6647aD).m17716a(dVar).m17719a();
            m18056a(context, a.m17696m(), a);
            return a;
        } catch (Throwable th) {
            Logger.m18388w("InAppDisplayHelper", "build banner style message failed, err: " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m18026e(final Context context) {
        try {
            m18060a();
            if (m18041b()) {
                m18025f(context);
                return true;
            }
            Logger.m18398d("InAppDisplayHelper", "dismiss in app change to main thread, curThread: " + Thread.currentThread().getName());
            if (this.f6977c == null) {
                return true;
            }
            this.f6977c.post(new AbstractRunnableC1327e("dismissInApp") { // from class: cn.jpush.android.s.f.4
                @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
                /* renamed from: a */
                public void mo17533a() {
                    C1433f.this.m18025f(context);
                }
            });
            return true;
        } catch (Throwable th) {
            Logger.m18388w("InAppDisplayHelper", "dismiss in app message failed, " + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m18025f(Context context) {
        C1458o oVar = this.f6976b;
        if (oVar != null) {
            try {
                oVar.m17895a(context, this.f6978d);
                this.f6978d.m17854a((C1467b.AbstractC1468a) null);
                this.f6978d = null;
            } catch (Throwable unused) {
            }
            Logger.m18398d("InAppDisplayHelper", "[destroy] windowManager destroy completed. thread: " + Thread.currentThread().getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m18059a(int i, AbstractC1432e eVar) {
        this.f6979e.put(Integer.valueOf(i), eVar);
    }

    /* renamed from: a */
    public void m18058a(Context context) {
        if (context != null && this.f6976b != null && this.f6978d != null && m18040b(context)) {
            if (this.f6976b.m17898a()) {
                C1508c b = this.f6978d.m17853b();
                b.f7256u = 4;
                m18055a(context, 1015, b, true, new Object[0]);
                return;
            }
            m18055a(context, 1024, this.f6978d.m17853b(), false, new Object[0]);
        }
    }

    /* renamed from: a */
    public void m18057a(Context context, int i) {
        try {
            if (!m18033c(context)) {
                Logger.m18398d("InAppDisplayHelper", "in app not inflate ready");
            } else if (this.f6977c != null && this.f6977c.hasMessages(AidConstants.EVENT_REQUEST_STARTED)) {
                Logger.m18398d("InAppDisplayHelper", "in app is in display delaying, drop it");
                this.f6977c.removeMessages(AidConstants.EVENT_REQUEST_STARTED);
                m18055a(context, i == 1 ? 1027 : 1029, this.f6978d.m17853b(), true, new Object[0]);
            } else if (m18040b(context)) {
                m18055a(context, i == 1 ? 1026 : 1029, this.f6978d.m17853b(), true, new Object[0]);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // cn.jpush.android.p160t.C1467b.AbstractC1468a
    /* renamed from: a */
    public void mo17848a(Context context, View view, Object obj) {
        m18055a(context, 1015, obj instanceof C1508c ? (C1508c) obj : null, true, new Object[0]);
    }

    /* renamed from: a */
    public void m18052a(final Context context, final C1508c cVar, int i) {
        Context context2;
        int i2;
        boolean z;
        Object[] objArr;
        C1433f fVar;
        m18060a();
        if (context == null || cVar == null) {
            Logger.m18388w("InAppDisplayHelper", "unexpected param is null, context is " + context + ", message is " + cVar);
            context2 = JPushConstants.mApplicationContext;
            i2 = 1018;
            z = true;
            objArr = new Object[0];
            fVar = this;
        } else if (i != 0) {
            i2 = 1005;
            z = true;
            objArr = new Object[]{Integer.valueOf(i)};
            fVar = this;
            context2 = context;
        } else {
            Logger.m18397dd("InAppDisplayHelper", "tpl load success will display");
            m18055a(context, 1004, cVar, false, new Object[0]);
            long b = m18037b(context, cVar);
            if (b > 0) {
                if (this.f6977c.hasMessages(AidConstants.EVENT_REQUEST_STARTED)) {
                    Logger.m18398d("InAppDisplayHelper", "remove delaying message");
                    this.f6977c.removeMessages(AidConstants.EVENT_REQUEST_STARTED);
                }
                Message message = new Message();
                message.what = AidConstants.EVENT_REQUEST_STARTED;
                message.arg1 = cVar.m17690s().f6706bj;
                message.arg2 = (int) b;
                Bundle bundle = new Bundle();
                bundle.putString("msg_data", cVar.m17689t());
                message.setData(bundle);
                this.f6977c.sendMessageDelayed(message, b);
                return;
            }
            this.f6977c.post(new AbstractRunnableC1327e() { // from class: cn.jpush.android.s.f.2
                @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
                /* renamed from: a */
                public void mo17533a() {
                    C1433f.this.m18051a(context, cVar, false);
                }
            });
            return;
        }
        fVar.m18055a(context2, i2, cVar, z, objArr);
    }

    /* renamed from: a */
    public void m18050a(Context context, String str) {
        C1458o oVar;
        if (m18040b(context) && (oVar = this.f6976b) != null && oVar.m17889b(str)) {
            m18055a(context, 1025, this.f6978d.m17853b(), false, new Object[0]);
        }
    }

    /* renamed from: a */
    public void m18049a(Context context, String str, boolean z, boolean z2) {
        int i;
        C1508c b;
        boolean z3;
        C1467b bVar;
        if (z2) {
            C1458o oVar = this.f6976b;
            if (oVar != null && oVar.m17898a() && m18040b(context)) {
                C1467b bVar2 = this.f6978d;
                if (bVar2 != null && bVar2.m17853b().m17697l().equals(str)) {
                    Logger.m18397dd("InAppDisplayHelper", "cancel alert notify message, msgId: " + str);
                } else {
                    return;
                }
            } else if (z) {
                i = 1022;
                b = this.f6978d.m17853b();
                z3 = false;
                m18055a(context, i, b, z3, new Object[0]);
            } else {
                return;
            }
        } else if (m18033c(context) && (bVar = this.f6978d) != null && bVar.m17853b().m17697l().equals(str)) {
            Logger.m18397dd("InAppDisplayHelper", "cancel notify message, msgId: " + str);
            Handler handler = this.f6977c;
            if (handler != null && handler.hasMessages(AidConstants.EVENT_REQUEST_STARTED)) {
                Logger.m18398d("InAppDisplayHelper", "remove delaying message");
                this.f6977c.removeMessages(AidConstants.EVENT_REQUEST_STARTED);
            }
        } else {
            return;
        }
        i = 1016;
        b = this.f6978d.m17853b();
        z3 = true;
        m18055a(context, i, b, z3, new Object[0]);
    }

    /* renamed from: a */
    public void m18042a(C1508c cVar, int i, String str) {
        int i2;
        boolean z;
        Object[] objArr;
        C1433f fVar;
        C1508c cVar2;
        Context context = JPushConstants.mApplicationContext;
        if (cVar == null) {
            Logger.m18387ww("InAppDisplayHelper", "onclick message is null");
            i2 = Constants.WARN_ADM_PLAYOUT_ABNORMAL_FREQUENCY;
            cVar2 = null;
            z = true;
            objArr = new Object[0];
            fVar = this;
        } else {
            i2 = i != 0 ? 1019 : 1021;
            if (i != 0) {
                C1408b.m18192a(context, "cn.jpush.android.intent.IN_APP_MSG_CLICK_INTERVAL", cVar.m17690s(), false);
            }
            z = i != 1;
            objArr = new Object[]{Integer.valueOf(i), str};
            fVar = this;
            cVar2 = cVar;
        }
        fVar.m18055a(context, i2, cVar2, z, objArr);
    }

    /* renamed from: a */
    public boolean m18054a(final Context context, C1356d dVar) {
        if (context == null || dVar == null) {
            Logger.m18388w("InAppDisplayHelper", "unexpected error, context is null");
            m18055a(JPushConstants.mApplicationContext, AidConstants.EVENT_REQUEST_STARTED, dVar != null ? new C1508c(dVar) : null, false, new Object[0]);
            return false;
        }
        Logger.m18398d("InAppDisplayHelper", "inflate message: type: " + dVar.f6695az + ", showPos: " + dVar.f6645aB + ", messageType: " + dVar.f6706bj);
        final C1508c b = m18038b(context, dVar);
        if (b == null) {
            Logger.m18388w("InAppDisplayHelper", "in-app message build message failed");
            m18055a(context, 1001, new C1508c(dVar), false, new Object[0]);
            return false;
        }
        this.f6977c.post(new AbstractRunnableC1327e("inflateInAppMessage") { // from class: cn.jpush.android.s.f.1
            /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
            @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void mo17533a() {
                /*
                    r10 = this;
                    cn.jpush.android.s.f r0 = cn.jpush.android.p159s.C1433f.this
                    android.content.Context r1 = r3
                    boolean r0 = cn.jpush.android.p159s.C1433f.m18047a(r0, r1)
                    r1 = 0
                    if (r0 == 0) goto L_0x0038
                    cn.jpush.android.s.f r0 = cn.jpush.android.p159s.C1433f.this
                    cn.jpush.android.t.b r0 = cn.jpush.android.p159s.C1433f.m18048a(r0)
                    cn.jpush.android.v.c r0 = r0.m17853b()
                    java.lang.String r0 = r0.m17697l()
                    java.lang.String r2 = "InAppDisplayHelper"
                    java.lang.String r3 = "has message display now, should override"
                    cn.jpush.android.helper.Logger.m18388w(r2, r3)
                    cn.jpush.android.s.f r4 = cn.jpush.android.p159s.C1433f.this
                    android.content.Context r5 = r3
                    r6 = 1017(0x3f9, float:1.425E-42)
                    cn.jpush.android.v.c r7 = r4
                    r8 = 0
                    r2 = 1
                    java.lang.Object[] r9 = new java.lang.Object[r2]
                    r9[r1] = r0
                    cn.jpush.android.p159s.C1433f.m18046a(r4, r5, r6, r7, r8, r9)
                    cn.jpush.android.s.f r0 = cn.jpush.android.p159s.C1433f.this
                    android.content.Context r2 = r3
                    cn.jpush.android.p159s.C1433f.m18034b(r0, r2)
                L_0x0038:
                    android.content.Context r0 = r3
                    cn.jpush.android.v.c r2 = r4
                    int r2 = r2.m17696m()
                    cn.jpush.android.s.j r0 = cn.jpush.android.p159s.C1433f.m18039b(r0, r2)
                    if (r0 == 0) goto L_0x007c
                    cn.jpush.android.s.f r2 = cn.jpush.android.p159s.C1433f.this
                    cn.jpush.android.v.c r3 = r4
                    cn.jpush.android.t.b r0 = cn.jpush.android.p160t.C1469c.m17847a(r0, r3)
                    cn.jpush.android.p159s.C1433f.m18043a(r2, r0)
                    cn.jpush.android.s.f r0 = cn.jpush.android.p159s.C1433f.this
                    cn.jpush.android.t.b r0 = cn.jpush.android.p159s.C1433f.m18048a(r0)
                    if (r0 == 0) goto L_0x007c
                    cn.jpush.android.s.f r0 = cn.jpush.android.p159s.C1433f.this
                    cn.jpush.android.t.b r0 = cn.jpush.android.p159s.C1433f.m18048a(r0)
                    android.content.Context r2 = r3
                    boolean r0 = r0.m17851c(r2)
                    if (r0 == 0) goto L_0x007d
                    cn.jpush.android.s.f r2 = cn.jpush.android.p159s.C1433f.this
                    android.content.Context r3 = r3
                    cn.jpush.android.v.c r4 = r4
                    cn.jpush.android.p159s.C1433f.m18045a(r2, r3, r4)
                    cn.jpush.android.s.f r2 = cn.jpush.android.p159s.C1433f.this
                    cn.jpush.android.t.b r2 = cn.jpush.android.p159s.C1433f.m18048a(r2)
                    cn.jpush.android.s.f r3 = cn.jpush.android.p159s.C1433f.this
                    r2.m17854a(r3)
                    goto L_0x007d
                L_0x007c:
                    r0 = 0
                L_0x007d:
                    if (r0 == 0) goto L_0x0084
                    r2 = 1003(0x3eb, float:1.406E-42)
                    r5 = 1003(0x3eb, float:1.406E-42)
                    goto L_0x0088
                L_0x0084:
                    r2 = 1002(0x3ea, float:1.404E-42)
                    r5 = 1002(0x3ea, float:1.404E-42)
                L_0x0088:
                    if (r0 == 0) goto L_0x008d
                    java.lang.String r0 = "wb inflate success"
                    goto L_0x008f
                L_0x008d:
                    java.lang.String r0 = "wb inflate failed"
                L_0x008f:
                    java.lang.String r2 = "InAppDisplayHelper"
                    cn.jpush.android.helper.Logger.m18397dd(r2, r0)
                    cn.jpush.android.s.f r3 = cn.jpush.android.p159s.C1433f.this
                    android.content.Context r4 = r3
                    cn.jpush.android.v.c r6 = r4
                    r7 = 0
                    java.lang.Object[] r8 = new java.lang.Object[r1]
                    cn.jpush.android.p159s.C1433f.m18046a(r3, r4, r5, r6, r7, r8)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p159s.C1433f.C14341.mo17533a():void");
            }
        });
        return true;
    }

    /* renamed from: b */
    public void m18036b(Context context, String str) {
        C1458o oVar;
        if (m18040b(context) && (oVar = this.f6976b) != null && oVar.m17889b(str)) {
            m18055a(context, 1023, this.f6978d.m17853b(), false, new Object[0]);
        }
    }

    /* renamed from: c */
    public void m18030c(Context context, String str) {
        C1458o oVar;
        if (context != null && (oVar = this.f6976b) != null && this.f6978d != null && oVar.m17892a(str) && m18040b(context)) {
            Logger.m18398d("InAppDisplayHelper", "[onActivityDestroyed], to dismiss in app, activityName: " + str);
            C1508c b = this.f6978d.m17853b();
            b.f7256u = 3;
            m18055a(context, 1015, b, true, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleMessage(android.os.Message r9) {
        /*
            r8 = this;
            int r0 = r9.what
            r1 = 0
            r2 = 1000(0x3e8, float:1.401E-42)
            if (r0 != r2) goto L_0x0061
            int r0 = r9.arg1
            android.content.Context r3 = cn.jpush.android.local.JPushConstants.mApplicationContext
            r0 = 1
            android.os.Bundle r9 = r9.getData()     // Catch: Throwable -> 0x002f
            if (r9 == 0) goto L_0x002d
            if (r3 == 0) goto L_0x002d
            java.lang.String r2 = "msg_data"
            java.lang.String r9 = r9.getString(r2)     // Catch: Throwable -> 0x002f
            cn.jpush.android.v.c r9 = cn.jpush.android.p163v.C1508c.m17701a(r9)     // Catch: Throwable -> 0x002f
            if (r9 == 0) goto L_0x002d
            java.lang.String r2 = "InAppDisplayHelper"
            java.lang.String r4 = "message delay up, start to display"
            cn.jpush.android.helper.Logger.m18398d(r2, r4)     // Catch: Throwable -> 0x002b
            r8.m18051a(r3, r9, r0)     // Catch: Throwable -> 0x002b
            goto L_0x004b
        L_0x002b:
            r9 = move-exception
            goto L_0x0031
        L_0x002d:
            r0 = 0
            goto L_0x004b
        L_0x002f:
            r9 = move-exception
            r0 = 0
        L_0x0031:
            java.lang.String r2 = "InAppDisplayHelper"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "handle message failed, "
            r4.append(r5)
            java.lang.String r9 = r9.getMessage()
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            cn.jpush.android.helper.Logger.m18388w(r2, r9)
        L_0x004b:
            if (r0 != 0) goto L_0x0061
            cn.jpush.android.t.b r9 = r8.f6978d
            if (r9 == 0) goto L_0x0056
            cn.jpush.android.v.c r9 = r9.m17853b()
            goto L_0x0057
        L_0x0056:
            r9 = 0
        L_0x0057:
            r5 = r9
            r4 = 1018(0x3fa, float:1.427E-42)
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r1]
            r2 = r8
            r2.m18055a(r3, r4, r5, r6, r7)
        L_0x0061:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p159s.C1433f.handleMessage(android.os.Message):boolean");
    }
}
