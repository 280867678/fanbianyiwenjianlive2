package com.tencent.liteav;

import android.content.Context;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.datareport.TXCDRExtInfo;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.TXCStatus;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.network.a.b;
import com.tencent.liteav.network.a.e;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.smtt.sdk.TbsReaderView;
import com.tomatolive.library.utils.ConstantUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: TXCDataReport.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static String f985a = "TXCDataReport";
    private static HashMap<String, a> w = new HashMap<>();
    private String c;
    private int d;
    private int e;
    private int f;
    private int g;
    private Context h;
    private long j;
    private int k;
    private long l;
    private boolean m;
    private long n;
    private long u;
    private String v;
    private boolean p = false;
    private long q = 0;
    private long r = 0;
    private long s = 0;
    private long t = 0;
    private String x = "";

    /* renamed from: b  reason: collision with root package name */
    private HashMap f986b = new HashMap(100);
    private String i = TXCCommonUtil.getAppVersion();
    private int o = 5000;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCDataReport.java */
    /* loaded from: classes3.dex */
    public enum a {
        PENDING,
        CONFIRM,
        NEGATIVE
    }

    public d(Context context) {
        this.u = 0L;
        this.h = context.getApplicationContext();
        this.u = 0L;
    }

    public void a() {
        r();
        this.l = -1L;
        this.q = System.currentTimeMillis();
    }

    public void b() {
        if (this.m) {
            p();
            return;
        }
        String str = f985a;
        TXCLog.e(str, "push " + this.c + " failed!");
        n();
    }

    public void c() {
        if (!this.m) {
            String str = f985a;
            TXCLog.e(str, "play " + this.c + " failed");
            if (this.p) {
                b(false);
            } else {
                j();
            }
        } else if (this.p) {
            s();
        } else {
            k();
        }
        if (this.p) {
            m();
        }
    }

    public void a(boolean z) {
        this.p = z;
    }

    public void a(String str) {
        this.c = str;
        b(str);
    }

    public void b(String str) {
        if (str != null) {
            this.v = str;
        }
    }

    protected a d() {
        Uri parse;
        try {
            parse = Uri.parse(this.v);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (parse == null) {
            return a.PENDING;
        }
        final String host = parse.getHost();
        if (TextUtils.isEmpty(host)) {
            return a.PENDING;
        }
        String scheme = parse.getScheme();
        if (scheme == null) {
            return a.PENDING;
        }
        if (!scheme.equals("rtmp") && !scheme.equals("http") && !scheme.equals("https")) {
            return a.PENDING;
        }
        if (c(host)) {
            return a.CONFIRM;
        }
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        if (queryParameterNames != null && (queryParameterNames.contains("bizid") || queryParameterNames.contains("txTime") || queryParameterNames.contains("txSecret"))) {
            return a.CONFIRM;
        }
        if (w.containsKey(host)) {
            return w.get(host);
        }
        w.put(host, a.PENDING);
        new Thread(new Runnable() { // from class: com.tencent.liteav.d.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    e[] a2 = com.tencent.liteav.network.a.a.a.c().a(new b(host, true), null);
                    int length = a2.length;
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        e eVar = a2[i];
                        if (eVar.a() && d.c(eVar.f1330a)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                    d.w.put(host, z ? a.CONFIRM : a.NEGATIVE);
                    String str = d.f985a;
                    TXCLog.d(str, host + " isTencent " + z);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }).start();
        return a.PENDING;
    }

    protected static boolean c(String str) {
        if (str == null || !str.contains("myqcloud")) {
            return com.tencent.liteav.basic.f.b.a().a(str);
        }
        return true;
    }

    public void d(String str) {
        this.x = str;
    }

    public void a(int i, int i2) {
        this.d = i;
        this.e = i2;
    }

    public void a(int i) {
        this.f = i;
    }

    public void b(int i) {
        this.g = i;
    }

    public void e() {
        if (!this.m && !TextUtils.isEmpty(TXCStatus.c(this.x, 7012))) {
            o();
            this.m = true;
        }
        if (this.n <= 0) {
            this.n = TXCTimeUtil.getTimeTick();
        }
        if (this.m && TXCTimeUtil.getTimeTick() - this.n > 5000) {
            q();
            this.n = TXCTimeUtil.getTimeTick();
        }
    }

    public void f() {
        if (!this.m) {
            long b2 = TXCStatus.b(this.x, 6001);
            long b3 = TXCStatus.b(this.x, 7104);
            if (!(b2 == 0 && b3 == 0)) {
                if (this.p) {
                    b(true);
                } else {
                    i();
                }
                this.o = 5000;
                this.m = true;
            }
            String c = TXCStatus.c(this.x, 7119);
            if (c != null) {
                b(c);
            }
        }
        if (this.n <= 0) {
            this.n = TXCTimeUtil.getTimeTick();
        }
        if (this.m && TXCTimeUtil.getTimeTick() > this.n + this.o) {
            if (this.p) {
                t();
                this.o = 5000;
            } else if (d() != a.NEGATIVE) {
                l();
                this.o = TXCDRApi.getStatusReportInterval();
                if (this.o < 5000) {
                    this.o = 5000;
                }
                if (this.o > 300000) {
                    this.o = 300000;
                }
            } else {
                return;
            }
            this.l = TXCStatus.b(this.x, 6004);
            this.n = TXCTimeUtil.getTimeTick();
        }
    }

    private void i() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.U, com.tencent.liteav.basic.datareport.a.am, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u64_timestamp", utcTimeTick);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "str_device_type", (String) this.f986b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_network_type", e("u32_network_type"));
        long b2 = TXCStatus.b(this.x, 7107);
        long b3 = TXCStatus.b(this.x, 7108);
        if (b3 != -1) {
            b3 -= b2;
        }
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_dns_time", b3);
        String c = TXCStatus.c(this.x, 7110);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_server_ip", c);
        long b4 = TXCStatus.b(this.x, 7109);
        if (b4 != -1) {
            b4 -= b2;
        }
        long j = b4;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_connect_server_time", j);
        long j2 = b3;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_stream_begin", -1L);
        this.j = TXCStatus.b(this.x, 6001) - b2;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_first_i_frame", this.j);
        long b5 = TXCStatus.b(this.x, 7103) - b2;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_first_frame_down", b5);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "str_user_id", (String) this.f986b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "str_package_name", (String) this.f986b.get("str_package_name"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "dev_uuid", (String) this.f986b.get("dev_uuid"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_isp2p", this.k);
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.U);
        String str2 = f985a;
        TXCLog.d(str2, "report evt 40101: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_device_type")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type" + SimpleComparison.EQUAL_TO_OPERATION + e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time" + SimpleComparison.EQUAL_TO_OPERATION + j2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_server_ip" + SimpleComparison.EQUAL_TO_OPERATION + c + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_connect_server_time" + SimpleComparison.EQUAL_TO_OPERATION + j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_stream_begin=-1 u32_first_i_frame" + SimpleComparison.EQUAL_TO_OPERATION + this.j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_first_frame_down" + SimpleComparison.EQUAL_TO_OPERATION + b5 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_user_id")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_package_name")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version" + SimpleComparison.EQUAL_TO_OPERATION + this.i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("dev_uuid")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_isp2p" + SimpleComparison.EQUAL_TO_OPERATION + this.k);
    }

    private void j() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.U, com.tencent.liteav.basic.datareport.a.am, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u64_timestamp", utcTimeTick);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "str_device_type", (String) this.f986b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_network_type", e("u32_network_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_dns_time", -1L);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_server_ip", "");
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_connect_server_time", -1L);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_stream_begin", -1L);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_first_i_frame", -1L);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_first_frame_down", -1L);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "str_user_id", (String) this.f986b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "str_package_name", (String) this.f986b.get("str_package_name"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.U, "dev_uuid", (String) this.f986b.get("dev_uuid"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.U, "u32_isp2p", this.k);
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.U);
        String str2 = f985a;
        TXCLog.d(str2, "report evt 40101: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_device_type")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type" + SimpleComparison.EQUAL_TO_OPERATION + e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time=-1 u32_server_ip= u32_connect_server_time=-1 u32_stream_begin=-1 u32_first_i_frame=-1 u32_first_frame_down=-1 str_user_id" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_user_id")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_package_name")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version" + SimpleComparison.EQUAL_TO_OPERATION + this.i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("dev_uuid")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_isp2p" + SimpleComparison.EQUAL_TO_OPERATION + this.k);
    }

    private void k() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.W, com.tencent.liteav.basic.datareport.a.am, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u64_timestamp", utcTimeTick);
        long timeTick = (TXCTimeUtil.getTimeTick() - TXCStatus.b(this.x, 7107)) / 1000;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_result", timeTick);
        long b2 = TXCStatus.b(this.x, 6003);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_avg_block_time", b2);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.W, "str_app_version", this.i);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_isp2p", this.k);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_avg_load", TXCStatus.b(this.x, 2001));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_load_cnt", TXCStatus.b(this.x, 2002));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_max_load", TXCStatus.b(this.x, 2003));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_first_i_frame", this.j);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_speed_cnt", TXCStatus.b(this.x, 2004));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_nodata_cnt", TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_PLAY_PROGRESS));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_avg_cache_time", TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_PLAY_LOADING));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.W, "u32_is_real_time", TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER));
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.W);
        String str2 = f985a;
        TXCLog.d(str2, "report evt 40102: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url" + SimpleComparison.EQUAL_TO_OPERATION + this.c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_result" + SimpleComparison.EQUAL_TO_OPERATION + timeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_avg_block_time" + SimpleComparison.EQUAL_TO_OPERATION + b2 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version" + SimpleComparison.EQUAL_TO_OPERATION + this.i + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_isp2p" + SimpleComparison.EQUAL_TO_OPERATION + this.k + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_avg_load" + SimpleComparison.EQUAL_TO_OPERATION + TXCStatus.b(this.x, 2001) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_load_cnt" + SimpleComparison.EQUAL_TO_OPERATION + TXCStatus.b(this.x, 2002) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_max_load" + SimpleComparison.EQUAL_TO_OPERATION + TXCStatus.b(this.x, 2003) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_first_i_frame" + SimpleComparison.EQUAL_TO_OPERATION + this.j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_speed_cnt" + SimpleComparison.EQUAL_TO_OPERATION + TXCStatus.b(this.x, 2004) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_nodata_cnt" + SimpleComparison.EQUAL_TO_OPERATION + TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_PLAY_PROGRESS) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_avg_cache_time" + SimpleComparison.EQUAL_TO_OPERATION + TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_PLAY_LOADING) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_is_real_time" + SimpleComparison.EQUAL_TO_OPERATION + TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER));
    }

    private void l() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = true;
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.V, com.tencent.liteav.basic.datareport.a.am, tXCDRExtInfo);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_avg_net_speed", TXCStatus.d(this.x, 7102) + TXCStatus.d(this.x, 7101));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_fps", (int) TXCStatus.e(this.x, 6002));
        long b2 = TXCStatus.b(this.x, 6004);
        long j = this.l;
        if (j == -1) {
            TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_avg_block_count", 0L);
        } else if (b2 >= j) {
            TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_avg_block_count", b2 - j);
        } else {
            TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_avg_block_count", 0L);
        }
        this.l = b2;
        int[] a2 = com.tencent.liteav.basic.util.b.a();
        int b3 = com.tencent.liteav.basic.util.b.b();
        long b4 = TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_PLAY_END);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_avg_cache_count", b4);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_cpu_usage", a2[1]);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_app_cpu_usage", a2[0]);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_app_mem_usage", b3);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.V, "str_app_version", this.i);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.V, "u32_isp2p", this.k);
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.V);
        if (this.p) {
            this.t++;
            this.s += b4;
            if (b4 > this.r) {
                this.r = b4;
            }
        }
    }

    private void m() {
        HashMap hashMap = new HashMap();
        String c = TXCStatus.c(this.x, 7113);
        String c2 = TXCStatus.c(this.x, 7114);
        String c3 = TXCStatus.c(this.x, 7115);
        int d = TXCStatus.d(this.x, 7105);
        String c4 = TXCStatus.c(this.x, 7106);
        int d2 = TXCStatus.d(this.x, 7111);
        hashMap.put("stream_url", c);
        hashMap.put("stream_id", c2);
        hashMap.put("bizid", c3);
        hashMap.put("err_code", String.valueOf(d));
        hashMap.put("err_info", c4);
        hashMap.put("channel_type", String.valueOf(d2));
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.q;
        hashMap.put("start_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new Date(this.q)));
        hashMap.put("end_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new Date(currentTimeMillis)));
        hashMap.put("total_time", String.valueOf(j));
        long b2 = TXCStatus.b(this.x, 6003);
        long b3 = TXCStatus.b(this.x, 6006);
        long b4 = TXCStatus.b(this.x, 6005);
        long j2 = b2 != 0 ? b3 / b2 : 0L;
        hashMap.put("block_count", String.valueOf(b2));
        hashMap.put("block_duration_max", String.valueOf(b4));
        hashMap.put("block_duration_avg", String.valueOf(j2));
        long j3 = this.t;
        long j4 = j3 != 0 ? this.s / j3 : 0L;
        hashMap.put("jitter_cache_max", String.valueOf(this.r));
        hashMap.put("jitter_cache_avg", String.valueOf(j4));
        String txCreateToken = TXCDRApi.txCreateToken();
        int i = com.tencent.liteav.basic.datareport.a.af;
        int i2 = com.tencent.liteav.basic.datareport.a.al;
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.command_id_comment = "LINKMIC";
        TXCDRApi.InitEvent(this.h, txCreateToken, i, i2, tXCDRExtInfo);
        String str = f985a;
        TXCLog.d(str, "report evt 40402: token=" + txCreateToken);
        for (Map.Entry entry : hashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            String str4 = f985a;
            TXCLog.e(str4, "RealTimePlayStatisticInfo: " + str2 + " = " + str3);
            if (!(str2 == null || str2.length() <= 0 || str3 == null)) {
                TXCDRApi.txSetEventValue(txCreateToken, i, str2, str3);
            }
        }
        TXCDRApi.nativeReportEvent(txCreateToken, i);
        this.p = false;
        this.q = 0L;
        this.t = 0L;
        this.s = 0L;
        this.r = 0L;
    }

    private void n() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        tXCDRExtInfo.url = this.c;
        long b2 = TXCStatus.b(this.x, 7013);
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.P, com.tencent.liteav.basic.datareport.a.al, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u64_timestamp", TXCTimeUtil.getUtcTimeTick());
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_device_type", (String) this.f986b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_network_type", e("u32_network_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_dns_time", -1L);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_connect_server_time", -1L);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_server_ip", "");
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_video_resolution", (this.d << 16) | this.e);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_audio_samplerate", this.g);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_video_bitrate", this.f);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_user_id", (String) this.f986b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_package_name", (String) this.f986b.get("str_package_name"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_channel_type", b2);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "dev_uuid", (String) this.f986b.get("dev_uuid"));
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.P);
        String str2 = f985a;
        TXCLog.d(str2, "report evt 40001: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url" + SimpleComparison.EQUAL_TO_OPERATION + this.c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("str_device_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type" + SimpleComparison.EQUAL_TO_OPERATION + e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time=-1 u32_connect_server_time=-1 u32_server_ip= u32_video_resolution" + SimpleComparison.EQUAL_TO_OPERATION + ((this.d << 16) | this.e) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_audio_samplerate" + SimpleComparison.EQUAL_TO_OPERATION + this.g + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_video_bitrate" + SimpleComparison.EQUAL_TO_OPERATION + this.f + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("str_user_id") + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("str_package_name") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type" + SimpleComparison.EQUAL_TO_OPERATION + b2 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("dev_uuid") + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid" + SimpleComparison.EQUAL_TO_OPERATION + e("u32_max_load"));
    }

    private void o() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        tXCDRExtInfo.url = this.c;
        String c = TXCStatus.c(this.x, 7012);
        long b2 = TXCStatus.b(this.x, 7009);
        long b3 = TXCStatus.b(this.x, 7010);
        if (b3 != -1) {
            b3 -= b2;
        }
        long b4 = TXCStatus.b(this.x, 7011);
        if (b4 != -1) {
            b4 -= b2;
        }
        long b5 = TXCStatus.b(this.x, 7013);
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.P, com.tencent.liteav.basic.datareport.a.al, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u64_timestamp", utcTimeTick);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_device_type", (String) this.f986b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_network_type", e("u32_network_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_dns_time", b3);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_connect_server_time", b4);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_server_ip", c);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_video_resolution", this.e | (this.d << 16));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_audio_samplerate", this.g);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_video_bitrate", this.f);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_user_id", (String) this.f986b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_package_name", (String) this.f986b.get("str_package_name"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.P, "u32_channel_type", b5);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "dev_uuid", (String) this.f986b.get("dev_uuid"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.P, "str_nearest_ip_list", TXCStatus.c(this.x, 7019));
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.P);
        String str2 = f985a;
        TXCLog.d(str2, "report evt 40001: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url" + SimpleComparison.EQUAL_TO_OPERATION + this.c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("str_device_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type" + SimpleComparison.EQUAL_TO_OPERATION + e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time" + SimpleComparison.EQUAL_TO_OPERATION + b3 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_connect_server_time" + SimpleComparison.EQUAL_TO_OPERATION + b4 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_server_ip" + SimpleComparison.EQUAL_TO_OPERATION + c + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_video_resolution" + SimpleComparison.EQUAL_TO_OPERATION + ((this.d << 16) | this.e) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_audio_samplerate" + SimpleComparison.EQUAL_TO_OPERATION + this.g + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_video_bitrate" + SimpleComparison.EQUAL_TO_OPERATION + this.f + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("str_user_id") + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("str_package_name") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type" + SimpleComparison.EQUAL_TO_OPERATION + b5 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("dev_uuid") + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid" + SimpleComparison.EQUAL_TO_OPERATION + e("u32_max_load"));
    }

    private void p() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        tXCDRExtInfo.url = this.c;
        long b2 = TXCStatus.b(this.x, 7009);
        long b3 = TXCStatus.b(this.x, 7013);
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.R, com.tencent.liteav.basic.datareport.a.al, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.R, "u64_timestamp", utcTimeTick);
        long timeTick = (TXCTimeUtil.getTimeTick() - b2) / 1000;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.R, "u32_result", timeTick);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.R, "str_user_id", (String) this.f986b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.R, "str_package_name", (String) this.f986b.get("str_package_name"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.R, "u32_channel_type", b3);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.R, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.R, "dev_uuid", (String) this.f986b.get("dev_uuid"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.R, "u32_ip_count_quic", String.valueOf(TXCStatus.d(this.x, 7016)));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.R, "u32_connect_count_quic", String.valueOf(TXCStatus.d(this.x, 7017)));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.R, "u32_connect_count_tcp", String.valueOf(TXCStatus.d(this.x, 7018)));
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.R);
        String str2 = f985a;
        TXCLog.d(str2, "report evt 40002: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url" + SimpleComparison.EQUAL_TO_OPERATION + this.c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_result" + SimpleComparison.EQUAL_TO_OPERATION + timeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("str_user_id") + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("str_package_name") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type" + SimpleComparison.EQUAL_TO_OPERATION + b3 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version" + SimpleComparison.EQUAL_TO_OPERATION + this.i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid" + SimpleComparison.EQUAL_TO_OPERATION + this.f986b.get("dev_uuid"));
    }

    private void q() {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = true;
        tXCDRExtInfo.url = this.c;
        int[] a2 = com.tencent.liteav.basic.util.b.a();
        int i = a2[0];
        int i2 = a2[1];
        int b2 = com.tencent.liteav.basic.util.b.b();
        long b3 = TXCStatus.b(this.x, 7013);
        int d = TXCStatus.d(this.x, 7004);
        int d2 = TXCStatus.d(this.x, 7003);
        double e = TXCStatus.e(this.x, 4001);
        int d3 = TXCStatus.d(this.x, 7005);
        int d4 = TXCStatus.d(this.x, 7002);
        int d5 = TXCStatus.d(this.x, 7001);
        int d6 = TXCStatus.d(this.x, 4004);
        String c = TXCStatus.c(this.x, 7012);
        String c2 = TXCStatus.c(this.x, 7014);
        String c3 = TXCStatus.c(this.x, 7015);
        String c4 = TXCStatus.c(this.x, 3001);
        long b4 = TXCStatus.b(this.x, 3002);
        double e2 = TXCStatus.e(this.x, 3003);
        int d7 = TXCStatus.d(this.x, 7020);
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.Q, com.tencent.liteav.basic.datareport.a.al, tXCDRExtInfo);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_avg_audio_bitrate", d4);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_avg_video_bitrate", d5);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_avg_net_speed", d2 + d);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_fps", (int) e);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_avg_cache_size", d3);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_cpu_usage", i2);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_app_cpu_usage", i);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_app_mem_usage", b2);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_channel_type", b3);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_device_type", (String) this.f986b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_hw_enc", d6);
        try {
            if (!(this.h == null || com.tencent.liteav.basic.util.b.c(this.h) != 1 || (wifiManager = (WifiManager) this.h.getSystemService(AopConstants.WIFI)) == null || (connectionInfo = wifiManager.getConnectionInfo()) == null)) {
                TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_wifi_ssid", connectionInfo.getSSID());
                TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_wifi_signal_strength", WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 32));
                TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_wifi_link_speed", connectionInfo.getLinkSpeed());
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_server_ip", c);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_quic_connection_id", c2);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_quic_connection_stats", c3);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Q, "str_beauty_stats", c4);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_send_strategy", d7);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_preprocess_timecost", b4);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Q, "u32_preprocess_fps_out", (int) e2);
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.Q);
    }

    private int e(String str) {
        Number number = (Number) this.f986b.get(str);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    private void r() {
        this.m = false;
        this.n = 0L;
        this.f986b.put("str_user_id", com.tencent.liteav.basic.util.b.a(this.h));
        this.f986b.put("str_device_type", com.tencent.liteav.basic.util.b.c());
        this.f986b.put("str_device_type", com.tencent.liteav.basic.util.b.c());
        this.f986b.put("u32_network_type", Integer.valueOf(com.tencent.liteav.basic.util.b.c(this.h)));
        this.f986b.put("token", com.tencent.liteav.basic.util.b.d());
        this.f986b.put("str_package_name", com.tencent.liteav.basic.util.b.b(this.h));
        this.f986b.put("dev_uuid", com.tencent.liteav.basic.util.b.d(this.h));
    }

    private void b(boolean z) {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.X, com.tencent.liteav.basic.datareport.a.am, tXCDRExtInfo);
        this.u = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "u64_timestamp", String.valueOf(this.u));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "str_device_type", (String) this.f986b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_network_type", e("u32_network_type"));
        long b2 = TXCStatus.b(this.x, 7107);
        long b3 = TXCStatus.b(this.x, 7108);
        if (b3 != -1) {
            b3 -= b2;
        }
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_dns_time", z ? b3 : -1L);
        String c = TXCStatus.c(this.x, 7110);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_server_ip", z ? c : "");
        long b4 = TXCStatus.b(this.x, 7109);
        if (b4 != -1) {
            b4 -= b2;
        }
        long j = b4;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_connect_server_time", z ? j : -1L);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_stream_begin", -1L);
        this.j = TXCStatus.b(this.x, 6001) - b2;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_first_i_frame", this.j);
        long b5 = TXCStatus.b(this.x, 7103) - b2;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_first_frame_down", b5);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "str_user_id", (String) this.f986b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "str_package_name", (String) this.f986b.get("str_package_name"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "dev_uuid", (String) this.f986b.get("dev_uuid"));
        int d = TXCStatus.d(this.x, TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_max_cache_time", String.valueOf(d));
        int d2 = TXCStatus.d(this.x, TXLiveConstants.PLAY_EVT_GET_MESSAGE);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_min_cache_time", String.valueOf(d2));
        int d3 = TXCStatus.d(this.x, 7105);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "u64_err_code", String.valueOf(d3));
        String c2 = TXCStatus.c(this.x, 7106);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "str_err_info", c2);
        int d4 = TXCStatus.d(this.x, 7112);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_link_type", String.valueOf(d4));
        int d5 = TXCStatus.d(this.x, 7111);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.X, "u32_channel_type", String.valueOf(d5));
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.X);
        String str2 = f985a;
        TXCLog.d(str2, "report evt 40501: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + this.u + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_device_type")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type" + SimpleComparison.EQUAL_TO_OPERATION + e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time" + SimpleComparison.EQUAL_TO_OPERATION + b3 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_server_ip" + SimpleComparison.EQUAL_TO_OPERATION + c + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_connect_server_time" + SimpleComparison.EQUAL_TO_OPERATION + j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_stream_begin=-1 u32_first_i_frame" + SimpleComparison.EQUAL_TO_OPERATION + this.j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_first_frame_down" + SimpleComparison.EQUAL_TO_OPERATION + b5 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_user_id")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_package_name")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version" + SimpleComparison.EQUAL_TO_OPERATION + this.i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("dev_uuid")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_max_cache_time" + SimpleComparison.EQUAL_TO_OPERATION + d + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_min_cache_time" + SimpleComparison.EQUAL_TO_OPERATION + d2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_err_code" + SimpleComparison.EQUAL_TO_OPERATION + d3 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_err_info" + SimpleComparison.EQUAL_TO_OPERATION + c2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_link_type" + SimpleComparison.EQUAL_TO_OPERATION + d4 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type" + SimpleComparison.EQUAL_TO_OPERATION + d5);
    }

    private void s() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.Z, com.tencent.liteav.basic.datareport.a.am, tXCDRExtInfo);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_begin_timestamp", String.valueOf(this.u));
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_end_timestamp", utcTimeTick);
        long j = (utcTimeTick - this.u) / 1000;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_playtime", j);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "str_device_type", (String) this.f986b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_network_type", e("u32_network_type"));
        String c = TXCStatus.c(this.x, 7110);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_server_ip", c);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "str_user_id", (String) this.f986b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "str_package_name", (String) this.f986b.get("str_package_name"));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "dev_uuid", (String) this.f986b.get("dev_uuid"));
        long b2 = TXCStatus.b(this.x, 6003);
        long b3 = TXCStatus.b(this.x, 6005);
        long b4 = TXCStatus.b(this.x, 6006);
        long j2 = 0;
        if (b2 > 0) {
            j2 = b4 / b2;
        }
        long j3 = j2;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_block_count", b2);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_block_duration_max", b3);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_block_duration_avg", j3);
        long b5 = TXCStatus.b(this.x, 6009);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_jitter_cache_max", b5);
        long b6 = TXCStatus.b(this.x, 6008);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_jitter_cache_avg", b6);
        long b7 = TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_PLAY_LOADING);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Z, "u64_audio_cache_avg", b7);
        int d = TXCStatus.d(this.x, 7112);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_link_type", String.valueOf(d));
        long d2 = TXCStatus.d(this.x, 2001);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_avg_load", String.valueOf(d2));
        long d3 = TXCStatus.d(this.x, 2002);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_load_cnt", String.valueOf(d3));
        long d4 = TXCStatus.d(this.x, 2003);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_max_load", String.valueOf(d4));
        int d5 = TXCStatus.d(this.x, 7111);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_channel_type", String.valueOf(d5));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_ip_count_quic", String.valueOf(TXCStatus.d(this.x, 7116)));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_connect_count_quic", String.valueOf(TXCStatus.d(this.x, 7117)));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Z, "u32_connect_count_tcp", String.valueOf(TXCStatus.d(this.x, 7118)));
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.Z);
        TXCLog.d(f985a, "report evt 40502: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url" + SimpleComparison.EQUAL_TO_OPERATION + this.c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_begin_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + this.u + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_end_timestamp" + SimpleComparison.EQUAL_TO_OPERATION + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_playtime" + SimpleComparison.EQUAL_TO_OPERATION + j + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_device_type")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type" + SimpleComparison.EQUAL_TO_OPERATION + e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_server_ip" + SimpleComparison.EQUAL_TO_OPERATION + c + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_user_id")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("str_package_name")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version" + SimpleComparison.EQUAL_TO_OPERATION + this.i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid" + SimpleComparison.EQUAL_TO_OPERATION + ((String) this.f986b.get("dev_uuid")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_block_count" + SimpleComparison.EQUAL_TO_OPERATION + b2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_block_duration_max" + SimpleComparison.EQUAL_TO_OPERATION + b3 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_block_duration_avg" + SimpleComparison.EQUAL_TO_OPERATION + j3 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_jitter_cache_max" + SimpleComparison.EQUAL_TO_OPERATION + b5 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_jitter_cache_avg" + SimpleComparison.EQUAL_TO_OPERATION + b6 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_audio_cache_avg" + SimpleComparison.EQUAL_TO_OPERATION + b7 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_link_type" + SimpleComparison.EQUAL_TO_OPERATION + d + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_avg_load" + SimpleComparison.EQUAL_TO_OPERATION + d2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_load_cnt" + SimpleComparison.EQUAL_TO_OPERATION + d3 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_max_load" + SimpleComparison.EQUAL_TO_OPERATION + d4 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type" + SimpleComparison.EQUAL_TO_OPERATION + d5);
    }

    private void t() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = true;
        String str = (String) this.f986b.get("token");
        TXCDRApi.InitEvent(this.h, str, com.tencent.liteav.basic.datareport.a.Y, com.tencent.liteav.basic.datareport.a.am, tXCDRExtInfo);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_net_speed", TXCStatus.d(this.x, 7102) + TXCStatus.d(this.x, 7101));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_fps", (int) TXCStatus.e(this.x, 6002));
        long b2 = TXCStatus.b(this.x, 6004);
        long j = this.l;
        if (j == -1) {
            TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_video_block_count", 0L);
        } else if (b2 >= j) {
            TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_video_block_count", b2 - j);
        } else {
            TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_video_block_count", 0L);
        }
        this.l = b2;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_video_cache_count", TXCStatus.b(this.x, TXLiveConstants.PLAY_EVT_PLAY_END));
        int[] a2 = com.tencent.liteav.basic.util.b.a();
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_cpu_usage", a2[1]);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_app_cpu_usage", a2[0]);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_app_mem_usage", com.tencent.liteav.basic.util.b.b());
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Y, "str_app_version", this.i);
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Y, "str_device_type", (String) this.f986b.get("str_device_type"));
        int i = 2;
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_video_decode_type", TXCStatus.d(this.x, TbsReaderView.ReaderCallback.SHOW_BAR) == 0 ? 2 : 1);
        if (TXCStatus.d(this.x, TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC) != 0) {
            i = 1;
        }
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_audio_decode_type", i);
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_network_type", e("u32_network_type"));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_video_cache_time", TXCStatus.d(this.x, 6007));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_audio_cache_time", TXCStatus.d(this.x, TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_audio_jitter", TXCStatus.d(this.x, TXLiveConstants.PLAY_EVT_CHANGE_ROTATION));
        TXCDRApi.txSetEventIntValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_audio_drop", TXCStatus.d(this.x, TXLiveConstants.PLAY_EVT_VOD_LOADING_END));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Y, "u64_playtime", String.valueOf((TXCTimeUtil.getUtcTimeTick() - this.u) / 1000));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_link_type", String.valueOf(TXCStatus.d(this.x, 7112)));
        TXCDRApi.txSetEventValue(str, com.tencent.liteav.basic.datareport.a.Y, "u32_channel_type", String.valueOf(TXCStatus.d(this.x, 7111)));
        TXCDRApi.nativeReportEvent(str, com.tencent.liteav.basic.datareport.a.Y);
    }
}
