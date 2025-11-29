package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.cons.C0951a;
import com.alipay.sdk.data.C0952a;
import com.alipay.sdk.encrypt.C0957a;
import com.alipay.sdk.packet.impl.C0975f;
import com.alipay.sdk.protocol.C0977b;
import com.alipay.sdk.protocol.EnumC0976a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.sys.C0980b;
import com.alipay.sdk.tid.C0982b;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0988e;
import com.alipay.sdk.util.C0993i;
import com.alipay.sdk.util.C0996l;
import com.alipay.sdk.util.C0998n;
import com.alipay.sdk.util.H5PayResultModel;
import com.alipay.sdk.widget.C1001a;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class PayTask {

    /* renamed from: a */
    static final Object f916a = C0988e.class;

    /* renamed from: h */
    private static long f917h = 0;

    /* renamed from: j */
    private static long f918j = -1;

    /* renamed from: b */
    private Activity f919b;

    /* renamed from: c */
    private C1001a f920c;

    /* renamed from: d */
    private String f921d = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: e */
    private String f922e = "mclient.alipay.com/service/rest.htm";

    /* renamed from: f */
    private String f923f = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: g */
    private Map<String, C0933a> f924g = new HashMap();

    public String getVersion() {
        return "15.7.4";
    }

    public PayTask(Activity activity) {
        this.f919b = activity;
        C0980b.m1275a().mo12714a(this.f919b);
        this.f920c = new C1001a(activity, "去支付宝付款");
    }

    public synchronized String pay(String str, boolean z) {
        return m1066a(new C0978a(this.f919b, str, "pay"), str, z);
    }

    /* JADX INFO: finally extract failed */
    /* renamed from: a */
    private synchronized String m1066a(C0978a aVar, String str, boolean z) {
        String str2;
        if (m1073b()) {
            C0944a.m1107a(aVar, "biz", "RepPay", "");
            return C0942j.m1098d();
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
            C0941i.m1090a(substring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll(RechargeTypeAndMoney.RECHARGE_ALIPAY, ""));
        } else {
            C0941i.m1090a("");
        }
        if (str.contains("service=alipay.acquire.mr.ord.createandpay")) {
            C0951a.f974u = true;
        }
        if (C0951a.f974u) {
            if (str.startsWith("https://wappaygw.alipay.com/home/exterfaceAssign.htm?")) {
                str = str.substring(str.indexOf("https://wappaygw.alipay.com/home/exterfaceAssign.htm?") + 53);
            } else if (str.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm?")) {
                str = str.substring(str.indexOf("https://mclient.alipay.com/home/exterfaceAssign.htm?") + 52);
            }
        }
        try {
            C0986c.m1319b("mspl", "pay prepared: " + str);
            str2 = m1067a(str, aVar);
            C0986c.m1319b("mspl", "pay raw result: " + str2);
            C0993i.m1343a(aVar, this.f919b.getApplicationContext(), str2);
            C0944a.m1112b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            C0952a.m1149j().mo12675a(aVar, this.f919b.getApplicationContext());
            dismissLoading();
            C0944a.m1111b(this.f919b.getApplicationContext(), aVar, str, aVar.f1026p);
        } catch (Throwable th) {
            C0944a.m1112b(aVar, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
            C0952a.m1149j().mo12675a(aVar, this.f919b.getApplicationContext());
            dismissLoading();
            C0944a.m1111b(this.f919b.getApplicationContext(), aVar, str, aVar.f1026p);
            throw th;
        }
        C0986c.m1319b("mspl", "pay returning: " + str2);
        return str2;
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        C0978a aVar;
        aVar = new C0978a(this.f919b, str, "payV2");
        return C0996l.m1352a(aVar, m1066a(aVar, str, z));
    }

    public synchronized String fetchTradeToken() {
        return C0993i.m1341a(new C0978a(this.f919b, "", "fetchTradeToken"), this.f919b.getApplicationContext());
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            C0986c.m1319b("mspl", "intercepted: " + fetchOrderInfoFromH5PayUrl);
            new Thread(new RunnableC0939g(this, fetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00f1, code lost:
        if (r9.startsWith("http://" + r16.f922e) != false) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x01a1, code lost:
        if (r9.startsWith("http://" + r16.f923f) != false) goto L_0x01a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0041, code lost:
        if (r9.startsWith("http://" + r16.f921d) != false) goto L_0x0043;
     */
    public synchronized String fetchOrderInfoFromH5PayUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String trim = str.trim();
                if (!trim.startsWith("https://" + this.f921d)) {
                }
                String trim2 = trim.replaceFirst("(http|https)://" + this.f921d + "\\?", "").trim();
                if (!TextUtils.isEmpty(trim2)) {
                    String a = C0998n.m1365a("<request_token>", "</request_token>", C0998n.m1375b(trim2).get("req_data"));
                    C0978a aVar = new C0978a(this.f919b, "", "");
                    return "_input_charset=\"utf-8\"&ordertoken=\"" + a + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar.mo12712a("sc", "h5tonative") + "\"";
                }
                if (!trim.startsWith("https://" + this.f922e)) {
                }
                String trim3 = trim.replaceFirst("(http|https)://" + this.f922e + "\\?", "").trim();
                if (!TextUtils.isEmpty(trim3)) {
                    String a2 = C0998n.m1365a("<request_token>", "</request_token>", C0998n.m1375b(trim3).get("req_data"));
                    C0978a aVar2 = new C0978a(this.f919b, "", "");
                    return "_input_charset=\"utf-8\"&ordertoken=\"" + a2 + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar2.mo12712a("sc", "h5tonative") + "\"";
                }
                if (!trim.startsWith("https://" + this.f923f)) {
                }
                if (trim.contains("alipay.wap.create.direct.pay.by.user") || trim.contains("create_forex_trade_wap")) {
                    if (!TextUtils.isEmpty(trim.replaceFirst("(http|https)://" + this.f923f + "\\?", "").trim())) {
                        C0978a aVar3 = new C0978a(this.f919b, "", "");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", str);
                        jSONObject.put("bizcontext", aVar3.mo12712a("sc", "h5tonative"));
                        return "new_external_info==" + jSONObject.toString();
                    }
                }
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String a3 = C0998n.m1365a("?", "", str);
                    if (!TextUtils.isEmpty(a3)) {
                        Map<String, String> b = C0998n.m1375b(a3);
                        StringBuilder sb = new StringBuilder();
                        if (m1072a(false, true, "trade_no", sb, b, "trade_no", "alipay_trade_no")) {
                            m1072a(true, false, "pay_phase_id", sb, b, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = b.get("app_name");
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(b.get("cid"))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(b.get("sid")) || !TextUtils.isEmpty(b.get("s_id")))) {
                                str2 = "tb";
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!m1072a(true, true, "extern_token", sb, b, "extern_token", "cid", "sid", "s_id")) {
                                return "";
                            }
                            m1072a(true, false, "appenv", sb, b, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            C0933a aVar4 = new C0933a(this, null);
                            aVar4.mo12642a(b.get("return_url"));
                            aVar4.mo12646c(b.get("show_url"));
                            aVar4.mo12644b(b.get("pay_order_id"));
                            C0978a aVar5 = new C0978a(this.f919b, "", "");
                            String str3 = sb.toString() + "&bizcontext=\"" + aVar5.mo12712a("sc", "h5tonative") + "\"";
                            this.f924g.put(str3, aVar4);
                            return str3;
                        }
                    }
                }
                if (trim.contains("mclient.alipay.com/cashier/mobilepay.htm") || (EnvUtils.isSandBox() && trim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    String a4 = new C0978a(this.f919b, "", "").mo12712a("sc", "h5tonative");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("url", trim);
                    jSONObject2.put("bizcontext", a4);
                    return String.format("new_external_info==%s", jSONObject2.toString());
                } else if (C0952a.m1149j().mo12678d() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(trim).find()) {
                    Uri parse = Uri.parse(trim);
                    String queryParameter = parse.getQueryParameter("return_url");
                    String queryParameter2 = parse.getQueryParameter("show_url");
                    String queryParameter3 = parse.getQueryParameter("pay_order_id");
                    String a5 = m1070a(parse.getQueryParameter("trade_nos"), parse.getQueryParameter("alipay_trade_no"));
                    String a6 = m1070a(parse.getQueryParameter("payPhaseId"), parse.getQueryParameter("pay_phase_id"), parse.getQueryParameter("out_relation_id"));
                    String[] strArr = new String[4];
                    strArr[0] = parse.getQueryParameter("app_name");
                    strArr[1] = !TextUtils.isEmpty(parse.getQueryParameter("cid")) ? "ali1688" : "";
                    strArr[2] = !TextUtils.isEmpty(parse.getQueryParameter("sid")) ? "tb" : "";
                    strArr[3] = !TextUtils.isEmpty(parse.getQueryParameter("s_id")) ? "tb" : "";
                    String a7 = m1070a(strArr);
                    String a8 = m1070a(parse.getQueryParameter("extern_token"), parse.getQueryParameter("cid"), parse.getQueryParameter("sid"), parse.getQueryParameter("s_id"));
                    String a9 = m1070a(parse.getQueryParameter("appenv"));
                    if (!TextUtils.isEmpty(a5) && !TextUtils.isEmpty(a7) && !TextUtils.isEmpty(a8)) {
                        String format = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", a5, a6, a7, a8, a9, new C0978a(this.f919b, "", "").mo12712a("sc", "h5tonative"));
                        C0933a aVar6 = new C0933a(this, null);
                        aVar6.mo12642a(queryParameter);
                        aVar6.mo12646c(queryParameter2);
                        aVar6.mo12644b(queryParameter3);
                        aVar6.mo12648d(a5);
                        this.f924g.put(format, aVar6);
                        return format;
                    }
                }
            }
        } catch (Throwable th) {
            C0986c.m1317a(th);
        }
        return "";
    }

    /* renamed from: a */
    private static final String m1070a(String... strArr) {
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
                C0980b.m1275a().mo12714a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - f917h < ((long) C0952a.m1149j().mo12680f())) {
                    return false;
                }
                f917h = elapsedRealtime;
                C0952a.m1149j().mo12675a(C0978a.m1258a(), context.getApplicationContext());
                return true;
            } catch (Exception e) {
                C0986c.m1317a(e);
                return false;
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.PayTask$a */
    public class C0933a {

        /* renamed from: b */
        private String f925b;

        /* renamed from: c */
        private String f926c;

        /* renamed from: d */
        private String f927d;

        /* renamed from: e */
        private String f928e;

        private C0933a(PayTask payTask) {
            this.f925b = "";
            this.f926c = "";
            this.f927d = "";
            this.f928e = "";
        }

        /* synthetic */ C0933a(PayTask payTask, RunnableC0939g gVar) {
            this(payTask);
        }

        /* renamed from: a */
        public String mo12641a() {
            return this.f925b;
        }

        /* renamed from: a */
        public void mo12642a(String str) {
            this.f925b = str;
        }

        /* renamed from: b */
        public String mo12643b() {
            return this.f927d;
        }

        /* renamed from: b */
        public void mo12644b(String str) {
            this.f927d = str;
        }

        /* renamed from: c */
        public String mo12645c() {
            return this.f926c;
        }

        /* renamed from: c */
        public void mo12646c(String str) {
            this.f926c = str;
        }

        /* renamed from: d */
        public String mo12647d() {
            return this.f928e;
        }

        /* renamed from: d */
        public void mo12648d(String str) {
            this.f928e = str;
        }
    }

    /* renamed from: a */
    private boolean m1072a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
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
            if (z2) {
                return false;
            }
            return true;
        } else if (z) {
            sb.append("&");
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append("\"");
            return true;
        } else {
            sb.append(str);
            sb.append("=\"");
            sb.append(str2);
            sb.append("\"");
            return true;
        }
    }

    public synchronized H5PayResultModel h5Pay(C0978a aVar, String str, boolean z) {
        H5PayResultModel h5PayResultModel;
        h5PayResultModel = new H5PayResultModel();
        try {
            String[] split = m1066a(aVar, str, z).split(";");
            HashMap hashMap = new HashMap();
            for (String str2 : split) {
                int indexOf = str2.indexOf("={");
                if (indexOf >= 0) {
                    String substring = str2.substring(0, indexOf);
                    hashMap.put(substring, m1068a(str2, substring));
                }
            }
            if (hashMap.containsKey("resultStatus")) {
                h5PayResultModel.setResultCode(hashMap.get("resultStatus"));
            }
            h5PayResultModel.setReturnUrl(m1069a(str, hashMap));
            if (TextUtils.isEmpty(h5PayResultModel.getReturnUrl())) {
                C0944a.m1107a(aVar, "biz", "H5CbUrlEmpty", "");
            }
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "biz", "H5CbEx", th);
            C0986c.m1317a(th);
        }
        return h5PayResultModel;
    }

    /* renamed from: a */
    private String m1069a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        String str2;
        String str3;
        boolean equals = ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND.equals(map.get("resultStatus"));
        String str4 = map.get("result");
        C0933a remove = this.f924g.remove(str);
        String[] strArr = new String[2];
        if (remove != null) {
            str2 = remove.mo12643b();
        } else {
            str2 = "";
        }
        strArr[0] = str2;
        if (remove != null) {
            str3 = remove.mo12647d();
        } else {
            str3 = "";
        }
        strArr[1] = str3;
        m1070a(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str4.length() > 15) {
            String a = m1070a(C0998n.m1365a("&callBackUrl=\"", "\"", str4), C0998n.m1365a("&call_back_url=\"", "\"", str4), C0998n.m1365a("&return_url=\"", "\"", str4), URLDecoder.decode(C0998n.m1365a("&return_url=", "&", str4), EncryptUtil.CHARSET), URLDecoder.decode(C0998n.m1365a("&callBackUrl=", "&", str4), EncryptUtil.CHARSET), C0998n.m1365a("call_back_url=\"", "\"", str4));
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
        }
        if (remove != null) {
            String a2 = equals ? remove.mo12641a() : remove.mo12645c();
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        if (remove != null) {
            return C0952a.m1149j().mo12679e();
        }
        return "";
    }

    /* renamed from: a */
    private String m1068a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }

    /* renamed from: a */
    private C0988e.AbstractC0989a m1061a() {
        return new C0940h(this);
    }

    public void showLoading() {
        C1001a aVar = this.f920c;
        if (aVar != null) {
            aVar.mo12744b();
        }
    }

    public void dismissLoading() {
        C1001a aVar = this.f920c;
        if (aVar != null) {
            aVar.mo12745c();
            this.f920c = null;
        }
    }

    /* renamed from: a */
    private String m1067a(String str, C0978a aVar) {
        String a = aVar.mo12711a(str);
        if (a.contains("paymethod=\"expressGateway\"")) {
            return m1064a(aVar, a);
        }
        List<C0952a.C0953a> i = C0952a.m1149j().mo12683i();
        if (!C0952a.m1149j().f981a || i == null) {
            i = C0941i.f943a;
        }
        if (C0998n.m1377b(aVar, this.f919b, i)) {
            C0988e eVar = new C0988e(this.f919b, aVar, m1061a());
            C0986c.m1319b("mspl", "pay inner started: " + a);
            String a2 = eVar.mo12737a(a);
            C0986c.m1319b("mspl", "pay inner raw result: " + a2);
            eVar.mo12738a();
            if (TextUtils.equals(a2, "failed") || TextUtils.equals(a2, "scheme_failed")) {
                C0944a.m1106a(aVar, "biz", "LogBindCalledH5");
                return m1064a(aVar, a);
            } else if (TextUtils.isEmpty(a2)) {
                return C0942j.m1097c();
            } else {
                if (!a2.contains("{\"isLogin\":\"false\"}")) {
                    return a2;
                }
                C0944a.m1106a(aVar, "biz", "LogHkLoginByIntent");
                return m1065a(aVar, a, i, a2, this.f919b);
            }
        } else {
            C0944a.m1106a(aVar, "biz", "LogCalledH5");
            return m1064a(aVar, a);
        }
    }

    /* renamed from: a */
    private static String m1065a(C0978a aVar, String str, List<C0952a.C0953a> list, String str2, Activity activity) {
        C0998n.C0999a a = C0998n.m1357a(aVar, activity, list);
        if (a == null || a.mo12742a(aVar) || a.mo12741a() || !TextUtils.equals(a.f1082a.packageName, "hk.alipay.wallet")) {
            return str2;
        }
        C0986c.m1315a("mspl", "PayTask not_login");
        String valueOf = String.valueOf(str.hashCode());
        PayResultActivity.f912b.put(valueOf, new Object());
        Intent intent = new Intent(activity, PayResultActivity.class);
        intent.putExtra("orderSuffix", str);
        intent.putExtra("externalPkgName", activity.getPackageName());
        intent.putExtra("phonecashier.pay.hash", valueOf);
        C0978a.C0979a.m1273a(aVar, intent);
        activity.startActivity(intent);
        synchronized (PayResultActivity.f912b.get(valueOf)) {
            try {
                C0986c.m1315a("mspl", "PayTask wait");
                PayResultActivity.f912b.get(valueOf).wait();
            } catch (InterruptedException unused) {
                C0986c.m1315a("mspl", "PayTask interrupted");
                return C0942j.m1097c();
            }
        }
        String str3 = PayResultActivity.C0932a.f915b;
        C0986c.m1315a("mspl", "PayTask ret: " + str3);
        return str3;
    }

    /* renamed from: a */
    private String m1064a(C0978a aVar, String str) {
        String a;
        showLoading();
        EnumC0943k kVar = null;
        try {
            JSONObject c = new C0975f().mo12700a(aVar, this.f919b.getApplicationContext(), str).mo12693c();
            String optString = c.optString("end_code", null);
            List<C0977b> a2 = C0977b.m1252a(c.optJSONObject("form").optJSONObject("onload"));
            for (int i = 0; i < a2.size(); i++) {
                if (a2.get(i).mo12709b() == EnumC0976a.Update) {
                    C0977b.m1253a(a2.get(i));
                }
            }
            m1071a(aVar, c);
            dismissLoading();
            C0944a.m1105a(this.f919b, aVar, str, aVar.f1026p);
            for (int i2 = 0; i2 < a2.size(); i2++) {
                C0977b bVar = a2.get(i2);
                if (bVar.mo12709b() == EnumC0976a.WapPay) {
                    a = m1062a(aVar, bVar);
                } else if (bVar.mo12709b() == EnumC0976a.OpenWeb) {
                    a = m1063a(aVar, bVar, optString);
                }
                dismissLoading();
                C0944a.m1105a(this.f919b, aVar, str, aVar.f1026p);
                return a;
            }
        } catch (IOException e) {
            EnumC0943k b = EnumC0943k.m1100b(EnumC0943k.NETWORK_ERROR.mo12662a());
            C0944a.m1110a(aVar, "net", e);
            dismissLoading();
            C0944a.m1105a(this.f919b, aVar, str, aVar.f1026p);
            kVar = b;
        } catch (Throwable th) {
            dismissLoading();
            C0944a.m1105a(this.f919b, aVar, str, aVar.f1026p);
            throw th;
        }
        dismissLoading();
        C0944a.m1105a(this.f919b, aVar, str, aVar.f1026p);
        if (kVar == null) {
            kVar = EnumC0943k.m1100b(EnumC0943k.FAILED.mo12662a());
        }
        return C0942j.m1093a(kVar.mo12662a(), kVar.mo12665b(), "");
    }

    /* renamed from: a */
    private void m1071a(C0978a aVar, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString("client_key");
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                C0982b.m1285a(C0980b.m1275a().mo12715b()).mo12724a(optString, optString2);
            }
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "biz", "ParserTidClientKeyEx", th);
        }
    }

    /* renamed from: a */
    private String m1063a(C0978a aVar, C0977b bVar, String str) {
        boolean b;
        String a;
        String[] c = bVar.mo12710c();
        Intent intent = new Intent(this.f919b, H5PayActivity.class);
        try {
            JSONObject c2 = C0998n.m1380c(new String(C0957a.m1185a(c[2])));
            intent.putExtra("url", c[0]);
            intent.putExtra(ConstantUtils.WEB_VIEW_TITLE, c[1]);
            intent.putExtra(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v2");
            intent.putExtra("method", c2.optString("method", "POST"));
            C0942j.m1095a(false);
            C0942j.m1094a((String) null);
            C0978a.C0979a.m1273a(aVar, intent);
            this.f919b.startActivity(intent);
            synchronized (f916a) {
                try {
                    f916a.wait();
                    b = C0942j.m1096b();
                    a = C0942j.m1092a();
                    C0942j.m1095a(false);
                    C0942j.m1094a((String) null);
                } catch (InterruptedException e) {
                    C0986c.m1317a(e);
                    return C0942j.m1097c();
                }
            }
            String str2 = "";
            if (b) {
                try {
                    List<C0977b> a2 = C0977b.m1252a(C0998n.m1380c(new String(C0957a.m1185a(a))));
                    int i = 0;
                    while (true) {
                        if (i >= a2.size()) {
                            break;
                        }
                        C0977b bVar2 = a2.get(i);
                        if (bVar2.mo12709b() == EnumC0976a.SetResult) {
                            String[] c3 = bVar2.mo12710c();
                            str2 = C0942j.m1093a(Integer.valueOf(c3[1]).intValue(), c3[0], C0998n.m1374b(aVar, c3[2]));
                            break;
                        }
                        i++;
                    }
                } catch (Throwable th) {
                    C0986c.m1317a(th);
                    C0944a.m1109a(aVar, "biz", "H5PayDataAnalysisError", th, a);
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            try {
                return C0942j.m1093a(Integer.valueOf(str).intValue(), "", "");
            } catch (Throwable th2) {
                C0944a.m1109a(aVar, "biz", "H5PayDataAnalysisError", th2, "endCode: " + str);
                return C0942j.m1093a(CodeState.CODES.CODE_PACKAGE_ERROR, "", "");
            }
        } catch (Throwable th3) {
            C0986c.m1317a(th3);
            C0944a.m1109a(aVar, "biz", "H5PayDataAnalysisError", th3, Arrays.toString(c));
            return C0942j.m1097c();
        }
    }

    /* renamed from: a */
    private String m1062a(C0978a aVar, C0977b bVar) {
        String[] c = bVar.mo12710c();
        Intent intent = new Intent(this.f919b, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        if (c.length == 2) {
            bundle.putString("cookie", c[1]);
        }
        intent.putExtras(bundle);
        C0978a.C0979a.m1273a(aVar, intent);
        this.f919b.startActivity(intent);
        synchronized (f916a) {
            try {
                f916a.wait();
            } catch (InterruptedException e) {
                C0986c.m1317a(e);
                return C0942j.m1097c();
            }
        }
        String a = C0942j.m1092a();
        if (TextUtils.isEmpty(a)) {
            return C0942j.m1097c();
        }
        return a;
    }

    /* renamed from: b */
    private static boolean m1073b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f918j < 3000) {
            return true;
        }
        f918j = elapsedRealtime;
        return false;
    }
}
