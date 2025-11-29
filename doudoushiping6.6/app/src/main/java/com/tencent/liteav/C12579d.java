package com.tencent.liteav;

import android.content.Context;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.alipay.p066b.p067a.p068a.p074e.p075a.C2708a;
import com.alipay.sdk.app.OpenAuthTask;
import com.google.android.exoplayer2.C6240h;
import com.one.cucumber.constants.C8911g;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.datareport.TXCDRExtInfo;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.TXCStatus;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.network.p382a.C12857b;
import com.tencent.liteav.network.p382a.C12862e;
import com.tencent.liteav.network.p382a.p383a.C12853a;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.smtt.sdk.TbsReaderView;
import com.tomatolive.library.utils.ConstantUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.tencent.liteav.d */
/* loaded from: classes5.dex */
public class C12579d {

    /* renamed from: a */
    private static String f43407a = "TXCDataReport";

    /* renamed from: w */
    private static HashMap<String, EnumC12581a> f43408w = new HashMap<>();

    /* renamed from: c */
    private String f43410c;

    /* renamed from: d */
    private int f43411d;

    /* renamed from: e */
    private int f43412e;

    /* renamed from: f */
    private int f43413f;

    /* renamed from: g */
    private int f43414g;

    /* renamed from: h */
    private Context f43415h;

    /* renamed from: j */
    private long f43417j;

    /* renamed from: k */
    private int f43418k;

    /* renamed from: l */
    private long f43419l;

    /* renamed from: m */
    private boolean f43420m;

    /* renamed from: n */
    private long f43421n;

    /* renamed from: u */
    private long f43428u;

    /* renamed from: v */
    private String f43429v;

    /* renamed from: p */
    private boolean f43423p = false;

    /* renamed from: q */
    private long f43424q = 0;

    /* renamed from: r */
    private long f43425r = 0;

    /* renamed from: s */
    private long f43426s = 0;

    /* renamed from: t */
    private long f43427t = 0;

    /* renamed from: x */
    private String f43430x = "";

    /* renamed from: b */
    private HashMap f43409b = new HashMap(100);

    /* renamed from: i */
    private String f43416i = TXCCommonUtil.getAppVersion();

    /* renamed from: o */
    private int f43422o = 5000;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.d$a */
    /* loaded from: classes5.dex */
    public enum EnumC12581a {
        PENDING,
        CONFIRM,
        NEGATIVE
    }

    public C12579d(Context context) {
        this.f43428u = 0L;
        this.f43415h = context.getApplicationContext();
        this.f43428u = 0L;
    }

    /* renamed from: a */
    public void m29387a() {
        m29360r();
        this.f43419l = -1L;
        this.f43424q = System.currentTimeMillis();
    }

    /* renamed from: b */
    public void m29382b() {
        if (this.f43420m) {
            m29362p();
            return;
        }
        String str = f43407a;
        TXCLog.m29916e(str, "push " + this.f43410c + " failed!");
        m29364n();
    }

    /* renamed from: c */
    public void m29378c() {
        if (!this.f43420m) {
            String str = f43407a;
            TXCLog.m29916e(str, "play " + this.f43410c + " failed");
            if (this.f43423p) {
                m29379b(false);
            } else {
                m29368j();
            }
        } else if (this.f43423p) {
            m29359s();
        } else {
            m29367k();
        }
        if (this.f43423p) {
            m29365m();
        }
    }

    /* renamed from: a */
    public void m29383a(boolean z) {
        this.f43423p = z;
    }

    /* renamed from: a */
    public void m29384a(String str) {
        this.f43410c = str;
        m29380b(str);
    }

    /* renamed from: b */
    public void m29380b(String str) {
        if (str != null) {
            this.f43429v = str;
        }
    }

