package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6837ay;
import com.umeng.analytics.pro.C6860bn;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C7020a;
import com.umeng.commonsdk.internal.C7021b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C7055d;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.C7082e;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.AbstractC7099d;
import com.umeng.commonsdk.statistics.internal.C7091a;
import com.umeng.commonsdk.statistics.internal.C7095c;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.statistics.proto.Response;
import java.io.File;

/* renamed from: com.umeng.commonsdk.statistics.c */
/* loaded from: classes2.dex */
public class C7064c {

    /* renamed from: b */
    private static final int f28728b = 1;

    /* renamed from: c */
    private static final int f28729c = 2;

    /* renamed from: d */
    private static final int f28730d = 3;

    /* renamed from: o */
    private static final String f28731o = "thtstart";

    /* renamed from: p */
    private static final String f28732p = "gkvc";

    /* renamed from: q */
    private static final String f28733q = "ekvc";

    /* renamed from: a */
    String f28734a;

    /* renamed from: f */
    private C7095c f28736f;

    /* renamed from: g */
    private ImprintHandler f28737g;

    /* renamed from: h */
    private C7082e f28738h;

    /* renamed from: i */
    private ImprintHandler.C7077a f28739i;

    /* renamed from: k */
    private Defcon f28741k;

    /* renamed from: l */
    private long f28742l;

    /* renamed from: m */
    private int f28743m;

    /* renamed from: n */
    private int f28744n;

    /* renamed from: r */
    private Context f28745r;

    /* renamed from: e */
    private final int f28735e = 1;

    /* renamed from: j */
    private ABTest f28740j = null;

    public C7064c(Context context) {
        this.f28738h = null;
        this.f28739i = null;
        this.f28741k = null;
        this.f28742l = 0L;
        this.f28743m = 0;
        this.f28744n = 0;
        this.f28734a = null;
        this.f28745r = context;
        this.f28739i = ImprintHandler.getImprintService(context).m3194c();
        this.f28741k = Defcon.getService(this.f28745r);
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(this.f28745r);
        this.f28742l = sharedPreferences.getLong(f28731o, 0L);
        this.f28743m = sharedPreferences.getInt(f28732p, 0);
        this.f28744n = sharedPreferences.getInt(f28733q, 0);
        this.f28734a = UMEnvelopeBuild.imprintProperty(this.f28745r, "track_list", null);
        ImprintHandler imprintService = ImprintHandler.getImprintService(this.f28745r);
        this.f28737g = imprintService;
        imprintService.m3205a(new AbstractC7099d() { // from class: com.umeng.commonsdk.statistics.c.1
            {
                C7064c.this = this;
            }

            @Override // com.umeng.commonsdk.statistics.internal.AbstractC7099d
            public void onImprintChanged(ImprintHandler.C7077a c7077a) {
                C7064c.this.f28741k.onImprintChanged(c7077a);
                C7064c c7064c = C7064c.this;
                c7064c.f28734a = UMEnvelopeBuild.imprintProperty(c7064c.f28745r, "track_list", null);
            }
        });
        if (!UMConfigure.needSendZcfgEnv(this.f28745r)) {
            this.f28738h = C7082e.m3172a(this.f28745r);
        }
        C7095c c7095c = new C7095c(this.f28745r);
        this.f28736f = c7095c;
        c7095c.m3143a(StatTracer.getInstance(this.f28745r));
    }

    /* renamed from: a */
    private int m3301a(byte[] bArr) {
        Response response = new Response();
        try {
            new C6837ay(new C6860bn.C6861a()).m3980a(response, bArr);
            if (response.resp_code == 1) {
                this.f28737g.m3196b(response.getImprint());
                this.f28737g.m3192d();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f28745r, th);
        }
        return response.resp_code == 1 ? 2 : 3;
    }

    /* renamed from: a */
    public boolean m3302a(File file) {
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
            C7091a m3153a = C7091a.m3153a(this.f28745r);
            m3153a.m3148d(name);
            boolean m3152a = m3153a.m3152a(name);
            boolean m3150b = m3153a.m3150b(name);
            boolean m3149c = m3153a.m3149c(name);
            String m3322d = C7055d.m3322d(name);
            byte[] m3140a = this.f28736f.m3140a(byteArray, m3152a, m3149c, !TextUtils.isEmpty(m3322d) ? C7055d.m3324c(m3322d) : m3149c ? UMServerURL.ZCFG_PATH : UMServerURL.PATH_ANALYTICS);
            int m3301a = m3140a == null ? 1 : m3301a(m3140a);
            if (UMConfigure.isDebugLog()) {
                if (m3149c && m3301a == 2) {
                    str = "Zero req: succeed.";
                } else if (m3150b && m3301a == 2) {
                    MLog.m3299d("本次启动数据: 发送成功!");
                    str = "Send instant data: succeed.";
                } else if (!m3152a || m3301a != 2) {
                    str = "Inner req: succeed.";
                } else {
                    MLog.m3299d("普通统计数据: 发送成功!");
                    str = "Send analytics data: succeed.";
                }
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, str);
            }
            if (m3301a == 2) {
                C7082e c7082e = this.f28738h;
                if (c7082e != null) {
                    c7082e.m3165e();
                }
                StatTracer.getInstance(this.f28745r).saveSate();
            } else if (m3301a == 3) {
                StatTracer.getInstance(this.f28745r).saveSate();
                if (m3149c) {
                    FieldManager.m3515a().m3514a(this.f28745r);
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 零号报文应答内容报错!!! ，特殊处理!，继续正常流程。");
                    Context context = this.f28745r;
                    UMWorkDispatch.sendEvent(context, C7020a.f28613s, C7021b.m3449a(context).m3450a(), null);
                    return true;
                }
            }
            return m3301a == 2;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f28745r, th);
            return false;
        }
    }
}
