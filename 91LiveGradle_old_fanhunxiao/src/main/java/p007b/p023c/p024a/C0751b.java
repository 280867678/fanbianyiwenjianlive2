package p007b.p023c.p024a;

import com.zzz.ipfssdk.LogUtil;
import java.util.List;
import java.util.Map;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.b */
public class C0751b implements AbstractC0803r {

    /* renamed from: a */
    public long f491a = this.f492b;

    /* renamed from: b */
    public final /* synthetic */ long f492b;

    /* renamed from: c */
    public final /* synthetic */ C0754c f493c;

    public C0751b(C0754c cVar, long j) {
        this.f493c = cVar;
        this.f492b = j;
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11545a(int i, Map<String, List<String>> map) {
        synchronized (this.f493c) {
            this.f493c.f504h = map;
            this.f493c.notify();
        }
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11546a(Exception exc) {
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11547a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        this.f493c.mo11580a(this.f491a, bArr2, i);
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    public void end(int i) {
        if (i == 200 || i == 206) {
            synchronized (this.f493c) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "HTTP Runable end!");
                this.f493c.mo11579a(this.f491a);
                this.f493c.notify();
            }
        }
    }
}