    /* renamed from: d */
    protected EnumC12581a m29376d() {
        Uri parse;
        try {
            parse = Uri.parse(this.f43429v);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (parse == null) {
            return EnumC12581a.PENDING;
        }
        final String host = parse.getHost();
        if (TextUtils.isEmpty(host)) {
            return EnumC12581a.PENDING;
        }
        String scheme = parse.getScheme();
        if (scheme == null) {
            return EnumC12581a.PENDING;
        }
        if (!scheme.equals("rtmp") && !scheme.equals("http") && !scheme.equals("https")) {
            return EnumC12581a.PENDING;
        }
        if (m29377c(host)) {
            return EnumC12581a.CONFIRM;
        }
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        if (queryParameterNames != null && (queryParameterNames.contains("bizid") || queryParameterNames.contains("txTime") || queryParameterNames.contains("txSecret"))) {
            return EnumC12581a.CONFIRM;
        }
        if (f43408w.containsKey(host)) {
            return f43408w.get(host);
        }
        f43408w.put(host, EnumC12581a.PENDING);
        new Thread(new Runnable() { // from class: com.tencent.liteav.d.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C12862e[] a = C12853a.m28182c().mo28169a(new C12857b(host, true), null);
                    int length = a.length;
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        C12862e eVar = a[i];
                        if (eVar.m28168a() && C12579d.m29377c(eVar.f44802a)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                    C12579d.f43408w.put(host, z ? EnumC12581a.CONFIRM : EnumC12581a.NEGATIVE);
                    String str = C12579d.f43407a;
                    TXCLog.m29917d(str, host + " isTencent " + z);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }).start();
        return EnumC12581a.PENDING;
    }

    /* renamed from: c */
    protected static boolean m29377c(String str) {
        if (str == null || !str.contains("myqcloud")) {
            return C12451b.m29990a().m29983a(str);
        }
        return true;
    }

    /* renamed from: d */
    public void m29375d(String str) {
        this.f43430x = str;
    }

    /* renamed from: a */
    public void m29385a(int i, int i2) {
        this.f43411d = i;
        this.f43412e = i2;
    }

    /* renamed from: a */
    public void m29386a(int i) {
        this.f43413f = i;
    }

    /* renamed from: b */
    public void m29381b(int i) {
        this.f43414g = i;
    }

    /* renamed from: e */
    public void m29374e() {
        if (!this.f43420m && !TextUtils.isEmpty(TXCStatus.m29907c(this.f43430x, 7012))) {
            m29363o();
            this.f43420m = true;
        }
        if (this.f43421n <= 0) {
            this.f43421n = TXCTimeUtil.getTimeTick();
        }
        if (this.f43420m && TXCTimeUtil.getTimeTick() - this.f43421n > C6240h.f19327a) {
            m29361q();
            this.f43421n = TXCTimeUtil.getTimeTick();
        }
    }

    /* renamed from: f */
    public void m29372f() {
        if (!this.f43420m) {
            long b = TXCStatus.m29908b(this.f43430x, 6001);
            long b2 = TXCStatus.m29908b(this.f43430x, 7104);
            if (!(b == 0 && b2 == 0)) {
                if (this.f43423p) {
                    m29379b(true);
                } else {
                    m29369i();
                }
                this.f43422o = 5000;
                this.f43420m = true;
            }
            String c = TXCStatus.m29907c(this.f43430x, 7119);
            if (c != null) {
                m29380b(c);
            }
        }
        if (this.f43421n <= 0) {
            this.f43421n = TXCTimeUtil.getTimeTick();
        }
        if (this.f43420m && TXCTimeUtil.getTimeTick() > this.f43421n + this.f43422o) {
            if (this.f43423p) {
                m29358t();
                this.f43422o = 5000;
            } else if (m29376d() != EnumC12581a.NEGATIVE) {
                m29366l();
                this.f43422o = TXCDRApi.getStatusReportInterval();
                if (this.f43422o < 5000) {
                    this.f43422o = 5000;
                }
                if (this.f43422o > 300000) {
                    this.f43422o = C2708a.f5299a;
                }
            } else {
                return;
            }
            this.f43419l = TXCStatus.m29908b(this.f43430x, 6004);
            this.f43421n = TXCTimeUtil.getTimeTick();
        }
    }

    /* renamed from: i */
    private void m29369i() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.f43410c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42405U, C12415a.f42450am, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u64_timestamp", utcTimeTick);
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "str_device_type", (String) this.f43409b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_network_type", m29373e("u32_network_type"));
        long b = TXCStatus.m29908b(this.f43430x, 7107);
        long b2 = TXCStatus.m29908b(this.f43430x, 7108);
        if (b2 != -1) {
            b2 -= b;
        }
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_dns_time", b2);
        String c = TXCStatus.m29907c(this.f43430x, 7110);
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "u32_server_ip", c);
        long b3 = TXCStatus.m29908b(this.f43430x, 7109);
        if (b3 != -1) {
            b3 -= b;
        }
        long j = b3;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_connect_server_time", j);
        long j2 = b2;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_stream_begin", -1L);
        this.f43417j = TXCStatus.m29908b(this.f43430x, 6001) - b;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_first_i_frame", this.f43417j);
        long b4 = TXCStatus.m29908b(this.f43430x, 7103) - b;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_first_frame_down", b4);
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "str_user_id", (String) this.f43409b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "str_package_name", (String) this.f43409b.get("str_package_name"));
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "dev_uuid", (String) this.f43409b.get("dev_uuid"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_isp2p", this.f43418k);
        TXCDRApi.nativeReportEvent(str, C12415a.f42405U);
        String str2 = f43407a;
        TXCLog.m29917d(str2, "report evt 40101: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp=" + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type=" + ((String) this.f43409b.get("str_device_type")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type=" + m29373e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time=" + j2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_server_ip=" + c + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_connect_server_time=" + j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_stream_begin=-1 u32_first_i_frame=" + this.f43417j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_first_frame_down=" + b4 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id=" + ((String) this.f43409b.get("str_user_id")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name=" + ((String) this.f43409b.get("str_package_name")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version=" + this.f43416i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid=" + ((String) this.f43409b.get("dev_uuid")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_isp2p=" + this.f43418k);
    }

    /* renamed from: j */
    private void m29368j() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.f43410c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42405U, C12415a.f42450am, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u64_timestamp", utcTimeTick);
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "str_device_type", (String) this.f43409b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_network_type", m29373e("u32_network_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_dns_time", -1L);
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "u32_server_ip", "");
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_connect_server_time", -1L);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_stream_begin", -1L);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_first_i_frame", -1L);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_first_frame_down", -1L);
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "str_user_id", (String) this.f43409b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "str_package_name", (String) this.f43409b.get("str_package_name"));
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42405U, "dev_uuid", (String) this.f43409b.get("dev_uuid"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42405U, "u32_isp2p", this.f43418k);
        TXCDRApi.nativeReportEvent(str, C12415a.f42405U);
        String str2 = f43407a;
        TXCLog.m29917d(str2, "report evt 40101: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp=" + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type=" + ((String) this.f43409b.get("str_device_type")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type=" + m29373e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time=-1 u32_server_ip= u32_connect_server_time=-1 u32_stream_begin=-1 u32_first_i_frame=-1 u32_first_frame_down=-1 str_user_id=" + ((String) this.f43409b.get("str_user_id")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name=" + ((String) this.f43409b.get("str_package_name")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version=" + this.f43416i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid=" + ((String) this.f43409b.get("dev_uuid")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_isp2p=" + this.f43418k);
    }

    /* renamed from: k */
    private void m29367k() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.f43410c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42407W, C12415a.f42450am, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u64_timestamp", utcTimeTick);
        long timeTick = (TXCTimeUtil.getTimeTick() - TXCStatus.m29908b(this.f43430x, 7107)) / 1000;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_result", timeTick);
        long b = TXCStatus.m29908b(this.f43430x, 6003);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_avg_block_time", b);
        TXCDRApi.txSetEventValue(str, C12415a.f42407W, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_isp2p", this.f43418k);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_avg_load", TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_CONNECT_SUCC));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_load_cnt", TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_RTMP_STREAM_BEGIN));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_max_load", TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_first_i_frame", this.f43417j);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_speed_cnt", TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_PLAY_BEGIN));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_nodata_cnt", TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_PLAY_PROGRESS));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_avg_cache_time", TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_PLAY_LOADING));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42407W, "u32_is_real_time", TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER));
        TXCDRApi.nativeReportEvent(str, C12415a.f42407W);
        String str2 = f43407a;
        TXCLog.m29917d(str2, "report evt 40102: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url=" + this.f43410c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp=" + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_result=" + timeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_avg_block_time=" + b + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version=" + this.f43416i + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_isp2p=" + this.f43418k + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_avg_load=" + TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_CONNECT_SUCC) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_load_cnt=" + TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_RTMP_STREAM_BEGIN) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_max_load=" + TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_first_i_frame=" + this.f43417j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_speed_cnt=" + TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_PLAY_BEGIN) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_nodata_cnt=" + TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_PLAY_PROGRESS) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_avg_cache_time=" + TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_PLAY_LOADING) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_is_real_time=" + TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_START_VIDEO_DECODER));
    }

    /* renamed from: l */
    private void m29366l() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.f43410c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = true;
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42406V, C12415a.f42450am, tXCDRExtInfo);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_avg_net_speed", TXCStatus.m29906d(this.f43430x, 7102) + TXCStatus.m29906d(this.f43430x, 7101));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_fps", (int) TXCStatus.m29905e(this.f43430x, 6002));
        long b = TXCStatus.m29908b(this.f43430x, 6004);
        long j = this.f43419l;
        if (j == -1) {
            TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_avg_block_count", 0L);
        } else if (b >= j) {
            TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_avg_block_count", b - this.f43419l);
        } else {
            TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_avg_block_count", 0L);
        }
        this.f43419l = b;
        int[] a = C12462b.m29896a();
        int b2 = C12462b.m29883b();
        long b3 = TXCStatus.m29908b(this.f43430x, 2006);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_avg_cache_count", b3);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_cpu_usage", a[1]);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_app_cpu_usage", a[0]);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_app_mem_usage", b2);
        TXCDRApi.txSetEventValue(str, C12415a.f42406V, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42406V, "u32_isp2p", this.f43418k);
        TXCDRApi.nativeReportEvent(str, C12415a.f42406V);
        if (this.f43423p) {
            this.f43427t++;
            this.f43426s += b3;
            if (b3 > this.f43425r) {
                this.f43425r = b3;
            }
        }
    }

    /* renamed from: m */
    private void m29365m() {
        HashMap hashMap = new HashMap();
        String c = TXCStatus.m29907c(this.f43430x, 7113);
        String c2 = TXCStatus.m29907c(this.f43430x, 7114);
        String c3 = TXCStatus.m29907c(this.f43430x, 7115);
        int d = TXCStatus.m29906d(this.f43430x, 7105);
        String c4 = TXCStatus.m29907c(this.f43430x, 7106);
        int d2 = TXCStatus.m29906d(this.f43430x, 7111);
        hashMap.put("stream_url", c);
        hashMap.put("stream_id", c2);
        hashMap.put("bizid", c3);
        hashMap.put("err_code", String.valueOf(d));
        hashMap.put("err_info", c4);
        hashMap.put("channel_type", String.valueOf(d2));
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.f43424q;
        hashMap.put(C8911g.f29002L, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new Date(this.f43424q)));
        hashMap.put("end_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(new Date(currentTimeMillis)));
        hashMap.put("total_time", String.valueOf(j));
        long b = TXCStatus.m29908b(this.f43430x, 6003);
        long b2 = TXCStatus.m29908b(this.f43430x, 6006);
        long b3 = TXCStatus.m29908b(this.f43430x, 6005);
        long j2 = b != 0 ? b2 / b : 0L;
        hashMap.put("block_count", String.valueOf(b));
        hashMap.put("block_duration_max", String.valueOf(b3));
        hashMap.put("block_duration_avg", String.valueOf(j2));
        long j3 = this.f43427t;
        long j4 = j3 != 0 ? this.f43426s / j3 : 0L;
        hashMap.put("jitter_cache_max", String.valueOf(this.f43425r));
        hashMap.put("jitter_cache_avg", String.valueOf(j4));
        String txCreateToken = TXCDRApi.txCreateToken();
        int i = C12415a.f42443af;
        int i2 = C12415a.f42449al;
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.command_id_comment = "LINKMIC";
        TXCDRApi.InitEvent(this.f43415h, txCreateToken, i, i2, tXCDRExtInfo);
        String str = f43407a;
        TXCLog.m29917d(str, "report evt 40402: token=" + txCreateToken);
        for (Map.Entry entry : hashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            String str4 = f43407a;
            TXCLog.m29916e(str4, "RealTimePlayStatisticInfo: " + str2 + " = " + str3);
            if (!(str2 == null || str2.length() <= 0 || str3 == null)) {
                TXCDRApi.txSetEventValue(txCreateToken, i, str2, str3);
            }
        }
        TXCDRApi.nativeReportEvent(txCreateToken, i);
        this.f43423p = false;
        this.f43424q = 0L;
        this.f43427t = 0L;
        this.f43426s = 0L;
        this.f43425r = 0L;
    }

    /* renamed from: n */
    private void m29364n() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        tXCDRExtInfo.url = this.f43410c;
        long b = TXCStatus.m29908b(this.f43430x, 7013);
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42400P, C12415a.f42449al, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u64_timestamp", TXCTimeUtil.getUtcTimeTick());
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_device_type", (String) this.f43409b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_network_type", m29373e("u32_network_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_dns_time", -1L);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_connect_server_time", -1L);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "u32_server_ip", "");
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_video_resolution", (this.f43411d << 16) | this.f43412e);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_audio_samplerate", this.f43414g);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_video_bitrate", this.f43413f);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_user_id", (String) this.f43409b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_package_name", (String) this.f43409b.get("str_package_name"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_channel_type", b);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "dev_uuid", (String) this.f43409b.get("dev_uuid"));
        TXCDRApi.nativeReportEvent(str, C12415a.f42400P);
        String str2 = f43407a;
        TXCLog.m29917d(str2, "report evt 40001: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url=" + this.f43410c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp=" + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type=" + this.f43409b.get("str_device_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type=" + m29373e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time=-1 u32_connect_server_time=-1 u32_server_ip= u32_video_resolution=" + ((this.f43411d << 16) | this.f43412e) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_audio_samplerate=" + this.f43414g + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_video_bitrate=" + this.f43413f + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id=" + this.f43409b.get("str_user_id") + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name=" + this.f43409b.get("str_package_name") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type=" + b + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version=" + this.f43409b.get("dev_uuid") + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid=" + m29373e("u32_max_load"));
    }

    /* renamed from: o */
    private void m29363o() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        tXCDRExtInfo.url = this.f43410c;
        String c = TXCStatus.m29907c(this.f43430x, 7012);
        long b = TXCStatus.m29908b(this.f43430x, 7009);
        long b2 = TXCStatus.m29908b(this.f43430x, 7010);
        if (b2 != -1) {
            b2 -= b;
        }
        long b3 = TXCStatus.m29908b(this.f43430x, 7011);
        if (b3 != -1) {
            b3 -= b;
        }
        long b4 = TXCStatus.m29908b(this.f43430x, 7013);
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42400P, C12415a.f42449al, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u64_timestamp", utcTimeTick);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_device_type", (String) this.f43409b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_network_type", m29373e("u32_network_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_dns_time", b2);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_connect_server_time", b3);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "u32_server_ip", c);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_video_resolution", this.f43412e | (this.f43411d << 16));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_audio_samplerate", this.f43414g);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_video_bitrate", this.f43413f);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_user_id", (String) this.f43409b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_package_name", (String) this.f43409b.get("str_package_name"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42400P, "u32_channel_type", b4);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "dev_uuid", (String) this.f43409b.get("dev_uuid"));
        TXCDRApi.txSetEventValue(str, C12415a.f42400P, "str_nearest_ip_list", TXCStatus.m29907c(this.f43430x, 7019));
        TXCDRApi.nativeReportEvent(str, C12415a.f42400P);
        String str2 = f43407a;
        TXCLog.m29917d(str2, "report evt 40001: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url=" + this.f43410c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp=" + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type=" + this.f43409b.get("str_device_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type=" + m29373e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time=" + b2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_connect_server_time=" + b3 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_server_ip=" + c + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_video_resolution=" + ((this.f43411d << 16) | this.f43412e) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_audio_samplerate=" + this.f43414g + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_video_bitrate=" + this.f43413f + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id=" + this.f43409b.get("str_user_id") + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name=" + this.f43409b.get("str_package_name") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type=" + b4 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version=" + this.f43409b.get("dev_uuid") + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid=" + m29373e("u32_max_load"));
    }

    /* renamed from: p */
    private void m29362p() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        tXCDRExtInfo.url = this.f43410c;
        long b = TXCStatus.m29908b(this.f43430x, 7009);
        long b2 = TXCStatus.m29908b(this.f43430x, 7013);
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42402R, C12415a.f42449al, tXCDRExtInfo);
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, C12415a.f42402R, "u64_timestamp", utcTimeTick);
        long timeTick = (TXCTimeUtil.getTimeTick() - b) / 1000;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42402R, "u32_result", timeTick);
        TXCDRApi.txSetEventValue(str, C12415a.f42402R, "str_user_id", (String) this.f43409b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, C12415a.f42402R, "str_package_name", (String) this.f43409b.get("str_package_name"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42402R, "u32_channel_type", b2);
        TXCDRApi.txSetEventValue(str, C12415a.f42402R, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42402R, "dev_uuid", (String) this.f43409b.get("dev_uuid"));
        TXCDRApi.txSetEventValue(str, C12415a.f42402R, "u32_ip_count_quic", String.valueOf(TXCStatus.m29906d(this.f43430x, 7016)));
        TXCDRApi.txSetEventValue(str, C12415a.f42402R, "u32_connect_count_quic", String.valueOf(TXCStatus.m29906d(this.f43430x, 7017)));
        TXCDRApi.txSetEventValue(str, C12415a.f42402R, "u32_connect_count_tcp", String.valueOf(TXCStatus.m29906d(this.f43430x, 7018)));
        TXCDRApi.nativeReportEvent(str, C12415a.f42402R);
        String str2 = f43407a;
        TXCLog.m29917d(str2, "report evt 40002: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url=" + this.f43410c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp=" + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_result=" + timeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id=" + this.f43409b.get("str_user_id") + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name=" + this.f43409b.get("str_package_name") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type=" + b2 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version=" + this.f43416i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid=" + this.f43409b.get("dev_uuid"));
    }

    /* renamed from: q */
    private void m29361q() {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = true;
        tXCDRExtInfo.url = this.f43410c;
        int[] a = C12462b.m29896a();
        int i = a[0];
        int i2 = a[1];
        int b = C12462b.m29883b();
        long b2 = TXCStatus.m29908b(this.f43430x, 7013);
        int d = TXCStatus.m29906d(this.f43430x, 7004);
        int d2 = TXCStatus.m29906d(this.f43430x, 7003);
        double e = TXCStatus.m29905e(this.f43430x, OpenAuthTask.f5401c);
        int d3 = TXCStatus.m29906d(this.f43430x, 7005);
        int d4 = TXCStatus.m29906d(this.f43430x, 7002);
        int d5 = TXCStatus.m29906d(this.f43430x, 7001);
        int d6 = TXCStatus.m29906d(this.f43430x, 4004);
        String c = TXCStatus.m29907c(this.f43430x, 7012);
        String c2 = TXCStatus.m29907c(this.f43430x, 7014);
        String c3 = TXCStatus.m29907c(this.f43430x, 7015);
        String c4 = TXCStatus.m29907c(this.f43430x, 3001);
        long b3 = TXCStatus.m29908b(this.f43430x, 3002);
        double e2 = TXCStatus.m29905e(this.f43430x, 3003);
        int d7 = TXCStatus.m29906d(this.f43430x, 7020);
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42401Q, C12415a.f42449al, tXCDRExtInfo);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_avg_audio_bitrate", d4);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_avg_video_bitrate", d5);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_avg_net_speed", d2 + d);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_fps", (int) e);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_avg_cache_size", d3);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_cpu_usage", i2);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_app_cpu_usage", i);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_app_mem_usage", b);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_channel_type", b2);
        TXCDRApi.txSetEventValue(str, C12415a.f42401Q, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42401Q, "str_device_type", (String) this.f43409b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_hw_enc", d6);
        try {
            if (!(this.f43415h == null || C12462b.m29878c(this.f43415h) != 1 || (wifiManager = (WifiManager) this.f43415h.getSystemService(AopConstants.WIFI)) == null || (connectionInfo = wifiManager.getConnectionInfo()) == null)) {
                TXCDRApi.txSetEventValue(str, C12415a.f42401Q, "str_wifi_ssid", connectionInfo.getSSID());
                TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "str_wifi_signal_strength", WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 32));
                TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "str_wifi_link_speed", connectionInfo.getLinkSpeed());
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        TXCDRApi.txSetEventValue(str, C12415a.f42401Q, "str_server_ip", c);
        TXCDRApi.txSetEventValue(str, C12415a.f42401Q, "str_quic_connection_id", c2);
        TXCDRApi.txSetEventValue(str, C12415a.f42401Q, "str_quic_connection_stats", c3);
        TXCDRApi.txSetEventValue(str, C12415a.f42401Q, "str_beauty_stats", c4);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_send_strategy", d7);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_preprocess_timecost", b3);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42401Q, "u32_preprocess_fps_out", (int) e2);
        TXCDRApi.nativeReportEvent(str, C12415a.f42401Q);
    }

    /* renamed from: e */
    private int m29373e(String str) {
        Number number = (Number) this.f43409b.get(str);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    /* renamed from: r */
    private void m29360r() {
        this.f43420m = false;
        this.f43421n = 0L;
        this.f43409b.put("str_user_id", C12462b.m29892a(this.f43415h));
        this.f43409b.put("str_device_type", C12462b.m29879c());
        this.f43409b.put("str_device_type", C12462b.m29879c());
        this.f43409b.put("u32_network_type", Integer.valueOf(C12462b.m29878c(this.f43415h)));
        this.f43409b.put("token", C12462b.m29877d());
        this.f43409b.put("str_package_name", C12462b.m29882b(this.f43415h));
        this.f43409b.put("dev_uuid", C12462b.m29876d(this.f43415h));
    }

    /* renamed from: b */
    private void m29379b(boolean z) {
        long j;
        long j2;
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.f43410c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42408X, C12415a.f42450am, tXCDRExtInfo);
        this.f43428u = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "u64_timestamp", String.valueOf(this.f43428u));
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "str_device_type", (String) this.f43409b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42408X, "u32_network_type", m29373e("u32_network_type"));
        long b = TXCStatus.m29908b(this.f43430x, 7107);
        long b2 = TXCStatus.m29908b(this.f43430x, 7108);
        if (b2 != -1) {
            b2 -= b;
        }
        TXCDRApi.txSetEventIntValue(str, C12415a.f42408X, "u32_dns_time", z ? b2 : -1L);
        String c = TXCStatus.m29907c(this.f43430x, 7110);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "u32_server_ip", z ? c : "");
        long b3 = TXCStatus.m29908b(this.f43430x, 7109);
        if (b3 != -1) {
            b3 -= b;
        }
        int i = C12415a.f42408X;
        if (z) {
            j = b3;
            j2 = j;
        } else {
            j = b3;
            j2 = -1;
        }
        TXCDRApi.txSetEventIntValue(str, i, "u32_connect_server_time", j2);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42408X, "u32_stream_begin", -1L);
        this.f43417j = TXCStatus.m29908b(this.f43430x, 6001) - b;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42408X, "u32_first_i_frame", this.f43417j);
        long b4 = TXCStatus.m29908b(this.f43430x, 7103) - b;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42408X, "u32_first_frame_down", b4);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "str_user_id", (String) this.f43409b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "str_package_name", (String) this.f43409b.get("str_package_name"));
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "dev_uuid", (String) this.f43409b.get("dev_uuid"));
        int d = TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "u32_max_cache_time", String.valueOf(d));
        int d2 = TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_GET_MESSAGE);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "u32_min_cache_time", String.valueOf(d2));
        int d3 = TXCStatus.m29906d(this.f43430x, 7105);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "u64_err_code", String.valueOf(d3));
        String c2 = TXCStatus.m29907c(this.f43430x, 7106);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "str_err_info", c2);
        int d4 = TXCStatus.m29906d(this.f43430x, 7112);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "u32_link_type", String.valueOf(d4));
        int d5 = TXCStatus.m29906d(this.f43430x, 7111);
        TXCDRApi.txSetEventValue(str, C12415a.f42408X, "u32_channel_type", String.valueOf(d5));
        TXCDRApi.nativeReportEvent(str, C12415a.f42408X);
        String str2 = f43407a;
        TXCLog.m29917d(str2, "report evt 40501: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_timestamp=" + this.f43428u + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type=" + ((String) this.f43409b.get("str_device_type")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type=" + m29373e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_dns_time=" + b2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_server_ip=" + c + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_connect_server_time=" + j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_stream_begin=-1 u32_first_i_frame=" + this.f43417j + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_first_frame_down=" + b4 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id=" + ((String) this.f43409b.get("str_user_id")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name=" + ((String) this.f43409b.get("str_package_name")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version=" + this.f43416i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid=" + ((String) this.f43409b.get("dev_uuid")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_max_cache_time=" + d + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_min_cache_time=" + d2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_err_code=" + d3 + ConstantUtils.PLACEHOLDER_STR_ONE + "str_err_info=" + c2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_link_type=" + d4 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type=" + d5);
    }

    /* renamed from: s */
    private void m29359s() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.f43410c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = false;
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42410Z, C12415a.f42450am, tXCDRExtInfo);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u64_begin_timestamp", String.valueOf(this.f43428u));
        long utcTimeTick = TXCTimeUtil.getUtcTimeTick();
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u64_end_timestamp", utcTimeTick);
        long j = (utcTimeTick - this.f43428u) / 1000;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u64_playtime", j);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "str_device_type", (String) this.f43409b.get("str_device_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u32_network_type", m29373e("u32_network_type"));
        String c = TXCStatus.m29907c(this.f43430x, 7110);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_server_ip", c);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "str_user_id", (String) this.f43409b.get("str_user_id"));
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "str_package_name", (String) this.f43409b.get("str_package_name"));
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "dev_uuid", (String) this.f43409b.get("dev_uuid"));
        long b = TXCStatus.m29908b(this.f43430x, 6003);
        long b2 = TXCStatus.m29908b(this.f43430x, 6005);
        long b3 = TXCStatus.m29908b(this.f43430x, 6006);
        long j2 = 0;
        if (b > 0) {
            j2 = b3 / b;
        }
        long j3 = j2;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u64_block_count", b);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u64_block_duration_max", b2);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u64_block_duration_avg", j3);
        long b4 = TXCStatus.m29908b(this.f43430x, 6009);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u64_jitter_cache_max", b4);
        long b5 = TXCStatus.m29908b(this.f43430x, 6008);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u64_jitter_cache_avg", b5);
        long b6 = TXCStatus.m29908b(this.f43430x, TXLiveConstants.PLAY_EVT_PLAY_LOADING);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42410Z, "u64_audio_cache_avg", b6);
        int d = TXCStatus.m29906d(this.f43430x, 7112);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_link_type", String.valueOf(d));
        long d2 = TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_CONNECT_SUCC);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_avg_load", String.valueOf(d2));
        long d3 = TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_RTMP_STREAM_BEGIN);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_load_cnt", String.valueOf(d3));
        long d4 = TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_max_load", String.valueOf(d4));
        int d5 = TXCStatus.m29906d(this.f43430x, 7111);
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_channel_type", String.valueOf(d5));
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_ip_count_quic", String.valueOf(TXCStatus.m29906d(this.f43430x, 7116)));
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_connect_count_quic", String.valueOf(TXCStatus.m29906d(this.f43430x, 7117)));
        TXCDRApi.txSetEventValue(str, C12415a.f42410Z, "u32_connect_count_tcp", String.valueOf(TXCStatus.m29906d(this.f43430x, 7118)));
        TXCDRApi.nativeReportEvent(str, C12415a.f42410Z);
        TXCLog.m29917d(f43407a, "report evt 40502: token=" + str + ConstantUtils.PLACEHOLDER_STR_ONE + "str_stream_url=" + this.f43410c + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_begin_timestamp=" + this.f43428u + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_end_timestamp=" + utcTimeTick + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_playtime=" + j + ConstantUtils.PLACEHOLDER_STR_ONE + "str_device_type=" + ((String) this.f43409b.get("str_device_type")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_network_type=" + m29373e("u32_network_type") + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_server_ip=" + c + ConstantUtils.PLACEHOLDER_STR_ONE + "str_user_id=" + ((String) this.f43409b.get("str_user_id")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_package_name=" + ((String) this.f43409b.get("str_package_name")) + ConstantUtils.PLACEHOLDER_STR_ONE + "str_app_version=" + this.f43416i + ConstantUtils.PLACEHOLDER_STR_ONE + "dev_uuid=" + ((String) this.f43409b.get("dev_uuid")) + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_block_count=" + b + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_block_duration_max=" + b2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_block_duration_avg=" + j3 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_jitter_cache_max=" + b4 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_jitter_cache_avg=" + b5 + ConstantUtils.PLACEHOLDER_STR_ONE + "u64_audio_cache_avg=" + b6 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_link_type=" + d + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_avg_load=" + d2 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_load_cnt=" + d3 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_max_load=" + d4 + ConstantUtils.PLACEHOLDER_STR_ONE + "u32_channel_type=" + d5);
    }

    /* renamed from: t */
    private void m29358t() {
        TXCDRExtInfo tXCDRExtInfo = new TXCDRExtInfo();
        tXCDRExtInfo.url = this.f43410c;
        tXCDRExtInfo.report_common = false;
        tXCDRExtInfo.report_status = true;
        String str = (String) this.f43409b.get("token");
        TXCDRApi.InitEvent(this.f43415h, str, C12415a.f42409Y, C12415a.f42450am, tXCDRExtInfo);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_net_speed", TXCStatus.m29906d(this.f43430x, 7102) + TXCStatus.m29906d(this.f43430x, 7101));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_fps", (int) TXCStatus.m29905e(this.f43430x, 6002));
        long b = TXCStatus.m29908b(this.f43430x, 6004);
        long j = this.f43419l;
        if (j == -1) {
            TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_video_block_count", 0L);
        } else if (b >= j) {
            TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_video_block_count", b - this.f43419l);
        } else {
            TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_video_block_count", 0L);
        }
        this.f43419l = b;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_video_cache_count", TXCStatus.m29908b(this.f43430x, 2006));
        int[] a = C12462b.m29896a();
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_cpu_usage", a[1]);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_app_cpu_usage", a[0]);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_app_mem_usage", C12462b.m29883b());
        TXCDRApi.txSetEventValue(str, C12415a.f42409Y, "str_app_version", this.f43416i);
        TXCDRApi.txSetEventValue(str, C12415a.f42409Y, "str_device_type", (String) this.f43409b.get("str_device_type"));
        int i = 2;
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_video_decode_type", TXCStatus.m29906d(this.f43430x, TbsReaderView.ReaderCallback.SHOW_BAR) == 0 ? 2 : 1);
        if (TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC) != 0) {
            i = 1;
        }
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_audio_decode_type", i);
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_network_type", m29373e("u32_network_type"));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_video_cache_time", TXCStatus.m29906d(this.f43430x, 6007));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_audio_cache_time", TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_audio_jitter", TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_CHANGE_ROTATION));
        TXCDRApi.txSetEventIntValue(str, C12415a.f42409Y, "u32_audio_drop", TXCStatus.m29906d(this.f43430x, TXLiveConstants.PLAY_EVT_VOD_LOADING_END));
        TXCDRApi.txSetEventValue(str, C12415a.f42409Y, "u64_playtime", String.valueOf((TXCTimeUtil.getUtcTimeTick() - this.f43428u) / 1000));
        TXCDRApi.txSetEventValue(str, C12415a.f42409Y, "u32_link_type", String.valueOf(TXCStatus.m29906d(this.f43430x, 7112)));
        TXCDRApi.txSetEventValue(str, C12415a.f42409Y, "u32_channel_type", String.valueOf(TXCStatus.m29906d(this.f43430x, 7111)));
        TXCDRApi.nativeReportEvent(str, C12415a.f42409Y);
    }
}
