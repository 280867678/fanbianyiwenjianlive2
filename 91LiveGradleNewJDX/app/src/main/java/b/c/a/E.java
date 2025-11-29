package b.c.a;

import b.c.a.d.l;
import b.c.a.e.b.a;
import com.zzz.ipfssdk.P2PUdpUtil;
import com.zzz.ipfssdk.util.net.NetworkType;

/* loaded from: classes2.dex */
public class E implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ F f130a;

    public E(F f) {
        this.f130a = f;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        l lVar;
        P2PUdpUtil.a().d();
        ca.d().e();
        if (NetworkType.NETWORK_WIFI == a.a(this.f130a.f131a.d())) {
            lVar = l.a();
            i = 0;
        } else {
            lVar = l.a();
            i = 1;
        }
        lVar.b(i);
    }
}
