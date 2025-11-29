package b.c.a.d;

import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public String f190a;
    public String e = null;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;

    /* renamed from: b  reason: collision with root package name */
    public d f191b = new d();
    public Map<String, f> c = new HashMap();
    public h d = new h();

    public f a(String str) {
        return this.c.get(str);
    }

    public void a() {
        for (Map.Entry<String, f> entry : this.c.entrySet()) {
            f value = entry.getValue();
            long currentTimeMillis = System.currentTimeMillis();
            if (value.j() == 1 && currentTimeMillis - value.n() > 5000 && value.o() != 1) {
                value.b(1);
                value.d(currentTimeMillis / 1000);
                value.a(3);
                d(entry.getKey());
            }
        }
    }

    public void a(int i) {
        this.f191b.b(i);
    }

    public void a(int i, String str) {
        String str2 = this.f190a;
        if (str2 != null && str2.length() != 0) {
            String a2 = c.a().a(this.f190a);
            if (a2 == null) {
                l.a().a(this.f190a, i, str);
            } else {
                l.a().a(this.f190a, i, str, a2);
            }
        }
    }

    public void a(long j) {
        if (this.f191b.l() == 0) {
            d dVar = this.f191b;
            dVar.e(dVar.v() + j);
            this.g = (int) (this.g + j);
            return;
        }
        d dVar2 = this.f191b;
        dVar2.a(dVar2.j() + j);
        this.h = (int) (this.h + j);
    }

    public void a(String str, long j) {
        f fVar = this.c.get(str);
        if (fVar != null && fVar.j() == 1) {
            fVar.b(0);
            fVar.d(j / 1000);
            fVar.a(2);
            fVar.b(j);
            fVar.a(j - fVar.n());
            d(str);
        }
    }

    public void a(String str, f fVar) {
        this.c.put(str, fVar);
    }

    public void b() {
        if (System.currentTimeMillis() - this.f191b.y() > 300000) {
            i();
        }
        a();
    }

    public void b(int i) {
        this.f191b.f(System.currentTimeMillis());
        this.f191b.f(0);
        d dVar = this.f191b;
        dVar.d(dVar.p() + 1);
        this.f191b.e(i);
        i();
    }

    public void b(long j) {
        d dVar = this.f191b;
        dVar.d(dVar.t() + j);
        this.f = (int) (this.f + j);
    }

    public void b(String str) {
        String str2 = this.e;
        if (!(str2 == null || str2.length() == 0)) {
            this.f191b.s().add(this.e);
            if (this.f191b.s().size() > 10) {
                this.f191b.s().remove(0);
            }
        }
        this.e = str;
    }

    public void b(String str, long j) {
        f fVar = this.c.get(str);
        if (fVar != null && fVar.j() != 1) {
            fVar.a(1);
            fVar.c(j);
        }
    }

    public void c() {
        this.c.clear();
    }

    public void c(String str) {
        this.f190a = str;
    }

    public void d() {
        d dVar = this.f191b;
        dVar.a(dVar.k() + 1);
    }

    public void d(String str) {
        String f;
        f fVar = this.c.get(str);
        if (fVar != null && (f = fVar.f()) != null && f.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, fVar.i());
            linkedHashMap.put("msgId", Integer.valueOf(fVar.c()));
            linkedHashMap.put("taskId", fVar.f());
            linkedHashMap.put("chanId", fVar.a());
            linkedHashMap.put("domain", fVar.b());
            linkedHashMap.put("uri", fVar.g());
            linkedHashMap.put("urlName", fVar.h());
            linkedHashMap.put("SDKType", Integer.valueOf(fVar.d()));
            linkedHashMap.put("SDKVersion", fVar.e());
            linkedHashMap.put("nodeId", fVar.l());
            linkedHashMap.put("nodeInfo", fVar.m());
            linkedHashMap.put("state", Integer.valueOf(fVar.o()));
            linkedHashMap.put("consume", Long.valueOf(fVar.k()));
            linkedHashMap.put("timeStamp", Long.valueOf(new Date().getTime() / 1000));
            String replace = new JSONObject(linkedHashMap).toString().replace("\\/", "/");
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "uploadP2PConnReportItem--->" + replace);
            a(fVar.c(), replace);
        }
    }

    public void e() {
        d dVar = this.f191b;
        dVar.g(dVar.u() + 1);
    }

    public d f() {
        return this.f191b;
    }

    public h g() {
        return this.d;
    }

    public void h() {
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "FlowData: " + this.f + ConstantUtils.PLACEHOLDER_STR_ONE + this.g + ConstantUtils.PLACEHOLDER_STR_ONE + this.h + ConstantUtils.PLACEHOLDER_STR_ONE + this.i);
    }

    public void i() {
        String f = this.f191b.f();
        if (f != null && f.length() != 0) {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.f191b.y() != 0 && currentTimeMillis - this.f191b.y() > 360000) {
                currentTimeMillis = this.f191b.y() + 360000;
            }
            this.f191b.b(currentTimeMillis);
            this.f191b.c(currentTimeMillis);
            this.f191b.h(l.a().c());
            this.f191b.a(l.a().b());
            if (this.e != null) {
                this.f191b.s().add(this.e);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, this.f191b.i());
            linkedHashMap.put("msgId", Integer.valueOf(this.f191b.c()));
            linkedHashMap.put("taskId", f);
            linkedHashMap.put("chanId", this.f191b.a());
            linkedHashMap.put("domain", this.f191b.b());
            linkedHashMap.put("uri", this.f191b.g());
            linkedHashMap.put("urlName", this.f191b.h());
            linkedHashMap.put("SDKType", Integer.valueOf(this.f191b.d()));
            linkedHashMap.put("SDKVersion", this.f191b.e());
            linkedHashMap.put("pureCDNFlow", Long.valueOf(this.f191b.v()));
            linkedHashMap.put("CDNFlow", Long.valueOf(this.f191b.j()));
            linkedHashMap.put("P2PFlow", Long.valueOf(this.f191b.t()));
            linkedHashMap.put("nodeList", this.f191b.s());
            linkedHashMap.put("P2PSwitchCount", Integer.valueOf(this.f191b.u()));
            linkedHashMap.put("CDNSwitchCount", Integer.valueOf(this.f191b.k()));
            linkedHashMap.put("SDKIPList", this.f191b.w());
            linkedHashMap.put("SDKNetType", Integer.valueOf(this.f191b.x()));
            linkedHashMap.put("curAccelState", Integer.valueOf(this.f191b.m()));
            linkedHashMap.put("curTimeStamp", Long.valueOf(this.f191b.n() / 1000));
            linkedHashMap.put("startTimeStamp", Long.valueOf(this.f191b.y() / 1000));
            linkedHashMap.put("endTimeStamp", Long.valueOf(this.f191b.o() / 1000));
            linkedHashMap.put("exceptionCount", Integer.valueOf(this.f191b.p()));
            linkedHashMap.put("exceptionType", Integer.valueOf(this.f191b.r()));
            linkedHashMap.put("exceptionStatus", Integer.valueOf(this.f191b.q()));
            String replace = new JSONObject(linkedHashMap).toString().replace("\\/", "/");
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "uploadFlowReportItem--->" + replace);
            a(this.f191b.c(), replace);
            this.i = this.i + 1;
            this.f191b.z();
        }
    }

    public void j() {
        String f;
        h hVar = this.d;
        if (hVar != null && (f = hVar.f()) != null && f.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, this.d.i());
            linkedHashMap.put("msgId", Integer.valueOf(this.d.c()));
            linkedHashMap.put("taskId", this.d.f());
            linkedHashMap.put("chanId", this.d.a());
            linkedHashMap.put("domain", this.d.b());
            linkedHashMap.put("uri", this.d.g());
            linkedHashMap.put("urlName", this.d.h());
            linkedHashMap.put("SDKType", Integer.valueOf(this.d.d()));
            linkedHashMap.put("SDKVersion", this.d.e());
            g m = this.d.m();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("state", Integer.valueOf(m.f188a));
            linkedHashMap2.put("consume", Long.valueOf(m.d));
            g k = this.d.k();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("state", Integer.valueOf(k.f188a));
            linkedHashMap3.put("consume", Long.valueOf(k.d));
            g l = this.d.l();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("state", Integer.valueOf(l.f188a));
            linkedHashMap4.put("consume", Long.valueOf(l.d));
            g n = this.d.n();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("state", Integer.valueOf(n.f188a));
            linkedHashMap5.put("consume", Long.valueOf(n.d));
            linkedHashMap.put("phaseQuery", linkedHashMap2);
            linkedHashMap.put("phaseDLHlsList", linkedHashMap3);
            linkedHashMap.put("phaseHole", linkedHashMap4);
            linkedHashMap.put("phaseRequest", linkedHashMap5);
            linkedHashMap.put("state", Integer.valueOf(this.d.p()));
            linkedHashMap.put("totalConsume", Integer.valueOf(this.d.q()));
            linkedHashMap.put("startTime", Long.valueOf(this.d.o()));
            linkedHashMap.put("endTime", Long.valueOf(this.d.j()));
            linkedHashMap.put("timeStamp", Long.valueOf(new Date().getTime() / 1000));
            String replace = new JSONObject(linkedHashMap).toString().replace("\\/", "/");
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "uploadPreRequestReportItem--->" + replace);
            a(this.d.c(), replace);
            this.d = null;
        }
    }
}
