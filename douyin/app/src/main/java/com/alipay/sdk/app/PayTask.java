package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import c.a.b.d.a;
import c.a.b.i.a;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.f;
import com.alipay.sdk.util.g;
import com.alipay.sdk.util.j;
import com.alipay.sdk.util.l;
import com.lzy.okgo.cookie.SerializableCookie;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PayTask {
    static final Object h = f.class;
    private static long i = 0;
    private static final long j = 3000;
    private static long k = -1;

    /* renamed from: a  reason: collision with root package name */
    private Activity f3140a;

    /* renamed from: b  reason: collision with root package name */
    private com.alipay.sdk.widget.a f3141b;

    /* renamed from: c  reason: collision with root package name */
    private final String f3142c = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: d  reason: collision with root package name */
    private final String f3143d = "mclient.alipay.com/service/rest.htm";
    private final String e = "mclient.alipay.com/home/exterfaceAssign.htm";
    private final String f = "mclient.alipay.com/cashier/mobilepay.htm";
    private Map<String, c> g = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ String o0;
        final /* synthetic */ boolean p0;
        final /* synthetic */ H5PayCallback q0;

        a(String str, boolean z, H5PayCallback h5PayCallback) {
            this.o0 = str;
            this.p0 = z;
            this.q0 = h5PayCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.alipay.sdk.util.a h5Pay = PayTask.this.h5Pay(new c.a.b.i.a(PayTask.this.f3140a, this.o0, "payInterceptorWithUrl"), this.o0, this.p0);
            e.b(c.a.b.c.a.x, "inc finished: " + h5Pay.a());
            this.q0.onPayResult(h5Pay);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements f.d {
        b() {
        }

        @Override // com.alipay.sdk.util.f.d
        public void a() {
        }

        @Override // com.alipay.sdk.util.f.d
        public void b() {
            PayTask.this.dismissLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        private String f3145a;

        /* renamed from: b  reason: collision with root package name */
        private String f3146b;

        /* renamed from: c  reason: collision with root package name */
        private String f3147c;

        /* renamed from: d  reason: collision with root package name */
        private String f3148d;

        private c() {
            this.f3145a = "";
            this.f3146b = "";
            this.f3147c = "";
            this.f3148d = "";
        }

        public String a() {
            return this.f3145a;
        }

        public String b() {
            return this.f3147c;
        }

        public String c() {
            return this.f3146b;
        }

        public String d() {
            return this.f3148d;
        }

        public void a(String str) {
            this.f3145a = str;
        }

        public void b(String str) {
            this.f3147c = str;
        }

        public void c(String str) {
            this.f3146b = str;
        }

        public void d(String str) {
            this.f3148d = str;
        }

        /* synthetic */ c(PayTask payTask, a aVar) {
            this();
        }
    }

    public PayTask(Activity activity) {
        this.f3140a = activity;
        c.a.b.i.b.d().a(this.f3140a);
        this.f3141b = new com.alipay.sdk.widget.a(activity, com.alipay.sdk.widget.a.j);
    }

    private static boolean b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - k < j) {
            return true;
        }
        k = elapsedRealtime;
        return false;
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        synchronized (PayTask.class) {
            try {
                c.a.b.i.b.d().a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - i < c.a.b.d.a.p().f()) {
                    return false;
                }
                i = elapsedRealtime;
                c.a.b.d.a.p().a(c.a.b.i.a.d(), context.getApplicationContext());
                return true;
            } catch (Exception e) {
                e.a(e);
                return false;
            }
        }
    }

    public void dismissLoading() {
        com.alipay.sdk.widget.a aVar = this.f3141b;
        if (aVar != null) {
            aVar.c();
            this.f3141b = null;
        }
    }

    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String trim = str.trim();
                if (trim.startsWith("https://wappaygw.alipay.com/service/rest.htm") || trim.startsWith("http://wappaygw.alipay.com/service/rest.htm")) {
                    String trim2 = trim.replaceFirst("(http|https)://wappaygw.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(trim2)) {
                        String a2 = l.a("<request_token>", "</request_token>", l.b(trim2).get("req_data"));
                        c.a.b.i.a aVar = new c.a.b.i.a(this.f3140a, "", "");
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + a2 + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar.a("sc", "h5tonative") + "\"";
                    }
                }
                if (trim.startsWith("https://mclient.alipay.com/service/rest.htm") || trim.startsWith("http://mclient.alipay.com/service/rest.htm")) {
                    String trim3 = trim.replaceFirst("(http|https)://mclient.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(trim3)) {
                        String a3 = l.a("<request_token>", "</request_token>", l.b(trim3).get("req_data"));
                        c.a.b.i.a aVar2 = new c.a.b.i.a(this.f3140a, "", "");
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + a3 + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar2.a("sc", "h5tonative") + "\"";
                    }
                }
                if ((trim.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm") || trim.startsWith("http://mclient.alipay.com/home/exterfaceAssign.htm")) && ((trim.contains("alipay.wap.create.direct.pay.by.user") || trim.contains("create_forex_trade_wap")) && !TextUtils.isEmpty(trim.replaceFirst("(http|https)://mclient.alipay.com/home/exterfaceAssign.htm\\?", "").trim()))) {
                    c.a.b.i.a aVar3 = new c.a.b.i.a(this.f3140a, "", "");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str);
                    jSONObject.put("bizcontext", aVar3.a("sc", "h5tonative"));
                    return "new_external_info==" + jSONObject.toString();
                }
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String a4 = l.a("?", "", str);
                    if (!TextUtils.isEmpty(a4)) {
                        Map<String, String> b2 = l.b(a4);
                        StringBuilder sb = new StringBuilder();
                        if (a(false, true, com.alipay.sdk.app.c.b.B0, sb, b2, com.alipay.sdk.app.c.b.B0, "alipay_trade_no")) {
                            a(true, false, "pay_phase_id", sb, b2, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = b2.get("app_name");
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(b2.get("cid"))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(b2.get("sid")) || !TextUtils.isEmpty(b2.get("s_id")))) {
                                str2 = "tb";
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!a(true, true, "extern_token", sb, b2, "extern_token", "cid", "sid", "s_id")) {
                                return "";
                            }
                            a(true, false, "appenv", sb, b2, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            c cVar = new c(this, null);
                            cVar.a(b2.get("return_url"));
                            cVar.c(b2.get("show_url"));
                            cVar.b(b2.get("pay_order_id"));
                            c.a.b.i.a aVar4 = new c.a.b.i.a(this.f3140a, "", "");
                            String str3 = sb.toString() + "&bizcontext=\"" + aVar4.a("sc", "h5tonative") + "\"";
                            this.g.put(str3, cVar);
                            return str3;
                        }
                    }
                }
                if (!trim.startsWith("https://mclient.alipay.com/cashier/mobilepay.htm") && !trim.startsWith("http://mclient.alipay.com/cashier/mobilepay.htm") && (!EnvUtils.b() || !trim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    if (c.a.b.d.a.p().d() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(trim).find()) {
                        Uri parse = Uri.parse(trim);
                        String queryParameter = parse.getQueryParameter("return_url");
                        String queryParameter2 = parse.getQueryParameter("show_url");
                        String queryParameter3 = parse.getQueryParameter("pay_order_id");
                        String a5 = a(parse.getQueryParameter("trade_nos"), parse.getQueryParameter("alipay_trade_no"));
                        String a6 = a(parse.getQueryParameter("payPhaseId"), parse.getQueryParameter("pay_phase_id"), parse.getQueryParameter("out_relation_id"));
                        String[] strArr = new String[4];
                        strArr[0] = parse.getQueryParameter("app_name");
                        strArr[1] = !TextUtils.isEmpty(parse.getQueryParameter("cid")) ? "ali1688" : "";
                        strArr[2] = !TextUtils.isEmpty(parse.getQueryParameter("sid")) ? "tb" : "";
                        strArr[3] = !TextUtils.isEmpty(parse.getQueryParameter("s_id")) ? "tb" : "";
                        String a7 = a(strArr);
                        String a8 = a(parse.getQueryParameter("extern_token"), parse.getQueryParameter("cid"), parse.getQueryParameter("sid"), parse.getQueryParameter("s_id"));
                        String a9 = a(parse.getQueryParameter("appenv"));
                        if (!TextUtils.isEmpty(a5) && !TextUtils.isEmpty(a7) && !TextUtils.isEmpty(a8)) {
                            String format = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", a5, a6, a7, a8, a9, new c.a.b.i.a(this.f3140a, "", "").a("sc", "h5tonative"));
                            c cVar2 = new c(this, null);
                            cVar2.a(queryParameter);
                            cVar2.c(queryParameter2);
                            cVar2.b(queryParameter3);
                            cVar2.d(a5);
                            this.g.put(format, cVar2);
                            return format;
                        }
                    }
                }
                String a10 = new c.a.b.i.a(this.f3140a, "", "").a("sc", "h5tonative");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", trim);
                jSONObject2.put("bizcontext", a10);
                return String.format("new_external_info==%s", jSONObject2.toString());
            }
        } catch (Throwable th) {
            e.a(th);
        }
        return "";
    }

    public synchronized String fetchTradeToken() {
        return g.a(new c.a.b.i.a(this.f3140a, "", "fetchTradeToken"), this.f3140a.getApplicationContext());
    }

    public String getVersion() {
        return "15.7.7";
    }

    public synchronized com.alipay.sdk.util.a h5Pay(c.a.b.i.a aVar, String str, boolean z) {
        com.alipay.sdk.util.a aVar2;
        aVar2 = new com.alipay.sdk.util.a();
        String[] split = a(aVar, str, z).split(g.f3193b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            int indexOf = str2.indexOf("={");
            if (indexOf >= 0) {
                String substring = str2.substring(0, indexOf);
                hashMap.put(substring, a(str2, substring));
            }
        }
        if (hashMap.containsKey(j.f3200a)) {
            aVar2.a(hashMap.get(j.f3200a));
        }
        aVar2.b(a(str, hashMap));
        if (TextUtils.isEmpty(aVar2.b())) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.r0, "");
        }
        return aVar2;
    }

    public synchronized String pay(String str, boolean z) {
        return a(new c.a.b.i.a(this.f3140a, str, "pay"), str, z);
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            e.b(c.a.b.c.a.x, "intercepted: " + fetchOrderInfoFromH5PayUrl);
            new Thread(new a(fetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        c.a.b.i.a aVar;
        aVar = new c.a.b.i.a(this.f3140a, str, "payV2");
        return j.a(aVar, a(aVar, str, z));
    }

    public void showLoading() {
        com.alipay.sdk.widget.a aVar = this.f3141b;
        if (aVar != null) {
            aVar.b();
        }
    }

    private synchronized String a(c.a.b.i.a aVar, String str, boolean z) {
        if (b()) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, "RepPay", "");
            return com.alipay.sdk.app.b.d();
        }
        if (z) {
            showLoading();
        }
        if (str.contains("payment_inst=")) {
            String substring = str.substring(str.indexOf("payment_inst=") + 13);
            int indexOf = substring.indexOf(38);
            if (indexOf > 0) {
                substring = substring.substring(0, indexOf);
            }
            com.alipay.sdk.app.a.a(substring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            com.alipay.sdk.app.a.a("");
        }
        if (str.contains(c.a.b.c.a.t)) {
            c.a.b.c.a.u = true;
        }
        if (c.a.b.c.a.u) {
            if (str.startsWith(c.a.b.c.a.v)) {
                str = str.substring(str.indexOf(c.a.b.c.a.v) + 53);
            } else if (str.startsWith(c.a.b.c.a.w)) {
                str = str.substring(str.indexOf(c.a.b.c.a.w) + 52);
            }
        }
        e.b(c.a.b.c.a.x, "pay prepared: " + str);
        String a2 = a(str, aVar);
        e.b(c.a.b.c.a.x, "pay raw result: " + a2);
        g.a(aVar, this.f3140a.getApplicationContext(), a2);
        com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.Z, "" + SystemClock.elapsedRealtime());
        com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.a0, j.a(a2, j.f3200a) + "|" + j.a(a2, j.f3201b));
        if (!c.a.b.d.a.p().n()) {
            c.a.b.d.a.p().a(aVar, this.f3140a.getApplicationContext());
        }
        dismissLoading();
        com.alipay.sdk.app.c.a.b(this.f3140a.getApplicationContext(), aVar, str, aVar.f2635d);
        e.b(c.a.b.c.a.x, "pay returning: " + a2);
        return a2;
    }

    private static final String a(String... strArr) {
        if (strArr == null) {
            return "";
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    private boolean a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                str2 = "";
                break;
            }
            String str3 = strArr[i2];
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (z) {
            sb.append(c.a.b.i.a.k);
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append("\"");
            return true;
        }
        sb.append(str);
        sb.append("=\"");
        sb.append(str2);
        sb.append("\"");
        return true;
    }

    private String a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean equals = "9000".equals(map.get(j.f3200a));
        String str2 = map.get(j.f3202c);
        c remove = this.g.remove(str);
        String[] strArr = new String[2];
        strArr[0] = remove != null ? remove.b() : "";
        strArr[1] = remove != null ? remove.d() : "";
        a(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String a2 = a(l.a("&callBackUrl=\"", "\"", str2), l.a("&call_back_url=\"", "\"", str2), l.a(c.a.b.c.a.r, "\"", str2), URLDecoder.decode(l.a(c.a.b.c.a.s, c.a.b.i.a.k, str2), "utf-8"), URLDecoder.decode(l.a("&callBackUrl=", c.a.b.i.a.k, str2), "utf-8"), l.a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        if (remove != null) {
            String a3 = equals ? remove.a() : remove.c();
            if (!TextUtils.isEmpty(a3)) {
                return a3;
            }
        }
        return remove != null ? c.a.b.d.a.p().e() : "";
    }

    private String a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(g.f3195d));
    }

    private f.d a() {
        return new b();
    }

    private String a(String str, c.a.b.i.a aVar) {
        String a2 = aVar.a(str);
        if (a2.contains("paymethod=\"expressGateway\"")) {
            return a(aVar, a2);
        }
        List<a.b> o = c.a.b.d.a.p().o();
        if (!c.a.b.d.a.p().g || o == null) {
            o = com.alipay.sdk.app.a.f3152d;
        }
        if (l.b(aVar, this.f3140a, o)) {
            f fVar = new f(this.f3140a, aVar, a());
            e.b(c.a.b.c.a.x, "pay inner started: " + a2);
            String a3 = fVar.a(a2);
            e.b(c.a.b.c.a.x, "pay inner raw result: " + a3);
            fVar.a();
            if (TextUtils.equals(a3, f.h) || TextUtils.equals(a3, f.i)) {
                com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.m0);
                return a(aVar, a2);
            } else if (TextUtils.isEmpty(a3)) {
                return com.alipay.sdk.app.b.c();
            } else {
                if (!a3.contains(PayResultActivity.p0)) {
                    return a3;
                }
                com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.o0);
                return a(aVar, a2, o, a3, this.f3140a);
            }
        } else {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.n0);
            return a(aVar, a2);
        }
    }

    private static String a(c.a.b.i.a aVar, String str, List<a.b> list, String str2, Activity activity) {
        l.b a2 = l.a(aVar, activity, list);
        if (a2 == null || a2.a(aVar) || a2.a() || !TextUtils.equals(a2.f3208a.packageName, PayResultActivity.r0)) {
            return str2;
        }
        e.a(c.a.b.c.a.x, "PayTask not_login");
        String valueOf = String.valueOf(str.hashCode());
        PayResultActivity.q0.put(valueOf, new Object());
        Intent intent = new Intent(activity, PayResultActivity.class);
        intent.putExtra(PayResultActivity.t0, str);
        intent.putExtra(PayResultActivity.u0, activity.getPackageName());
        intent.putExtra(PayResultActivity.s0, valueOf);
        a.C0092a.a(aVar, intent);
        activity.startActivity(intent);
        synchronized (PayResultActivity.q0.get(valueOf)) {
            try {
                e.a(c.a.b.c.a.x, "PayTask wait");
                PayResultActivity.q0.get(valueOf).wait();
            } catch (InterruptedException unused) {
                e.a(c.a.b.c.a.x, "PayTask interrupted");
                return com.alipay.sdk.app.b.c();
            }
        }
        String str3 = PayResultActivity.b.f3139b;
        e.a(c.a.b.c.a.x, "PayTask ret: " + str3);
        return str3;
    }

    private String a(c.a.b.i.a aVar, String str) {
        String a2;
        showLoading();
        com.alipay.sdk.app.c cVar = null;
        try {
            try {
                JSONObject c2 = new c.a.b.h.f.f().a(aVar, this.f3140a.getApplicationContext(), str).c();
                String optString = c2.optString("end_code", null);
                List<com.alipay.sdk.protocol.b> a3 = com.alipay.sdk.protocol.b.a(c2.optJSONObject(c.a.b.c.c.f2588c).optJSONObject(c.a.b.c.c.f2589d));
                for (int i2 = 0; i2 < a3.size(); i2++) {
                    if (a3.get(i2).b() == com.alipay.sdk.protocol.a.Update) {
                        com.alipay.sdk.protocol.b.a(a3.get(i2));
                    }
                }
                a(aVar, c2);
                dismissLoading();
                com.alipay.sdk.app.c.a.a(this.f3140a, aVar, str, aVar.f2635d);
                for (int i3 = 0; i3 < a3.size(); i3++) {
                    com.alipay.sdk.protocol.b bVar = a3.get(i3);
                    if (bVar.b() == com.alipay.sdk.protocol.a.WapPay) {
                        a2 = a(aVar, bVar);
                    } else if (bVar.b() == com.alipay.sdk.protocol.a.OpenWeb) {
                        a2 = a(aVar, bVar, optString);
                    }
                    return a2;
                }
            } finally {
                dismissLoading();
                com.alipay.sdk.app.c.a.a(this.f3140a, aVar, str, aVar.f2635d);
            }
        } catch (IOException e) {
            cVar = com.alipay.sdk.app.c.b(com.alipay.sdk.app.c.NETWORK_ERROR.a());
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.k, e);
        } catch (Throwable th) {
            e.a(th);
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.F, th);
        }
        dismissLoading();
        com.alipay.sdk.app.c.a.a(this.f3140a, aVar, str, aVar.f2635d);
        if (cVar == null) {
            cVar = com.alipay.sdk.app.c.b(com.alipay.sdk.app.c.FAILED.a());
        }
        return com.alipay.sdk.app.b.a(cVar.a(), cVar.b(), "");
    }

    private void a(c.a.b.i.a aVar, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString(c.a.b.j.c.j);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                c.a.b.j.c.a(c.a.b.i.b.d().a()).a(optString, optString2);
            }
        } catch (Throwable th) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.T, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0091, code lost:
        r0 = r6.c();
        r11 = com.alipay.sdk.app.b.a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.util.l.b(r10, r0[2]));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(c.a.b.i.a r10, com.alipay.sdk.protocol.b r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.a(c.a.b.i.a, com.alipay.sdk.protocol.b, java.lang.String):java.lang.String");
    }

    private String a(c.a.b.i.a aVar, com.alipay.sdk.protocol.b bVar) {
        String[] c2 = bVar.c();
        Intent intent = new Intent(this.f3140a, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", c2[0]);
        if (c2.length == 2) {
            bundle.putString(SerializableCookie.COOKIE, c2[1]);
        }
        intent.putExtras(bundle);
        a.C0092a.a(aVar, intent);
        this.f3140a.startActivity(intent);
        synchronized (h) {
            try {
                h.wait();
            } catch (InterruptedException e) {
                e.a(e);
                return com.alipay.sdk.app.b.c();
            }
        }
        String a2 = com.alipay.sdk.app.b.a();
        return TextUtils.isEmpty(a2) ? com.alipay.sdk.app.b.c() : a2;
    }
}
