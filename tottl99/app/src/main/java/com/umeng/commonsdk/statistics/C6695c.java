package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6468ay;
import com.umeng.analytics.pro.C6491bn;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C6651a;
import com.umeng.commonsdk.internal.C6652b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C6686d;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.C6713e;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.AbstractC6730d;
import com.umeng.commonsdk.statistics.internal.C6722a;
import com.umeng.commonsdk.statistics.internal.C6726c;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.statistics.proto.Response;
import java.io.File;

/* renamed from: com.umeng.commonsdk.statistics.c */
/* loaded from: classes.dex */
public class C6695c {

    /* renamed from: b */
    private static final int f25121b = 1;

    /* renamed from: c */
    private static final int f25122c = 2;

    /* renamed from: d */
    private static final int f25123d = 3;

    /* renamed from: o */
    private static final String f25124o = "thtstart";

    /* renamed from: p */
    private static final String f25125p = "gkvc";

    /* renamed from: q */
    private static final String f25126q = "ekvc";

    /* renamed from: a */
    String f25127a;

    /* renamed from: f */
    private C6726c f25129f;

    /* renamed from: g */
    private ImprintHandler f25130g;

    /* renamed from: h */
    private C6713e f25131h;

    /* renamed from: i */
    private ImprintHandler.C6708a f25132i;

    /* renamed from: k */
    private Defcon f25134k;

    /* renamed from: l */
    private long f25135l;

    /* renamed from: m */
    private int f25136m;

    /* renamed from: n */
    private int f25137n;

    /* renamed from: r */
    private Context f25138r;

    /* renamed from: e */
    private final int f25128e = 1;

    /* renamed from: j */
    private ABTest f25133j = null;

    public C6695c(Context context) {
        this.f25131h = null;
        this.f25132i = null;
        this.f25134k = null;
        this.f25135l = 0L;
        this.f25136m = 0;
        this.f25137n = 0;
        this.f25127a = null;
        this.f25138r = context;
        this.f25132i = ImprintHandler.getImprintService(context).mo24041c();
        this.f25134k = Defcon.getService(this.f25138r);
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(this.f25138r);
        this.f25135l = sharedPreferences.getLong(f25124o, 0L);
        this.f25136m = sharedPreferences.getInt(f25125p, 0);
        this.f25137n = sharedPreferences.getInt(f25126q, 0);
        this.f25127a = UMEnvelopeBuild.imprintProperty(this.f25138r, "track_list", null);
        ImprintHandler imprintService = ImprintHandler.getImprintService(this.f25138r);
        this.f25130g = imprintService;
        imprintService.mo24035a(new AbstractC6730d() { // from class: com.umeng.commonsdk.statistics.c.1
            {
                C6695c.this = this;
            }

            @Override // com.umeng.commonsdk.statistics.internal.AbstractC6730d
            public void onImprintChanged(ImprintHandler.C6708a c6708a) {
                C6695c.this.f25134k.onImprintChanged(c6708a);
                C6695c c6695c = C6695c.this;
                c6695c.f25127a = UMEnvelopeBuild.imprintProperty(c6695c.f25138r, "track_list", null);
            }
        });
        if (!UMConfigure.needSendZcfgEnv(this.f25138r)) {
            this.f25131h = C6713e.m29225a(this.f25138r);
        }
        C6726c c6726c = new C6726c(this.f25138r);
        this.f25129f = c6726c;
        c6726c.mo24090a(StatTracer.getInstance(this.f25138r));
    }

    /* renamed from: a */
    private int m29092a(byte[] bArr) {
        Response response = new Response();
        try {
            new C6468ay(new C6491bn.C6492a()).mo23629a(response, bArr);
            if (response.resp_code == 1) {
                this.f25130g.mo24040b(response.getImprint());
                this.f25130g.mo24042d();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f25138r, th);
        }
        return response.resp_code == 1 ? 2 : 3;
    }

    /* renamed from: a */
    public boolean mo23989a(File file) {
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
            C6722a m29249a = C6722a.m29249a(this.f25138r);
            m29249a.mo24089d(name);
            boolean mo24085a = m29249a.mo24085a(name);
            boolean mo24087b = m29249a.mo24087b(name);
            boolean mo24088c = m29249a.mo24088c(name);
            String m29073d = C6686d.m29073d(name);
            byte[] mo24092a = this.f25129f.mo24092a(byteArray, mo24085a, mo24088c, !TextUtils.isEmpty(m29073d) ? C6686d.m29070c(m29073d) : mo24088c ? UMServerURL.ZCFG_PATH : UMServerURL.PATH_ANALYTICS);
            int m29092a = mo24092a == null ? 1 : m29092a(mo24092a);
            if (UMConfigure.isDebugLog()) {
                if (mo24088c && m29092a == 2) {
                    str = "Zero req: succeed.";
                } else if (mo24087b && m29092a == 2) {
                    MLog.m29096d("本次启动数据: 发送成功!");
                    str = "Send instant data: succeed.";
                } else if (!mo24085a || m29092a != 2) {
                    str = "Inner req: succeed.";
                } else {
                    MLog.m29096d("普通统计数据: 发送成功!");
                    str = "Send analytics data: succeed.";
                }
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, str);
            }
            if (m29092a == 2) {
                C6713e c6713e = this.f25131h;
                if (c6713e != null) {
                    c6713e.mo24063e();
                }
                StatTracer.getInstance(this.f25138r).saveSate();
            } else if (m29092a == 3) {
                StatTracer.getInstance(this.f25138r).saveSate();
                if (mo24088c) {
                    FieldManager.m28879a().mo23937a(this.f25138r);
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 零号报文应答内容报错!!! ，特殊处理!，继续正常流程。");
                    Context context = this.f25138r;
                    UMWorkDispatch.sendEvent(context, C6651a.f25006s, C6652b.m28945a(context).mo23951a(), null);
                    return true;
                }
            }
            return m29092a == 2;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f25138r, th);
            return false;
        }
    }
}
