package com.efs.sdk.net;

import android.text.TextUtils;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.net.p310a.C4165a;
import com.efs.sdk.net.p310a.C4180b;
import com.efs.sdk.net.p310a.C4181c;
import com.efs.sdk.net.p312b.C4182a;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p446h.AbstractC7318e;
import p446h.AbstractC7538s;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7545u;
import p446h.EnumC7298b0;

/* loaded from: classes.dex */
public class OkHttpListener extends AbstractC7538s {

    /* renamed from: a */
    private static AtomicInteger f15405a = new AtomicInteger(0);

    /* renamed from: b */
    private String f15406b;

    /* renamed from: c */
    private boolean f15407c;

    /* renamed from: d */
    private List f15408d = new ArrayList();

    /* renamed from: a */
    private void m12479a() {
        try {
            C4181c m12472c = C4165a.m12476a().m12472c(this.f15406b);
            if (m12472c == null) {
                return;
            }
            Map<String, Long> map = m12472c.f15467D;
            Map<String, Long> map2 = m12472c.f15468E;
            map2.put(C4181c.f15456s, Long.valueOf(C4182a.m12448a(map, C4181c.f15438a, C4181c.f15439b)));
            map2.put(C4181c.f15457t, Long.valueOf(C4182a.m12448a(map, C4181c.f15441d, C4181c.f15442e)));
            map2.put(C4181c.f15458u, Long.valueOf(C4182a.m12448a(map, C4181c.f15444g, C4181c.f15445h)));
            map2.put(C4181c.f15459v, Long.valueOf(C4182a.m12448a(map, C4181c.f15443f, C4181c.f15446i)));
            map2.put(C4181c.f15460w, Long.valueOf(C4182a.m12448a(map, C4181c.f15448k, C4181c.f15449l)));
            map2.put(C4181c.f15461x, Long.valueOf(C4182a.m12448a(map, C4181c.f15450m, C4181c.f15451n)));
            map2.put(C4181c.f15462y, Long.valueOf(C4182a.m12448a(map, C4181c.f15452o, C4181c.f15453p)));
            map2.put(C4181c.f15463z, Long.valueOf(C4182a.m12448a(map, C4181c.f15454q, C4181c.f15455r)));
            m12477b();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m12478a(String str) {
        Map<String, Long> map;
        try {
            C4181c m12472c = C4165a.m12476a().m12472c(this.f15406b);
            if (m12472c == null || (map = m12472c.f15467D) == null) {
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
    private void m12477b() {
        int i;
        EfsReporter reporter;
        Long l;
        try {
            C4181c m12472c = C4165a.m12476a().m12472c(this.f15406b);
            C4180b m12475a = C4165a.m12476a().m12475a(this.f15406b);
            if (m12472c == null || m12475a == null) {
                return;
            }
            Map<String, Long> map = m12472c.f15467D;
            Map<String, Long> map2 = m12472c.f15468E;
            Log.m12571i("NetTrace-Listener", m12475a.toString());
            if (TextUtils.isEmpty(m12472c.f15465B)) {
                Log.m12579d("NetTrace-Listener", "url is null.");
                return;
            }
            EfsJSONLog efsJSONLog = new EfsJSONLog("netperf");
            if (map.containsKey(C4181c.f15441d)) {
                efsJSONLog.put("wd_dns", map.get(C4181c.f15441d));
            }
            if (map.containsKey(C4181c.f15442e)) {
                efsJSONLog.put("wd_dnstm", map.get(C4181c.f15442e));
            }
            if (map2.containsKey(C4181c.f15457t)) {
                efsJSONLog.put("wl_dns", map2.get(C4181c.f15457t));
            }
            if (map.containsKey(C4181c.f15443f)) {
                efsJSONLog.put("wd_tcp", map.get(C4181c.f15443f));
            }
            if (map.containsKey(C4181c.f15446i)) {
                efsJSONLog.put("wd_tcptm", map.get(C4181c.f15446i));
            }
            if (map2.containsKey(C4181c.f15459v)) {
                efsJSONLog.put("wl_tcp", map2.get(C4181c.f15459v));
            }
            if (map.containsKey(C4181c.f15444g)) {
                efsJSONLog.put("wd_ssl", map.get(C4181c.f15444g));
            }
            if (map.containsKey(C4181c.f15445h)) {
                efsJSONLog.put("wd_ssltm", map.get(C4181c.f15445h));
            }
            if (map2.containsKey(C4181c.f15458u)) {
                efsJSONLog.put("wl_ssl", map2.get(C4181c.f15458u));
            }
            if (map.containsKey(C4181c.f15448k)) {
                efsJSONLog.put("wd_ds", map.get(C4181c.f15448k));
            }
            if (map.containsKey(C4181c.f15451n)) {
                efsJSONLog.put("wd_dstm", map.get(C4181c.f15451n));
            }
            if (map2.containsKey(C4181c.f15460w) && map2.containsKey(C4181c.f15461x)) {
                efsJSONLog.put("wl_ds", Long.valueOf(map2.get(C4181c.f15460w).longValue() + map2.get(C4181c.f15461x).longValue()));
            }
            if (map.containsKey(C4181c.f15452o)) {
                efsJSONLog.put("wd_srt", map.get(C4181c.f15452o));
            }
            if (map.containsKey(C4181c.f15455r)) {
                efsJSONLog.put("wd_srttm", map.get(C4181c.f15455r));
            }
            if (map2.containsKey(C4181c.f15462y) && map2.containsKey(C4181c.f15463z)) {
                efsJSONLog.put("wl_srt", Long.valueOf(map2.get(C4181c.f15462y).longValue() + map2.get(C4181c.f15463z).longValue()));
            }
            String str = null;
            String[] split = m12472c.f15465B.split("\\?");
            if (split != null) {
                str = split[0];
            }
            List list = this.f15408d;
            if (list == null || str == null || list.contains(str)) {
                efsJSONLog.put("wd_ttfb", 0);
                efsJSONLog.put("wd_ttfbtm", 0);
                i = 0;
            } else {
                this.f15408d.add(str);
                if (!map.containsKey(C4181c.f15451n)) {
                    if (map.containsKey(C4181c.f15449l)) {
                        l = map.get(C4181c.f15449l);
                    }
                    if (map.containsKey(C4181c.f15452o)) {
                        efsJSONLog.put("wd_ttfbtm", map.get(C4181c.f15452o));
                    }
                    if (map.containsKey(C4181c.f15452o)) {
                        if (map.containsKey(C4181c.f15451n)) {
                            i = Long.valueOf(map.get(C4181c.f15452o).longValue() - map.get(C4181c.f15451n).longValue());
                        } else if (map.containsKey(C4181c.f15449l)) {
                            i = Long.valueOf(map.get(C4181c.f15452o).longValue() - map.get(C4181c.f15449l).longValue());
                        }
                    }
                    if (map.containsKey(C4181c.f15438a)) {
                        efsJSONLog.put("wd_rt", map.get(C4181c.f15438a));
                    }
                    if (map.containsKey(C4181c.f15439b)) {
                        efsJSONLog.put("wd_rttm", map.get(C4181c.f15439b));
                    }
                    if (map2.containsKey(C4181c.f15456s)) {
                        efsJSONLog.put("wl_rt", map2.get(C4181c.f15456s));
                    }
                    efsJSONLog.put("wk_res", m12472c.f15465B);
                    efsJSONLog.put("wk_method", m12475a.f15433e);
                    efsJSONLog.put("wk_rc", Integer.valueOf(m12475a.f15435g));
                    efsJSONLog.put("wl_up", Long.valueOf(m12475a.f15434f));
                    efsJSONLog.put("wl_down", Long.valueOf(m12475a.f15437i));
                    efsJSONLog.put("wl_total", Long.valueOf(m12475a.f15434f + m12475a.f15437i));
                    reporter = NetManager.getReporter();
                    if (reporter == null) {
                        return;
                    }
                    reporter.send(efsJSONLog);
                    C4165a.m12476a().m12471d(this.f15406b);
                    C4165a.m12476a().m12473b(this.f15406b);
                    return;
                }
                l = map.get(C4181c.f15451n);
                efsJSONLog.put("wd_ttfb", l);
                if (map.containsKey(C4181c.f15452o)) {
                }
                if (map.containsKey(C4181c.f15452o)) {
                }
                if (map.containsKey(C4181c.f15438a)) {
                }
                if (map.containsKey(C4181c.f15439b)) {
                }
                if (map2.containsKey(C4181c.f15456s)) {
                }
                efsJSONLog.put("wk_res", m12472c.f15465B);
                efsJSONLog.put("wk_method", m12475a.f15433e);
                efsJSONLog.put("wk_rc", Integer.valueOf(m12475a.f15435g));
                efsJSONLog.put("wl_up", Long.valueOf(m12475a.f15434f));
                efsJSONLog.put("wl_down", Long.valueOf(m12475a.f15437i));
                efsJSONLog.put("wl_total", Long.valueOf(m12475a.f15434f + m12475a.f15437i));
                reporter = NetManager.getReporter();
                if (reporter == null) {
                }
            }
            efsJSONLog.put("wl_ttfb", i);
            if (map.containsKey(C4181c.f15438a)) {
            }
            if (map.containsKey(C4181c.f15439b)) {
            }
            if (map2.containsKey(C4181c.f15456s)) {
            }
            efsJSONLog.put("wk_res", m12472c.f15465B);
            efsJSONLog.put("wk_method", m12475a.f15433e);
            efsJSONLog.put("wk_rc", Integer.valueOf(m12475a.f15435g));
            efsJSONLog.put("wl_up", Long.valueOf(m12475a.f15434f));
            efsJSONLog.put("wl_down", Long.valueOf(m12475a.f15437i));
            efsJSONLog.put("wl_total", Long.valueOf(m12475a.f15434f + m12475a.f15437i));
            reporter = NetManager.getReporter();
            if (reporter == null) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static AbstractC7538s.AbstractC7541c get() {
        return new AbstractC7538s.AbstractC7541c() { // from class: com.efs.sdk.net.OkHttpListener.1
            @Override // p446h.AbstractC7538s.AbstractC7541c
            public final AbstractC7538s create(AbstractC7318e abstractC7318e) {
                return new OkHttpListener();
            }
        };
    }

    @Override // p446h.AbstractC7538s
    public void callEnd(AbstractC7318e abstractC7318e) {
        super.callEnd(abstractC7318e);
        try {
            Log.m12579d("NetTrace-Listener", "callEnd");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "callEnd net enable false.");
                return;
            }
            m12478a(C4181c.f15439b);
            m12479a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void callFailed(AbstractC7318e abstractC7318e, IOException iOException) {
        super.callFailed(abstractC7318e, iOException);
        try {
            Log.m12579d("NetTrace-Listener", "callFailed");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "callFailed net enable false.");
                return;
            }
            m12478a(C4181c.f15440c);
            m12479a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void callStart(AbstractC7318e abstractC7318e) {
        super.callStart(abstractC7318e);
        try {
            Log.m12579d("NetTrace-Listener", "callStart");
            if (NetManager.getNetConfigManager() != null && NetManager.getNetConfigManager().enableTracer()) {
                this.f15407c = true;
            }
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "callStart net enable false.");
                return;
            }
            this.f15406b = String.valueOf(f15405a.getAndIncrement());
            Log.m12571i("NetTrace-Listener", "requestId is" + this.f15406b);
            m12478a(C4181c.f15438a);
            String c7553w = abstractC7318e.mo1339S().m1663k().toString();
            C4181c m12472c = C4165a.m12476a().m12472c(this.f15406b);
            if (m12472c == null) {
                return;
            }
            m12472c.f15465B = c7553w;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void connectEnd(AbstractC7318e abstractC7318e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7298b0 enumC7298b0) {
        super.connectEnd(abstractC7318e, inetSocketAddress, proxy, enumC7298b0);
        try {
            Log.m12579d("NetTrace-Listener", "connectEnd");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "connectEnd net enable false.");
                return;
            }
            m12478a(C4181c.f15446i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void connectFailed(AbstractC7318e abstractC7318e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7298b0 enumC7298b0, IOException iOException) {
        super.connectFailed(abstractC7318e, inetSocketAddress, proxy, enumC7298b0, iOException);
        try {
            Log.m12579d("NetTrace-Listener", "connectFailed");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "connectFailed net enable false.");
                return;
            }
            m12478a(C4181c.f15447j);
            m12479a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void connectStart(AbstractC7318e abstractC7318e, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.connectStart(abstractC7318e, inetSocketAddress, proxy);
        try {
            Log.m12579d("NetTrace-Listener", "connectStart");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "connectStart net enable false.");
                return;
            }
            m12478a(C4181c.f15443f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void dnsEnd(AbstractC7318e abstractC7318e, String str, List<InetAddress> list) {
        super.dnsEnd(abstractC7318e, str, list);
        try {
            Log.m12579d("NetTrace-Listener", "dnsEnd");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "dnsEnd net enable false.");
                return;
            }
            m12478a(C4181c.f15442e);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void dnsStart(AbstractC7318e abstractC7318e, String str) {
        super.dnsStart(abstractC7318e, str);
        try {
            Log.m12579d("NetTrace-Listener", "dnsStart");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "dnsStart net enable false.");
                return;
            }
            m12478a(C4181c.f15441d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void requestBodyEnd(AbstractC7318e abstractC7318e, long j) {
        super.requestBodyEnd(abstractC7318e, j);
        try {
            Log.m12579d("NetTrace-Listener", "requestBodyEnd");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "requestBodyEnd net enable false.");
                return;
            }
            m12478a(C4181c.f15451n);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void requestBodyStart(AbstractC7318e abstractC7318e) {
        super.requestBodyStart(abstractC7318e);
        try {
            Log.m12579d("NetTrace-Listener", "requestBodyStart");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "requestBodyStart net enable false.");
                return;
            }
            m12478a(C4181c.f15450m);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void requestHeadersEnd(AbstractC7318e abstractC7318e, C7308c0 c7308c0) {
        super.requestHeadersEnd(abstractC7318e, c7308c0);
        try {
            Log.m12579d("NetTrace-Listener", "requestHeadersEnd");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "requestHeadersEnd net enable false.");
                return;
            }
            m12478a(C4181c.f15449l);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void requestHeadersStart(AbstractC7318e abstractC7318e) {
        super.requestHeadersStart(abstractC7318e);
        try {
            Log.m12579d("NetTrace-Listener", "requestHeadersStart");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "requestHeadersStart net enable false.");
                return;
            }
            m12478a(C4181c.f15448k);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void responseBodyEnd(AbstractC7318e abstractC7318e, long j) {
        super.responseBodyEnd(abstractC7318e, j);
        try {
            Log.m12579d("NetTrace-Listener", "responseBodyEnd");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "responseBodyEnd net enable false.");
                return;
            }
            m12478a(C4181c.f15455r);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void responseBodyStart(AbstractC7318e abstractC7318e) {
        super.responseBodyStart(abstractC7318e);
        try {
            Log.m12579d("NetTrace-Listener", "responseBodyStart");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "responseBodyStart net enable false.");
                return;
            }
            m12478a(C4181c.f15454q);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void responseHeadersEnd(AbstractC7318e abstractC7318e, C7320e0 c7320e0) {
        super.responseHeadersEnd(abstractC7318e, c7320e0);
        try {
            Log.m12579d("NetTrace-Listener", "responseHeadersEnd");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "responseHeadersEnd net enable false.");
                return;
            }
            m12478a(C4181c.f15453p);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void responseHeadersStart(AbstractC7318e abstractC7318e) {
        super.responseHeadersStart(abstractC7318e);
        try {
            Log.m12579d("NetTrace-Listener", "responseHeadersStart");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "responseHeadersStart net enable false.");
                return;
            }
            m12478a(C4181c.f15452o);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void secureConnectEnd(AbstractC7318e abstractC7318e, C7545u c7545u) {
        super.secureConnectEnd(abstractC7318e, c7545u);
        try {
            Log.m12579d("NetTrace-Listener", "secureConnectEnd");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "secureConnectEnd net enable false.");
                return;
            }
            m12478a(C4181c.f15445h);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p446h.AbstractC7538s
    public void secureConnectStart(AbstractC7318e abstractC7318e) {
        super.secureConnectStart(abstractC7318e);
        try {
            Log.m12579d("NetTrace-Listener", "secureConnectStart");
            if (!this.f15407c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m12579d("NetTrace-Listener", "secureConnectStart net enable false.");
                return;
            }
            m12478a(C4181c.f15444g);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
