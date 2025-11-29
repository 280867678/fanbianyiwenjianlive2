package b.c.a;

import b.c.a.ma;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class X {

    /* renamed from: a */
    public static List f157a = Collections.synchronizedList(new LinkedList());

    /* renamed from: b */
    public int f158b;
    public long i;
    public long j;
    public M k;
    public String l;
    public byte[] m;
    public String n;
    public String o;
    public Object c = new Object();
    public AtomicBoolean d = new AtomicBoolean(false);
    public AtomicInteger e = null;
    public int f = 0;
    public ea g = null;
    public I h = null;
    public r p = new W(this);

    public X(M m, String str, String str2, String str3, int i) {
        this.f158b = i;
        this.k = m;
        this.n = str;
        this.l = str3;
        this.o = str2;
        int length = str3.length();
        if (length >= 12) {
            String substring = str3.substring(12, length);
            String substring2 = str3.substring(0, 12);
            this.m = (substring + substring2).getBytes();
            return;
        }
        this.m = str3.getBytes();
    }

    public static /* synthetic */ ea a(X x) {
        return x.g;
    }

    public static /* synthetic */ List a() {
        return f157a;
    }

    public static /* synthetic */ I b(X x) {
        return x.h;
    }

    public static /* synthetic */ AtomicBoolean c(X x) {
        return x.d;
    }

    public void a(int i) {
        synchronized (this.c) {
            if (i == 4) {
                if (this.e.decrementAndGet() != 0) {
                    return;
                }
            }
            if (!this.d.getAndSet(true)) {
                this.f = i;
                this.c.notify();
            }
        }
    }

    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("m3u8");
            String string2 = jSONObject.getString("m3u8Content");
            I i = new I(string, string2, string2);
            JSONArray jSONArray = jSONObject.getJSONArray("files");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                String string3 = jSONObject2.getString("subm3u8");
                ma.a aVar = new ma.a(string3, jSONObject2.getString("subm3u8Content"));
                JSONArray jSONArray2 = jSONObject2.getJSONArray("Fragments");
                ma maVar = null;
                int i3 = 0;
                while (i3 < jSONArray2.length()) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    ma maVar2 = new ma(i3, jSONObject3.getString("name"), string3, jSONObject3.getInt("offset"), jSONObject3.getInt("size"));
                    aVar.a(maVar2);
                    i3++;
                    maVar = maVar2;
                }
                if (maVar != null) {
                    aVar.b(maVar.b() + maVar.c());
                    i.a(string3, aVar);
                } else {
                    return;
                }
            }
            if (this.h == null) {
                this.h = i;
            }
        } catch (Exception e) {
            LogUtil.i(LogUtil.TAG_IPFS_SDK, "------------------------------->Wrong HlsList!!!!!!!");
            LogUtil.i(LogUtil.TAG_IPFS_SDK, str);
            e.printStackTrace();
        }
        LogUtil.i(LogUtil.TAG_IPFS_SDK, "Get Hlslist Done!!!!!!!!");
    }

    public long b() {
        return this.j;
    }

    public void b(String str) {
        try {
            String a2 = C0092a.a(new JSONObject(str).getString("data"), this.m);
            StringBuilder sb = new StringBuilder();
            sb.append("QueryResource resp: ");
            sb.append(a2);
            LogUtil.i("IpfsSDKOld", sb.toString());
            JSONObject jSONObject = new JSONObject(a2);
            ea eaVar = new ea();
            eaVar.f207a = jSONObject.getInt("err_code");
            if (eaVar.f207a == 760) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                eaVar.f208b = jSONObject2.getInt("status_code");
                eaVar.d = jSONObject2.getString("playId");
                eaVar.c = jSONObject2.getInt("type");
                eaVar.g = jSONObject2.getString("url");
                eaVar.l = jSONObject2.getString("sdkReportAddr");
                if (eaVar.c == 1) {
                    eaVar.e = jSONObject2.getString("urlName");
                    eaVar.f = jSONObject2.getString("chanId");
                    eaVar.h = jSONObject2.getString("fileId");
                    eaVar.i = jSONObject2.getInt("size");
                    eaVar.j = jSONObject2.getInt("url_type");
                    if (jSONObject2.has("hlsLists")) {
                        JSONArray jSONArray = jSONObject2.getJSONArray("hlsLists");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            eaVar.k.add(jSONArray.getString(i));
                        }
                    } else {
                        eaVar.k.add(jSONObject2.getString("hlslist_dlurl"));
                    }
                    eaVar.n = jSONObject2.getInt("shortVideoSize");
                    eaVar.q = jSONObject2.getInt("p2pFirstSec");
                    eaVar.o = jSONObject2.getInt("taskMaxCount");
                    eaVar.p = jSONObject2.getInt("cpuMaxCount");
                    eaVar.r = jSONObject2.getString("hlslistContent");
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("cacheNodes");
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        JSONArray jSONArray3 = jSONArray2.getJSONArray(i2);
                        eaVar.m.add(new M(jSONArray3.getString(0), jSONArray3.getString(1), (short) jSONArray3.getInt(2), jSONArray3.getString(3), (short) jSONArray3.getInt(4), jSONArray3.getString(5), jSONArray3.getString(6)));
                    }
                }
                this.g = eaVar;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public I c() {
        return this.h;
    }

    public int d() {
        return this.f;
    }

    public ea e() {
        return this.g;
    }

    public long f() {
        return this.i;
    }

    public void g() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
        linkedHashMap.put("sdkType", 0);
        linkedHashMap.put("url", this.n);
        linkedHashMap.put("cdnUrl", this.o);
        linkedHashMap.put("token", this.l);
        linkedHashMap.put("p2pID", this.k.f144a);
        linkedHashMap.put("localIP", this.k.f145b);
        linkedHashMap.put("localPort", Integer.valueOf(this.k.c));
        linkedHashMap.put("natIP", this.k.d);
        linkedHashMap.put("natPort", Integer.valueOf(this.k.e));
        String jSONObject = new JSONObject(linkedHashMap).toString();
        LogUtil.i("IpfsSDKOld", "QueryResource: " + H.f135b + ConstantUtils.PLACEHOLDER_STR_ONE + jSONObject);
        byte[] a2 = C0092a.a(jSONObject.getBytes(), this.m);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
        linkedHashMap2.put("token", this.l);
        linkedHashMap2.put("data", new String(a2));
        String jSONObject2 = new JSONObject(linkedHashMap2).toString();
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=UTF-8");
        hashMap.put("Connection", MainFragment.CLOSE_EVENT);
        this.i = System.currentTimeMillis();
        C0107p.a().a(H.f135b, "POST", hashMap, jSONObject2, this.p);
        synchronized (this.c) {
            if (this.f == 0) {
                try {
                    this.c.wait(this.f158b);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
