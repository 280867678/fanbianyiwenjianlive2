package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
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
/* loaded from: classes.dex */
public class NetWorkManager {

    /* renamed from: b */
    private static final int f4579b = 1;

    /* renamed from: c */
    private static final int f4580c = 2;

    /* renamed from: d */
    private static final int f4581d = 3;

    /* renamed from: o */
    private static final String f4582o = "thtstart";

    /* renamed from: p */
    private static final String f4583p = "gkvc";

    /* renamed from: q */
    private static final String f4584q = "ekvc";

    /* renamed from: a */
    public String f4585a;

    /* renamed from: f */
    private NetworkHelper f4587f;

    /* renamed from: g */
    private ImprintHandler f4588g;

    /* renamed from: h */
    private IdTracker f4589h;

    /* renamed from: i */
    private ImprintHandler.C0730a f4590i;

    /* renamed from: k */
    private Defcon f4592k;

    /* renamed from: l */
    private long f4593l;

    /* renamed from: m */
    private int f4594m;

    /* renamed from: n */
    private int f4595n;

    /* renamed from: r */
    private Context f4596r;

    /* renamed from: e */
    private final int f4586e = 1;

    /* renamed from: j */
    private ABTest f4591j = null;

    /* renamed from: s */
    private ReportPolicy.ReportStrategy f4597s = null;

