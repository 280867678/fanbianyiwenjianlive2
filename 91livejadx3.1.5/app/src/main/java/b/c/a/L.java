package b.c.a;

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

/* loaded from: classes2.dex */
public class L implements AbstractC0108q {

    /* renamed from: a  reason: collision with root package name */
    public RunnableC0098g f142a;

    /* renamed from: b  reason: collision with root package name */
    public M f143b;
    public int e;
    public int f;
    public String g;
    public int h;
    public String i;
    public String j;
    public String k;
    public long c = -1;
    public AtomicInteger m = new AtomicInteger(1);
    public Object d = new Object();
    public int l = 0;

    public L(RunnableC0098g gVar) {
        this.f142a = gVar;
    }

    public String a(String str, String str2) {
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap hashMap = new HashMap();
        int i2 = this.h;
        if (i2 == 0) {
            hashMap.put("hash", this.i);
            hashMap.put("token", this.j);
            hashMap.put("urlname", this.g);
            hashMap.put("playid", str2);
            i = 1;
        } else if (i2 != 1) {
            i = 0;
        } else {
            i = 4;
            hashMap.put("subtype", 1);
            hashMap.put("hash", this.i);
            hashMap.put("file", str);
            hashMap.put("token", this.j);
            hashMap.put("urlname", this.g);
            hashMap.put("playid", str2);
            hashMap.put("firstflag", Integer.valueOf(this.m.get()));
            hashMap.put("sdktype", 0);
        }
        linkedHashMap.put("type", Integer.valueOf(i));
        linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, P2PUdpUtil.a().c());
        linkedHashMap.put("verify", "");
        linkedHashMap.put("data", hashMap);
        String jSONObject = new JSONObject(linkedHashMap).toString();
        this.l++;
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "GenRequestInfo: " + jSONObject + ConstantUtils.PLACEHOLDER_STR_ONE + this.l);
        return jSONObject;
    }

    public Map<String, List<String>> a(long j, String str, int i, int i2, boolean z) {
        if (this.f143b == null) {
            LogUtil.e(LogUtil.TAG_IPFS_SDK, "p2p fetchData but targetNode is null!!!");
        }
        String a2 = a(str, this.k);
        long a3 = fa.a(1L, 2147483647L);
        P2PUdpUtil.a().a(a3, this.f143b, i, 2147483647L, a2.getBytes(), new K(this, j));
        synchronized (this.d) {
            this.c = a3;
        }
        this.e = (i2 - i) + 1;
        this.f = 0;
        return null;
    }

    public void a() {
        if (this.c != -1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", 6);
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, P2PUdpUtil.a().c());
            linkedHashMap.put("verify", "");
            linkedHashMap.put("data", "");
            String jSONObject = new JSONObject(linkedHashMap).toString();
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "GenP2PTaskHeartInfo: " + jSONObject);
            P2PUdpUtil.a().a(this.c, jSONObject.getBytes());
        }
    }

    public void a(int i) {
        this.f142a.c(i);
    }

    public void a(long j) {
        if (this.c != -1) {
            this.f142a.e(j);
        }
    }

    public void a(long j, byte[] bArr, int i) {
        if (this.c != -1) {
            this.f142a.b(j, bArr, i);
        }
    }

    public void a(M m) {
        this.f143b = m;
    }

    public void a(String str, int i, String str2, String str3, String str4) {
        this.g = str;
        this.h = i;
        this.i = str2;
        this.j = str3;
        this.k = str4;
        this.m.set(1);
        this.l = 0;
    }

    public void b() {
        if (this.c != -1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", 7);
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, P2PUdpUtil.a().c());
            linkedHashMap.put("verify", "xxxxxxxxxxxxx");
            linkedHashMap.put("data", 0);
            String jSONObject = new JSONObject(linkedHashMap).toString();
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "GenP2PTaskPauseInfo: " + jSONObject);
            P2PUdpUtil.a().a(this.c, jSONObject.getBytes());
        }
    }

    public void b(long j) {
        if (this.c != -1) {
            this.f142a.f(j);
        }
    }

    public void c() {
        synchronized (this.d) {
            if (this.c != -1) {
                P2PUdpUtil.a().a(this.c);
                this.c = -1L;
                this.e = 0;
                this.f = 0;
            }
        }
    }
}
