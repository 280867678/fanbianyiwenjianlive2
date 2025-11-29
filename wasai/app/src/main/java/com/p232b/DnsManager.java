package com.p232b;

import android.content.Context;
import android.net.Proxy;
import android.os.Build;
import android.text.TextUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* renamed from: com.b.cf */
/* loaded from: classes.dex */
public final class DnsManager {

    /* renamed from: c */
    private static DnsManager f12804c;

    /* renamed from: a */
    C2603ci f12805a;

    /* renamed from: b */
    int f12806b;

    /* renamed from: d */
    private Object f12807d;

    /* renamed from: e */
    private Context f12808e;

    /* renamed from: f */
    private ExecutorService f12809f;

    /* renamed from: g */
    private boolean f12810g;

    /* renamed from: h */
    private boolean f12811h;

    /* renamed from: i */
    private final int f12812i;

    /* renamed from: j */
    private String f12813j;

    /* renamed from: k */
    private String f12814k;

    /* renamed from: l */
    private String[] f12815l;

    /* renamed from: m */
    private final int f12816m;

    /* renamed from: n */
    private final int f12817n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DnsManager.java */
    /* renamed from: com.b.cf$a */
    /* loaded from: classes.dex */
    public class RunnableC2601a implements Runnable {

        /* renamed from: a */
        C2603ci f12818a;

        RunnableC2601a(C2603ci ciVar) {
            this.f12818a = null;
            this.f12818a = ciVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DnsManager.this.f12806b++;
            DnsManager.this.m12185b(this.f12818a);
            DnsManager cfVar = DnsManager.this;
            cfVar.f12806b--;
        }
    }

    private DnsManager() {
        this.f12807d = null;
        this.f12808e = null;
        this.f12809f = null;
        this.f12810g = false;
        this.f12811h = true;
        this.f12805a = null;
        this.f12812i = 2;
        this.f12813j = "";
        this.f12814k = "";
        this.f12815l = null;
        this.f12806b = 0;
        this.f12816m = 5;
        this.f12817n = 2;
    }

