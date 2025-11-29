package f.c.j;

import android.text.TextUtils;
import anetwork.channel.statist.StatisticData;
import com.jg.bh.BH;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.RequestInfo;
import com.taobao.analysis.scene.SceneIdentifier;
import f.b.c.d;
import f.b.c.e;
import f.c.c.j;
import f.c.c.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MtopStatistics.java */
/* loaded from: classes.dex */
public class g implements Cloneable {
    private static volatile AtomicBoolean y0 = new AtomicBoolean(false);
    private long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;
    public long I;
    public long J;
    public long K;
    public long L;
    public long M;
    private String N;
    public mtopsdk.network.domain.a O;
    private a P;
    public String Q;
    public final String R;
    public int S;
    public int T;
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public boolean Z;

    /* renamed from: a  reason: collision with root package name */
    public boolean f11632a;
    public boolean a0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f11633b;
    private f.c.i.a b0;

    /* renamed from: c  reason: collision with root package name */
    public long f11634c;
    private m c0;

    /* renamed from: d  reason: collision with root package name */
    public long f11635d;
    public String d0;

    /* renamed from: e  reason: collision with root package name */
    public long f11636e;
    public String e0;

    /* renamed from: f  reason: collision with root package name */
    public long f11637f;
    @Deprecated
    public int f0;

    /* renamed from: g  reason: collision with root package name */
    public long f11638g;
    public String g0;

    /* renamed from: h  reason: collision with root package name */
    public long f11639h;
    public boolean h0;

    /* renamed from: i  reason: collision with root package name */
    public long f11640i;
    public boolean i0;

    /* renamed from: j  reason: collision with root package name */
    public long f11641j;
    public String j0;

    /* renamed from: k  reason: collision with root package name */
    public long f11642k;
    public boolean k0;
    public long l;
    public int l0;
    public long m;
    public long m0;
    public long n;
    public int n0;
    public long o;
    public long o0;
    public int p;
    public long p0;
    public long q;
    public long q0;
    public int r;
    public long r0;
    public long s;
    public long s0;
    public int t;
    public boolean t0;
    public String u;
    public boolean u0;
    public int v;
    public long v0;
    public String w;
    public long w0;
    public String x;
    public long x0;
    public long y;
    public long z;

    /* compiled from: MtopStatistics.java */
    /* loaded from: classes.dex */
    public class a implements Cloneable {

        /* renamed from: a  reason: collision with root package name */
        public long f11643a;

        /* renamed from: b  reason: collision with root package name */
        public long f11644b;

        /* renamed from: c  reason: collision with root package name */
        public long f11645c;

        /* renamed from: d  reason: collision with root package name */
        public long f11646d;
        @Deprecated

        /* renamed from: e  reason: collision with root package name */
        public long f11647e;

        /* renamed from: f  reason: collision with root package name */
        public long f11648f;
        @Deprecated

        /* renamed from: g  reason: collision with root package name */
        public long f11649g;

        /* renamed from: h  reason: collision with root package name */
        public long f11650h;

        /* renamed from: i  reason: collision with root package name */
        public long f11651i;

        /* renamed from: j  reason: collision with root package name */
        public long f11652j;

        /* renamed from: k  reason: collision with root package name */
        public long f11653k;
        public int l;

        /* synthetic */ a(g gVar, byte b2) {
            this(gVar);
        }

        public String a() {
            StringBuilder sb = new StringBuilder(32);
            sb.append("rbReqTime=");
            sb.append(this.f11646d);
            sb.append(",mtopReqTime=");
            sb.append(this.f11643a);
            sb.append(",mtopJsonParseTime=");
            sb.append(this.f11648f);
            sb.append(",toMainThTime=");
            sb.append(this.f11651i);
            sb.append(",mtopDispatchTime=");
            sb.append(this.f11652j);
            sb.append(",bizCallbackTime=");
            sb.append(this.f11653k);
            sb.append(",isCache=");
            sb.append(this.l);
            return sb.toString();
        }

        public Object clone() throws CloneNotSupportedException {
            return super.clone();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("rbReqTime=");
            sb.append(this.f11646d);
            sb.append(",mtopReqTime=");
            sb.append(this.f11643a);
            sb.append(",mtopJsonParseTime=");
            sb.append(this.f11648f);
            sb.append(",toMainThTime=");
            sb.append(this.f11651i);
            sb.append(",mtopDispatchTime=");
            sb.append(this.f11652j);
            sb.append(",bizCallbackTime=");
            sb.append(this.f11653k);
            sb.append(",isCache=");
            sb.append(this.l);
            sb.append(",beforeReqTime=");
            sb.append(this.f11644b);
            sb.append(",afterReqTime=");
            sb.append(this.f11645c);
            sb.append(",parseTime=");
            sb.append(this.f11650h);
            return sb.toString();
        }

        private a(g gVar) {
            this.l = 0;
        }
    }

