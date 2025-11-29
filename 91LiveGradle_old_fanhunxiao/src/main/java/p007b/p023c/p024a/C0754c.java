package p007b.p023c.p024a;

import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: b.c.a.c */
public class C0754c implements AbstractC0802q {

    /* renamed from: a */
    public String f497a;

    /* renamed from: b */
    public String f498b;

    /* renamed from: c */
    public int f499c;

    /* renamed from: d */
    public AtomicBoolean f500d = new AtomicBoolean(false);

    /* renamed from: e */
    public RunnableC0796m f501e;

    /* renamed from: f */
    public Object f502f;

    /* renamed from: g */
    public RunnableC0784g f503g;

    /* renamed from: h */
    public Map<String, List<String>> f504h;

    public C0754c(RunnableC0784g gVar) {
        this.f503g = gVar;
        this.f504h = null;
        this.f502f = new Object();
    }

    /* renamed from: a */
    public Map<String, List<String>> mo11577a(long j, String str, int i, int i2, boolean z) {
        String str2;
        Map<String, List<String>> map;
        this.f500d.set(true);
        String str3 = this.f497a + "/" + str;
        this.f498b = str;
        try {
            URL url = new URL(str3);
            HashMap hashMap = new HashMap();
            if (i2 != -1) {
                str2 = String.format("bytes=%d-%d", Integer.valueOf(i), Integer.valueOf(i2));
            } else {
                str2 = String.format("bytes=%d-", Integer.valueOf(i));
            }
            hashMap.put("Range", str2);
            hashMap.put("accept", "*/*");
            hashMap.put("Host", url.getHost());
            hashMap.put("Cache-Control", "no-cache");
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "new Runnable!!!!!!!!!!!!!!!!!! range: " + str3 + ConstantUtils.PLACEHOLDER_STR_ONE + str2);
            synchronized (this.f502f) {
                this.f501e = C0801p.m798a().mo11820a(1, str3, "GET", hashMap, (String) null, new C0751b(this, j));
            }
            if (!z) {
                return null;
            }
            synchronized (this) {
                try {
                    if (this.f504h == null) {
                        wait(4000);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                map = this.f504h;
                this.f504h = null;
            }
            return map;
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void mo11578a() {
        synchronized (this.f502f) {
            if (this.f501e != null) {
                C0801p.m798a().mo11823a(1, this.f501e);
                this.f501e.mo11801d();
                this.f501e = null;
            }
        }
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "CDN fetcher end currentRequest!");
    }

    /* renamed from: a */
    public void mo11579a(long j) {
        synchronized (this.f502f) {
            if (this.f501e != null) {
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "CDN fetch done--->" + this.f498b + " fetch done!" + this.f499c);
                this.f503g.mo11731a(j);
                this.f500d.set(false);
            }
        }
    }

    /* renamed from: a */
    public void mo11580a(long j, byte[] bArr, int i) {
        synchronized (this.f502f) {
            if (this.f501e != null) {
                this.f499c += i;
                this.f503g.mo11732a(j, bArr, i);
            }
        }
    }

    /* renamed from: a */
    public void mo11581a(String str) {
        this.f498b = str;
        this.f499c = 0;
        this.f504h = null;
        mo11578a();
    }

    /* renamed from: a */
    public void mo11582a(String str, String str2) {
        this.f497a = str;
    }

    /* renamed from: b */
    public void mo11583b() {
        this.f499c = 0;
        this.f498b = null;
        this.f504h = null;
        mo11578a();
    }
}
