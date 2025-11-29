package com.tencent.liteav;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.datareport.TXCDRExtInfo;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.tencent.liteav.n */
/* loaded from: classes5.dex */
public class C12836n {

    /* renamed from: b */
    private Context f44719b;

    /* renamed from: m */
    private int f44730m;

    /* renamed from: v */
    private int f44739v;

    /* renamed from: w */
    private int f44740w;

    /* renamed from: x */
    private int f44741x;

    /* renamed from: a */
    private final String f44718a = "TXCVodPlayCollection";

    /* renamed from: c */
    private String f44720c = null;

    /* renamed from: d */
    private long f44721d = 0;

    /* renamed from: e */
    private long f44722e = 0;

    /* renamed from: f */
    private boolean f44723f = false;

    /* renamed from: g */
    private int f44724g = 0;

    /* renamed from: h */
    private int f44725h = 0;

    /* renamed from: i */
    private int f44726i = 0;

    /* renamed from: j */
    private int f44727j = 0;

    /* renamed from: k */
    private int f44728k = 0;

    /* renamed from: l */
    private int f44729l = 0;

    /* renamed from: o */
    private boolean f44732o = false;

    /* renamed from: p */
    private boolean f44733p = false;

    /* renamed from: q */
    private int f44734q = 0;

    /* renamed from: r */
    private int f44735r = 0;

    /* renamed from: s */
    private int f44736s = 0;

    /* renamed from: t */
    private int f44737t = 0;

    /* renamed from: u */
    private int f44738u = 0;

    /* renamed from: n */
    private String f44731n = TXCCommonUtil.getAppVersion();

    public C12836n(Context context) {
        this.f44719b = context;
    }

    /* renamed from: a */
    public void m28202a(String str) {
        this.f44720c = str;
    }

    /* renamed from: a */
    public String m28204a() {
        Context context = this.f44719b;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i = applicationInfo.labelRes;
        return i == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(i);
    }

    /* renamed from: m */
    private void m28188m() {
        String str;
        long j;
        String d = C12462b.m29877d();
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        tXCDRExtInfo.url = this.f44720c;
        TXCDRApi.InitEvent(this.f44719b, d, C12415a.f42441ad, C12415a.f42456as, tXCDRExtInfo);
        TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_timeuse", this.f44725h);
        TXCDRApi.txSetEventValue(d, C12415a.f42441ad, "str_stream_url", this.f44720c);
        TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_videotime", this.f44724g);
        TXCDRApi.txSetEventValue(d, C12415a.f42441ad, "str_device_type", C12462b.m29879c());
        TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_network_type", C12462b.m29878c(this.f44719b));
        TXCDRApi.txSetEventValue(d, C12415a.f42441ad, "str_user_id", C12462b.m29892a(this.f44719b));
        TXCDRApi.txSetEventValue(d, C12415a.f42441ad, "str_package_name", C12462b.m29882b(this.f44719b));
        TXCDRApi.txSetEventValue(d, C12415a.f42441ad, "str_app_version", this.f44731n);
        TXCDRApi.txSetEventValue(d, C12415a.f42441ad, "dev_uuid", C12462b.m29876d(this.f44719b));
        TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_first_i_frame", this.f44726i);
        TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_isp2p", this.f44727j);
        int i = C12415a.f42441ad;
        int i2 = this.f44728k;
        TXCDRApi.txSetEventIntValue(d, i, "u32_avg_load", i2 == 0 ? 0L : this.f44729l / i2);
        TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_load_cnt", this.f44728k);
        TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_max_load", this.f44730m);
        TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_player_type", this.f44735r);
        TXCDRApi.txSetEventValue(d, C12415a.f42441ad, "str_app_name", m28204a());
        if (this.f44737t > 0) {
            str = "u32_videotime";
            TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_dns_time", this.f44737t);
        } else {
            str = "u32_videotime";
            TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_dns_time", -1L);
        }
        if (this.f44736s > 0) {
            TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_tcp_did_connect", this.f44736s);
            j = -1;
        } else {
            j = -1;
            TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_tcp_did_connect", -1L);
        }
        if (this.f44738u > 0) {
            TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_first_video_packet", this.f44738u);
        } else {
            TXCDRApi.txSetEventIntValue(d, C12415a.f42441ad, "u32_first_video_packet", j);
        }
        TXCDRApi.nativeReportEvent(d, C12415a.f42441ad);
        StringBuilder sb = new StringBuilder();
        sb.append("report evt 40301: token=");
        sb.append(d);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_timeuse");
        sb.append("=");
        sb.append(this.f44725h);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_stream_url");
        sb.append("=");
        sb.append(this.f44720c);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(str);
        sb.append("=");
        sb.append(this.f44724g);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_device_type");
        sb.append("=");
        sb.append(C12462b.m29879c());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_network_type");
        sb.append("=");
        sb.append(C12462b.m29878c(this.f44719b));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_user_id");
        sb.append("=");
        sb.append(C12462b.m29892a(this.f44719b));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_package_name");
        sb.append("=");
        sb.append(C12462b.m29882b(this.f44719b));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("str_app_version");
        sb.append("=");
        sb.append(this.f44731n);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("dev_uuid");
        sb.append("=");
        sb.append(C12462b.m29876d(this.f44719b));
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_first_i_frame");
        sb.append("=");
        sb.append(this.f44726i);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_isp2p");
        sb.append("=");
        sb.append(this.f44727j);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_avg_load");
        sb.append("=");
        int i3 = this.f44728k;
        sb.append(i3 == 0 ? 0 : this.f44729l / i3);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_load_cnt");
        sb.append("=");
        sb.append(this.f44728k);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_max_load");
        sb.append("=");
        sb.append(this.f44730m);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_player_type");
        sb.append("=");
        sb.append(this.f44735r);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_dns_time");
        sb.append("=");
        sb.append(this.f44737t);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_tcp_did_connect");
        sb.append("=");
        sb.append(this.f44736s);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("u32_first_video_packet");
        sb.append("=");
        sb.append(this.f44738u);
        TXCLog.m29913w("TXCVodPlayCollection", sb.toString());
    }

