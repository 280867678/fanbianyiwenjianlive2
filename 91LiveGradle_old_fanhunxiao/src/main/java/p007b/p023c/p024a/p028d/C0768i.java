package p007b.p023c.p024a.p028d;

import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: b.c.a.d.i */
public class C0768i {

    /* renamed from: a */
    public String f575a;

    /* renamed from: b */
    public C0763d f576b = new C0763d();

    /* renamed from: c */
    public Map<String, C0765f> f577c = new HashMap();

    /* renamed from: d */
    public C0767h f578d = new C0767h();

    /* renamed from: e */
    public String f579e = null;

    /* renamed from: f */
    public int f580f = 0;

    /* renamed from: g */
    public int f581g = 0;

    /* renamed from: h */
    public int f582h = 0;

    /* renamed from: i */
    public int f583i = 0;

    /* renamed from: a */
    public C0765f mo11683a(String str) {
        return this.f577c.get(str);
    }

    /* renamed from: a */
    public void mo11684a() {
        for (Map.Entry<String, C0765f> entry : this.f577c.entrySet()) {
            C0765f value = entry.getValue();
            long currentTimeMillis = System.currentTimeMillis();
            if (value.mo11662j() == 1 && currentTimeMillis - value.mo11666n() > 5000 && value.mo11667o() != 1) {
                value.mo11656b(1);
                value.mo11659d(currentTimeMillis / 1000);
                value.mo11654a(3);
                mo11698d(entry.getKey());
            }
        }
    }

    /* renamed from: a */
    public void mo11685a(int i) {
        this.f576b.mo11624b(i);
    }

    /* renamed from: a */
    public void mo11686a(int i, String str) {
        String str2 = this.f575a;
        if (str2 != null && str2.length() != 0) {
            String a = C0762c.m584a().mo11617a(this.f575a);
            if (a == null) {
                RunnableC0771l.m670a().mo11713a(this.f575a, i, str);
            } else {
                RunnableC0771l.m670a().mo11714a(this.f575a, i, str, a);
            }
        }
    }

    /* renamed from: a */
    public void mo11687a(long j) {
        if (this.f576b.mo11638l() == 0) {
            C0763d dVar = this.f576b;
            dVar.mo11631e(dVar.mo11649v() + j);
            this.f581g = (int) (((long) this.f581g) + j);
            return;
        }
        C0763d dVar2 = this.f576b;
        dVar2.mo11622a(dVar2.mo11636j() + j);
        this.f582h = (int) (((long) this.f582h) + j);
    }

    /* renamed from: a */
    public void mo11688a(String str, long j) {
        C0765f fVar = this.f577c.get(str);
        if (fVar != null && fVar.mo11662j() == 1) {
            fVar.mo11656b(0);
            fVar.mo11659d(j / 1000);
            fVar.mo11654a(2);
            fVar.mo11657b(j);
            fVar.mo11655a(j - fVar.mo11666n());
            mo11698d(str);
        }
    }

    /* renamed from: a */
    public void mo11689a(String str, C0765f fVar) {
        this.f577c.put(str, fVar);
    }

    /* renamed from: b */
    public void mo11690b() {
        if (System.currentTimeMillis() - this.f576b.mo11652y() > 300000) {
            mo11703i();
        }
        mo11684a();
    }

    /* renamed from: b */
    public void mo11691b(int i) {
        this.f576b.mo11633f(System.currentTimeMillis());
        this.f576b.mo11632f(0);
        C0763d dVar = this.f576b;
        dVar.mo11628d(dVar.mo11642p() + 1);
        this.f576b.mo11630e(i);
        mo11703i();
    }

    /* renamed from: b */
    public void mo11692b(long j) {
        C0763d dVar = this.f576b;
        dVar.mo11629d(dVar.mo11646t() + j);
        this.f580f = (int) (((long) this.f580f) + j);
    }

    /* renamed from: b */
    public void mo11693b(String str) {
        String str2 = this.f579e;
        if (!(str2 == null || str2.length() == 0)) {
            this.f576b.mo11645s().add(this.f579e);
            if (this.f576b.mo11645s().size() > 10) {
                this.f576b.mo11645s().remove(0);
            }
        }
        this.f579e = str;
    }