    public NetWorkManager(Context context) {
        this.f4590i = null;
        this.f4592k = null;
        this.f4593l = 0L;
        this.f4594m = 0;
        this.f4595n = 0;
        this.f4585a = null;
        this.f4596r = context;
        this.f4590i = ImprintHandler.getImprintService(context).m10266c();
        this.f4592k = Defcon.getService(this.f4596r);
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(this.f4596r);
        this.f4593l = sharedPreferences.getLong(f4582o, 0L);
        this.f4594m = sharedPreferences.getInt(f4583p, 0);
        this.f4595n = sharedPreferences.getInt(f4584q, 0);
        this.f4585a = UMEnvelopeBuild.imprintProperty(this.f4596r, "track_list", null);
        ImprintHandler imprintService = ImprintHandler.getImprintService(this.f4596r);
        this.f4588g = imprintService;
        imprintService.m10277a(new OnImprintChangedListener() { // from class: com.umeng.commonsdk.statistics.c.1
            /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: ClassNotFoundException -> 0x0052
                	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
                	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
                	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
                	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
                	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
                */
            @Override // com.umeng.commonsdk.statistics.internal.OnImprintChangedListener
            public void onImprintChanged(com.umeng.commonsdk.statistics.idtracking.ImprintHandler.C0730a r8) {
                /*
                    r7 = this;
                    com.umeng.commonsdk.statistics.c r0 = com.umeng.commonsdk.statistics.NetWorkManager.this
                    com.umeng.commonsdk.statistics.NetWorkManager.m10374a(r0)
                    r0 = move-result
                    r0.onImprintChanged(r8)
                    com.umeng.commonsdk.statistics.c r8 = com.umeng.commonsdk.statistics.NetWorkManager.this
                    com.umeng.commonsdk.statistics.NetWorkManager.m10371b(r8)
                    r0 = move-result
                    java.lang.String r1 = "track_list"
                    r2 = 0
                    com.umeng.commonsdk.framework.UMEnvelopeBuild.imprintProperty(r0, r1, r2)
                    r0 = move-result
                    r8.f4585a = r0
                    com.umeng.commonsdk.statistics.c r8 = com.umeng.commonsdk.statistics.NetWorkManager.this     // Catch: java.lang.ClassNotFoundException -> L52
                    com.umeng.commonsdk.statistics.NetWorkManager.m10371b(r8)     // Catch: java.lang.ClassNotFoundException -> L52
                    r8 = move-result     // Catch: java.lang.ClassNotFoundException -> L52
                    java.lang.String r0 = "umtt"     // Catch: java.lang.ClassNotFoundException -> L52
                    com.umeng.commonsdk.framework.UMEnvelopeBuildImpl.m10975a(r8, r0, r2)     // Catch: java.lang.ClassNotFoundException -> L52
                    r8 = move-result     // Catch: java.lang.ClassNotFoundException -> L52
                    android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.ClassNotFoundException -> L52
                    r0 = move-result     // Catch: java.lang.ClassNotFoundException -> L52
                    if (r0 != 0) goto L52
                    java.lang.String r0 = "com.umeng.commonsdk.internal.utils.SDStorageAgent"
                    java.lang.Class.forName(r0)
                    r0 = move-result
                    java.lang.String r1 = "updateUMTT"
                    r2 = 2
                    java.lang.Class[] r3 = new java.lang.Class[r2]
                    java.lang.Class<android.content.Context> r4 = android.content.Context.class
                    r5 = 0
                    r3[r5] = r4
                    java.lang.Class<java.lang.String> r4 = java.lang.String.class
                    r6 = 1
                    r3[r6] = r4
                    r0.getMethod(r1, r3)
                    r1 = move-result
                    java.lang.Object[] r2 = new java.lang.Object[r2]
                    com.umeng.commonsdk.statistics.c r3 = com.umeng.commonsdk.statistics.NetWorkManager.this
                    com.umeng.commonsdk.statistics.NetWorkManager.m10371b(r3)
                    r3 = move-result
                    r2[r5] = r3
                    r2[r6] = r8
                    r1.invoke(r0, r2)
                L52:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.NetWorkManager.C07211.onImprintChanged(com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a):void");
            }
        });
        this.f4589h = IdTracker.m10245a(this.f4596r);
        NetworkHelper cVar = new NetworkHelper(this.f4596r);
        this.f4587f = cVar;
        cVar.m10207a(StatTracer.getInstance(this.f4596r));
    }

    /* renamed from: a */
    public static /* synthetic */ Defcon m10374a(NetWorkManager cVar) {
        return cVar.f4592k;
    }

    /* renamed from: b */
    public static /* synthetic */ Context m10371b(NetWorkManager cVar) {
        return cVar.f4596r;
    }

    /* renamed from: a */
    public boolean m10373a(File file) {
        int i;
        boolean z;
        if (file == null) {
            return false;
        }
        try {
            byte[] byteArray = UMFrUtils.toByteArray(file.getPath());
            if (byteArray == null) {
                return false;
            }
            HeaderHelper.m10216a(this.f4596r).m10212c(file.getName());
            boolean a = HeaderHelper.m10216a(this.f4596r).m10215a(file.getName());
            boolean b = HeaderHelper.m10216a(this.f4596r).m10213b(file.getName());
            byte[] a2 = this.f4587f.m10205a(byteArray, a);
            if (a2 == null) {
                i = 1;
            } else {
                if (!a && !b) {
                    z = false;
                    i = m10372a(a2, z);
                }
                z = true;
                i = m10372a(a2, z);
            }
            if (i == 2) {
                this.f4589h.m10240d();
                StatTracer.getInstance(this.f4596r).saveSate();
            } else if (i == 3) {
                StatTracer.getInstance(this.f4596r).saveSate();
            }
            return i == 2;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f4596r, th);
            return false;
        }
    }

    /* renamed from: a */
    private int m10372a(byte[] bArr, boolean z) {
        Response response = new Response();
        try {
            new TDeserializer(new TBinaryProtocol.C0689a()).m10545a(response, bArr);
            if (response.resp_code == 1) {
                this.f4588g.m10268b(response.getImprint());
                this.f4588g.m10264d();
            }
            if (z) {
                MLog.m10358i("send log:" + response.getMsg());
            } else {
                MLog.m10358i("inner req:" + response.getMsg());
            }
            if (z) {
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "send log: " + response.getMsg());
            } else {
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "inner req: " + response.getMsg());
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f4596r, th);
        }
        return response.resp_code == 1 ? 2 : 3;
    }
}
