package p007b.p023c.p024a;

import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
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
import p007b.p023c.p024a.C0797ma;

/* renamed from: b.c.a.X */
public class C0745X {

    /* renamed from: a */
    public static List f452a = Collections.synchronizedList(new LinkedList());

    /* renamed from: b */
    public int f453b;

    /* renamed from: c */
    public Object f454c = new Object();

    /* renamed from: d */
    public AtomicBoolean f455d = new AtomicBoolean(false);

    /* renamed from: e */
    public AtomicInteger f456e = null;

    /* renamed from: f */
    public int f457f = 0;

    /* renamed from: g */
    public C0781ea f458g = null;

    /* renamed from: h */
    public C0731I f459h = null;

    /* renamed from: i */
    public long f460i;

    /* renamed from: j */
    public long f461j;

    /* renamed from: k */
    public C0735M f462k;

    /* renamed from: l */
    public String f463l;

    /* renamed from: m */
    public byte[] f464m;

    /* renamed from: n */
    public String f465n;

    /* renamed from: o */
    public String f466o;

    /* renamed from: p */
    public AbstractC0803r f467p = new C0744W(this);

    public C0745X(C0735M m, String str, String str2, String str3, int i) {
        this.f453b = i;
        this.f462k = m;
        this.f465n = str;
        this.f463l = str3;
        this.f466o = str2;
        int length = str3.length();
        if (length >= 12) {
            String substring = str3.substring(12, length);
            String substring2 = str3.substring(0, 12);
            this.f464m = (substring + substring2).getBytes();
            return;
        }
        this.f464m = str3.getBytes();
    }

    /* renamed from: a */
    public void mo11549a(int i) {
        synchronized (this.f454c) {
            if (i == 4) {
                if (this.f456e.decrementAndGet() != 0) {
                    return;
                }
            }
            if (!this.f455d.getAndSet(true)) {
                this.f457f = i;
                this.f454c.notify();
            }
        }
    }

    /* renamed from: a */
    public void mo11550a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("m3u8");
            String string2 = jSONObject.getString("m3u8Content");
            C0731I i = new C0731I(string, string2, string2);
            JSONArray jSONArray = jSONObject.getJSONArray("files");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                String string3 = jSONObject2.getString("subm3u8");
                C0797ma.C0798a aVar = new C0797ma.C0798a(string3, jSONObject2.getString("subm3u8Content"));
                JSONArray jSONArray2 = jSONObject2.getJSONArray("Fragments");
                C0797ma maVar = null;
                int i3 = 0;
                while (i3 < jSONArray2.length()) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    C0797ma maVar2 = new C0797ma(i3, jSONObject3.getString("name"), string3, jSONObject3.getInt("offset"), jSONObject3.getInt("size"));
                    aVar.mo11812a(maVar2);
                    i3++;
                    maVar = maVar2;
                }
                if (maVar != null) {
                    aVar.mo11814b(maVar.mo11804b() + maVar.mo11805c());
                    i.mo11503a(string3, aVar);
                } else {
                    return;
                }
            }
            if (this.f459h == null) {
                this.f459h = i;
            }
        } catch (Exception e) {
            LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, "------------------------------->Wrong HlsList!!!!!!!");
            LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, str);
            e.printStackTrace();
        }
        LogUtil.m3269i(LogUtil.TAG_IPFS_SDK, "Get Hlslist Done!!!!!!!!");
    }

    /* renamed from: b */
    public long mo11551b() {
        return this.f461j;
    }

    /* renamed from: b */
    public void mo11552b(String str) {
        try {
            String a = C0748a.m515a(new JSONObject(str).getString("data"), this.f464m);
            LogUtil.m3269i("IpfsSDKOld", "QueryResource resp: " + a);
            JSONObject jSONObject = new JSONObject(a);
            C0781ea eaVar = new C0781ea();
            eaVar.f617a = jSONObject.getInt("err_code");
            if (eaVar.f617a == 760) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                eaVar.f618b = jSONObject2.getInt("status_code");
                eaVar.f620d = jSONObject2.getString("playId");
                eaVar.f619c = jSONObject2.getInt("type");
                eaVar.f623g = jSONObject2.getString("url");
                eaVar.f628l = jSONObject2.getString("sdkReportAddr");
                if (eaVar.f619c == 1) {
                    eaVar.f621e = jSONObject2.getString("urlName");
                    eaVar.f622f = jSONObject2.getString("chanId");
                    eaVar.f624h = jSONObject2.getString("fileId");
                    eaVar.f625i = (long) jSONObject2.getInt("size");
                    eaVar.f626j = jSONObject2.getInt("url_type");
                    if (jSONObject2.has("hlsLists")) {
                        JSONArray jSONArray = jSONObject2.getJSONArray("hlsLists");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            eaVar.f627k.add(jSONArray.getString(i));
                        }
                    } else {
                        eaVar.f627k.add(jSONObject2.getString("hlslist_dlurl"));
                    }
                    eaVar.f630n = jSONObject2.getInt("shortVideoSize");
                    eaVar.f633q = jSONObject2.getInt("p2pFirstSec");
                    eaVar.f631o = jSONObject2.getInt("taskMaxCount");
                    eaVar.f632p = jSONObject2.getInt("cpuMaxCount");
                    eaVar.f634r = jSONObject2.getString("hlslistContent");
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("cacheNodes");
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        JSONArray jSONArray3 = jSONArray2.getJSONArray(i2);
                        eaVar.f629m.add(new C0735M(jSONArray3.getString(0), jSONArray3.getString(1), (short) jSONArray3.getInt(2), jSONArray3.getString(3), (short) jSONArray3.getInt(4), jSONArray3.getString(5), jSONArray3.getString(6)));
                    }
                }
                this.f458g = eaVar;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public C0731I mo11553c() {
        return this.f459h;
    }

    /* renamed from: d */
    public int mo11554d() {
        return this.f457f;
    }

    /* renamed from: e */
    public C0781ea mo11555e() {
        return this.f458g;
    }

    /* renamed from: f */
    public long mo11556f() {
        return this.f460i;
    }

    /* renamed from: g */
    public void mo11557g() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
        linkedHashMap.put("sdkType", 0);
        linkedHashMap.put("url", this.f465n);
        linkedHashMap.put("cdnUrl", this.f466o);
        linkedHashMap.put("token", this.f463l);
        linkedHashMap.put("p2pID", this.f462k.f400a);
        linkedHashMap.put("localIP", this.f462k.f401b);
        linkedHashMap.put("localPort", Integer.valueOf(this.f462k.f402c));
        linkedHashMap.put("natIP", this.f462k.f403d);
        linkedHashMap.put("natPort", Integer.valueOf(this.f462k.f404e));
        String jSONObject = new JSONObject(linkedHashMap).toString();
        LogUtil.m3269i("IpfsSDKOld", "QueryResource: " + C0730H.f366b + ConstantUtils.PLACEHOLDER_STR_ONE + jSONObject);
        byte[] a = C0748a.m516a(jSONObject.getBytes(), this.f464m);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
        linkedHashMap2.put("token", this.f463l);
        linkedHashMap2.put("data", new String(a));
        String jSONObject2 = new JSONObject(linkedHashMap2).toString();
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=UTF-8");
        hashMap.put("Connection", MainFragment.CLOSE_EVENT);
        this.f460i = System.currentTimeMillis();
        C0801p.m798a().mo11824a(C0730H.f366b, "POST", hashMap, jSONObject2, this.f467p);
        synchronized (this.f454c) {
            if (this.f457f == 0) {
                try {
                    this.f454c.wait((long) this.f453b);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
