package b.c.a.c;

import com.gen.mh.webapps.listener.WebAppInformation;
import com.zzz.ipfssdk.LogUtil;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f172a = new a();

    /* renamed from: b  reason: collision with root package name */
    public int f173b = 5242880;

    public static final a b() {
        return f172a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0036, code lost:
        if (r10.f173b <= 0) goto L_0x0038;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() {
        long maxMemory = Runtime.getRuntime().maxMemory();
        long j = Runtime.getRuntime().totalMemory();
        if (b.c.a.b.a.c + j + (b.c.a.b.a.f169b * WebAppInformation.maxCacheSize) >= maxMemory) {
            this.f173b = (int) ((((maxMemory - j) - b.c.a.b.a.c) * 1.0d) / (b.c.a.b.a.f169b * 2));
        }
        this.f173b = 5242880;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "maxMemory = " + ((maxMemory / 1024.0d) / 1024.0d) + "M");
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "totalMemory = " + ((((double) j) / 1024.0d) / 1024.0d) + "M");
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "app_reserved_memory = " + ((((double) b.c.a.b.a.c) / 1024.0d) / 1024.0d) + "M");
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "ringBufferMemorySize = " + ((((double) this.f173b) / 1024.0d) / 1024.0d) + "M");
    }

    public int c() {
        return this.f173b;
    }
}
