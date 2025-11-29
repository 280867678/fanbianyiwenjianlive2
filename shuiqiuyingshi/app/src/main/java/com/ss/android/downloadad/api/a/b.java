package com.ss.android.downloadad.api.a;

import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.addownload.j;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: NativeDownloadModel.java */
/* loaded from: classes6.dex */
public class b implements a {
    private long A;
    private long B;
    private long C;
    private int D;
    private int E;
    private String F;
    private boolean G;
    private String H;
    private boolean I;
    private boolean J;
    private boolean K;
    private String L;
    private String M;
    private boolean N;
    private boolean O;
    private int P;
    private int Q;
    private long R;
    private long S;
    private boolean T;
    private boolean U;
    private String V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private long Z;

    /* renamed from: a  reason: collision with root package name */
    protected boolean f4141a;
    private transient boolean aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private boolean ae;
    private boolean af;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f4142b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    private long e;
    private long f;
    private String g;
    private int h;
    private String i;
    private String j;
    private String k;
    private String l;
    private int m;
    private int n;
    private int o;
    private int p;
    private String q;
    private String r;
    private String s;
    private boolean t;
    private long u;
    private JSONObject v;
    private int w;
    private boolean x;
    private int y;
    private int z;

    @Override // com.ss.android.downloadad.api.a.a
    public JSONObject k() {
        return null;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public List<String> n() {
        return null;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public Object o() {
        return null;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public JSONObject p() {
        return null;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public JSONObject r() {
        return null;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public int t() {
        return -1;
    }

    private b() {
        this.h = 1;
        this.t = true;
        this.x = false;
        this.y = 0;
        this.z = 0;
        this.G = false;
        this.I = false;
        this.J = true;
        this.K = true;
        this.f4141a = true;
        this.f4142b = true;
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.Q = 1;
        this.T = true;
        this.Z = -1L;
    }

    public b(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        this(downloadModel, downloadEventConfig, downloadController, 0);
    }

    public b(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, int i) {
        this.h = 1;
        this.t = true;
        this.x = false;
        this.y = 0;
        this.z = 0;
        this.G = false;
        this.I = false;
        this.J = true;
        this.K = true;
        this.f4141a = true;
        this.f4142b = true;
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.Q = 1;
        this.T = true;
        this.Z = -1L;
        this.e = downloadModel.getId();
        this.f = downloadModel.getExtraValue();
        this.g = downloadModel.getLogExtra();
        this.i = downloadModel.getPackageName();
        this.v = downloadModel.getExtra();
        this.t = downloadModel.isAd();
        this.p = downloadModel.getVersionCode();
        this.q = downloadModel.getVersionName();
        this.j = downloadModel.getDownloadUrl();
        if (downloadModel.getDeepLink() != null) {
            this.k = downloadModel.getDeepLink().getOpenUrl();
            this.l = downloadModel.getDeepLink().getWebUrl();
        }
        this.m = downloadModel.getModelType();
        this.r = downloadModel.getName();
        this.s = downloadModel.getAppIcon();
        this.H = downloadModel.getMimeType();
        this.L = downloadEventConfig.getClickButtonTag();
        this.M = downloadEventConfig.getRefer();
        this.N = downloadEventConfig.isEnableV3Event();
        this.x = downloadController.isEnableBackDialog();
        this.n = downloadController.getLinkMode();
        this.o = downloadController.getDownloadMode();
        this.T = downloadController.enableShowComplianceDialog();
        this.U = downloadController.isAutoDownloadOnCardShow();
        this.J = downloadController.enableNewActivity();
        this.f4141a = downloadController.enableAH();
        this.f4142b = downloadController.enableAM();
        this.w = i;
        long currentTimeMillis = System.currentTimeMillis();
        this.u = currentTimeMillis;
        this.A = currentTimeMillis;
        this.I = downloadModel.shouldDownloadWithPatchApply();
    }

    public int x() {
        return this.y;
    }

    public void a(int i) {
        this.y = i;
    }

    public synchronized void y() {
        this.y++;
    }

    public int z() {
        return this.z;
    }

    public void b(int i) {
        this.z = i;
    }

    public synchronized void A() {
        this.z++;
    }

    public long B() {
        long j = this.A;
        return j == 0 ? this.u : j;
    }

    public void a(long j) {
        this.A = j;
    }

    public long C() {
        return this.B;
    }

    public void b(long j) {
        this.B = j;
    }

    public void c(long j) {
        this.C = j;
    }

    public int D() {
        return this.D;
    }

    public void c(int i) {
        this.D = i;
    }

    public int E() {
        return this.E;
    }

    public void d(int i) {
        this.E = i;
    }

    public String F() {
        return this.F;
    }

    public void a(String str) {
        this.F = str;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public long b() {
        return this.e;
    }

    public void d(long j) {
        this.e = j;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public long l() {
        return this.f;
    }

    public void e(long j) {
        this.f = j;
    }

    public int G() {
        return this.h;
    }

    public void e(int i) {
        this.h = i;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String e() {
        return this.i;
    }

    public void b(String str) {
        this.i = str;
    }

    public long H() {
        return this.u;
    }

    public void f(long j) {
        if (j > 0) {
            this.u = j;
        }
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String d() {
        return this.g;
    }

    public void c(String str) {
        this.g = str;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public boolean c() {
        return this.t;
    }

    public void a(boolean z) {
        this.t = z;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public JSONObject g() {
        return this.v;
    }

    public void a(JSONObject jSONObject) {
        this.v = jSONObject;
    }

    public void f(int i) {
        this.p = i;
    }

    public void d(String str) {
        this.q = str;
    }

    public int I() {
        return this.p;
    }

    public String J() {
        return this.q;
    }

    public void g(int i) {
        this.w = i;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public int s() {
        return this.w;
    }

    public void b(boolean z) {
        this.N = z;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public boolean m() {
        return this.N;
    }

    public void h(int i) {
        this.P = i;
    }

    public int K() {
        return this.P;
    }

    public void i(int i) {
        this.Q = i;
    }

    public void e(String str) {
        this.l = str;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public int h() {
        return this.Q;
    }

    public void c(boolean z) {
        this.x = z;
    }

    public boolean L() {
        return this.x;
    }

    public void f(String str) {
        this.L = str;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String j() {
        return this.L;
    }

    public void g(String str) {
        this.M = str;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String i() {
        return this.M;
    }

    public void h(String str) {
        this.j = str;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String a() {
        return this.j;
    }

    public void i(String str) {
        this.k = str;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public String f() {
        return this.k;
    }

    public void g(long j) {
        this.Z = j;
    }

    public long M() {
        return this.Z;
    }

    public void j(String str) {
        this.r = str;
    }

    public String N() {
        return this.r;
    }

    public void k(String str) {
        this.s = str;
    }

    public void j(int i) {
        this.n = i;
    }

    public int O() {
        return this.n;
    }

    public void k(int i) {
        this.o = i;
    }

    public void l(int i) {
        this.m = i;
    }

    public void d(boolean z) {
        this.W = z;
    }

    public String P() {
        return this.V;
    }

    public void l(String str) {
        this.V = str;
    }

    public boolean Q() {
        return this.X;
    }

    public void e(boolean z) {
        this.X = z;
    }

    public boolean R() {
        return this.O;
    }

    public void f(boolean z) {
        this.O = z;
    }

    public boolean S() {
        return this.Y;
    }

    public void g(boolean z) {
        this.Y = z;
    }

    public long T() {
        return this.R;
    }

    public void h(long j) {
        this.R = j;
    }

    public long U() {
        return this.S;
    }

    public void i(long j) {
        this.S = j;
    }

    public boolean V() {
        return this.G;
    }

    public void h(boolean z) {
        this.G = z;
    }

    public String W() {
        return this.H;
    }

    public void m(String str) {
        this.H = str;
    }

    public boolean X() {
        return this.I;
    }

    public void i(boolean z) {
        this.I = z;
    }

    public boolean Y() {
        return this.aa;
    }

    public void j(boolean z) {
        this.aa = z;
    }

    public boolean Z() {
        return this.ab;
    }

    public void k(boolean z) {
        this.ab = z;
    }

    public boolean aa() {
        return this.ad;
    }

    public void l(boolean z) {
        this.ad = z;
    }

    public boolean ab() {
        return this.ac;
    }

    public void m(boolean z) {
        this.ac = z;
    }

    public boolean ac() {
        return this.ae;
    }

    public void n(boolean z) {
        this.ae = z;
    }

    public boolean ad() {
        return this.af;
    }

    public void o(boolean z) {
        this.af = z;
    }

    public void p(boolean z) {
        this.T = z;
    }

    public void q(boolean z) {
        this.U = z;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public boolean q() {
        return this.J;
    }

    public void r(boolean z) {
        this.J = z;
    }

    public void s(boolean z) {
        this.K = z;
    }

    public void t(boolean z) {
        this.f4141a = z;
    }

    public void u(boolean z) {
        this.f4142b = z;
    }

    public JSONObject ae() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mId", this.e);
            jSONObject.put("mExtValue", this.f);
            jSONObject.put("mLogExtra", this.g);
            jSONObject.put("mDownloadStatus", this.h);
            jSONObject.put("mPackageName", this.i);
            jSONObject.put("mIsAd", this.t);
            jSONObject.put("mTimeStamp", this.u);
            jSONObject.put("mExtras", this.v);
            jSONObject.put("mVersionCode", this.p);
            jSONObject.put("mVersionName", this.q);
            jSONObject.put("mDownloadId", this.w);
            jSONObject.put("mIsV3Event", this.N);
            jSONObject.put("mScene", this.P);
            jSONObject.put("mEventTag", this.L);
            jSONObject.put("mEventRefer", this.M);
            jSONObject.put("mDownloadUrl", this.j);
            jSONObject.put("mEnableBackDialog", this.x);
            jSONObject.put("hasSendInstallFinish", this.c.get());
            jSONObject.put("hasSendDownloadFailedFinally", this.d.get());
            jSONObject.put("mLastFailedErrCode", this.E);
            jSONObject.put("mLastFailedErrMsg", this.F);
            jSONObject.put("mOpenUrl", this.k);
            jSONObject.put("mLinkMode", this.n);
            jSONObject.put("mDownloadMode", this.o);
            jSONObject.put("mModelType", this.m);
            jSONObject.put("mAppName", this.r);
            jSONObject.put("mAppIcon", this.s);
            jSONObject.put("mDownloadFailedTimes", this.y);
            long j = this.A;
            if (j == 0) {
                j = this.u;
            }
            jSONObject.put("mRecentDownloadResumeTime", j);
            jSONObject.put("mClickPauseTimes", this.z);
            jSONObject.put("mJumpInstallTime", this.B);
            jSONObject.put("mCancelInstallTime", this.C);
            jSONObject.put("mLastFailedResumeCount", this.D);
            jSONObject.put("mIsUpdateDownload", this.G);
            jSONObject.put("mOriginMimeType", this.H);
            jSONObject.put("mIsPatchApplyHandled", this.I);
            jSONObject.put("downloadFinishReason", this.V);
            jSONObject.put("clickDownloadTime", this.R);
            jSONObject.put("clickDownloadSize", this.S);
            jSONObject.put("installAfterCleanSpace", this.O);
            jSONObject.put("funnelType", this.Q);
            jSONObject.put("webUrl", this.l);
            jSONObject.put("enableShowComplianceDialog", this.T);
            jSONObject.put("isAutoDownloadOnCardShow", this.U);
            int i = 1;
            jSONObject.put("enable_new_activity", this.J ? 1 : 0);
            jSONObject.put("enable_pause", this.K ? 1 : 0);
            jSONObject.put("enable_ah", this.f4141a ? 1 : 0);
            if (!this.f4142b) {
                i = 0;
            }
            jSONObject.put("enable_am", i);
        } catch (Exception e) {
            j.s().a(e, "NativeDownloadModel toJson");
        }
        return jSONObject;
    }

    public static b b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        try {
            bVar.d(com.ss.android.download.api.c.b.a(jSONObject, "mId"));
            bVar.e(com.ss.android.download.api.c.b.a(jSONObject, "mExtValue"));
            bVar.c(jSONObject.optString("mLogExtra"));
            bVar.e(jSONObject.optInt("mDownloadStatus"));
            bVar.b(jSONObject.optString("mPackageName"));
            boolean z = true;
            bVar.a(jSONObject.optBoolean("mIsAd", true));
            bVar.f(com.ss.android.download.api.c.b.a(jSONObject, "mTimeStamp"));
            bVar.f(jSONObject.optInt("mVersionCode"));
            bVar.d(jSONObject.optString("mVersionName"));
            bVar.g(jSONObject.optInt("mDownloadId"));
            bVar.b(jSONObject.optBoolean("mIsV3Event"));
            bVar.h(jSONObject.optInt("mScene"));
            bVar.f(jSONObject.optString("mEventTag"));
            bVar.g(jSONObject.optString("mEventRefer"));
            bVar.h(jSONObject.optString("mDownloadUrl"));
            bVar.c(jSONObject.optBoolean("mEnableBackDialog"));
            bVar.c.set(jSONObject.optBoolean("hasSendInstallFinish"));
            bVar.d.set(jSONObject.optBoolean("hasSendDownloadFailedFinally"));
            bVar.d(jSONObject.optInt("mLastFailedErrCode"));
            bVar.a(jSONObject.optString("mLastFailedErrMsg"));
            bVar.i(jSONObject.optString("mOpenUrl"));
            bVar.j(jSONObject.optInt("mLinkMode"));
            bVar.k(jSONObject.optInt("mDownloadMode"));
            bVar.l(jSONObject.optInt("mModelType"));
            bVar.j(jSONObject.optString("mAppName"));
            bVar.k(jSONObject.optString("mAppIcon"));
            bVar.a(jSONObject.optInt("mDownloadFailedTimes", 0));
            bVar.a(com.ss.android.download.api.c.b.a(jSONObject, "mRecentDownloadResumeTime"));
            bVar.b(jSONObject.optInt("mClickPauseTimes"));
            bVar.b(com.ss.android.download.api.c.b.a(jSONObject, "mJumpInstallTime"));
            bVar.c(com.ss.android.download.api.c.b.a(jSONObject, "mCancelInstallTime"));
            bVar.c(jSONObject.optInt("mLastFailedResumeCount"));
            bVar.l(jSONObject.optString("downloadFinishReason"));
            bVar.i(jSONObject.optLong("clickDownloadSize"));
            bVar.h(jSONObject.optLong("clickDownloadTime"));
            bVar.h(jSONObject.optBoolean("mIsUpdateDownload"));
            bVar.m(jSONObject.optString("mOriginMimeType"));
            bVar.i(jSONObject.optBoolean("mIsPatchApplyHandled"));
            bVar.f(jSONObject.optBoolean("installAfterCleanSpace"));
            bVar.i(jSONObject.optInt("funnelType", 1));
            bVar.e(jSONObject.optString("webUrl"));
            bVar.p(jSONObject.optBoolean("enableShowComplianceDialog", true));
            bVar.q(jSONObject.optBoolean("isAutoDownloadOnCardShow"));
            bVar.r(jSONObject.optInt("enable_new_activity", 1) == 1);
            bVar.s(jSONObject.optInt("enable_pause", 1) == 1);
            bVar.t(jSONObject.optInt("enable_ah", 1) == 1);
            if (jSONObject.optInt("enable_am", 1) != 1) {
                z = false;
            }
            bVar.u(z);
            bVar.a(jSONObject.optJSONObject("mExtras"));
        } catch (Exception e) {
            j.s().a(e, "NativeDownloadModel fromJson");
        }
        return bVar;
    }

    @Override // com.ss.android.downloadad.api.a.a
    public DownloadModel u() {
        return af();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public DownloadEventConfig v() {
        return ag();
    }

    @Override // com.ss.android.downloadad.api.a.a
    public DownloadController w() {
        return ah();
    }

    public AdDownloadModel af() {
        return new AdDownloadModel.Builder().setAdId(this.e).setExtraValue(this.f).setLogExtra(this.g).setPackageName(this.i).setExtra(this.v).setIsAd(this.t).setVersionCode(this.p).setVersionName(this.q).setDownloadUrl(this.j).setModelType(this.m).setMimeType(this.H).setAppName(this.r).setAppIcon(this.s).setDeepLink(new DeepLink(this.k, this.l, null)).build();
    }

    public AdDownloadEventConfig ag() {
        return new AdDownloadEventConfig.Builder().setClickButtonTag(this.L).setRefer(this.M).setIsEnableV3Event(this.N).build();
    }

    public AdDownloadController ah() {
        return new AdDownloadController.Builder().setIsEnableBackDialog(this.x).setLinkMode(this.n).setDownloadMode(this.o).setEnableShowComplianceDialog(this.T).setEnableAH(this.f4141a).setEnableAM(this.f4142b).build();
    }
}
