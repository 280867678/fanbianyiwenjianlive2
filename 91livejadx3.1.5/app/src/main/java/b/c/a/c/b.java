package b.c.a.c;

import b.c.a.b.a;
import com.zzz.ipfssdk.LogUtil;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static b f174a = new b();

    /* renamed from: b  reason: collision with root package name */
    public int f175b = a.f168a;

    public static final b b() {
        return f174a;
    }

    public void a() {
        boolean a2 = b.c.a.e.a.a(this.f175b);
        StringBuilder sb = new StringBuilder();
        sb.append("端口");
        sb.append(this.f175b);
        sb.append(":");
        sb.append(a2 ? "可用" : "不可用");
        LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
        while (!a2) {
            this.f175b++;
            a2 = b.c.a.e.a.a(this.f175b);
        }
        a.f168a = this.f175b;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "当前分配的代理端口:" + a.f168a);
    }
}
