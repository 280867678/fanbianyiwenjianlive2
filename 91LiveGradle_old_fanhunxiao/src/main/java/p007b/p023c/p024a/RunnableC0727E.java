package p007b.p023c.p024a;

import com.zzz.ipfssdk.P2PUdpUtil;
import com.zzz.ipfssdk.util.net.NetworkType;
import p007b.p023c.p024a.p028d.RunnableC0771l;
import p007b.p023c.p024a.p030e.p032b.C0776a;

/* renamed from: b.c.a.E */
class RunnableC0727E implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C0728F f361a;

    public RunnableC0727E(C0728F f) {
        this.f361a = f;
    }

    public void run() {
        int i;
        RunnableC0771l lVar;
        P2PUdpUtil.m3273a().mo53757d();
        C0757ca.m553d().mo11596e();
        if (NetworkType.NETWORK_WIFI == C0776a.m694a(this.f361a.f362a.mo11496d())) {
            lVar = RunnableC0771l.m670a();
            i = 0;
        } else {
            lVar = RunnableC0771l.m670a();
            i = 1;
        }
        lVar.mo11717b(i);
    }
}
