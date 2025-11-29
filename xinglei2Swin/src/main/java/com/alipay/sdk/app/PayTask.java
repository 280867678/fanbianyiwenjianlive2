package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.packet.impl.f;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.H5PayResultModel;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.i;
import com.alipay.sdk.util.l;
import com.alipay.sdk.util.n;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.youdao.sdk.common.YoudaoParams;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.eclipse.jetty.http.HttpMethods;
import org.json.JSONObject;

public class PayTask {
    static final Object a = e.class;
    private static long h = 0;
    private static final long i = 3000;
    private static long j = -1;
    private Activity b;
    private com.alipay.sdk.widget.a c;
    private String d = "wappaygw.alipay.com/service/rest.htm";
    private String e = "mclient.alipay.com/service/rest.htm";
    private String f = "mclient.alipay.com/home/exterfaceAssign.htm";
    private Map<String, a> g = new HashMap();

    private class a {
        final /* synthetic */ PayTask a;
        private String b;
        private String c;
        private String d;
        private String e;

        private a(PayTask payTask) {
            this.a = payTask;
            payTask = "";
            this.b = payTask;
            this.c = payTask;
            this.d = payTask;
            this.e = payTask;
        }

        public String a() {
            return this.b;
        }

        public void a(String str) {
            this.b = str;
        }

        public String b() {
            return this.d;
        }

        public void b(String str) {
            this.d = str;
        }

        public String c() {
            return this.c;
        }

        public void c(String str) {
            this.c = str;
        }

        public String d() {
            return this.e;
        }

        public void d(String str) {
            this.e = str;
        }
    }

    public String getVersion() {
        return "15.7.4";
    }

    public PayTask(Activity activity) {
        this.b = activity;
        b.a().a(this.b);
        this.c = new com.alipay.sdk.widget.a(activity, com.alipay.sdk.widget.a.b);
    }

    public synchronized String pay(String str, boolean z) {
        return a(new com.alipay.sdk.sys.a(this.b, str, "pay"), str, z);
    }

    private synchronized String a(com.alipay.sdk.sys.a aVar, String str, boolean z) {
        if (b()) {
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, "RepPay", "");
            return j.d();
        }
        if (z) {
            showLoading();
        }
        if (str.contains("payment_inst=")) {
            z = str.substring(str.indexOf("payment_inst=") + 13);
            int indexOf = z.indexOf(38);
            if (indexOf > 0) {
                z = z.substring(0, indexOf);
            }
            i.a(z.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            i.a("");
        }
        if (str.contains(com.alipay.sdk.cons.a.t)) {
            com.alipay.sdk.cons.a.u = true;
        }
        if (com.alipay.sdk.cons.a.u) {
            if (str.startsWith(com.alipay.sdk.cons.a.v)) {
                str = str.substring(str.indexOf(com.alipay.sdk.cons.a.v) + 53);
            } else if (str.startsWith(com.alipay.sdk.cons.a.w)) {
                str = str.substring(str.indexOf(com.alipay.sdk.cons.a.w) + 52);
            }
        }
        try {
            z = com.alipay.sdk.cons.a.x;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pay prepared: ");
            stringBuilder.append(str);
            com.alipay.sdk.util.c.b(z, stringBuilder.toString());
            z = a(str, aVar);
            String str2 = com.alipay.sdk.cons.a.x;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("pay raw result: ");
            stringBuilder2.append(z);
            com.alipay.sdk.util.c.b(str2, stringBuilder2.toString());
            i.a(aVar, this.b.getApplicationContext(), z);
        } catch (Throwable th) {
            str2 = j.c();
            com.alipay.sdk.util.c.a(th);
            z = str2;
            aVar = com.alipay.sdk.cons.a.x;
            str = new StringBuilder();
            str.append("pay returning: ");
            str.append(z);
            com.alipay.sdk.util.c.b(aVar, str.toString());
            return z;
        } finally {
            str2 = c.b;
            String str3 = c.O;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("");
            stringBuilder3.append(SystemClock.elapsedRealtime());
            com.alipay.sdk.app.statistic.a.b(aVar, str2, str3, stringBuilder3.toString());
            com.alipay.sdk.data.a.j().a(aVar, this.b.getApplicationContext());
            dismissLoading();
            Context applicationContext = this.b.getApplicationContext();
            com.alipay.sdk.app.statistic.a.b(applicationContext, aVar, str, aVar.p);
        }
        aVar = com.alipay.sdk.cons.a.x;
        str = new StringBuilder();
        str.append("pay returning: ");
        str.append(z);
        com.alipay.sdk.util.c.b(aVar, str.toString());
        return z;
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        com.alipay.sdk.sys.a aVar;
        aVar = new com.alipay.sdk.sys.a(this.b, str, "payV2");
        return l.a(aVar, a(aVar, str, z));
    }

