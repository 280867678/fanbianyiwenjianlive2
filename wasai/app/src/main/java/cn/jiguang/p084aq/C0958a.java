package cn.jiguang.p084aq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.aq.a */
/* loaded from: classes.dex */
public class C0958a {

    /* renamed from: a */
    protected Location f5317a;

    /* renamed from: b */
    public Context f5318b;

    /* renamed from: c */
    public C0965f f5319c;

    /* renamed from: g */
    private LocationManager f5323g;

    /* renamed from: h */
    private boolean f5324h;

    /* renamed from: d */
    public long f5320d = 0;

    /* renamed from: e */
    public long f5321e = 0;

    /* renamed from: f */
    public int f5322f = 0;

    /* renamed from: i */
    private GpsStatus.Listener f5325i = new C0970i(this);

    @SuppressLint({"MissingPermission"})
    public C0958a(Context context) {
        this.f5318b = JCoreManager.getAppContext(context);
        this.f5323g = (LocationManager) context.getSystemService("location");
    }

    /* renamed from: a */
    private boolean m20741a(Context context, String str) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private boolean m20740a(Location location) {
        if (location == null) {
            return false;
        }
        return (location.getLatitude() == 0.0d && location.getLongitude() == 0.0d && location.getTime() == 0 && !location.hasAccuracy()) ? false : true;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: c */
    private boolean m20734c() {
        if (!m20733d()) {
            return false;
        }
        if (C1180a.m19477h(this.f5318b, "com.huawei.android.hwouc")) {
            return true;
        }
        if (this.f5323g != null) {
            if (m20740a(this.f5323g.getLastKnownLocation("network"))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private boolean m20733d() {
        return C1232d.m19125a(this.f5318b, "android.permission.ACCESS_FINE_LOCATION") && C1232d.m19125a(this.f5318b, "android.permission.ACCESS_COARSE_LOCATION") && m20741a(this.f5318b, "android.permission.ACCESS_FINE_LOCATION") && m20741a(this.f5318b, "android.permission.ACCESS_COARSE_LOCATION");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:8|(1:13)(1:12)|36|14|(2:39|(2:16|17)(2:19|(2:21|22)(1:23)))|37|27|28|31) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0097, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0098, code lost:
        cn.jiguang.p085ar.C0972a.m20678b("CellHelper", "getNeighborCell error:" + r2.getMessage());
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0077 -> B:37:0x0091). Please submit an issue!!! */
    @android.annotation.SuppressLint({"MissingPermission"})
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private cn.jiguang.p084aq.C0960b m20732e() {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p084aq.C0958a.m20732e():cn.jiguang.aq.b");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public Location m20737a(boolean z) {
        try {
            if (this.f5323g != null && m20734c()) {
                return z ? this.f5323g.getLastKnownLocation("gps") : this.f5323g.getLastKnownLocation("network");
            }
            return null;
        } catch (Throwable th) {
            C0972a.m20678b("CellHelper", "getLocation error:" + th);
            return null;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public void m20742a() {
        try {
            if (this.f5324h) {
                C0972a.m20678b("CellHelper", "g is on listening");
                return;
            }
            boolean b = C0962d.m20715a().m20712b();
            boolean c = m20734c();
            C0972a.m20678b("CellHelper", " init checkSafeStatus = " + b + " , deviceEnv=" + c);
            if (b && this.f5323g != null && c) {
                new Handler(Looper.getMainLooper()).post(new AbstractRunnableC1233e() { // from class: cn.jiguang.aq.a.1
                    @Override // cn.jiguang.p125o.AbstractRunnableC1233e
                    /* renamed from: a */
                    public void mo18816a() {
                        try {
                            C0958a.this.f5323g.addGpsStatusListener(C0958a.this.f5325i);
                        } catch (Throwable th) {
                            C0972a.m20675e("CellHelper", "addGpsStatusListener error:" + th);
                        }
                    }
                });
                this.f5324h = true;
                C0972a.m20678b("CellHelper", "g is start listening");
            }
        } catch (Throwable th) {
            C0972a.m20678b("CellHelper", "init error:" + th);
            this.f5324h = false;
        }
    }

    /* renamed from: a */
    public void m20738a(C0965f fVar) {
        this.f5319c = fVar;
    }

    /* renamed from: b */
    public void m20736b() {
        try {
            C0960b e = m20732e();
            if (e != null) {
                this.f5319c.m20704a(e);
            }
        } catch (Throwable th) {
            C0972a.m20675e("CellHelper", "startScanCell error:" + th);
        }
    }
}
