package b.c.a;

import b.c.a.e.b.b;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.util.net.NetworkType;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class F implements b.AbstractC0005b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ H f131a;

    public F(H h) {
        this.f131a = h;
    }

    @Override // b.c.a.e.b.b.AbstractC0005b
    public void a(boolean z, NetworkType networkType) {
        ExecutorService executorService;
        if (z) {
            LogUtil.d("IpfsSDKOld", "onNetWorkChange: isNetConnected " + z + ",networkType " + networkType);
            executorService = this.f131a.k;
            executorService.execute(new E(this));
        }
    }
}
