package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6495ay;
import com.umeng.analytics.pro.C6518bn;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C6678a;
import com.umeng.commonsdk.internal.C6679b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C6713d;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.C6740e;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.AbstractC6757d;
import com.umeng.commonsdk.statistics.internal.C6749a;
import com.umeng.commonsdk.statistics.internal.C6753c;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.statistics.proto.Response;
import java.io.File;

/* renamed from: com.umeng.commonsdk.statistics.c */
/* loaded from: classes.dex */
public class C6722c {

    /* renamed from: b */
    private static final int f27970b = 1;

    /* renamed from: c */
    private static final int f27971c = 2;

    /* renamed from: d */
    private static final int f27972d = 3;

    /* renamed from: o */
    private static final String f27973o = "thtstart";

    /* renamed from: p */
    private static final String f27974p = "gkvc";

    /* renamed from: q */
    private static final String f27975q = "ekvc";

    /* renamed from: a */
    String f27976a;

    /* renamed from: f */
    private C6753c f27978f;

    /* renamed from: g */
    private ImprintHandler f27979g;

    /* renamed from: h */
    private C6740e f27980h;

    /* renamed from: i */
    private ImprintHandler.C6735a f27981i;

    /* renamed from: k */
    private Defcon f27983k;

    /* renamed from: l */
    private long f27984l;

    /* renamed from: m */
    private int f27985m;

    /* renamed from: n */
    private int f27986n;

    /* renamed from: r */
    private Context f27987r;

    /* renamed from: e */
    private final int f27977e = 1;

    /* renamed from: j */
    private ABTest f27982j = null;

    public C6722c(Context context) {
        this.f27980h = null;
        this.f27981i = null;
        this.f27983k = null;
        this.f27984l = 0L;
        this.f27985m = 0;
        this.f27986n = 0;
        this.f27976a = null;
        this.f27987r = context;
        this.f27981i = ImprintHandler.getImprintService(context).m3065c();
        this.f27983k = Defcon.getService(this.f27987r);
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(this.f27987r);
        this.f27984l = sharedPreferences.getLong(f27973o, 0L);
        this.f27985m = sharedPreferences.getInt(f27974p, 0);
        this.f27986n = sharedPreferences.getInt(f27975q, 0);
        this.f27976a = UMEnvelopeBuild.imprintProperty(this.f27987r, "track_list", null);
        ImprintHandler imprintService = ImprintHandler.getImprintService(this.f27987r);
        this.f27979g = imprintService;
        imprintService.m3076a(new AbstractC6757d() { // from class: com.umeng.commonsdk.statistics.c.1
            {
                C6722c.this = this;
            }

            @Override // com.umeng.commonsdk.statistics.internal.AbstractC6757d
            public void onImprintChanged(ImprintHandler.C6735a c6735a) {
                C6722c.this.f27983k.onImprintChanged(c6735a);
                C6722c c6722c = C6722c.this;
                c6722c.f27976a = UMEnvelopeBuild.imprintProperty(c6722c.f27987r, "track_list", null);
            }
        });
        if (!UMConfigure.needSendZcfgEnv(this.f27987r)) {
            this.f27980h = C6740e.m3043a(this.f27987r);
        }
        C6753c c6753c = new C6753c(this.f27987r);
        this.f27978f = c6753c;
        c6753c.m3014a(StatTracer.getInstance(this.f27987r));
    }

    /* renamed from: a */
    private int m3172a(byte[] bArr) {
        Response response = new Response();
        try {
            new C6495ay(new C6518bn.C6519a()).m3851a(response, bArr);
            if (response.resp_code == 1) {
                this.f27979g.m3067b(response.getImprint());
                this.f27979g.m3063d();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f27987r, th);
        }
        return response.resp_code == 1 ? 2 : 3;
    }

    /* renamed from: a */
    public boolean m3173a(File file) {
        String str;
        if (file == null) {
            return false;
        }
        try {
            byte[] byteArray = UMFrUtils.toByteArray(file.getPath());
            if (byteArray == null) {
                return false;
            }
            String name = file.getName();
            if (TextUtils.isEmpty(name)) {
                return false;
            }
            C6749a m3024a = C6749a.m3024a(this.f27987r);
            m3024a.m3019d(name);
            boolean m3023a = m3024a.m3023a(name);
            boolean m3021b = m3024a.m3021b(name);
            boolean m3020c = m3024a.m3020c(name);
            String m3193d = C6713d.m3193d(name);
            byte[] m3011a = this.f27978f.m3011a(byteArray, m3023a, m3020c, !TextUtils.isEmpty(m3193d) ? C6713d.m3195c(m3193d) : m3020c ? UMServerURL.ZCFG_PATH : UMServerURL.PATH_ANALYTICS);
            int m3172a = m3011a == null ? 1 : m3172a(m3011a);
            if (UMConfigure.isDebugLog()) {
                if (m3020c && m3172a == 2) {
                    str = "Zero req: succeed.";
                } else if (m3021b && m3172a == 2) {
                    MLog.m3170d("本次启动数据: 发送成功!");
                    str = "Send instant data: succeed.";
                } else if (!m3023a || m3172a != 2) {
                    str = "Inner req: succeed.";
                } else {
                    MLog.m3170d("普通统计数据: 发送成功!");
                    str = "Send analytics data: succeed.";
                }
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, str);
            }
            if (m3172a == 2) {
                C6740e c6740e = this.f27980h;
                if (c6740e != null) {
                    c6740e.m3036e();
                }
                StatTracer.getInstance(this.f27987r).saveSate();
            } else if (m3172a == 3) {
                StatTracer.getInstance(this.f27987r).saveSate();
                if (m3020c) {
                    FieldManager.m3386a().m3385a(this.f27987r);
                    UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 零号报文应答内容报错!!! ，特殊处理!，继续正常流程。");
                    Context context = this.f27987r;
                    UMWorkDispatch.sendEvent(context, C6678a.f27855s, C6679b.m3320a(context).m3321a(), null);
                    return true;
                }
            }
            return m3172a == 2;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f27987r, th);
            return false;
        }
    }
}
