package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.cons.C1003c;
import com.alipay.sdk.data.C1004a;
import com.alipay.sdk.encrypt.C1009a;
import com.alipay.sdk.packet.AbstractC1022e;
import com.alipay.sdk.packet.impl.C1028f;
import com.alipay.sdk.protocol.C1030b;
import com.alipay.sdk.protocol.EnumC1029a;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.tid.C1035b;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1042e;
import com.alipay.sdk.util.C1047i;
import com.alipay.sdk.util.C1050l;
import com.alipay.sdk.util.C1052n;
import com.alipay.sdk.util.H5PayResultModel;
import com.alipay.sdk.widget.C1055a;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.youdao.sdk.common.YoudaoParams;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.eclipse.jetty.http.HttpMethods;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PayTask {

    /* renamed from: a */
    static final Object f276a = C1042e.class;

    /* renamed from: h */
    private static long f277h = 0;

    /* renamed from: i */
    private static final long f278i = 3000;

    /* renamed from: j */
    private static long f279j = -1;

    /* renamed from: b */
    private Activity f280b;

    /* renamed from: c */
    private C1055a f281c;

    /* renamed from: d */
    private String f282d = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: e */
    private String f283e = "mclient.alipay.com/service/rest.htm";

    /* renamed from: f */
    private String f284f = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: g */
    private Map<String, C0982a> f285g = new HashMap();

    public String getVersion() {
        return "15.7.4";
    }

    public PayTask(Activity activity) {
        this.f280b = activity;
        C1033b.m2087a().m2086a(this.f280b);
        this.f281c = new C1055a(activity, C1055a.f674b);
    }

    public synchronized String pay(String str, boolean z) {
        return m2285a(new C1031a(this.f280b, str, "pay"), str, z);
    }

    /* renamed from: a */
    private synchronized String m2285a(C1031a aVar, String str, boolean z) {
        if (m2278b()) {
            C0994a.m2247a(aVar, C1000c.f373b, "RepPay", "");
            return C0992j.m2257d();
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
            C0991i.m2265a(substring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            C0991i.m2265a("");
        }
        if (str.contains(C1001a.f427t)) {
            C1001a.f428u = true;
        }
        if (C1001a.f428u) {
            if (str.startsWith(C1001a.f429v)) {
                str = str.substring(str.indexOf(C1001a.f429v) + 53);
            } else if (str.startsWith(C1001a.f430w)) {
                str = str.substring(str.indexOf(C1001a.f430w) + 52);
            }
        }
        C1040c.m2030b(C1001a.f431x, "pay prepared: " + str);
        String a = m2283a(str, aVar);
        C1040c.m2030b(C1001a.f431x, "pay raw result: " + a);
        C1047i.m2006a(aVar, this.f280b.getApplicationContext(), a);
        C0994a.m2242b(aVar, C1000c.f373b, C1000c.f342O, "" + SystemClock.elapsedRealtime());
        C1004a.m2192j().m2205a(aVar, this.f280b.getApplicationContext());
        dismissLoading();
        C0994a.m2243b(this.f280b.getApplicationContext(), aVar, str, aVar.f579p);
        C1040c.m2030b(C1001a.f431x, "pay returning: " + a);
        return a;
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        C1031a aVar;
        aVar = new C1031a(this.f280b, str, "payV2");
        return C1050l.m1995a(aVar, m2285a(aVar, str, z));
    }

    public synchronized String fetchTradeToken() {
        return C1047i.m2007a(new C1031a(this.f280b, "", "fetchTradeToken"), this.f280b.getApplicationContext());
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            C1040c.m2030b(C1001a.f431x, "intercepted: " + fetchOrderInfoFromH5PayUrl);
            new Thread(new RunnableC0989g(this, fetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00e0, code lost:
        if (r9.startsWith("http://" + r16.f283e) != false) goto L_0x00e2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0181, code lost:
        if (r9.startsWith("http://" + r16.f284f) != false) goto L_0x0183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
        if (r9.startsWith("http://" + r16.f282d) != false) goto L_0x0041;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String trim = str.trim();
                if (!trim.startsWith("https://" + this.f282d)) {
                }
                String trim2 = trim.replaceFirst("(http|https)://" + this.f282d + "\\?", "").trim();
                if (!TextUtils.isEmpty(trim2)) {
                    String a = C1052n.m1975a("<request_token>", "</request_token>", C1052n.m1968b(trim2).get("req_data"));
                    C1031a aVar = new C1031a(this.f280b, "", "");
                    return "_input_charset=\"utf-8\"&ordertoken=\"" + a + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar.m2101a("sc", "h5tonative") + "\"";
                }
                if (!trim.startsWith("https://" + this.f283e)) {
                }
                String trim3 = trim.replaceFirst("(http|https)://" + this.f283e + "\\?", "").trim();
                if (!TextUtils.isEmpty(trim3)) {
                    String a2 = C1052n.m1975a("<request_token>", "</request_token>", C1052n.m1968b(trim3).get("req_data"));
                    C1031a aVar2 = new C1031a(this.f280b, "", "");
                    return "_input_charset=\"utf-8\"&ordertoken=\"" + a2 + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar2.m2101a("sc", "h5tonative") + "\"";
                }
                if (!trim.startsWith("https://" + this.f284f)) {
                }
                if (trim.contains("alipay.wap.create.direct.pay.by.user") || trim.contains("create_forex_trade_wap")) {
                    if (!TextUtils.isEmpty(trim.replaceFirst("(http|https)://" + this.f284f + "\\?", "").trim())) {
                        C1031a aVar3 = new C1031a(this.f280b, "", "");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", str);
                        jSONObject.put("bizcontext", aVar3.m2101a("sc", "h5tonative"));
                        return "new_external_info==" + jSONObject.toString();
                    }
                }
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String a3 = C1052n.m1975a("?", "", str);
                    if (!TextUtils.isEmpty(a3)) {
                        Map<String, String> b = C1052n.m1968b(a3);
                        StringBuilder sb = new StringBuilder();
                        if (m2280a(false, true, C1000c.f370ap, sb, b, C1000c.f370ap, "alipay_trade_no")) {
                            m2280a(true, false, "pay_phase_id", sb, b, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = b.get("app_name");
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(b.get("cid"))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(b.get("sid")) || !TextUtils.isEmpty(b.get("s_id")))) {
                                str2 = "tb";
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!m2280a(true, true, "extern_token", sb, b, "extern_token", "cid", "sid", "s_id")) {
                                return "";
                            }
                            m2280a(true, false, "appenv", sb, b, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            C0982a aVar4 = new C0982a(this, null);
                            aVar4.m2276a(b.get("return_url"));
                            aVar4.m2272c(b.get("show_url"));
                            aVar4.m2274b(b.get("pay_order_id"));
                            C1031a aVar5 = new C1031a(this.f280b, "", "");
                            String str3 = sb.toString() + "&bizcontext=\"" + aVar5.m2101a("sc", "h5tonative") + "\"";
                            this.f285g.put(str3, aVar4);
                            return str3;
                        }
                    }
                }
                if (!trim.contains("mclient.alipay.com/cashier/mobilepay.htm") && (!EnvUtils.isSandBox() || !trim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    if (C1004a.m2192j().m2198d() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(trim).find()) {
                        Uri parse = Uri.parse(trim);
                        String queryParameter = parse.getQueryParameter("return_url");
                        String queryParameter2 = parse.getQueryParameter("show_url");
                        String queryParameter3 = parse.getQueryParameter("pay_order_id");
                        String a4 = m2279a(parse.getQueryParameter("trade_nos"), parse.getQueryParameter("alipay_trade_no"));
                        String a5 = m2279a(parse.getQueryParameter("payPhaseId"), parse.getQueryParameter("pay_phase_id"), parse.getQueryParameter("out_relation_id"));
                        String[] strArr = new String[4];
                        strArr[0] = parse.getQueryParameter("app_name");
                        strArr[1] = !TextUtils.isEmpty(parse.getQueryParameter("cid")) ? "ali1688" : "";
                        strArr[2] = !TextUtils.isEmpty(parse.getQueryParameter("sid")) ? "tb" : "";
                        strArr[3] = !TextUtils.isEmpty(parse.getQueryParameter("s_id")) ? "tb" : "";
                        String a6 = m2279a(strArr);
                        String a7 = m2279a(parse.getQueryParameter("extern_token"), parse.getQueryParameter("cid"), parse.getQueryParameter("sid"), parse.getQueryParameter("s_id"));
                        String a8 = m2279a(parse.getQueryParameter("appenv"));
                        if (!TextUtils.isEmpty(a4) && !TextUtils.isEmpty(a6) && !TextUtils.isEmpty(a7)) {
                            String format = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", a4, a5, a6, a7, a8, new C1031a(this.f280b, "", "").m2101a("sc", "h5tonative"));
                            C0982a aVar6 = new C0982a(this, null);
                            aVar6.m2276a(queryParameter);
                            aVar6.m2272c(queryParameter2);
                            aVar6.m2274b(queryParameter3);
                            aVar6.m2270d(a4);
                            this.f285g.put(format, aVar6);
                            return format;
                        }
                    }
                }
                String a9 = new C1031a(this.f280b, "", "").m2101a("sc", "h5tonative");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", trim);
                jSONObject2.put("bizcontext", a9);
                return String.format("new_external_info==%s", jSONObject2.toString());
            }
        } catch (Throwable th) {
            C1040c.m2031a(th);
        }
        return "";
    }

    /* renamed from: a */
    private static final String m2279a(String... strArr) {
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

    public static synchronized boolean fetchSdkConfig(Context context) {
        synchronized (PayTask.class) {
            try {
                C1033b.m2087a().m2086a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - f277h < C1004a.m2192j().m2196f()) {
                    return false;
                }
                f277h = elapsedRealtime;
                C1004a.m2192j().m2205a(C1031a.m2104a(), context.getApplicationContext());
                return true;
            } catch (Exception e) {
                C1040c.m2031a(e);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.PayTask$a */
    /* loaded from: classes.dex */
    public class C0982a {

        /* renamed from: b */
        private String f287b;

        /* renamed from: c */
        private String f288c;

        /* renamed from: d */
        private String f289d;

        /* renamed from: e */
        private String f290e;

        private C0982a() {
            this.f287b = "";
            this.f288c = "";
            this.f289d = "";
            this.f290e = "";
        }

        /* synthetic */ C0982a(PayTask payTask, RunnableC0989g gVar) {
            this();
        }

        /* renamed from: a */
        public String m2277a() {
            return this.f287b;
        }

        /* renamed from: a */
        public void m2276a(String str) {
            this.f287b = str;
        }

        /* renamed from: b */
        public String m2275b() {
            return this.f289d;
        }

        /* renamed from: b */
        public void m2274b(String str) {
            this.f289d = str;
        }

        /* renamed from: c */
        public String m2273c() {
            return this.f288c;
        }

        /* renamed from: c */
        public void m2272c(String str) {
            this.f288c = str;
        }

        /* renamed from: d */
        public String m2271d() {
            return this.f290e;
        }

        /* renamed from: d */
        public void m2270d(String str) {
            this.f290e = str;
        }
    }

    /* renamed from: a */
    private boolean m2280a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str2 = "";
                break;
            }
            String str3 = strArr[i];
            if (!TextUtils.isEmpty(map.get(str3))) {
                str2 = map.get(str3);
                break;
            }
            i++;
        }
        if (TextUtils.isEmpty(str2)) {
            return !z2;
        }
        if (z) {
            sb.append(C1031a.f565b);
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

    public synchronized H5PayResultModel h5Pay(C1031a aVar, String str, boolean z) {
        H5PayResultModel h5PayResultModel;
        h5PayResultModel = new H5PayResultModel();
        String[] split = m2285a(aVar, str, z).split(C1047i.f649b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            int indexOf = str2.indexOf("={");
            if (indexOf >= 0) {
                String substring = str2.substring(0, indexOf);
                hashMap.put(substring, m2282a(str2, substring));
            }
        }
        if (hashMap.containsKey(C1050l.f659a)) {
            h5PayResultModel.setResultCode(hashMap.get(C1050l.f659a));
        }
        h5PayResultModel.setReturnUrl(m2281a(str, hashMap));
        if (TextUtils.isEmpty(h5PayResultModel.getReturnUrl())) {
            C0994a.m2247a(aVar, C1000c.f373b, C1000c.f360af, "");
        }
        return h5PayResultModel;
    }

    /* renamed from: a */
    private String m2281a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean equals = ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND.equals(map.get(C1050l.f659a));
        String str2 = map.get(C1050l.f661c);
        C0982a remove = this.f285g.remove(str);
        String[] strArr = new String[2];
        strArr[0] = remove != null ? remove.m2275b() : "";
        strArr[1] = remove != null ? remove.m2271d() : "";
        m2279a(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String a = m2279a(C1052n.m1975a("&callBackUrl=\"", "\"", str2), C1052n.m1975a("&call_back_url=\"", "\"", str2), C1052n.m1975a(C1001a.f425r, "\"", str2), URLDecoder.decode(C1052n.m1975a(C1001a.f426s, C1031a.f565b, str2), EncryptUtil.CHARSET), URLDecoder.decode(C1052n.m1975a("&callBackUrl=", C1031a.f565b, str2), EncryptUtil.CHARSET), C1052n.m1975a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
        }
        if (remove != null) {
            String a2 = equals ? remove.m2277a() : remove.m2273c();
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        return remove != null ? C1004a.m2192j().m2197e() : "";
    }

    /* renamed from: a */
    private String m2282a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C1047i.f651d));
    }

    /* renamed from: a */
    private C1042e.AbstractC1043a m2291a() {
        return new C0990h(this);
    }

    public void showLoading() {
        C1055a aVar = this.f281c;
        if (aVar != null) {
            aVar.m1948b();
        }
    }

    public void dismissLoading() {
        C1055a aVar = this.f281c;
        if (aVar != null) {
            aVar.m1946c();
            this.f281c = null;
        }
    }

    /* renamed from: a */
    private String m2283a(String str, C1031a aVar) {
        String a = aVar.m2102a(str);
        if (a.contains("paymethod=\"expressGateway\"")) {
            return m2287a(aVar, a);
        }
        List<C1004a.C1005a> i = C1004a.m2192j().m2193i();
        if (!C1004a.m2192j().f484a || i == null) {
            i = C0991i.f306a;
        }
        if (C1052n.m1970b(aVar, this.f280b, i)) {
            C1042e eVar = new C1042e(this.f280b, aVar, m2291a());
            C1040c.m2030b(C1001a.f431x, "pay inner started: " + a);
            String a2 = eVar.m2017a(a);
            C1040c.m2030b(C1001a.f431x, "pay inner raw result: " + a2);
            eVar.m2022a();
            if (TextUtils.equals(a2, C1042e.f633a) || TextUtils.equals(a2, C1042e.f634b)) {
                C0994a.m2248a(aVar, C1000c.f373b, C1000c.f355aa);
                return m2287a(aVar, a);
            } else if (TextUtils.isEmpty(a2)) {
                return C0992j.m2258c();
            } else {
                if (!a2.contains(PayResultActivity.f265a)) {
                    return a2;
                }
                C0994a.m2248a(aVar, C1000c.f373b, C1000c.f357ac);
                return m2286a(aVar, a, i, a2, this.f280b);
            }
        } else {
            C0994a.m2248a(aVar, C1000c.f373b, C1000c.f356ab);
            return m2287a(aVar, a);
        }
    }

    /* renamed from: a */
    private static String m2286a(C1031a aVar, String str, List<C1004a.C1005a> list, String str2, Activity activity) {
        C1052n.C1053a a = C1052n.m1981a(aVar, activity, list);
        if (a == null || a.m1954a(aVar) || a.m1955a() || !TextUtils.equals(a.f669a.packageName, PayResultActivity.f267c)) {
            return str2;
        }
        C1040c.m2033a(C1001a.f431x, "PayTask not_login");
        String valueOf = String.valueOf(str.hashCode());
        PayResultActivity.f266b.put(valueOf, new Object());
        Intent intent = new Intent(activity, PayResultActivity.class);
        intent.putExtra(PayResultActivity.f269e, str);
        intent.putExtra(PayResultActivity.f270f, activity.getPackageName());
        intent.putExtra(PayResultActivity.f268d, valueOf);
        C1031a.C1032a.m2090a(aVar, intent);
        activity.startActivity(intent);
        synchronized (PayResultActivity.f266b.get(valueOf)) {
            try {
                C1040c.m2033a(C1001a.f431x, "PayTask wait");
                PayResultActivity.f266b.get(valueOf).wait();
            } catch (InterruptedException unused) {
                C1040c.m2033a(C1001a.f431x, "PayTask interrupted");
                return C0992j.m2258c();
            }
        }
        String str3 = PayResultActivity.C0981a.f275b;
        C1040c.m2033a(C1001a.f431x, "PayTask ret: " + str3);
        return str3;
    }

    /* renamed from: a */
    private String m2287a(C1031a aVar, String str) {
        String a;
        showLoading();
        EnumC0993k kVar = null;
        try {
            try {
                JSONObject c = new C1028f().mo2116a(aVar, this.f280b.getApplicationContext(), str).m2137c();
                String optString = c.optString("end_code", null);
                List<C1030b> a2 = C1030b.m2108a(c.optJSONObject(C1003c.f445c).optJSONObject(C1003c.f446d));
                for (int i = 0; i < a2.size(); i++) {
                    if (a2.get(i).m2107b() == EnumC1029a.Update) {
                        C1030b.m2110a(a2.get(i));
                    }
                }
                m2284a(aVar, c);
                dismissLoading();
                C0994a.m2249a(this.f280b, aVar, str, aVar.f579p);
                for (int i2 = 0; i2 < a2.size(); i2++) {
                    C1030b bVar = a2.get(i2);
                    if (bVar.m2107b() == EnumC1029a.WapPay) {
                        a = m2289a(aVar, bVar);
                    } else if (bVar.m2107b() == EnumC1029a.OpenWeb) {
                        a = m2288a(aVar, bVar, optString);
                    }
                    return a;
                }
            } finally {
                dismissLoading();
                C0994a.m2249a(this.f280b, aVar, str, aVar.f579p);
            }
        } catch (IOException e) {
            kVar = EnumC0993k.m2251b(EnumC0993k.NETWORK_ERROR.m2255a());
            C0994a.m2244a(aVar, C1000c.f354a, e);
        } catch (Throwable th) {
            C1040c.m2031a(th);
            C0994a.m2246a(aVar, C1000c.f373b, C1000c.f392u, th);
        }
        dismissLoading();
        C0994a.m2249a(this.f280b, aVar, str, aVar.f579p);
        if (kVar == null) {
            kVar = EnumC0993k.m2251b(EnumC0993k.FAILED.m2255a());
        }
        return C0992j.m2262a(kVar.m2255a(), kVar.m2252b(), "");
    }

    /* renamed from: a */
    private void m2284a(C1031a aVar, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString(C1035b.f598e);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                C1035b.m2073a(C1033b.m2087a().m2085b()).m2072a(optString, optString2);
            }
        } catch (Throwable th) {
            C0994a.m2246a(aVar, C1000c.f373b, C1000c.f336I, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0093, code lost:
        r0 = r6.m2105c();
        r11 = com.alipay.sdk.app.C0992j.m2262a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.util.C1052n.m1969b(r10, r0[2]));
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m2288a(C1031a aVar, C1030b bVar, String str) {
        boolean b;
        String a;
        String[] c = bVar.m2105c();
        Intent intent = new Intent(this.f280b, H5PayActivity.class);
        try {
            JSONObject c2 = C1052n.m1965c(new String(C1009a.m2167a(c[2])));
            intent.putExtra("url", c[0]);
            intent.putExtra("title", c[1]);
            intent.putExtra("version", YoudaoParams.API_VERSION_AUTH);
            intent.putExtra(AbstractC1022e.f549q, c2.optString(AbstractC1022e.f549q, HttpMethods.POST));
            C0992j.m2260a(false);
            C0992j.m2261a((String) null);
            C1031a.C1032a.m2090a(aVar, intent);
            this.f280b.startActivity(intent);
            synchronized (f276a) {
                try {
                    f276a.wait();
                    b = C0992j.m2259b();
                    a = C0992j.m2263a();
                    C0992j.m2260a(false);
                    C0992j.m2261a((String) null);
                } catch (InterruptedException e) {
                    C1040c.m2031a(e);
                    return C0992j.m2258c();
                }
            }
            String str2 = "";
            if (b) {
                try {
                    List<C1030b> a2 = C1030b.m2108a(C1052n.m1965c(new String(C1009a.m2167a(a))));
                    int i = 0;
                    while (true) {
                        if (i >= a2.size()) {
                            break;
                        }
                        C1030b bVar2 = a2.get(i);
                        if (bVar2.m2107b() == EnumC1029a.SetResult) {
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    C1040c.m2031a(th);
                    C0994a.m2245a(aVar, C1000c.f373b, C1000c.f392u, th, a);
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            try {
                return C0992j.m2262a(Integer.valueOf(str).intValue(), "", "");
            } catch (Throwable th2) {
                C0994a.m2245a(aVar, C1000c.f373b, C1000c.f392u, th2, "endCode: " + str);
                return C0992j.m2262a(8000, "", "");
            }
        } catch (Throwable th3) {
            C1040c.m2031a(th3);
            C0994a.m2245a(aVar, C1000c.f373b, C1000c.f392u, th3, Arrays.toString(c));
            return C0992j.m2258c();
        }
    }

    /* renamed from: a */
    private String m2289a(C1031a aVar, C1030b bVar) {
        String[] c = bVar.m2105c();
        Intent intent = new Intent(this.f280b, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        if (c.length == 2) {
            bundle.putString("cookie", c[1]);
        }
        intent.putExtras(bundle);
        C1031a.C1032a.m2090a(aVar, intent);
        this.f280b.startActivity(intent);
        synchronized (f276a) {
            try {
                f276a.wait();
            } catch (InterruptedException e) {
                C1040c.m2031a(e);
                return C0992j.m2258c();
            }
        }
        String a = C0992j.m2263a();
        return TextUtils.isEmpty(a) ? C0992j.m2258c() : a;
    }

    /* renamed from: b */
    private static boolean m2278b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f279j < f278i) {
            return true;
        }
        f279j = elapsedRealtime;
        return false;
    }
}
