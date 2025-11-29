package com.vivo.push;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.vivo.push.p419b.InitCommand;
import com.vivo.push.p424g.BaseSharePreference;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.ContextDelegate;
import com.vivo.push.p424g.PushPackageUtils;
import com.vivo.push.p424g.SharePreferenceManager;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.vivo.push.h */
/* loaded from: classes2.dex */
public final class PushClientManager {

    /* renamed from: a */
    private static volatile PushClientManager f19272a;

    /* renamed from: h */
    private Context f19279h;

    /* renamed from: j */
    private BaseSharePreference f19281j;

    /* renamed from: k */
    private String f19282k;

    /* renamed from: l */
    private String f19283l;

    /* renamed from: o */
    private Boolean f19286o;

    /* renamed from: p */
    private Long f19287p;

    /* renamed from: q */
    private boolean f19288q;

    /* renamed from: s */
    private int f19290s;

    /* renamed from: b */
    private long f19273b = -1;

    /* renamed from: c */
    private long f19274c = -1;

    /* renamed from: d */
    private long f19275d = -1;

    /* renamed from: e */
    private long f19276e = -1;

    /* renamed from: f */
    private long f19277f = -1;

    /* renamed from: g */
    private long f19278g = -1;

    /* renamed from: i */
    private boolean f19280i = true;

    /* renamed from: m */
    private SparseArray<C4599a> f19284m = new SparseArray<>();

    /* renamed from: n */
    private int f19285n = 0;

    /* renamed from: r */
    private IPushClientFactory f19289r = new PushClientFactory();

    private PushClientManager() {
    }

    /* renamed from: a */
    public static synchronized PushClientManager m5098a() {
        PushClientManager hVar;
        synchronized (PushClientManager.class) {
            if (f19272a == null) {
                f19272a = new PushClientManager();
            }
            hVar = f19272a;
        }
        return hVar;
    }

    /* renamed from: a */
    public final synchronized void m5097a(Context context) {
        if (this.f19279h == null) {
            this.f19279h = ContextDelegate.m5205a(context);
            this.f19288q = PushPackageUtils.m5111b(context, context.getPackageName());
            SharePreferenceManager.m5224b().m5225a(this.f19279h);
            m5095a(new InitCommand());
            this.f19281j = new BaseSharePreference();
            this.f19281j.m5183a(this.f19279h, "com.vivo.push_preferences.appconfig_v1");
            this.f19282k = m5084d();
            this.f19283l = this.f19281j.m5173b("APP_ALIAS", (String) null);
        }
    }

