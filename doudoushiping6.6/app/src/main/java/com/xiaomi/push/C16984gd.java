package com.xiaomi.push;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.gd */
/* loaded from: classes5.dex */
public class C16984gd implements AbstractC16940es {

    /* renamed from: a */
    XMPushService f53460a;

    /* renamed from: b */
    AbstractC16936ep f53461b;

    /* renamed from: c */
    private int f53462c;

    /* renamed from: d */
    private Exception f53463d;

    /* renamed from: j */
    private long f53469j;

    /* renamed from: k */
    private long f53470k;

    /* renamed from: f */
    private long f53465f = 0;

    /* renamed from: g */
    private long f53466g = 0;

    /* renamed from: h */
    private long f53467h = 0;

    /* renamed from: i */
    private long f53468i = 0;

    /* renamed from: e */
    private String f53464e = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16984gd(XMPushService xMPushService) {
        this.f53469j = 0L;
        this.f53470k = 0L;
        this.f53460a = xMPushService;
        m20436c();
        int myUid = Process.myUid();
        try {
            this.f53470k = TrafficStats.getUidRxBytes(myUid);
            this.f53469j = TrafficStats.getUidTxBytes(myUid);
        } catch (Exception e) {
            AbstractC16662c.m22023a("Failed to obtain traffic data during initialization: " + e);
            this.f53470k = -1L;
            this.f53469j = -1L;
        }
    }

    /* renamed from: c */
    private void m20436c() {
        this.f53466g = 0L;
        this.f53468i = 0L;
        this.f53465f = 0L;
        this.f53467h = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (C16790am.m21398c(this.f53460a)) {
            this.f53465f = elapsedRealtime;
        }
        if (this.f53460a.m19540f()) {
            this.f53467h = elapsedRealtime;
        }
    }

    /* renamed from: d */
    private synchronized void m20435d() {
        AbstractC16662c.m22015c("stat connpt = " + this.f53464e + " netDuration = " + this.f53466g + " ChannelDuration = " + this.f53468i + " channelConnectedTime = " + this.f53467h);
        C16945ex exVar = new C16945ex();
        exVar.f53303a = (byte) 0;
        exVar.m20625a(EnumC16944ew.CHANNEL_ONLINE_RATE.m20630a());
        exVar.m20622a(this.f53464e);
        exVar.m20611d((int) (System.currentTimeMillis() / 1000));
        exVar.m20619b((int) (this.f53466g / 1000));
        exVar.m20615c((int) (this.f53468i / 1000));
        C16988gf.m20428a().m20425a(exVar);
        m20436c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Exception m20438a() {
        return this.f53463d;
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19577a(AbstractC16936ep epVar) {
        m20437b();
        this.f53467h = SystemClock.elapsedRealtime();
        C16991gh.m20412a(0, EnumC16944ew.CONN_SUCCESS.m20630a(), epVar.mo20573e(), epVar.m20648l());
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19576a(AbstractC16936ep epVar, int i, Exception exc) {
        long j;
        if (this.f53462c == 0 && this.f53463d == null) {
            this.f53462c = i;
            this.f53463d = exc;
            C16991gh.m20407b(epVar.mo20573e(), exc);
        }
        if (i == 22 && this.f53467h != 0) {
            long g = epVar.m20653g() - this.f53467h;
            if (g < 0) {
                g = 0;
            }
            this.f53468i += g + (C16947ez.m20589c() / 2);
            this.f53467h = 0L;
        }
        m20437b();
        int myUid = Process.myUid();
        long j2 = -1;
        try {
            j2 = TrafficStats.getUidRxBytes(myUid);
            j = TrafficStats.getUidTxBytes(myUid);
        } catch (Exception e) {
            AbstractC16662c.m22023a("Failed to obtain traffic data: " + e);
            j = -1L;
        }
        AbstractC16662c.m22015c("Stats rx=" + (j2 - this.f53470k) + ", tx=" + (j - this.f53469j));
        this.f53470k = j2;
        this.f53469j = j;
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: a */
    public void mo19575a(AbstractC16936ep epVar, Exception exc) {
        C16991gh.m20413a(0, EnumC16944ew.CHANNEL_CON_FAIL.m20630a(), 1, epVar.mo20573e(), C16790am.m21397d(this.f53460a) ? 1 : 0);
        m20437b();
    }

    /* renamed from: b */
    public synchronized void m20437b() {
        if (this.f53460a != null) {
            String l = C16790am.m21389l(this.f53460a);
            boolean c = C16790am.m21398c(this.f53460a);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f53465f > 0) {
                this.f53466g += elapsedRealtime - this.f53465f;
                this.f53465f = 0L;
            }
            if (this.f53467h != 0) {
                this.f53468i += elapsedRealtime - this.f53467h;
                this.f53467h = 0L;
            }
            if (c) {
                if ((!TextUtils.equals(this.f53464e, l) && this.f53466g > 30000) || this.f53466g > 5400000) {
                    m20435d();
                }
                this.f53464e = l;
                if (this.f53465f == 0) {
                    this.f53465f = elapsedRealtime;
                }
                if (this.f53460a.m19540f()) {
                    this.f53467h = elapsedRealtime;
                }
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC16940es
    /* renamed from: b */
    public void mo19555b(AbstractC16936ep epVar) {
        this.f53462c = 0;
        this.f53463d = null;
        this.f53461b = epVar;
        this.f53464e = C16790am.m21389l(this.f53460a);
        C16991gh.m20414a(0, EnumC16944ew.CONN_SUCCESS.m20630a());
    }
}
