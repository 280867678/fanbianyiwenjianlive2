package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p113a.C1636c;
import com.alipay.sdk.p115b.C1658a;
import com.alipay.sdk.p119f.p120a.C1680f;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.p122h.C1690c;
import com.alipay.sdk.protocol.C1693b;
import com.alipay.sdk.protocol.EnumC1692a;
import com.alipay.sdk.util.C1694a;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1700f;
import com.alipay.sdk.util.C1705g;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.util.C1710l;
import com.alipay.sdk.widget.C1713a;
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
    static final Object f11187a = C1700f.class;

    /* renamed from: i */
    private static long f11188i = 0;

    /* renamed from: j */
    private static final long f11189j = 3000;

    /* renamed from: k */
    private static long f11190k = -1;

    /* renamed from: b */
    private Activity f11191b;

    /* renamed from: c */
    private C1713a f11192c;

    /* renamed from: d */
    private final String f11193d = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: e */
    private final String f11194e = "mclient.alipay.com/service/rest.htm";

    /* renamed from: f */
    private final String f11195f = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: g */
    private final String f11196g = "mclient.alipay.com/cashier/mobilepay.htm";

    /* renamed from: h */
    private Map<String, C1646a> f11197h = new HashMap();

    public String getVersion() {
        return "15.7.7";
    }

    public PayTask(Activity activity) {
        this.f11191b = activity;
        C1687b.m32612a().m32611a(this.f11191b);
        this.f11192c = new C1713a(activity, C1713a.f11561b);
    }

    public synchronized String pay(String str, boolean z) {
        return m32808a(new C1685a(this.f11191b, str, "pay"), str, z);
    }

    /* renamed from: a */
    private synchronized String m32808a(C1685a aVar, String str, boolean z) {
        if (m32801b()) {
            C1648a.m32786a(aVar, C1654b.f11265b, "RepPay", "");
            return C1655b.m32741d();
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
            C1647a.m32791a(substring.replaceAll("\"", "").toLowerCase(Locale.getDefault()).replaceAll("alipay", ""));
        } else {
            C1647a.m32791a("");
        }
        if (str.contains(C1634a.f11113t)) {
            C1634a.f11114u = true;
        }
        if (C1634a.f11114u) {
            if (str.startsWith(C1634a.f11115v)) {
                str = str.substring(str.indexOf(C1634a.f11115v) + 53);
            } else if (str.startsWith(C1634a.f11116w)) {
                str = str.substring(str.indexOf(C1634a.f11116w) + 52);
            }
        }
        C1699e.m32532b(C1634a.f11117x, "pay prepared: " + str);
        String a = m32806a(str, aVar);
        C1699e.m32532b(C1634a.f11117x, "pay raw result: " + a);
        C1705g.m32510a(aVar, this.f11191b.getApplicationContext(), a);
        C1648a.m32781b(aVar, C1654b.f11265b, C1654b.f11233P, "" + SystemClock.elapsedRealtime());
        C1648a.m32781b(aVar, C1654b.f11265b, C1654b.f11234Q, C1708j.m32497a(a, C1708j.f11546a) + "|" + C1708j.m32497a(a, C1708j.f11547b));
        if (!C1658a.m32711p().m32713n()) {
            C1658a.m32711p().m32730a(aVar, this.f11191b.getApplicationContext());
        }
        dismissLoading();
        C1648a.m32782b(this.f11191b.getApplicationContext(), aVar, str, aVar.f11453q);
        C1699e.m32532b(C1634a.f11117x, "pay returning: " + a);
        return a;
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        C1685a aVar;
        aVar = new C1685a(this.f11191b, str, "payV2");
        return C1708j.m32499a(aVar, m32808a(aVar, str, z));
    }

    public synchronized String fetchTradeToken() {
        return C1705g.m32511a(new C1685a(this.f11191b, "", "fetchTradeToken"), this.f11191b.getApplicationContext());
    }

    public synchronized boolean payInterceptorWithUrl(String str, final boolean z, final H5PayCallback h5PayCallback) {
        final String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            C1699e.m32532b(C1634a.f11117x, "intercepted: " + fetchOrderInfoFromH5PayUrl);
            new Thread(new Runnable() { // from class: com.alipay.sdk.app.PayTask.1
                @Override // java.lang.Runnable
                public void run() {
                    C1694a h5Pay = PayTask.this.h5Pay(new C1685a(PayTask.this.f11191b, fetchOrderInfoFromH5PayUrl, "payInterceptorWithUrl"), fetchOrderInfoFromH5PayUrl, z);
                    C1699e.m32532b(C1634a.f11117x, "inc finished: " + h5Pay.m32551b());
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
                        String a = C1710l.m32477a("<request_token>", "</request_token>", C1710l.m32469b(trim2).get("req_data"));
                        C1685a aVar = new C1685a(this.f11191b, "", "");
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + a + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar.m32628a("sc", "h5tonative") + "\"";
                    }
                }
                if (trim.startsWith("https://mclient.alipay.com/service/rest.htm") || trim.startsWith("http://mclient.alipay.com/service/rest.htm")) {
                    String trim3 = trim.replaceFirst("(http|https)://mclient.alipay.com/service/rest.htm\\?", "").trim();
                    if (!TextUtils.isEmpty(trim3)) {
                        String a2 = C1710l.m32477a("<request_token>", "</request_token>", C1710l.m32469b(trim3).get("req_data"));
                        C1685a aVar2 = new C1685a(this.f11191b, "", "");
                        return "_input_charset=\"utf-8\"&ordertoken=\"" + a2 + "\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"" + aVar2.m32628a("sc", "h5tonative") + "\"";
                    }
                }
                if ((trim.startsWith("https://mclient.alipay.com/home/exterfaceAssign.htm") || trim.startsWith("http://mclient.alipay.com/home/exterfaceAssign.htm")) && ((trim.contains("alipay.wap.create.direct.pay.by.user") || trim.contains("create_forex_trade_wap")) && !TextUtils.isEmpty(trim.replaceFirst("(http|https)://mclient.alipay.com/home/exterfaceAssign.htm\\?", "").trim()))) {
                    C1685a aVar3 = new C1685a(this.f11191b, "", "");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str);
                    jSONObject.put("bizcontext", aVar3.m32628a("sc", "h5tonative"));
                    return "new_external_info==" + jSONObject.toString();
                }
                if (Pattern.compile("^(http|https)://(maliprod\\.alipay\\.com/w/trade_pay\\.do.?|mali\\.alipay\\.com/w/trade_pay\\.do.?|mclient\\.alipay\\.com/w/trade_pay\\.do.?)").matcher(str).find()) {
                    String a3 = C1710l.m32477a("?", "", str);
                    if (!TextUtils.isEmpty(a3)) {
                        Map<String, String> b = C1710l.m32469b(a3);
                        StringBuilder sb = new StringBuilder();
                        if (m32803a(false, true, C1654b.f11262ar, sb, b, C1654b.f11262ar, "alipay_trade_no")) {
                            m32803a(true, false, "pay_phase_id", sb, b, "payPhaseId", "pay_phase_id", "out_relation_id");
                            sb.append("&biz_sub_type=\"TRADE\"");
                            sb.append("&biz_type=\"trade\"");
                            String str2 = b.get("app_name");
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(b.get("cid"))) {
                                str2 = "ali1688";
                            } else if (TextUtils.isEmpty(str2) && (!TextUtils.isEmpty(b.get("sid")) || !TextUtils.isEmpty(b.get("s_id")))) {
                                str2 = "tb";
                            }
                            sb.append("&app_name=\"" + str2 + "\"");
                            if (!m32803a(true, true, "extern_token", sb, b, "extern_token", "cid", "sid", "s_id")) {
                                return "";
                            }
                            m32803a(true, false, "appenv", sb, b, "appenv");
                            sb.append("&pay_channel_id=\"alipay_sdk\"");
                            C1646a aVar4 = new C1646a();
                            aVar4.m32799a(b.get("return_url"));
                            aVar4.m32795c(b.get("show_url"));
                            aVar4.m32797b(b.get("pay_order_id"));
                            C1685a aVar5 = new C1685a(this.f11191b, "", "");
                            String str3 = sb.toString() + "&bizcontext=\"" + aVar5.m32628a("sc", "h5tonative") + "\"";
                            this.f11197h.put(str3, aVar4);
                            return str3;
                        }
                    }
                }
                if (!trim.startsWith("https://mclient.alipay.com/cashier/mobilepay.htm") && !trim.startsWith("http://mclient.alipay.com/cashier/mobilepay.htm") && (!EnvUtils.m32830b() || !trim.contains("mobileclientgw.alipaydev.com/cashier/mobilepay.htm"))) {
                    if (C1658a.m32711p().m32723d() && Pattern.compile("^https?://(maliprod\\.alipay\\.com|mali\\.alipay\\.com)/batch_payment\\.do\\?").matcher(trim).find()) {
                        Uri parse = Uri.parse(trim);
                        String queryParameter = parse.getQueryParameter("return_url");
                        String queryParameter2 = parse.getQueryParameter("show_url");
                        String queryParameter3 = parse.getQueryParameter("pay_order_id");
                        String a4 = m32802a(parse.getQueryParameter("trade_nos"), parse.getQueryParameter("alipay_trade_no"));
                        String a5 = m32802a(parse.getQueryParameter("payPhaseId"), parse.getQueryParameter("pay_phase_id"), parse.getQueryParameter("out_relation_id"));
                        String[] strArr = new String[4];
                        strArr[0] = parse.getQueryParameter("app_name");
                        strArr[1] = !TextUtils.isEmpty(parse.getQueryParameter("cid")) ? "ali1688" : "";
                        strArr[2] = !TextUtils.isEmpty(parse.getQueryParameter("sid")) ? "tb" : "";
                        strArr[3] = !TextUtils.isEmpty(parse.getQueryParameter("s_id")) ? "tb" : "";
                        String a6 = m32802a(strArr);
                        String a7 = m32802a(parse.getQueryParameter("extern_token"), parse.getQueryParameter("cid"), parse.getQueryParameter("sid"), parse.getQueryParameter("s_id"));
                        String a8 = m32802a(parse.getQueryParameter("appenv"));
                        if (!TextUtils.isEmpty(a4) && !TextUtils.isEmpty(a6) && !TextUtils.isEmpty(a7)) {
                            String format = String.format("trade_no=\"%s\"&pay_phase_id=\"%s\"&biz_type=\"trade\"&biz_sub_type=\"TRADE\"&app_name=\"%s\"&extern_token=\"%s\"&appenv=\"%s\"&pay_channel_id=\"alipay_sdk\"&bizcontext=\"%s\"", a4, a5, a6, a7, a8, new C1685a(this.f11191b, "", "").m32628a("sc", "h5tonative"));
                            C1646a aVar6 = new C1646a();
                            aVar6.m32799a(queryParameter);
                            aVar6.m32795c(queryParameter2);
                            aVar6.m32797b(queryParameter3);
                            aVar6.m32793d(a4);
                            this.f11197h.put(format, aVar6);
                            return format;
                        }
                    }
                }
                String a9 = new C1685a(this.f11191b, "", "").m32628a("sc", "h5tonative");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", trim);
                jSONObject2.put("bizcontext", a9);
                return String.format("new_external_info==%s", jSONObject2.toString());
            }
        } catch (Throwable th) {
            C1699e.m32533a(th);
        }
        return "";
    }

    /* renamed from: a */
    private static final String m32802a(String... strArr) {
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
                C1687b.m32612a().m32611a(context);
                long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
                if (elapsedRealtime - f11188i < C1658a.m32711p().m32721f()) {
                    return false;
                }
                f11188i = elapsedRealtime;
                C1658a.m32711p().m32730a(C1685a.m32631a(), context.getApplicationContext());
                return true;
            } catch (Exception e) {
                C1699e.m32533a(e);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.PayTask$a */
    /* loaded from: classes.dex */
    public class C1646a {

        /* renamed from: b */
        private String f11204b;

        /* renamed from: c */
        private String f11205c;

        /* renamed from: d */
        private String f11206d;

        /* renamed from: e */
        private String f11207e;

        private C1646a() {
            this.f11204b = "";
            this.f11205c = "";
            this.f11206d = "";
            this.f11207e = "";
        }

        /* renamed from: a */
        public String m32800a() {
            return this.f11204b;
        }

        /* renamed from: a */
        public void m32799a(String str) {
            this.f11204b = str;
        }

        /* renamed from: b */
        public String m32798b() {
            return this.f11206d;
        }

        /* renamed from: b */
        public void m32797b(String str) {
            this.f11206d = str;
        }

        /* renamed from: c */
        public String m32796c() {
            return this.f11205c;
        }

        /* renamed from: c */
        public void m32795c(String str) {
            this.f11205c = str;
        }

        /* renamed from: d */
        public String m32794d() {
            return this.f11207e;
        }

        /* renamed from: d */
        public void m32793d(String str) {
            this.f11207e = str;
        }
    }

    /* renamed from: a */
    private boolean m32803a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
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
            sb.append(C1685a.f11438b);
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

    public synchronized C1694a h5Pay(C1685a aVar, String str, boolean z) {
        C1694a aVar2;
        aVar2 = new C1694a();
        String[] split = m32808a(aVar, str, z).split(C1705g.f11536b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            int indexOf = str2.indexOf("={");
            if (indexOf >= 0) {
                String substring = str2.substring(0, indexOf);
                hashMap.put(substring, m32805a(str2, substring));
            }
        }
        if (hashMap.containsKey(C1708j.f11546a)) {
            aVar2.m32550b(hashMap.get(C1708j.f11546a));
        }
        aVar2.m32552a(m32804a(str, hashMap));
        if (TextUtils.isEmpty(aVar2.m32553a())) {
            C1648a.m32786a(aVar, C1654b.f11265b, C1654b.f11252ah, "");
        }
        return aVar2;
    }

    /* renamed from: a */
    private String m32804a(String str, Map<String, String> map) throws UnsupportedEncodingException {
        boolean equals = "9000".equals(map.get(C1708j.f11546a));
        String str2 = map.get(C1708j.f11548c);
        C1646a remove = this.f11197h.remove(str);
        String[] strArr = new String[2];
        strArr[0] = remove != null ? remove.m32798b() : "";
        strArr[1] = remove != null ? remove.m32794d() : "";
        m32802a(strArr);
        if (map.containsKey("callBackUrl")) {
            return map.get("callBackUrl");
        }
        if (str2.length() > 15) {
            String a = m32802a(C1710l.m32477a("&callBackUrl=\"", "\"", str2), C1710l.m32477a("&call_back_url=\"", "\"", str2), C1710l.m32477a(C1634a.f11111r, "\"", str2), URLDecoder.decode(C1710l.m32477a(C1634a.f11112s, C1685a.f11438b, str2), "utf-8"), URLDecoder.decode(C1710l.m32477a("&callBackUrl=", C1685a.f11438b, str2), "utf-8"), C1710l.m32477a("call_back_url=\"", "\"", str2));
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
        }
        if (remove != null) {
            String a2 = equals ? remove.m32800a() : remove.m32796c();
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
        }
        return remove != null ? C1658a.m32711p().m32722e() : "";
    }

    /* renamed from: a */
    private String m32805a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C1705g.f11538d));
    }

    /* renamed from: a */
    private C1700f.AbstractC1704c m32814a() {
        return new C1700f.AbstractC1704c() { // from class: com.alipay.sdk.app.PayTask.2
            @Override // com.alipay.sdk.util.C1700f.AbstractC1704c
            /* renamed from: a */
            public void mo32513a() {
            }

            @Override // com.alipay.sdk.util.C1700f.AbstractC1704c
            /* renamed from: b */
            public void mo32512b() {
                PayTask.this.dismissLoading();
            }
        };
    }

    public void showLoading() {
        C1713a aVar = this.f11192c;
        if (aVar != null) {
            aVar.m32445b();
        }
    }

    public void dismissLoading() {
        C1713a aVar = this.f11192c;
        if (aVar != null) {
            aVar.m32443c();
            this.f11192c = null;
        }
    }

    /* renamed from: a */
    private String m32806a(String str, C1685a aVar) {
        String a = aVar.m32629a(str);
        if (a.contains("paymethod=\"expressGateway\"")) {
            return m32810a(aVar, a);
        }
        List<C1658a.C1660a> o = C1658a.m32711p().m32712o();
        if (!C1658a.m32711p().f11370a || o == null) {
            o = C1647a.f11208a;
        }
        if (C1710l.m32471b(aVar, this.f11191b, o)) {
            C1700f fVar = new C1700f(this.f11191b, aVar, m32814a());
            C1699e.m32532b(C1634a.f11117x, "pay inner started: " + a);
            String a2 = fVar.m32522a(a);
            C1699e.m32532b(C1634a.f11117x, "pay inner raw result: " + a2);
            fVar.m32527a();
            if (TextUtils.equals(a2, C1700f.f11522a) || TextUtils.equals(a2, C1700f.f11523b)) {
                C1648a.m32787a(aVar, C1654b.f11265b, C1654b.f11247ac);
                return m32810a(aVar, a);
            } else if (TextUtils.isEmpty(a2)) {
                return C1655b.m32742c();
            } else {
                if (!a2.contains(PayResultActivity.f11175a)) {
                    return a2;
                }
                C1648a.m32787a(aVar, C1654b.f11265b, C1654b.f11249ae);
                return m32809a(aVar, a, o, a2, this.f11191b);
            }
        } else {
            C1648a.m32787a(aVar, C1654b.f11265b, C1654b.f11248ad);
            return m32810a(aVar, a);
        }
    }

    /* renamed from: a */
    private static String m32809a(C1685a aVar, String str, List<C1658a.C1660a> list, String str2, Activity activity) {
        C1710l.C1712a a = C1710l.m32483a(aVar, activity, list);
        if (a == null || a.m32451a(aVar) || a.m32452a() || !TextUtils.equals(a.f11557a.packageName, PayResultActivity.f11177c)) {
            return str2;
        }
        C1699e.m32535a(C1634a.f11117x, "PayTask not_login");
        String valueOf = String.valueOf(str.hashCode());
        PayResultActivity.f11176b.put(valueOf, new Object());
        Intent intent = new Intent(activity, PayResultActivity.class);
        intent.putExtra(PayResultActivity.f11179e, str);
        intent.putExtra(PayResultActivity.f11180f, activity.getPackageName());
        intent.putExtra(PayResultActivity.f11178d, valueOf);
        C1685a.C1686a.m32615a(aVar, intent);
        activity.startActivity(intent);
        synchronized (PayResultActivity.f11176b.get(valueOf)) {
            try {
                C1699e.m32535a(C1634a.f11117x, "PayTask wait");
                PayResultActivity.f11176b.get(valueOf).wait();
            } catch (InterruptedException unused) {
                C1699e.m32535a(C1634a.f11117x, "PayTask interrupted");
                return C1655b.m32742c();
            }
        }
        String str3 = PayResultActivity.C1643a.f11186b;
        C1699e.m32535a(C1634a.f11117x, "PayTask ret: " + str3);
        return str3;
    }

    /* renamed from: a */
    private String m32810a(C1685a aVar, String str) {
        showLoading();
        EnumC1656c cVar = null;
        try {
            try {
                JSONObject c = new C1680f().mo32641a(aVar, this.f11191b.getApplicationContext(), str).m32656c();
                String optString = c.optString("end_code", null);
                List<C1693b> a = C1693b.m32557a(c.optJSONObject(C1636c.f11131c).optJSONObject(C1636c.f11132d));
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).m32556b() == EnumC1692a.Update) {
                        C1693b.m32559a(a.get(i));
                    }
                }
                m32807a(aVar, c);
                dismissLoading();
                C1648a.m32788a(this.f11191b, aVar, str, aVar.f11453q);
                for (int i2 = 0; i2 < a.size(); i2++) {
                    C1693b bVar = a.get(i2);
                    if (bVar.m32556b() == EnumC1692a.WapPay) {
                        String a2 = m32812a(aVar, bVar);
                        dismissLoading();
                        C1648a.m32788a(this.f11191b, aVar, str, aVar.f11453q);
                        return a2;
                    } else if (bVar.m32556b() == EnumC1692a.OpenWeb) {
                        String a3 = m32811a(aVar, bVar, optString);
                        dismissLoading();
                        C1648a.m32788a(this.f11191b, aVar, str, aVar.f11453q);
                        return a3;
                    }
                }
            } catch (IOException e) {
                cVar = EnumC1656c.m32735b(EnumC1656c.NETWORK_ERROR.m32739a());
                C1648a.m32783a(aVar, C1654b.f11244a, e);
                dismissLoading();
                C1648a.m32788a(this.f11191b, aVar, str, aVar.f11453q);
            } catch (Throwable th) {
                C1699e.m32533a(th);
                C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11285v, th);
            }
            dismissLoading();
            C1648a.m32788a(this.f11191b, aVar, str, aVar.f11453q);
            if (cVar == null) {
                cVar = EnumC1656c.m32735b(EnumC1656c.FAILED.m32739a());
            }
            return C1655b.m32746a(cVar.m32739a(), cVar.m32736b(), "");
        } catch (Throwable th2) {
            dismissLoading();
            C1648a.m32788a(this.f11191b, aVar, str, aVar.f11453q);
            throw th2;
        }
    }

    /* renamed from: a */
    private void m32807a(C1685a aVar, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("tid");
            String optString2 = jSONObject.optString(C1690c.f11473d);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                C1690c.m32588a(C1687b.m32612a().m32610b()).m32587a(optString, optString2);
            }
        } catch (Throwable th) {
            C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11227J, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0091, code lost:
        r0 = r6.m32554c();
        r11 = com.alipay.sdk.app.C1655b.m32746a(java.lang.Integer.valueOf(r0[1]).intValue(), r0[0], com.alipay.sdk.util.C1710l.m32470b(r10, r0[2]));
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m32811a(com.alipay.sdk.p121g.C1685a r10, com.alipay.sdk.protocol.C1693b r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.m32811a(com.alipay.sdk.g.a, com.alipay.sdk.protocol.b, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private String m32812a(C1685a aVar, C1693b bVar) {
        String[] c = bVar.m32554c();
        Intent intent = new Intent(this.f11191b, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        if (c.length == 2) {
            bundle.putString(SerializableCookie.COOKIE, c[1]);
        }
        intent.putExtras(bundle);
        C1685a.C1686a.m32615a(aVar, intent);
        this.f11191b.startActivity(intent);
        synchronized (f11187a) {
            try {
                f11187a.wait();
            } catch (InterruptedException e) {
                C1699e.m32533a(e);
                return C1655b.m32742c();
            }
        }
        String a = C1655b.m32747a();
        return TextUtils.isEmpty(a) ? C1655b.m32742c() : a;
    }

    /* renamed from: b */
    private static boolean m32801b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f11190k < f11189j) {
            return true;
        }
        f11190k = elapsedRealtime;
        return false;
    }
}
