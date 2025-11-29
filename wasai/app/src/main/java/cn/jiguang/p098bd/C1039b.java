package cn.jiguang.p098bd;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jiguang.net.SSLTrustManager;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p116f.C1191i;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* renamed from: cn.jiguang.bd.b */
/* loaded from: classes.dex */
public class C1039b {

    /* renamed from: a */
    public static SSLTrustManager f5609a;

    /* renamed from: a */
    public static C1052g m20325a(Context context, String str, byte[] bArr, int i, int i2, int i3) {
        try {
            HttpRequest httpRequest = new HttpRequest(str);
            m20323a(httpRequest, context, bArr, i, i3);
            while (i2 > 0) {
                i2--;
                HttpResponse httpPost = HttpUtils.httpPost(context, httpRequest);
                int responseCode = httpPost.getResponseCode();
                C1037c.m20342d("HttpHelper", "status code:" + responseCode + " retry left:" + i2);
                if (responseCode == 200) {
                    return new C1052g(0, httpPost.getResponseBody());
                }
                if (responseCode == 401) {
                    return new C1052g(-3, httpPost.getResponseBody());
                }
                if (responseCode == 404 || responseCode == 410 || responseCode == 429) {
                    return new C1052g(-1, httpPost.getResponseBody());
                }
                if (responseCode == 503) {
                    return new C1052g(-2, httpPost.getResponseBody());
                }
                if (responseCode != 3005) {
                    return responseCode >= 500 ? new C1052g(-1, httpPost.getResponseBody()) : new C1052g(-2, httpPost.getResponseBody());
                }
            }
            return new C1052g(-2, "Failed - retry enough");
        } catch (AssertionError e) {
            return new C1052g(-2, "Catch AssertionError to avoid http close crash - " + e.getMessage());
        } catch (Exception e2) {
            return new C1052g(-2, "Exception - " + e2.getMessage());
        } catch (Throwable th) {
            return new C1052g(-2, "Exception - " + th.getMessage());
        }
    }

    /* renamed from: a */
    public static C1052g m20322a(String str, String str2, Context context, boolean z, int i, int i2) {
        try {
            try {
                byte[] bytes = str2.getBytes("UTF-8");
                if (z) {
                    try {
                        bytes = C1191i.m19394a(bytes);
                    } catch (IOException e) {
                        return new C1052g(-2, "zip err:" + e.getMessage());
                    }
                }
                HttpRequest httpRequest = new HttpRequest(str);
                m20324a(httpRequest, context, bytes, i2);
                while (i > 0) {
                    i--;
                    HttpResponse httpPost = HttpUtils.httpPost(context, httpRequest);
                    int responseCode = httpPost.getResponseCode();
                    C1037c.m20342d("HttpHelper", "status code:" + responseCode + " retry left:" + i);
                    if (responseCode == 200) {
                        return new C1052g(0, httpPost.getResponseBody());
                    }
                    if (responseCode == 401) {
                        return new C1052g(-3, httpPost.getResponseBody());
                    }
                    if (responseCode == 404 || responseCode == 410 || responseCode == 429) {
                        return new C1052g(-1, httpPost.getResponseBody());
                    }
                    if (responseCode == 503) {
                        return new C1052g(-2, httpPost.getResponseBody());
                    }
                    if (responseCode != 3005) {
                        return responseCode >= 500 ? new C1052g(-1, httpPost.getResponseBody()) : new C1052g(-2, httpPost.getResponseBody());
                    }
                }
                return new C1052g(-2, "Failed - retry enough");
            } catch (UnsupportedEncodingException e2) {
                return new C1052g(-2, "Exception - " + e2.getMessage());
            }
        } catch (AssertionError e3) {
            return new C1052g(-2, "Catch AssertionError to avoid http close crash - " + e3.getMessage());
        } catch (Exception e4) {
            return new C1052g(-2, "Exception - " + e4.getMessage());
        } catch (Throwable th) {
            return new C1052g(-2, "Exception - " + th.getMessage());
        }
    }