    /* compiled from: MtopStatistics.java */
    /* loaded from: classes.dex */
    public interface b {
        public static final int BIZ_ERROR = 3;
        public static final int NETWORK_ERROR = 1;
        public static final int SUCCESS = 0;
        public static final int SYSTEM_ERROR = 2;

        /* compiled from: MtopStatistics.java */
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface a {
        }
    }

    public g(f.c.i.a aVar, m mVar) {
        this.f11632a = true;
        this.p = 0;
        this.v = 0;
        this.N = "";
        this.Q = "";
        this.a0 = true;
        this.j0 = "";
        this.k0 = false;
        this.n0 = 0;
        this.o0 = -1L;
        this.t0 = false;
        this.b0 = aVar;
        this.c0 = mVar;
        this.S = f.b.c.b.a();
        this.R = "MTOP" + this.S;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x050b A[Catch: all -> 0x06d4, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0563 A[Catch: all -> 0x06d4, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0574 A[Catch: all -> 0x06d4, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0636 A[Catch: all -> 0x06d4, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0639 A[Catch: all -> 0x06d4, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x06c7 A[Catch: all -> 0x06d4, TRY_LEAVE, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x033b A[Catch: all -> 0x06d4, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x036b A[Catch: all -> 0x06d4, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04b3 A[Catch: all -> 0x06d4, TryCatch #1 {all -> 0x06d4, blocks: (B:59:0x02f6, B:63:0x02fd, B:67:0x031e, B:71:0x032e, B:73:0x033b, B:77:0x034f, B:79:0x0367, B:81:0x036b, B:85:0x0385, B:87:0x03af, B:88:0x03c3, B:91:0x03d1, B:94:0x03e4, B:96:0x03ea, B:98:0x04b3, B:99:0x0507, B:101:0x050b, B:102:0x055f, B:104:0x0563, B:105:0x056c, B:107:0x0574, B:111:0x05d0, B:115:0x05e2, B:119:0x0603, B:121:0x060e, B:122:0x0618, B:124:0x061c, B:126:0x0620, B:127:0x0627, B:129:0x0636, B:130:0x0639, B:131:0x063f, B:133:0x06c7), top: B:148:0x02f6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l() {
        /*
            Method dump skipped, instructions count: 1791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f.c.j.g.l():void");
    }

    public long b() {
        return System.nanoTime() / 1000000;
    }

    public void c() {
        if (this.R != null) {
            e.b("mtopsdk", this.R, "[traceId:" + this.d0 + "] |MtopStatistics," + this.N);
        }
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void d() {
        if (this.R != null) {
            e.b("mtopsdk", this.R, "[traceId:" + this.d0 + "] |start");
        }
    }

    @Deprecated
    public StatisticData e() {
        if (this.O == null) {
            return null;
        }
        StatisticData statisticData = new StatisticData();
        mtopsdk.network.domain.a aVar = this.O;
        statisticData.isRequestSuccess = aVar.f12923b;
        statisticData.connectionType = aVar.f12922a;
        statisticData.oneWayTime_ANet = aVar.f12928g;
        statisticData.serverRT = aVar.l;
        statisticData.totalSize = aVar.n;
        return statisticData;
    }

    public mtopsdk.network.domain.a f() {
        return this.O;
    }

    public synchronized a g() {
        if (this.P == null) {
            this.P = new a(this, (byte) 0);
        }
        return this.P;
    }

    public String h() {
        if (this.P == null) {
            return this.N;
        }
        if ("".equals(this.N)) {
            return this.P.a();
        }
        return this.N + "," + this.P.a();
    }

    public long i() {
        return this.f11634c;
    }

    public String j() {
        if (!f.c.g.a.mIsFullTrackValid) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(SceneIdentifier.getStartType());
        sb.append(",");
        sb.append(SceneIdentifier.isUrlLaunch() ? BH.BH_TAG : "0");
        sb.append(",");
        sb.append(this.H);
        sb.append(",");
        sb.append(SceneIdentifier.getAppLaunchTime());
        sb.append(",");
        sb.append(SceneIdentifier.getDeviceLevel());
        return sb.toString();
    }

    public void k() {
        this.A = b();
        long j2 = this.A;
        long j3 = this.y;
        this.f11634c = j2 - j3;
        long j4 = this.z;
        long j5 = 0;
        this.f11636e = j4 > j3 ? j4 - j3 : 0L;
        long j6 = this.B;
        this.q = j6 > 0 ? j6 - this.y : 0L;
        this.s = this.D - this.C;
        if (this.F == 0) {
            this.F = b();
        }
        long j7 = this.F;
        this.f11635d = j7 - this.E;
        long j8 = this.G;
        if (j8 > j7) {
            j5 = j8 - j7;
        }
        this.f11640i = j5;
        this.f11637f = this.f11642k - this.z;
        long j9 = this.E;
        this.f11638g = j9 - this.l;
        this.f11639h = this.A - this.G;
        this.v0 = j9 - this.y;
        StringBuilder sb = new StringBuilder((int) e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
        sb.append("apiKey=");
        sb.append(this.Q);
        sb.append(",httpResponseStatus=");
        sb.append(this.t);
        sb.append(",retCode=");
        sb.append(this.u);
        sb.append(",retType=");
        sb.append(this.v);
        sb.append(",reqSource=");
        sb.append(this.T);
        sb.append(",mappingCode=");
        sb.append(this.w);
        sb.append(",isCbMain=");
        sb.append(this.a0);
        sb.append(",isReqMain=");
        sb.append(this.i0);
        sb.append(",isReqSync=");
        sb.append(this.h0);
        sb.append(",mtopTotalTime=");
        sb.append(this.f11634c);
        sb.append(",waitExecuteTime=");
        sb.append(this.f11636e);
        sb.append(",waitExecute2BuildParamTime=");
        sb.append(this.f11637f);
        sb.append(",buildParamsTime=");
        sb.append(this.f11641j);
        sb.append(",buildParams2NetworkTime=");
        sb.append(this.f11638g);
        sb.append(",networkTotalTime=");
        sb.append(this.f11635d);
        sb.append(",waitCallbackTime=");
        sb.append(this.f11640i);
        sb.append(",startCallBack2EndTime=");
        sb.append(this.f11639h);
        sb.append(",computeSignTime=");
        sb.append(this.m);
        sb.append(",computeMiniWuaTime=");
        sb.append(this.o);
        sb.append(",computeWuaTime=");
        sb.append(this.n);
        sb.append(",cacheSwitch=");
        sb.append(this.r);
        sb.append(",cacheHitType=");
        sb.append(this.p);
        sb.append(",cacheCostTime=");
        sb.append(this.q);
        sb.append(",cacheResponseParseTime=");
        sb.append(this.s);
        sb.append(",useSecurityAdapter=");
        sb.append(f.c.f.e.m().e());
        sb.append(",isPrefetch=");
        sb.append(this.t0);
        if (this.O != null) {
            sb.append(",");
            if (d.a(this.O.q)) {
                sb.append(this.O.a());
            } else {
                sb.append(this.O.q);
            }
        }
        this.N = sb.toString();
        if (this.f11632a && !this.f11633b) {
            if (f.b.c.b.c()) {
                d.a(new e(this));
            } else {
                l();
            }
        }
        e.d(this.U, this.V);
        if (e.a(e.a.InfoEnable)) {
            e.c("mtopsdk.MtopStatistics", this.R, toString());
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
        sb.append("MtopStatistics ");
        sb.append(hashCode());
        sb.append("[SumStat(ms)]:");
        sb.append(this.N);
        if (this.P != null) {
            sb.append(" [rbStatData]:");
            sb.append(this.P);
        }
        return sb.toString();
    }

    public void a(boolean z) {
        this.f11632a = z;
        if (this.f11632a && !this.f11633b) {
            if (f.b.c.b.c()) {
                d.a(new f(this));
            } else {
                l();
            }
        }
    }

    public void a() {
        int i2;
        if (f.c.g.a.mIsFullTrackValid) {
            c();
            try {
                RequestInfo requestInfo = new RequestInfo();
                requestInfo.url = this.e0;
                if (this.t == -8) {
                    i2 = 2;
                } else {
                    i2 = this.v == 0 ? 1 : 0;
                }
                requestInfo.ret = i2;
                requestInfo.bizId = !TextUtils.isEmpty(this.g0) ? this.g0 : String.valueOf(this.f0);
                requestInfo.bizReqStart = this.H;
                requestInfo.bizReqProcessStart = this.I;
                requestInfo.bizRspProcessStart = this.J;
                requestInfo.bizRspCbDispatch = this.K;
                requestInfo.bizRspCbStart = this.L;
                requestInfo.bizRspCbEnd = this.M;
                requestInfo.serverTraceId = this.W;
                requestInfo.isCbMain = this.a0;
                requestInfo.isReqMain = this.i0;
                requestInfo.isReqSync = this.h0;
                if (this.p == 1) {
                    requestInfo.protocolType = "cache";
                }
                if (g() != null) {
                    requestInfo.deserializeTime = g().f11648f;
                }
                FullTraceAnalysis.getInstance().commitRequest(this.d0, "mtop", requestInfo);
            } catch (Throwable unused) {
                e.b("mtopsdk", this.R, "FullTrack sdk version not compatible");
            }
        }
    }

    public g(f.c.i.a aVar, m mVar, j jVar) {
        this(aVar, mVar);
        if (jVar != null) {
            this.Y = jVar.S;
            this.X = f.b.c.b.c(jVar.T);
            this.Z = jVar.U;
        }
    }
}
