package b.c.a;

import com.tomatolive.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: b.c.a.c  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0131c implements AbstractC0145q {

    /* renamed from: a  reason: collision with root package name */
    public String f182a;

    /* renamed from: b  reason: collision with root package name */
    public String f183b;
    public int c;
    public RunnableC0141m e;
    public RunnableC0135g g;
    public AtomicBoolean d = new AtomicBoolean(false);
    public Map<String, List<String>> h = null;
    public Object f = new Object();

    public C0131c(RunnableC0135g gVar) {
        this.g = gVar;
    }

    public Map<String, List<String>> a(long j, String str, int i, int i2, boolean z) {
        Map<String, List<String>> map;
        this.d.set(true);
        String str2 = this.f182a + "/" + str;
        this.f183b = str;
        try {
            URL url = new URL(str2);
            HashMap hashMap = new HashMap();
            String format = i2 != -1 ? String.format("bytes=%d-%d", Integer.valueOf(i), Integer.valueOf(i2)) : String.format("bytes=%d-", Integer.valueOf(i));
            hashMap.put("Range", format);
            hashMap.put("accept", "*/*");
            hashMap.put("Host", url.getHost());
            hashMap.put("Cache-Control", "no-cache");
            StringBuilder sb = new StringBuilder();
            sb.append("new Runnable!!!!!!!!!!!!!!!!!! range: ");
            sb.append(str2);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(format);
            LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
            synchronized (this.f) {
                this.e = C0144p.a().a(1, str2, "GET", hashMap, (String) null, new C0130b(this, j));
            }
            if (!z) {
                return null;
            }
            synchronized (this) {
                try {
                    if (this.h == null) {
                        wait(4000L);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                map = this.h;
                this.h = null;
            }
            return map;
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void a() {
        synchronized (this.f) {
            if (this.e != null) {
                C0144p.a().a(1, this.e);
                this.e.d();
                this.e = null;
            }
        }
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "CDN fetcher end currentRequest!");
    }

    public void a(long j) {
        synchronized (this.f) {
            if (this.e != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("CDN fetch done--->");
                sb.append(this.f183b);
                sb.append(" fetch done!");
                sb.append(this.c);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                this.g.a(j);
                this.d.set(false);
            }
        }
    }

    public void a(long j, byte[] bArr, int i) {
        synchronized (this.f) {
            if (this.e != null) {
                this.c += i;
                this.g.a(j, bArr, i);
            }
        }
    }

    public void a(String str) {
        this.f183b = str;
        this.c = 0;
        this.h = null;
        a();
    }

    public void a(String str, String str2) {
        this.f182a = str;
    }

    public void b() {
        this.c = 0;
        this.f183b = null;
        this.h = null;
        a();
    }
}
