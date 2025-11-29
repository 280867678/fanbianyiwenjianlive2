package p007b.p023c.p024a;

import android.content.Context;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import p007b.p023c.p024a.p026b.C0752a;
import p007b.p023c.p024a.p027c.C0756b;
import p007b.p023c.p024a.p028d.RunnableC0771l;
import p007b.p023c.p024a.p030e.p032b.C0777b;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.G */
public class RunnableC0729G implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f363a;

    /* renamed from: b */
    public final /* synthetic */ C0730H f364b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public RunnableC0729G(C0730H h, Context context) {
        this.f364b = h;
        this.f363a = context;
    }

    public void run() {
        C0730H h = this.f364b;
        LogUtil.m3269i("IpfsSDKOld", "IpfsSDKOld init!");
        if (h.f372h.compareAndSet(false, true)) {
            RunnableC0771l.m670a().mo11708a(this.f363a);
            C0777b.m697a().mo11722a(this.f363a, this.f364b.f376l);
            C0756b.m551b().mo11586a();
            C0757ca.m553d().mo11588a(C0752a.f494a);
            P2PUdpUtil.m3273a().mo53751a(String.valueOf(C0783fa.m706a(0, 2147483646)), "wlan0", 10015);
        }
    }
}
