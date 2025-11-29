package p007b.p023c.p024a.p027c;

import com.zzz.ipfssdk.LogUtil;
import p007b.p023c.p024a.p026b.C0752a;
import p007b.p023c.p024a.p030e.C0774a;

/* renamed from: b.c.a.c.b */
public class C0756b {

    /* renamed from: a */
    public static C0756b f507a = new C0756b();

    /* renamed from: b */
    public int f508b = C0752a.f494a;

    /* renamed from: b */
    public static final C0756b m551b() {
        return f507a;
    }

    /* renamed from: a */
    public void mo11586a() {
        boolean a = C0774a.m690a(this.f508b);
        StringBuilder sb = new StringBuilder();
        sb.append("端口");
        sb.append(this.f508b);
        sb.append(":");
        sb.append(a ? "可用" : "不可用");
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, sb.toString());
        while (!a) {
            this.f508b++;
            a = C0774a.m690a(this.f508b);
        }
        C0752a.f494a = this.f508b;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "当前分配的代理端口:" + C0752a.f494a);
    }
}
