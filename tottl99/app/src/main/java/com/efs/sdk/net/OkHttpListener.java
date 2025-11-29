package com.efs.sdk.net;

import android.text.TextUtils;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.net.p311a.C4143a;
import com.efs.sdk.net.p311a.C4158b;
import com.efs.sdk.net.p311a.C4159c;
import com.efs.sdk.net.p313b.C4160a;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p448h.AbstractC7291e;
import p448h.AbstractC7511s;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7518u;
import p448h.EnumC7271b0;

/* loaded from: classes.dex */
public class OkHttpListener extends AbstractC7511s {

    /* renamed from: a */
    private static AtomicInteger f15393a = new AtomicInteger(0);

    /* renamed from: b */
    private String f15394b;

    /* renamed from: c */
    private boolean f15395c;

    /* renamed from: d */
    private List f15396d = new ArrayList();

    /* renamed from: a */
    private void m17962a() {
        try {
            C4159c mo14653c = C4143a.m17965a().mo14653c(this.f15394b);
            if (mo14653c == null) {
                return;
            }
            Map<String, Long> map = mo14653c.f15455D;
            Map<String, Long> map2 = mo14653c.f15456E;
            map2.put(C4159c.f15444s, Long.valueOf(C4160a.m17998a(map, C4159c.f15426a, C4159c.f15427b)));
            map2.put(C4159c.f15445t, Long.valueOf(C4160a.m17998a(map, C4159c.f15429d, C4159c.f15430e)));
            map2.put(C4159c.f15446u, Long.valueOf(C4160a.m17998a(map, C4159c.f15432g, C4159c.f15433h)));
            map2.put(C4159c.f15447v, Long.valueOf(C4160a.m17998a(map, C4159c.f15431f, C4159c.f15434i)));
            map2.put(C4159c.f15448w, Long.valueOf(C4160a.m17998a(map, C4159c.f15436k, C4159c.f15437l)));
            map2.put(C4159c.f15449x, Long.valueOf(C4160a.m17998a(map, C4159c.f15438m, C4159c.f15439n)));
            map2.put(C4159c.f15450y, Long.valueOf(C4160a.m17998a(map, C4159c.f15440o, C4159c.f15441p)));
            map2.put(C4159c.f15451z, Long.valueOf(C4160a.m17998a(map, C4159c.f15442q, C4159c.f15443r)));
            m17964b();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m17963a(String str) {
        Map<String, Long> map;
        try {
            C4159c mo14653c = C4143a.m17965a().mo14653c(this.f15394b);
            if (mo14653c == null || (map = mo14653c.f15455D) == null) {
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
    private void m17964b() {
        int i;
        EfsReporter reporter;
        Long l;
        try {
            C4159c mo14653c = C4143a.m17965a().mo14653c(this.f15394b);
            C4158b mo14651a = C4143a.m17965a().mo14651a(this.f15394b);
            if (mo14653c == null || mo14651a == null) {
                return;
            }
            Map<String, Long> map = mo14653c.f15455D;
            Map<String, Long> map2 = mo14653c.f15456E;
            Log.m17864i("NetTrace-Listener", mo14651a.toString());
            if (TextUtils.isEmpty(mo14653c.f15453B)) {
                Log.m17856d("NetTrace-Listener", "url is null.");
                return;
            }
            EfsJSONLog efsJSONLog = new EfsJSONLog("netperf");
            if (map.containsKey(C4159c.f15429d)) {
                efsJSONLog.put("wd_dns", map.get(C4159c.f15429d));
            }
            if (map.containsKey(C4159c.f15430e)) {
                efsJSONLog.put("wd_dnstm", map.get(C4159c.f15430e));
            }
            if (map2.containsKey(C4159c.f15445t)) {
                efsJSONLog.put("wl_dns", map2.get(C4159c.f15445t));
            }
            if (map.containsKey(C4159c.f15431f)) {
                efsJSONLog.put("wd_tcp", map.get(C4159c.f15431f));
            }
            if (map.containsKey(C4159c.f15434i)) {
                efsJSONLog.put("wd_tcptm", map.get(C4159c.f15434i));
            }
            if (map2.containsKey(C4159c.f15447v)) {
                efsJSONLog.put("wl_tcp", map2.get(C4159c.f15447v));
            }
            if (map.containsKey(C4159c.f15432g)) {
                efsJSONLog.put("wd_ssl", map.get(C4159c.f15432g));
            }
            if (map.containsKey(C4159c.f15433h)) {
                efsJSONLog.put("wd_ssltm", map.get(C4159c.f15433h));
            }
            if (map2.containsKey(C4159c.f15446u)) {
                efsJSONLog.put("wl_ssl", map2.get(C4159c.f15446u));
            }
            if (map.containsKey(C4159c.f15436k)) {
                efsJSONLog.put("wd_ds", map.get(C4159c.f15436k));
            }
            if (map.containsKey(C4159c.f15439n)) {
                efsJSONLog.put("wd_dstm", map.get(C4159c.f15439n));
            }
            if (map2.containsKey(C4159c.f15448w) && map2.containsKey(C4159c.f15449x)) {
                efsJSONLog.put("wl_ds", Long.valueOf(map2.get(C4159c.f15448w).longValue() + map2.get(C4159c.f15449x).longValue()));
            }
            if (map.containsKey(C4159c.f15440o)) {
                efsJSONLog.put("wd_srt", map.get(C4159c.f15440o));
            }
            if (map.containsKey(C4159c.f15443r)) {
                efsJSONLog.put("wd_srttm", map.get(C4159c.f15443r));
            }
            if (map2.containsKey(C4159c.f15450y) && map2.containsKey(C4159c.f15451z)) {
                efsJSONLog.put("wl_srt", Long.valueOf(map2.get(C4159c.f15450y).longValue() + map2.get(C4159c.f15451z).longValue()));
            }
            String str = null;
            String[] split = mo14653c.f15453B.split("\\?");
            if (split != null) {
                str = split[0];
            }
            List list = this.f15396d;
            if (list == null || str == null || list.contains(str)) {
                efsJSONLog.put("wd_ttfb", 0);
                efsJSONLog.put("wd_ttfbtm", 0);
                i = 0;
            } else {
                this.f15396d.add(str);
                if (!map.containsKey(C4159c.f15439n)) {
                    if (map.containsKey(C4159c.f15437l)) {
                        l = map.get(C4159c.f15437l);
                    }
                    if (map.containsKey(C4159c.f15440o)) {
                        efsJSONLog.put("wd_ttfbtm", map.get(C4159c.f15440o));
                    }
                    if (map.containsKey(C4159c.f15440o)) {
                        if (map.containsKey(C4159c.f15439n)) {
                            i = Long.valueOf(map.get(C4159c.f15440o).longValue() - map.get(C4159c.f15439n).longValue());
                        } else if (map.containsKey(C4159c.f15437l)) {
                            i = Long.valueOf(map.get(C4159c.f15440o).longValue() - map.get(C4159c.f15437l).longValue());
                        }
                    }
                    if (map.containsKey(C4159c.f15426a)) {
                        efsJSONLog.put("wd_rt", map.get(C4159c.f15426a));
                    }
                    if (map.containsKey(C4159c.f15427b)) {
                        efsJSONLog.put("wd_rttm", map.get(C4159c.f15427b));
                    }
                    if (map2.containsKey(C4159c.f15444s)) {
                        efsJSONLog.put("wl_rt", map2.get(C4159c.f15444s));
                    }
                    efsJSONLog.put("wk_res", mo14653c.f15453B);
                    efsJSONLog.put("wk_method", mo14651a.f15421e);
                    efsJSONLog.put("wk_rc", Integer.valueOf(mo14651a.f15423g));
                    efsJSONLog.put("wl_up", Long.valueOf(mo14651a.f15422f));
                    efsJSONLog.put("wl_down", Long.valueOf(mo14651a.f15425i));
                    efsJSONLog.put("wl_total", Long.valueOf(mo14651a.f15422f + mo14651a.f15425i));
                    reporter = NetManager.getReporter();
                    if (reporter == null) {
                        return;
                    }
                    reporter.send(efsJSONLog);
                    C4143a.m17965a().mo14654d(this.f15394b);
                    C4143a.m17965a().mo14652b(this.f15394b);
                    return;
                }
                l = map.get(C4159c.f15439n);
                efsJSONLog.put("wd_ttfb", l);
                if (map.containsKey(C4159c.f15440o)) {
                }
                if (map.containsKey(C4159c.f15440o)) {
                }
                if (map.containsKey(C4159c.f15426a)) {
                }
                if (map.containsKey(C4159c.f15427b)) {
                }
                if (map2.containsKey(C4159c.f15444s)) {
                }
                efsJSONLog.put("wk_res", mo14653c.f15453B);
                efsJSONLog.put("wk_method", mo14651a.f15421e);
                efsJSONLog.put("wk_rc", Integer.valueOf(mo14651a.f15423g));
                efsJSONLog.put("wl_up", Long.valueOf(mo14651a.f15422f));
                efsJSONLog.put("wl_down", Long.valueOf(mo14651a.f15425i));
                efsJSONLog.put("wl_total", Long.valueOf(mo14651a.f15422f + mo14651a.f15425i));
                reporter = NetManager.getReporter();
                if (reporter == null) {
                }
            }
            efsJSONLog.put("wl_ttfb", i);
            if (map.containsKey(C4159c.f15426a)) {
            }
            if (map.containsKey(C4159c.f15427b)) {
            }
            if (map2.containsKey(C4159c.f15444s)) {
            }
            efsJSONLog.put("wk_res", mo14653c.f15453B);
            efsJSONLog.put("wk_method", mo14651a.f15421e);
            efsJSONLog.put("wk_rc", Integer.valueOf(mo14651a.f15423g));
            efsJSONLog.put("wl_up", Long.valueOf(mo14651a.f15422f));
            efsJSONLog.put("wl_down", Long.valueOf(mo14651a.f15425i));
            efsJSONLog.put("wl_total", Long.valueOf(mo14651a.f15422f + mo14651a.f15425i));
            reporter = NetManager.getReporter();
            if (reporter == null) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static AbstractC7511s.AbstractC7514c get() {
        return new AbstractC7511s.AbstractC7514c() { // from class: com.efs.sdk.net.OkHttpListener.1
            @Override // p448h.AbstractC7511s.AbstractC7514c
            public final AbstractC7511s create(AbstractC7291e abstractC7291e) {
                return new OkHttpListener();
            }
        };
    }

    @Override // p448h.AbstractC7511s
    public void callEnd(AbstractC7291e abstractC7291e) {
        super.callEnd(abstractC7291e);
        try {
            Log.m17856d("NetTrace-Listener", "callEnd");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "callEnd net enable false.");
                return;
            }
            m17963a(C4159c.f15427b);
            m17962a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void callFailed(AbstractC7291e abstractC7291e, IOException iOException) {
        super.callFailed(abstractC7291e, iOException);
        try {
            Log.m17856d("NetTrace-Listener", "callFailed");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "callFailed net enable false.");
                return;
            }
            m17963a(C4159c.f15428c);
            m17962a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void callStart(AbstractC7291e abstractC7291e) {
        super.callStart(abstractC7291e);
        try {
            Log.m17856d("NetTrace-Listener", "callStart");
            if (NetManager.getNetConfigManager() != null && NetManager.getNetConfigManager().enableTracer()) {
                this.f15395c = true;
            }
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "callStart net enable false.");
                return;
            }
            this.f15394b = String.valueOf(f15393a.getAndIncrement());
            Log.m17864i("NetTrace-Listener", "requestId is" + this.f15394b);
            m17963a(C4159c.f15426a);
            String c7526w = abstractC7291e.mo25232S().mo25193k().toString();
            C4159c mo14653c = C4143a.m17965a().mo14653c(this.f15394b);
            if (mo14653c == null) {
                return;
            }
            mo14653c.f15453B = c7526w;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void connectEnd(AbstractC7291e abstractC7291e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7271b0 enumC7271b0) {
        super.connectEnd(abstractC7291e, inetSocketAddress, proxy, enumC7271b0);
        try {
            Log.m17856d("NetTrace-Listener", "connectEnd");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "connectEnd net enable false.");
                return;
            }
            m17963a(C4159c.f15434i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void connectFailed(AbstractC7291e abstractC7291e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7271b0 enumC7271b0, IOException iOException) {
        super.connectFailed(abstractC7291e, inetSocketAddress, proxy, enumC7271b0, iOException);
        try {
            Log.m17856d("NetTrace-Listener", "connectFailed");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "connectFailed net enable false.");
                return;
            }
            m17963a(C4159c.f15435j);
            m17962a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void connectStart(AbstractC7291e abstractC7291e, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.connectStart(abstractC7291e, inetSocketAddress, proxy);
        try {
            Log.m17856d("NetTrace-Listener", "connectStart");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "connectStart net enable false.");
                return;
            }
            m17963a(C4159c.f15431f);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void dnsEnd(AbstractC7291e abstractC7291e, String str, List<InetAddress> list) {
        super.dnsEnd(abstractC7291e, str, list);
        try {
            Log.m17856d("NetTrace-Listener", "dnsEnd");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "dnsEnd net enable false.");
                return;
            }
            m17963a(C4159c.f15430e);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void dnsStart(AbstractC7291e abstractC7291e, String str) {
        super.dnsStart(abstractC7291e, str);
        try {
            Log.m17856d("NetTrace-Listener", "dnsStart");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "dnsStart net enable false.");
                return;
            }
            m17963a(C4159c.f15429d);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void requestBodyEnd(AbstractC7291e abstractC7291e, long j) {
        super.requestBodyEnd(abstractC7291e, j);
        try {
            Log.m17856d("NetTrace-Listener", "requestBodyEnd");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "requestBodyEnd net enable false.");
                return;
            }
            m17963a(C4159c.f15439n);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void requestBodyStart(AbstractC7291e abstractC7291e) {
        super.requestBodyStart(abstractC7291e);
        try {
            Log.m17856d("NetTrace-Listener", "requestBodyStart");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "requestBodyStart net enable false.");
                return;
            }
            m17963a(C4159c.f15438m);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void requestHeadersEnd(AbstractC7291e abstractC7291e, C7281c0 c7281c0) {
        super.requestHeadersEnd(abstractC7291e, c7281c0);
        try {
            Log.m17856d("NetTrace-Listener", "requestHeadersEnd");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "requestHeadersEnd net enable false.");
                return;
            }
            m17963a(C4159c.f15437l);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void requestHeadersStart(AbstractC7291e abstractC7291e) {
        super.requestHeadersStart(abstractC7291e);
        try {
            Log.m17856d("NetTrace-Listener", "requestHeadersStart");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "requestHeadersStart net enable false.");
                return;
            }
            m17963a(C4159c.f15436k);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void responseBodyEnd(AbstractC7291e abstractC7291e, long j) {
        super.responseBodyEnd(abstractC7291e, j);
        try {
            Log.m17856d("NetTrace-Listener", "responseBodyEnd");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "responseBodyEnd net enable false.");
                return;
            }
            m17963a(C4159c.f15443r);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void responseBodyStart(AbstractC7291e abstractC7291e) {
        super.responseBodyStart(abstractC7291e);
        try {
            Log.m17856d("NetTrace-Listener", "responseBodyStart");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "responseBodyStart net enable false.");
                return;
            }
            m17963a(C4159c.f15442q);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void responseHeadersEnd(AbstractC7291e abstractC7291e, C7293e0 c7293e0) {
        super.responseHeadersEnd(abstractC7291e, c7293e0);
        try {
            Log.m17856d("NetTrace-Listener", "responseHeadersEnd");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "responseHeadersEnd net enable false.");
                return;
            }
            m17963a(C4159c.f15441p);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void responseHeadersStart(AbstractC7291e abstractC7291e) {
        super.responseHeadersStart(abstractC7291e);
        try {
            Log.m17856d("NetTrace-Listener", "responseHeadersStart");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "responseHeadersStart net enable false.");
                return;
            }
            m17963a(C4159c.f15440o);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void secureConnectEnd(AbstractC7291e abstractC7291e, C7518u c7518u) {
        super.secureConnectEnd(abstractC7291e, c7518u);
        try {
            Log.m17856d("NetTrace-Listener", "secureConnectEnd");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "secureConnectEnd net enable false.");
                return;
            }
            m17963a(C4159c.f15433h);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // p448h.AbstractC7511s
    public void secureConnectStart(AbstractC7291e abstractC7291e) {
        super.secureConnectStart(abstractC7291e);
        try {
            Log.m17856d("NetTrace-Listener", "secureConnectStart");
            if (!this.f15395c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m17856d("NetTrace-Listener", "secureConnectStart net enable false.");
                return;
            }
            m17963a(C4159c.f15432g);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
