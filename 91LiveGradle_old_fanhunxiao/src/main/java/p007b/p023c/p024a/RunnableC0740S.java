package p007b.p023c.p024a;

import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import java.util.concurrent.TimeUnit;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.S */
public class RunnableC0740S implements Runnable {

    /* renamed from: a */
    public P2PUdpUtil f428a = this.f429b;

    /* renamed from: b */
    public final /* synthetic */ P2PUdpUtil f429b;

    public RunnableC0740S(P2PUdpUtil p2PUdpUtil) {
        this.f429b = p2PUdpUtil;
    }

    public void run() {
        AbstractC0805t a;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "P2PUdp DataThread Running!!!!!");
        while (this.f428a.f2980s.get()) {
            try {
                synchronized (this.f428a.f2977p) {
                    for (Long l : this.f428a.f2976o) {
                        long longValue = l.longValue();
                        this.f428a.f2972k.remove(Long.valueOf(longValue));
                        int unused = this.f428a.nativeCloseTaskSync(longValue);
                    }
                    this.f428a.f2976o.clear();
                }
                C0739Q q = (C0739Q) this.f428a.f2975n.poll(300, TimeUnit.MILLISECONDS);
                if (q != null) {
                    long j = q.f425a;
                    C0738P p = (C0738P) this.f428a.f2972k.get(Long.valueOf(j));
                    if (!(p == null || (a = p.mo11526a()) == null)) {
                        a.mo11511a(j, q.f426b, q.f427c);
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
