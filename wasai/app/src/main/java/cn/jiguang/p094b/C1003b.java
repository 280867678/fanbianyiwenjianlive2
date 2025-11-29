package cn.jiguang.p094b;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1099b;
import cn.jiguang.p108bn.C1130a;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p135y.C1289h;
import cn.jiguang.p136z.C1290a;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import com.huawei.hms.aaid.HmsInstanceId;
import com.tencent.qcloud.core.http.HttpConstants;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.json.JSONObject;

/* renamed from: cn.jiguang.b.b */
/* loaded from: classes.dex */
public class C1003b {

    /* renamed from: a */
    public static String f5508a = null;

    /* renamed from: b */
    private static boolean f5509b = false;

    /* renamed from: c */
    private static final String f5510c = C1290a.m18826b(new byte[]{88, 8, 73, 72, 109, 123, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 64, 118, 122, 76, 87, SocksProxyConstants.V4_REPLY_REQUEST_FAILED_ID_NOT_CONFIRMED, 0, 97, 74});

    /* renamed from: d */
    private static final String f5511d = C1290a.m18826b(new byte[]{67, 100, 100, 125, 66, 78, 118, 116, 100, 79, 80, 94, 41, 100, 66, 111});

    /* renamed from: a */
    public static void m20529a(final Context context) {
        C1146d.m19769a("FUTURE_TASK", new AbstractRunnableC1142b() { // from class: cn.jiguang.b.b.1
            @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
            /* renamed from: a */
            public void mo19294a() {
                if (!C1003b.f5509b) {
                    synchronized (C1003b.class) {
                        if (!C1003b.f5509b) {
                            boolean unused = C1003b.f5509b = true;
                            C1003b.m20525c(context);
                            boolean unused2 = C1003b.f5509b = false;
                        }
                    }
                }
            }
        });
    }

    /* renamed from: b */
    private static String m20527b() {
        C1037c.m20344c("HttpControl", "BuildConfig.INTERNAL_USE:false");
        C1037c.m20344c("HttpControl", "URL_BASE_TEST:" + f5508a);
        return "https://ce3e75d5.jpush.cn";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized void m20525c(Context context) {
        synchronized (C1003b.class) {
            long currentTimeMillis = System.currentTimeMillis() - C1005c.m20509d(context);
            if (currentTimeMillis < JConstants.DAY) {
                C1037c.m20344c("HttpControl", "controlData time:" + currentTimeMillis);
                return;
            }
            String b = C1099b.m19994a().m19980b(JPushConstants.SDK_TYPE, "");
            if ("".equals(b)) {
                C1037c.m20344c("JAnalyticsManager", "controlData not jpush sdk");
                return;
            }
            String b2 = m20527b();
            HttpRequest httpRequest = new HttpRequest(b2 + "/wi/sm2cg");
            httpRequest.setRequestProperty(HttpConstants.Header.CONTENT_TYPE, "application/jason");
            JSONObject jSONObject = new JSONObject();
            C1130a a = C1130a.m19827a(context);
            jSONObject.put("ak", C1170a.m19588e(context));
            jSONObject.put("p", HmsInstanceId.f15345a);
            jSONObject.put("mo", a.f5939c);
            jSONObject.put("ma", a.f5948l);
            jSONObject.put("ro", C1289h.m18835a());
            jSONObject.put("apv", a.f5937a);
            jSONObject.put("jcv", C0909a.f5192b);
            jSONObject.put("jpv", b);
            jSONObject.put("av", a.f5953q);
            jSONObject.put("aiv", 0);
            String str = "";
            if (C1005c.m20514b(context)) {
                str = C1005c.m20510c(context);
            }
            jSONObject.put("sign", str);
            String jSONObject2 = jSONObject.toString();
            C1037c.m20344c("HttpControl", "controlData ulr:" + httpRequest.getUrl());
            C1037c.m20344c("HttpControl", "controlData body:" + jSONObject2);
            String a2 = C1150d.m19730a(jSONObject2.getBytes(), f5510c, f5511d);
            httpRequest.setBody(a2);
            C1037c.m20344c("HttpControl", "controlData aesEncryptBody:" + a2);
            HttpResponse httpPost = HttpUtils.httpPost(context, httpRequest);
            C1037c.m20344c("HttpControl", "controlData httpResponse:" + httpPost.toString());
            if (200 == httpPost.getResponseCode()) {
                String str2 = new String(C1150d.m19734a(httpPost.getResponseBody(), f5510c, f5511d));
                C1037c.m20344c("HttpControl", "controlData response body:" + str2);
                JSONObject jSONObject3 = new JSONObject(str2);
                int optInt = jSONObject3.optInt(JThirdPlatFormInterface.KEY_CODE);
                if (2000 == optInt) {
                    C1005c.m20508e(context);
                    C1005c.m20512b(context, jSONObject3.optJSONObject("body"));
                } else if (4009 == optInt) {
                    C1005c.m20508e(context);
                } else {
                    C1037c.m20336h("HttpControl", "controlData response body w:" + str2);
                }
            }
        }
    }
}
