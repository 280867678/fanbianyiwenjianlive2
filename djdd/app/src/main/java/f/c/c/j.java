package f.c.c;

import android.os.Handler;
import f.c.d.a;
import f.c.d.d;
import f.c.d.g;
import f.c.f.e;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* compiled from: MtopNetworkProp.java */
/* loaded from: classes.dex */
public class j implements Serializable {
    public boolean A;
    public Map<String, String> B;
    @Deprecated
    public int E;
    public String F;
    public String H;
    public String I;
    public String K;
    public String L;
    public String M;
    public int N;
    public int O;
    public boolean P;
    public Handler Q;
    public String S;
    public String T;
    public boolean U;
    public boolean V;

    /* renamed from: c  reason: collision with root package name */
    public String f11495c;

    /* renamed from: d  reason: collision with root package name */
    public String f11496d;

    /* renamed from: e  reason: collision with root package name */
    public String f11497e;

    /* renamed from: f  reason: collision with root package name */
    public String f11498f;

    /* renamed from: i  reason: collision with root package name */
    public Map<String, String> f11501i;

    /* renamed from: k  reason: collision with root package name */
    public String f11503k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public a x;
    public String z;

    /* renamed from: a  reason: collision with root package name */
    public f.c.d.j f11493a = f.c.d.j.HTTPSECURE;

    /* renamed from: b  reason: collision with root package name */
    public g f11494b = g.GET;

    /* renamed from: g  reason: collision with root package name */
    public boolean f11499g = true;

    /* renamed from: h  reason: collision with root package name */
    public int f11500h = 1;

    /* renamed from: j  reason: collision with root package name */
    public boolean f11502j = false;
    public boolean r = false;
    public boolean s = false;
    public boolean t = false;
    public List<String> u = null;
    public int v = -1;
    public boolean w = false;
    public String y = "DEFAULT_AUTH";
    public int C = 10000;
    public int D = 15000;
    public d G = d.ONLINE;
    public String J = "DEFAULT";
    public Object R = null;
    public Map<String, String> W = null;

    @Deprecated
    public void a(f.c.d.j jVar) {
        if (jVar != null) {
            this.f11493a = jVar;
        }
    }

    @Deprecated
    public f.c.d.j b() {
        if (!e.m().i()) {
            return f.c.d.j.HTTP;
        }
        return this.f11493a;
    }

    @Deprecated
    public Map<String, String> c() {
        return this.f11501i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("MtopNetworkProp [ protocol=");
        sb.append(this.f11493a);
        sb.append(", method=");
        sb.append(this.f11494b);
        sb.append(", envMode=");
        sb.append(this.G);
        sb.append(", autoRedirect=");
        sb.append(this.f11499g);
        sb.append(", retryTimes=");
        sb.append(this.f11500h);
        sb.append(", requestHeaders=");
        sb.append(this.f11501i);
        sb.append(", timeCalibrated=");
        sb.append(this.f11502j);
        sb.append(", ttid=");
        sb.append(this.f11503k);
        sb.append(", useCache=");
        sb.append(this.r);
        sb.append(", forceRefreshCache=");
        sb.append(this.s);
        sb.append(", cacheKeyBlackList=");
        sb.append(this.u);
        if (this.x != null) {
            sb.append(", apiType=");
            sb.append(this.x.a());
            sb.append(", openAppKey=");
            sb.append(this.y);
            sb.append(", accessToken=");
            sb.append(this.z);
        }
        sb.append(", queryParameterMap=");
        sb.append(this.B);
        sb.append(", connTimeout=");
        sb.append(this.C);
        sb.append(", socketTimeout=");
        sb.append(this.D);
        sb.append(", bizId=");
        sb.append(this.F);
        sb.append(", reqBizExt=");
        sb.append(this.H);
        sb.append(", reqUserId=");
        sb.append(this.I);
        sb.append(", reqAppKey=");
        sb.append(this.K);
        sb.append(", authCode=");
        sb.append(this.L);
        sb.append(", clientTraceId =");
        sb.append(this.M);
        sb.append(", netParam=");
        sb.append(this.N);
        sb.append(", reqSource=");
        sb.append(this.O);
        sb.append("]");
        return sb.toString();
    }

    @Deprecated
    public g a() {
        return this.f11494b;
    }

    @Deprecated
    public void a(g gVar) {
        if (gVar != null) {
            this.f11494b = gVar;
        }
    }

    @Deprecated
    public void a(Map<String, String> map) {
        this.f11501i = map;
    }
}
