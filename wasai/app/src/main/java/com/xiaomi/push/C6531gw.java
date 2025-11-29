package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.imsdk.BaseConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.gw */
/* loaded from: classes2.dex */
public class C6531gw implements AbstractC6489fo {

    /* renamed from: a */
    private int f24809a;

    /* renamed from: a */
    AbstractC6485fl f24811a;

    /* renamed from: a */
    XMPushService f24812a;

    /* renamed from: a */
    private Exception f24813a;

    /* renamed from: e */
    private long f24818e;

    /* renamed from: f */
    private long f24819f;

    /* renamed from: a */
    private long f24810a = 0;

    /* renamed from: b */
    private long f24815b = 0;

    /* renamed from: c */
    private long f24816c = 0;

    /* renamed from: d */
    private long f24817d = 0;

    /* renamed from: a */
    private String f24814a = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6531gw(XMPushService xMPushService) {
        this.f24818e = 0L;
        this.f24819f = 0L;
        this.f24812a = xMPushService;
        m1693b();
        int myUid = Process.myUid();
        try {
            this.f24819f = TrafficStats.getUidRxBytes(myUid);
            this.f24818e = TrafficStats.getUidTxBytes(myUid);
        } catch (Exception e) {
            AbstractC6188c.m3173a("Failed to obtain traffic data during initialization: " + e);
            this.f24819f = -1L;
            this.f24818e = -1L;
        }
    }

    /* renamed from: b */
    private void m1693b() {
        this.f24815b = 0L;
        this.f24817d = 0L;
        this.f24810a = 0L;
        this.f24816c = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (C6337bg.m2563b(this.f24812a)) {
            this.f24810a = elapsedRealtime;
        }
        if (this.f24812a.m846c()) {
            this.f24816c = elapsedRealtime;
        }
    }

    /* renamed from: c */
    private synchronized void m1692c() {
        AbstractC6188c.m3165c("stat connpt = " + this.f24814a + " netDuration = " + this.f24815b + " ChannelDuration = " + this.f24817d + " channelConnectedTime = " + this.f24816c);
        C6465ex exVar = new C6465ex();
        exVar.f24549a = (byte) 0;
        exVar.m1976a(EnumC6464ew.CHANNEL_ONLINE_RATE.m1981a());
        exVar.m1973a(this.f24814a);
        exVar.m1962d((int) (System.currentTimeMillis() / 1000));
        exVar.m1970b((int) (this.f24815b / 1000));
        exVar.m1966c((int) (this.f24817d / 1000));
        C6532gx.m1688a().m1682a(exVar);
        m1693b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Exception m1695a() {
        return this.f24813a;
    }

    /* renamed from: a */
    public synchronized void m1694a() {
        if (this.f24812a != null) {
            String a = C6337bg.m2576a((Context) this.f24812a);
            boolean b = C6337bg.m2563b(this.f24812a);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f24810a > 0) {
                this.f24815b += elapsedRealtime - this.f24810a;
                this.f24810a = 0L;
            }
            if (this.f24816c != 0) {
                this.f24817d += elapsedRealtime - this.f24816c;
                this.f24816c = 0L;
            }
            if (b) {
                if ((!TextUtils.equals(this.f24814a, a) && this.f24815b > BaseConstants.DEFAULT_MSG_TIMEOUT) || this.f24815b > 5400000) {
                    m1692c();
                }
                this.f24814a = a;
                if (this.f24810a == 0) {
                    this.f24810a = elapsedRealtime;
                }
                if (this.f24812a.m846c()) {
                    this.f24816c = elapsedRealtime;
                }
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo882a(AbstractC6485fl flVar) {
        this.f24809a = 0;
        this.f24813a = null;
        this.f24811a = flVar;
        this.f24814a = C6337bg.m2576a((Context) this.f24812a);
        C6535gz.m1676a(0, EnumC6464ew.CONN_SUCCESS.m1981a());
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo881a(AbstractC6485fl flVar, int i, Exception exc) {
        long j;
        if (this.f24809a == 0 && this.f24813a == null) {
            this.f24809a = i;
            this.f24813a = exc;
            C6535gz.m1669b(flVar.m1880a(), exc);
        }
        if (i == 22 && this.f24816c != 0) {
            long a = flVar.m1882a() - this.f24816c;
            if (a < 0) {
                a = 0;
            }
            this.f24817d += a + (C6492fr.m1841b() / 2);
            this.f24816c = 0L;
        }
        m1694a();
        int myUid = Process.myUid();
        long j2 = -1;
        try {
            j2 = TrafficStats.getUidRxBytes(myUid);
            j = TrafficStats.getUidTxBytes(myUid);
        } catch (Exception e) {
            AbstractC6188c.m3173a("Failed to obtain traffic data: " + e);
            j = -1L;
        }
        AbstractC6188c.m3165c("Stats rx=" + (j2 - this.f24819f) + ", tx=" + (j - this.f24818e));
        this.f24819f = j2;
        this.f24818e = j;
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: a */
    public void mo880a(AbstractC6485fl flVar, Exception exc) {
        C6535gz.m1675a(0, EnumC6464ew.CHANNEL_CON_FAIL.m1981a(), 1, flVar.m1880a(), C6337bg.m2562c(this.f24812a) ? 1 : 0);
        m1694a();
    }

    @Override // com.xiaomi.push.AbstractC6489fo
    /* renamed from: b */
    public void mo852b(AbstractC6485fl flVar) {
        m1694a();
        this.f24816c = SystemClock.elapsedRealtime();
        C6535gz.m1674a(0, EnumC6464ew.CONN_SUCCESS.m1981a(), flVar.m1880a(), flVar.mo26338a());
    }
}
