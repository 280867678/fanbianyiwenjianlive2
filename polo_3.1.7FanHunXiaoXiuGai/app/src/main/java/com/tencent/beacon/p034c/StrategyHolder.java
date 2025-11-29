package com.tencent.beacon.p034c;

import android.content.Context;
import android.util.Base64;
import com.tencent.beacon.base.net.p033c.EncryUtil;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p027d.BeaconProperties;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.util.Date;

/* renamed from: com.tencent.beacon.c.g */
/* loaded from: classes2.dex */
public class StrategyHolder {

    /* renamed from: a */
    public static volatile StrategyHolder f10032a;

    /* renamed from: b */
    public INetStrategyProvider f10033b;

    /* renamed from: c */
    public final String f10034c = "sid";

    /* renamed from: d */
    public String f10035d = "";

    /* renamed from: e */
    public boolean f10036e = true;

    /* renamed from: f */
    public int f10037f = 8081;

    /* renamed from: h */
    public String f10039h = "";

    /* renamed from: i */
    public String f10040i = "";

    /* renamed from: g */
    public final Context f10038g = BeaconInfo.m13006d().m13008c();

    /* compiled from: StrategyHolder.java */
    /* renamed from: com.tencent.beacon.c.g$a */
    /* loaded from: classes2.dex */
    public class RunnableC3294a implements Runnable {
        public RunnableC3294a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StrategyHolder.this.f10038g != null) {
                StrategyHolder gVar = StrategyHolder.this;
                gVar.m12721a(gVar.f10038g);
            }
        }
    }

    /* compiled from: StrategyHolder.java */
    /* renamed from: com.tencent.beacon.c.g$b */
    /* loaded from: classes2.dex */
    public class RunnableC3295b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f10042b;

        /* renamed from: c */
        public final /* synthetic */ String f10043c;

        public RunnableC3295b(StrategyHolder gVar, String str, String str2) {
            this.f10042b = str;
            this.f10043c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Date d = CoreUtils.m12914d(this.f10042b);
            long time = d != null ? d.getTime() / 1000 : 0L;
            if (time == 0) {
                time = (new Date().getTime() / 1000) + TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
            }
            BeaconProperties.m12967a().edit().putString("sid_value", this.f10043c).putLong("sid_mt", time);
        }
    }

    public StrategyHolder() {
        AbsAsyncTask.m13063a().mo13048a(new RunnableC3294a());
    }

    /* renamed from: b */
    public static StrategyHolder m12715b() {
        if (f10032a == null) {
            synchronized (StrategyHolder.class) {
                if (f10032a == null) {
                    f10032a = new StrategyHolder();
                }
            }
        }
        return f10032a;
    }

    /* renamed from: c */
    public synchronized String m12713c() {
        return this.f10035d;
    }

    /* renamed from: d */
    public synchronized String m12712d() {
        return this.f10039h;
    }

    /* renamed from: a */
    public synchronized void m12716a(String str, String str2) {
        ELog.m12909a("[net] -> update local sid|time[%s|%s].", str, str2);
        this.f10035d = str;
        AbsAsyncTask.m13063a().mo13048a(new RunnableC3295b(this, str2, str));
    }

    /* renamed from: a */
    public void m12719a(INetStrategyProvider cVar) {
        this.f10033b = cVar;
    }

    /* renamed from: a */
    public synchronized void m12721a(Context context) {
        BeaconProperties a = BeaconProperties.m12967a();
        String string = a.getString("sid_value", "");
        if (a.getLong("sid_mt", 0L) > new Date().getTime() / 1000) {
            m12714b(string);
        }
        m12720a(context, CoreUtils.m12935a());
    }

    /* renamed from: b */
    public synchronized void m12714b(String str) {
        this.f10035d = str;
    }

    /* renamed from: a */
    public synchronized void m12720a(Context context, String str) {
        this.f10040i = str;
        byte[] a = EncryUtil.m12787a(context, str);
        if (a != null) {
            this.f10039h = Base64.encodeToString(a, 2);
        }
    }

    /* renamed from: a */
    public synchronized String m12722a() {
        return this.f10040i;
    }

    /* renamed from: a */
    public String m12717a(String str) {
        INetStrategyProvider cVar = this.f10033b;
        if (cVar != null) {
            return cVar.mo12729a(str);
        }
        return null;
    }
}
