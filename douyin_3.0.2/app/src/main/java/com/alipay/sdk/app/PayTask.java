package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p106a.C1424c;
import com.alipay.sdk.p108b.C1446a;
import com.alipay.sdk.p112f.p113a.C1468f;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.p115h.C1478c;
import com.alipay.sdk.protocol.C1481b;
import com.alipay.sdk.protocol.EnumC1480a;
import com.alipay.sdk.util.C1482a;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1488f;
import com.alipay.sdk.util.C1493g;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.util.C1498l;
import com.alipay.sdk.widget.C1501a;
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

    /* renamed from: a */
    static final Object f9657a = C1488f.class;

    /* renamed from: i */
    private static long f9658i = 0;

    /* renamed from: j */
    private static final long f9659j = 3000;

    /* renamed from: k */
    private static long f9660k = -1;

    /* renamed from: b */
    private Activity f9661b;

    /* renamed from: c */
    private C1501a f9662c;

    /* renamed from: d */
    private final String f9663d = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: e */
    private final String f9664e = "mclient.alipay.com/service/rest.htm";

    /* renamed from: f */
    private final String f9665f = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: g */
    private final String f9666g = "mclient.alipay.com/cashier/mobilepay.htm";

    /* renamed from: h */
    private Map<String, C1434a> f9667h = new HashMap();

    public String getVersion() {
        return "15.7.7";
    }

    public PayTask(Activity activity) {
        this.f9661b = activity;
        C1475b.m28768a().m28767a(this.f9661b);
        this.f9662c = new C1501a(activity, C1501a.f10031b);
    }

    public synchronized String pay(String str, boolean z) {
        return m28964a(new C1473a(this.f9661b, str, "pay"), str, z);
    }

    /* renamed from: a */
    private synchronized String m28964a(C1473a aVar, String str, boolean z) {
        if (m28957b()) {
            C1436a.m28942a(aVar, C1442b.f9735b, "RepPay", "");
            return C1443b.m28897d();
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
            C1435a.m28947a(substring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            C1435a.m28947a("");
        }
        if (str.contains(C1422a.f9583t)) {
            C1422a.f9584u = true;
        }
        if (C1422a.f9584u) {
            if (str.startsWith(C1422a.f9585v)) {
                str = str.substring(str.indexOf(C1422a.f9585v) + 53);
            } else if (str.startsWith(C1422a.f9586w)) {
                str = str.substring(str.indexOf(C1422a.f9586w) + 52);
            }
        }
        C1487e.m28688b(C1422a.f9587x, "pay prepared: " + str);
        String a = m28962a(str, aVar);
        C1487e.m28688b(C1422a.f9587x, "pay raw result: " + a);
        C1493g.m28666a(aVar, this.f9661b.getApplicationContext(), a);
        C1436a.m28937b(aVar, C1442b.f9735b, C1442b.f9703P, "" + SystemClock.elapsedRealtime());
        C1436a.m28937b(aVar, C1442b.f9735b, C1442b.f9704Q, C1496j.m28653a(a, C1496j.f10016a) + "|" + C1496j.m28653a(a, C1496j.f10017b));
        if (!C1446a.m28867p().m28869n()) {
            C1446a.m28867p().m28886a(aVar, this.f9661b.getApplicationContext());
        }
        dismissLoading();
        C1436a.m28938b(this.f9661b.getApplicationContext(), aVar, str, aVar.f9923q);
        C1487e.m28688b(C1422a.f9587x, "pay returning: " + a);
        return a;
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        C1473a aVar;
        aVar = new C1473a(this.f9661b, str, "payV2");
        return C1496j.m28655a(aVar, m28964a(aVar, str, z));
    }

    public synchronized String fetchTradeToken() {
        return C1493g.m28667a(new C1473a(this.f9661b, "", "fetchTradeToken"), this.f9661b.getApplicationContext());
    }

    public synchronized boolean payInterceptorWithUrl(String str, final boolean z, final H5PayCallback h5PayCallback) {
        final String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            C1487e.m28688b(C1422a.f9587x, "intercepted: " + fetchOrderInfoFromH5PayUrl);
            new Thread(new Runnable() { // from class: com.alipay.sdk.app.PayTask.1
                @Override // java.lang.Runnable
                public void run() {
                    C1482a h5Pay = PayTask.this.h5Pay(new C1473a(PayTask.this.f9661b, fetchOrderInfoFromH5PayUrl, "payInterceptorWithUrl"), fetchOrderInfoFromH5PayUrl, z);
                    C1487e.m28688b(C1422a.f9587x, "inc finished: " + h5Pay.m28707b());
                    h5PayCallback.onPayResult(h5Pay);
                }
            }).start();
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String trim = str.trim();
                if (trim.startsWith("https://wappaygw.alipay.com/service/rest.htm") || trim.startsWith("http://wappaygw.alipay.com/service/rest.htm")) {
                    String trim2 = trim.replaceFirst("(http|https)://wappaygw.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(trim2)) {
                        String a = C1498l.m28633a("<request_token>", "</request_token>", C1498l.m28625b(trim2).get("req_data"));
                        C1473a aVar = new C1473a(this.f9661b, "", "");
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + a + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar.m28784a("sc", "h5tonative") + "\"";
                    }
                }
                if (trim.startsWith("https://mclient.alipay.com/service/rest.htm") || trim.startsWith("http://mclient.alipay.com/service/rest.htm")) {
                    String trim3 = trim.replaceFirst("(http|https)://mclient.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(trim3)) {
                        String a2 = C1498l.m28633a("<request_token>", "</request_token>", C1498l.m28625b(trim3).get("req_data"));
                        C1473a aVar2 = new C1473a(this.f9661b, "", "");
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + a2 + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar2.m28784a("sc", "h5tonative") + "\"";
                    }
                }
                if ((trim.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm") || trim.startsWith("http://mclient.alipay.com/home/exterfaceAssign.htm")) && ((trim.contains("alipay.wap.create.direct.pay.by.user") || trim.contains("create_forex_trade_wap")) && !TextUtils.isEmpty(trim.replaceFirst("(http|https)://mclient.alipay.com/home/exterfaceAssign.htm\\?", "").trim()))) {
                    C1473a aVar3 = new C1473a(this.f9661b, "", "");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str);
                    jSONObject.put("bizcontext", aVar3.m28784a("sc", "h5tonative"));
                    return "new_external_info==" + jSONObject.toString();
                }
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String a3 = C1498l.m28633a("?", "", str);
                    if (!TextUtils.isEmpty(a3)) {
                        Map<String, String> b = C1498l.m28625b(a3);
                        StringBuilder sb = new StringBuilder();
                        if (m28959a(false, true, C1442b.f9732ar, sb, b, C1442b.f9732ar, "alipay_trade_no")) {
                            m28959a(true, false, "pay_phase_id", sb, b, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = b.get("app_name");
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(b.get("cid"))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(b.get("sid")) || !TextUtils.isEmpty(b.get("s_id")))) {
                                str2 = "tb";
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!m28959a(true, true, "extern_token", sb, b, "extern_token", "cid", "sid", "s_id")) {
                                return "";
                            }
                            m28959a(true, false, "appenv", sb, b, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            C1434a aVar4 = new C1434a();
                            aVar4.m28955a(b.get("return_url"));
                            aVar4.m28951c(b.get("show_url"));
                            aVar4.m28953b(b.get("pay_order_id"));
                            C1473a aVar5 = new C1473a(this.f9661b, "", "");
                            String str3 = sb.toString() + "&bizcontext=\"" + aVar5.m28784a("sc", "h5tonative") + "\"";
                            this.f9667h.put(str3, aVar4);
                            return str3;
                        }
                    }
                }
                if (!trim.startsWith("https://mclient.alipay.com/cashier/mobilepay.htm") && !trim.startsWith("http://mclient.alipay.com/cashier/mobilepay.htm") && (!EnvUtils.m28986b() || !trim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    if (C1446a.m28867p().m28879d() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(trim).find()) {
                        Uri parse = Uri.parse(trim);
                        String queryParameter = parse.getQueryParameter("return_url");
                        String queryParameter2 = parse.getQueryParameter("show_url");
                        String queryParameter3 = parse.getQueryParameter("pay_order_id");
                        String a4 = m28958a(parse.getQueryParameter("trade_nos"), parse.getQueryParameter("alipay_trade_no"));
                        String a5 = m28958a(parse.getQueryParameter("payPhaseId"), parse.getQueryParameter("pay_phase_id"), parse.getQueryParameter("out_relation_id"));
                        String[] strArr = new String[4];
                        strArr[0] = parse.getQueryParameter("app_name");
                        strArr[1] = !TextUtils.isEmpty(parse.getQueryParameter("cid")) ? "ali1688" : "";
                        strArr[2] = !TextUtils.isEmpty(parse.getQueryParameter("sid")) ? "tb" : "";
                        strArr[3] = !TextUtils.isEmpty(parse.getQueryParameter("s_id")) ? "tb" : "";
                        String a6 = m28958a(strArr);
                        String a7 = m28958a(parse.getQueryParameter("extern_token"), parse.getQueryParameter("cid"), parse.getQueryParameter("sid"), parse.getQueryParameter("s_id"));
                        String a8 = m28958a(parse.getQueryParameter("appenv"));
                        if (!TextUtils.isEmpty(a4) && !TextUtils.isEmpty(a6) && !TextUtils.isEmpty(a7)) {
                            String format = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", a4, a5, a6, a7, a8, new C1473a(this.f9661b, "", "").m28784a("sc", "h5tonative"));
                            C1434a aVar6 = new C1434a();
                            aVar6.m28955a(queryParameter);
                            aVar6.m28951c(queryParameter2);
                            aVar6.m28953b(queryParameter3);
                            aVar6.m28949d(a4);
                            this.f9667h.put(format, aVar6);
                            return format;
                        }
                    }
                }
                String a9 = new C1473a(this.f9661b, "", "").m28784a("sc", "h5tonative");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", trim);
                jSONObject2.put("bizcontext", a9);
                return String.format("new_external_info==%s", jSONObject2.toString());
            }
        } catch (Throwable th) {
            C1487e.m28689a(th);
        }
        return "";
    }

    /* renamed from: a */
    private static final String m28958a(String... strArr) {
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
                C1475b.m28768a().m28767a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - f9658i < C1446a.m28867p().m28877f()) {
                    return false;
                }
                f9658i = elapsedRealtime;
                C1446a.m28867p().m28886a(C1473a.m28787a(), context.getApplicationContext());
                return true;
            } catch (Exception e) {
                C1487e.m28689a(e);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.PayTask$a */
    /* loaded from: classes.dex */
    public class C1434a {

        /* renamed from: b */
        private String f9674b;

        /* renamed from: c */
        private String f9675c;

        /* renamed from: d */
        private String f9676d;

        /* renamed from: e */
        private String f9677e;

        private C1434a() {
            this.f9674b = "";
            this.f9675c = "";
            this.f9676d = "";
            this.f9677e = "";
        }

        /* renamed from: a */
        public String m28956a() {
            return this.f9674b;
        }

        /* renamed from: a */
        public void m28955a(String str) {
            this.f9674b = str;
        }

        /* renamed from: b */
        public String m28954b() {
            return this.f9676d;
        }

        /* renamed from: b */
        public void m28953b(String str) {
            this.f9676d = str;
        }

        /* renamed from: c */
        public String m28952c() {
            return this.f9675c;
        }

        /* renamed from: c */
        public void m28951c(String str) {
            this.f9675c = str;
        }

        /* renamed from: d */
        public String m28950d() {
            return this.f9677e;
        }

        /* renamed from: d */
        public void m28949d(String str) {
            this.f9677e = str;
        }
    }

    /* renamed from: a */
    private boolean m28959a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
        String str2 = "";
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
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
            sb.append(C1473a.f9908b);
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

    public synchronized C1482a h5Pay(C1473a aVar, String str, boolean z) {
        C1482a aVar2;
        aVar2 = new C1482a();
        String[] split = m28964a(aVar, str, z).split(C1493g.f10006b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            int indexOf = str2.indexOf("={");
            if (indexOf >= 0) {
                String substring = str2.substring(0, indexOf);
                hashMap.put(substring, m28961a(str2, substring));
            }
        }
        if (hashMap.containsKey(C1496j.f10016a)) {
            aVar2.m28706b(hashMap.get(C1496j.f10016a));
        }
        aVar2.m28708a(m28960a(str, hashMap));
        if (TextUtils.isEmpty(aVar2.m28709a())) {
            C1436a.m28942a(aVar, C1442b.f9735b, C1442b.f9722ah, "");
        }
        return aVar2;
    }

    /* renamed from: a */
    private String m28960a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean equals = "9000".equals(map.get(C1496j.f10016a));
        String str2 = map.get(C1496j.f10018c);
        C1434a remove = this.f9667h.remove(str);
        String[] strArr = new String[2];
        strArr[0] = remove != null ? remove.m28954b() : "";
        strArr[1] = remove != null ? remove.m28950d() : "";
        m28958a(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String a = m28958a(C1498l.m28633a("&callBackUrl=\"", "\"", str2), C1498l.m28633a("&call_back_url=\"", "\"", str2), C1498l.m28633a(C1422a.f9581r, "\"", str2), URLDecoder.decode(C1498l.m28633a(C1422a.f9582s, C1473a.f9908b, str2), "utf-8"), URLDecoder.decode(C1498l.m28633a("&callBackUrl=", C1473a.f9908b, str2), "utf-8"), C1498l.m28633a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
        }
        if (remove != null) {
            String a2 = equals ? remove.m28956a() : remove.m28952c();
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        return remove != null ? C1446a.m28867p().m28878e() : "";
    }

    /* renamed from: a */
    private String m28961a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C1493g.f10008d));
    }

    /* renamed from: a */
    private C1488f.AbstractC1492c m28970a() {
        return new C1488f.AbstractC1492c() { // from class: com.alipay.sdk.app.PayTask.2
            @Override // com.alipay.sdk.util.C1488f.AbstractC1492c
            /* renamed from: a */
            public void mo28669a() {
            }

            @Override // com.alipay.sdk.util.C1488f.AbstractC1492c
            /* renamed from: b */
            public void mo28668b() {
                PayTask.this.dismissLoading();
            }
        };
    }

    public void showLoading() {
        C1501a aVar = this.f9662c;
        if (aVar != null) {
            aVar.m28601b();
        }
    }

    public void dismissLoading() {
        C1501a aVar = this.f9662c;
        if (aVar != null) {
            aVar.m28599c();
            this.f9662c = null;
        }
    }

    /* renamed from: a */
    private String m28962a(String str, C1473a aVar) {
        String a = aVar.m28785a(str);
        if (a.contains("paymethod=\"expressGateway\"")) {
            return m28966a(aVar, a);
        }
        List<C1446a.C1448a> o = C1446a.m28867p().m28868o();
        if (!C1446a.m28867p().f9840a || o == null) {
            o = C1435a.f9678a;
        }
        if (C1498l.m28627b(aVar, this.f9661b, o)) {
            C1488f fVar = new C1488f(this.f9661b, aVar, m28970a());
            C1487e.m28688b(C1422a.f9587x, "pay inner started: " + a);
            String a2 = fVar.m28678a(a);
            C1487e.m28688b(C1422a.f9587x, "pay inner raw result: " + a2);
            fVar.m28683a();
            if (TextUtils.equals(a2, C1488f.f9992a) || TextUtils.equals(a2, C1488f.f9993b)) {
                C1436a.m28943a(aVar, C1442b.f9735b, C1442b.f9717ac);
                return m28966a(aVar, a);
            } else if (TextUtils.isEmpty(a2)) {
                return C1443b.m28898c();
            } else {
                if (!a2.contains(PayResultActivity.f9645a)) {
                    return a2;
                }
                C1436a.m28943a(aVar, C1442b.f9735b, C1442b.f9719ae);
                return m28965a(aVar, a, o, a2, this.f9661b);
            }
        } else {
            C1436a.m28943a(aVar, C1442b.f9735b, C1442b.f9718ad);
            return m28966a(aVar, a);
        }
    }

    /* renamed from: a */
    private static String m28965a(C1473a aVar, String str, List<C1446a.C1448a> list, String str2, Activity activity) {
        C1498l.C1500a a = C1498l.m28639a(aVar, activity, list);
        if (a == null || a.m28607a(aVar) || a.m28608a() || !TextUtils.equals(a.f10027a.packageName, PayResultActivity.f9647c)) {
            return str2;
        }
        C1487e.m28691a(C1422a.f9587x, "PayTask not_login");
        String valueOf = String.valueOf(str.hashCode());
        PayResultActivity.f9646b.put(valueOf, new Object());
        Intent intent = new Intent(activity, PayResultActivity.class);
        intent.putExtra(PayResultActivity.f9649e, str);
        intent.putExtra(PayResultActivity.f9650f, activity.getPackageName());
        intent.putExtra(PayResultActivity.f9648d, valueOf);
        C1473a.C1474a.m28771a(aVar, intent);
        activity.startActivity(intent);
        synchronized (PayResultActivity.f9646b.get(valueOf)) {
            try {
                C1487e.m28691a(C1422a.f9587x, "PayTask wait");
                PayResultActivity.f9646b.get(valueOf).wait();
            } catch (InterruptedException unused) {
                C1487e.m28691a(C1422a.f9587x, "PayTask interrupted");
                return C1443b.m28898c();
            }
        }
        String str3 = PayResultActivity.C1431a.f9656b;
        C1487e.m28691a(C1422a.f9587x, "PayTask ret: " + str3);
        return str3;
    }

    /* renamed from: a */
    private String m28966a(C1473a aVar, String str) {
        showLoading();
        EnumC1444c cVar = null;
        try {
            try {
                JSONObject c = new C1468f().mo28797a(aVar, this.f9661b.getApplicationContext(), str).m28812c();
                String optString = c.optString("end_code", null);
                List<C1481b> a = C1481b.m28713a(c.optJSONObject(C1424c.f9601c).optJSONObject(C1424c.f9602d));
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).m28712b() == EnumC1480a.Update) {
                        C1481b.m28715a(a.get(i));
                    }
                }
                m28963a(aVar, c);
                dismissLoading();
                C1436a.m28944a(this.f9661b, aVar, str, aVar.f9923q);
                for (int i2 = 0; i2 < a.size(); i2++) {
                    C1481b bVar = a.get(i2);
                    if (bVar.m28712b() == EnumC1480a.WapPay) {
                        String a2 = m28968a(aVar, bVar);
                        dismissLoading();
                        C1436a.m28944a(this.f9661b, aVar, str, aVar.f9923q);
                        return a2;
                    } else if (bVar.m28712b() == EnumC1480a.OpenWeb) {
                        String a3 = m28967a(aVar, bVar, optString);
                        dismissLoading();
                        C1436a.m28944a(this.f9661b, aVar, str, aVar.f9923q);
                        return a3;
                    }
                }
            } catch (IOException e) {
                cVar = EnumC1444c.m28891b(EnumC1444c.NETWORK_ERROR.m28895a());
                C1436a.m28939a(aVar, C1442b.f9714a, e);
                dismissLoading();
                C1436a.m28944a(this.f9661b, aVar, str, aVar.f9923q);
            } catch (Throwable th) {
                C1487e.m28689a(th);
                C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9755v, th);
            }
            dismissLoading();
            C1436a.m28944a(this.f9661b, aVar, str, aVar.f9923q);
            if (cVar == null) {
                cVar = EnumC1444c.m28891b(EnumC1444c.FAILED.m28895a());
            }
            return C1443b.m28902a(cVar.m28895a(), cVar.m28892b(), "");
        } catch (Throwable th2) {
            dismissLoading();
            C1436a.m28944a(this.f9661b, aVar, str, aVar.f9923q);
            throw th2;
        }
    }

    /* renamed from: a */
    private void m28963a(C1473a aVar, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString(C1478c.f9943d);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                C1478c.m28744a(C1475b.m28768a().m28766b()).m28743a(optString, optString2);
            }
        } catch (Throwable th) {
            C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9697J, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0091, code lost:
        r0 = r6.m28710c();
        r11 = com.alipay.sdk.app.C1443b.m28902a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.util.C1498l.m28626b(r10, r0[2]));
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m28967a(com.alipay.sdk.p114g.C1473a r10, com.alipay.sdk.protocol.C1481b r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.m28967a(com.alipay.sdk.g.a, com.alipay.sdk.protocol.b, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private String m28968a(C1473a aVar, C1481b bVar) {
        String[] c = bVar.m28710c();
        Intent intent = new Intent(this.f9661b, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        if (c.length == 2) {
            bundle.putString(SerializableCookie.COOKIE, c[1]);
        }
        intent.putExtras(bundle);
        C1473a.C1474a.m28771a(aVar, intent);
        this.f9661b.startActivity(intent);
        synchronized (f9657a) {
            try {
                f9657a.wait();
            } catch (InterruptedException e) {
                C1487e.m28689a(e);
                return C1443b.m28898c();
            }
        }
        String a = C1443b.m28903a();
        return TextUtils.isEmpty(a) ? C1443b.m28898c() : a;
    }

    /* renamed from: b */
    private static boolean m28957b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f9660k < f9659j) {
            return true;
        }
        f9660k = elapsedRealtime;
        return false;
    }
}
