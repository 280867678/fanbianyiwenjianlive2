package b.c.a.c;

import b.c.a.b.a;
import com.zzz.ipfssdk.LogUtil;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static b f186a = new b();

    /* renamed from: b  reason: collision with root package name */
    public int f187b = a.f180a;

    public static final b b() {
        return f186a;
    }

    public void a() {
        boolean a2 = b.c.a.e.a.a(this.f187b);
        StringBuilder sb = new StringBuilder();
        sb.append("端口");
        sb.append(this.f187b);
        sb.append(":");
        sb.append(a2 ? "可用" : "不可用");
        LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
        while (!a2) {
            this.f187b++;
            a2 = b.c.a.e.a.a(this.f187b);
        }
        a.f180a = this.f187b;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "当前分配的代理端口:" + a.f180a);
    }
}
