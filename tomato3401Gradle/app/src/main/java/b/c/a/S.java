package b.c.a;

import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class S implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public P2PUdpUtil f163a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ P2PUdpUtil f164b;

    public S(P2PUdpUtil p2PUdpUtil) {
        this.f164b = p2PUdpUtil;
        this.f163a = this.f164b;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0013 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        AtomicBoolean atomicBoolean;
        Object obj;
        Set<Long> set;
        Set set2;
        BlockingQueue blockingQueue;
        ConcurrentHashMap concurrentHashMap;
        AbstractC0147t a2;
        ConcurrentHashMap concurrentHashMap2;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "P2PUdp DataThread Running!!!!!");
        while (atomicBoolean.get()) {
            try {
                obj = this.f163a.p;
                synchronized (obj) {
                    set = this.f163a.o;
                    for (Long l : set) {
                        long longValue = l.longValue();
                        concurrentHashMap2 = this.f163a.k;
                        concurrentHashMap2.remove(Long.valueOf(longValue));
                        this.f163a.nativeCloseTaskSync(longValue);
                    }
                    set2 = this.f163a.o;
                    set2.clear();
                }
                blockingQueue = this.f163a.n;
                Q q = (Q) blockingQueue.poll(300L, TimeUnit.MILLISECONDS);
                if (q != null) {
                    long j = q.f161a;
                    concurrentHashMap = this.f163a.k;
                    P p = (P) concurrentHashMap.get(Long.valueOf(j));
                    if (!(p == null || (a2 = p.a()) == null)) {
                        a2.a(j, q.f162b, q.c);
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