    /* renamed from: a */
    public void m28203a(int i) {
        this.f44724g = i;
    }

    /* renamed from: b */
    public void m28200b() {
        this.f44723f = true;
        this.f44721d = System.currentTimeMillis();
    }

    /* renamed from: c */
    public void m28198c() {
        if (this.f44723f) {
            this.f44725h = (int) ((System.currentTimeMillis() - this.f44721d) / 1000);
            m28188m();
            this.f44723f = false;
        }
        this.f44732o = false;
        this.f44733p = false;
    }

    /* renamed from: d */
    public void m28197d() {
        if (this.f44726i != 0 && this.f44733p) {
            int currentTimeMillis = (int) (System.currentTimeMillis() - this.f44722e);
            this.f44729l += currentTimeMillis;
            this.f44728k++;
            if (this.f44730m < currentTimeMillis) {
                this.f44730m = currentTimeMillis;
            }
            this.f44733p = false;
        }
        if (this.f44732o) {
            this.f44732o = false;
        }
    }

    /* renamed from: e */
    public void m28196e() {
        if (this.f44726i == 0) {
            this.f44726i = (int) (System.currentTimeMillis() - this.f44721d);
        }
    }

    /* renamed from: f */
    public void m28195f() {
        if (this.f44736s == 0) {
            this.f44736s = (int) (System.currentTimeMillis() - this.f44721d);
        }
    }

    /* renamed from: g */
    public void m28194g() {
        if (this.f44737t == 0) {
            this.f44737t = (int) (System.currentTimeMillis() - this.f44721d);
        }
    }

    /* renamed from: h */
    public void m28193h() {
        if (this.f44738u == 0) {
            this.f44738u = (int) (System.currentTimeMillis() - this.f44721d);
        }
    }

    /* renamed from: i */
    public void m28192i() {
        this.f44722e = System.currentTimeMillis();
        this.f44733p = true;
    }

    /* renamed from: j */
    public void m28191j() {
        this.f44732o = true;
        this.f44734q++;
        TXCDRApi.txReportDAU(this.f44719b, C12415a.f42492bv);
    }

    /* renamed from: b */
    public void m28199b(int i) {
        this.f44735r = i;
    }

    /* renamed from: a */
    public void m28201a(boolean z) {
        if (z) {
            this.f44739v = 1;
            TXCDRApi.txReportDAU(this.f44719b, C12415a.f42494bx);
            return;
        }
        this.f44739v = 0;
    }

    /* renamed from: k */
    public void m28190k() {
        this.f44741x++;
        TXCDRApi.txReportDAU(this.f44719b, C12415a.f42495by);
    }

    /* renamed from: l */
    public void m28189l() {
        this.f44740w++;
        TXCDRApi.txReportDAU(this.f44719b, C12415a.f42493bw);
    }
}
