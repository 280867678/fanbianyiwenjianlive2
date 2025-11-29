package p007b.p023c.p024a;

import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.util.net.NetworkType;
import p007b.p023c.p024a.p030e.p032b.C0777b;

/* renamed from: b.c.a.F */
class C0728F implements C0777b.AbstractC0779b {

    /* renamed from: a */
    public final /* synthetic */ C0730H f362a;

    public C0728F(C0730H h) {
        this.f362a = h;
    }

    @Override // p007b.p023c.p024a.p030e.p032b.C0777b.AbstractC0779b
    /* renamed from: a */
    public void mo11483a(boolean z, NetworkType networkType) {
        if (z) {
            LogUtil.m3267d("IpfsSDKOld", "onNetWorkChange: isNetConnected " + z + ",networkType " + networkType);
            this.f362a.f375k.execute(new RunnableC0727E(this));
        }
    }
}
