package cn.jiguang.p101bg;

import android.content.Context;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1106h;
import cn.jiguang.p105bk.C1119a;
import cn.jiguang.p110bp.AbstractRunnableC1142b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cn.jiguang.bg.q */
/* loaded from: classes.dex */
public class C1079q extends AbstractRunnableC1142b {

    /* renamed from: a */
    private byte[] f5738a;

    /* renamed from: b */
    private Context f5739b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1079q(Context context, byte[] bArr) {
        this.f5739b = context;
        this.f5738a = bArr;
        this.f5980h = "TcpRecvAction";
    }

    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
    /* renamed from: a */
    public void mo19294a() {
        try {
            C1106h.m19962a().m19959a(this.f5739b, "tcp_a22", null);
            C1119a.m19858a(this.f5739b, this.f5738a);
        } catch (Throwable th) {
            C1037c.m20337g("TcpRecvAction", "TcpRecvAction failed:" + th.getMessage());
        }
    }
}
