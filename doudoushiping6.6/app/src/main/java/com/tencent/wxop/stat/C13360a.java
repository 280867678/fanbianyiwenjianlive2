package com.tencent.wxop.stat;

import android.content.Context;
import android.content.IntentFilter;
import com.alipay.sdk.util.C2794j;
import com.tencent.wxop.stat.common.C13397e;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13410r;
import com.tencent.wxop.stat.common.StatConstants;
import com.tencent.wxop.stat.common.StatLogger;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;
import org.apache.http.HttpHost;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.a */
/* loaded from: classes5.dex */
public class C13360a {

    /* renamed from: g */
    private static C13360a f46747g;

    /* renamed from: e */
    private C13397e f46752e;

    /* renamed from: h */
    private Context f46754h;

    /* renamed from: i */
    private StatLogger f46755i;

    /* renamed from: a */
    private List<String> f46748a = null;

    /* renamed from: b */
    private volatile int f46749b = 2;

    /* renamed from: c */
    private volatile String f46750c = "";

    /* renamed from: d */
    private volatile HttpHost f46751d = null;

    /* renamed from: f */
    private int f46753f = 0;

    private C13360a(Context context) {
        this.f46752e = null;
        this.f46754h = null;
        this.f46755i = null;
        this.f46754h = context.getApplicationContext();
        this.f46752e = new C13397e();
        C13427i.m26163a(context);
        this.f46755i = C13404l.m26245b();
        m26338l();
        m26341i();
        m26343g();
    }

    /* renamed from: a */
    public static C13360a m26352a(Context context) {
        if (f46747g == null) {
            synchronized (C13360a.class) {
                if (f46747g == null) {
                    f46747g = new C13360a(context);
                }
            }
        }
        return f46747g;
    }

    /* renamed from: b */
    private boolean m26348b(String str) {
        return Pattern.compile("(2[5][0-5]|2[0-4]\\d|1\\d{2}|\\d{1,2})\\.(25[0-5]|2[0-4]\\d|1\\d{2}|\\d{1,2})\\.(25[0-5]|2[0-4]\\d|1\\d{2}|\\d{1,2})\\.(25[0-5]|2[0-4]\\d|1\\d{2}|\\d{1,2})").matcher(str).matches();
    }

    /* renamed from: i */
    private void m26341i() {
        this.f46748a = new ArrayList(10);
        this.f46748a.add("117.135.169.101");
        this.f46748a.add("140.207.54.125");
        this.f46748a.add("180.153.8.53");
        this.f46748a.add("120.198.203.175");
        this.f46748a.add("14.17.43.18");
        this.f46748a.add("163.177.71.186");
        this.f46748a.add("111.30.131.31");
        this.f46748a.add("123.126.121.167");
        this.f46748a.add("123.151.152.111");
        this.f46748a.add("113.142.45.79");
        this.f46748a.add("123.138.162.90");
        this.f46748a.add("103.7.30.94");
    }

    /* renamed from: j */
    private String m26340j() {
        try {
            return !m26348b(StatConstants.MTA_SERVER_HOST) ? InetAddress.getByName(StatConstants.MTA_SERVER_HOST).getHostAddress() : "";
        } catch (Exception e) {
            this.f46755i.m26286e((Throwable) e);
            return "";
        }
    }

    /* renamed from: k */
    private void m26339k() {
        String j = m26340j();
        if (StatConfig.isDebugEnable()) {
            StatLogger statLogger = this.f46755i;
            statLogger.m26285i("remoteIp ip is " + j);
        }
        if (C13404l.m26240c(j)) {
            if (!this.f46748a.contains(j)) {
                String str = this.f46748a.get(this.f46753f);
                if (StatConfig.isDebugEnable()) {
                    StatLogger statLogger2 = this.f46755i;
                    statLogger2.m26283w(j + " not in ip list, change to:" + str);
                }
                j = str;
            }
            StatConfig.setStatReportUrl("http://" + j + ":80/mstat/report");
        }
    }

    /* renamed from: l */
    private void m26338l() {
        this.f46749b = 0;
        this.f46751d = null;
        this.f46750c = null;
    }

    /* renamed from: a */
    public HttpHost m26353a() {
        return this.f46751d;
    }

    /* renamed from: a */
    public void m26350a(String str) {
        String[] split;
        if (StatConfig.isDebugEnable()) {
            this.f46755i.m26285i("updateIpList " + str);
        }
        try {
            if (C13404l.m26240c(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.length() > 0) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String string = jSONObject.getString(keys.next());
                        if (C13404l.m26240c(string)) {
                            for (String str2 : string.split(C2794j.f5764b)) {
                                if (C13404l.m26240c(str2)) {
                                    String[] split2 = str2.split(C16737c.f52579I);
                                    if (split2.length > 1) {
                                        String str3 = split2[0];
                                        if (m26348b(str3) && !this.f46748a.contains(str3)) {
                                            if (StatConfig.isDebugEnable()) {
                                                this.f46755i.m26285i("add new ip:" + str3);
                                            }
                                            this.f46748a.add(str3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            this.f46755i.m26286e((Throwable) e);
        }
        this.f46753f = new Random().nextInt(this.f46748a.size());
    }

    /* renamed from: b */
    public String m26349b() {
        return this.f46750c;
    }

    /* renamed from: c */
    public int m26347c() {
        return this.f46749b;
    }

    /* renamed from: d */
    public void m26346d() {
        this.f46753f = (this.f46753f + 1) % this.f46748a.size();
    }

    /* renamed from: e */
    public boolean m26345e() {
        return this.f46749b == 1;
    }

    /* renamed from: f */
    public boolean m26344f() {
        return this.f46749b != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m26343g() {
        if (C13410r.m26189f(this.f46754h)) {
            if (StatConfig.f46697g) {
                m26339k();
            }
            this.f46750c = C13404l.m26228j(this.f46754h);
            if (StatConfig.isDebugEnable()) {
                StatLogger statLogger = this.f46755i;
                statLogger.m26285i("NETWORK name:" + this.f46750c);
            }
            if (C13404l.m26240c(this.f46750c)) {
                this.f46749b = "WIFI".equalsIgnoreCase(this.f46750c) ? 1 : 2;
                this.f46751d = C13404l.m26253a(this.f46754h);
            }
            if (StatServiceImpl.m26381a()) {
                StatServiceImpl.m26364d(this.f46754h);
                return;
            }
            return;
        }
        if (StatConfig.isDebugEnable()) {
            this.f46755i.m26285i("NETWORK TYPE: network is close.");
        }
        m26338l();
    }

    /* renamed from: h */
    public void m26342h() {
        this.f46754h.getApplicationContext().registerReceiver(new C13387b(this), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }
}
