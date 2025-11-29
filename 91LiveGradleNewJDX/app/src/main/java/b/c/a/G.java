package b.c.a;

import android.content.Context;
import b.c.a.b.a;
import b.c.a.d.l;
import b.c.a.e.b.b;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class G implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f132a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ H f133b;

    public G(H h, Context context) {
        this.f133b = h;
        this.f132a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        AtomicBoolean atomicBoolean;
        b.AbstractC0005b bVar;
        H h = this.f133b;
        LogUtil.i("IpfsSDKOld", "IpfsSDKOld init!");
        atomicBoolean = h.h;
        if (atomicBoolean.compareAndSet(false, true)) {
            l.a().a(this.f132a);
            b a2 = b.a();
            Context context = this.f132a;
            bVar = this.f133b.l;
            a2.a(context, bVar);
            b.c.a.c.b.b().a();
            ca.d().a(a.f168a);
            P2PUdpUtil.a().a(String.valueOf(fa.a(0L, 2147483646L)), "wlan0", 10015);
        }
    }
}
