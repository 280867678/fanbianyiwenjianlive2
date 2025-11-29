package cn.jpush.android.p157q;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;
import cn.jpush.android.p144d.C1354b;
import cn.jpush.android.p144d.C1356d;
import cn.jpush.android.p159s.AbstractC1426b;
import cn.jpush.android.p159s.AbstractC1442i;
import cn.jpush.android.p159s.C1424a;
import cn.jpush.android.p159s.C1433f;
import cn.jpush.android.p159s.C1438g;
import cn.jpush.android.p159s.C1446l;
import cn.jpush.android.p159s.C1459p;
import cn.jpush.android.p163v.C1508c;
import cn.jpush.android.p166y.C1526c;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.q.b */
/* loaded from: classes.dex */
public class C1408b extends AbstractC1426b {

    /* renamed from: a */
    private static volatile C1408b f6889a;

    /* renamed from: f */
    private C1446l f6894f;

    /* renamed from: d */
    private AtomicInteger f6892d = new AtomicInteger(0);

    /* renamed from: e */
    private int f6893e = 0;

    /* renamed from: b */
    private ConcurrentHashMap<Integer, AbstractC1442i> f6890b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private C1433f f6891c = new C1433f();

    private C1408b() {
    }

    /* renamed from: a */
    public static C1408b m18203a() {
        if (f6889a == null) {
            synchronized (C1408b.class) {
                if (f6889a == null) {
                    f6889a = new C1408b();
                }
            }
        }
        return f6889a;
    }