    private DnsManager(Context context) {
        this.f12807d = null;
        this.f12808e = null;
        this.f12809f = null;
        int i = 0;
        this.f12810g = false;
        this.f12811h = true;
        this.f12805a = null;
        this.f12812i = 2;
        this.f12813j = "";
        this.f12814k = "";
        this.f12815l = null;
        this.f12806b = 0;
        this.f12816m = 5;
        this.f12817n = 2;
        this.f12808e = context;
        Context context2 = this.f12808e;
        try {
            if (C2605cl.m12109v()) {
                C2651dn a = C2607cm.m12094a("HttpDNS", "1.0.0");
                if (ReportUtil.m12048a(context2, a)) {
                    try {
                        this.f12807d = C2684x.m11592a(context2, a, "com.autonavi.httpdns.HttpDnsManager", null, new Class[]{Context.class}, new Object[]{context2});
                    } catch (Throwable unused) {
                    }
                    if (this.f12807d != null) {
                        i = 1;
                    }
                    ReportUtil.m12047a(context2, "HttpDns", i);
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "DNSManager", "initHttpDns");
        }
    }

    /* renamed from: a */
    public static DnsManager m12190a(Context context) {
        if (f12804c == null) {
            f12804c = new DnsManager(context);
        }
        return f12804c;
    }

    /* renamed from: a */
    private String m12188a(String str) {
        String str2 = null;
        if (m12182e()) {
            int i = 1;
            try {
                String[] strArr = (String[]) C2609cp.m12066a(this.f12807d, "getIpsByHostAsync", str);
                if (strArr != null && strArr.length > 0) {
                    if (this.f12815l == null) {
                        this.f12815l = strArr;
                        str2 = strArr[0];
                    } else if (m12187a(strArr, this.f12815l)) {
                        str2 = this.f12815l[0];
                    } else {
                        this.f12815l = strArr;
                        str2 = strArr[0];
                    }
                }
            } catch (Throwable unused) {
                i = 0;
            }
            ReportUtil.m12035b(this.f12808e, "HttpDns", i);
        }
        return str2;
    }

    /* renamed from: a */
    private static boolean m12187a(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 == null) {
            return false;
        }
        if (strArr == null && strArr2 != null) {
            return false;
        }
        if (strArr == null && strArr2 == null) {
            return true;
        }
        try {
            if (strArr.length != strArr2.length) {
                return false;
            }
            ArrayList arrayList = new ArrayList(12);
            ArrayList arrayList2 = new ArrayList(12);
            arrayList.addAll(Arrays.asList(strArr));
            arrayList2.addAll(Arrays.asList(strArr2));
            Collections.sort(arrayList);
            Collections.sort(arrayList2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (!((String) arrayList.get(i)).equals(arrayList2.get(i))) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static void m12183d() {
        f12804c = null;
    }

    /* renamed from: e */
    private boolean m12182e() {
        return C2605cl.m12109v() && this.f12807d != null && !m12181f() && C2611ct.m12016b(this.f12808e, "pref", "dns_faile_count_total", 0L) < 2;
    }

    /* renamed from: f */
    private boolean m12181f() {
        int i;
        String str = null;
        try {
            if (Build.VERSION.SDK_INT >= 14) {
                str = System.getProperty("http.proxyHost");
                String property = System.getProperty("http.proxyPort");
                if (property == null) {
                    property = "-1";
                }
                i = Integer.parseInt(property);
            } else {
                str = Proxy.getHost(this.f12808e);
                i = Proxy.getPort(this.f12808e);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            i = -1;
        }
        return (str == null || i == -1) ? false : true;
    }

    /* renamed from: a */
    public final void m12191a() {
        if (TextUtils.isEmpty(this.f12814k)) {
            return;
        }
        if (TextUtils.isEmpty(this.f12813j) || !this.f12814k.equals(this.f12813j)) {
            String str = this.f12814k;
            this.f12813j = str;
            C2611ct.m12020a(this.f12808e, "ip", "last_ip", str);
        }
    }

    /* renamed from: a */
    public final void m12189a(C2603ci ciVar) {
        try {
            this.f12810g = false;
            if (m12182e() && ciVar != null) {
                this.f12805a = ciVar;
                String c = ciVar.mo11579c();
                String host = new URL(c).getHost();
                if (!"http://abroad.apilocate.amap.com/mobile/binary".equals(c) && !"abroad.apilocate.amap.com".equals(host)) {
                    String str = "apilocate.amap.com".equalsIgnoreCase(host) ? "httpdns.apilocate.amap.com" : host;
                    String a = m12188a(str);
                    if (this.f12811h && TextUtils.isEmpty(a)) {
                        this.f12811h = false;
                        a = C2611ct.m12015b(this.f12808e, "ip", "last_ip", "");
                        if (!TextUtils.isEmpty(a)) {
                            this.f12813j = a;
                        }
                    }
                    if (!TextUtils.isEmpty(a)) {
                        this.f12814k = a;
                        ciVar.f12832g = c.replace(host, a);
                        ciVar.mo11581a().put("host", str);
                        ciVar.m12171a(str);
                        this.f12810g = true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public final void m12186b() {
        if (this.f12810g) {
            C2611ct.m12021a(this.f12808e, "pref", "dns_faile_count_total", 0L);
        }
    }

    /* renamed from: b */
    final synchronized void m12185b(C2603ci ciVar) {
        try {
            ciVar.f12832g = C2607cm.m12104a();
            long b = C2611ct.m12016b(this.f12808e, "pref", "dns_faile_count_total", 0L);
            if (b < 2) {
                C2539ao.m12470a();
                C2539ao.m12468a(ciVar, false);
                long j = b + 1;
                if (j >= 2) {
                    RollBackDynamic.m12027a(this.f12808e, "HttpDNS", "dns failed too much");
                }
                C2611ct.m12021a(this.f12808e, "pref", "dns_faile_count_total", j);
            }
        } catch (Throwable unused) {
            C2611ct.m12021a(this.f12808e, "pref", "dns_faile_count_total", 0L);
        }
    }

    /* renamed from: c */
    public final void m12184c() {
        String[] strArr;
        try {
            if (m12182e()) {
                if (!(!this.f12810g || this.f12815l == null || (strArr = this.f12815l) == null)) {
                    try {
                        if (strArr.length > 1) {
                            ArrayList arrayList = new ArrayList(12);
                            arrayList.addAll(Arrays.asList(strArr));
                            Iterator it2 = arrayList.iterator();
                            it2.remove();
                            arrayList.add((String) it2.next());
                            arrayList.toArray(strArr);
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (this.f12806b <= 5 && this.f12810g) {
                    if (this.f12809f == null) {
                        this.f12809f = C2664k.m11670d();
                    }
                    if (!this.f12809f.isShutdown()) {
                        this.f12809f.submit(new RunnableC2601a(this.f12805a));
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