    /* renamed from: a */
    private static void m20324a(HttpRequest httpRequest, Context context, byte[] bArr, int i) {
        String str;
        String str2;
        httpRequest.setConnectTimeout(30000);
        httpRequest.setReadTimeout(30000);
        boolean z = true;
        httpRequest.setDoOutPut(true);
        httpRequest.setDoInPut(true);
        httpRequest.setUseCaches(false);
        String a = C1150d.m19738a(C1150d.m19739a());
        byte[] a2 = C1150d.m19729a(bArr, a, (i == 2 || i == 3) ? "0102030405060708" : "iop203040506aPk!", true);
        httpRequest.setBody(a2);
        httpRequest.setRequestProperty(HttpConstants.Header.CONTENT_LENGTH, String.valueOf(a2.length));
        httpRequest.setNeedRetryIfHttpsFailed(true);
        if (f5609a == null) {
            try {
                if (!TextUtils.isEmpty("")) {
                    f5609a = new SSLTrustManager("");
                }
            } catch (Throwable unused) {
            }
        }
        SSLTrustManager sSLTrustManager = f5609a;
        if (sSLTrustManager != null) {
            httpRequest.setSslTrustManager(sSLTrustManager);
        }
        httpRequest.setRequestProperty("Accept", "application/jason");
        httpRequest.setRequestProperty("Accept-Encoding", "gzip");
        httpRequest.setRequestProperty("X-App-Key", C1170a.m19588e(context));
        if (i == 2 || i == 3) {
            httpRequest.setHaveRspData(true);
            httpRequest.setRspDatazip(true);
            httpRequest.setNeedErrorInput(true);
            httpRequest.setRequestProperty("FillType", "1");
            if (i == 3) {
                httpRequest.setRequestProperty("X-Real-IP", "jcore");
                str2 = C1050f.m20264b(a);
            } else {
                str2 = C1050f.m20274a(a);
            }
            str = HttpConstants.Header.AUTHORIZATION;
        } else {
            if (i != 4) {
                z = false;
            }
            httpRequest.setHaveRspData(z);
            httpRequest.setRspDatazip(z);
            String a3 = C1050f.m20282a(context, C1189g.m19417b(a2), a, z);
            str = HttpConstants.Header.AUTHORIZATION;
            str2 = "Basic " + a3;
        }
        httpRequest.setRequestProperty(str, str2);
        httpRequest.setRequestProperty("Charset", "UTF-8");
    }

    /* renamed from: a */
    private static void m20323a(HttpRequest httpRequest, Context context, byte[] bArr, int i, int i2) {
        String str;
        String str2;
        httpRequest.setConnectTimeout(30000);
        httpRequest.setReadTimeout(30000);
        httpRequest.setDoOutPut(true);
        httpRequest.setDoInPut(true);
        httpRequest.setUseCaches(false);
        httpRequest.setBody(bArr);
        httpRequest.setRequestProperty(HttpConstants.Header.CONTENT_LENGTH, String.valueOf(bArr.length));
        httpRequest.setNeedRetryIfHttpsFailed(true);
        if (f5609a == null) {
            try {
                if (!TextUtils.isEmpty("")) {
                    f5609a = new SSLTrustManager("");
                }
            } catch (Throwable unused) {
            }
        }
        SSLTrustManager sSLTrustManager = f5609a;
        if (sSLTrustManager != null) {
            httpRequest.setSslTrustManager(sSLTrustManager);
        }
        httpRequest.setRequestProperty("Accept", "application/jason");
        httpRequest.setRequestProperty("Accept-Encoding", "gzip");
        httpRequest.setRequestProperty("X-App-Key", C1170a.m19588e(context));
        httpRequest.setRequestProperty("Charset", "UTF-8");
        String a = C1150d.m19738a(i);
        if (i2 == 2) {
            httpRequest.setHaveRspData(true);
            httpRequest.setRspDatazip(true);
            httpRequest.setNeedErrorInput(true);
            httpRequest.setRequestProperty("FillType", "1");
            str2 = C1050f.m20274a(a);
            str = HttpConstants.Header.AUTHORIZATION;
        } else {
            httpRequest.setHaveRspData(false);
            httpRequest.setRspDatazip(false);
            String a2 = C1050f.m20283a(context, C1189g.m19417b(bArr), a);
            str = HttpConstants.Header.AUTHORIZATION;
            str2 = "Basic " + a2;
        }
        httpRequest.setRequestProperty(str, str2);
    }
}