    /* renamed from: b */
    public void mo11694b(String str, long j) {
        C0765f fVar = this.f577c.get(str);
        if (fVar != null && fVar.mo11662j() != 1) {
            fVar.mo11654a(1);
            fVar.mo11658c(j);
        }
    }

    /* renamed from: c */
    public void mo11695c() {
        this.f577c.clear();
    }

    /* renamed from: c */
    public void mo11696c(String str) {
        this.f575a = str;
    }

    /* renamed from: d */
    public void mo11697d() {
        C0763d dVar = this.f576b;
        dVar.mo11621a(dVar.mo11637k() + 1);
    }

    /* renamed from: d */
    public void mo11698d(String str) {
        String f;
        C0765f fVar = this.f577c.get(str);
        if (fVar != null && (f = fVar.mo11612f()) != null && f.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, fVar.mo11615i());
            linkedHashMap.put("msgId", Integer.valueOf(fVar.mo11605c()));
            linkedHashMap.put("taskId", fVar.mo11612f());
            linkedHashMap.put("chanId", fVar.mo11601a());
            linkedHashMap.put("domain", fVar.mo11603b());
            linkedHashMap.put("uri", fVar.mo11613g());
            linkedHashMap.put("urlName", fVar.mo11614h());
            linkedHashMap.put("SDKType", Integer.valueOf(fVar.mo11608d()));
            linkedHashMap.put("SDKVersion", fVar.mo11610e());
            linkedHashMap.put("nodeId", fVar.mo11664l());
            linkedHashMap.put("nodeInfo", fVar.mo11665m());
            linkedHashMap.put("state", Integer.valueOf(fVar.mo11667o()));
            linkedHashMap.put("consume", Long.valueOf(fVar.mo11663k()));
            linkedHashMap.put("timeStamp", Long.valueOf(new Date().getTime() / 1000));
            String replace = new JSONObject(linkedHashMap).toString().replace("\\/", "/");
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "uploadP2PConnReportItem--->" + replace);
            mo11686a(fVar.mo11605c(), replace);
        }
    }

    /* renamed from: e */
    public void mo11699e() {
        C0763d dVar = this.f576b;
        dVar.mo11634g(dVar.mo11648u() + 1);
    }

    /* renamed from: f */
    public C0763d mo11700f() {
        return this.f576b;
    }

    /* renamed from: g */
    public C0767h mo11701g() {
        return this.f578d;
    }

    /* renamed from: h */
    public void mo11702h() {
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "FlowData: " + this.f580f + ConstantUtils.PLACEHOLDER_STR_ONE + this.f581g + ConstantUtils.PLACEHOLDER_STR_ONE + this.f582h + ConstantUtils.PLACEHOLDER_STR_ONE + this.f583i);
    }

    /* renamed from: i */
    public void mo11703i() {
        String f = this.f576b.mo11612f();
        if (f != null && f.length() != 0) {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.f576b.mo11652y() != 0 && currentTimeMillis - this.f576b.mo11652y() > 360000) {
                currentTimeMillis = this.f576b.mo11652y() + 360000;
            }
            this.f576b.mo11625b(currentTimeMillis);
            this.f576b.mo11627c(currentTimeMillis);
            this.f576b.mo11635h(RunnableC0771l.m670a().mo11718c());
            this.f576b.mo11623a(RunnableC0771l.m670a().mo11716b());
            if (this.f579e != null) {
                this.f576b.mo11645s().add(this.f579e);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, this.f576b.mo11615i());
            linkedHashMap.put("msgId", Integer.valueOf(this.f576b.mo11605c()));
            linkedHashMap.put("taskId", f);
            linkedHashMap.put("chanId", this.f576b.mo11601a());
            linkedHashMap.put("domain", this.f576b.mo11603b());
            linkedHashMap.put("uri", this.f576b.mo11613g());
            linkedHashMap.put("urlName", this.f576b.mo11614h());
            linkedHashMap.put("SDKType", Integer.valueOf(this.f576b.mo11608d()));
            linkedHashMap.put("SDKVersion", this.f576b.mo11610e());
            linkedHashMap.put("pureCDNFlow", Long.valueOf(this.f576b.mo11649v()));
            linkedHashMap.put("CDNFlow", Long.valueOf(this.f576b.mo11636j()));
            linkedHashMap.put("P2PFlow", Long.valueOf(this.f576b.mo11646t()));
            linkedHashMap.put("nodeList", this.f576b.mo11645s());
            linkedHashMap.put("P2PSwitchCount", Integer.valueOf(this.f576b.mo11648u()));
            linkedHashMap.put("CDNSwitchCount", Integer.valueOf(this.f576b.mo11637k()));
            linkedHashMap.put("SDKIPList", this.f576b.mo11650w());
            linkedHashMap.put("SDKNetType", Integer.valueOf(this.f576b.mo11651x()));
            linkedHashMap.put("curAccelState", Integer.valueOf(this.f576b.mo11639m()));
            linkedHashMap.put("curTimeStamp", Long.valueOf(this.f576b.mo11640n() / 1000));
            linkedHashMap.put("startTimeStamp", Long.valueOf(this.f576b.mo11652y() / 1000));
            linkedHashMap.put("endTimeStamp", Long.valueOf(this.f576b.mo11641o() / 1000));
            linkedHashMap.put("exceptionCount", Integer.valueOf(this.f576b.mo11642p()));
            linkedHashMap.put("exceptionType", Integer.valueOf(this.f576b.mo11644r()));
            linkedHashMap.put("exceptionStatus", Integer.valueOf(this.f576b.mo11643q()));
            String replace = new JSONObject(linkedHashMap).toString().replace("\\/", "/");
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "uploadFlowReportItem--->" + replace);
            mo11686a(this.f576b.mo11605c(), replace);
            this.f583i = this.f583i + 1;
            this.f576b.mo11653z();
        }
    }

    /* renamed from: j */
    public void mo11704j() {
        String f;
        C0767h hVar = this.f578d;
        if (hVar != null && (f = hVar.mo11612f()) != null && f.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, this.f578d.mo11615i());
            linkedHashMap.put("msgId", Integer.valueOf(this.f578d.mo11605c()));
            linkedHashMap.put("taskId", this.f578d.mo11612f());
            linkedHashMap.put("chanId", this.f578d.mo11601a());
            linkedHashMap.put("domain", this.f578d.mo11603b());
            linkedHashMap.put("uri", this.f578d.mo11613g());
            linkedHashMap.put("urlName", this.f578d.mo11614h());
            linkedHashMap.put("SDKType", Integer.valueOf(this.f578d.mo11608d()));
            linkedHashMap.put("SDKVersion", this.f578d.mo11610e());
            C0766g m = this.f578d.mo11677m();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("state", Integer.valueOf(m.f562a));
            linkedHashMap2.put("consume", Long.valueOf(m.f565d));
            C0766g k = this.f578d.mo11675k();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("state", Integer.valueOf(k.f562a));
            linkedHashMap3.put("consume", Long.valueOf(k.f565d));
            C0766g l = this.f578d.mo11676l();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("state", Integer.valueOf(l.f562a));
            linkedHashMap4.put("consume", Long.valueOf(l.f565d));
            C0766g n = this.f578d.mo11678n();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("state", Integer.valueOf(n.f562a));
            linkedHashMap5.put("consume", Long.valueOf(n.f565d));
            linkedHashMap.put("phaseQuery", linkedHashMap2);
            linkedHashMap.put("phaseDLHlsList", linkedHashMap3);
            linkedHashMap.put("phaseHole", linkedHashMap4);
            linkedHashMap.put("phaseRequest", linkedHashMap5);
            linkedHashMap.put("state", Integer.valueOf(this.f578d.mo11680p()));
            linkedHashMap.put("totalConsume", Integer.valueOf(this.f578d.mo11681q()));
            linkedHashMap.put("startTime", Long.valueOf(this.f578d.mo11679o()));
            linkedHashMap.put("endTime", Long.valueOf(this.f578d.mo11674j()));
            linkedHashMap.put("timeStamp", Long.valueOf(new Date().getTime() / 1000));
            String replace = new JSONObject(linkedHashMap).toString().replace("\\/", "/");
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "uploadPreRequestReportItem--->" + replace);
            mo11686a(this.f578d.mo11605c(), replace);
            this.f578d = null;
        }
    }
}
