package p007b.p023c.p024a;

import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;

/* renamed from: b.c.a.K */
class C0733K implements AbstractC0805t {

    /* renamed from: a */
    public C0734L f383a = this.f386d;

    /* renamed from: b */
    public long f384b = this.f385c;

    /* renamed from: c */
    public final /* synthetic */ long f385c;

    /* renamed from: d */
    public final /* synthetic */ C0734L f386d;

    public C0733K(C0734L l, long j) {
        this.f386d = l;
        this.f385c = j;
    }

    @Override // p007b.p023c.p024a.AbstractC0805t
    /* renamed from: a */
    public void mo11509a(long j) {
    }

    @Override // p007b.p023c.p024a.AbstractC0805t
    /* renamed from: a */
    public void mo11510a(long j, String str, String str2, byte[] bArr, int i) {
        if (j == this.f383a.f389c) {
            this.f383a.mo11521b(this.f384b);
        }
    }

    @Override // p007b.p023c.p024a.AbstractC0805t
    /* renamed from: a */
    public void mo11511a(long j, byte[] bArr, int i) {
        synchronized (this.f383a.f390d) {
            StringBuilder sb = new StringBuilder();
            sb.append("Get data from node!!!!!!!!!--->");
            sb.append(j);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(i);
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, sb.toString());
            this.f383a.mo11515a(i);
            if (j == this.f383a.f389c) {
                this.f383a.mo11517a(this.f384b, bArr, i);
                this.f383a.f392f += i;
                if (this.f383a.f392f == this.f383a.f391e) {
                    this.f383a.mo11516a(this.f384b);
                }
                this.f383a.f399m.set(0);
            } else {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "Error taskId!--->" + j + ConstantUtils.PLACEHOLDER_STR_ONE + this.f383a.f389c);
            }
        }
    }
}
