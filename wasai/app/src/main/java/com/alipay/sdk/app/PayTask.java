package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.app.p200a.C1869a;
import com.alipay.sdk.p202c.C1893a;
import com.alipay.sdk.p202c.C1895c;
import com.alipay.sdk.p205f.p206a.C1908d;
import com.alipay.sdk.p207g.C1914b;
import com.alipay.sdk.p207g.EnumC1913a;
import com.alipay.sdk.p208h.C1916b;
import com.alipay.sdk.p209i.C1917a;
import com.alipay.sdk.p209i.C1918b;
import com.alipay.sdk.p210j.C1919a;
import com.alipay.sdk.p210j.C1920b;
import com.alipay.sdk.p210j.C1923e;
import com.alipay.sdk.p210j.C1927h;
import com.alipay.sdk.p210j.C1928i;
import com.alipay.sdk.p210j.C1930k;
import com.alipay.sdk.p211k.C1934a;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.open.SocialConstants;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class PayTask {

    /* renamed from: a */
    static final Object f8174a = C1923e.class;

    /* renamed from: h */
    private static long f8175h = -1;

    /* renamed from: b */
    private Activity f8176b;

    /* renamed from: c */
    private C1934a f8177c;

    /* renamed from: d */
    private String f8178d = "wappaygw.alipay.com/service/rest.htm";

    /* renamed from: e */
    private String f8179e = "mclient.alipay.com/service/rest.htm";

    /* renamed from: f */
    private String f8180f = "mclient.alipay.com/home/exterfaceAssign.htm";

    /* renamed from: g */
    private Map<String, C1866a> f8181g = new HashMap();

    public String getVersion() {
        return "15.5.5";
    }

    public PayTask(Activity activity) {
        this.f8176b = activity;
        C1916b a = C1916b.m16403a();
        Activity activity2 = this.f8176b;
        C1895c.m16454a();
        a.m16402a(activity2);
        C1869a.m16489a(activity);
        this.f8177c = new C1934a(activity, "去支付宝付款");
    }

    public synchronized Map<String, String> payV2(String str, boolean z) {
        return C1928i.m16368a(pay(str, z));
    }

    public synchronized String fetchTradeToken() {
        return C1927h.m16369b(this.f8176b.getApplicationContext(), "pref_trade_token", "");
    }

    public synchronized boolean payInterceptorWithUrl(String str, boolean z, H5PayCallback h5PayCallback) {
        String fetchOrderInfoFromH5PayUrl;
        fetchOrderInfoFromH5PayUrl = fetchOrderInfoFromH5PayUrl(str);
        if (!TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl)) {
            new Thread(new RunnableC1878h(this, fetchOrderInfoFromH5PayUrl, z, h5PayCallback)).start();
        }
        return !TextUtils.isEmpty(fetchOrderInfoFromH5PayUrl);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:72:0x0333
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public synchronized java.lang.String fetchOrderInfoFromH5PayUrl(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 827
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.fetchOrderInfoFromH5PayUrl(java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.app.PayTask$a */
    /* loaded from: classes.dex */
    public class C1866a {

        /* renamed from: a */
        String f8182a;

        /* renamed from: b */
        String f8183b;

        private C1866a() {
            this.f8182a = "";
            this.f8183b = "";
        }

        /* synthetic */ C1866a(PayTask payTask, byte b) {
            this();
        }
    }

    /* renamed from: a */
    private static boolean m16492a(boolean z, boolean z2, String str, StringBuilder sb, Map<String, String> map, String... strArr) {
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
            sb.append(ContainerUtils.FIELD_DELIMITER);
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

    public synchronized C1919a h5Pay(String str, boolean z) {
        C1919a aVar = new C1919a();
        try {
            str.trim();
            String[] split = pay(str, z).split(";");
            HashMap hashMap = new HashMap();
            for (String str2 : split) {
                String substring = str2.substring(0, str2.indexOf("={"));
                String str3 = substring + "={";
                hashMap.put(substring, str2.substring(str2.indexOf(str3) + str3.length(), str2.lastIndexOf("}")));
            }
            if (hashMap.containsKey("resultStatus")) {
                aVar.m16389b((String) hashMap.get("resultStatus"));
            }
            if (hashMap.containsKey("callBackUrl")) {
                aVar.m16390a((String) hashMap.get("callBackUrl"));
            } else if (hashMap.containsKey("result")) {
                String str4 = (String) hashMap.get("result");
                if (str4.length() > 15) {
                    C1866a aVar2 = this.f8181g.get(str);
                    if (aVar2 != null) {
                        if (TextUtils.isEmpty(aVar2.f8183b)) {
                            aVar.m16390a(aVar2.f8182a);
                        } else {
                            aVar.m16390a(C1893a.m16455b().f8255b.replace("$OrderId$", aVar2.f8183b));
                        }
                        this.f8181g.remove(str);
                        return aVar;
                    }
                    String a = C1930k.m16358a("&callBackUrl=\"", "\"", str4);
                    if (TextUtils.isEmpty(a)) {
                        a = C1930k.m16358a("&call_back_url=\"", "\"", str4);
                        if (TextUtils.isEmpty(a)) {
                            a = C1930k.m16358a("&return_url=\"", "\"", str4);
                            if (TextUtils.isEmpty(a)) {
                                a = URLDecoder.decode(C1930k.m16358a("&return_url=", ContainerUtils.FIELD_DELIMITER, str4), "utf-8");
                                if (TextUtils.isEmpty(a)) {
                                    a = URLDecoder.decode(C1930k.m16358a("&callBackUrl=", ContainerUtils.FIELD_DELIMITER, str4), "utf-8");
                                }
                            }
                        }
                    }
                    if (TextUtils.isEmpty(a) && !TextUtils.isEmpty(str4) && str4.contains("call_back_url")) {
                        a = C1930k.m16352b("call_back_url=\"", "\"", str4);
                    }
                    if (TextUtils.isEmpty(a)) {
                        a = C1893a.m16455b().f8255b;
                    }
                    aVar.m16390a(a);
                } else {
                    C1866a aVar3 = this.f8181g.get(str);
                    if (aVar3 != null) {
                        aVar.m16390a(aVar3.f8182a);
                        this.f8181g.remove(str);
                        return aVar;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return aVar;
    }

    /* renamed from: a */
    private void m16496a() {
        C1934a aVar = this.f8177c;
        if (aVar != null) {
            aVar.m16337a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m16491b() {
        C1934a aVar = this.f8177c;
        if (aVar != null) {
            aVar.m16334b();
            this.f8177c = null;
        }
    }

    /* renamed from: a */
    private String m16493a(String str) {
        EnumC1881k kVar;
        m16496a();
        try {
            try {
                List<C1914b> a = C1914b.m16411a(new C1908d().mo16426a(this.f8176b.getApplicationContext(), str).m16428a().optJSONObject("form").optJSONObject("onload"));
                for (int i = 0; i < a.size(); i++) {
                    if (a.get(i).f8286a == EnumC1913a.Update) {
                        String[] strArr = a.get(i).f8287b;
                        if (strArr.length == 3 && TextUtils.equals("tid", strArr[0])) {
                            Context context = C1916b.m16403a().f8293a;
                            C1918b a2 = C1918b.m16391a();
                            if (!TextUtils.isEmpty(strArr[1]) && !TextUtils.isEmpty(strArr[2])) {
                                a2.f8296a = strArr[1];
                                a2.f8297b = strArr[2];
                                C1917a aVar = new C1917a(context);
                                try {
                                    aVar.m16394a(C1920b.m16387a(context).m16388a(), C1920b.m16387a(context).m16385b(), a2.f8296a, a2.f8297b);
                                } catch (Exception unused) {
                                } catch (Throwable th) {
                                    aVar.close();
                                    throw th;
                                }
                                aVar.close();
                            }
                        }
                    }
                }
                m16491b();
                for (int i2 = 0; i2 < a.size(); i2++) {
                    if (a.get(i2).f8286a == EnumC1913a.WapPay) {
                        return m16494a(a.get(i2));
                    }
                }
                m16491b();
                kVar = null;
            } catch (IOException e) {
                EnumC1881k a3 = EnumC1881k.m16472a(EnumC1881k.NETWORK_ERROR.f8228h);
                C1869a.m16485a("net", e);
                m16491b();
                kVar = a3;
            }
            if (kVar == null) {
                kVar = EnumC1881k.m16472a(EnumC1881k.FAILED.f8228h);
            }
            return C1880j.m16473a(kVar.f8228h, kVar.f8229i, "");
        } finally {
            m16491b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb A[Catch: Throwable -> 0x013d, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0011, B:8:0x0018, B:12:0x002e, B:13:0x0031, B:15:0x0039, B:16:0x003b, B:18:0x003f, B:20:0x0047, B:21:0x0054, B:23:0x005c, B:62:0x0145, B:63:0x015b, B:24:0x0068, B:26:0x007c, B:28:0x0084, B:30:0x009e, B:32:0x00a4, B:33:0x00a9, B:34:0x00ad, B:35:0x00b3, B:38:0x00bb, B:39:0x00c3, B:41:0x00c6, B:43:0x00d0, B:45:0x00da, B:46:0x00f0, B:48:0x00f3, B:50:0x00fd, B:52:0x0107, B:53:0x0117, B:55:0x0121, B:56:0x012a, B:57:0x012d, B:59:0x0131, B:61:0x0137), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0137 A[Catch: Throwable -> 0x013d, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0011, B:8:0x0018, B:12:0x002e, B:13:0x0031, B:15:0x0039, B:16:0x003b, B:18:0x003f, B:20:0x0047, B:21:0x0054, B:23:0x005c, B:62:0x0145, B:63:0x015b, B:24:0x0068, B:26:0x007c, B:28:0x0084, B:30:0x009e, B:32:0x00a4, B:33:0x00a9, B:34:0x00ad, B:35:0x00b3, B:38:0x00bb, B:39:0x00c3, B:41:0x00c6, B:43:0x00d0, B:45:0x00da, B:46:0x00f0, B:48:0x00f3, B:50:0x00fd, B:52:0x0107, B:53:0x0117, B:55:0x0121, B:56:0x012a, B:57:0x012d, B:59:0x0131, B:61:0x0137), top: B:68:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.lang.String pay(java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.PayTask.pay(java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: a */
    private String m16494a(C1914b bVar) {
        String[] strArr = bVar.f8287b;
        Intent intent = new Intent(this.f8176b, H5PayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(SocialConstants.PARAM_URL, strArr[0]);
        if (strArr.length == 2) {
            bundle.putString("cookie", strArr[1]);
        }
        intent.putExtras(bundle);
        this.f8176b.startActivity(intent);
        synchronized (f8174a) {
            try {
                f8174a.wait();
            } catch (InterruptedException unused) {
                return C1880j.m16474a();
            }
        }
        String str = C1880j.f8219a;
        return TextUtils.isEmpty(str) ? C1880j.m16474a() : str;
    }
}