    /* renamed from: a */
    public final void m5091a(List<String> list) {
        JSONObject jSONObject;
        try {
            if (list.size() > 0) {
                String b = this.f19281j.m5173b("APP_TAGS", (String) null);
                if (TextUtils.isEmpty(b)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(b);
                }
                for (String str : list) {
                    jSONObject.put(str, System.currentTimeMillis());
                }
                String jSONObject2 = jSONObject.toString();
                if (TextUtils.isEmpty(jSONObject2)) {
                    this.f19281j.m5175b("APP_TAGS");
                } else {
                    this.f19281j.m5178a("APP_TAGS", jSONObject2);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
            this.f19281j.m5175b("APP_TAGS");
        }
    }

    /* renamed from: b */
    public final void m5088b(List<String> list) {
        JSONObject jSONObject;
        try {
            if (list.size() > 0) {
                String b = this.f19281j.m5173b("APP_TAGS", (String) null);
                if (TextUtils.isEmpty(b)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(b);
                }
                for (String str : list) {
                    jSONObject.remove(str);
                }
                String jSONObject2 = jSONObject.toString();
                if (TextUtils.isEmpty(jSONObject2)) {
                    this.f19281j.m5175b("APP_TAGS");
                } else {
                    this.f19281j.m5178a("APP_TAGS", jSONObject2);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
            this.f19281j.m5175b("APP_TAGS");
        }
    }

    /* renamed from: b */
    public final boolean m5090b() {
        if (this.f19279h == null) {
            C4598s.m5122d("PushClientManager", "support:context is null");
            return false;
        }
        this.f19286o = Boolean.valueOf(m5076k());
        return this.f19286o.booleanValue();
    }

    /* renamed from: c */
    public final void m5085c(List<String> list) {
        if (list.contains(this.f19283l)) {
            m5077j();
        }
    }

    /* renamed from: j */
    private void m5077j() {
        this.f19283l = null;
        this.f19281j.m5175b("APP_ALIAS");
    }

    /* renamed from: c */
    public final boolean m5087c() {
        return this.f19288q;
    }

    /* renamed from: d */
    public final String m5084d() {
        if (!TextUtils.isEmpty(this.f19282k)) {
            return this.f19282k;
        }
        String str = "";
        BaseSharePreference gVar = this.f19281j;
        if (gVar != null) {
            str = gVar.m5173b("APP_TOKEN", (String) null);
        }
        m5086c(str);
        return str;
    }

    /* renamed from: c */
    private void m5086c(String str) {
        PushClientThread.m5070b(new RunnableC4600i(this, str));
    }

    /* renamed from: a */
    public final void m5094a(String str) {
        this.f19282k = str;
        this.f19281j.m5178a("APP_TOKEN", this.f19282k);
    }

    /* renamed from: e */
    public final boolean m5082e() {
        return this.f19280i;
    }

    /* renamed from: f */
    public final Context m5081f() {
        return this.f19279h;
    }

    /* renamed from: a */
    public final void m5092a(String str, int i, Object... objArr) {
        C4599a d = m5083d(str);
        if (d != null) {
            d.m5075a(i, objArr);
        } else {
            C4598s.m5122d("PushClientManager", "notifyApp token is null");
        }
    }

    /* renamed from: g */
    public final void m5080g() {
        this.f19281j.m5184a();
    }

    /* renamed from: b */
    public final void m5089b(String str) {
        this.f19283l = str;
        this.f19281j.m5178a("APP_ALIAS", str);
    }

    /* renamed from: a */
    public final void m5093a(String str, int i) {
        C4599a d = m5083d(str);
        if (d != null) {
            d.m5075a(i, new Object[0]);
        } else {
            C4598s.m5122d("PushClientManager", "notifyStatusChanged token is null");
        }
    }

    /* renamed from: d */
    private synchronized C4599a m5083d(String str) {
        if (str != null) {
            try {
                int parseInt = Integer.parseInt(str);
                C4599a aVar = this.f19284m.get(parseInt);
                this.f19284m.delete(parseInt);
                return aVar;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m5095a(PushCommand mVar) {
        Context context = m5098a().f19279h;
        if (mVar == null) {
            C4598s.m5133a("PushClientManager", "sendCommand, null command!");
            if (context != null) {
                C4598s.m5124c(context, "[执行指令失败]指令空！");
                return;
            }
            return;
        }
        PushClientTask a = this.f19289r.mo5226a(mVar);
        if (a == null) {
            C4598s.m5133a("PushClientManager", "sendCommand, null command task! pushCommand = ".concat(String.valueOf(mVar)));
            if (context != null) {
                C4598s.m5124c(context, "[执行指令失败]指令" + mVar + "任务空！");
                return;
            }
            return;
        }
        C4598s.m5122d("PushClientManager", "client--sendCommand, command = ".concat(String.valueOf(mVar)));
        PushClientThread.m5072a(a);
    }

    /* renamed from: h */
    public final int m5079h() {
        return this.f19290s;
    }

    /* renamed from: i */
    public final long m5078i() {
        Context context = this.f19279h;
        if (context == null) {
            return -1L;
        }
        if (this.f19287p == null) {
            this.f19287p = Long.valueOf(C4596ad.m5212b(context));
        }
        return this.f19287p.longValue();
    }

    /* renamed from: k */
    private boolean m5076k() {
        if (this.f19286o == null) {
            this.f19286o = Boolean.valueOf(m5078i() >= 1230 && C4596ad.m5207d(this.f19279h));
        }
        return this.f19286o.booleanValue();
    }

    /* compiled from: PushClientManager.java */
    /* renamed from: com.vivo.push.h$a */
    /* loaded from: classes2.dex */
    public static class C4599a {

        /* renamed from: a */
        private IPushActionListener f19291a;

        /* renamed from: b */
        private IPushActionListener f19292b;

        /* renamed from: c */
        private Object[] f19293c;

        /* renamed from: a */
        public final void m5075a(int i, Object... objArr) {
            this.f19293c = objArr;
            IPushActionListener aVar = this.f19292b;
            if (aVar != null) {
                aVar.m5400a(i);
            }
            IPushActionListener aVar2 = this.f19291a;
            if (aVar2 != null) {
                aVar2.m5400a(i);
            }
        }
    }
}
