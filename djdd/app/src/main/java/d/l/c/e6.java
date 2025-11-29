package d.l.c;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import d.l.a.a.a.c;

/* loaded from: classes.dex */
public class e6 implements v4 {

    /* renamed from: a  reason: collision with root package name */
    XMPushService f10171a;

    /* renamed from: b  reason: collision with root package name */
    s4 f10172b;

    /* renamed from: c  reason: collision with root package name */
    private int f10173c;

    /* renamed from: d  reason: collision with root package name */
    private Exception f10174d;

    /* renamed from: j  reason: collision with root package name */
    private long f10180j;

    /* renamed from: k  reason: collision with root package name */
    private long f10181k;

    /* renamed from: f  reason: collision with root package name */
    private long f10176f = 0;

    /* renamed from: g  reason: collision with root package name */
    private long f10177g = 0;

    /* renamed from: h  reason: collision with root package name */
    private long f10178h = 0;

    /* renamed from: i  reason: collision with root package name */
    private long f10179i = 0;

    /* renamed from: e  reason: collision with root package name */
    private String f10175e = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    public e6(XMPushService xMPushService) {
        this.f10180j = 0L;
        this.f10181k = 0L;
        this.f10171a = xMPushService;
        b();
        int myUid = Process.myUid();
        this.f10181k = TrafficStats.getUidRxBytes(myUid);
        this.f10180j = TrafficStats.getUidTxBytes(myUid);
    }

    private void b() {
        this.f10177g = 0L;
        this.f10179i = 0L;
        this.f10176f = 0L;
        this.f10178h = 0L;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (t.b(this.f10171a)) {
            this.f10176f = elapsedRealtime;
        }
        if (this.f10171a.c()) {
            this.f10178h = elapsedRealtime;
        }
    }

    private synchronized void c() {
        c.c("stat connpt = " + this.f10175e + " netDuration = " + this.f10177g + " ChannelDuration = " + this.f10179i + " channelConnectedTime = " + this.f10178h);
        i4 i4Var = new i4();
        i4Var.f10343a = (byte) 0;
        i4Var.a(h4.CHANNEL_ONLINE_RATE.a());
        i4Var.a(this.f10175e);
        i4Var.d((int) (System.currentTimeMillis() / 1000));
        i4Var.b((int) (this.f10177g / 1000));
        i4Var.c((int) (this.f10179i / 1000));
        f6.m5691a().a(i4Var);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Exception a() {
        return this.f10174d;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m5687a() {
        if (this.f10171a != null) {
            String a2 = t.m5930a((Context) this.f10171a);
            boolean b2 = t.b(this.f10171a);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f10176f > 0) {
                this.f10177g += elapsedRealtime - this.f10176f;
                this.f10176f = 0L;
            }
            if (this.f10178h != 0) {
                this.f10179i += elapsedRealtime - this.f10178h;
                this.f10178h = 0L;
            }
            if (b2) {
                if ((!TextUtils.equals(this.f10175e, a2) && this.f10177g > 30000) || this.f10177g > 5400000) {
                    c();
                }
                this.f10175e = a2;
                if (this.f10176f == 0) {
                    this.f10176f = elapsedRealtime;
                }
                if (this.f10171a.c()) {
                    this.f10178h = elapsedRealtime;
                }
            }
        }
    }

    @Override // d.l.c.v4
    public void a(s4 s4Var) {
        m5687a();
        this.f10178h = SystemClock.elapsedRealtime();
        i6.a(0, h4.CONN_SUCCESS.a(), s4Var.m5898a(), s4Var.mo6007a());
    }

    @Override // d.l.c.v4
    public void a(s4 s4Var, int i2, Exception exc) {
        if (this.f10173c == 0 && this.f10174d == null) {
            this.f10173c = i2;
            this.f10174d = exc;
            i6.b(s4Var.m5898a(), exc);
        }
        if (i2 == 22 && this.f10178h != 0) {
            long a2 = s4Var.a() - this.f10178h;
            if (a2 < 0) {
                a2 = 0;
            }
            this.f10179i += a2 + (y4.b() / 2);
            this.f10178h = 0L;
        }
        m5687a();
        int myUid = Process.myUid();
        long uidRxBytes = TrafficStats.getUidRxBytes(myUid);
        long uidTxBytes = TrafficStats.getUidTxBytes(myUid);
        c.c("Stats rx=" + (uidRxBytes - this.f10181k) + ", tx=" + (uidTxBytes - this.f10180j));
        this.f10181k = uidRxBytes;
        this.f10180j = uidTxBytes;
    }

    @Override // d.l.c.v4
    public void a(s4 s4Var, Exception exc) {
        i6.a(0, h4.CHANNEL_CON_FAIL.a(), 1, s4Var.m5898a(), t.b(this.f10171a) ? 1 : 0);
        m5687a();
    }

    @Override // d.l.c.v4
    public void b(s4 s4Var) {
        this.f10173c = 0;
        this.f10174d = null;
        this.f10172b = s4Var;
        this.f10175e = t.m5930a((Context) this.f10171a);
        i6.a(0, h4.CONN_SUCCESS.a());
    }
}
