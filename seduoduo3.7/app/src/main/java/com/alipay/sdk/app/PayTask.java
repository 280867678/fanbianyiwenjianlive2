package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.cons.C2575a;
import com.alipay.sdk.data.C2578a;
import com.alipay.sdk.packet.impl.C2602f;
import com.alipay.sdk.protocol.C2604b;
import com.alipay.sdk.protocol.EnumC2603a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.sys.C2607b;
import com.alipay.sdk.tid.C2608a;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2615e;
import com.alipay.sdk.util.C2620f;
import com.alipay.sdk.util.C2623i;
import com.alipay.sdk.util.C2625k;
import com.alipay.sdk.util.H5PayResultModel;
import com.alipay.sdk.widget.C2628a;
import com.tencent.smtt.export.external.DexClassLoaderProvider;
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
    public static final Object f8792a = C2615e.class;

    /* renamed from: b */
    public static long f8793b = 0;

    /* renamed from: c */
    public static long f8794c = -1;

    /* renamed from: d */
    public Activity f8795d;

    /* renamed from: e */
    public C2628a f8796e;

    /* renamed from: f */
    public final String f8797f = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: g */
    public final String f8798g = "mclient.alipay.com/service/rest.htm";

    /* renamed from: h */
    public final String f8799h = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: i */
    public final String f8800i = "mclient.alipay.com/cashier/mobilepay.htm";

    /* renamed from: j */
    public Map<String, C2564a> f8801j = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.PayTask$a */
    /* loaded from: classes.dex */
    public class C2564a {

        /* renamed from: a */
        public String f8807a;

        /* renamed from: b */
        public String f8808b;

        /* renamed from: c */
        public String f8809c;

        /* renamed from: d */
        public String f8810d;

        public C2564a() {
            this.f8807a = "";
            this.f8808b = "";
            this.f8809c = "";
            this.f8810d = "";
        }

        /* renamed from: a */
        public String m35689a() {
            return this.f8807a;
        }

        /* renamed from: b */
        public String m35687b() {
            return this.f8809c;
        }

        /* renamed from: c */
        public String m35685c() {
            return this.f8808b;
        }

        /* renamed from: d */
        public String m35683d() {
            return this.f8810d;
        }

        /* renamed from: a */
        public void m35688a(String str) {
            this.f8807a = str;
        }

        /* renamed from: b */
        public void m35686b(String str) {
            this.f8809c = str;
        }

        /* renamed from: c */
        public void m35684c(String str) {
            this.f8808b = str;
        }

        /* renamed from: d */
        public void m35682d(String str) {
            this.f8810d = str;
        }
    }

    public PayTask(Activity activity) {
        this.f8795d = activity;
        C2607b.m35503a().m35502a(this.f8795d);
        this.f8796e = new C2628a(activity, "去支付宝付款");
    }

    /* renamed from: b */
    public static boolean m35690b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f8794c < DexClassLoaderProvider.LOAD_DEX_DELAY) {
            return true;
        }
        f8794c = elapsedRealtime;
        return false;
    }

    public static synchronized boolean fetchSdkConfig(Context context) {
        synchronized (PayTask.class) {
            try {
                C2607b.m35503a().m35502a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - f8793b < C2578a.m35606p().m35616f()) {
                    return false;
                }
                f8793b = elapsedRealtime;
                C2578a.m35606p().m35624a(C2605a.m35522a(), context.getApplicationContext());
                return true;
            } catch (Exception e) {
                C2613c.m35466a(e);
                return false;
            }
        }
    }

    public void dismissLoading() {
        C2628a aVar = this.f8796e;
        if (aVar != null) {
            aVar.m35382b();
            this.f8796e = null;
        }
    }

    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String trim = str.trim();
                if (trim.startsWith("https://wappaygw.alipay.com/service/rest.htm") || trim.startsWith("http://wappaygw.alipay.com/service/rest.htm")) {
                    String trim2 = trim.replaceFirst("(http|https)://wappaygw.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(trim2)) {
                        String a = C2625k.m35412a("<request_token>", "</request_token>", C2625k.m35404b(trim2).get("req_data"));
                        C2605a aVar = new C2605a(this.f8795d, "", "");
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + a + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar.m35519a("sc", "h5tonative") + "\"";
                    }
                }
                if (trim.startsWith("https://mclient.alipay.com/service/rest.htm") || trim.startsWith("http://mclient.alipay.com/service/rest.htm")) {
                    String trim3 = trim.replaceFirst("(http|https)://mclient.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(trim3)) {
                        String a2 = C2625k.m35412a("<request_token>", "</request_token>", C2625k.m35404b(trim3).get("req_data"));
                        C2605a aVar2 = new C2605a(this.f8795d, "", "");
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + a2 + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar2.m35519a("sc", "h5tonative") + "\"";
                    }
                }
                if ((trim.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm") || trim.startsWith("http://mclient.alipay.com/home/exterfaceAssign.htm")) && ((trim.contains("alipay.wap.create.direct.pay.by.user") || trim.contains("create_forex_trade_wap")) && !TextUtils.isEmpty(trim.replaceFirst("(http|https)://mclient.alipay.com/home/exterfaceAssign.htm\\?", "").trim()))) {
                    C2605a aVar3 = new C2605a(this.f8795d, "", "");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str);
                    jSONObject.put("bizcontext", aVar3.m35519a("sc", "h5tonative"));
                    return "new_external_info==" + jSONObject.toString();
                }
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String a3 = C2625k.m35412a("?", "", str);
                    if (!TextUtils.isEmpty(a3)) {
                        Map<String, String> b = C2625k.m35404b(a3);
                        StringBuilder sb = new StringBuilder();
                        if (m35692a(false, true, "trade_no", sb, b, "trade_no", "alipay_trade_no")) {
                            m35692a(true, false, "pay_phase_id", sb, b, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = b.get("app_name");
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(b.get("cid"))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(b.get("sid")) || !TextUtils.isEmpty(b.get("s_id")))) {
                                str2 = "tb";
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!m35692a(true, true, "extern_token", sb, b, "extern_token", "cid", "sid", "s_id")) {
                                return "";
                            }
                            m35692a(true, false, "appenv", sb, b, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            C2564a aVar4 = new C2564a();
                            aVar4.m35688a(b.get("return_url"));
                            aVar4.m35684c(b.get("show_url"));
                            aVar4.m35686b(b.get("pay_order_id"));
                            C2605a aVar5 = new C2605a(this.f8795d, "", "");
                            String str3 = sb.toString() + "&bizcontext=\"" + aVar5.m35519a("sc", "h5tonative") + "\"";
                            this.f8801j.put(str3, aVar4);
                            return str3;
                        }
                    }
                }
                if (!trim.startsWith("https://mclient.alipay.com/cashier/mobilepay.htm") && !trim.startsWith("http://mclient.alipay.com/cashier/mobilepay.htm") && (!EnvUtils.m35714a() || !trim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    if (C2578a.m35606p().m35618d() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(trim).find()) {
                        Uri parse = Uri.parse(trim);
                        String queryParameter = parse.getQueryParameter("return_url");
                        String queryParameter2 = parse.getQueryParameter("show_url");
                        String queryParameter3 = parse.getQueryParameter("pay_order_id");
                        String a4 = m35691a(parse.getQueryParameter("trade_nos"), parse.getQueryParameter("alipay_trade_no"));
                        String a5 = m35691a(parse.getQueryParameter("payPhaseId"), parse.getQueryParameter("pay_phase_id"), parse.getQueryParameter("out_relation_id"));
                        String[] strArr = new String[4];
                        strArr[0] = parse.getQueryParameter("app_name");
                        strArr[1] = !TextUtils.isEmpty(parse.getQueryParameter("cid")) ? "ali1688" : "";
                        strArr[2] = !TextUtils.isEmpty(parse.getQueryParameter("sid")) ? "tb" : "";
                        strArr[3] = !TextUtils.isEmpty(parse.getQueryParameter("s_id")) ? "tb" : "";
                        String a6 = m35691a(strArr);
                        String a7 = m35691a(parse.getQueryParameter("extern_token"), parse.getQueryParameter("cid"), parse.getQueryParameter("sid"), parse.getQueryParameter("s_id"));
                        String a8 = m35691a(parse.getQueryParameter("appenv"));
                        if (!TextUtils.isEmpty(a4) && !TextUtils.isEmpty(a6) && !TextUtils.isEmpty(a7)) {
                            String format = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", a4, a5, a6, a7, a8, new C2605a(this.f8795d, "", "").m35519a("sc", "h5tonative"));
                            C2564a aVar6 = new C2564a();
                            aVar6.m35688a(queryParameter);
                            aVar6.m35684c(queryParameter2);
                            aVar6.m35686b(queryParameter3);
                            aVar6.m35682d(a4);
                            this.f8801j.put(format, aVar6);
                            return format;
                        }
                    }
                }
                String a9 = new C2605a(this.f8795d, "", "").m35519a("sc", "h5tonative");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", trim);
                jSONObject2.put("bizcontext", a9);
                return String.format("new_external_info==%s", jSONObject2.toString());
            }
        } catch (Throwable th) {
            C2613c.m35466a(th);
        }
        return "";
    }

    public synchronized String fetchTradeToken() {
        return C2620f.m35441a(new C2605a(this.f8795d, "", "fetchTradeToken"), this.f8795d.getApplicationContext());
    }

    public String getVersion() {
        return "15.7.6";
    }

    public synchronized H5PayResultModel h5Pay(C2605a aVar, String str, boolean z) {
        H5PayResultModel h5PayResultModel;
        h5PayResultModel = new H5PayResultModel();
        String[] split = m35697a(aVar, str, z).split(";");
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            int indexOf = str2.indexOf("={");
            if (indexOf >= 0) {
                String substring = str2.substring(0, indexOf);
                hashMap.put(substring, m35694a(str2, substring));
            }
        }
        if (hashMap.containsKey("resultStatus")) {
            h5PayResultModel.m35479a(hashMap.get("resultStatus"));
        }
        h5PayResultModel.m35477b(m35693a(str, hashMap));
        if (TextUtils.isEmpty(h5PayResultModel.m35478b())) {
            C2568a.m35665a(aVar, "biz", "H5CbUrlEmpty", "");
        }
        return h5PayResultModel;
    }

    public synchronized String pay(String str, boolean z) {
        return m35697a(new C2605a(this.f8795d, str, "pay"), str, z);
    }

    public synchronized boolean payInterceptorWithUrl(String str, final boolean z, final H5PayCallback h5PayCallback) {
        final String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            C2613c.m35465b("mspl", "intercepted: " + fetchOrderInfoFromH5PayUrl);
            new Thread(new Runnable() { // from class: com.alipay.sdk.app.PayTask.1
                @Override // java.lang.Runnable
                public void run() {
                    H5PayResultModel h5Pay = PayTask.this.h5Pay(new C2605a(PayTask.this.f8795d, fetchOrderInfoFromH5PayUrl, "payInterceptorWithUrl"), fetchOrderInfoFromH5PayUrl, z);
                    C2613c.m35465b("mspl", "inc finished: " + h5Pay.m35480a());
                    h5PayCallback.onPayResult(h5Pay);
                }
            }).start();
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        C2605a aVar;
        aVar = new C2605a(this.f8795d, str, "payV2");
        return C2623i.m35431a(aVar, m35697a(aVar, str, z));
    }

    public void showLoading() {
        C2628a aVar = this.f8796e;
        if (aVar != null) {
            aVar.m35385a();
        }
    }

    /* renamed from: a */
    public final synchronized String m35697a(C2605a aVar, String str, boolean z) {
        if (m35690b()) {
            C2568a.m35665a(aVar, "biz", "RepPay", "");
            return C2566b.m35672d();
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
            C2565a.m35680a(substring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            C2565a.m35680a("");
        }
        if (str.contains("service=alipay.acquire.mr.ord.createandpay")) {
            C2575a.f8843c = true;
        }
        if (C2575a.f8843c) {
            if (str.startsWith("https://wappaygw.alipay.com/home/exterfaceAssign.htm?")) {
                str = str.substring(str.indexOf("https://wappaygw.alipay.com/home/exterfaceAssign.htm?") + 53);
            } else if (str.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm?")) {
                str = str.substring(str.indexOf("https://mclient.alipay.com/home/exterfaceAssign.htm?") + 52);
            }
        }
        C2613c.m35465b("mspl", "pay prepared: " + str);
        String a = m35695a(str, aVar);
        C2613c.m35465b("mspl", "pay raw result: " + a);
        C2620f.m35440a(aVar, this.f8795d.getApplicationContext(), a);
        C2568a.m35660b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
        C2568a.m35660b(aVar, "biz", "PgReturnV", C2623i.m35429a(a, "resultStatus") + "|" + C2623i.m35429a(a, "memo"));
        if (!C2578a.m35606p().m35608n()) {
            C2578a.m35606p().m35624a(aVar, this.f8795d.getApplicationContext());
        }
        dismissLoading();
        C2568a.m35661b(this.f8795d.getApplicationContext(), aVar, str, aVar.f8917d);
        C2613c.m35465b("mspl", "pay returning: " + a);
        return a;
    }

    /* renamed from: a */
    public static final String m35691a(String... strArr) {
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

    /* renamed from: a */
    public final boolean m35692a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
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
            sb.append("&");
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

    /* renamed from: a */
    public final String m35693a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean equals = "9000".equals(map.get("resultStatus"));
        String str2 = map.get("result");
        C2564a remove = this.f8801j.remove(str);
        String[] strArr = new String[2];
        strArr[0] = remove != null ? remove.m35687b() : "";
        strArr[1] = remove != null ? remove.m35683d() : "";
        m35691a(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String a = m35691a(C2625k.m35412a("&callBackUrl=\"", "\"", str2), C2625k.m35412a("&call_back_url=\"", "\"", str2), C2625k.m35412a("&return_url=\"", "\"", str2), URLDecoder.decode(C2625k.m35412a("&return_url=", "&", str2), "utf-8"), URLDecoder.decode(C2625k.m35412a("&callBackUrl=", "&", str2), "utf-8"), C2625k.m35412a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
        }
        if (remove != null) {
            String a2 = equals ? remove.m35689a() : remove.m35685c();
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        return remove != null ? C2578a.m35606p().m35617e() : "";
    }

    /* renamed from: a */
    public final String m35694a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }

    /* renamed from: a */
    public final C2615e.AbstractC2619c m35703a() {
        return new C2615e.AbstractC2619c() { // from class: com.alipay.sdk.app.PayTask.2
            @Override // com.alipay.sdk.util.C2615e.AbstractC2619c
            /* renamed from: a */
            public void mo35443a() {
            }

            @Override // com.alipay.sdk.util.C2615e.AbstractC2619c
            /* renamed from: b */
            public void mo35442b() {
                PayTask.this.dismissLoading();
            }
        };
    }

    /* renamed from: a */
    public final String m35695a(String str, C2605a aVar) {
        String a = aVar.m35520a(str);
        if (a.contains("paymethod=\"expressGateway\"")) {
            return m35699a(aVar, a);
        }
        List<C2578a.C2580a> o = C2578a.m35606p().m35607o();
        if (!C2578a.m35606p().f8851h || o == null) {
            o = C2565a.f8815d;
        }
        if (C2625k.m35406b(aVar, this.f8795d, o)) {
            C2615e eVar = new C2615e(this.f8795d, aVar, m35703a());
            C2613c.m35465b("mspl", "pay inner started: " + a);
            String a2 = eVar.m35452a(a);
            C2613c.m35465b("mspl", "pay inner raw result: " + a2);
            eVar.m35457a();
            if (TextUtils.equals(a2, "failed") || TextUtils.equals(a2, "scheme_failed")) {
                C2568a.m35666a(aVar, "biz", "LogBindCalledH5");
                return m35699a(aVar, a);
            } else if (TextUtils.isEmpty(a2)) {
                return C2566b.m35673c();
            } else {
                if (!a2.contains(PayResultActivity.f8780a)) {
                    return a2;
                }
                C2568a.m35666a(aVar, "biz", "LogHkLoginByIntent");
                return m35698a(aVar, a, o, a2, this.f8795d);
            }
        } else {
            C2568a.m35666a(aVar, "biz", "LogCalledH5");
            return m35699a(aVar, a);
        }
    }

    /* renamed from: a */
    public static String m35698a(C2605a aVar, String str, List<C2578a.C2580a> list, String str2, Activity activity) {
        C2625k.C2627a a = C2625k.m35418a(aVar, activity, list);
        if (a == null || a.m35386a(aVar) || a.m35387a() || !TextUtils.equals(a.f8973a.packageName, PayResultActivity.f8782c)) {
            return str2;
        }
        C2613c.m35468a("mspl", "PayTask not_login");
        String valueOf = String.valueOf(str.hashCode());
        PayResultActivity.f8781b.put(valueOf, new Object());
        Intent intent = new Intent(activity, PayResultActivity.class);
        intent.putExtra(PayResultActivity.f8784e, str);
        intent.putExtra(PayResultActivity.f8785f, activity.getPackageName());
        intent.putExtra(PayResultActivity.f8783d, valueOf);
        C2605a.C2606a.m35506a(aVar, intent);
        activity.startActivity(intent);
        synchronized (PayResultActivity.f8781b.get(valueOf)) {
            try {
                C2613c.m35468a("mspl", "PayTask wait");
                PayResultActivity.f8781b.get(valueOf).wait();
            } catch (InterruptedException unused) {
                C2613c.m35468a("mspl", "PayTask interrupted");
                return C2566b.m35673c();
            }
        }
        String str3 = PayResultActivity.C2561a.f8791b;
        C2613c.m35468a("mspl", "PayTask ret: " + str3);
        return str3;
    }

    /* renamed from: a */
    public final String m35699a(C2605a aVar, String str) {
        String a;
        showLoading();
        EnumC2567c cVar = null;
        try {
            try {
                JSONObject c = new C2602f().mo35533a(aVar, this.f8795d.getApplicationContext(), str).m35554c();
                String optString = c.optString("end_code", null);
                List<C2604b> a2 = C2604b.m35525a(c.optJSONObject("form").optJSONObject("onload"));
                for (int i = 0; i < a2.size(); i++) {
                    if (a2.get(i).m35528a() == EnumC2603a.Update) {
                        C2604b.m35527a(a2.get(i));
                    }
                }
                m35696a(aVar, c);
                dismissLoading();
                C2568a.m35667a(this.f8795d, aVar, str, aVar.f8917d);
                for (int i2 = 0; i2 < a2.size(); i2++) {
                    C2604b bVar = a2.get(i2);
                    if (bVar.m35528a() == EnumC2603a.WapPay) {
                        a = m35701a(aVar, bVar);
                    } else if (bVar.m35528a() == EnumC2603a.OpenWeb) {
                        a = m35700a(aVar, bVar, optString);
                    }
                    dismissLoading();
                    C2568a.m35667a(this.f8795d, aVar, str, aVar.f8917d);
                    return a;
                }
            } catch (IOException e) {
                cVar = EnumC2567c.m35670a(EnumC2567c.NETWORK_ERROR.m35669c());
                C2568a.m35662a(aVar, "net", e);
                dismissLoading();
                C2568a.m35667a(this.f8795d, aVar, str, aVar.f8917d);
            } catch (Throwable th) {
                C2613c.m35466a(th);
                C2568a.m35664a(aVar, "biz", "H5PayDataAnalysisError", th);
            }
            dismissLoading();
            C2568a.m35667a(this.f8795d, aVar, str, aVar.f8917d);
            if (cVar == null) {
                cVar = EnumC2567c.m35670a(EnumC2567c.FAILED.m35669c());
            }
            return C2566b.m35677a(cVar.m35669c(), cVar.m35668d(), "");
        } catch (Throwable th2) {
            dismissLoading();
            C2568a.m35667a(this.f8795d, aVar, str, aVar.f8917d);
            throw th2;
        }
    }

    /* renamed from: a */
    public final void m35696a(C2605a aVar, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString("client_key");
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                C2608a.m35496a(C2607b.m35503a().m35501b()).m35495a(optString, optString2);
            }
        } catch (Throwable th) {
            C2568a.m35664a(aVar, "biz", "ParserTidClientKeyEx", th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0091, code lost:
        r0 = r6.m35524b();
        r11 = com.alipay.sdk.app.C2566b.m35677a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.util.C2625k.m35405b(r10, r0[2]));
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m35700a(com.alipay.sdk.sys.C2605a r10, com.alipay.sdk.protocol.C2604b r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.m35700a(com.alipay.sdk.sys.a, com.alipay.sdk.protocol.b, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public final String m35701a(C2605a aVar, C2604b bVar) {
        String[] b = bVar.m35524b();
        Intent intent = new Intent(this.f8795d, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", b[0]);
        if (b.length == 2) {
            bundle.putString("cookie", b[1]);
        }
        intent.putExtras(bundle);
        C2605a.C2606a.m35506a(aVar, intent);
        this.f8795d.startActivity(intent);
        synchronized (f8792a) {
            try {
                f8792a.wait();
            } catch (InterruptedException e) {
                C2613c.m35466a(e);
                return C2566b.m35673c();
            }
        }
        String a = C2566b.m35678a();
        return TextUtils.isEmpty(a) ? C2566b.m35673c() : a;
    }
}
