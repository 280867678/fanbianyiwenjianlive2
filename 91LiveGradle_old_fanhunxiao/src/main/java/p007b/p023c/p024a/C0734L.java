package p007b.p023c.p024a;

import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: b.c.a.L */
public class C0734L implements AbstractC0802q {

    /* renamed from: a */
    public RunnableC0784g f387a;

    /* renamed from: b */
    public C0735M f388b;

    /* renamed from: c */
    public long f389c = -1;

    /* renamed from: d */
    public Object f390d = new Object();

    /* renamed from: e */
    public int f391e;

    /* renamed from: f */
    public int f392f;

    /* renamed from: g */
    public String f393g;

    /* renamed from: h */
    public int f394h;

    /* renamed from: i */
    public String f395i;

    /* renamed from: j */
    public String f396j;

    /* renamed from: k */
    public String f397k;

    /* renamed from: l */
    public int f398l = 0;

    /* renamed from: m */
    public AtomicInteger f399m = new AtomicInteger(1);

    public C0734L(RunnableC0784g gVar) {
        this.f387a = gVar;
    }

    /* renamed from: a */
    public String mo11512a(String str, String str2) {
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap hashMap = new HashMap();
        int i2 = this.f394h;
        if (i2 == 0) {
            hashMap.put("hash", this.f395i);
            hashMap.put("token", this.f396j);
            hashMap.put("urlname", this.f393g);
            hashMap.put("playid", str2);
            i = 1;
        } else if (i2 != 1) {
            i = 0;
        } else {
            i = 4;
            hashMap.put("subtype", 1);
            hashMap.put("hash", this.f395i);
            hashMap.put("file", str);
            hashMap.put("token", this.f396j);
            hashMap.put("urlname", this.f393g);
            hashMap.put("playid", str2);
            hashMap.put("firstflag", Integer.valueOf(this.f399m.get()));
            hashMap.put("sdktype", 0);
        }
        linkedHashMap.put("type", Integer.valueOf(i));
        linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, P2PUdpUtil.m3273a().mo53756c());
        linkedHashMap.put("verify", "");
        linkedHashMap.put("data", hashMap);
        String jSONObject = new JSONObject(linkedHashMap).toString();
        this.f398l++;
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "GenRequestInfo: " + jSONObject + ConstantUtils.PLACEHOLDER_STR_ONE + this.f398l);
        return jSONObject;
    }

    /* renamed from: a */
    public Map<String, List<String>> mo11513a(long j, String str, int i, int i2, boolean z) {
        if (this.f388b == null) {
            LogUtil.m3268e(LogUtil.TAG_IPFS_SDK, "p2p fetchData but targetNode is null!!!");
        }
        String a = mo11512a(str, this.f397k);
        long a2 = C0783fa.m706a(1, 2147483647L);
        P2PUdpUtil.m3273a().mo53745a(a2, this.f388b, i, 2147483647L, a.getBytes(), new C0733K(this, j));
        synchronized (this.f390d) {
            this.f389c = a2;
        }
        this.f391e = (i2 - i) + 1;
        this.f392f = 0;
        return null;
    }

    /* renamed from: a */
    public void mo11514a() {
        if (this.f389c != -1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", 6);
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, P2PUdpUtil.m3273a().mo53756c());
            linkedHashMap.put("verify", "");
            linkedHashMap.put("data", "");
            String jSONObject = new JSONObject(linkedHashMap).toString();
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "GenP2PTaskHeartInfo: " + jSONObject);
            P2PUdpUtil.m3273a().mo53746a(this.f389c, jSONObject.getBytes());
        }
    }

    /* renamed from: a */
    public void mo11515a(int i) {
        this.f387a.mo11758c(i);
    }

    /* renamed from: a */
    public void mo11516a(long j) {
        if (this.f389c != -1) {
            this.f387a.mo11765e(j);
        }
    }

    /* renamed from: a */
    public void mo11517a(long j, byte[] bArr, int i) {
        if (this.f389c != -1) {
            this.f387a.mo11751b(j, bArr, i);
        }
    }

    /* renamed from: a */
    public void mo11518a(C0735M m) {
        this.f388b = m;
    }

    /* renamed from: a */
    public void mo11519a(String str, int i, String str2, String str3, String str4) {
        this.f393g = str;
        this.f394h = i;
        this.f395i = str2;
        this.f396j = str3;
        this.f397k = str4;
        this.f399m.set(1);
        this.f398l = 0;
    }

    /* renamed from: b */
    public void mo11520b() {
        if (this.f389c != -1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", 7);
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, P2PUdpUtil.m3273a().mo53756c());
            linkedHashMap.put("verify", "xxxxxxxxxxxxx");
            linkedHashMap.put("data", 0);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "GenP2PTaskPauseInfo: " + jSONObject);
            P2PUdpUtil.m3273a().mo53746a(this.f389c, jSONObject.getBytes());
        }
    }

    /* renamed from: b */
    public void mo11521b(long j) {
        if (this.f389c != -1) {
            this.f387a.mo11767f(j);
        }
    }

    /* renamed from: c */
    public void mo11522c() {
        synchronized (this.f390d) {
            if (this.f389c != -1) {
                P2PUdpUtil.m3273a().mo53743a(this.f389c);
                this.f389c = -1;
                this.f391e = 0;
                this.f392f = 0;
            }
        }
    }
}
