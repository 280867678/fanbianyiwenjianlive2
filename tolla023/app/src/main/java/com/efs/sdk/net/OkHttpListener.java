package com.efs.sdk.net;

import android.text.TextUtils;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.net.p315a.C4238a;
import com.efs.sdk.net.p315a.C4253b;
import com.efs.sdk.net.p315a.C4254c;
import com.efs.sdk.net.p317b.C4255a;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p451h.AbstractC7661e;
import p451h.AbstractC7902s;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7909u;
import p451h.EnumC7641b0;

/* loaded from: classes.dex */
public class OkHttpListener extends AbstractC7902s {

    /* renamed from: a */
    private static AtomicInteger f15578a = new AtomicInteger(0);

    /* renamed from: b */
    private String f15579b;

    /* renamed from: c */
    private boolean f15580c;

    /* renamed from: d */
    private List f15581d = new ArrayList();

    /* renamed from: a */
    private void m13390a() {
        try {
            C4254c m13383c = C4238a.m13387a().m13383c(this.f15579b);
            if (m13383c == null) {
                return;
            }
            Map<String, Long> map = m13383c.f15640D;
            Map<String, Long> map2 = m13383c.f15641E;
            map2.put(C4254c.f15629s, Long.valueOf(C4255a.m13359a(map, C4254c.f15611a, C4254c.f15612b)));
            map2.put(C4254c.f15630t, Long.valueOf(C4255a.m13359a(map, C4254c.f15614d, C4254c.f15615e)));
            map2.put(C4254c.f15631u, Long.valueOf(C4255a.m13359a(map, C4254c.f15617g, C4254c.f15618h)));
            map2.put(C4254c.f15632v, Long.valueOf(C4255a.m13359a(map, C4254c.f15616f, C4254c.f15619i)));
            map2.put(C4254c.f15633w, Long.valueOf(C4255a.m13359a(map, C4254c.f15621k, C4254c.f15622l)));
            map2.put(C4254c.f15634x, Long.valueOf(C4255a.m13359a(map, C4254c.f15623m, C4254c.f15624n)));
            map2.put(C4254c.f15635y, Long.valueOf(C4255a.m13359a(map, C4254c.f15625o, C4254c.f15626p)));
            map2.put(C4254c.f15636z, Long.valueOf(C4255a.m13359a(map, C4254c.f15627q, C4254c.f15628r)));
            m13388b();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m13389a(String str) {
        Map<String, Long> map;
        try {
            C4254c m13383c = C4238a.m13387a().m13383c(this.f15579b);
            if (m13383c == null || (map = m13383c.f15640D) == null) {
                return;
            }
            map.put(str, Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01dd A[Catch: all -> 0x02e8, TryCatch #0 {all -> 0x02e8, blocks: (B:3:0x0002, B:6:0x001a, B:8:0x002d, B:10:0x003c, B:11:0x0047, B:13:0x004f, B:14:0x005a, B:16:0x0062, B:17:0x006d, B:19:0x0075, B:20:0x0080, B:22:0x0088, B:23:0x0093, B:25:0x009b, B:26:0x00a6, B:28:0x00ae, B:29:0x00b9, B:31:0x00c1, B:32:0x00cc, B:34:0x00d4, B:35:0x00df, B:37:0x00e7, B:38:0x00f2, B:40:0x00fa, B:41:0x0105, B:43:0x010d, B:45:0x0115, B:46:0x0137, B:48:0x013f, B:49:0x014a, B:51:0x0152, B:52:0x015d, B:54:0x0165, B:56:0x016d, B:57:0x018f, B:59:0x019b, B:60:0x019d, B:64:0x01a9, B:66:0x01af, B:68:0x01bc, B:69:0x01c2, B:70:0x01d5, B:72:0x01dd, B:73:0x01e6, B:75:0x01ee, B:77:0x01f6, B:78:0x0213, B:79:0x0217, B:81:0x021f, B:82:0x0250, B:84:0x0258, B:85:0x0263, B:87:0x026b, B:88:0x0276, B:90:0x027e, B:91:0x0289, B:93:0x02cc, B:97:0x01c6, B:99:0x01ce, B:100:0x023d, B:101:0x02e2), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ee A[Catch: all -> 0x02e8, TryCatch #0 {all -> 0x02e8, blocks: (B:3:0x0002, B:6:0x001a, B:8:0x002d, B:10:0x003c, B:11:0x0047, B:13:0x004f, B:14:0x005a, B:16:0x0062, B:17:0x006d, B:19:0x0075, B:20:0x0080, B:22:0x0088, B:23:0x0093, B:25:0x009b, B:26:0x00a6, B:28:0x00ae, B:29:0x00b9, B:31:0x00c1, B:32:0x00cc, B:34:0x00d4, B:35:0x00df, B:37:0x00e7, B:38:0x00f2, B:40:0x00fa, B:41:0x0105, B:43:0x010d, B:45:0x0115, B:46:0x0137, B:48:0x013f, B:49:0x014a, B:51:0x0152, B:52:0x015d, B:54:0x0165, B:56:0x016d, B:57:0x018f, B:59:0x019b, B:60:0x019d, B:64:0x01a9, B:66:0x01af, B:68:0x01bc, B:69:0x01c2, B:70:0x01d5, B:72:0x01dd, B:73:0x01e6, B:75:0x01ee, B:77:0x01f6, B:78:0x0213, B:79:0x0217, B:81:0x021f, B:82:0x0250, B:84:0x0258, B:85:0x0263, B:87:0x026b, B:88:0x0276, B:90:0x027e, B:91:0x0289, B:93:0x02cc, B:97:0x01c6, B:99:0x01ce, B:100:0x023d, B:101:0x02e2), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0258 A[Catch: all -> 0x02e8, TryCatch #0 {all -> 0x02e8, blocks: (B:3:0x0002, B:6:0x001a, B:8:0x002d, B:10:0x003c, B:11:0x0047, B:13:0x004f, B:14:0x005a, B:16:0x0062, B:17:0x006d, B:19:0x0075, B:20:0x0080, B:22:0x0088, B:23:0x0093, B:25:0x009b, B:26:0x00a6, B:28:0x00ae, B:29:0x00b9, B:31:0x00c1, B:32:0x00cc, B:34:0x00d4, B:35:0x00df, B:37:0x00e7, B:38:0x00f2, B:40:0x00fa, B:41:0x0105, B:43:0x010d, B:45:0x0115, B:46:0x0137, B:48:0x013f, B:49:0x014a, B:51:0x0152, B:52:0x015d, B:54:0x0165, B:56:0x016d, B:57:0x018f, B:59:0x019b, B:60:0x019d, B:64:0x01a9, B:66:0x01af, B:68:0x01bc, B:69:0x01c2, B:70:0x01d5, B:72:0x01dd, B:73:0x01e6, B:75:0x01ee, B:77:0x01f6, B:78:0x0213, B:79:0x0217, B:81:0x021f, B:82:0x0250, B:84:0x0258, B:85:0x0263, B:87:0x026b, B:88:0x0276, B:90:0x027e, B:91:0x0289, B:93:0x02cc, B:97:0x01c6, B:99:0x01ce, B:100:0x023d, B:101:0x02e2), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026b A[Catch: all -> 0x02e8, TryCatch #0 {all -> 0x02e8, blocks: (B:3:0x0002, B:6:0x001a, B:8:0x002d, B:10:0x003c, B:11:0x0047, B:13:0x004f, B:14:0x005a, B:16:0x0062, B:17:0x006d, B:19:0x0075, B:20:0x0080, B:22:0x0088, B:23:0x0093, B:25:0x009b, B:26:0x00a6, B:28:0x00ae, B:29:0x00b9, B:31:0x00c1, B:32:0x00cc, B:34:0x00d4, B:35:0x00df, B:37:0x00e7, B:38:0x00f2, B:40:0x00fa, B:41:0x0105, B:43:0x010d, B:45:0x0115, B:46:0x0137, B:48:0x013f, B:49:0x014a, B:51:0x0152, B:52:0x015d, B:54:0x0165, B:56:0x016d, B:57:0x018f, B:59:0x019b, B:60:0x019d, B:64:0x01a9, B:66:0x01af, B:68:0x01bc, B:69:0x01c2, B:70:0x01d5, B:72:0x01dd, B:73:0x01e6, B:75:0x01ee, B:77:0x01f6, B:78:0x0213, B:79:0x0217, B:81:0x021f, B:82:0x0250, B:84:0x0258, B:85:0x0263, B:87:0x026b, B:88:0x0276, B:90:0x027e, B:91:0x0289, B:93:0x02cc, B:97:0x01c6, B:99:0x01ce, B:100:0x023d, B:101:0x02e2), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027e A[Catch: all -> 0x02e8, TryCatch #0 {all -> 0x02e8, blocks: (B:3:0x0002, B:6:0x001a, B:8:0x002d, B:10:0x003c, B:11:0x0047, B:13:0x004f, B:14:0x005a, B:16:0x0062, B:17:0x006d, B:19:0x0075, B:20:0x0080, B:22:0x0088, B:23:0x0093, B:25:0x009b, B:26:0x00a6, B:28:0x00ae, B:29:0x00b9, B:31:0x00c1, B:32:0x00cc, B:34:0x00d4, B:35:0x00df, B:37:0x00e7, B:38:0x00f2, B:40:0x00fa, B:41:0x0105, B:43:0x010d, B:45:0x0115, B:46:0x0137, B:48:0x013f, B:49:0x014a, B:51:0x0152, B:52:0x015d, B:54:0x0165, B:56:0x016d, B:57:0x018f, B:59:0x019b, B:60:0x019d, B:64:0x01a9, B:66:0x01af, B:68:0x01bc, B:69:0x01c2, B:70:0x01d5, B:72:0x01dd, B:73:0x01e6, B:75:0x01ee, B:77:0x01f6, B:78:0x0213, B:79:0x0217, B:81:0x021f, B:82:0x0250, B:84:0x0258, B:85:0x0263, B:87:0x026b, B:88:0x0276, B:90:0x027e, B:91:0x0289, B:93:0x02cc, B:97:0x01c6, B:99:0x01ce, B:100:0x023d, B:101:0x02e2), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02cc A[Catch: all -> 0x02e8, TryCatch #0 {all -> 0x02e8, blocks: (B:3:0x0002, B:6:0x001a, B:8:0x002d, B:10:0x003c, B:11:0x0047, B:13:0x004f, B:14:0x005a, B:16:0x0062, B:17:0x006d, B:19:0x0075, B:20:0x0080, B:22:0x0088, B:23:0x0093, B:25:0x009b, B:26:0x00a6, B:28:0x00ae, B:29:0x00b9, B:31:0x00c1, B:32:0x00cc, B:34:0x00d4, B:35:0x00df, B:37:0x00e7, B:38:0x00f2, B:40:0x00fa, B:41:0x0105, B:43:0x010d, B:45:0x0115, B:46:0x0137, B:48:0x013f, B:49:0x014a, B:51:0x0152, B:52:0x015d, B:54:0x0165, B:56:0x016d, B:57:0x018f, B:59:0x019b, B:60:0x019d, B:64:0x01a9, B:66:0x01af, B:68:0x01bc, B:69:0x01c2, B:70:0x01d5, B:72:0x01dd, B:73:0x01e6, B:75:0x01ee, B:77:0x01f6, B:78:0x0213, B:79:0x0217, B:81:0x021f, B:82:0x0250, B:84:0x0258, B:85:0x0263, B:87:0x026b, B:88:0x0276, B:90:0x027e, B:91:0x0289, B:93:0x02cc, B:97:0x01c6, B:99:0x01ce, B:100:0x023d, B:101:0x02e2), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13388b() {
        int i;
        EfsReporter reporter;
        Long l;
        try {
            C4254c m13383c = C4238a.m13387a().m13383c(this.f15579b);
            C4253b m13386a = C4238a.m13387a().m13386a(this.f15579b);
            if (m13383c == null || m13386a == null) {
                return;
            }
            Map<String, Long> map = m13383c.f15640D;
            Map<String, Long> map2 = m13383c.f15641E;
            Log.m13482i("NetTrace-Listener", m13386a.toString());
            if (TextUtils.isEmpty(m13383c.f15638B)) {
                Log.m13490d("NetTrace-Listener", "url is null.");
                return;
            }
            EfsJSONLog efsJSONLog = new EfsJSONLog("netperf");
            if (map.containsKey(C4254c.f15614d)) {
                efsJSONLog.put("wd_dns", map.get(C4254c.f15614d));
            }
            if (map.containsKey(C4254c.f15615e)) {
                efsJSONLog.put("wd_dnstm", map.get(C4254c.f15615e));
            }
            if (map2.containsKey(C4254c.f15630t)) {
                efsJSONLog.put("wl_dns", map2.get(C4254c.f15630t));
            }
            if (map.containsKey(C4254c.f15616f)) {
                efsJSONLog.put("wd_tcp", map.get(C4254c.f15616f));
            }
            if (map.containsKey(C4254c.f15619i)) {
                efsJSONLog.put("wd_tcptm", map.get(C4254c.f15619i));
            }
            if (map2.containsKey(C4254c.f15632v)) {
                efsJSONLog.put("wl_tcp", map2.get(C4254c.f15632v));
            }
            if (map.containsKey(C4254c.f15617g)) {
                efsJSONLog.put("wd_ssl", map.get(C4254c.f15617g));
            }
            if (map.containsKey(C4254c.f15618h)) {
                efsJSONLog.put("wd_ssltm", map.get(C4254c.f15618h));
            }
            if (map2.containsKey(C4254c.f15631u)) {
                efsJSONLog.put("wl_ssl", map2.get(C4254c.f15631u));
            }
            if (map.containsKey(C4254c.f15621k)) {
                efsJSONLog.put("wd_ds", map.get(C4254c.f15621k));
            }
            if (map.containsKey(C4254c.f15624n)) {
                efsJSONLog.put("wd_dstm", map.get(C4254c.f15624n));
            }
            if (map2.containsKey(C4254c.f15633w) && map2.containsKey(C4254c.f15634x)) {
                efsJSONLog.put("wl_ds", Long.valueOf(map2.get(C4254c.f15633w).longValue() + map2.get(C4254c.f15634x).longValue()));
            }
            if (map.containsKey(C4254c.f15625o)) {
                efsJSONLog.put("wd_srt", map.get(C4254c.f15625o));
            }
            if (map.containsKey(C4254c.f15628r)) {
                efsJSONLog.put("wd_srttm", map.get(C4254c.f15628r));
            }
            if (map2.containsKey(C4254c.f15635y) && map2.containsKey(C4254c.f15636z)) {
                efsJSONLog.put("wl_srt", Long.valueOf(map2.get(C4254c.f15635y).longValue() + map2.get(C4254c.f15636z).longValue()));
            }
            String str = null;
            String[] split = m13383c.f15638B.split("\\?");
            if (split != null) {
                str = split[0];
            }
            List list = this.f15581d;
            if (list == null || str == null || list.contains(str)) {
                efsJSONLog.put("wd_ttfb", 0);
                efsJSONLog.put("wd_ttfbtm", 0);
                i = 0;
            } else {
                this.f15581d.add(str);
                if (!map.containsKey(C4254c.f15624n)) {
                    if (map.containsKey(C4254c.f15622l)) {
                        l = map.get(C4254c.f15622l);
                    }
                    if (map.containsKey(C4254c.f15625o)) {
                        efsJSONLog.put("wd_ttfbtm", map.get(C4254c.f15625o));
                    }
                    if (map.containsKey(C4254c.f15625o)) {
                        if (map.containsKey(C4254c.f15624n)) {
                            i = Long.valueOf(map.get(C4254c.f15625o).longValue() - map.get(C4254c.f15624n).longValue());
                        } else if (map.containsKey(C4254c.f15622l)) {
                            i = Long.valueOf(map.get(C4254c.f15625o).longValue() - map.get(C4254c.f15622l).longValue());
                        }
                    }
                    if (map.containsKey(C4254c.f15611a)) {
                        efsJSONLog.put("wd_rt", map.get(C4254c.f15611a));
                    }
                    if (map.containsKey(C4254c.f15612b)) {
                        efsJSONLog.put("wd_rttm", map.get(C4254c.f15612b));
                    }
                    if (map2.containsKey(C4254c.f15629s)) {
                        efsJSONLog.put("wl_rt", map2.get(C4254c.f15629s));
                    }
                    efsJSONLog.put("wk_res", m13383c.f15638B);
                    efsJSONLog.put("wk_method", m13386a.f15606e);
                    efsJSONLog.put("wk_rc", Integer.valueOf(m13386a.f15608g));
                    efsJSONLog.put("wl_up", Long.valueOf(m13386a.f15607f));
                    efsJSONLog.put("wl_down", Long.valueOf(m13386a.f15610i));
                    efsJSONLog.put("wl_total", Long.valueOf(m13386a.f15607f + m13386a.f15610i));
                    reporter = NetManager.getReporter();
                    if (reporter == null) {
                        return;
                    }
                    reporter.send(efsJSONLog);
                    C4238a.m13387a().m13382d(this.f15579b);
                    C4238a.m13387a().m13384b(this.f15579b);
                    return;
                }
                l = map.get(C4254c.f15624n);
                efsJSONLog.put("wd_ttfb", l);
                if (map.containsKey(C4254c.f15625o)) {
                }
                if (map.containsKey(C4254c.f15625o)) {
                }
                if (map.containsKey(C4254c.f15611a)) {
                }
                if (map.containsKey(C4254c.f15612b)) {
                }
                if (map2.containsKey(C4254c.f15629s)) {
                }
                efsJSONLog.put("wk_res", m13383c.f15638B);
                efsJSONLog.put("wk_method", m13386a.f15606e);
                efsJSONLog.put("wk_rc", Integer.valueOf(m13386a.f15608g));
                efsJSONLog.put("wl_up", Long.valueOf(m13386a.f15607f));
                efsJSONLog.put("wl_down", Long.valueOf(m13386a.f15610i));
                efsJSONLog.put("wl_total", Long.valueOf(m13386a.f15607f + m13386a.f15610i));
                reporter = NetManager.getReporter();
                if (reporter == null) {
                }
            }
            efsJSONLog.put("wl_ttfb", i);
            if (map.containsKey(C4254c.f15611a)) {
            }
            if (map.containsKey(C4254c.f15612b)) {
            }
            if (map2.containsKey(C4254c.f15629s)) {
            }
            efsJSONLog.put("wk_res", m13383c.f15638B);
            efsJSONLog.put("wk_method", m13386a.f15606e);
            efsJSONLog.put("wk_rc", Integer.valueOf(m13386a.f15608g));
            efsJSONLog.put("wl_up", Long.valueOf(m13386a.f15607f));
            efsJSONLog.put("wl_down", Long.valueOf(m13386a.f15610i));
            efsJSONLog.put("wl_total", Long.valueOf(m13386a.f15607f + m13386a.f15610i));
            reporter = NetManager.getReporter();
            if (reporter == null) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static AbstractC7902s.AbstractC7905c get() {
        return new AbstractC7902s.AbstractC7905c() { // from class: com.efs.sdk.net.OkHttpListener.1
            @Override // p451h.AbstractC7902s.AbstractC7905c
            public final AbstractC7902s create(AbstractC7661e abstractC7661e) {
                return new OkHttpListener();
            }
        };
    }

    @Override // p451h.AbstractC7902s
    public void callEnd(AbstractC7661e abstractC7661e) {
        super.callEnd(abstractC7661e);
        try {
            Log.m13490d("NetTrace-Listener", "callEnd");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "callEnd net enable false.");
                return;
            }
            m13389a(C4254c.f15612b);
            m13390a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void callFailed(AbstractC7661e abstractC7661e, IOException iOException) {
        super.callFailed(abstractC7661e, iOException);
        try {
            Log.m13490d("NetTrace-Listener", "callFailed");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "callFailed net enable false.");
                return;
            }
            m13389a(C4254c.f15613c);
            m13390a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void callStart(AbstractC7661e abstractC7661e) {
        super.callStart(abstractC7661e);
        try {
            Log.m13490d("NetTrace-Listener", "callStart");
            if (NetManager.getNetConfigManager() != null && NetManager.getNetConfigManager().enableTracer()) {
                this.f15580c = true;
            }
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "callStart net enable false.");
                return;
            }
            this.f15579b = String.valueOf(f15578a.getAndIncrement());
            Log.m13482i("NetTrace-Listener", "requestId is" + this.f15579b);
            m13389a(C4254c.f15611a);
            String c7917w = abstractC7661e.mo1439S().m1777k().toString();
            C4254c m13383c = C4238a.m13387a().m13383c(this.f15579b);
            if (m13383c == null) {
                return;
            }
            m13383c.f15638B = c7917w;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void connectEnd(AbstractC7661e abstractC7661e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7641b0 enumC7641b0) {
        super.connectEnd(abstractC7661e, inetSocketAddress, proxy, enumC7641b0);
        try {
            Log.m13490d("NetTrace-Listener", "connectEnd");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "connectEnd net enable false.");
                return;
            }
            m13389a(C4254c.f15619i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void connectFailed(AbstractC7661e abstractC7661e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7641b0 enumC7641b0, IOException iOException) {
        super.connectFailed(abstractC7661e, inetSocketAddress, proxy, enumC7641b0, iOException);
        try {
            Log.m13490d("NetTrace-Listener", "connectFailed");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "connectFailed net enable false.");
                return;
            }
            m13389a(C4254c.f15620j);
            m13390a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void connectStart(AbstractC7661e abstractC7661e, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.connectStart(abstractC7661e, inetSocketAddress, proxy);
        try {
            Log.m13490d("NetTrace-Listener", "connectStart");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "connectStart net enable false.");
                return;
            }
            m13389a(C4254c.f15616f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void dnsEnd(AbstractC7661e abstractC7661e, String str, List<InetAddress> list) {
        super.dnsEnd(abstractC7661e, str, list);
        try {
            Log.m13490d("NetTrace-Listener", "dnsEnd");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "dnsEnd net enable false.");
                return;
            }
            m13389a(C4254c.f15615e);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void dnsStart(AbstractC7661e abstractC7661e, String str) {
        super.dnsStart(abstractC7661e, str);
        try {
            Log.m13490d("NetTrace-Listener", "dnsStart");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "dnsStart net enable false.");
                return;
            }
            m13389a(C4254c.f15614d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void requestBodyEnd(AbstractC7661e abstractC7661e, long j) {
        super.requestBodyEnd(abstractC7661e, j);
        try {
            Log.m13490d("NetTrace-Listener", "requestBodyEnd");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "requestBodyEnd net enable false.");
                return;
            }
            m13389a(C4254c.f15624n);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void requestBodyStart(AbstractC7661e abstractC7661e) {
        super.requestBodyStart(abstractC7661e);
        try {
            Log.m13490d("NetTrace-Listener", "requestBodyStart");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "requestBodyStart net enable false.");
                return;
            }
            m13389a(C4254c.f15623m);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void requestHeadersEnd(AbstractC7661e abstractC7661e, C7651c0 c7651c0) {
        super.requestHeadersEnd(abstractC7661e, c7651c0);
        try {
            Log.m13490d("NetTrace-Listener", "requestHeadersEnd");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "requestHeadersEnd net enable false.");
                return;
            }
            m13389a(C4254c.f15622l);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void requestHeadersStart(AbstractC7661e abstractC7661e) {
        super.requestHeadersStart(abstractC7661e);
        try {
            Log.m13490d("NetTrace-Listener", "requestHeadersStart");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "requestHeadersStart net enable false.");
                return;
            }
            m13389a(C4254c.f15621k);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void responseBodyEnd(AbstractC7661e abstractC7661e, long j) {
        super.responseBodyEnd(abstractC7661e, j);
        try {
            Log.m13490d("NetTrace-Listener", "responseBodyEnd");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "responseBodyEnd net enable false.");
                return;
            }
            m13389a(C4254c.f15628r);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void responseBodyStart(AbstractC7661e abstractC7661e) {
        super.responseBodyStart(abstractC7661e);
        try {
            Log.m13490d("NetTrace-Listener", "responseBodyStart");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "responseBodyStart net enable false.");
                return;
            }
            m13389a(C4254c.f15627q);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void responseHeadersEnd(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
        super.responseHeadersEnd(abstractC7661e, c7663e0);
        try {
            Log.m13490d("NetTrace-Listener", "responseHeadersEnd");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "responseHeadersEnd net enable false.");
                return;
            }
            m13389a(C4254c.f15626p);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void responseHeadersStart(AbstractC7661e abstractC7661e) {
        super.responseHeadersStart(abstractC7661e);
        try {
            Log.m13490d("NetTrace-Listener", "responseHeadersStart");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "responseHeadersStart net enable false.");
                return;
            }
            m13389a(C4254c.f15625o);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void secureConnectEnd(AbstractC7661e abstractC7661e, C7909u c7909u) {
        super.secureConnectEnd(abstractC7661e, c7909u);
        try {
            Log.m13490d("NetTrace-Listener", "secureConnectEnd");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "secureConnectEnd net enable false.");
                return;
            }
            m13389a(C4254c.f15618h);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p451h.AbstractC7902s
    public void secureConnectStart(AbstractC7661e abstractC7661e) {
        super.secureConnectStart(abstractC7661e);
        try {
            Log.m13490d("NetTrace-Listener", "secureConnectStart");
            if (!this.f15580c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m13490d("NetTrace-Listener", "secureConnectStart net enable false.");
                return;
            }
            m13389a(C4254c.f15617g);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