    public synchronized String fetchTradeToken() {
        return i.a(new com.alipay.sdk.sys.a(this.b, "", "fetchTradeToken"), this.b.getApplicationContext());
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        str = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(str)) {
            String str2 = com.alipay.sdk.cons.a.x;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("intercepted: ");
            stringBuilder.append(str);
            com.alipay.sdk.util.c.b(str2, stringBuilder.toString());
            new Thread(new g(this, str, z, h5PayCallback)).start();
        }
        return TextUtils.isEmpty(str) ^ 1;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.lang.String fetchOrderInfoFromH5PayUrl(java.lang.String r17) {
        /*
        r16 = this;
        r8 = r16;
        r0 = r17;
        monitor-enter(r16);
        r1 = android.text.TextUtils.isEmpty(r17);	 Catch:{ all -> 0x04c2 }
        if (r1 != 0) goto L_0x04c6;
    L_0x000b:
        r9 = r17.trim();	 Catch:{ all -> 0x04c2 }
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "https://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.d;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r1 = r9.startsWith(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 != 0) goto L_0x0041;
    L_0x0028:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "http://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.d;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r1 = r9.startsWith(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 == 0) goto L_0x00b0;
    L_0x0041:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "(http|https)://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.d;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = "\\?";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r2 = "";
        r1 = r9.replaceFirst(r1, r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.trim();	 Catch:{ all -> 0x04c2 }
        r2 = android.text.TextUtils.isEmpty(r1);	 Catch:{ all -> 0x04c2 }
        if (r2 != 0) goto L_0x00b0;
    L_0x0069:
        r0 = com.alipay.sdk.util.n.b(r1);	 Catch:{ all -> 0x04c2 }
        r1 = "req_data";
        r0 = r0.get(r1);	 Catch:{ all -> 0x04c2 }
        r0 = (java.lang.String) r0;	 Catch:{ all -> 0x04c2 }
        r1 = "<request_token>";
        r2 = "</request_token>";
        r0 = com.alipay.sdk.util.n.a(r1, r2, r0);	 Catch:{ all -> 0x04c2 }
        r1 = new com.alipay.sdk.sys.a;	 Catch:{ all -> 0x04c2 }
        r2 = r8.b;	 Catch:{ all -> 0x04c2 }
        r3 = "";
        r4 = "";
        r1.<init>(r2, r3, r4);	 Catch:{ all -> 0x04c2 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r2.<init>();	 Catch:{ all -> 0x04c2 }
        r3 = "_input_charset=\"utf-8\"&ordertoken=\"";
        r2.append(r3);	 Catch:{ all -> 0x04c2 }
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"";
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = "sc";
        r3 = "h5tonative";
        r0 = r1.a(r0, r3);	 Catch:{ all -> 0x04c2 }
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = "\"";
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = r2.toString();	 Catch:{ all -> 0x04c2 }
        monitor-exit(r16);
        return r0;
    L_0x00b0:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "https://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.e;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r1 = r9.startsWith(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 != 0) goto L_0x00e2;
    L_0x00c9:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "http://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.e;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r1 = r9.startsWith(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 == 0) goto L_0x0151;
    L_0x00e2:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "(http|https)://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.e;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = "\\?";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r2 = "";
        r1 = r9.replaceFirst(r1, r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.trim();	 Catch:{ all -> 0x04c2 }
        r2 = android.text.TextUtils.isEmpty(r1);	 Catch:{ all -> 0x04c2 }
        if (r2 != 0) goto L_0x0151;
    L_0x010a:
        r0 = com.alipay.sdk.util.n.b(r1);	 Catch:{ all -> 0x04c2 }
        r1 = "req_data";
        r0 = r0.get(r1);	 Catch:{ all -> 0x04c2 }
        r0 = (java.lang.String) r0;	 Catch:{ all -> 0x04c2 }
        r1 = "<request_token>";
        r2 = "</request_token>";
        r0 = com.alipay.sdk.util.n.a(r1, r2, r0);	 Catch:{ all -> 0x04c2 }
        r1 = new com.alipay.sdk.sys.a;	 Catch:{ all -> 0x04c2 }
        r2 = r8.b;	 Catch:{ all -> 0x04c2 }
        r3 = "";
        r4 = "";
        r1.<init>(r2, r3, r4);	 Catch:{ all -> 0x04c2 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r2.<init>();	 Catch:{ all -> 0x04c2 }
        r3 = "_input_charset=\"utf-8\"&ordertoken=\"";
        r2.append(r3);	 Catch:{ all -> 0x04c2 }
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"";
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = "sc";
        r3 = "h5tonative";
        r0 = r1.a(r0, r3);	 Catch:{ all -> 0x04c2 }
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = "\"";
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = r2.toString();	 Catch:{ all -> 0x04c2 }
        monitor-exit(r16);
        return r0;
    L_0x0151:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "https://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.f;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r1 = r9.startsWith(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 != 0) goto L_0x0183;
    L_0x016a:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "http://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.f;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r1 = r9.startsWith(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 == 0) goto L_0x01f4;
    L_0x0183:
        r1 = "alipay.wap.create.direct.pay.by.user";
        r1 = r9.contains(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 != 0) goto L_0x0193;
    L_0x018b:
        r1 = "create_forex_trade_wap";
        r1 = r9.contains(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 == 0) goto L_0x01f4;
    L_0x0193:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "(http|https)://";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = r8.f;	 Catch:{ all -> 0x04c2 }
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r2 = "\\?";
        r1.append(r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.toString();	 Catch:{ all -> 0x04c2 }
        r2 = "";
        r1 = r9.replaceFirst(r1, r2);	 Catch:{ all -> 0x04c2 }
        r1 = r1.trim();	 Catch:{ all -> 0x04c2 }
        r1 = android.text.TextUtils.isEmpty(r1);	 Catch:{ all -> 0x04c2 }
        if (r1 != 0) goto L_0x01f4;
    L_0x01bb:
        r1 = new com.alipay.sdk.sys.a;	 Catch:{ all -> 0x04c2 }
        r2 = r8.b;	 Catch:{ all -> 0x04c2 }
        r3 = "";
        r4 = "";
        r1.<init>(r2, r3, r4);	 Catch:{ all -> 0x04c2 }
        r2 = new org.json.JSONObject;	 Catch:{ all -> 0x04c2 }
        r2.<init>();	 Catch:{ all -> 0x04c2 }
        r3 = "url";
        r2.put(r3, r0);	 Catch:{ all -> 0x04c2 }
        r0 = "bizcontext";
        r3 = "sc";
        r4 = "h5tonative";
        r1 = r1.a(r3, r4);	 Catch:{ all -> 0x04c2 }
        r2.put(r0, r1);	 Catch:{ all -> 0x04c2 }
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r0.<init>();	 Catch:{ all -> 0x04c2 }
        r1 = "new_external_info==";
        r0.append(r1);	 Catch:{ all -> 0x04c2 }
        r1 = r2.toString();	 Catch:{ all -> 0x04c2 }
        r0.append(r1);	 Catch:{ all -> 0x04c2 }
        r0 = r0.toString();	 Catch:{ all -> 0x04c2 }
        monitor-exit(r16);
        return r0;
    L_0x01f4:
        r1 = "^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)";
        r1 = java.util.regex.Pattern.compile(r1);	 Catch:{ all -> 0x04c2 }
        r1 = r1.matcher(r0);	 Catch:{ all -> 0x04c2 }
        r1 = r1.find();	 Catch:{ all -> 0x04c2 }
        r10 = 0;
        if (r1 == 0) goto L_0x033e;
    L_0x0205:
        r1 = "?";
        r2 = "";
        r0 = com.alipay.sdk.util.n.a(r1, r2, r0);	 Catch:{ all -> 0x04c2 }
        r1 = android.text.TextUtils.isEmpty(r0);	 Catch:{ all -> 0x04c2 }
        if (r1 != 0) goto L_0x033e;
    L_0x0213:
        r0 = com.alipay.sdk.util.n.b(r0);	 Catch:{ all -> 0x04c2 }
        r11 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r11.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = 0;
        r3 = 1;
        r4 = "trade_no";
        r1 = "trade_no";
        r5 = "alipay_trade_no";
        r7 = new java.lang.String[]{r1, r5};	 Catch:{ all -> 0x04c2 }
        r1 = r16;
        r5 = r11;
        r6 = r0;
        r1 = r1.a(r2, r3, r4, r5, r6, r7);	 Catch:{ all -> 0x04c2 }
        if (r1 == 0) goto L_0x033e;
    L_0x0232:
        r2 = 1;
        r3 = 0;
        r4 = "pay_phase_id";
        r1 = "payPhaseId";
        r5 = "pay_phase_id";
        r6 = "out_relation_id";
        r7 = new java.lang.String[]{r1, r5, r6};	 Catch:{ all -> 0x04c2 }
        r1 = r16;
        r5 = r11;
        r6 = r0;
        r1.a(r2, r3, r4, r5, r6, r7);	 Catch:{ all -> 0x04c2 }
        r1 = "&biz_sub_type=\"TRADE\"";
        r11.append(r1);	 Catch:{ all -> 0x04c2 }
        r1 = "&biz_type=\"trade\"";
        r11.append(r1);	 Catch:{ all -> 0x04c2 }
        r1 = "app_name";
        r1 = r0.get(r1);	 Catch:{ all -> 0x04c2 }
        r1 = (java.lang.String) r1;	 Catch:{ all -> 0x04c2 }
        r2 = android.text.TextUtils.isEmpty(r1);	 Catch:{ all -> 0x04c2 }
        if (r2 == 0) goto L_0x0270;
    L_0x025f:
        r2 = "cid";
        r2 = r0.get(r2);	 Catch:{ all -> 0x04c2 }
        r2 = (java.lang.CharSequence) r2;	 Catch:{ all -> 0x04c2 }
        r2 = android.text.TextUtils.isEmpty(r2);	 Catch:{ all -> 0x04c2 }
        if (r2 != 0) goto L_0x0270;
    L_0x026d:
        r1 = "ali1688";
        goto L_0x0294;
    L_0x0270:
        r2 = android.text.TextUtils.isEmpty(r1);	 Catch:{ all -> 0x04c2 }
        if (r2 == 0) goto L_0x0294;
    L_0x0276:
        r2 = "sid";
        r2 = r0.get(r2);	 Catch:{ all -> 0x04c2 }
        r2 = (java.lang.CharSequence) r2;	 Catch:{ all -> 0x04c2 }
        r2 = android.text.TextUtils.isEmpty(r2);	 Catch:{ all -> 0x04c2 }
        if (r2 == 0) goto L_0x0292;
    L_0x0284:
        r2 = "s_id";
        r2 = r0.get(r2);	 Catch:{ all -> 0x04c2 }
        r2 = (java.lang.CharSequence) r2;	 Catch:{ all -> 0x04c2 }
        r2 = android.text.TextUtils.isEmpty(r2);	 Catch:{ all -> 0x04c2 }
        if (r2 != 0) goto L_0x0294;
    L_0x0292:
        r1 = "tb";
    L_0x0294:
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r2.<init>();	 Catch:{ all -> 0x04c2 }
        r3 = "&app_name=\"";
        r2.append(r3);	 Catch:{ all -> 0x04c2 }
        r2.append(r1);	 Catch:{ all -> 0x04c2 }
        r1 = "\"";
        r2.append(r1);	 Catch:{ all -> 0x04c2 }
        r1 = r2.toString();	 Catch:{ all -> 0x04c2 }
        r11.append(r1);	 Catch:{ all -> 0x04c2 }
        r2 = 1;
        r3 = 1;
        r4 = "extern_token";
        r1 = "extern_token";
        r5 = "cid";
        r6 = "sid";
        r7 = "s_id";
        r7 = new java.lang.String[]{r1, r5, r6, r7};	 Catch:{ all -> 0x04c2 }
        r1 = r16;
        r5 = r11;
        r6 = r0;
        r1 = r1.a(r2, r3, r4, r5, r6, r7);	 Catch:{ all -> 0x04c2 }
        if (r1 != 0) goto L_0x02cb;
    L_0x02c7:
        r0 = "";
        monitor-exit(r16);
        return r0;
    L_0x02cb:
        r2 = 1;
        r3 = 0;
        r4 = "appenv";
        r1 = "appenv";
        r7 = new java.lang.String[]{r1};	 Catch:{ all -> 0x04c2 }
        r1 = r16;
        r5 = r11;
        r6 = r0;
        r1.a(r2, r3, r4, r5, r6, r7);	 Catch:{ all -> 0x04c2 }
        r1 = "&pay_channel_id=\"alipay_sdk\"";
        r11.append(r1);	 Catch:{ all -> 0x04c2 }
        r1 = new com.alipay.sdk.app.PayTask$a;	 Catch:{ all -> 0x04c2 }
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r2 = "return_url";
        r2 = r0.get(r2);	 Catch:{ all -> 0x04c2 }
        r2 = (java.lang.String) r2;	 Catch:{ all -> 0x04c2 }
        r1.a(r2);	 Catch:{ all -> 0x04c2 }
        r2 = "show_url";
        r2 = r0.get(r2);	 Catch:{ all -> 0x04c2 }
        r2 = (java.lang.String) r2;	 Catch:{ all -> 0x04c2 }
        r1.c(r2);	 Catch:{ all -> 0x04c2 }
        r2 = "pay_order_id";
        r0 = r0.get(r2);	 Catch:{ all -> 0x04c2 }
        r0 = (java.lang.String) r0;	 Catch:{ all -> 0x04c2 }
        r1.b(r0);	 Catch:{ all -> 0x04c2 }
        r0 = new com.alipay.sdk.sys.a;	 Catch:{ all -> 0x04c2 }
        r2 = r8.b;	 Catch:{ all -> 0x04c2 }
        r3 = "";
        r4 = "";
        r0.<init>(r2, r3, r4);	 Catch:{ all -> 0x04c2 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x04c2 }
        r2.<init>();	 Catch:{ all -> 0x04c2 }
        r3 = r11.toString();	 Catch:{ all -> 0x04c2 }
        r2.append(r3);	 Catch:{ all -> 0x04c2 }
        r3 = "&bizcontext=\"";
        r2.append(r3);	 Catch:{ all -> 0x04c2 }
        r3 = "sc";
        r4 = "h5tonative";
        r0 = r0.a(r3, r4);	 Catch:{ all -> 0x04c2 }
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = "\"";
        r2.append(r0);	 Catch:{ all -> 0x04c2 }
        r0 = r2.toString();	 Catch:{ all -> 0x04c2 }
        r2 = r8.g;	 Catch:{ all -> 0x04c2 }
        r2.put(r0, r1);	 Catch:{ all -> 0x04c2 }
        monitor-exit(r16);
        return r0;
    L_0x033e:
        r0 = "mclient.alipay.com/cashier/mobilepay.htm";
        r0 = r9.contains(r0);	 Catch:{ all -> 0x04c2 }
        r1 = 0;
        r2 = 1;
        if (r0 != 0) goto L_0x0490;
    L_0x0348:
        r0 = com.alipay.sdk.app.EnvUtils.isSandBox();	 Catch:{ all -> 0x04c2 }
        if (r0 == 0) goto L_0x0358;
    L_0x034e:
        r0 = "mobileclientgw.alipaydev.com/cashier/mobilepay.htm";
        r0 = r9.contains(r0);	 Catch:{ all -> 0x04c2 }
        if (r0 == 0) goto L_0x0358;
    L_0x0356:
        goto L_0x0490;
    L_0x0358:
        r0 = com.alipay.sdk.data.a.j();	 Catch:{ all -> 0x04c2 }
        r0 = r0.d();	 Catch:{ all -> 0x04c2 }
        if (r0 == 0) goto L_0x04c6;
    L_0x0362:
        r0 = "^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?";
        r0 = java.util.regex.Pattern.compile(r0);	 Catch:{ all -> 0x04c2 }
        r0 = r0.matcher(r9);	 Catch:{ all -> 0x04c2 }
        r0 = r0.find();	 Catch:{ all -> 0x04c2 }
        if (r0 == 0) goto L_0x04c6;
    L_0x0372:
        r0 = android.net.Uri.parse(r9);	 Catch:{ all -> 0x04c2 }
        r3 = "return_url";
        r3 = r0.getQueryParameter(r3);	 Catch:{ all -> 0x04c2 }
        r4 = "show_url";
        r4 = r0.getQueryParameter(r4);	 Catch:{ all -> 0x04c2 }
        r5 = "pay_order_id";
        r5 = r0.getQueryParameter(r5);	 Catch:{ all -> 0x04c2 }
        r6 = 2;
        r7 = new java.lang.String[r6];	 Catch:{ all -> 0x04c2 }
        r9 = "trade_nos";
        r9 = r0.getQueryParameter(r9);	 Catch:{ all -> 0x04c2 }
        r7[r1] = r9;	 Catch:{ all -> 0x04c2 }
        r9 = "alipay_trade_no";
        r9 = r0.getQueryParameter(r9);	 Catch:{ all -> 0x04c2 }
        r7[r2] = r9;	 Catch:{ all -> 0x04c2 }
        r7 = a(r7);	 Catch:{ all -> 0x04c2 }
        r9 = 3;
        r11 = new java.lang.String[r9];	 Catch:{ all -> 0x04c2 }
        r12 = "payPhaseId";
        r12 = r0.getQueryParameter(r12);	 Catch:{ all -> 0x04c2 }
        r11[r1] = r12;	 Catch:{ all -> 0x04c2 }
        r12 = "pay_phase_id";
        r12 = r0.getQueryParameter(r12);	 Catch:{ all -> 0x04c2 }
        r11[r2] = r12;	 Catch:{ all -> 0x04c2 }
        r12 = "out_relation_id";
        r12 = r0.getQueryParameter(r12);	 Catch:{ all -> 0x04c2 }
        r11[r6] = r12;	 Catch:{ all -> 0x04c2 }
        r11 = a(r11);	 Catch:{ all -> 0x04c2 }
        r12 = 4;
        r13 = new java.lang.String[r12];	 Catch:{ all -> 0x04c2 }
        r14 = "app_name";
        r14 = r0.getQueryParameter(r14);	 Catch:{ all -> 0x04c2 }
        r13[r1] = r14;	 Catch:{ all -> 0x04c2 }
        r14 = "cid";
        r14 = r0.getQueryParameter(r14);	 Catch:{ all -> 0x04c2 }
        r14 = android.text.TextUtils.isEmpty(r14);	 Catch:{ all -> 0x04c2 }
        if (r14 != 0) goto L_0x03d8;
    L_0x03d5:
        r14 = "ali1688";
        goto L_0x03da;
    L_0x03d8:
        r14 = "";
    L_0x03da:
        r13[r2] = r14;	 Catch:{ all -> 0x04c2 }
        r14 = "sid";
        r14 = r0.getQueryParameter(r14);	 Catch:{ all -> 0x04c2 }
        r14 = android.text.TextUtils.isEmpty(r14);	 Catch:{ all -> 0x04c2 }
        if (r14 != 0) goto L_0x03eb;
    L_0x03e8:
        r14 = "tb";
        goto L_0x03ed;
    L_0x03eb:
        r14 = "";
    L_0x03ed:
        r13[r6] = r14;	 Catch:{ all -> 0x04c2 }
        r14 = "s_id";
        r14 = r0.getQueryParameter(r14);	 Catch:{ all -> 0x04c2 }
        r14 = android.text.TextUtils.isEmpty(r14);	 Catch:{ all -> 0x04c2 }
        if (r14 != 0) goto L_0x03fe;
    L_0x03fb:
        r14 = "tb";
        goto L_0x0400;
    L_0x03fe:
        r14 = "";
    L_0x0400:
        r13[r9] = r14;	 Catch:{ all -> 0x04c2 }
        r13 = a(r13);	 Catch:{ all -> 0x04c2 }
        r14 = new java.lang.String[r12];	 Catch:{ all -> 0x04c2 }
        r15 = "extern_token";
        r15 = r0.getQueryParameter(r15);	 Catch:{ all -> 0x04c2 }
        r14[r1] = r15;	 Catch:{ all -> 0x04c2 }
        r15 = "cid";
        r15 = r0.getQueryParameter(r15);	 Catch:{ all -> 0x04c2 }
        r14[r2] = r15;	 Catch:{ all -> 0x04c2 }
        r15 = "sid";
        r15 = r0.getQueryParameter(r15);	 Catch:{ all -> 0x04c2 }
        r14[r6] = r15;	 Catch:{ all -> 0x04c2 }
        r15 = "s_id";
        r15 = r0.getQueryParameter(r15);	 Catch:{ all -> 0x04c2 }
        r14[r9] = r15;	 Catch:{ all -> 0x04c2 }
        r14 = a(r14);	 Catch:{ all -> 0x04c2 }
        r15 = new java.lang.String[r2];	 Catch:{ all -> 0x04c2 }
        r10 = "appenv";
        r0 = r0.getQueryParameter(r10);	 Catch:{ all -> 0x04c2 }
        r15[r1] = r0;	 Catch:{ all -> 0x04c2 }
        r0 = a(r15);	 Catch:{ all -> 0x04c2 }
        r10 = android.text.TextUtils.isEmpty(r7);	 Catch:{ all -> 0x04c2 }
        if (r10 != 0) goto L_0x04c6;
    L_0x0440:
        r10 = android.text.TextUtils.isEmpty(r13);	 Catch:{ all -> 0x04c2 }
        if (r10 != 0) goto L_0x04c6;
    L_0x0446:
        r10 = android.text.TextUtils.isEmpty(r14);	 Catch:{ all -> 0x04c2 }
        if (r10 != 0) goto L_0x04c6;
    L_0x044c:
        r10 = new com.alipay.sdk.sys.a;	 Catch:{ all -> 0x04c2 }
        r15 = r8.b;	 Catch:{ all -> 0x04c2 }
        r12 = "";
        r9 = "";
        r10.<init>(r15, r12, r9);	 Catch:{ all -> 0x04c2 }
        r9 = "trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"";
        r12 = 6;
        r12 = new java.lang.Object[r12];	 Catch:{ all -> 0x04c2 }
        r12[r1] = r7;	 Catch:{ all -> 0x04c2 }
        r12[r2] = r11;	 Catch:{ all -> 0x04c2 }
        r12[r6] = r13;	 Catch:{ all -> 0x04c2 }
        r1 = 3;
        r12[r1] = r14;	 Catch:{ all -> 0x04c2 }
        r1 = 4;
        r12[r1] = r0;	 Catch:{ all -> 0x04c2 }
        r0 = 5;
        r1 = "sc";
        r2 = "h5tonative";
        r1 = r10.a(r1, r2);	 Catch:{ all -> 0x04c2 }
        r12[r0] = r1;	 Catch:{ all -> 0x04c2 }
        r0 = java.lang.String.format(r9, r12);	 Catch:{ all -> 0x04c2 }
        r1 = new com.alipay.sdk.app.PayTask$a;	 Catch:{ all -> 0x04c2 }
        r2 = 0;
        r1.<init>();	 Catch:{ all -> 0x04c2 }
        r1.a(r3);	 Catch:{ all -> 0x04c2 }
        r1.c(r4);	 Catch:{ all -> 0x04c2 }
        r1.b(r5);	 Catch:{ all -> 0x04c2 }
        r1.d(r7);	 Catch:{ all -> 0x04c2 }
        r2 = r8.g;	 Catch:{ all -> 0x04c2 }
        r2.put(r0, r1);	 Catch:{ all -> 0x04c2 }
        monitor-exit(r16);
        return r0;
    L_0x0490:
        r0 = new com.alipay.sdk.sys.a;	 Catch:{ all -> 0x04c2 }
        r3 = r8.b;	 Catch:{ all -> 0x04c2 }
        r4 = "";
        r5 = "";
        r0.<init>(r3, r4, r5);	 Catch:{ all -> 0x04c2 }
        r3 = "sc";
        r4 = "h5tonative";
        r0 = r0.a(r3, r4);	 Catch:{ all -> 0x04c2 }
        r3 = new org.json.JSONObject;	 Catch:{ all -> 0x04c2 }
        r3.<init>();	 Catch:{ all -> 0x04c2 }
        r4 = "url";
        r3.put(r4, r9);	 Catch:{ all -> 0x04c2 }
        r4 = "bizcontext";
        r3.put(r4, r0);	 Catch:{ all -> 0x04c2 }
        r0 = "new_external_info==%s";
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x04c2 }
        r3 = r3.toString();	 Catch:{ all -> 0x04c2 }
        r2[r1] = r3;	 Catch:{ all -> 0x04c2 }
        r0 = java.lang.String.format(r0, r2);	 Catch:{ all -> 0x04c2 }
        monitor-exit(r16);
        return r0;
    L_0x04c2:
        r0 = move-exception;
        com.alipay.sdk.util.c.a(r0);	 Catch:{ all -> 0x04ca }
    L_0x04c6:
        r0 = "";
        monitor-exit(r16);
        return r0;
    L_0x04ca:
        r0 = move-exception;
        monitor-exit(r16);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.fetchOrderInfoFromH5PayUrl(java.lang.String):java.lang.String");
    }

    private static final String a(String... strArr) {
        String str = "";
        if (strArr == null) {
            return str;
        }
        for (Object obj : strArr) {
            if (!TextUtils.isEmpty(obj)) {
                return obj;
            }
        }
        return str;
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        synchronized (PayTask.class) {
            try {
                b.a().a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - h < ((long) com.alipay.sdk.data.a.j().f())) {
                    return false;
                }
                h = elapsedRealtime;
                com.alipay.sdk.data.a.j().a(com.alipay.sdk.sys.a.a(), context.getApplicationContext());
                return true;
            } catch (Throwable e) {
                com.alipay.sdk.util.c.a(e);
                return false;
            }
        }
    }

    private boolean a(boolean z, boolean z2, String str, StringBuilder stringBuilder, Map<String, String> map, String... strArr) {
        for (Object obj : strArr) {
            if (!TextUtils.isEmpty((CharSequence) map.get(obj))) {
                map = (String) map.get(obj);
                break;
            }
        }
        map = "";
        if (TextUtils.isEmpty(map) == null) {
            z2 = "\"";
            strArr = "=\"";
            if (z) {
                stringBuilder.append(com.alipay.sdk.sys.a.b);
                stringBuilder.append(str);
                stringBuilder.append(strArr);
                stringBuilder.append(map);
                stringBuilder.append(z2);
            } else {
                stringBuilder.append(str);
                stringBuilder.append(strArr);
                stringBuilder.append(map);
                stringBuilder.append(z2);
            }
        } else if (z2) {
            return false;
        }
        return true;
    }

    public synchronized H5PayResultModel h5Pay(com.alipay.sdk.sys.a aVar, String str, boolean z) {
        H5PayResultModel h5PayResultModel;
        h5PayResultModel = new H5PayResultModel();
        try {
            z = a(aVar, str, z).split(i.b);
            Map hashMap = new HashMap();
            for (String str2 : z) {
                int indexOf = str2.indexOf("={");
                if (indexOf >= 0) {
                    String substring = str2.substring(0, indexOf);
                    hashMap.put(substring, a(str2, substring));
                }
            }
            if (hashMap.containsKey(l.a)) {
                h5PayResultModel.setResultCode((String) hashMap.get(l.a));
            }
            h5PayResultModel.setReturnUrl(a(str, hashMap));
            if (TextUtils.isEmpty(h5PayResultModel.getReturnUrl()) != null) {
                com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.af, "");
            }
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.ag, th);
            com.alipay.sdk.util.c.a(th);
        }
        return h5PayResultModel;
    }

    private String a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean equals = ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND.equals(map.get(l.a));
        String str2 = (String) map.get(l.c);
        a aVar = (a) this.g.remove(str);
        String[] strArr = new String[2];
        String str3 = "";
        strArr[0] = aVar != null ? aVar.b() : str3;
        strArr[1] = aVar != null ? aVar.d() : str3;
        a(strArr);
        String str4 = "callBackUrl";
        if (map.containsKey(str4)) {
            return (String) map.get(str4);
        }
        if (str2.length() > 15) {
            String[] strArr2 = new String[6];
            str4 = "\"";
            strArr2[0] = n.a("&callBackUrl=\"", str4, str2);
            strArr2[1] = n.a("&call_back_url=\"", str4, str2);
            strArr2[2] = n.a(com.alipay.sdk.cons.a.r, str4, str2);
            String str5 = com.alipay.sdk.sys.a.b;
            String a = n.a(com.alipay.sdk.cons.a.s, str5, str2);
            String str6 = EncryptUtil.CHARSET;
            strArr2[3] = URLDecoder.decode(a, str6);
            strArr2[4] = URLDecoder.decode(n.a("&callBackUrl=", str5, str2), str6);
            strArr2[5] = n.a("call_back_url=\"", str4, str2);
            map = a(strArr2);
            if (!TextUtils.isEmpty(map)) {
                return map;
            }
        }
        if (aVar != null) {
            map = equals ? aVar.a() : aVar.c();
            if (!TextUtils.isEmpty(map)) {
                return map;
            }
        }
        return aVar != null ? com.alipay.sdk.data.a.j().e() : str3;
    }

    private String a(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append("={");
        str2 = stringBuilder.toString();
        return str.substring(str.indexOf(str2) + str2.length(), str.lastIndexOf(i.d));
    }

    private com.alipay.sdk.util.e.a a() {
        return new h(this);
    }

    public void showLoading() {
        com.alipay.sdk.widget.a aVar = this.c;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void dismissLoading() {
        com.alipay.sdk.widget.a aVar = this.c;
        if (aVar != null) {
            aVar.c();
            this.c = null;
        }
    }

    private String a(String str, com.alipay.sdk.sys.a aVar) {
        str = aVar.a(str);
        if (str.contains("paymethod=\"expressGateway\"")) {
            return a(aVar, str);
        }
        List i = com.alipay.sdk.data.a.j().i();
        if (!com.alipay.sdk.data.a.j().a || i == null) {
            i = i.a;
        }
        boolean b = n.b(aVar, this.b, i);
        String str2 = c.b;
        if (b) {
            e eVar = new e(this.b, aVar, a());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pay inner started: ");
            stringBuilder.append(str);
            String stringBuilder2 = stringBuilder.toString();
            String str3 = com.alipay.sdk.cons.a.x;
            com.alipay.sdk.util.c.b(str3, stringBuilder2);
            stringBuilder2 = eVar.a(str);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("pay inner raw result: ");
            stringBuilder3.append(stringBuilder2);
            com.alipay.sdk.util.c.b(str3, stringBuilder3.toString());
            eVar.a();
            if (!TextUtils.equals(stringBuilder2, e.a)) {
                if (!TextUtils.equals(stringBuilder2, e.b)) {
                    if (TextUtils.isEmpty(stringBuilder2)) {
                        return j.c();
                    }
                    if (!stringBuilder2.contains(PayResultActivity.a)) {
                        return stringBuilder2;
                    }
                    com.alipay.sdk.app.statistic.a.a(aVar, str2, c.ac);
                    return a(aVar, str, i, stringBuilder2, this.b);
                }
            }
            com.alipay.sdk.app.statistic.a.a(aVar, str2, c.aa);
            return a(aVar, str);
        }
        com.alipay.sdk.app.statistic.a.a(aVar, str2, c.ab);
        return a(aVar, str);
    }

    private static java.lang.String a(com.alipay.sdk.sys.a r1, java.lang.String r2, java.util.List<com.alipay.sdk.data.a.a> r3, java.lang.String r4, android.app.Activity r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = com.alipay.sdk.util.n.a(r1, r5, r3);
        if (r3 == 0) goto L_0x009b;
    L_0x0006:
        r0 = r3.a(r1);
        if (r0 != 0) goto L_0x009b;
    L_0x000c:
        r0 = r3.a();
        if (r0 != 0) goto L_0x009b;
    L_0x0012:
        r3 = r3.a;
        r3 = r3.packageName;
        r0 = "hk.alipay.wallet";
        r3 = android.text.TextUtils.equals(r3, r0);
        if (r3 != 0) goto L_0x0020;
    L_0x001e:
        goto L_0x009b;
    L_0x0020:
        r3 = "mspl";
        r4 = "PayTask not_login";
        com.alipay.sdk.util.c.a(r3, r4);
        r3 = r2.hashCode();
        r3 = java.lang.String.valueOf(r3);
        r4 = new java.lang.Object;
        r4.<init>();
        r0 = com.alipay.sdk.app.PayResultActivity.b;
        r0.put(r3, r4);
        r4 = new android.content.Intent;
        r0 = com.alipay.sdk.app.PayResultActivity.class;
        r4.<init>(r5, r0);
        r0 = "orderSuffix";
        r4.putExtra(r0, r2);
        r2 = r5.getPackageName();
        r0 = "externalPkgName";
        r4.putExtra(r0, r2);
        r2 = "phonecashier.pay.hash";
        r4.putExtra(r2, r3);
        com.alipay.sdk.sys.a.a.a(r1, r4);
        r5.startActivity(r4);
        r1 = com.alipay.sdk.app.PayResultActivity.b;
        r1 = r1.get(r3);
        monitor-enter(r1);
        r2 = "mspl";	 Catch:{ InterruptedException -> 0x008c }
        r4 = "PayTask wait";	 Catch:{ InterruptedException -> 0x008c }
        com.alipay.sdk.util.c.a(r2, r4);	 Catch:{ InterruptedException -> 0x008c }
        r2 = com.alipay.sdk.app.PayResultActivity.b;	 Catch:{ InterruptedException -> 0x008c }
        r2 = r2.get(r3);	 Catch:{ InterruptedException -> 0x008c }
        r2.wait();	 Catch:{ InterruptedException -> 0x008c }
        monitor-exit(r1);	 Catch:{ all -> 0x008a }
        r1 = com.alipay.sdk.app.PayResultActivity.a.b;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "PayTask ret: ";
        r2.append(r3);
        r2.append(r1);
        r2 = r2.toString();
        r3 = "mspl";
        com.alipay.sdk.util.c.a(r3, r2);
        return r1;
    L_0x008a:
        r2 = move-exception;
        goto L_0x0099;
    L_0x008c:
        r2 = "mspl";	 Catch:{ all -> 0x008a }
        r3 = "PayTask interrupted";	 Catch:{ all -> 0x008a }
        com.alipay.sdk.util.c.a(r2, r3);	 Catch:{ all -> 0x008a }
        r2 = com.alipay.sdk.app.j.c();	 Catch:{ all -> 0x008a }
        monitor-exit(r1);	 Catch:{ all -> 0x008a }
        return r2;	 Catch:{ all -> 0x008a }
    L_0x0099:
        monitor-exit(r1);	 Catch:{ all -> 0x008a }
        throw r2;
    L_0x009b:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.a(com.alipay.sdk.sys.a, java.lang.String, java.util.List, java.lang.String, android.app.Activity):java.lang.String");
    }

    private String a(com.alipay.sdk.sys.a aVar, String str) {
        showLoading();
        k kVar = null;
        try {
            JSONObject c = new f().a(aVar, this.b.getApplicationContext(), str).c();
            String optString = c.optString("end_code", null);
            List a = com.alipay.sdk.protocol.b.a(c.optJSONObject(com.alipay.sdk.cons.c.c).optJSONObject(com.alipay.sdk.cons.c.d));
            int i = 0;
            for (int i2 = 0; i2 < a.size(); i2++) {
                if (((com.alipay.sdk.protocol.b) a.get(i2)).b() == com.alipay.sdk.protocol.a.Update) {
                    com.alipay.sdk.protocol.b.a((com.alipay.sdk.protocol.b) a.get(i2));
                }
            }
            a(aVar, c);
            dismissLoading();
            com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.p);
            while (i < a.size()) {
                String a2;
                com.alipay.sdk.protocol.b bVar = (com.alipay.sdk.protocol.b) a.get(i);
                if (bVar.b() == com.alipay.sdk.protocol.a.WapPay) {
                    a2 = a(aVar, bVar);
                } else if (bVar.b() == com.alipay.sdk.protocol.a.OpenWeb) {
                    a2 = a(aVar, bVar, optString);
                } else {
                    i++;
                }
                dismissLoading();
                com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.p);
                return a2;
            }
        } catch (Throwable e) {
            k b = k.b(k.NETWORK_ERROR.a());
            com.alipay.sdk.app.statistic.a.a(aVar, c.a, e);
            dismissLoading();
            com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.p);
            kVar = b;
        } catch (Throwable th) {
            dismissLoading();
            com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.p);
        }
        dismissLoading();
        com.alipay.sdk.app.statistic.a.a(this.b, aVar, str, aVar.p);
        if (kVar == null) {
            kVar = k.b(k.b.a());
        }
        return j.a(kVar.a(), kVar.b(), "");
    }

    private void a(com.alipay.sdk.sys.a aVar, JSONObject jSONObject) {
        try {
            Object optString = jSONObject.optString("tid");
            jSONObject = jSONObject.optString(com.alipay.sdk.tid.b.e);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(jSONObject)) {
                com.alipay.sdk.tid.b.a(b.a().b()).a(optString, jSONObject);
            }
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.I, th);
        }
    }

    private String a(com.alipay.sdk.sys.a aVar, com.alipay.sdk.protocol.b bVar, String str) {
        String a;
        bVar = bVar.c();
        Intent intent = new Intent(this.b, H5PayActivity.class);
        try {
            boolean b;
            JSONObject c = n.c(new String(com.alipay.sdk.encrypt.a.a(bVar[2])));
            intent.putExtra("url", bVar[0]);
            intent.putExtra("title", bVar[1]);
            intent.putExtra("version", YoudaoParams.API_VERSION_AUTH);
            intent.putExtra(com.alipay.sdk.packet.e.q, c.optString(com.alipay.sdk.packet.e.q, HttpMethods.POST));
            j.a(false);
            j.a(null);
            com.alipay.sdk.sys.a.a.a(aVar, intent);
            this.b.startActivity(intent);
            synchronized (a) {
                try {
                    a.wait();
                    b = j.b();
                    a = j.a();
                    j.a(false);
                    j.a(null);
                } catch (Throwable e) {
                    com.alipay.sdk.util.c.a(e);
                    return j.c();
                }
            }
            bVar = "";
            if (b) {
                try {
                    List a2 = com.alipay.sdk.protocol.b.a(n.c(new String(com.alipay.sdk.encrypt.a.a(a))));
                    for (int i = 0; i < a2.size(); i++) {
                        com.alipay.sdk.protocol.b bVar2 = (com.alipay.sdk.protocol.b) a2.get(i);
                        if (bVar2.b() == com.alipay.sdk.protocol.a.SetResult) {
                            String[] c2 = bVar2.c();
                            bVar = j.a(Integer.valueOf(c2[1]).intValue(), c2[0], n.b(aVar, c2[2]));
                            break;
                        }
                    }
                } catch (Throwable th) {
                    com.alipay.sdk.util.c.a(th);
                    com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.u, th, a);
                }
            }
            if (TextUtils.isEmpty(bVar)) {
                try {
                    bVar = j.a(Integer.valueOf(str).intValue(), "", "");
                } catch (com.alipay.sdk.protocol.b bVar3) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("endCode: ");
                    stringBuilder.append(str);
                    com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.u, bVar3, stringBuilder.toString());
                    bVar3 = j.a(8000, "", "");
                }
            }
            return bVar3;
        } catch (Throwable th2) {
            com.alipay.sdk.util.c.a(th2);
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.u, th2, Arrays.toString(bVar3));
            return j.c();
        }
    }

    private String a(com.alipay.sdk.sys.a aVar, com.alipay.sdk.protocol.b bVar) {
        bVar = bVar.c();
        Intent intent = new Intent(this.b, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", bVar[0]);
        if (bVar.length == 2) {
            bundle.putString("cookie", bVar[1]);
        }
        intent.putExtras(bundle);
        com.alipay.sdk.sys.a.a.a(aVar, intent);
        this.b.startActivity(intent);
        synchronized (a) {
            try {
                a.wait();
            } catch (Throwable e) {
                com.alipay.sdk.util.c.a(e);
                return j.c();
            }
        }
        aVar = j.a();
        if (TextUtils.isEmpty(aVar) != null) {
            aVar = j.c();
        }
        return aVar;
    }

    private static boolean b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - j < i) {
            return true;
        }
        j = elapsedRealtime;
        return false;
    }
}
