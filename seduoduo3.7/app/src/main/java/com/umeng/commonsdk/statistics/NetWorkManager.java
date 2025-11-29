package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMEnvelopeBuildImpl;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TBinaryProtocol;
import com.umeng.commonsdk.proguard.TDeserializer;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.idtracking.IdTracker;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.HeaderHelper;
import com.umeng.commonsdk.statistics.internal.NetworkHelper;
import com.umeng.commonsdk.statistics.internal.OnImprintChangedListener;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.statistics.proto.Response;
import java.io.File;

/* renamed from: com.umeng.commonsdk.statistics.c */
/* loaded from: classes2.dex */
public class NetWorkManager {

    /* renamed from: b */
    public NetworkHelper f34741b;

    /* renamed from: c */
    public ImprintHandler f34742c;

    /* renamed from: d */
    public IdTracker f34743d;

    /* renamed from: e */
    public ImprintHandler.C5065a f34744e;

    /* renamed from: g */
    public Defcon f34746g;

    /* renamed from: h */
    public long f34747h;

    /* renamed from: i */
    public int f34748i;

    /* renamed from: j */
    public int f34749j;

    /* renamed from: k */
    public String f34750k;

    /* renamed from: l */
    public Context f34751l;

    /* renamed from: a */
    public final int f34740a = 1;

    /* renamed from: f */
    public ABTest f34745f = null;

    /* renamed from: m */
    public ReportPolicy.ReportStrategy f34752m = null;

    public NetWorkManager(Context context) {
        this.f34744e = null;
        this.f34746g = null;
        this.f34747h = 0L;
        this.f34748i = 0;
        this.f34749j = 0;
        this.f34750k = null;
        this.f34751l = context;
        this.f34744e = ImprintHandler.m6575a(this.f34751l).m6566b();
        this.f34746g = Defcon.m6479a(this.f34751l);
        SharedPreferences a = PreferenceWrapper.m6519a(this.f34751l);
        this.f34747h = a.getLong("thtstart", 0L);
        this.f34748i = a.getInt("gkvc", 0);
        this.f34749j = a.getInt("ekvc", 0);
        this.f34750k = UMEnvelopeBuild.m7100a(this.f34751l, "track_list", (String) null);
        this.f34742c = ImprintHandler.m6575a(this.f34751l);
        this.f34742c.m6574a(new OnImprintChangedListener() { // from class: com.umeng.commonsdk.statistics.c.1
            @Override // com.umeng.commonsdk.statistics.internal.OnImprintChangedListener
            /* renamed from: a */
            public void mo6477a(ImprintHandler.C5065a aVar) {
                Class<?> cls;
                NetWorkManager.this.f34746g.mo6477a(aVar);
                NetWorkManager cVar = NetWorkManager.this;
                cVar.f34750k = UMEnvelopeBuild.m7100a(cVar.f34751l, "track_list", (String) null);
                try {
                    String a2 = UMEnvelopeBuildImpl.m7061a(NetWorkManager.this.f34751l, "umtt", (String) null);
                    if (!TextUtils.isEmpty(a2) && (cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent")) != null) {
                        cls.getMethod("updateUMTT", Context.class, String.class).invoke(cls, NetWorkManager.this.f34751l, a2);
                    }
                } catch (Throwable unused) {
                }
            }
        });
        this.f34743d = IdTracker.m6545a(this.f34751l);
        this.f34741b = new NetworkHelper(this.f34751l);
        this.f34741b.m6495a(StatTracer.m6518a(this.f34751l));
    }

    /* renamed from: a */
    public boolean m6702a(File file) {
        int i;
        boolean z;
        if (file == null) {
            return false;
        }
        try {
            byte[] c = UMFrUtils.m7085c(file.getPath());
            if (c == null) {
                return false;
            }
            HeaderHelper.m6508a(this.f34751l).m6504c(file.getName());
            boolean a = HeaderHelper.m6508a(this.f34751l).m6507a(file.getName());
            boolean b = HeaderHelper.m6508a(this.f34751l).m6505b(file.getName());
            byte[] a2 = this.f34741b.m6493a(c, a);
            if (a2 == null) {
                i = 1;
            } else {
                if (!a && !b) {
                    z = false;
                    i = m6701a(a2, z);
                }
                z = true;
                i = m6701a(a2, z);
            }
            if (i != 1) {
                if (i == 2) {
                    this.f34743d.m6541c();
                    StatTracer.m6518a(this.f34751l).m6512h();
                } else if (i == 3) {
                    StatTracer.m6518a(this.f34751l).m6512h();
                }
            }
            return i == 2;
        } catch (Throwable th) {
            UMCrashManager.m7016a(this.f34751l, th);
            return false;
        }
    }

    /* renamed from: a */
    public final int m6701a(byte[] bArr, boolean z) {
        Response response = new Response();
        try {
            new TDeserializer(new TBinaryProtocol.C5024a()).m6815a(response, bArr);
            if (response.f34897g == 1) {
                this.f34742c.m6565b(response.m6469g());
                this.f34742c.m6563c();
            }
            if (z) {
                MLog.m6622c("send log:" + response.m6468h());
            } else {
                MLog.m6622c("inner req:" + response.m6468h());
            }
            if (z) {
                UMRTLog.m7104c("MobclickRT", "send log: " + response.m6468h());
            } else {
                UMRTLog.m7104c("MobclickRT", "inner req: " + response.m6468h());
            }
        } catch (Throwable th) {
            UMCrashManager.m7016a(this.f34751l, th);
        }
        return response.f34897g == 1 ? 2 : 3;
    }
}