    /* renamed from: a */
    private AbstractC1442i m18202a(int i) {
        AbstractC1442i iVar = this.f6890b.get(Integer.valueOf(i));
        if (iVar == null) {
            synchronized (C1408b.class) {
                try {
                    switch (i) {
                        case 200:
                            iVar = new C1424a(this.f6891c, this);
                            break;
                        case 201:
                            iVar = new C1459p(this.f6891c, this);
                            break;
                    }
                    if (iVar != null) {
                        this.f6890b.put(Integer.valueOf(i), iVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Logger.m18398d("InAppMessagingManager", "init in app message, type: " + i);
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18193a(Context context, String str, Bundle bundle) {
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, str, bundle);
    }

    /* renamed from: a */
    public static void m18192a(Context context, String str, C1356d dVar, boolean z) {
        if (context == null || dVar == null) {
            Logger.m18388w("InAppMessagingManager", "[sendInAppMsgToUserReceiver] unexpected error, context: " + context + ", message: " + dVar);
        } else if (dVar.f6654aK == 1 || z) {
            C1526c.m17585a(context, str, dVar, (Intent) null);
        }
    }

    /* renamed from: b */
    private void m18187b(int i) {
        this.f6892d = new AtomicInteger(i);
    }

    /* renamed from: b */
    private void m18184b(Context context, int i, int i2) {
        m18187b(i);
        this.f6893e = i2;
        Bundle bundle = new Bundle();
        bundle.putInt("display_state", i);
        bundle.putInt("in_app_type", i2);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "in_app_display_state", bundle);
    }

    /* renamed from: b */
    private void m18180b(Context context, String str, int i, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("activity_name", str);
        bundle.putInt("state", i);
        bundle.putBoolean("type", z);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "handle_life_resume", bundle);
    }

    /* renamed from: c */
    private void m18179c(Context context) {
        for (Integer num : this.f6890b.keySet()) {
            AbstractC1442i iVar = this.f6890b.get(Integer.valueOf(num.intValue()));
            if (iVar != null) {
                iVar.mo17876d(context);
            }
        }
    }

    /* renamed from: d */
    private void m18175d(final Context context) {
        try {
            Logger.m18398d("InAppMessagingManager", "change to foreground, start delay to deal cache message, delay time: 5000");
            m18173e(context);
            this.f6894f = new C1446l();
            this.f6894f.m17919a(new C1446l.AbstractC1448a() { // from class: cn.jpush.android.q.b.1
                @Override // cn.jpush.android.p159s.C1446l.AbstractC1448a
                /* renamed from: a */
                public void mo17845a() {
                    Logger.m18398d("InAppMessagingManager", "timer time-up to process cache message");
                    C1408b.this.m18193a(context, "in_app_msg_handle", (Bundle) null);
                }
            }, 5000L, 1000L);
        } catch (Throwable th) {
            Logger.m18388w("InAppMessagingManager", "start delay timer failed: " + th.getMessage());
        }
    }

    /* renamed from: e */
    private void m18173e(Context context) {
        C1446l lVar = this.f6894f;
        if (lVar != null) {
            lVar.m17920a();
        }
    }

    /* renamed from: e */
    private void m18172e(Context context, C1356d dVar) {
        if (dVar == null) {
            Logger.m18398d("InAppMessagingManager", "message is null, no message to deal");
            return;
        }
        AbstractC1442i a = m18202a(dVar.f6706bj);
        if (a == null) {
            Logger.m18388w("InAppMessagingManager", "[processMessage] unexpected error infs is null");
            return;
        }
        if (!dVar.f6708bl) {
            if (!a.mo17988a(context, dVar.f6706bj == this.f6893e, dVar) && this.f6892d.get() != 0) {
                Logger.m18398d("InAppMessagingManager", "message not display, cache recv message, type: " + dVar.f6706bj + ", status: " + this.f6892d.get());
                a.mo17881b(context, dVar);
                return;
            }
        }
        this.f6893e = dVar.f6706bj;
        m18187b(1);
        a.mo17885a(context, dVar);
    }

    /* renamed from: f */
    private synchronized C1356d m18171f(Context context, C1356d dVar) {
        AbstractC1442i iVar;
        int a;
        try {
            int i = 0;
            int i2 = 0;
            for (Integer num : this.f6890b.keySet()) {
                int intValue = num.intValue();
                AbstractC1442i iVar2 = this.f6890b.get(Integer.valueOf(intValue));
                if (iVar2 != null && i2 <= (a = iVar2.mo17888a(context)) && iVar2.mo17879c(context)) {
                    if (i2 != a || i == 0) {
                        i = intValue;
                        i2 = a;
                    } else if (intValue == 200) {
                        i = intValue;
                    }
                }
            }
            if (this.f6890b.size() > 0) {
                iVar = this.f6890b.get(Integer.valueOf(i));
            } else {
                Logger.m18398d("InAppMessagingManager", "first start create notify to check file cache");
                iVar = m18202a(201);
            }
            if (iVar == null) {
                Logger.m18398d("InAppMessagingManager", "no other in app message to deal, type: " + i);
                return dVar;
            }
            C1356d b = iVar.mo17882b(context);
            if (dVar != null) {
                if (b == null) {
                    return dVar;
                }
                b.f6689at = dVar.f6689at;
                if (iVar.mo17888a(context) <= dVar.f6707bk) {
                    iVar.mo17881b(context, b);
                    return dVar;
                }
                AbstractC1442i a2 = m18202a(dVar.f6706bj);
                if (a2 != null) {
                    a2.mo17881b(context, dVar);
                }
            }
            Logger.m18398d("InAppMessagingManager", "deal cache message, type: " + i + ", priority: " + i2);
            return b;
        } catch (Throwable th) {
            Logger.m18388w("InAppMessagingManager", "get message for priority failed, " + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public void m18201a(Context context) {
        Logger.m18398d("InAppMessagingManager", "back to background for service");
        m18179c(context);
    }

    /* renamed from: a */
    public void m18200a(Context context, int i) {
        for (Integer num : this.f6890b.keySet()) {
            AbstractC1442i a = m18202a(num.intValue());
            if (a != null) {
                a.mo17887a(context, i);
            }
        }
    }

    @Override // cn.jpush.android.p159s.AbstractC1426b
    /* renamed from: a */
    public void mo18075a(Context context, int i, int i2) {
        String str;
        String str2;
        Logger.m18397dd("InAppMessagingManager", "message status changed, type: " + i + ", status: " + i2);
        m18184b(context, i2, i);
        if (i2 == 0) {
            if (!C1320a.m18633l(context)) {
                str = "InAppMessagingManager";
                str2 = "not in foreground, handle next in app stop";
            } else if (C1438g.m18004d(context)) {
                str = "InAppMessagingManager";
                str2 = "current black list not handle inapp msg";
            } else {
                m18193a(context, "in_app_msg_handle", (Bundle) null);
                return;
            }
            Logger.m18398d(str, str2);
        }
    }

    /* renamed from: a */
    public void m18199a(Context context, Bundle bundle) {
        if (this.f6892d.get() != 0) {
            Logger.m18397dd("InAppMessagingManager", "not handle message in no-idle status, status: " + this.f6892d.get());
        } else if (C1352a.m18471d(context)) {
            Logger.m18392i("InAppMessagingManager", "Service is stopped, give up all the cache message");
        } else if (!JPushConstants.isTcpConnected()) {
            Logger.m18392i("InAppMessagingManager", "tcp is disconnected, give up to deal cache message");
        } else {
            m18172e(context, m18171f(context, null));
        }
    }

    /* renamed from: a */
    public void m18198a(Context context, C1356d dVar) {
        m18172e(context, m18171f(context, dVar));
    }

    /* renamed from: a */
    public void m18197a(Context context, C1508c cVar, int i) {
        if (cVar == null) {
            Logger.m18388w("InAppMessagingManager", "[onJsLoadedCallback] message is null");
            return;
        }
        try {
            AbstractC1442i a = m18202a(cVar.m17690s().f6706bj);
            if (a == null) {
                Logger.m18388w("InAppMessagingManager", "unexpected error of infs is null");
            } else {
                a.mo17884a(context, cVar, i);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m18196a(Context context, C1508c cVar, String str) {
        if (cVar == null) {
            Logger.m18388w("InAppMessagingManager", "[onJsDataReport] message is null");
            return;
        }
        try {
            AbstractC1442i a = m18202a(cVar.m17690s().f6706bj);
            if (a == null) {
                Logger.m18388w("InAppMessagingManager", "unexpected error of infs is null");
            } else {
                a.mo17990a(context, cVar, str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m18195a(Context context, String str) {
        for (Integer num : this.f6890b.keySet()) {
            AbstractC1442i iVar = this.f6890b.get(Integer.valueOf(num.intValue()));
            if (iVar != null) {
                iVar.mo17987b(context.getApplicationContext(), str);
            }
        }
        m18194a(context.getApplicationContext(), str, 0, true);
    }

    @Override // cn.jpush.android.p159s.AbstractC1426b
    /* renamed from: a */
    public void mo18074a(Context context, String str, int i) {
        C1356d dVar = new C1356d();
        dVar.f6711c = str;
        dVar.f6706bj = i;
        m18192a(context, "cn.jpush.android.intent.NOTIFY_INAPP_CANCEL", dVar, true);
    }

    /* renamed from: a */
    public void m18194a(Context context, String str, int i, boolean z) {
        C1438g.m18014a(str, i, z);
        m18180b(context, str, i, z);
    }

    /* renamed from: a */
    public void m18191a(Context context, String str, boolean z) {
        m18194a(context, str, z ? 1 : 0, false);
        if (z) {
            if (!C1438g.m18009b(context, str)) {
                return;
            }
        } else if (C1438g.m18002e(context)) {
            return;
        }
        m18200a(context, 1);
    }

    /* renamed from: a */
    public void m18190a(Context context, JSONObject jSONObject) {
        try {
            String optString = jSONObject.getJSONObject("content").optString("ids");
            if (!TextUtils.isEmpty(optString)) {
                Logger.m18398d("InAppMessagingManager", "dealCancelInAppMessage ids=" + optString);
                AbstractC1442i a = m18202a(201);
                if (a == null) {
                    Logger.m18387ww("InAppMessagingManager", "unexpected error, infs is null");
                } else {
                    a.mo17874d(context, optString);
                }
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppMessagingManager", "[cancelInAppMessage] parse ids json failed, " + th.getMessage());
        }
    }

    /* renamed from: a */
    public void m18188a(C1508c cVar, int i, String str) {
        if (cVar == null) {
            Logger.m18388w("InAppMessagingManager", "[onWebInAppClick] message is null");
            return;
        }
        try {
            AbstractC1442i a = m18202a(cVar.m17690s().f6706bj);
            if (a == null) {
                Logger.m18388w("InAppMessagingManager", "unexpected error of infs is null");
            } else {
                a.mo17883a(cVar, i, str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m18186b(Context context) {
        AbstractC1442i a = m18202a(200);
        if (a != null) {
            a.mo17985f(context);
        }
    }

    /* renamed from: b */
    public void m18185b(Context context, int i) {
        switch (i) {
            case 0:
                m18179c(context);
                return;
            case 1:
            case 2:
                if (this.f6892d.get() != 0) {
                    Logger.m18398d("InAppMessagingManager", "to foreground message channel not idle. status: " + this.f6892d.get());
                    return;
                }
                m18175d(context);
                return;
            default:
                return;
        }
    }

    /* renamed from: b */
    public void m18183b(Context context, Bundle bundle) {
        if (bundle != null) {
            int i = bundle.getInt("display_state");
            this.f6893e = bundle.getInt("in_app_type");
            m18187b(i);
        }
    }

    /* renamed from: b */
    public void m18182b(Context context, C1356d dVar) {
        if (dVar == null) {
            Logger.m18388w("InAppMessagingManager", "[handleInAppMessage] message is null");
            return;
        }
        try {
            AbstractC1442i a = m18202a(dVar.f6706bj);
            if (a == null) {
                Logger.m18388w("InAppMessagingManager", "[handleInAppMessage] unexpected error of infs is null");
            } else {
                a.mo17878c(context, dVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m18181b(Context context, String str) {
        for (Integer num : this.f6890b.keySet()) {
            AbstractC1442i iVar = this.f6890b.get(Integer.valueOf(num.intValue()));
            if (iVar != null) {
                iVar.mo17989a(context.getApplicationContext(), str);
            }
        }
        m18194a(context.getApplicationContext(), str, 1, true);
    }

    /* renamed from: c */
    public void m18177c(Context context, C1356d dVar) {
        if (dVar == null) {
            Logger.m18388w("InAppMessagingManager", "[dismissInAppMessage] message is null");
            return;
        }
        try {
            AbstractC1442i a = m18202a(dVar.f6706bj);
            if (a == null) {
                Logger.m18388w("InAppMessagingManager", "[dismissInAppMessage] unexpected error of infs is null");
            } else {
                a.mo17875d(context, dVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m18176c(Context context, String str) {
        for (Integer num : this.f6890b.keySet()) {
            AbstractC1442i iVar = this.f6890b.get(Integer.valueOf(num.intValue()));
            if (iVar != null) {
                iVar.mo17877c(context, str);
            }
        }
    }

    /* renamed from: c */
    public boolean m18178c(Context context, int i) {
        try {
            AbstractC1442i a = m18202a(i);
            if (a != null) {
                return a.mo17986e(context);
            }
            Logger.m18388w("InAppMessagingManager", "unexpected error of infs is null");
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public void m18174d(Context context, C1356d dVar) {
        if (context != null && dVar != null) {
            C1354b.m18441a(context, dVar);
        }
    }
}
