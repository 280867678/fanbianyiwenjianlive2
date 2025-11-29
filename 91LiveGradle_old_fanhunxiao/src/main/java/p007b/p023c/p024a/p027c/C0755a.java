package p007b.p023c.p024a.p027c;

import com.gen.p060mh.webapps.listener.WebAppInformation;
import com.zzz.ipfssdk.LogUtil;
import p007b.p023c.p024a.p026b.C0752a;

/* renamed from: b.c.a.c.a */
public class C0755a {

    /* renamed from: a */
    public static C0755a f505a = new C0755a();

    /* renamed from: b */
    public int f506b = 5242880;

    /* renamed from: b */
    public static final C0755a m548b() {
        return f505a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0036, code lost:
        if (r10.f506b <= 0) goto L_0x0038;
     */
    /* renamed from: a */
    public void mo11584a() {
        long maxMemory = Runtime.getRuntime().maxMemory();
        long j = Runtime.getRuntime().totalMemory();
        if (C0752a.f496c + j + (((long) C0752a.f495b) * WebAppInformation.maxCacheSize) >= maxMemory) {
            this.f506b = (int) ((((double) ((maxMemory - j) - C0752a.f496c)) * 1.0d) / ((double) (C0752a.f495b * 2)));
        }
        this.f506b = 5242880;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "maxMemory = " + ((((double) maxMemory) / 1024.0d) / 1024.0d) + "M");
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "totalMemory = " + ((((double) j) / 1024.0d) / 1024.0d) + "M");
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "app_reserved_memory = " + ((((double) C0752a.f496c) / 1024.0d) / 1024.0d) + "M");
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "ringBufferMemorySize = " + ((((double) this.f506b) / 1024.0d) / 1024.0d) + "M");
    }

    /* renamed from: c */
    public int mo11585c() {
        return this.f506b;
    }
}
