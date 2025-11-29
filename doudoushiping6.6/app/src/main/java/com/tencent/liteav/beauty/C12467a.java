package com.tencent.liteav.beauty;

import android.content.Context;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;

/* renamed from: com.tencent.liteav.beauty.a */
/* loaded from: classes5.dex */
public class C12467a {

    /* renamed from: a */
    private static C12467a f42748a;

    /* renamed from: b */
    private static Context f42749b;

    /* renamed from: c */
    private static boolean f42750c;

    /* renamed from: d */
    private static boolean f42751d;

    /* renamed from: e */
    private static boolean f42752e;

    /* renamed from: f */
    private static boolean f42753f;

    /* renamed from: g */
    private static boolean f42754g;

    /* renamed from: h */
    private static boolean f42755h;

    /* renamed from: i */
    private static boolean f42756i;

    /* renamed from: j */
    private static boolean f42757j;

    /* renamed from: k */
    private static boolean f42758k;

    /* renamed from: l */
    private static boolean f42759l;

    /* renamed from: m */
    private static boolean f42760m;

    /* renamed from: n */
    private static boolean f42761n;

    /* renamed from: o */
    private static boolean f42762o;

    /* renamed from: p */
    private String f42763p = "ReportDuaManage";

    /* renamed from: a */
    public static C12467a m29865a() {
        if (f42748a == null) {
            f42748a = new C12467a();
        }
        return f42748a;
    }

    /* renamed from: a */
    public void m29864a(Context context) {
        m29859f();
        f42749b = context.getApplicationContext();
        if (!f42750c) {
            TXCLog.m29915i(this.f42763p, "reportSDKInit");
            TXCDRApi.txReportDAU(f42749b, 1201, 0, "reportSDKInit!");
        }
        f42750c = true;
    }

    /* renamed from: b */
    public void m29863b() {
        if (!f42751d) {
            TXCLog.m29915i(this.f42763p, "reportBeautyDua");
            TXCDRApi.txReportDAU(f42749b, 1202, 0, "reportBeautyDua");
        }
        f42751d = true;
    }

    /* renamed from: c */
    public void m29862c() {
        if (!f42752e) {
            TXCLog.m29915i(this.f42763p, "reportWhiteDua");
            TXCDRApi.txReportDAU(f42749b, 1203, 0, "reportWhiteDua");
        }
        f42752e = true;
    }

    /* renamed from: d */
    public void m29861d() {
        if (!f42757j) {
            TXCLog.m29915i(this.f42763p, "reportFilterImageDua");
            TXCDRApi.txReportDAU(f42749b, 1208, 0, "reportFilterImageDua");
        }
        f42757j = true;
    }

    /* renamed from: e */
    public void m29860e() {
        if (!f42761n) {
            TXCLog.m29915i(this.f42763p, "reportWarterMarkDua");
            TXCDRApi.txReportDAU(f42749b, 1212, 0, "reportWarterMarkDua");
        }
        f42761n = true;
    }

    /* renamed from: f */
    private void m29859f() {
        TXCLog.m29915i(this.f42763p, "resetReportState");
        f42750c = false;
        f42751d = false;
        f42752e = false;
        f42753f = false;
        f42754g = false;
        f42755h = false;
        f42756i = false;
        f42757j = false;
        f42758k = false;
        f42759l = false;
        f42760m = false;
        f42761n = false;
        f42762o = false;
    }
}
