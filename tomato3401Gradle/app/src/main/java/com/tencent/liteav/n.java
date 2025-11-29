package com.tencent.liteav;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.datareport.TXCDRExtInfo;
import com.tencent.liteav.basic.datareport.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.b;
import com.tomatolive.library.utils.ConstantUtils;

/* compiled from: TXCVodPlayCollection.java */
/* loaded from: classes3.dex */
public class n {

    /* renamed from: b  reason: collision with root package name */
    private Context f1297b;
    private int m;
    private int v;
    private int w;
    private int x;

    /* renamed from: a  reason: collision with root package name */
    private final String f1296a = "TXCVodPlayCollection";
    private String c = null;
    private long d = 0;
    private long e = 0;
    private boolean f = false;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private boolean o = false;
    private boolean p = false;
    private int q = 0;
    private int r = 0;
    private int s = 0;
    private int t = 0;
    private int u = 0;
    private String n = TXCCommonUtil.getAppVersion();

    public n(Context context) {
        this.f1297b = context;
    }

    public void a(String str) {
        this.c = str;
    }

    public String a() {
        Context context = this.f1297b;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i = applicationInfo.labelRes;
        return i == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(i);
    }

    private void m() {
        String str;
        long j;
        String d = b.d();
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        tXCDRExtInfo.url = this.c;
        TXCDRApi.InitEvent(this.f1297b, d, a.ad, a.as, tXCDRExtInfo);
        TXCDRApi.txSetEventIntValue(d, a.ad, "u32_timeuse", this.h);
        TXCDRApi.txSetEventValue(d, a.ad, "str_stream_url", this.c);
        TXCDRApi.txSetEventIntValue(d, a.ad, "u32_videotime", this.g);
        TXCDRApi.txSetEventValue(d, a.ad, "str_device_type", b.c());
        TXCDRApi.txSetEventIntValue(d, a.ad, "u32_network_type", b.c(this.f1297b));
        TXCDRApi.txSetEventValue(d, a.ad, "str_user_id", b.a(this.f1297b));
        TXCDRApi.txSetEventValue(d, a.ad, "str_package_name", b.b(this.f1297b));
        TXCDRApi.txSetEventValue(d, a.ad, "str_app_version", this.n);
        TXCDRApi.txSetEventValue(d, a.ad, "dev_uuid", b.d(this.f1297b));
        TXCDRApi.txSetEventIntValue(d, a.ad, "u32_first_i_frame", this.i);
        TXCDRApi.txSetEventIntValue(d, a.ad, "u32_isp2p", this.j);
        int i = a.ad;
        int i2 = this.k;
        TXCDRApi.txSetEventIntValue(d, i, "u32_avg_load", i2 == 0 ? 0L : this.l / i2);
        TXCDRApi.txSetEventIntValue(d, a.ad, "u32_load_cnt", this.k);
        TXCDRApi.txSetEventIntValue(d, a.ad, "u32_max_load", this.m);
        TXCDRApi.txSetEventIntValue(d, a.ad, "u32_player_type", this.r);
        TXCDRApi.txSetEventValue(d, a.ad, "str_app_name", a());
        int i3 = this.t;
        if (i3 > 0) {
            str = "u32_videotime";
            TXCDRApi.txSetEventIntValue(d, a.ad, "u32_dns_time", i3);
        } else {
            str = "u32_videotime";
            TXCDRApi.txSetEventIntValue(d, a.ad, "u32_dns_time", -1L);
        }
        int i4 = this.s;
        if (i4 > 0) {
            TXCDRApi.txSetEventIntValue(d, a.ad, "u32_tcp_did_connect", i4);
            j = -1;
        } else {
            j = -1;
            TXCDRApi.txSetEventIntValue(d, a.ad, "u32_tcp_did_connect", -1L);
        }
        int i5 = this.u;
        if (i5 > 0) {
            TXCDRApi.txSetEventIntValue(d, a.ad, "u32_first_video_packet", i5);
        } else {
            TXCDRApi.txSetEventIntValue(d, a.ad, "u32_first_video_packet", j);
        }
        TXCDRApi.nativeReportEvent(d, a.ad);
        StringBuilder sb = new StringBuilder();
        sb.append("report evt 40301: token=");
        sb.append(d);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_timeuse");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.h);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_stream_url");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.c);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(str);
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.g);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_device_type");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(b.c());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_network_type");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(b.c(this.f1297b));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_user_id");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(b.a(this.f1297b));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_package_name");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(b.b(this.f1297b));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_app_version");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.n);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("dev_uuid");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(b.d(this.f1297b));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_first_i_frame");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.i);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_isp2p");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.j);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_avg_load");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        int i6 = this.k;
        sb.append(i6 == 0 ? 0 : this.l / i6);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_load_cnt");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.k);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_max_load");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.m);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_player_type");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.r);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_dns_time");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.t);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_tcp_did_connect");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.s);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_first_video_packet");
        sb.append(SimpleComparison.EQUAL_TO_OPERATION);
        sb.append(this.u);
        TXCLog.w("TXCVodPlayCollection", sb.toString());
    }

    public void a(int i) {
        this.g = i;
    }

    public void b() {
        this.f = true;
        this.d = System.currentTimeMillis();
    }

    public void c() {
        if (this.f) {
            this.h = (int) ((System.currentTimeMillis() - this.d) / 1000);
            m();
            this.f = false;
        }
        this.o = false;
        this.p = false;
    }

    public void d() {
        if (this.i != 0 && this.p) {
            int currentTimeMillis = (int) (System.currentTimeMillis() - this.e);
            this.l += currentTimeMillis;
            this.k++;
            if (this.m < currentTimeMillis) {
                this.m = currentTimeMillis;
            }
            this.p = false;
        }
        if (this.o) {
            this.o = false;
        }
    }

    public void e() {
        if (this.i == 0) {
            this.i = (int) (System.currentTimeMillis() - this.d);
        }
    }

    public void f() {
        if (this.s == 0) {
            this.s = (int) (System.currentTimeMillis() - this.d);
        }
    }

    public void g() {
        if (this.t == 0) {
            this.t = (int) (System.currentTimeMillis() - this.d);
        }
    }

    public void h() {
        if (this.u == 0) {
            this.u = (int) (System.currentTimeMillis() - this.d);
        }
    }

    public void i() {
        this.e = System.currentTimeMillis();
        this.p = true;
    }

    public void j() {
        this.o = true;
        this.q++;
        TXCDRApi.txReportDAU(this.f1297b, a.bv);
    }

    public void b(int i) {
        this.r = i;
    }

    public void a(boolean z) {
        if (z) {
            this.v = 1;
            TXCDRApi.txReportDAU(this.f1297b, a.bx);
            return;
        }
        this.v = 0;
    }

    public void k() {
        this.x++;
        TXCDRApi.txReportDAU(this.f1297b, a.by);
    }

    public void l() {
        this.w++;
        TXCDRApi.txReportDAU(this.f1297b, a.bw);
    }
}
