package com.tencent.wxop.stat.event;

import android.content.Context;
import com.alipay.sdk.p086g.C2773a;
import com.tencent.p352a.p353a.p354a.p355a.C12166h;
import com.tencent.wxop.stat.C13381au;
import com.tencent.wxop.stat.StatConfig;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.tencent.wxop.stat.common.C13393a;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13410r;
import com.umeng.commonsdk.proguard.C16041ao;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.event.e */
/* loaded from: classes5.dex */
public abstract class AbstractC13417e {

    /* renamed from: j */
    protected static String f46945j;

    /* renamed from: a */
    private StatSpecifyReportedInfo f46946a;

    /* renamed from: b */
    protected String f46947b;

    /* renamed from: c */
    protected long f46948c = System.currentTimeMillis() / 1000;

    /* renamed from: d */
    protected int f46949d;

    /* renamed from: e */
    protected C13393a f46950e;

    /* renamed from: f */
    protected int f46951f;

    /* renamed from: g */
    protected String f46952g;

    /* renamed from: h */
    protected String f46953h;

    /* renamed from: i */
    protected String f46954i;

    /* renamed from: k */
    protected boolean f46955k;

    /* renamed from: l */
    protected Context f46956l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC13417e(Context context, int i, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46947b = null;
        this.f46950e = null;
        this.f46952g = null;
        this.f46953h = null;
        this.f46954i = null;
        this.f46955k = false;
        this.f46946a = null;
        this.f46956l = context;
        this.f46949d = i;
        this.f46953h = StatConfig.getInstallChannel(context);
        this.f46954i = C13404l.m26230h(context);
        this.f46947b = StatConfig.getAppKey(context);
        if (statSpecifyReportedInfo != null) {
            this.f46946a = statSpecifyReportedInfo;
            if (C13404l.m26240c(statSpecifyReportedInfo.getAppKey())) {
                this.f46947b = statSpecifyReportedInfo.getAppKey();
            }
            if (C13404l.m26240c(statSpecifyReportedInfo.getInstallChannel())) {
                this.f46953h = statSpecifyReportedInfo.getInstallChannel();
            }
            if (C13404l.m26240c(statSpecifyReportedInfo.getVersion())) {
                this.f46954i = statSpecifyReportedInfo.getVersion();
            }
            this.f46955k = statSpecifyReportedInfo.isImportant();
        }
        this.f46952g = StatConfig.getCustomUserId(context);
        this.f46950e = C13381au.m26324a(context).m26306b(context);
        this.f46951f = mo26172a() != EventType.NETWORK_DETECTOR ? C13404l.m26221q(context).intValue() : -EventType.NETWORK_DETECTOR.m26184a();
        if (!C12166h.m31133c(f46945j)) {
            String localMidOnly = StatConfig.getLocalMidOnly(context);
            f46945j = localMidOnly;
            if (!C13404l.m26240c(localMidOnly)) {
                f46945j = "0";
            }
        }
    }

    /* renamed from: a */
    public abstract EventType mo26172a();

    /* renamed from: a */
    public abstract boolean mo26171a(JSONObject jSONObject);

    /* renamed from: b */
    public boolean m26179b(JSONObject jSONObject) {
        try {
            C13410r.m26195a(jSONObject, "ky", this.f46947b);
            jSONObject.put("et", mo26172a().m26184a());
            if (this.f46950e != null) {
                jSONObject.put("ui", this.f46950e.m26280b());
                C13410r.m26195a(jSONObject, C16041ao.f49898z, this.f46950e.m26279c());
                int d = this.f46950e.m26278d();
                jSONObject.put("ut", d);
                if (d == 0 && C13404l.m26217u(this.f46956l) == 1) {
                    jSONObject.put("ia", 1);
                }
            }
            C13410r.m26195a(jSONObject, "cui", this.f46952g);
            if (mo26172a() != EventType.SESSION_ENV) {
                C13410r.m26195a(jSONObject, C2773a.f5673k, this.f46954i);
                C13410r.m26195a(jSONObject, "ch", this.f46953h);
            }
            if (this.f46955k) {
                jSONObject.put("impt", 1);
            }
            C13410r.m26195a(jSONObject, "mid", f46945j);
            jSONObject.put("cch", "wxop");
            jSONObject.put("idx", this.f46951f);
            jSONObject.put("si", this.f46949d);
            jSONObject.put("ts", this.f46948c);
            jSONObject.put("dts", C13404l.m26250a(this.f46956l, false));
            return mo26171a(jSONObject);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: c */
    public long m26178c() {
        return this.f46948c;
    }

    /* renamed from: d */
    public StatSpecifyReportedInfo m26177d() {
        return this.f46946a;
    }

    /* renamed from: e */
    public Context m26176e() {
        return this.f46956l;
    }

    /* renamed from: f */
    public boolean m26175f() {
        return this.f46955k;
    }

    /* renamed from: g */
    public String m26174g() {
        try {
            JSONObject jSONObject = new JSONObject();
            m26179b(jSONObject);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
